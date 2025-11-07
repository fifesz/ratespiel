import java.util.Scanner;
class Ratespiel
{
    static boolean aufgabe (Scanner scanner)
    {
        char op = Math.random()< 0.5 ? '+' : '-';
        int x = (int) (Math.random() *20 + 1);
        int y = (int) (Math.random() *20 + 1);
        int r = op == '+' ? x+y : x-y;
        System.out.printf("%d %c %d = " ,x,op,y);
        int eingabe = scanner.nextInt();
        boolean richtig = eingabe == r;
        if (richtig)
            System.out.println("Das ist richtig!");
        else
            System.out.println("Falsch! Richtig ist: " + r);
        return richtig;
    }
    public static void main (String[] args)
    {
        Scanner scanner = new Scanner (System.in);
        int richtig = 0;
        for (int i = 1; i<= 5; i++)
        {
            if (aufgabe(scanner)) richtig++;
        }
        System.out.println("Richtige antwort: " +richtig);
    }
}