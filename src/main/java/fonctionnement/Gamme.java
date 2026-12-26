
package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class Gamme {
    private int idGamme;
    private String libelle;

    public Gamme(int idGamme, String libelle) {
        this.idGamme = idGamme;
        this.libelle = libelle;
    }

    public int getIdGamme() { return idGamme; }
    public void setIdGamme(int idGamme) { this.idGamme = idGamme; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    private final List<EtapeGamme> etapes = new ArrayList<>();

    public void ajouterEtape(EtapeGamme e) { etapes.add(e); }
    public List<EtapeGamme> getEtapes() { return etapes; }

    public BigDecimal calculerCout() {
        BigDecimal total = BigDecimal.ZERO;
        for (EtapeGamme e : etapes) total = total.add(e.cout());
        return total;
    }

    public int calculerDuree() {
        int total = 0;
        for (EtapeGamme e : etapes) total += e.getDureeMinutes();
        return total;
    }
}
