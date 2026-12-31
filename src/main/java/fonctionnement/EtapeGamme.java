package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class EtapeGamme {
    private int numOrdre;
    private int dureeMinutes;
    private Operation operation;
    private equipement equipementPrevu; // machine ou poste, null si aucun

    public EtapeGamme(int numOrdre, int dureeMinutes, Operation operation, equipement equipementPrevu) 
    {
        this.numOrdre = numOrdre;
        this.dureeMinutes = dureeMinutes;
        this.operation = operation;
        this.equipementPrevu = equipementPrevu;
    }

    public int getNumOrdre() 
    { 
        return numOrdre; 
    }
    public int getDureeMinutes() 
    { 
        return dureeMinutes; 
    }
    public void setDureeMinutes(int d) 
    { 
        dureeMinutes = d; 
    }
    public Operation getOperation() 
    { 
        return operation; 
    }
    public equipement getEquipement() 
    { 
        return equipementPrevu; 
    }

    public BigDecimal cout() {
        if (equipementPrevu == null) return BigDecimal.ZERO;
        return equipementPrevu.getCoutHoraire().multiply(BigDecimal.valueOf(dureeMinutes))
                .divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
    }
}
