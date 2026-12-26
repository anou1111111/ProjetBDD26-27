package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Gamme {
    private int idGamme;
    private String libelle;
    private final List<EtapeGamme> etapes = new ArrayList<>();

    public Gamme(int idGamme, String libelle) {
        this.idGamme = idGamme;
        this.libelle = libelle;
    }

    public static Gamme creerGamme(Produit p, int id, String libelle) {
        Gamme g = new Gamme(id, libelle);
        p.ajouterGamme(g);
        return g;
    }

    public void modifierGamme(String libelle) { this.libelle = libelle; }
    public void supprimerGamme(Produit p) { p.retirerGamme(this); }

    public void ajouterEtape(EtapeGamme e) {
        etapes.add(e);
        etapes.sort(Comparator.comparingInt(EtapeGamme::getNumOrdre));
    }

    public void retirerEtape(EtapeGamme e) { etapes.remove(e); }
    public int getIdGamme() { return idGamme; }
    public String getRefGamme() { return "G" + idGamme; }
    public String getLibelle() { return libelle; }
    public List<EtapeGamme> getEtapes() { return etapes; }

    public List<equipement> getListeEquipements() {
        return etapes.stream().map(EtapeGamme::getEquipement).filter(Objects::nonNull).distinct().toList();
    }

    public void afficheGamme() {
        System.out.println(getRefGamme() + " " + libelle);
        getListeEquipements().forEach(e -> System.out.println("  " + e.getDesignation()));
    }

    public BigDecimal calculerCout() {
        return etapes.stream().map(EtapeGamme::cout).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int calculerDuree() { return etapes.stream().mapToInt(EtapeGamme::getDureeMinutes).sum(); }

    public float coutGamme() { return calculerCout().floatValue(); }
    /** En heures. */
    public float dureeGamme() { return calculerDuree() / 60f; }
}
