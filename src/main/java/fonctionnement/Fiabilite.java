package fonctionnement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/** Etape 3 : fiabilite = temps de marche / temps d'ouverture (06h00 - 20h00). */
public class Fiabilite {
    private static final java.time.LocalTime OUVERTURE = java.time.LocalTime.of(6, 0);
    private static final java.time.LocalTime FERMETURE = java.time.LocalTime.of(20, 0);
    private static final java.time.format.DateTimeFormatter FORMAT =
            java.time.format.DateTimeFormatter.ofPattern("ddMMyyyy HH:mm");

    /** Lignes du fichier : date heure machine A|D operateur cause. Resultat trie par fiabilite decroissante. */
    public static LinkedHashMap<String, Double> calculer(List<String> lignes,
            java.time.LocalDate debut, java.time.LocalDate fin) {
        Map<String, java.time.LocalDateTime> arrets = new HashMap<>();
        Map<String, Long> pannes = new HashMap<>();
        for (String ligne : lignes) {
            String[] c = ligne.trim().replaceAll("\\s*:\\s*", ":").split("\\s+");
            if (c.length < 4 || !c[0].matches("\\d{8}")) continue;
            var instant = java.time.LocalDateTime.parse(c[0] + " " + c[1], FORMAT);
            pannes.putIfAbsent(c[2], 0L);
            if (c[3].equals("A")) arrets.putIfAbsent(c[2], instant);
            else if (arrets.containsKey(c[2]))
                pannes.merge(c[2], minutes(arrets.remove(c[2]), instant, debut, fin), Long::sum);
        }
        // arret jamais termine : compte jusqu'a la fin de la periode
        arrets.forEach((m, d) -> pannes.merge(m, minutes(d, fin.atTime(FERMETURE), debut, fin), Long::sum));

        double total = (java.time.temporal.ChronoUnit.DAYS.between(debut, fin) + 1)
                * java.time.Duration.between(OUVERTURE, FERMETURE).toMinutes();
        var resultat = new LinkedHashMap<String, Double>();
        pannes.entrySet().stream().sorted(Map.Entry.comparingByValue())
                .forEach(e -> resultat.put(e.getKey(), 1 - e.getValue() / total));
        return resultat;
    }

    /** Minutes d'arret pendant les heures d'ouverture de la periode. */
    private static long minutes(java.time.LocalDateTime a, java.time.LocalDateTime d,
            java.time.LocalDate debut, java.time.LocalDate fin) {
        long total = 0;
        for (var jour = debut; !jour.isAfter(fin); jour = jour.plusDays(1)) {
            var de = a.isAfter(jour.atTime(OUVERTURE)) ? a : jour.atTime(OUVERTURE);
            var jusque = d.isBefore(jour.atTime(FERMETURE)) ? d : jour.atTime(FERMETURE);
            if (jusque.isAfter(de)) total += java.time.Duration.between(de, jusque).toMinutes();
        }
        return total;
    }
}
