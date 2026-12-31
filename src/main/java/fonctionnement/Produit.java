package fonctionnement;

import java.util.*;

public class Produit {
    private String codeProduit;
    private String designation;
    private final List<Gamme> gammes = new ArrayList<>();

    public Produit(String codeProduit, String designation) 
    {
        this.codeProduit = codeProduit;
        this.designation = designation;
    }

    public String getCodeProduit() 
    { 
        return codeProduit; 
    }
    public String getDesignation() 
    { 
        return designation; 
    }
    public List<Gamme> getGammes() 
    { 
        return gammes; 
    }
    public void ajouterGamme(Gamme g) 
    { 
        gammes.add(g); 
    }
    public void retirerGamme(Gamme g) 
    { 
        gammes.remove(g); 
    }

    
    public Gamme gammeLaMoinsChere() 
    {
        Gamme meilleure = null;
        for (Gamme g : gammes) 
        {
            if (meilleure == null || g.calculerCout().compareTo(meilleure.calculerCout()) < 0) 
            {
                meilleure = g;
            }
        }
        return meilleure;
    }

    public Gamme gammeLaPlusRapide() 
    {
        Gamme meilleure = null;
        for (Gamme g : gammes) 
        {
            if (meilleure == null || g.calculerDuree() < meilleure.calculerDuree()) 
            {
                meilleure = g;
            }
        }
        return meilleure;
    }

    public void afficheProduit() 
    { 
        System.out.println(codeProduit + " " + designation); 
    }

    public void modifierProduit(String code, String designation) 
    {
        this.codeProduit = code;
        this.designation = designation;
    }

    public void supprimerProduit(Atelier a) 
    { 
        a.getProduits().remove(this); 
    }
}
