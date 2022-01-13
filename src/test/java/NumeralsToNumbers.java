import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumeralsToNumbers {

    private RomanNumerals numerals = new RomanNumerals();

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
    public void MMMCMXCIX_3999() {

        assertEquals(3999, numerals.NumeralsToNumbers("MMMCMXCIX"));
    }

//
//    @Test
//    public void FortyOneShouldBeXLI() {
//
//        assertEquals("XLI", numerals.NumbersToNumerals(41));
//    }
//
//    @Test
//    public void FortySevenShouldBeXLVII() {
//
//        assertEquals("XLVII", numerals.NumbersToNumerals(47));
//    }
//
//    @Test
//    public void FiftyShouldBeL() {
//
//        assertEquals("L", numerals.NumbersToNumerals(50));
//    }
//
//    @Test
//    public void EightyNineShoudBeLXXXIX() {
//
//        assertEquals("LXXXIX", numerals.NumbersToNumerals(89));
//    }
//
//    @Test
//    public void NinetyNineShouldBeXCIX() {
//
//        assertEquals("XCIX", numerals.NumbersToNumerals(99));
//    }
//
//    @Test
//    public void n100ShouldBeC() {
//
//        assertEquals("C", numerals.NumbersToNumerals(100));
//    }
//
//    @Test
//    public void n399ShouldBeCCCXCIX() {
//
//        assertEquals("CCCXCIX", numerals.NumbersToNumerals(399));
//    }
//
//    @Test
//    public void n400ShouldBeCD() {
//
//        assertEquals("CD", numerals.NumbersToNumerals(400));
//    }
//
//    @Test
//    public void n499ShouldBeCDCIX() {
//
//        assertEquals("CDXCIX", numerals.NumbersToNumerals(499));
//    }
//
//    @Test
//    public void n500ShouldBeD() {
//
//        assertEquals("D", numerals.NumbersToNumerals(500));
//    }
//
//    @Test
//    public void n899ShouldBeDCCCXCIX() {
//
//        assertEquals("DCCCXCIX", numerals.NumbersToNumerals(899));
//    }
//
//    @Test
//    public void n850ShouldBeDCCCXCIX() {
//
//        assertEquals("DCCCL", numerals.NumbersToNumerals(850));
//    }
//
//    @Test
//    public void n1000ShouldBeM() {
//
//        assertEquals("M", numerals.NumbersToNumerals(1000));
//    }
//
//    @Test
//    public void n2000ShouldBeMM() {
//
//        assertEquals("MM", numerals.NumbersToNumerals(2000));
//    }
//
//    @Test
//    public void n3899ShouldBeMMMDCCCXCIX() {
//
//        assertEquals("MMMDCCCXCIX", numerals.NumbersToNumerals(3899));
//    }
//
//    @Test
//    public void n3900ShouldBeMMMCM() {
//
//        assertEquals("MMMCM", numerals.NumbersToNumerals(3900));
//    }
//
//    @Test
//    public void n3999ShouldBeMMMCMXCIX() {
//
//        assertEquals("MMMCMXCIX", numerals.NumbersToNumerals(3999));
//    }

}