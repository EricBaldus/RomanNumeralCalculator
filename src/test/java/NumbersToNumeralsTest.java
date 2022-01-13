import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumbersToNumeralsTest {

    private final RomanNumerals numerals = new RomanNumerals();

    @Test
    public void OneShouldBeI() {

        assertEquals("I", numerals.NumbersToNumerals(1));
    }

    @Test
    public void ThreeShouldBeIII() {

        assertEquals("III", numerals.NumbersToNumerals(3));
    }

    @Test
    public void FourShouldBeIV() {

        assertEquals("IV", numerals.NumbersToNumerals(4));
    }

    @Test
    public void FiveShouldBeV() {

        assertEquals("V", numerals.NumbersToNumerals(5));
    }

    @Test
    public void TenShouldBeX() {

        assertEquals("X", numerals.NumbersToNumerals(10));
    }

    @Test
    public void SeventeenShouldBeXVII() {

        assertEquals("XVII", numerals.NumbersToNumerals(17));
    }

    @Test
    public void TwentyShouldBeXX() {

        assertEquals("XX", numerals.NumbersToNumerals(20));
    }

    @Test
    public void ThirtyNineShouldBeXXXIX() {

        assertEquals("XXXIX", numerals.NumbersToNumerals(39));
    }

    @Test
    public void FortyOneShouldBeXLI() {

        assertEquals("XLI", numerals.NumbersToNumerals(41));
    }

    @Test
    public void FortySevenShouldBeXLVII() {

         assertEquals("XLVII", numerals.NumbersToNumerals(47));
    }

    @Test
    public void FiftyShouldBeL() {

        assertEquals("L", numerals.NumbersToNumerals(50));
    }

    @Test
    public void EightyNineShoudBeLXXXIX() {

        assertEquals("LXXXIX", numerals.NumbersToNumerals(89));
    }

    @Test
    public void NinetyNineShouldBeXCIX() {

        assertEquals("XCIX", numerals.NumbersToNumerals(99));
    }

    @Test
    public void n100ShouldBeC() {

        assertEquals("C", numerals.NumbersToNumerals(100));
    }

    @Test
    public void n399ShouldBeCCCXCIX() {

        assertEquals("CCCXCIX", numerals.NumbersToNumerals(399));
    }

    @Test
    public void n400ShouldBeCD() {

        assertEquals("CD", numerals.NumbersToNumerals(400));
    }

    @Test
    public void n499ShouldBeCDCIX() {

        assertEquals("CDXCIX", numerals.NumbersToNumerals(499));
    }

    @Test
    public void n500ShouldBeD() {

        assertEquals("D", numerals.NumbersToNumerals(500));
    }

    @Test
    public void n899ShouldBeDCCCXCIX() {

        assertEquals("DCCCXCIX", numerals.NumbersToNumerals(899));
    }

    @Test
    public void n850ShouldBeDCCCXCIX() {

        assertEquals("DCCCL", numerals.NumbersToNumerals(850));
    }

    @Test
    public void n1000ShouldBeM() {

        assertEquals("M", numerals.NumbersToNumerals(1000));
    }

    @Test
    public void n2000ShouldBeMM() {

        assertEquals("MM", numerals.NumbersToNumerals(2000));
    }

    @Test
    public void n3899ShouldBeMMMDCCCXCIX() {

        assertEquals("MMMDCCCXCIX", numerals.NumbersToNumerals(3899));
    }

    @Test
    public void n3900ShouldBeMMMCM() {

        assertEquals("MMMCM", numerals.NumbersToNumerals(3900));
    }

    @Test
    public void n3999ShouldBeMMMCMXCIX() {

        assertEquals("MMMCMXCIX", numerals.NumbersToNumerals(3999));
    }
}