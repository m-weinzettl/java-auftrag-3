import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Erste Zahl eingeben: ");
        double num_1 = scanner.nextDouble();

        System.out.println("Bitte Operator Wählen");
        char operator = scanner.next().charAt(0);

        System.out.println("Zweite Zahl eingeben: ");
        double num_2 = scanner.nextDouble();

        double ergebnis = 0;
        boolean korrekt = true;


        switch (operator){
            case '+': ergebnis = num_1 + num_2; break;
            case '-': ergebnis = num_1 - num_2;break;
            case '*': ergebnis = num_1 * num_2;break;
            case '/':
                if (num_2 != 0){
                    ergebnis = num_1 / num_2;
                }
                else{
                    System.out.println("Fehler: Division durch 0!");
                    korrekt = false;
                }
                break;
            default:
                System.out.println("Ungültiger Operator!");
                korrekt = false;
        }
        if (korrekt){
            System.out.println("Ergebnis: " + ergebnis);
        }
        scanner.close();
    }
}


