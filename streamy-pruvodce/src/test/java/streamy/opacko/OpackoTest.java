package streamy.opacko;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static streamy.TestPomucky.radky;

// Testy kontrolují výpis jednotlivých úloh opáčka (řádek po řádku).
class OpackoTest {

    @Test
    void uloha1() {
        assertEquals(List.of(
                "===== Úloha 1: Hodnocení testu =====",
                "Úloha 1a:", "92", "100",
                "Úloha 1b: 68.625",
                "Úloha 1c:",
                "nedostatečně - 45", "dobře - 78", "výborně - 92", "dostatečně - 60",
                "nedostatečně - 30", "chvalitebně - 89", "výborně - 100", "dostatečně - 55"),
                radky(Opacko::uloha1));
    }

    @Test
    void uloha2() {
        assertEquals(List.of(
                "===== Úloha 2: Textová transformace =====",
                "Úloha 2a:", "Stream", "jazyce", "mocný", "nástroj.",
                "Úloha 2b: [6, 3, 1, 6, 4, 2, 5, 8]",
                "Úloha 2c: [STREAM, JAZYCE, JAVA, MOCNÝ, NÁSTROJ.]"),
                radky(Opacko::uloha2));
    }

    @Test
    void uloha3() {
        assertEquals(List.of(
                "===== Úloha 3: Telefonní seznam =====",
                "Úloha 3a: [Anna, Petr, Karel]",
                "Úloha 3b: {Anna=[1234, 4321], Petr=[6789], Karel=[1357]}",
                "Úloha 3c: 3"),
                radky(Opacko::uloha3));
    }

    @Test
    void uloha4() {
        assertEquals(List.of(
                "===== Úloha 4: Práce s Optional =====",
                "Úloha 4a: Optional[10]",
                "Úloha 4b:", "20"),
                radky(Opacko::uloha4));
    }

    @Test
    void uloha5() {
        assertEquals(List.of(
                "===== Úloha 5: Knihy v knihovně =====",
                "Úloha 5a:", "Algoritmy", "Java základy", "Testování",
                "Úloha 5b: 287.5"),
                radky(Opacko::uloha5));
    }

    @Test
    void uloha6() {
        assertEquals(List.of(
                "===== Úloha 6 (bonus): Jména podle posledního písmene =====",
                "Úloha 6: [Eva, Tereza, Marek, Adam, Radim, Jan]"),
                radky(Opacko::uloha6));
    }
}
