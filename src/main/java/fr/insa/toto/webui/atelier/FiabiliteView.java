package fr.insa.toto.atelier;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.timepicker.TimePicker;
import com.vaadin.flow.router.Route;
import fonctionnement.Fiabilite;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Route(value = "atelier/fiabilite", layout = Menu.class)
public class FiabiliteView extends VerticalLayout {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("ddMMyyyy HH:mm");

    public FiabiliteView() {
        Map<Object, String> machines = new LinkedHashMap<>();
        for (var m : Donnees.lignes("machine")) machines.put(m.get("id"), m.get("designation").toString());
        add(new H2("Fiabilité des machines"));
        if (Menu.admin()) {
            ComboBox<Object> machine = new ComboBox<>("Machine", machines.keySet());
            machine.setItemLabelGenerator(machines::get);
            DatePicker jour = new DatePicker("Date");
            TimePicker heure = new TimePicker("Heure");
            ComboBox<String> type = new ComboBox<>("Événement", "Arrêt", "Redémarrage");
            add(new H3("Enregistrer un événement"), new HorizontalLayout(machine, jour, heure, type),
                    new Button("Enregistrer", VaadinIcon.CHECK.create(), e -> {
                        if (machine.isEmpty() || jour.isEmpty() || heure.isEmpty() || type.isEmpty()) {
                            Notification.show("Remplissez tous les champs");
                            return;
                        }
                        Db.modifier("INSERT INTO at_evenement(idMachine,instant,typeEvt) VALUES (?,?,?)", machine.getValue(),
                                LocalDateTime.of(jour.getValue(), heure.getValue()).toString(),
                                type.getValue().equals("Arrêt") ? "A" : "D");
                        Notification.show("Événement enregistré");
                    }));
        }
        DatePicker debut = new DatePicker("Du", java.time.LocalDate.now());
        DatePicker fin = new DatePicker("Au", java.time.LocalDate.now());
        TextArea texte = new TextArea("Une ligne par événement, ex. : 20012020 06:42 Mach_5 A OP102 panne");
        texte.setWidthFull();
        Grid<String[]> resultat = new Grid<>();
        resultat.addColumn(r -> r[0]).setHeader("Machine");
        resultat.addColumn(r -> r[1]).setHeader("Fiabilité");
        resultat.setAllRowsVisible(true);
        add(new H3("Calculer"), new HorizontalLayout(debut, fin), new Button("Calculer", VaadinIcon.CHART.create(), e -> {
            if (debut.isEmpty() || fin.isEmpty() || fin.getValue().isBefore(debut.getValue())) {
                Notification.show("Choisissez une période valide");
                return;
            }
            List<String> lignes = new ArrayList<>();
            boolean fichier = !texte.getValue().isBlank();
            if (fichier) lignes.addAll(texte.getValue().lines().toList());
            else for (var v : Db.lire("SELECT * FROM at_evenement ORDER BY instant")) {
                String nom = machines.get(v.get("idMachine"));
                if (nom != null) lignes.add(LocalDateTime.parse(v.get("instant").toString()).format(FORMAT)
                        + " M" + v.get("idMachine") + " " + v.get("typeEvt"));
            }
            try {
                var f = Fiabilite.calculer(lignes, debut.getValue(), fin.getValue());
                if (!fichier) machines.keySet().forEach(id -> f.putIfAbsent("M" + id, 1.0));
                resultat.setItems(f.entrySet().stream().sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                        .map(x -> new String[]{fichier ? x.getKey() : machines.get(Integer.valueOf(x.getKey().substring(1))),
                                String.format("%.1f %%", 100 * x.getValue())}).toList());
                Notification.show("Calcul terminé : " + f.size() + " machine(s)");
            } catch (RuntimeException ex) {
                ex.printStackTrace();
                Notification.show("Erreur : " + ex.getMessage(), 8000, Notification.Position.MIDDLE);
            }
        }), resultat, new Details("Calculer à partir d'un fichier de suivi (facultatif)", texte));
    }
}