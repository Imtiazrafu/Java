
class A {
      int i;
      int j;
      int k;

      void volume(){
		   int vol=i*j*k;
		   System.out.println("i="+i+" j="+j+" k="+k);
		   System.out.println("VOLUME:"+vol);
	       }
}

class METHOD2 {
      public static void main(String args[]) {


      A s1 = new A();  // create boxes using the various constructors
        s1.i=5;
        s1.j=10;
        s1.k=15;

        s1.volume();

      A s2 = new A();  // create boxes using the various constructors
        s2.i=4;
        s2.j=8;
        s2.k=12;

        s2.volume();

     }
 }