package fr.insa.toto.atelier;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;
import fonctionnement.Utilisateur;
import fr.insa.beuvron.utils.database.ConnectionPool;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@Route(value = "atelier/connexion", layout = Menu.class)
public class Connexion extends VerticalLayout {

    public Connexion() {
        Db.initialiser(); // cree les tables si besoin

        LoginForm formulaire = new LoginForm();
        formulaire.setForgotPasswordButtonVisible(false);
        formulaire.addLoginListener(e -> {
            try {
                // le compte admin est celui ecrit dans ConnectionPool
                Utilisateur u = e.getUsername().equals(ConnectionPool.LOGIN_SUR_SERVEUR_M3)
                        ? new Utilisateur(0, "Admin", "", ConnectionPool.LOGIN_SUR_SERVEUR_M3,
                                ConnectionPool.PASS_SUR_SERVEUR_M3, true)
                        : chercher(e.getUsername());
                if (u == null || !u.verifierMotDePasse(e.getPassword())) {
                    formulaire.setError(true);
                    return;
                }
                VaadinSession.getCurrent().setAttribute("admin", u.isAdmin());
                UI.getCurrent().getPage().setLocation("atelier");
            } catch (SQLException ex) {
                ex.printStackTrace();
                formulaire.setEnabled(true);
                Notification.show("Base de données inaccessible");
            }
        });

        add(formulaire);
        setAlignItems(Alignment.CENTER);
    }

    /** Lit le compte dans la base et construit un objet Utilisateur (null si inconnu). */
    private Utilisateur chercher(String login) throws SQLException {
        String sql = "SELECT id, nom, prenom, login, mdp FROM at_utilisateur WHERE login = ?";
        try (Connection con = ConnectionPool.getConnection();
                PreparedStatement requete = con.prepareStatement(sql)) {
            requete.setString(1, login);
            try (ResultSet r = requete.executeQuery()) {
                if (!r.next()) {
                    return null;
                }
                return new Utilisateur(r.getInt("id"), r.getString("nom"), r.getString("prenom"),
                        r.getString("login"), r.getString("mdp"), false); // jamais admin
            }
        }
    }
}
