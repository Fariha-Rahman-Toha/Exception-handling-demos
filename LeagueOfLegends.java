import java.util.Scanner;
class InvalidAgeOrHealthCondition extends Exception{
	InvalidAgeOrHealthCondition(String msg){
		super(msg);
	}
}
class Eligibility extends Exception{
	Eligibility (String txt){
		super(txt);
	}
}
class GameLevel extends Exception{
	GameLevel(String con){
		super(con);
	}
}
class players{
	static void resp(int ans) throws Eligibility{
		if(ans==1) {
			System.out.println("Congratulations!!!");
			System.out.println("Welcome to iConquer!!!");
		}
		else if(ans ==2) {
			System.out.println("Sorry");
			throw new Eligibility("===Try again later===");
		}
		else {
			throw new Eligibility("Invalid input");
		}
	}
	 static void valid(int pos){
		switch (pos) {
		case 1:
			System.out.println("Can you deal damage alone?");
			System.out.println("1.Yes       ||        2. No");
			break;
		case 2:
			System.out.println("Can you handle most damage in front row?");
			System.out.println("1.Yes       ||        2. No");
			break;
		case 3:
			System.out.println("Can you kill neutral monsters alone?");
			System.out.println("1.Yes       ||        2. No");
			break;
		case 4:
			System.out.println("Can you sneak and attack from a distance?");
			System.out.println("1.Yes       ||        2. No");
			break;
		case 5:
			System.out.println("Can you boost up power and heal the injured ones?");
			System.out.println("1.Yes       ||        2. No");
			break;
			default:
				System.out.println("Invalid input");
				break;
		}
		}
}
public class LeagueOfLegends extends players {
	static void validate(int age,int c) throws InvalidAgeOrHealthCondition{
		if(age<13 || age>35) {
			throw new InvalidAgeOrHealthCondition(" Sorry you're not eligible to enter!");
		}
		else {
			if(c==1) {
throw new InvalidAgeOrHealthCondition("Sorry your health condition is not meeting our criteria!");
			}
			else if(c==2) {
				System.out.println("............");
			}
			else {
				System.out.println("Invalid input");
			}
	}
	}
	static void medal(int level) throws GameLevel{
		if(level==1 || level==2) {
			System.out.println("Choose your position");
		}
		else {
			throw new GameLevel("Sorry your game level is not enough to enter!");
		}
		System.out.println("...........................");
	}
	public static void main(String args[]) {
		Scanner input= new Scanner(System.in);
		System.out.println("=======Welcome to iConqueor=======");
		System.out.println("To register please fill up the following queries");
		System.out.println("Enter your age:");
		int y= input.nextInt();
		System.out.println("Do you have any medical history regarding your limbs?");
		System.out.println("1.Yes|| 2.No");
		int z= input.nextInt();
		System.out.println("Enter your game level:");
		System.out.println(" 1. Silver|| 2. Bronze");
		int x= input.nextInt();
		try {
			validate(y,z);
			medal(x);
			System.out.println("1.Top Laner");
			System.out.println("2.Mid Laner");
			System.out.println("3.Jungler");
			System.out.println("4.AD Carry");
			System.out.println("5.Support");
			System.out.println("Your Pick:");
			int a=input.nextInt();
			valid(a);
			int b=input.nextInt();
			resp(b);
			}
		catch(InvalidAgeOrHealthCondition ex) {
			System.out.println(ex);
		}
		catch(GameLevel e) {
			System.out.println(e);
		}
		catch(Eligibility exp) {
			System.out.println(exp);
		}
	}
}