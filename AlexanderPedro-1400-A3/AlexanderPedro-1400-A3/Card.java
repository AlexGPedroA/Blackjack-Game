//Alexander Pedro 
//CS1400
//Assignment 3
//04/19/2026
public class Card
{
    //Cards
    private String face;
    private String suit; 
    private int value; 

    //Constructor
    public Card (String cardFace, String cardSuit, int cardValue)
    {
      face = cardFace;
      suit = cardSuit;
      value = cardValue;
    }

    //Getters
    public String getFace()
    {
      return face;
    }
    public String getSuit()
    {
      return suit;
    }
    public int getValue()
    {
      return value;
    }
    
}

