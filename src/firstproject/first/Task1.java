package firstproject.first;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        int i = 1;
        while (i <= 10) {
            System.out.println("3 * " + i + " = " + (3 * i));
            i++;
        }


        String sentence = "ტესტირება";
        System.out.println(sentence.length() % 2 == 0 ? "ლუწი" : "კენტი");


        String[] array = {"A", "B", "C", "D", "E", "F", "G"};

        for (int j = 0; j < array.length; j++) {
            if (j == 4) {
                continue;
            }
            System.out.println(array[j]);


            Scanner scanner = new Scanner(System.in);

            System.out.println("შეიყვანეთ ტექსტი");
            String input = scanner.nextLine();

            int count = 0;
            String vowels = "აეიოუ";

            for (int a = 0; a < input.length(); a++) {
                char c = input.charAt(a);
                if (vowels.indexOf(c) != -1) {
                    count++;
                }
            }

            System.out.println("ხმოვნების რაოდენობა: " + count);


        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("შეიყვანეთ ტექსტი");
        String input =  scanner.nextLine();


        int count = 0;
        int b = 0;
        String vowels = "აეიოუ";
        while (b < input.length()) {
            char c = input.charAt(b);
            if (vowels.indexOf(c) == -1) {
                count++;
            }
            b++;
        }

        System.out.println("თანხმოვანების რაოდენობა: " + count);


    }
}




