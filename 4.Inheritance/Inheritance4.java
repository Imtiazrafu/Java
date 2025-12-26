

//192 J a v a ™ 2 :
/* In a class hierarchy, private members remain private to their class.
This program contains an error and will not compile. */
// Create a superclass.

class A{
      int i; // public by default
      private int j; // private to A

      void setij(int x, int y) {
           i = x;
           j = y;
           }
}

class B extends A{// A's j is not accessible here.
        int total;

        void sum(){
             total = i + j; // ERROR, j is not accessible here
             }
}

class Inheritance4{
public static void main(String args[]){

       B subOb = new B();
       subOb.setij(10, 12);
       subOb.sum();
       System.out.println("Total is " + subOb.total);
       }
}