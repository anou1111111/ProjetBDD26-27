package fr.insa.toto.atelier;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "atelier", layout = Menu.class)
public class Accueil extends VerticalLayout {
    public Accueil() {
        add(new H2("Projet BDD 2026-2027 : Atelier de Fabrication"),
                new Paragraph("Gestion des produits, gammes, opérations, machines, postes et opérateurs."));
        if (Menu.admin()) {
            add(new Button("Revenir au profil Standard", VaadinIcon.EYE.create(), e -> {
                VaadinSession.getCurrent().setAttribute("admin", false);
                UI.getCurrent().getPage().reload();
            }));
        } else {
            add(new Button("Profil Admin", VaadinIcon.LOCK.create(), e -> UI.getCurrent().navigate(Connexion.class)));
        }
        add(new H3("Contenu de la base"));
        FlexLayout cartes = new FlexLayout();
        cartes.setFlexWrap(FlexLayout.FlexWrap.WRAP);
        cartes.getStyle().set("gap", "16px");
        String[][] t = {{"produit", "Produits"}, {"gamme", "Gammes"}, {"operation", "Opérations"},
            {"machine", "Machines"}, {"poste", "Postes"}, {"operateur", "Opérateurs"}};
        for (String[] x : t) {
            Span n = new Span(String.valueOf(Donnees.lignes(x[0]).size()));
            n.getStyle().set("font-size", "2.2em").set("font-weight", "bold").set("color", "#1f7a8c");
            Div carte = new Div(n, new Div(x[1]));
            carte.getStyle().set("background", "#eef2f5").set("padding", "16px").set("border-radius", "12px").set("min-width", "140px");
            cartes.add(carte);
        }
        add(cartes);
    }
}
