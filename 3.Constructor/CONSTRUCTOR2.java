

class A{
      int i;
      int j;
      int k;


      A(int x,int y,int z)//parameterised constructor
       {
       i=x;
       j=y;
       k=z;

       int vol=i*j*k;
       System.out.println("i="+i+" j="+j+" k="+k);
       System.out.println("VOLUME:"+vol);
       }
}

class CONSTRUCTOR2 {
      public static void main(String args[]) {

      A s1 = new A(4,5,6);

      A s2 = new A(7,8,9);

      }
 }