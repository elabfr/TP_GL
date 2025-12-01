package FFSSM;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SiteTest {

    @Test
    public void testSite() {
        Site s = new Site("Epave", "Belle épave");
        assertEquals("Epave", s.getNom());
        assertEquals("Belle épave", s.getDetails());
    }
}
