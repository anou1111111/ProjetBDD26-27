package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/** Une machine ou un poste de travail. */
public abstract class equipement 
{
    private String refEquipement;
    private String designation;

    protected equipement(String refEquipement, String designation) 
    {
        this.refEquipement = refEquipement;
        this.designation = designation;
    }

    public String getRefEquipement() 
    { 
        return refEquipement; 
    }
    
    public void setRefEquipement(String ref) 
    { 
        this.refEquipement = ref; 
    }
    
    public String getDesignation() 
    { 
        return designation; 
    }
    
    public void setDesignation(String designation) { 
        this.designation = designation; 
    }

    public abstract BigDecimal getCoutHoraire();
    
    public abstract boolean estUtilisable();
}
