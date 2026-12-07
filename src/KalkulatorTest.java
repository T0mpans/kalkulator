import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void przeliczNaSystemDziesietnyJezeliZSystemuDwojkowego() {
        Assertions.assertEquals(22,Kalkulator.przeliczNaSystemDziesietny("10110", 2));
    }

    @Test
    void przeliczZSystemuDziesietnegoJezeliZSystemuDziesietnego() {
        Assertions.assertEquals(25, Kalkulator.przeliczNaSystemDziesietny("25", 10));
    }
    @Test
    void przeliczNaSystemDziesietnyJezeliZSystemuSzesnastkowego() {
        Assertions.assertEquals(162, Kalkulator.przeliczNaSystemDziesietny("A2", 16));
    }

    @Test
    void przeliczZSystemuDziesietnegoJezeliNaSystemDwojkowy() {
        Assertions.assertEquals("10110", Kalkulator.przeliczZSystemuDziesietnego(22, 2));
    }
    @Test
    void przeliczZSystemuDziesietnegoJezeliNaSystemDziesietny() {
        Assertions.assertEquals("25", Kalkulator.przeliczZSystemuDziesietnego(25, 10));
    }
    @Test
    void przeliczZSystemuDziesietnegoJezeliNaSystemSzesnastkowy() {
        Assertions.assertEquals("A2", Kalkulator.przeliczZSystemuDziesietnego(162, 16));
    }
}