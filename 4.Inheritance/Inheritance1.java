

class A{
      int i;
      int j;

      void show1()
           {
	       System.out.println("i="+i+" j="+j);
           }

}

class B extends A{
      int k;

      void show2()
           {
	       System.out.println("k="+k);
	       }

	  void show3()
	       {
	   	   System.out.println("i="+i+" j="+j+" k="+k);
	       }

      void sum()
           {
	       System.out.println("sum="+(i+j+k));
	       }
}


class Inheritance1{
      public static void main(String args[]){

      A s1 = new A();
        s1.i=5;
        s1.j=10;
        s1.show1();

      B s2 = new B();
        s2.i=7;
        s2.j=8;
        s2.k=9;
        s2.show2();
        s2.show3();
        s2.sum();

     }
 }