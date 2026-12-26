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

public class Operation {
    private int idOperation;
    private String designation;
    private TypeOperation type;

    public Operation(int idOperation, String designation, TypeOperation type) {
        this.idOperation = idOperation;
        this.designation = designation;
        this.type = type;
    }

    public int getIdOperation() { return idOperation; }
    public void setIdOperation(int idOperation) { this.idOperation = idOperation; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public TypeOperation getType() { return type; }
    public void setType(TypeOperation type) { this.type = type; }

    public Operation(String designation, TypeOperation type) { this(-1, designation, type); }

    @Override
    public String toString() { return idOperation + " : " + designation + " (" + type.getLibelle() + ")"; }
}
