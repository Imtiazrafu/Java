
class A {
      int i;
      int j;
      int k;

      void paramethod(int x,int y,int z) //this is parameterised method
           {
		   i=x;
		   j=y;
		   k=z;
		   volume();
	       }

      void volume(){//this is no prameterised method
		   int vol=i*j*k;
		   System.out.println("i="+i+" j="+j+" k="+k);
		   System.out.println("VOLUME:"+vol);
	       }
}

class METHOD3{
      public static void main(String args[]) {


      A s1 = new A();  // create boxes using the various constructors
        s1.paramethod(5,6,7);
        //s1.volume();

      A s2 = new A();  // create boxes using the various constructors
        s2.paramethod(7,8,9);
        // s2.volume();

     }
 }