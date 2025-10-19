package blackJackTest;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Highcardprogramtest {
    void displayMessage(String player, String card) {
        System.out.println(player +" and " +card + " are the cards drawn");
    }
    public static void main(String[] args) {
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "JACK", "QUEEN", "KING", "ACE"};

        Map<String, Integer> highcardmap = new HashMap<>();


        for (int i = 0; i < ranks.length; i++) {
            highcardmap.put(ranks[i], i + 2);
        }
        Random rand = new Random();
        String player1card = ranks[rand.nextInt(ranks.length)];
        String player2card = ranks[rand.nextInt(ranks.length)];

        Highcardprogramtest game = new Highcardprogramtest();
        game.displayMessage(player1card, player2card);

        int value1 = highcardmap.get(player1card);
        int value2 = highcardmap.get(player2card);

        if (value1 > value2) {
            System.out.println("Player 1 wins with card: " + player1card);
        } else if (value2 > value1) {
            System.out.println("Player 2 wins with card: " + player2card);
        } else {
            System.out.println("It's a tie with card: " + player1card);

            System.out.println("game over");
        }
    }


}
