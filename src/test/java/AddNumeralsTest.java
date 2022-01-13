import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddNumeralsTest {

    RomanNumerals numerals = new RomanNumerals();

    @Test
    public void IPlusIShouldBeII() {

        assertEquals("II", numerals.addNumerals("I", "I"));
    }

    @Test
    public void MCXXVIII_Plus_MMDCCCLXXI_ShouldBe_MMMCMXCIX() {

        assertEquals("MMMCMXCIX", numerals.addNumerals("MCXXVIII", "MMDCCCLXXI"));
    }

}