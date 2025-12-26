

//string to string method
class A{
      int x;
      int y;

      A(int a,int b)
       {
       x=a;
       y=b;
       }

       StringtoString(){
               return "x"=+x+" y"=+y;
               }
}

 class String3 {
 public static void main(String args[])throws IOException{
		A s1=new A(3,4);
		System.out.println(s1);

	    System.out.println( StringtoString);


	 }
}
