package FFSSM;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class PlongeurTest {

    @Test
    public void testAjoutLicenceEtLicenceValide() {
        Plongeur p = new Plongeur("123", "Dupont", "Jean", "Paris",
                "0102030405", LocalDate.of(1990,1,1),
                3, GroupeSanguin.APLUS);

        Club c = new Club(null, "ClubTest");

        Licence l1 = new Licence(p, "L1", LocalDate.of(2022,1,1), c);
        Licence l2 = new Licence(p, "L2", LocalDate.of(2023,1,1), c);

        p.ajouteLicence(l1);
        p.ajouteLicence(l2);

        assertEquals("L2", p.licenceValide(LocalDate.of(2023,6,1)).getNumero());
        assertNull(p.licenceValide(LocalDate.of(2025,1,1)));
    }

    @Test
    public void testSansLicence() {
        Plongeur p = new Plongeur("123","Dupont","Jean",
                "Paris","0102030405", LocalDate.of(1990,1,1),
                2, GroupeSanguin.BPLUS);

        assertNull(p.licenceValide(LocalDate.now()));
    }
}
