package fr.insa.toto.atelier;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route("atelier")
public class Connexion extends VerticalLayout {
    public Connexion() {
        Db.initialiser();
        LoginForm f = new LoginForm();
        f.setForgotPasswordButtonVisible(false);
        f.addLoginListener(e -> {
            var l = Db.lire("SELECT admin FROM at_utilisateur WHERE login=? AND mdp=?", e.getUsername(), e.getPassword());
            if (l.isEmpty()) { f.setError(true); return; }
            VaadinSession.getCurrent().setAttribute("admin", l.get(0).get("admin"));
            UI.getCurrent().navigate(Requetes.class);
        });
        add(f);
        setAlignItems(Alignment.CENTER);
    }
}
