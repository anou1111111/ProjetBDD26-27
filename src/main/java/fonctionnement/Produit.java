package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Produit {
    private String codeProduit;
    private String designation;
    private final List<Gamme> gammes = new ArrayList<>();

    public Produit(String codeProduit, String designation) {
        this.codeProduit = codeProduit;
        this.designation = designation;
    }

    public String getCodeProduit() { return codeProduit; }
    public String getDesignation() { return designation; }
    public List<Gamme> getGammes() { return gammes; }
    public void ajouterGamme(Gamme g) { gammes.add(g); }
    public void retirerGamme(Gamme g) { gammes.remove(g); }

    /** Optimisation : la gamme la moins chere. */
    public Optional<Gamme> gammeLaMoinsChere() {
        return gammes.stream().min(Comparator.comparing(Gamme::calculerCout));
    }

    public Optional<Gamme> gammeLaPlusRapide() {
        return gammes.stream().min(Comparator.comparingInt(Gamme::calculerDuree));
    }

    public void afficheProduit() { System.out.println(codeProduit + " " + designation); }

    public void modifierProduit(String code, String designation) {
        this.codeProduit = code;
        this.designation = designation;
    }

    public void supprimerProduit(Atelier a) { a.getProduits().remove(this); }
}
