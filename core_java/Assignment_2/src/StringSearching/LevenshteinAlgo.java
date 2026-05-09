package StringSearching;

import java.util.Arrays;
import java.util.Scanner;

public class LevenshteinAlgo {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String[] database = {"Ahmedabad", "Surat", "Vadodara",
                "Rajkot", "Bhavnagar", "Jamnagar", "Junagadh",
                "Gandhinagar", "Anand", "Morbi"};

        System.out.print("Enter Your City: ");
        String input = scanner.nextLine();

        for (String word : database) {
            System.out.println("Distance with " + word + " : " + minDistance(input, word));
        }

    }

    public static int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        return calculator(word1, word2, 0, 0);
    }

    public static int calculator(String s, String t, int si, int ti) {
        if (si == s.length()) {
            return (t.length() - ti);
        }
        if (ti == t.length()) {
            return (s.length() - si);
        }

        if (s.charAt(si) == t.charAt(ti)) {
            return calculator(s, t, si + 1, ti + 1);
        }

        return Math.min(
                calculator(s, t, si + 1, ti + 1),
                Math.min(
                        calculator(s, t, si, ti + 1),
                        calculator(s, t, si + 1, ti)))
                + 1;
    }

}


