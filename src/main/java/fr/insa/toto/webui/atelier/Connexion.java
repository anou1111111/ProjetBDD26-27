package fr.insa.toto.atelier;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;
import fr.insa.beuvron.utils.database.ConnectionPool;

@Route(value = "atelier/connexion", layout = Menu.class)
public class Connexion extends VerticalLayout {
    public Connexion() {
        LoginForm f = new LoginForm();
        f.setForgotPasswordButtonVisible(false);
        f.addLoginListener(e -> {
            if (!e.getUsername().equals(ConnectionPool.LOGIN_SUR_SERVEUR_M3)
                    || !e.getPassword().equals(ConnectionPool.PASS_SUR_SERVEUR_M3)) {
                f.setError(true);
                return;
            }
            VaadinSession.getCurrent().setAttribute("admin", true);
            UI.getCurrent().getPage().setLocation("atelier");
        });
        add(f);
        setAlignItems(Alignment.CENTER);
    }
}