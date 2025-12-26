

//207 J a v a ™ 2 :
//When Constructors Are Called
// Demonstrate when constructors are called.
// Create a super class.

class A{
      A(){
         System.out.println("Inside A's constructor.");
         }
}

class B extends A{// Create a subclass by extending class A.
      B(){
         System.out.println("Inside B's constructor.");
         }
}

class C extends B{// Create another subclass by extending B.
      C(){
         System.out.println("Inside C's constructor.");
         }
}

class InhrCallingCons {
      public static void main(String args[]) {

      C c = new C();
      }
}