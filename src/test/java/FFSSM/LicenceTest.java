package FFSSM;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class LicenceTest {

    @Test
    public void testValidite() {
        Plongeur p = new Plongeur("111","Test","Plongeur",
                "Paris","000", LocalDate.of(1990,1,1),
                1, GroupeSanguin.APLUS);
        Club c = new Club(null, "Club");

        Licence l = new Licence(p, "ABC", LocalDate.of(2023,1,1), c);

        assertTrue(l.estValide(LocalDate.of(2023,5,1)));
        assertTrue(l.estValide(LocalDate.of(2024,1,1))); // dernier jour
        assertFalse(l.estValide(LocalDate.of(2024,1,2))); // expirée
    }
}
