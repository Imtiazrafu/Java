

//variable override & metod override
class A {
      int i;

      void show(){
           System.out.println("i in A: " + i);
	   }

}

class B extends A{
        int i;

        B(int a, int b)
         {
	 i=b;
         super.i=a;
	 show();
         }

        void show(){
             System.out.println("i in B: " + i);
             super.show();
             }

}

class InhrMethodOverride2{
      public static void main(String args[]){

      B subOb = new B(1, 2);
      }
}