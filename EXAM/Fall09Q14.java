


interface I1{
	      void function1();
          }

interface I2{
	      public void function2();
          }

interface I3{
	      public void function3();
          }

abstract class A1{
	     abstract void function4();
         }


class A2 extends A1 implements I2,I3{

	    void function4(){
			 System.out.println("A1=function4");
		      }

 		public void function2(){
 			   System.out.println("interface2=function2");
 		       }

    	public void function3(){
    		   System.out.println("interface3=function3");
    	       }

}


public class Fall09Q14 {
		public static void main(String args[]){
			A2 ob=new A2();
			A1 ref;
			ref=ob;
			ref.function4();
			I2 ref1;
			ref1=ob;
			ref1.function2();
			I3 ref2;
			ref2=ob;
			ref2.function3();
		}


}
