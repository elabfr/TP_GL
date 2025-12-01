package FFSSM;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ClubTest {

    @Test
    public void testOrganisePlongee() {
        Club c = new Club(null, "ClubTest");
        Plongeur p = new Plongeur("123", "Nom", "Prenom", "Adresse", "Tel",
                LocalDate.of(1990,1,1), 2, GroupeSanguin.APLUS);

        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 100);
        Site s = new Site("Site1", "Details");

        Plongee pl = new Plongee(s, m, LocalDate.now(), 10, 30);

        c.organisePlongee(pl);

        assertTrue(c.getPlongeesOrganisees().contains(pl));
    }

    @Test
    public void testPlongeesNonConformes() {
        Club c = new Club(null, "ClubTest");
        Site s = new Site("Site2", "Details2");

        Plongeur p = new Plongeur("123", "Nom", "Prenom", "Adresse", "Tel",
                LocalDate.of(1990,1,1), 2, GroupeSanguin.APLUS);
        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 200);

        // Plongée non conforme (licence invalide)
        Plongee pl1 = new Plongee(s, m, LocalDate.of(2025,1,1), 20, 40);
        pl1.ajouteParticipant(p);

        // Licence délivrée en 2024 => valide pour 1 an à compter du 2024/07/01
        Licence l = new Licence(p, "L1", LocalDate.of(2024,7,1), c);
        p.ajouteLicence(l);

        // Plongée conforme (licence valide)
        Plongee pl2 = new Plongee(s, m, LocalDate.of(2024,8,1), 20, 40);
        pl2.ajouteParticipant(p);

        c.organisePlongee(pl1);
        c.organisePlongee(pl2);

        assertTrue(c.plongeesNonConformes().contains(pl1));
        assertFalse(c.plongeesNonConformes().contains(pl2));
    }
}
