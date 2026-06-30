//Alexander Pedro 
//CS1400
//Assignment 3
//04/19/2026

import java.util.Scanner;

public class Game 
{
    public static void main(String[] args)
    {
        try (Scanner something = new Scanner(System.in)) {
            Deck deck       = new Deck();
            Hand player     = new Hand();
            Hand dealer     = new Hand();
            String answer   = "yes";
            
            while (answer.equals("yes"))
            {
                player.clear();
                dealer.clear();
                
                System.out.println("....................................");

                System.out.println(" Welcome to the Black Jack Table of DOOM!!!");

                System.out.println("....................................");
                
                player.addCard(deck.dealCard());

                player.addCard(deck.dealCard());
                
                System.out.println("Your hand is:");

                player.display();

                System.out.println("<" + player.getTotal() + " points>");

                System.out.println();
                
                String choice = "";
                
                while (!choice.equals("stand"))
                {
                    try
                    {
                        System.out.print("Do you want to stand or hit? ");

                        choice = something.nextLine().trim().toLowerCase();
                        
                        if (!choice.equals("stand") && !choice.equals("hit"))
                        {
                            throw new IllegalArgumentException();
                        }
                        
                        if (choice.equals("hit"))
                        {
                            player.addCard(deck.dealCard());

                            System.out.println("Your hand is:");

                            player.display();

                            System.out.println("<" + player.getTotal() + " points>");

                            System.out.println();
                            
                            if (player.getTotal() > 21)
                            {
                                System.out.println("Bust!");

                                System.out.println("The dealer wins!");

                                choice = "stand";
                            }
                        }
                    }
                    catch (IllegalArgumentException e)
                    {
                        System.out.println("Please enter 'hit' or 'stand'.");
                    }
                }

                if (player.getTotal() <= 21)
                {
                    dealer.addCard(deck.dealCard());

                    dealer.addCard(deck.dealCard());
                    
                    System.out.println("The dealer's hand is:");

                    dealer.display();

                    System.out.println("<" + dealer.getTotal() + " points>");

                    System.out.println();
                    
                    // Dealer draws until beating player or busting
                    while (dealer.getTotal() <= player.getTotal())
                    {
                        System.out.println("The dealer draws a card...");

                        dealer.addCard(deck.dealCard());

                        System.out.println("The dealer's hand is now:");
                        dealer.display();

                        System.out.println("<" + dealer.getTotal() + " points>");
                        System.out.println();
                    }
                    
                    if (dealer.getTotal() > 21)
                    {
                        System.out.println("Bust!");

                        System.out.println("Hooray, you win !");
                    }
                    else
                    {
                        System.out.println("The dealer wins!");
                    }
                }
                
                System.out.print("Do you want to play again? (yes/no) ");

                answer = something.nextLine().trim().toLowerCase();

                System.out.println();
            }
            
            System.out.println("Bye Bye");
        }
    }
}