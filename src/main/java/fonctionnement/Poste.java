package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Poste extends equipement {
    private int idPoste;
    private final List<Machine> machines = new ArrayList<>();

    public Poste(int idPoste, String libelle) {
        super("P" + idPoste, libelle);
        this.idPoste = idPoste;
    }

    public int getIdPoste() { return idPoste; }
    public List<Machine> getMachines() { return machines; }
    public void ajouter(Machine m) { if (!machines.contains(m)) machines.add(m); }
    public void retirer(Machine m) { machines.remove(m); }

    /** Choix : toutes les machines du poste sont mobilisees. */
    @Override public BigDecimal getCoutHoraire() {
        return machines.stream().map(Machine::getCoutHoraire).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override public boolean estUtilisable() {
        return !machines.isEmpty() && machines.stream().allMatch(Machine::estUtilisable);
    }

    public void affichePoste() {
        System.out.println(getRefEquipement() + " " + getDesignation());
        machines.forEach(Machine::afficheMachine);
    }

    public void modifierPoste(Machine m, boolean ajout) { if (ajout) ajouter(m); else retirer(m); }

    public void supprimerPoste(Atelier a) { machines.clear(); a.getPostes().remove(this); }
}
