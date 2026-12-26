package fr.insa.toto.atelier;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.server.VaadinSession;

public class Menu extends AppLayout implements BeforeEnterObserver {
    static boolean admin() { return Boolean.TRUE.equals(VaadinSession.getCurrent().getAttribute("admin")); }

    public Menu() {
        SideNav nav = new SideNav();
        nav.addItem(new SideNavItem("Requêtes", "atelier/requetes"));
        for (String t : new String[]{"atelier", "produit", "gamme", "gamme_operation", "operation", "type_operation",
                "machine", "machine_type_operation", "poste", "operateur", "operateur_type_operation"})
            nav.addItem(new SideNavItem(t.replace('_', ' '), "atelier/t/" + t));
        addToNavbar(new DrawerToggle(), new H3("Atelier de Fabrication"));
        addToDrawer(nav);
    }

    @Override
    public void beforeEnter(BeforeEnterEvent e) {
        if (VaadinSession.getCurrent().getAttribute("admin") == null) e.forwardTo(Connexion.class);
    }
}
