package fonctionnement;

import java.math.BigDecimal;
import java.util.*;

public class Atelier {
    private int idAtelier;
    private String nom, adresse;
    private final List<Produit> produits = new ArrayList<>();
    private final List<Machine> machines = new ArrayList<>();
    private final List<Poste> postes = new ArrayList<>();
    private final List<Operateur> operateurs = new ArrayList<>();

    public Atelier(int idAtelier, String nom, String adresse) 
    {
        this.idAtelier = idAtelier;
        this.nom = nom;
        this.adresse = adresse;
    }

    public int getIdAtelier() 
    { 
        return idAtelier; 
    }
    public String getNom() 
    { 
        return nom; 
    }
    public String getAdresse() 
    { 
        return adresse; 
    }
    public List<Produit> getProduits() 
    { 
        return produits; 
    }
    public List<Machine> getMachines() {
        return machines; 
    }
    public List<Poste> getPostes() 
    { 
        return postes; 
    }
    public List<Operateur> getOperateurs() 
    { 
        return operateurs; 
    }
    public int getNombreMachines() 
    { 
        return machines.size(); 
    }

    
    public List<Produit> rechercherProduits(String texte, TypeOperation type, BigDecimal coutMax) 
    {
        List<Produit> resultat = new ArrayList<>();
        for (Produit p : produits) 
        {
            boolean garder = true;

            if (texte != null && !p.getDesignation().toLowerCase().contains(texte.toLowerCase())) 
            {
                garder = false;   // le nom ne contient pas le texte
            }
            if (type != null && !utiliseType(p, type)) 
            {
                garder = false;   // aucune étape n'utilise ce type
            }
            if (coutMax != null && !coutePasPlusQue(p, coutMax)) 
            {
                garder = false;   // toutes ses gammes sont trop chères
            }

            if (garder) 
            {
                resultat.add(p);
            }
        }
        return resultat;
    }
    
    private boolean utiliseType(Produit p, TypeOperation type) 
    {
        for (Gamme g : p.getGammes()) 
        {
            for (EtapeGamme e : g.getEtapes()) 
            {
                if (e.getOperation() != null && e.getOperation().getType() == type) 
                {
                    return true;
                }
            }
        }
        return false;
    }   

    private boolean coutePasPlusQue(Produit p, BigDecimal coutMax) 
    {
        for (Gamme g : p.getGammes()) 
        {
            if (g.calculerCout().compareTo(coutMax) <= 0) 
            {
                return true;
            }
        }
        return false;
    }   

    public List<Machine> machinesDisponibles(Operation o) 
    {
        List<Machine> resultat = new ArrayList<>();
        for (Machine m : machines) 
        {
            if (m.estUtilisable() && m.peutRealiser(o)) 
            {
                resultat.add(m);
            }
        }
        return resultat;
    }

    public List<Operateur> operateursPour(Machine m) 
    {
        List<Operateur> resultat = new ArrayList<>();
        for (Operateur o : operateurs) 
        {
            if (o.estMobilisable() && o.peutUtiliser(m)) 
            {
                resultat.add(o);
            }
        }
        return resultat;
    }

    public Poste creerPoste(int id, String libelle, List<Machine> choix) 
    {
        Poste p = new Poste(id, libelle);   
        for (Machine m : choix) 
        {
            p.ajouter(m);                   
        }
        postes.add(p);         // il ajoute le poste à la liste des postes              
        return p;      
    }
}
