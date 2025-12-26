

// Method overriding.

class A{
      int i, j;
      A(int a, int b)
       {
       i = a;
       j = b;
       }

      void show(){
           System.out.println("i and j: " + i + " " + j);
           }
}

class B extends A{
        int k;
        B(int a, int b, int c)
         {
         super(a, b);
         k = c;
         }

        void show(){
             System.out.println("i="+i+" j="+j+" k="+k);
             }
}

class InhrMethodOverride4B{
      public static void main(String args[]){

      A s = new A(1, 2);
        s.show(); // this calls show() in B

      B s1 = new B(1, 2, 3);
        s1.show(); // this calls show() in B

      A ref;
        ref=s1;
        ref.show() ;

      }
}