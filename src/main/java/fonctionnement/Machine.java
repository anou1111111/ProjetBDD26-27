/*
Copyright 2000- Francois de Bertrand de Beuvron

This file is part of CoursBeuvron.

CoursBeuvron is free software: you can redistribute it and/or modify
it under the terms of the GNU General Public License as published by
the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.

CoursBeuvron is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU General Public License for more details.

You should have received a copy of the GNU General Public License
along with CoursBeuvron.  If not, see <http://www.gnu.org/licenses/>.
 */
package fonctionnement;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Anais
 */
public class Machine {
    private int idMachine;
    private String designation;
    private BigDecimal coutHoraire;
    private boolean disponible;
    private boolean enPanne;
    private boolean enUtilisation;
    private List<TypeOperation> types;

    public Machine(int idMachine, String designation, BigDecimal coutHoraire, boolean disponible, boolean enPanne, boolean enUtilisation, List<TypeOperation> types) {
        this.idMachine = idMachine;
        this.designation = designation;
        this.coutHoraire = coutHoraire;
        this.disponible = disponible;
        this.enPanne = enPanne;
        this.enUtilisation = enUtilisation;
        this.types = types;
    }

    
    public Machine(String designation, BigDecimal coutHoraire) {
        this.idMachine = -1;
        this.designation = designation;
        this.coutHoraire = coutHoraire;
        this.disponible = true;
        this.enPanne = false;
        this.enUtilisation = false;
        this.types = new ArrayList<>();
    }


    public int getIdMachine() {
        return idMachine;
    }

    public void setIdMachine(int idMachine) {
        this.idMachine = idMachine;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public BigDecimal getCoutHoraire() {
        return coutHoraire;
    }

    public void setCoutHoraire(BigDecimal coutHoraire) {
        this.coutHoraire = coutHoraire;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean isEnPanne() {
        return enPanne;
    }

    public void setEnPanne(boolean enPanne) {
        this.enPanne = enPanne;
    }

    public boolean isEnUtilisation() {
        return enUtilisation;
    }

    public void setEnUtilisation(boolean enUtilisation) {
        this.enUtilisation = enUtilisation;
    }
    
    
    
    public boolean estUtilisable()
    {
        if (disponible == false) 
        {
        return false;   
        }
        
        if (enPanne == true) 
        {
        return false;   
        }
        
        if (enUtilisation == true)
        {
        return false;   
        }
         // ou comme ca return disponible && !enPanne && !enUtilisation;
        return true; 
    }
    
    public void ajouterType(TypeOperation type) 
    {
        this.types.add(type);
    }
    
    @Override
    public String toString() {
        return idMachine + " : " + designation + " (" + coutHoraire + " €/h)";
    }
    
}
