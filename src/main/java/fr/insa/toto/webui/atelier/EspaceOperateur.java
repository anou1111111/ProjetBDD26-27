package fr.insa.toto.atelier;

import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import fonctionnement.*;

@Route(value = "atelier/operateur", layout = Menu.class)
public class EspaceOperateur extends VerticalLayout {
    public EspaceOperateur() {
        Chargement c = new Chargement();
        ComboBox<Operateur> moi = new ComboBox<>("Je suis", c.atelier.getOperateurs());
        Paragraph etat = new Paragraph();
        Grid<Machine> grille = new Grid<>();
        grille.addColumn(Machine::getDesignation).setHeader("Mes machines");
        grille.addColumn(m -> m.isEnPanne() ? "En panne" : m.isEnUtilisation() ? "En utilisation"
                : m.isDisponible() ? "Libre" : "Indisponible").setHeader("État");
        moi.addValueChangeListener(e -> {
            Operateur o = e.getValue();
            etat.setText(o == null ? "" : o.estMobilisable() ? "Vous êtes présent et disponible." : "Vous êtes absent ou occupé.");
            grille.setItems(c.atelier.getMachines().stream().filter(m -> o != null && o.peutUtiliser(m)).toList());
        });
        add(new H2("Espace opérateur"), moi, etat, grille);
    }
}
