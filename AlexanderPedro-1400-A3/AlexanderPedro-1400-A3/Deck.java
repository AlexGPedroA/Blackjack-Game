//Alexander Pedro 
//CS1400
//Assignment 3
//04/19/2026

import java.util.ArrayList;
import java.util.Collections;

public class Deck 
{
 ArrayList<Card> cardList = new ArrayList<>();
 String[] suits= {"Spades","Clubs","Diamonds","Hearts"};
 String [] ranks={ "Jack","Queen","King"};
 int[] values={2,3,4,5,6,7,8,9, 10};

 public Deck()
 {
  for(String suit:suits)
  { 
  cardList.add(new Card("Ace", suit, 1));

   for(int v : values)
    {
     cardList.add(new Card(String.valueOf(v), suit, v));
    }
    for(String rank:ranks)
    {
        cardList.add(new Card(rank,suit,10));
    }
  }
 }


 public void shuffle()
     {
     Collections.shuffle(cardList);         //cardList is an ArrayList of 52 card objects, i.e. the deck's data structure that holds 52 Card objects
     }
 public Card dealCard()
    {
        return cardList.remove(0);
    }
 
    public int cardsRemaining()
    {
        return cardList.size();
    }


}
