/*
 * Ryan Kouchoukos
 */
public class Apple 
{
	private AppleType type; // these declare the variables I use to describe the apples
	private double weight;
	private double price;

	public Apple() // this sets default values for the variables
	{
		this.type = AppleType.GALA;
		this.weight = 0.0;
		this.price = 0.0;
	}
	public Apple( AppleType aT, double aW, double aP)
	{
		this.setType(aT);
		this.setWeight(aW);
		this.setPrice(aP);
	}
	
	public AppleType getType()
	{
		return this.type;
	}
	public double getWeight()
	{
		return this.weight;
	}
	public double getPrice()
	{
		return this.price;
	}
	public void setType(AppleType aT) // these setters create valid values for the variables
	{
		if (aT != null)
			this.type = aT;
		else
			this.type = AppleType.GALA;
	}
	public void setWeight( double aW)
	{
		if (aW >= 0.0 && aW <= 2.0)
			this.weight = aW;
		else
			this.weight = 0.0;
	}
	public void setPrice( double aP)
	{
		if (aP >= 0.0)
			this.price = aP;
		else
			this.price = 0.0;
	}
	public String toString() // this allows the data of an apple to be displayed
	{
		return "Type: "+this.getTypeName()+" Weight: "+this.weight+" Price: "+this.price;
	}
	public boolean equals(Apple anA) // this allows one apple to be compared to another apple and see if they are equal
	{
		return anA != null &&
				this.type.equals(anA.getType()) &&
				this.weight == anA.getWeight() &&
				this.price == anA.getPrice();
				
	}
	private String getTypeName()
	{
		if(this.type.equals(AppleType.RED_DELICIOUS))
				return "Red Delicious";
		else if(this.type.equals(AppleType.GOLDEN_DELICIOUS))
				return "Golden Delicious";
		else if (this.type.equals(AppleType.GALA))
				return "Gala";
		else if (this.type.equals(AppleType.GRANNY_SMITH))
				return "Granny Smith";
		else
			return "Gala";
	}
}
