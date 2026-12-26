package fr.insa.toto.atelier;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.server.VaadinSession;

public class Menu extends AppLayout {
    static boolean admin() { return Boolean.TRUE.equals(VaadinSession.getCurrent().getAttribute("admin")); }

    public Menu() {
        Db.initialiser();
        Span profil = new Span(admin() ? "Profil Admin" : "Profil Standard · consultation");
        profil.getStyle().set("background", admin() ? "#1565c0" : "#e6a019").set("color", admin() ? "white" : "black")
                .set("padding", "6px 14px").set("border-radius", "20px").set("margin-left", "auto").set("margin-right", "12px");
        java.util.Map<Object, Object> ateliers = new java.util.LinkedHashMap<>();
        for (var a : Db.lire("SELECT id, nom FROM at_atelier")) ateliers.put(a.get("id"), a.get("nom"));
        var choix = new com.vaadin.flow.component.combobox.ComboBox<Object>();
        choix.setItems(ateliers.keySet());
        choix.setItemLabelGenerator(k -> String.valueOf(ateliers.get(k)));
        choix.setValue(Donnees.atelierCourant());
        choix.addValueChangeListener(e -> {
            if (e.getValue() == null) return;
            VaadinSession.getCurrent().setAttribute("atelier", e.getValue());
            com.vaadin.flow.component.UI.getCurrent().getPage().reload();
        });
        addToNavbar(new DrawerToggle(), new H3("Atelier de Fabrication"), profil, choix);

        SideNav nav = new SideNav();
        ajouter(nav, "Accueil", "atelier", VaadinIcon.HOME);
        ajouter(nav, "Produits", "atelier/t/produit", VaadinIcon.PACKAGE);
        ajouter(nav, "Gammes", "atelier/t/gamme", VaadinIcon.LIST_OL);
        ajouter(nav, "Opérations", "atelier/t/operation", VaadinIcon.TOOLS);
        ajouter(nav, "Types d'opérations", "atelier/t/type_operation", VaadinIcon.TAGS);
        ajouter(nav, "Machines", "atelier/t/machine", VaadinIcon.COGS);
        ajouter(nav, "Postes", "atelier/t/poste", VaadinIcon.GRID_BIG);
        ajouter(nav, "Opérateurs", "atelier/t/operateur", VaadinIcon.USERS);
        ajouter(nav, "Requêtes", "atelier/requetes", VaadinIcon.SEARCH);
        ajouter(nav, "Fiabilité", "atelier/fiabilite", VaadinIcon.CHART);
        ajouter(nav, "Espace opérateur", "atelier/operateur", VaadinIcon.USER);
        if (admin()) {
            ajouter(nav, "Étapes des gammes", "atelier/t/gamme_operation", VaadinIcon.LINES_LIST);
            ajouter(nav, "Capacités des machines", "atelier/t/machine_type_operation", VaadinIcon.LINK);
            ajouter(nav, "Compétences", "atelier/t/operateur_type_operation", VaadinIcon.ACADEMY_CAP);
            ajouter(nav, "Atelier", "atelier/t/atelier", VaadinIcon.FACTORY);
        }
        addToDrawer(nav);
    }

    private void ajouter(SideNav nav, String nom, String chemin, VaadinIcon icone) {
        nav.addItem(new SideNavItem(nom, chemin, icone.create()));
    }
}
