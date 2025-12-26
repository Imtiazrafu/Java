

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

}

class CONSTRUCTOR1 {
      public static void main(String args[]) {

      int vol;

      A s1 = new A(4,5,6);
        System.out.println("i="+s1.i+" j="+s1.j+" k="+s1.k);
        System.out.println("VOLUME:"+(s1.i*s1.j*s1.k));

      A s2 = new A(7,8,9);
         System.out.println("i="+s2.i+" j="+s2.j+" k="+s2.k) ;
         System.out.println("VOLUME:"+(s2.i*s2.j*s2.k));
      }
 }