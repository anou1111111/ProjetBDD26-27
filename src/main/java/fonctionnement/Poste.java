package fonctionnement;

import java.math.BigDecimal;
import java.util.*;

public class Poste extends equipement {
    private int idPoste;
    private final List<Machine> machines = new ArrayList<>();

    public Poste(int idPoste, String libelle) 
    {
        super("P" + idPoste, libelle);
        this.idPoste = idPoste;
    }

    
    public int getIdPoste() 
    { 
        return idPoste; 
    }
    public List<Machine> getMachines() 
    { 
        return machines; 
    }
    
    
    public void ajouter(Machine m) 
    { 
        if (!machines.contains(m)) machines.add(m); 
    }
    
    public void retirer(Machine m) 
    { 
        machines.remove(m); 
    }

    
    @Override public BigDecimal getCoutHoraire() 
    {
        BigDecimal total = BigDecimal.ZERO;
        for (Machine m : machines) 
        {
        total = total.add(m.getCoutHoraire());
        }
        return total;
    }

    @Override public boolean estUtilisable() 
    {
        if (machines.isEmpty()) 
        {
            return false;          // si il n'y a aucune machine ds la liste
        }
        
        for (Machine m : machines) 
        {
            if (!m.estUtilisable()) 
            {
                return false;      // une machine n'a pas true pour estutilisable
            }
        }
        return true;               // tout est ok
    }

    
    public void affichePoste() 
    {
        System.out.println(getRefEquipement() + " " + getDesignation());
        for (Machine m : machines) 
        {
            m.afficheMachine();
        }
    }

    public void modifierPoste(Machine m, boolean ajout) 
    { 
        if (ajout) ajouter(m); else retirer(m); 
    }

    public void supprimerPoste(Atelier a) 
    { 
        machines.clear(); a.getPostes().remove(this); 
    }
}
