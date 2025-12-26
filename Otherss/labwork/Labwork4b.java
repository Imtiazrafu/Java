import java.io.*;
class Parking{

      String name;
      int age;
      int price;

      Parking(String n,int a)
              {
              name=n;
              age=a;
              }

       void calculate_parking()
            {
            if(age<12||age>65)
               price=5;
            else
               price=10;
            }

       void display()
            {
            System.out.println("\nName:" +name);
            System.out.println("Age:" +age);
            System.out.println("Parking Price:" +price+"Tk");
            }

}

class Labwork4b{
      public static void main(String args[])throws IOException{

      BufferedReader stdin=new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Entered name:");
            String inS;
            inS=stdin.readLine();

      BufferedReader stdin1=new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Enter age:");
            String inT;
            int num1;
            inT=stdin1.readLine();
            num1=Integer.parseInt(inT);

     Parking obj=new Parking(inS,num1);
             obj.calculate_parking();
             obj.display();

}

}
