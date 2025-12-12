import java.util.Scanner;
class InvalidPregnentException extends Exception {  
      public InvalidPregnentException(String s){
          super(s);
      }
  }
      class AgeException extends Exception {
    public AgeException(String s) {
        super(s);
    } 
  }
      class Permission{
    public static void PermissionForVaccination (String s) throws InvalidPregnentException{
           if(!s.equalsIgnoreCase("yes")){
               throw new InvalidPregnentException(" Vaccination is not possible.");
           } 
        else{
               System.out.println("You can be vaccinated.");
       }
}
    
  public static void Checkage(int n) throws AgeException{
           if(n>40){
             System.out.println("You are eligible for vaccination.");  
           }
           
           else{
             throw new AgeException(" You are under age.");   
           }
          
       }  
  }
  public class Main extends Permission {
       
       public static void main(String args[]){
           try{
               	Scanner input = new Scanner(System.in);
                System.out.println("you can't get vaccinated if you are pregnent. ");
                System.out.print("Are you pregnent?");
                String s = input.nextLine();
                PermissionForVaccination(s);
           }catch(Exception e){
               System.out.println(" You are pregnent.");
                System.out.println(e.getMessage());
                System.out.println(" You can't get vaccinated.");
           }
           System.out.println("Information for in what case you can't be vaccinated: ");
           try{
           System.out.print(" Enter your age :");
           Scanner input2 = new Scanner(System.in);
           int n = input2.nextInt();
           Permission obj=new Main();
           obj.Checkage(n);
           }catch(Exception e){
                    System.out.println(e.getMessage());
                   }
       }
}