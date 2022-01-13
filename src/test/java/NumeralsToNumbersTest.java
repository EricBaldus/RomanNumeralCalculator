import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumeralsToNumbersTest {

    private final RomanNumerals numerals = new RomanNumerals();

    @Test
    public void TestStandAloneNumerals() {

        assertEquals(1, numerals.NumeralsToNumbers("I"));
        assertEquals(5, numerals.NumeralsToNumbers("V"));
        assertEquals(10, numerals.NumeralsToNumbers("X"));
        assertEquals(50, numerals.NumeralsToNumbers("L"));
        assertEquals(100, numerals.NumeralsToNumbers("C"));
        assertEquals(1000, numerals.NumeralsToNumbers("M"));
    }

    @Test
    public void III_3() {

        assertEquals(3, numerals.NumeralsToNumbers("III"));
    }

    @Test
    public void IV_4() {

        assertEquals(4, numerals.NumeralsToNumbers("IV"));
    }

    @Test
    public void IX_9() {

        assertEquals(9, numerals.NumeralsToNumbers("IX"));
    }

    @Test
    public void XVII_17() {

        assertEquals(17, numerals.NumeralsToNumbers("XVII"));
    }

    @Test
    public void XX_20() {

        assertEquals(20, numerals.NumeralsToNumbers("XX"));
    }

    @Test
    public void XXXIX_39() {

        assertEquals(39, numerals.NumeralsToNumbers("XXXIX"));

        //need to compare every individual character - not a running total
    }

    @Test
    public void CCCXCIX_399() {

        assertEquals(399, numerals.NumeralsToNumbers("CCCXCIX"));
    }

    @Test
    public void MMMCMXCIX_3999() {

        assertEquals(3999, numerals.NumeralsToNumbers("MMMCMXCIX"));
    }
}
