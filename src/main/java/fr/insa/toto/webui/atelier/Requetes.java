package fr.insa.toto.atelier;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.listbox.ListBox;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.component.textfield.BigDecimalField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import fonctionnement.*;
import java.util.*;

@Route(value = "atelier/requetes", layout = Menu.class)
public class Requetes extends VerticalLayout {
    public Requetes() {
        Chargement c = new Chargement();
        TabSheet onglets = new TabSheet();
        onglets.setWidthFull();

        TextField nom = new TextField("Désignation contient");
        ComboBox<TypeOperation> type = new ComboBox<>("Utilise le type d'opération", c.types.values());
        type.setClearButtonVisible(true);
        BigDecimalField max = new BigDecimalField("Coût d'une gamme maximum (euros)");
        ListBox<String> produits = new ListBox<>();
        onglets.add("Produits", new VerticalLayout(nom, type, max, new Button("Rechercher", VaadinIcon.SEARCH.create(),
                e -> produits.setItems(c.atelier.rechercherProduits(nom.getValue(), type.getValue(), max.getValue()).stream()
                        .map(p -> p.getDesignation() + " (" + p.getGammes().size() + " gamme(s))").toList())), produits));

        ComboBox<Gamme> gamme = new ComboBox<>("Gamme", c.gammes.values());
        gamme.setItemLabelGenerator(Gamme::getLibelle);
        Span resultat = new Span();
        gamme.addValueChangeListener(e -> {
            Gamme g = e.getValue();
            resultat.setText(g == null ? "" : "Durée : " + g.calculerDuree() + " min · Coût : " + g.calculerCout() + " euros");
        });
        onglets.add("Coût et durée", new VerticalLayout(gamme, resultat));

        ComboBox<Operation> op = new ComboBox<>("Opération", c.operations.values());
        op.setItemLabelGenerator(Operation::getDesignation);
        ListBox<String> dispo = new ListBox<>();
        op.addValueChangeListener(e -> dispo.setItems(e.getValue() == null ? List.of()
                : c.atelier.machinesDisponibles(e.getValue()).stream().map(Machine::getDesignation).toList()));
        onglets.add("Machines disponibles", new VerticalLayout(op, dispo));

        ComboBox<Machine> machine = new ComboBox<>("Machine", c.atelier.getMachines());
        machine.setItemLabelGenerator(Machine::getDesignation);
        ListBox<String> gens = new ListBox<>();
        machine.addValueChangeListener(e -> gens.setItems(e.getValue() == null ? List.of()
                : c.atelier.operateursPour(e.getValue()).stream().map(Operateur::toString).toList()));
        onglets.add("Opérateurs", new VerticalLayout(machine, gens));

        if (Menu.admin()) {
            TextField poste = new TextField("Nom du poste");
            MultiSelectComboBox<Machine> choix = new MultiSelectComboBox<>("Machines");
            choix.setItems(c.atelier.getMachines());
            choix.setItemLabelGenerator(Machine::getDesignation);
            onglets.add("Créer un poste", new VerticalLayout(poste, choix, new Button("Créer", VaadinIcon.PLUS.create(), e -> {
                if (poste.getValue().isBlank()) { Notification.show("Nom obligatoire"); return; }
                Db.creerPoste(Donnees.atelierCourant(), poste.getValue(), choix.getValue().stream().map(m -> (Object) m.getIdMachine()).toList());
                Notification.show("Poste créé");
                poste.clear();
                choix.clear();
            })));
        }
        add(onglets);
    }
}
