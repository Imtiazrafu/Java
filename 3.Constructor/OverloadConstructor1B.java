

//private has used in same class so no problem to excess
class A {
      private int i;
      private int j;
      private int k;

      A()
       {
       i=j=k=0;
       volume();
       }

      A(int x)
       {
       i=j=k=x;
       volume();
       }

      A(int x,int y)
       {
       i=x;
       j=y;
       volume();
       }

      A(int x,int y,int z)
	   {
	   i=x;
	   j=y;
	   k=z;
	   volume();
	   }

	  A(A ob)
	   {
	   i=ob.i;
	   j=ob.j;
	   k=ob.k;
	   volume();
	   }

	  void volume(){
	       System.out.println("Result:"+i+" "+j+" "+k);
	       }
}


class OverloadConstructor1B {
      public static void main(String args[]) {

      A s1 = new A();  // create boxes using the various constructors
      A s2 = new A(2);
      A s3 = new A(5,10);
      A s4 = new A(5,10,15);

      A s5 = new A (s4);
      }
}