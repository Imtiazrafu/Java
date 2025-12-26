

class A{
      int i;
      int j;
      int k;


      A(int x,int y,int z)//parameterised constructor
       {
       i=x;
       j=y;
       k=z;
       }

      void volume(){//this is no prameterised method
           int vol=i*j*k;
	       System.out.println("i="+i+" j="+j+" k="+k);
	       System.out.println("VOLUME:"+vol);
	       }

}

class CONSTRUCTOR3 {
      public static void main(String args[]) {

      A s1 = new A(4,5,6);
        s1.volume();

      A s2 = new A(7,8,9);
        s2.volume();

     }
 }