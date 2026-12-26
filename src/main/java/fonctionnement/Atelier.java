package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Atelier {
    private int idAtelier;
    private String nom, adresse;
    private final List<Produit> produits = new ArrayList<>();
    private final List<Machine> machines = new ArrayList<>();
    private final List<Poste> postes = new ArrayList<>();
    private final List<Operateur> operateurs = new ArrayList<>();

    public Atelier(int idAtelier, String nom, String adresse) {
        this.idAtelier = idAtelier;
        this.nom = nom;
        this.adresse = adresse;
    }

    public int getIdAtelier() { return idAtelier; }
    public String getNom() { return nom; }
    public String getAdresse() { return adresse; }
    public List<Produit> getProduits() { return produits; }
    public List<Machine> getMachines() { return machines; }
    public List<Poste> getPostes() { return postes; }
    public List<Operateur> getOperateurs() { return operateurs; }
    public int getNombreMachines() { return machines.size(); }

    /** Critere ignore s'il vaut null. */
    public List<Produit> rechercherProduits(String texte, TypeOperation type, BigDecimal coutMax) {
        return produits.stream()
                .filter(p -> texte == null || p.getDesignation().toLowerCase().contains(texte.toLowerCase()))
                .filter(p -> type == null || p.getGammes().stream().flatMap(g -> g.getEtapes().stream())
                        .anyMatch(e -> e.getOperation() != null && e.getOperation().getType() == type))
                .filter(p -> coutMax == null || p.getGammes().stream()
                        .anyMatch(g -> g.calculerCout().compareTo(coutMax) <= 0))
                .toList();
    }

    public List<Machine> machinesDisponibles(Operation o) {
        return machines.stream().filter(m -> m.estUtilisable() && m.peutRealiser(o)).toList();
    }

    public List<Operateur> operateursPour(Machine m) {
        return operateurs.stream().filter(o -> o.estMobilisable() && o.peutUtiliser(m)).toList();
    }

    public Poste creerPoste(int id, String libelle, List<Machine> choix) {
        Poste p = new Poste(id, libelle);
        choix.forEach(p::ajouter);
        postes.add(p);
        return p;
    }
}
