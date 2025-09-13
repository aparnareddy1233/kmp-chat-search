import java.util.*;

class Main {
    
    // Build LPS array for pattern
    public static void lpscal(int[] lps, String pat) {
        int n = pat.length();
        int i = 0, j = 1; 
        lps[0] = 0;  // first element is always 0

        while (j < n) {
            if (pat.charAt(i) == pat.charAt(j)) {
                i++;
                lps[j] = i;
                j++;
            } else {
                if (i != 0) {
                    i = lps[i - 1];
                } else {
                    lps[j] = 0;
                    j++;
                }
            }
        }
    }
    
    // KMP search for pattern in text
    public static boolean kmpof(String tex, String pat) {
        int m = tex.length();
        int n = pat.length();
        int i = 0, j = 0;
        int[] lps = new int[n];
        lpscal(lps, pat);

        while (i < m) {
            if (tex.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }

            if (j == n) {
                return true;  // pattern found
            }
        }
        return false;
    }
    
    // Search pattern in list of strings
    public static boolean searchword(List<String> l, String s) {
        for (String ss : l) {
            if (kmpof(ss, s)) {
                return true;
            }
        }
        return false;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String searchingword = sc.nextLine();

        List<String> l = new ArrayList<>();
        l.add("Today i am so happy");
        l.add("beacuse i am using kmp algorithm");
        l.add("i am so inetresting to explaore new things");

        if (searchword(l, searchingword)) {
            System.out.println("Message is found");
        } else {
            System.out.println("Message is not found");
        }
    }
}
