

interface I{
	  void test(int x);//public abstract void test(int x);
	  }

class A implements I{
	public void test(int x){
	       System.out.println("x="+x);
	       }

	void print(){
	     System.out.println("Class A");
	     }

}

class Interface2{
public static void main(String args[]) {

     //I ob1 = new I();//ERROR
     A ob2=new A();
       ob2.test(2);
       ob2.print();

     I ob3;
       ob3=ob2;
       ob3.test(2);
       // ob3.print();//ERROR
     }
}