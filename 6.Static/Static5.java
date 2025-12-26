

//178 Java 2
//StaticBLOCK

class Myclass {

      int a = 42;
      static int b = 99;

      Myclass(){

             System.out.println("a = " + a);
	     }

      static{
            System.out.println("b = " + b);
            }
}


class Static5{
      public static void main(String args[]){

      Myclass ob = new Myclass();
 
      }
}