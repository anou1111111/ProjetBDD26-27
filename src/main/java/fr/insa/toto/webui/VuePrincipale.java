package fr.insa.toto.webui;

import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route(value = "")
public class VuePrincipale extends VerticalLayout {

    public VuePrincipale() {
        add(new H3("NOTRE PROJET"));
        add(new Anchor("atelier", "Ouvrir la gestion de l'atelier"));
    }
}
