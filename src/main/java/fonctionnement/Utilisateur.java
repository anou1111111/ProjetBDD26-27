package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Utilisateur {
    private int idUtilisateur;
    private String nom, prenom, login, motDePasse;
    private boolean admin;

    public Utilisateur(int id, String nom, String prenom, String login, String motDePasse, boolean admin) {
        this.idUtilisateur = id;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.motDePasse = motDePasse;
        this.admin = admin;
    }

    public int getIdUtilisateur() { return idUtilisateur; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getLogin() { return login; }
    public boolean isAdmin() { return admin; }
    public boolean verifierMotDePasse(String saisi) { return motDePasse.equals(saisi); }
}
