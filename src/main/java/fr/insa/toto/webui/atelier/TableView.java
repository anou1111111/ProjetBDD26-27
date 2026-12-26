package fr.insa.toto.atelier;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.*;
import java.util.*;
import java.util.function.Supplier;

/** Un seul ecran generique pour rechercher/ajouter/modifier/supprimer dans toutes les tables. */
@Route(value = "atelier/t/:table", layout = Menu.class)
public class TableView extends VerticalLayout implements BeforeEnterObserver {
    private static final Set<String> TABLES = Set.of("atelier", "produit", "gamme", "gamme_operation", "operation",
            "type_operation", "machine", "machine_type_operation", "poste", "operateur", "operateur_type_operation");
    private String table;
    private Object id; // null = nouvel enregistrement
    private final Grid<Map<String, Object>> grille = new Grid<>();
    private final TextField filtre = new TextField("Rechercher…");
    private final Map<String, Supplier<Object>> saisies = new LinkedHashMap<>();
    private final Map<String, java.util.function.Consumer<Object>> affichages = new HashMap<>();

    @Override
    public void beforeEnter(BeforeEnterEvent e) {
        table = e.getRouteParameters().get("table").orElse("");
        if (!TABLES.contains(table)) { e.forwardTo(Requetes.class); return; }
        removeAll(); saisies.clear(); affichages.clear(); grille.removeAllColumns(); id = null; filtre.clear();
        add(new com.vaadin.flow.component.html.H2(titre(table)));
        FormLayout form = new FormLayout();
        Db.colonnes("at_" + table).forEach((col, bool) -> {
            if (col.equals("idAtelier")) return;
            if (col.equals("id")) { grille.addColumn(l -> l.get(col)).setHeader(col); return; }
            if (bool) {
                Checkbox c = new Checkbox(col);
                saisies.put(col, c::getValue);
                affichages.put(col, v -> c.setValue(Boolean.TRUE.equals(v)));
                form.add(c);
                grille.addColumn(l -> Boolean.TRUE.equals(l.get(col)) ? "oui" : "non").setHeader(col);
            } else if (col.startsWith("id")) { // cle etrangere -> liste deroulante
                String cible = col.equals("idTypeOperation") ? "type_operation" : col.substring(2).toLowerCase();
                Map<Object, Object> noms = new LinkedHashMap<>();
                for (var l : Donnees.lignes(cible)) {
                    var v = new ArrayList<>(l.values());
                    noms.put(v.get(0), v.get(1));
                }
                ComboBox<Object> c = new ComboBox<>(cible);
                c.setItems(noms.keySet());
                c.setItemLabelGenerator(k -> k + " - " + noms.get(k));
                c.setClearButtonVisible(true);
                saisies.put(col, c::getValue);
                affichages.put(col, c::setValue);
                form.add(c);
                grille.addColumn(l -> Objects.toString(noms.get(l.get(col)), "")).setHeader(cible);
            } else {
                TextField c = new TextField(col);
                saisies.put(col, () -> c.getValue().isBlank() ? null : c.getValue().trim());
                affichages.put(col, v -> c.setValue(Objects.toString(v, "")));
                form.add(c);
                grille.addColumn(l -> l.get(col)).setHeader(col);
            }
        });
        filtre.addValueChangeListener(x -> charger());
        add(filtre, grille);
        if (Menu.admin()) {
            add(form, new HorizontalLayout(new Button("Nouveau", com.vaadin.flow.component.icon.VaadinIcon.PLUS.create(), x -> vider()), new Button("Enregistrer", com.vaadin.flow.component.icon.VaadinIcon.CHECK.create(), x -> enregistrer()),
                    new Button("Supprimer", com.vaadin.flow.component.icon.VaadinIcon.TRASH.create(), x -> {
                        if (id != null) new ConfirmDialog("Confirmation", "Supprimer cette ligne ?", "Supprimer",
                                y -> {
                            if (table.equals("atelier") && (id.equals(1) || java.util.stream.Stream.of("machine", "poste", "produit", "operateur")
                                    .anyMatch(t -> !Db.lire("SELECT id FROM at_" + t + " WHERE idAtelier=?", id).isEmpty()))) {
                                Notification.show("Atelier principal ou non vide : suppression refusée");
                                return;
                            }
                            executer("DELETE FROM at_" + table + " WHERE id=?", id);
                        }, "Annuler", y -> {}).open();
                    })));
            grille.asSingleSelect().addValueChangeListener(x -> {
                var l = x.getValue();
                if (l == null) return;
                id = l.get("id");
                affichages.forEach((col, a) -> a.accept(l.get(col)));
            });
        }
        vider(); charger();
    }

    private static String titre(String t) {
        return switch (t) {
            case "gamme_operation" -> "Étapes des gammes";
            case "machine_type_operation" -> "Capacités des machines";
            case "operateur_type_operation" -> "Compétences des opérateurs";
            case "type_operation" -> "Types d'opérations";
            case "operation" -> "Opérations";
            case "operateur" -> "Opérateurs";
            case "atelier" -> "Atelier";
            default -> Character.toUpperCase(t.charAt(0)) + t.substring(1) + "s";
        };
    }

    private void charger() {
        String f = filtre.getValue().toLowerCase();
        grille.setItems(Donnees.lignes(table).stream()
                .filter(l -> l.values().toString().toLowerCase().contains(f)).toList());
    }

    private void vider() { id = null; grille.deselectAll(); affichages.values().forEach(a -> a.accept(null)); }

    private void enregistrer() {
        List<Object> v = new ArrayList<>(saisies.values().stream().map(Supplier::get).toList());
        String cols = String.join(",", saisies.keySet());
        if (id == null && Db.colonnes("at_" + table).containsKey("idAtelier")) {
            cols += ",idAtelier";
            v.add(Donnees.atelierCourant());
        }
        if (id == null) executer("INSERT INTO at_" + table + "(" + cols + ") VALUES (" + "?,".repeat(v.size() - 1) + "?)", v.toArray());
        else { v.add(id); executer("UPDATE at_" + table + " SET " + cols.replace(",", "=?,") + "=? WHERE id=?", v.toArray()); }
    }

    private void executer(String sql, Object... params) {
        try { Db.modifier(sql, params); vider(); charger(); Notification.show("OK"); }
        catch (RuntimeException ex) { Notification.show("Refusé : vérifiez les champs, ou la ligne est utilisée ailleurs.", 5000, Notification.Position.MIDDLE); }
    }
}
