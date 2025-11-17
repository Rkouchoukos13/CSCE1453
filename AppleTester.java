/*
 * Ryan Kouchoukos
 */
public class AppleTester {
	
	public static void main(String[] args) 
	{
		


	System.out.println("Welcome to the apple tester");

	System.out.println();
	Apple DefaultApple = new Apple();
	System.out.println("Creating a default apple \nPrinting the default apple's value \n" +DefaultApple );
	System.out.println();



	Apple AnotherApple = new Apple(AppleType.GRANNY_SMITH, 0.75, 0.99);
	System.out.println("Creating another Apple \nSetting the new apple's value to the following, valid values "
						+"\"Granny Smith 0.75 0.99\""+"\nPrinting the new apple's values\n"+AnotherApple);
	System.out.println();

	Apple LastApple = new Apple(null, 2.5, -200);
	System.out.println("Creating another Apple \nThen setting the new apple's values to the following, invalid values "+"\"iPad 2.5 -200\"" 
	+"\nPrinting the newest apple's values which should not have changed from the default values\n"+LastApple);
	System.out.println();


	System.out.println("Checking if the first and last apple have the same values\n" +DefaultApple.equals(LastApple));
	}
}
