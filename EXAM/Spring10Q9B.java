

class Teacher {
	  private String ID;
	  private String Name;

      Teacher(String a,String b){
    	     Name=a;
    	     ID=b;
             }

      String method1(){
    	     return Name;
             }

      String method2(){
   	         return ID;
             }
}

class Lecture extends Teacher{

	  double salary;

      Lecture(String a,String b,double c) {
    	     super(a,b);
    	     salary=c;
             }

      double  method3(){
    	     return salary;
             }
 }

class Assistant_professor extends Lecture{

	  double no_of_publication;

     Assistant_professor(String a,String b,double c,double d) {
    	       super(a,b,c);
    	       no_of_publication=d;

    	       }
      double  method4(){
    	     return salary;
             }


}



class Spring10Q9B {
public static void main(String args[]){

		Assistant_professor ob=new Assistant_professor("SAIFUL ISLAM","10.02.04.056",50000.0,20.0);

		System.out.println("Name:"+ob.method1());
		System.out.println("Id no:"+ob.method2());

		System.out.println("Salary:"+ob.method3());

		System.out.println("Publication:"+ob.method3());

	}
}