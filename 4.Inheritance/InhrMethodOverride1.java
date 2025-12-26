

//variable override

class A {
      int i;
}

class B extends A{
        int i;

        B(int a, int b)
         {
         i=b;
         super.i=a;
         System.out.println("i in B: " + i);
         System.out.println("i in A: " + super.i);
         }
}

class InhrMethodOverride1{
public static void main(String args[]){

       B subOb = new B(1, 2);
       }
}