

interface I1{
          void methodI1();
	  }

interface I2 extends I1{
	     void methodI2();
	     }

interface I3{
	  void methodI3();
	  }


class A{
       void methodA(){
	    System.out.println("Class A");
            }
}

class B extends A implements I2{
	public void methodI1(){
	       System.out.println("\nClass B");
	       }

        public void methodI2(){
	       System.out.println("Class B");
	       }
}

class C implements I1,I3{
        public void methodI1(){
	       System.out.println("\nClass C");
	       }

        public void methodI3(){
	       System.out.println("Class C");
	       }
}

abstract class D implements I1{
	 public void methodI1(){
	        System.out.println("Class D ");
		}
}


class E extends D{
	public void methodI1(){
	       System.out.println("\nClass E");
               }
}


class Interface3{
public static void main(String args[]){

       B ob1=new B();
         ob1.methodA();
         ob1.methodI1();
         ob1.methodI2();


       C ob2=new C();
         ob2.methodI1();
         ob2.methodI3();

      // D ob3=new D(); //ERROR

       E ob4=new E();
	 ob4.methodI1();


       I1 i1;
          i1=ob1;
          i1.methodI1();

       I2 i2;
	  i2=ob1;
	  i2.methodI1();
       i2.methodI2();

       }
}