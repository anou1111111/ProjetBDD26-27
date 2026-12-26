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

public class EtapeGamme {
    private int numOrdre;
    private int dureeMinutes;

    public EtapeGamme(int numOrdre, int dureeMinutes) {
        this.numOrdre = numOrdre;
        this.dureeMinutes = dureeMinutes;
    }

    public int getNumOrdre() { return numOrdre; }
    public void setNumOrdre(int numOrdre) { this.numOrdre = numOrdre; }
    public int getDureeMinutes() { return dureeMinutes; }
    public void setDureeMinutes(int dureeMinutes) { this.dureeMinutes = dureeMinutes; }

    private Operation operation;
    private Machine machine; // null si aucune machine prevue

    public EtapeGamme(int numOrdre, int dureeMinutes, Operation operation, Machine machine) {
        this(numOrdre, dureeMinutes);
        this.operation = operation;
        this.machine = machine;
    }

    public Operation getOperation() { return operation; }
    public Machine getMachine() { return machine; }

    /** cout = cout horaire x duree / 60 */
    public BigDecimal cout() {
        if (machine == null) return BigDecimal.ZERO;
        return machine.getCoutHoraire().multiply(BigDecimal.valueOf(dureeMinutes))
                .divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
    }
}