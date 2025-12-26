

//shuld have  parameterised method but there is no parameterised method
class A {
      int i;
      int j;

      void show()
       {
	   System.out.println("i="+i+" j="+j);
       }

}

class B extends A {
      int i,j,k;

      void show()
	       {
	   	   System.out.println("i="+i+" j="+j+" k="+k);
	   	   super.show();
	       }
  }


class InhrMethodOverridenot2{
      public static void main(String args[]) {


      A s1 = new A();
        s1.i=5;
        s1.j=10;
        s1.show();

      B s2 = new B();
        s2.i=7;
        s2.j=8;
        s2.k=9;
        s2.show();
        s2.sum();



     }
 }
