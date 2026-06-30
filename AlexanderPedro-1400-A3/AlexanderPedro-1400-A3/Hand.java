//Alexander Pedro 
//CS1400
//Assignment 3
//04/19/2026

import java.util.ArrayList;

public class Hand 
{
    ArrayList<Card> handList = new ArrayList<>();

    public void addCard(Card card)
    {
        handList.add(card);
    }
    

    public Card getCard(int i)
    {
        return handList.get(i);
    }
    

    public int getSize()
    {
        return handList.size();
    }
    

    public int getTotal()
    {
        int total=0;
        for (Card card : handList)
        {
            total += card.getValue();
        }
       return total;
    }


      public void clear()
    {
        handList.clear();
    }


      public void display()
    {
        for (Card card : handList)
        {
            System.out.println(card.getFace() + " of " + card.getSuit());
        }
    }
}
