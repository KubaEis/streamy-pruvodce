package streamy.prezentace;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static streamy.TestPomucky.radky;

// Testy úkolů z prezentace.
class PrezentaceTest {

    @Test
    void ukol1() {
        assertEquals(List.of("2", "4", "6", "8", "10"), radky(Prezentace::ukol1));
    }

    @Test
    void ukol2() {
        assertEquals(List.of("12", "15", "18"), radky(Prezentace::ukol2));
        assertEquals(List.of("15.0"), radky(Prezentace::ukol2b));
    }

    @Test
    void ukol3() {
        assertEquals(List.of("4", "4", "5", "4", "3", "6"), radky(Prezentace::ukol3));
        assertEquals(List.of("[ANNA, PETR, KAREL, ADAM, TEREZA]"), radky(Prezentace::ukol3b));
    }

    @Test
    void ukol4() {
        assertEquals(List.of("[A, P, K, A, E, T]"), radky(Prezentace::ukol4));
        assertEquals(List.of("Anna, Petr, Karel, Adam, Eva, Tereza"), radky(Prezentace::ukol4b));
    }

    @Test
    void ukol5() {
        assertEquals(List.of("2"), radky(Prezentace::ukol5));
        assertEquals(List.of("true"), radky(Prezentace::ukol5b));
    }

    @Test
    void ukol6() {
        assertEquals(List.of("Anna"), radky(Prezentace::ukol6));
        assertEquals(List.of("Anna", "Petr", "Karel"), radky(Prezentace::ukol6b));
    }

    @Test
    void zaverecnyUkol() {
        assertEquals(List.of("Jan", "Anna", "Adam", "Karel", "Marek", "Zuzana"), radky(Prezentace::zaverecnyUkol));
        assertEquals(List.of("dospělí: 7, nedospělí: 3",
                "{false=[Petr, Eva, Lucie], true=[Anna, Karel, Jan, Tereza, Adam, Marek, Zuzana]}"),
                radky(Prezentace::zaverecnyRozdeleni));
        assertEquals(List.of("{10=[Petr, Eva, Tereza, Lucie], 20=[Anna, Zuzana], 30=[Karel, Marek], 40=[Jan], 50=[Adam]}"),
                radky(Prezentace::zaverecnyDekady));
    }
}
