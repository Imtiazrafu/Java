

class A {
      int i;
      int j;
      int k;

}


class CLASS1 {
      public static void main(String args[]) {


      A s1 = new A();  // create boxes using the various constructors
        s1.i=5;
        s1.j=10;
        s1.k=15;

       System.out.println("i="+s1.i+" j="+s1.j+" k="+s1.k);

      A s2 = new A();  // create boxes using the various constructors
        s2.i=4;
        s2.j=8;
        s2.k=12;

       System.out.println("i="+s2.i+" j="+s2.j+" k="+s2.k);

    int vol;
    vol=s2.i*s2.j*s2.k;

    System.out.println("VOLUME:"+vol);

     }
 }