package fonctionnement;

import java.math.BigDecimal;
import java.util.*;

public class Gamme {
    private int idGamme;
    private String libelle;
    private final List<EtapeGamme> etapes = new ArrayList<>();

    public Gamme(int idGamme, String libelle) 
    {
        this.idGamme = idGamme;
        this.libelle = libelle;
    }

    public static Gamme creerGamme(Produit p, int id, String libelle) 
    {
        Gamme g = new Gamme(id, libelle);
        p.ajouterGamme(g);
        return g;
    }

    public void modifierGamme(String libelle) 
    { 
        this.libelle = libelle; 
    }
    public void supprimerGamme(Produit p) 
    { 
        p.retirerGamme(this); 
    }

    public void ajouterEtape(EtapeGamme e) 
    {
        etapes.add(e);
        etapes.sort(Comparator.comparingInt(EtapeGamme::getNumOrdre));
    }

    public void retirerEtape(EtapeGamme e) 
    { 
        etapes.remove(e); 
    }
    
    public int getIdGamme() 
    { 
        return idGamme; 
    }
    public String getRefGamme() 
    { 
        return "G" + idGamme; 
    }
    public String getLibelle() 
    { 
        return libelle; 
    }
    public List<EtapeGamme> getEtapes() 
    { 
        return etapes; 
    }

    
    public List<equipement> getListeEquipements() 
    {
       List<equipement> liste = new ArrayList<>();
        for (EtapeGamme e : etapes) 
        {
            equipement eq = e.getEquipement();
            if (eq != null && !liste.contains(eq)) 
            {
                liste.add(eq);
            }
        }
        return liste;
    }

    public void afficheGamme() 
    {
        System.out.println(getRefGamme() + " " + libelle);
        getListeEquipements().forEach(e -> System.out.println("  " + e.getDesignation()));
    }

    public BigDecimal calculerCout() 
    {
        BigDecimal total = BigDecimal.ZERO;
        for (EtapeGamme e : etapes) 
        {
            total = total.add(e.cout());
        }
        return total;
    }

    public int calculerDuree() 
    { 
        int total = 0;
        for (EtapeGamme e : etapes) 
        {
            total = total + e.getDureeMinutes();
        }
        return total; 
    }

    public float coutGamme() 
    { 
        return calculerCout().floatValue(); 
    }
    
    
    public float dureeGamme() // converti en heures
    { 
        return calculerDuree() / 60f; 
    }
}
