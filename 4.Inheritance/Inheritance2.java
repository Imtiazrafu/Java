

class A{
      private int i;
      private int j;

      double method1(){
		     return i;
		     }
      double method2(){
	  		 return j;
	  		 }
}

class B extends A{
        int k;
}


class Inheritance2{
public static void main(String args[]) {

       A s1 = new A();
         s1.i=5;
         s1.j=10;

      System.out.println("i="+s1.method1()+" j="+s1.method2());

      /* B s2 = new B();
           s2.i=7;
           s2.j=8;
           s2.k=9;

       System.out.println("i="+s2.method1()+" j="+s2.method2());*/

      }
 }