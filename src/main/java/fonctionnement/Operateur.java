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

public class Operateur {
    private int idOperateur;
    private String nom;
    private String prenom;
    private String adresse;
    private String email;
    private String tel;
    private boolean disponible;
    private boolean present;

    public Operateur(int idOperateur, String nom, String prenom, String adresse, String email, String tel, boolean disponible, boolean present) {
        this.idOperateur = idOperateur;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.email = email;
        this.tel = tel;
        this.disponible = disponible;
        this.present = present;
    }

    public int getIdOperateur() { return idOperateur; }
    public void setIdOperateur(int idOperateur) { this.idOperateur = idOperateur; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTel() { return tel; }
    public void setTel(String tel) { this.tel = tel; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public boolean isPresent() { return present; }
    public void setPresent(boolean present) { this.present = present; }

    public boolean estMobilisable() { return disponible && present; }
}
