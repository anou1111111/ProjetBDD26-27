package fonctionnement;

import java.util.*;

public class Operateur {
    private int idOperateur;
    private String nom, prenom, adresse, email, tel;
    private boolean disponible = true, present = true;
    private final Set<TypeOperation> competences = new HashSet<>();

    public Operateur(int idOperateur, String nom, String prenom, String adresse, String email, String tel) 
    {
        this.idOperateur = idOperateur;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.email = email;
        this.tel = tel;
    }

    
    public int getIdOperateur() 
    { 
        return idOperateur; 
    }
    public String getNom() 
    { 
        return nom; 
    }
    public String getPrenom() 
    { 
        return prenom; 
    }
    public String getAdresse()
    { 
        return adresse; 
    }
    public String getEmail() 
    { 
        return email; 
    }
    public String getTel() 
    { 
        return tel; 
    }
    public void setDisponible(boolean b) 
    { 
        disponible = b; 
    }
    public void setPresent(boolean b) 
    { 
        present = b; 
    }
    public void ajouterCompetence(TypeOperation t) 
    { 
        competences.add(t); 
    }
    
    
    public boolean estMobilisable() 
    { 
        return disponible && present; 
    }

    public boolean peutUtiliser(Machine m) 
    { 
        for (TypeOperation t : m.getTypes()) 
        {
            if (competences.contains(t)) 
            {
                return true;
            }
        }   
        return false;
    }

    
    @Override public String toString() 
    { 
        return prenom + " " + nom; 
    }
}
