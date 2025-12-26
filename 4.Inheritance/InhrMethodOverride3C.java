

//211 J a v a ™ 2 :
// Methods with differing type signatures are overloaded – not
// overridden.

class A {
      int i, j;
      A(int a, int b)
       {
       i = a;
       j = b;
       }

      void show() // display i and j
           {
           System.out.println("i and j: " + i + " " + j);
           }
}


class B extends A {// Create a subclass by extending class A.
      int k;
      B(int a, int b, int c)
       {
       super(a, b);
       k = c;
       }

      void show(String msg) {// overload show()
           System.out.println(msg + k);
           }
}


class InhrMethodOverride3C{
      public static void main(String args[]) {
      B subOb = new B(1, 2, 3);
        subOb.show("This is k: "); // this calls show() in B
        subOb.show(); // this calls show() in A
      }
}