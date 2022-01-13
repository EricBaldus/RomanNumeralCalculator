import java.util.HashMap;
import java.util.Map;

public class RomanNumerals {

    public String NumbersToNumerals(int input) {

        String numerals = "I".repeat(Math.max(0, input));

        numerals = numerals.replace("IIIII", "V");
        numerals = numerals.replace("IIII", "IV");
        numerals = numerals.replace("VV", "X");
        numerals = numerals.replace("VIV", "IX");
        numerals = numerals.replace("XXXXX", "L");
        numerals = numerals.replace("LXXXX", "XC");
        numerals = numerals.replace("XXXX", "XL");
        numerals = numerals.replace("LL", "C");
        numerals = numerals.replace("CCCCC", "D");
        numerals = numerals.replace("CCCC", "CD");
        numerals = numerals.replace("CDC", "D");
        numerals = numerals.replace("DD", "M");
        numerals = numerals.replace("DCD", "CM");

        return numerals;
    }

    public int NumeralsToNumbers(String input) {

        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int result = map.get(input.charAt(0));
        int previousNumber = result;

        for (int i = 1; i < input.length(); i++) {

            int currentNumber = map.get(input.charAt(i));

            if (currentNumber <= previousNumber) {
                result += currentNumber;
            }
            else {
                result += (currentNumber - (previousNumber * 2));
            }
            previousNumber = map.get(input.charAt(i));
        }
        return result;
    }

    public String addNumerals(String firstNumerals, String secondNumerals) {

        RomanNumerals numerals = new RomanNumerals();

        int number = numerals.NumeralsToNumbers(firstNumerals) + numerals.NumeralsToNumbers(secondNumerals);

        return numerals.NumbersToNumerals(number);
    }
}