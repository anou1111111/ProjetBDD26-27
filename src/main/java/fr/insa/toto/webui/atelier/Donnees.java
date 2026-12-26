package fr.insa.toto.atelier;

import com.vaadin.flow.server.VaadinSession;
import java.util.*;
import java.util.stream.Collectors;

/** Ne renvoie que les lignes de l'atelier choisi. */
class Donnees {
    static int atelierCourant() {
        Object a = VaadinSession.getCurrent().getAttribute("atelier");
        return a == null ? 1 : (Integer) a;
    }

    static List<Map<String, Object>> lignes(String table) {
        var toutes = Db.lire("SELECT * FROM at_" + table);
        return switch (table) {
            case "machine", "poste", "produit", "operateur" -> toutes.stream()
                    .filter(l -> Objects.equals(l.get("idAtelier"), atelierCourant())).toList();
            case "gamme" -> filtrer(toutes, "idProduit", "produit");
            case "gamme_operation" -> filtrer(toutes, "idGamme", "gamme");
            case "machine_type_operation" -> filtrer(toutes, "idMachine", "machine");
            case "operateur_type_operation" -> filtrer(toutes, "idOperateur", "operateur");
            default -> toutes;
        };
    }

    private static List<Map<String, Object>> filtrer(List<Map<String, Object>> l, String cle, String parent) {
        var ids = lignes(parent).stream().map(p -> p.get("id")).collect(Collectors.toSet());
        return l.stream().filter(x -> ids.contains(x.get(cle))).toList();
    }
}
