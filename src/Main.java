import java.util.*;

public class Main {

    static long silniaIter(int n) {
        long wynik = 1;
        for (int i = 1; i <= n; i++) wynik *= i;
        return wynik;
    }

    static long silniaRek(int n) {
        if (n <= 1) return 1;
        return n * silniaRek(n - 1);
    }

    static long fibIter(int n) {
        if (n == 0) return 1;
        if (n == 1) return 2;
        long a = 1, b = 2;
        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }

    static long fibRek(int n) {
        if (n == 0) return 1;
        if (n == 1) return 2;
        return fibRek(n - 1) + fibRek(n - 2);
    }

    static int strpos(String text, char z) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == z) return i;
        }
        return -1;
    }

    static String flipCase(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLowerCase(c))
                sb.append(Character.toUpperCase(c));
            else if (Character.isUpperCase(c))
                sb.append(Character.toLowerCase(c));
            else
                sb.append(c);
        }
        return sb.toString();
    }

    static boolean startsWith(String str1, String str2) {
        if (str2.length() > str1.length()) return false;
        return str1.substring(0, str2.length()).equals(str2);
    }

    static int strToInt(String str) {
        if (str == null || str.isEmpty()) return 0;
        str = str.trim();
        if (str.isEmpty()) return 0;

        int i = 0;
        boolean neg = false;
        if (str.charAt(0) == '-' || str.charAt(0) == '+') {
            neg = str.charAt(0) == '-';
            i++;
        }

        long wynik = 0;
        while (i < str.length() && Character.isDigit(str.charAt(i))) {
            wynik = wynik * 10 + (str.charAt(i) - '0');
            i++;
        }

        if (i < str.length() && (str.charAt(i) == 'e' || str.charAt(i) == 'E')) {
            i++;
            boolean expNeg = false;
            if (i < str.length() && (str.charAt(i) == '-' || str.charAt(i) == '+')) {
                expNeg = str.charAt(i) == '-';
                i++;
            }
            int exp = 0;
            while (i < str.length() && Character.isDigit(str.charAt(i))) {
                exp = exp * 10 + (str.charAt(i) - '0');
                i++;
            }
            if (!expNeg) {
                for (int j = 0; j < exp; j++) {
                    wynik *= 10;
                }
            }
        }

        if (i == 0 || (i == 1 && (str.charAt(0) == '-' || str.charAt(0) == '+'))) return 0;
        return (int) (neg ? -wynik : wynik);
    }

    static boolean startsWithNumber(String s) {
        if (s == null) return false;
        s = s.trim();
        if (s.isEmpty()) return false;
        int i = 0;
        if (s.charAt(0) == '+' || s.charAt(0) == '-') i++;
        return i < s.length() && Character.isDigit(s.charAt(i));
    }

    static int strfind(String gdzie, String co) {
        if (co.isEmpty()) return 0;
        if (gdzie.length() < co.length()) return -1;
        for (int i = 0; i <= gdzie.length() - co.length(); i++) {
            if (gdzie.substring(i, i + co.length()).equals(co))
                return i;
        }
        return -1;
    }

    static int wordCount(String text) {
        if (text == null) return 0;
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return 0;
        String[] slowa = trimmed.split("\\s+");
        return slowa.length;
    }

    static String[] podzielNaSlowa(String tekst) {
        if (tekst == null) return new String[0];
        if (tekst.trim().isEmpty()) return new String[0];
        return tekst.trim().split("\\s+");
    }

    static int strFindAndCount(String gdzie, String co) {
        if (gdzie == null || co == null) return 0;
        if (co.isEmpty()) return 0;
        int count = 0;
        int start = 0;
        while (start <= gdzie.length() - co.length()) {
            int idx = strfind(gdzie.substring(start), co);
            if (idx == -1) break;
            count++;
            start = start + idx + co.length();
        }
        return count;
    }

    static String strcut(String str, int start, int ile) {
        if (str == null) return null;
        if (start < 0 || start >= str.length()) return str;
        int end = Math.min(start + ile, str.length());
        return str.substring(0, start) + str.substring(end);
    }

    static void zadanie12() {
        String[] tab = {"mamla", " mama ", "+12", "0001", "991-234-3",
                "-12e5", "-12e-5", "+zonmakm", "ax2", "amakotma"};
        String fraza = "ma";

        long suma = 0;
        for (String s : tab) {
            if (startsWithNumber(s)) suma += strToInt(s);
        }
        System.out.println("Pkt. 1: " + suma);

        StringBuilder sb = new StringBuilder();
        for (String s : tab) {
            if (!startsWithNumber(s)) sb.append(s);
        }
        String polaczony = sb.toString();
        System.out.println("Pkt. 2: " + polaczony);

        int wystTab = 0;
        for (String s : tab) {
            if (!startsWithNumber(s)) wystTab += strFindAndCount(s, fraza);
        }
        System.out.println("Pkt. 3: " + wystTab);

        int wystLacz = strFindAndCount(polaczony, fraza);
        System.out.println("Pkt. 4: " + wystLacz);

        double stosunek = (wystLacz == 0) ? 0.0 : (double) wystTab / wystLacz;
        System.out.printf("Pkt. 5: %.6f\n", stosunek);
    }

    static String poprzestawiaj(String tekst, int[] kolejnosc) {
        if (tekst == null) return null;
        char[] wynik = new char[tekst.length()];
        boolean[] filled = new boolean[tekst.length()];
        for (int i = 0; i < tekst.length() && i < kolejnosc.length; i++) {
            int pos = kolejnosc[i];
            if (pos >= 0 && pos < tekst.length()) {
                wynik[pos] = tekst.charAt(i);
                filled[pos] = true;
            }
        }
        for (int i = 0; i < tekst.length(); i++) {
            if (!filled[i]) wynik[i] = tekst.charAt(i);
        }
        return new String(wynik);
    }

    static boolean czyAnagram(String t1, String t2) {
        if (t1 == null || t2 == null) return false;
        String s1 = t1.replaceAll("[^a-zA-Z]", "").toLowerCase();
        String s2 = t2.replaceAll("[^a-zA-Z]", "").toLowerCase();
        if (s1.length() != s2.length()) return false;
        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    static int[] HTMLColor2RGB(String color) {
        if (color == null || color.length() < 7 || color.charAt(0) != '#')
            throw new IllegalArgumentException("Niepoprawny format koloru. Oczekiwany: #RRGGBB");
        int r = Integer.parseInt(color.substring(1, 3), 16);
        int g = Integer.parseInt(color.substring(3, 5), 16);
        int b = Integer.parseInt(color.substring(5, 7), 16);
        return new int[]{r, g, b};
    }

    public static void main(String[] args) {
        System.out.println("Silnia(5) iter: " + silniaIter(5));
        System.out.println("Silnia(5) rek: " + silniaRek(5));
        System.out.println("Fib(6) iter: " + fibIter(6));
        System.out.println("Fib(6) rek: " + fibRek(6));
        System.out.println("flipCase: " + flipCase("Ala MA Kota"));
        System.out.println("startsWith: " + startsWith("Alibaba", "Ali"));
        System.out.println("strToInt(\"-12e5\"): " + strToInt("-12e5"));
        System.out.println("strpos(\"Ala\", 'l'): " + strpos("Ala", 'l'));
        System.out.println("strfind(\"Ala ma kota\", \"ma\"): " + strfind("Ala ma kota", "ma"));
        System.out.println("wordCount: " + wordCount("Ala ma kota i psa"));
        System.out.println("czyAnagram: " + czyAnagram("Gregory House", "Huge ego, sorry"));
        System.out.println("strcut(\"Ala ma kota\", 4, 3): " + strcut("Ala ma kota", 4, 3));

        int[] rgb = HTMLColor2RGB("#FF0050");
        System.out.println("HTMLColor2RGB: " + Arrays.toString(rgb));

        System.out.println("\n=== Zadanie 12 ===");
        zadanie12();

        String tekst = "Egzamin";
        int[] kol = {0, 1, 4, 3, 2, 6, 5};
        System.out.println("poprzestawiaj: " + poprzestawiaj(tekst, kol));
    }
}
