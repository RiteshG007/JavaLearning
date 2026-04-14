
public class Encapsulation {
	
	private String User="Modi";
	
	private int CardNumber;
	private int cardPin;
	
	public void setCardNumber(int card)
	{
		if(User.equals("Modi"))
		{
		this.CardNumber=card;
		}
	}
	
	public int getCardNumber()
	{	
		
		return CardNumber;
		
	}
	
	
	public void setcardPin(int card)
	{
		this.cardPin=card;
	}
	
	public int getcardPin()
	{
		return cardPin;
	}
	
	
	
	
	
	

}
