package fr.insa.toto.atelier;

import fonctionnement.*;
import java.math.BigDecimal;
import java.util.*;

/** Lit la base et construit les objets Java : les recherches et calculs sont faits par les classes. */
class Chargement {
    final Atelier atelier = new Atelier(1, "Atelier", "");
    final Map<Integer, TypeOperation> types = new LinkedHashMap<>();
    final Map<Integer, Operation> operations = new LinkedHashMap<>();
    final Map<Integer, Gamme> gammes = new LinkedHashMap<>();

    Chargement() {
        for (var l : lire("type_operation")) types.put(id(l, "id"), new TypeOperation(id(l, "id"), txt(l, "libelle")));
        for (var l : lire("operation"))
            operations.put(id(l, "id"), new Operation(id(l, "id"), txt(l, "designation"), types.get(id(l, "idTypeOperation"))));
        Map<Integer, Machine> machines = new HashMap<>();
        for (var l : lire("machine")) {
            Machine m = new Machine(txt(l, "designation"), (BigDecimal) l.get("coutHoraire"));
            m.setIdMachine(id(l, "id"));
            m.setDisponible((Boolean) l.get("disponible"));
            m.setEnPanne((Boolean) l.get("enPanne"));
            m.setEnUtilisation((Boolean) l.get("enUtilisation"));
            machines.put(id(l, "id"), m);
            atelier.getMachines().add(m);
        }
        for (var l : lire("machine_type_operation"))
            machines.get(id(l, "idMachine")).ajouterType(types.get(id(l, "idTypeOperation")));
        Map<Integer, Operateur> operateurs = new HashMap<>();
        for (var l : lire("operateur")) {
            Operateur o = new Operateur(id(l, "id"), txt(l, "nom"), txt(l, "prenom"), txt(l, "adresse"), txt(l, "email"), txt(l, "tel"));
            o.setDisponible((Boolean) l.get("disponible"));
            o.setPresent((Boolean) l.get("present"));
            operateurs.put(id(l, "id"), o);
            atelier.getOperateurs().add(o);
        }
        for (var l : lire("operateur_type_operation"))
            operateurs.get(id(l, "idOperateur")).ajouterCompetence(types.get(id(l, "idTypeOperation")));
        Map<Integer, Produit> produits = new HashMap<>();
        for (var l : lire("produit")) {
            Produit p = new Produit("PR" + id(l, "id"), txt(l, "designation"));
            produits.put(id(l, "id"), p);
            atelier.getProduits().add(p);
        }
        for (var l : lire("gamme")) {
            Gamme g = new Gamme(id(l, "id"), txt(l, "libelle"));
            gammes.put(id(l, "id"), g);
            produits.get(id(l, "idProduit")).ajouterGamme(g);
        }
        for (var l : lire("gamme_operation"))
            gammes.get(id(l, "idGamme")).ajouterEtape(new EtapeGamme(id(l, "numOrdre"), id(l, "dureeMinutes"),
                    operations.get(id(l, "idOperation")), l.get("idMachine") == null ? null : machines.get(id(l, "idMachine"))));
    }

    private static List<Map<String, Object>> lire(String table) { return Donnees.lignes(table); }
    private static int id(Map<String, Object> l, String c) { return ((Number) l.get(c)).intValue(); }
    private static String txt(Map<String, Object> l, String c) { return Objects.toString(l.get(c), ""); }
}
