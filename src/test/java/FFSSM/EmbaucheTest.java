package FFSSM;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class EmbaucheTest {

    @Test
    public void testCreationEmbauche() {
        Plongeur p = new Plongeur("45","Marc","Pierre","Lyon",
                "05050505", LocalDate.of(1980,1,1),
                4, GroupeSanguin.OPLUS);

        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 123);
        Club c = new Club(m, "Club");

        Embauche e = new Embauche(LocalDate.of(2023,1,1), m, c);

        assertEquals(LocalDate.of(2023,1,1), e.getDebut());
        assertEquals(c, e.getEmployeur());
        assertFalse(e.estTerminee());
    }

    @Test
    public void testTerminer() {
        Plongeur p = new Plongeur("45","Marc","Pierre","Lyon",
                "05050505", LocalDate.of(1980,1,1),
                4, GroupeSanguin.OPLUS);

        DiplomeDeMoniteur m = new DiplomeDeMoniteur(p, 123);
        Club c = new Club(m, "Club");

        Embauche e = new Embauche(LocalDate.of(2023,1,1), m, c);
        e.terminer(LocalDate.of(2023,5,1));

        assertTrue(e.estTerminee());
        assertEquals(LocalDate.of(2023,5,1), e.getFin());
    }
}
