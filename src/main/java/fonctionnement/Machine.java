package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Machine extends equipement 
{
    
    private int idMachine = -1;
    private BigDecimal coutHoraire;
    private float x, y; // position dans l'atelier
    private boolean disponible = true, enPanne, enUtilisation;
    private final List<TypeOperation> types = new ArrayList<>();

    public Machine(String designation, BigDecimal coutHoraire) 
    {
        this("", designation, coutHoraire, 0, 0);
    }

    public Machine(String ref, String designation, BigDecimal coutHoraire, float x, float y) 
    {
        super(ref, designation);
        this.coutHoraire = coutHoraire;
        this.x = x;
        this.y = y;
    }

    public int getIdMachine() 
    { 
        return idMachine; 
    }
    
    public void setIdMachine(int id) 
    { 
        this.idMachine = id; 
    }
    
    @Override public BigDecimal getCoutHoraire() // car cette méthode est déjà présente dans la classe mère
    { 
        return coutHoraire; 
    }
    
    public float getX() 
    { 
        return x; 
    }
    
    public float getY() 
    { 
        return y; 
    }
    
    public boolean isDisponible() 
    { 
        return disponible; 
    }
    
    public void setDisponible(boolean b) 
    { 
        disponible = b; 
    }
    
    public boolean isEnPanne() 
    { 
        return enPanne; 
    }
    
    public void setEnPanne(boolean b) 
    { 
        enPanne = b; 
    }
    
    
    public boolean isEnUtilisation() 
    { 
        return enUtilisation; 
    }
    
    public void setEnUtilisation(boolean b) 
    { 
        enUtilisation = b; 
    }
    
    public List<TypeOperation> getTypes() 
    { 
        return types; 
    }
    
    public void ajouterType(TypeOperation t) 
    { 
        types.add(t); 
    }

    @Override public boolean estUtilisable() // renvoie true si la machine est dispo et n'est pas en panne ni en utilisation 
    { 
        return disponible && !enPanne && !enUtilisation; 
    }

    public boolean peutRealiser(Operation o) 
    { 
        return types.contains(o.getType()); 
    }

    public double distance(Machine autre) { 
        return Math.hypot(x - autre.x, y - autre.y); 
    }

    public void afficheMachine() 
    { 
        System.out.println(this); 
    }

    public void modifierMachine(String designation, BigDecimal cout, float x, float y) 
    {
        setDesignation(designation);
        this.coutHoraire = cout;
        this.x = x;
        this.y = y;
    }

    public void supprimerMachine(Atelier a) 
    {
        a.getMachines().remove(this);
        a.getPostes().forEach(p -> p.retirer(this));
    }

    @Override public String toString() 
    {
        return getRefEquipement() + " " + getDesignation() + " (" + coutHoraire + " euros/h, x=" + x + ", y=" + y + ")";
    }

}
