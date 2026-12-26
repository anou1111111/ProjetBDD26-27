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
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Poste implements equipement {
    private int idPoste;
    private String libelle;

    public Poste(int idPoste, String libelle) {
        this.idPoste = idPoste;
        this.libelle = libelle;
    }

    public int getIdPoste() { return idPoste; }
    public void setIdPoste(int idPoste) { this.idPoste = idPoste; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    private final List<Machine> machines = new ArrayList<>();

    public void ajouter(Machine m) { machines.add(m); }
    public List<Machine> getMachines() { return machines; }
    @Override
    public String getDesignation() { return libelle; }
}
