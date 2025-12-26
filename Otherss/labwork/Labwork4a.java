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
            System.out.println("Name:" +name);
            System.out.println("Age:" +age);
            System.out.println("Parking Price:" +price+"Tk");
            }
}

class Labwork4a{
      public static void main(String args[]){

      Parking obj=new Parking("Rahim",5);

      obj.calculate_parking();
      obj.display();

      }
}