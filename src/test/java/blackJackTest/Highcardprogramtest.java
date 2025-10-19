package blackJackTest;

public class Highcardprogramtest {
    void displayMessage() {
        System.out.println("Highcard program is running.");
    }
    public static void main(String[] args) {
        Highcardprogramtest highcard = new Highcardprogramtest();
        highcard.displayMessage();

        String ranks[] = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "JACK", "QUEEN", "KING", "ACE"};

        for (int i=0;i<ranks.length;i++) {
            System.out.println("Rank: " + ranks[i]);
        }



        System.out.println("This is a placeholder for Highcard class.");
    }
}
