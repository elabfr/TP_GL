package FFSSM;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PlongeeTest {

    @Test
    public void testPlongeeConforme() {
        Site s = new Site("Epave", "Belle épave");
        Plongeur p = new Plongeur("12","Dupont","Paul","Nice",
                "0600000000", LocalDate.of(1990,1,1),
                3, GroupeSanguin.APLUS);
        Club c = new Club(null, "ClubTest");

        Licence lic = new Licence(p, "L", LocalDate.of(2023,1,1), c);
        p.ajouteLicence(lic);

        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 888);

        Plongee pl = new Plongee(s, m, LocalDate.of(2023,7,1), 20, 40);
        pl.ajouteParticipant(p);

        assertTrue(pl.estConforme());
    }

    @Test
    public void testPlongeeNonConforme() {
        Site s = new Site("Grotte", "Souterrain");
        Plongeur p = new Plongeur("12","Dupont","Paul","Nice",
                "0600000000", LocalDate.of(1990,1,1),
                3, GroupeSanguin.APLUS);

        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 999);

        Plongee pl = new Plongee(s, m, LocalDate.of(2025,1,1), 20, 40);
        pl.ajouteParticipant(p);

        assertFalse(pl.estConforme());
    }
}
