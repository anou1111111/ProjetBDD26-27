package fr.insa.toto.webui;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route(value = "")
public class VuePrincipale extends VerticalLayout {

    public VuePrincipale() {
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        getStyle().set("background", "linear-gradient(135deg, #1f2a37, #1f7a8c)");

        Icon logo = VaadinIcon.FACTORY.create();
        logo.setSize("70px");
        logo.getStyle().set("color", "#e6a019");

        H1 titre = new H1("Atelier de Fabrication");
        Paragraph texte = new Paragraph("Produits, gammes, machines et opérateurs au même endroit.");

        Button entrer = new Button("Entrer dans l'atelier", VaadinIcon.ARROW_RIGHT.create(),
                e -> UI.getCurrent().navigate("atelier"));
        Button admin = new Button("Espace administrateur", VaadinIcon.LOCK.create(),
                e -> UI.getCurrent().navigate("atelier/connexion"));

        Div carte = new Div(logo, titre, texte, entrer, admin);
        carte.getStyle().set("background", "white").set("color", "#1f2a37")
                .set("padding", "40px").set("border-radius", "20px")
                .set("box-shadow", "0 10px 30px rgba(0,0,0,0.3)")
                .set("display", "flex").set("flex-direction", "column")
                .set("align-items", "center").set("gap", "12px")
                .set("text-align", "center").set("max-width", "420px");
        titre.getStyle().set("color", "#1f2a37").set("margin", "0");
        add(carte);
    }
}