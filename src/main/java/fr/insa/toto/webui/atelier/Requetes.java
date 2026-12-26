package fr.insa.toto.atelier;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import java.util.*;
import java.math.BigDecimal;
import fonctionnement.*;

@Route(value = "atelier/requetes", layout = Menu.class)
public class Requetes extends VerticalLayout {
    public Requetes() {
        Map<String, String> q = new LinkedHashMap<>();
        q.put("Produits (nom)", "SELECT * FROM at_produit WHERE designation LIKE ?");
        q.put("Machines disponibles (nom de l'opération)", "SELECT o.designation AS operation, m.designation AS machine FROM at_operation o "
                + "JOIN at_machine_type_operation t ON t.idTypeOperation=o.idTypeOperation JOIN at_machine m ON m.id=t.idMachine "
                + "WHERE o.designation LIKE ? AND m.disponible AND NOT m.enPanne AND NOT m.enUtilisation");
        q.put("Opérateurs (nom de la machine)", "SELECT DISTINCT m.designation AS machine, p.nom, p.prenom FROM at_machine m "
                + "JOIN at_machine_type_operation t ON t.idMachine=m.id "
                + "JOIN at_operateur_type_operation c ON c.idTypeOperation=t.idTypeOperation JOIN at_operateur p ON p.id=c.idOperateur "
                + "WHERE m.designation LIKE ? AND p.present AND p.disponible");
        ComboBox<String> choix = new ComboBox<>("Requête", q.keySet());
        choix.setWidth("28em");
        TextField texte = new TextField("Contient (vide = tout)");
        Grid<Map<String, Object>> grille = new Grid<>();
        Button lancer = new Button("Lancer", e -> {
            if (choix.getValue() == null) return;
            var lignes = Db.lire(q.get(choix.getValue()), "%" + texte.getValue() + "%");
            grille.removeAllColumns();
            if (!lignes.isEmpty()) for (String col : lignes.get(0).keySet()) grille.addColumn(l -> l.get(col)).setHeader(col);
            grille.setItems(lignes);
            if (lignes.isEmpty()) Notification.show("Aucun résultat");
        });
        add(choix, texte, lancer, grille);

        ComboBox<Map<String, Object>> gamme = new ComboBox<>("Coût et durée d'une gamme");
        gamme.setItems(Db.lire("SELECT id, libelle FROM at_gamme"));
        gamme.setItemLabelGenerator(l -> l.get("libelle").toString());
        gamme.addValueChangeListener(e -> {
            if (e.getValue() == null) return;
            Gamme g = charger((int) e.getValue().get("id"), e.getValue().get("libelle").toString());
            Notification.show(g.calculerDuree() + " minutes, " + g.calculerCout() + " euros", 6000, Notification.Position.MIDDLE);
        });
        add(gamme);
        if (Menu.admin()) {
            TextField nom = new TextField("Nouveau poste");
            Map<Object, Object> machines = new LinkedHashMap<>();
            for (var m : Db.lire("SELECT id, designation FROM at_machine")) machines.put(m.get("id"), m.get("designation"));
            MultiSelectComboBox<Object> sel = new MultiSelectComboBox<>("Machines du poste");
            sel.setItems(machines.keySet());
            sel.setItemLabelGenerator(k -> machines.get(k).toString());
            add(nom, sel, new Button("Créer le poste", e -> {
                if (nom.getValue().isBlank()) { Notification.show("Nom obligatoire"); return; }
                Db.creerPoste(nom.getValue(), sel.getValue());
                Notification.show("Poste créé");
                nom.clear(); sel.clear();
            }));
        }
    }

    /** Construit les objets Java a partir de la base : le calcul est fait par vos classes. */
    private static Gamme charger(int id, String libelle) {
        Gamme g = new Gamme(id, libelle);
        for (var l : Db.lire("SELECT e.numOrdre, e.dureeMinutes, m.designation, m.coutHoraire FROM at_gamme_operation e "
                + "LEFT JOIN at_machine m ON m.id=e.idMachine WHERE e.idGamme=? ORDER BY e.numOrdre", id)) {
            Machine m = l.get("coutHoraire") == null ? null
                    : new Machine((String) l.get("designation"), (BigDecimal) l.get("coutHoraire"));
            g.ajouterEtape(new EtapeGamme((int) l.get("numOrdre"), (int) l.get("dureeMinutes"), null, m));
        }
        return g;
    }
}
