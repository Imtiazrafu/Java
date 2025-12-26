

abstract class Myclass{

         abstract void printSquareRoot(int a);
}

class A extends Myclass{

        void printSquareRoot(int a)
            {
			double root=Math.sqrt(a);
    	    System.out.println("root="+root);
            }
}

public class Spring10Q8A {
public static void main(String args[]){

	   A ob=new A();
	     ob.printSquareRoot(2);
		}
}