import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t= input.nextInt();
           while (t-->0){
               int n= input.nextInt();
               input.nextLine();
        String line = input.nextLine();

        // قسم السطر على الفراغ
        String[] words = line.split(" ");

        // خذ الكلمتين
        String text1 = words[0];
        String text2 = words[1];

        // حولهم لمصفوفات ورتبهم
        char[] chars1 = text1.toCharArray();
        char[] chars2 = text2.toCharArray();

        Arrays.sort(chars1);
        Arrays.sort(chars2);

        // قارن إذا نفس الأحرف
        boolean same = Arrays.equals(chars1, chars2);

        System.out.println(same ? "Yes" : "No");
    }
}}