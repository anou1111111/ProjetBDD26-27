
package fonctionnement;
import java.math.BigDecimal;

/**
 *
 * @author Anais
 */
public class Gamme {
    private int idGamme;
    private String libelle;

    public Gamme(int idGamme, String libelle) {
        this.idGamme = idGamme;
        this.libelle = libelle;
    }

    public int getIdGamme() {
        return idGamme;
    }

    public void setIdGamme(int idGamme) {
        this.idGamme = idGamme;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    
    public BigDecimal calculerCout()
    {
    
        return ;
    }
    
    public int calculerDuree(){
        
        return;
    }

}
