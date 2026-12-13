package streamy.opacko;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Testy řešení opáčka: kontrolují přesně to, co má vyjít podle zadání. */
class OpackoTest {

    @Test
    void uloha1a_vyborne() {
        assertEquals(List.of(92, 100), Opacko.vyborne(Opacko.RESULTS));
    }

    @Test
    void uloha1b_prumer() {
        assertEquals(68.625, Opacko.prumerBodu(Opacko.RESULTS), 1e-9);
        assertEquals(0.0, Opacko.prumerBodu(List.of()), 1e-9);   // prázdný seznam
    }

    @Test
    void uloha1c_slovniHodnoceni() {
        assertEquals(List.of(
                "nedostatečně - 45", "dobře - 78", "výborně - 92", "dostatečně - 60",
                "nedostatečně - 30", "chvalitebně - 89", "výborně - 100", "dostatečně - 55"),
                Opacko.slovniHodnoceni(Opacko.RESULTS));
    }

    @Test
    void uloha1c_hranice() {
        assertEquals("dostatečně", Opacko.znamka(50));
        assertEquals("dobře", Opacko.znamka(65));
        assertEquals("chvalitebně", Opacko.znamka(80));
        assertEquals("výborně", Opacko.znamka(90));
    }

    @Test
    void uloha2() {
        assertEquals(List.of("Stream", "jazyce", "mocný", "nástroj."), Opacko.dlouhaSlova(Opacko.TEXT));
        assertEquals(List.of(6, 3, 1, 6, 4, 2, 5, 8), Opacko.delkySlov(Opacko.TEXT));
        assertEquals(List.of("STREAM", "JAZYCE", "JAVA", "MOCNÝ", "NÁSTROJ."), Opacko.velkaSlova(Opacko.TEXT));
    }

    @Test
    void uloha3() {
        assertEquals(List.of("Anna", "Petr", "Karel"), Opacko.unikatniJmena(Opacko.ENTRIES));
        assertEquals(Map.of("Anna", List.of("1234", "4321"), "Petr", List.of("6789"), "Karel", List.of("1357")),
                Opacko.cislaPodleJmena(Opacko.ENTRIES));
        assertEquals(3, Opacko.pocetLidi(Opacko.ENTRIES));
    }

    @Test
    void uloha4() {
        assertEquals(Optional.of(10), Opacko.prvniSudeVetsiNez5(Opacko.NUMBERS));
        assertTrue(Opacko.prvniSudeVetsiNez5(List.of(1, 3, 4)).isEmpty());   // nenalezeno
    }

    @Test
    void uloha5() {
        assertEquals(List.of("Algoritmy", "Java základy", "Testování"), Opacko.nazvyDlouhychKnih(Opacko.BOOKS));
        assertEquals(287.5, Opacko.prumerStran(Opacko.BOOKS), 1e-9);
    }

    @Test
    void uloha6() {
        assertEquals(List.of("Eva", "Tereza", "Marek", "Adam", "Radim", "Jan"), Opacko.podlePosledniho(Opacko.NAMES));
    }
}
