package fr.insa.toto.atelier;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

@Route(value = "atelier/connexion", layout = Menu.class)
public class Connexion extends VerticalLayout {
    public Connexion() {
        LoginForm f = new LoginForm();
        f.setForgotPasswordButtonVisible(false);
        f.addLoginListener(e -> {
            var l = Db.lire("SELECT admin FROM at_utilisateur WHERE login=? AND mdp=? AND admin=TRUE", e.getUsername(), e.getPassword());
            if (l.isEmpty()) { f.setError(true); return; }
            VaadinSession.getCurrent().setAttribute("admin", true);
            UI.getCurrent().getPage().setLocation("atelier");
        });
        add(f);
        setAlignItems(Alignment.CENTER);
    }
}
