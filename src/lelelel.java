import java.util.Scanner;

public class lelelel {
    Scanner scanner=new Scanner(System.in);
        double a= scanner.nextInt();
        double b= scanner.nextInt();
        double c= scanner.nextInt();

        public void area() {
            double s = (a + b + c) / 2;
            double qwe = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.println("Үч бурчтуктун аянты: " + qwe);
        }



//    public static void main(String[] args) {
//        Scanner scanner=new Scanner(System.in);
//        System.out.print("Сан жазыңыз: ");
//        int number = scanner.nextInt();
//
//        int original = number;
//        int reversed = 0;
//
//        for (; number != 0; number /= 10) {
//            int digit = number % 10;
//            reversed = reversed * 10 + digit;
//        }
//
//        if (original == reversed) {
//            System.out.println("Бул палиндром сан");
//        } else {
//            System.out.println("Бул палиндром ЭМЕС сан");
//        }
//    }
}
