package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int pastweight = 10;
        int currentweight = 30;
        System.out.println(currentweight - pastweight);

        // 問2
        int n = 50;
        int m = 3;
        int p = 10;
        System.out.println(n - (m * p));

        // 問3
        String[] words = {"book", "pen", "car", "computer"};
        
        int maxlength = words[0].length();
        int minlength = words[0].length();

        for (int i = 1; i < words.length; i++) {
            int length = words[i].length();
            if (length > maxlength) {maxlength = length;
            } 
            if (length < minlength) {minlength = length;
            }
        }       
        System.out.println(maxlength - minlength);
    
    }
}
