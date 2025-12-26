

//private has used in same class so no problem to excess
class A {

      private int i;
      private int j;
      private int k;

      void test()
           {
           i=j=k=0;
           volume();
           }

      void test (int x)
           {
           i=j=k=x;
           volume();
           }

      void test(int x,int y)
           {
           i=x;
           j=y;
           volume();
           }

      void test(int x,int y,int z)
	   {
	   i=x;
	   j=y;
	   k=z;
	   volume();
	   }

      void test(A ob)
           {
	   i=ob.i;
	   j=ob.j;
	   k=ob.k;
	   volume();
           }

      void volume()
           {
           System.out.println("Result:"+i+" "+j+" "+k);
	   }

}

class OverloadMethod2 {
      public static void main(String args[]) {


      A s1 = new A();  // create boxes using the various constructors
        s1.test(2);
        s1.test(s1);

        s1.test(5,10);
        s1.test(5,10,15);

        s1.test(s1);

      A s2 = new A();
         s2.test(3,4,5);
         s2.test(s2);

      }
}