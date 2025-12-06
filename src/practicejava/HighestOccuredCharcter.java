package practicejava;

import java.util.Scanner;

public class HighestOccuredCharcter {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter String"); 
        String str = sc.nextLine();
        
        char maxcountchar = 0;
        int maxcount = 0;

        for (int i = 0; i < str.length(); i++) {
            boolean isduplicate = false;

            // check if character was already processed
            for (int k = 0; k < i; k++) {
                if (str.charAt(i) == str.charAt(k)) {
                    isduplicate = true;
                    break;
                }
            }
            if (isduplicate) {
                continue;
            }

            // reset count for each new character
            int count = 1; // start at 1 (include current character)
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            // update max if needed
            if (maxcount < count) {
                maxcount = count;
                maxcountchar = str.charAt(i);
            }
        }

        System.out.println("Max count is '" + maxcountchar + "' : " + maxcount);
        sc.close();
    }
}
