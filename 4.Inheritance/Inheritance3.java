

//190 J a v a ™ 2 :
// A simple example of inheritance.
// Create a superclass.

class A{
      int i, j;
      void showij(){
           System.out.println("i and j: " + i + " " + j);
           }
}

class B extends A{// Create a subclass by extending class A.
        int k;

        void showk(){
             System.out.println("k: " + k);
             }

        void sum(){
             System.out.println("i+j+k: " + (i+j+k));
             }
}

class Inheritance3{
      public static void main(String args[]) {

      A superOb = new A();
      B subOb = new B();

        superOb.i = 10;// The superclass may be used by itself.
        superOb.j = 20;
        System.out.println("Contents of superOb: ");

        superOb.showij();
        System.out.println();

        subOb.i = 7; /* The subclass has access to all public members of its superclass. */
        subOb.j = 8;
        subOb.k = 9;
        System.out.println("Contents of subOb: ");

        subOb.showij();
        subOb.showk();
        System.out.println();
        System.out.println("Sum of i, j and k in subOb:");
        subOb.sum();
      }
}