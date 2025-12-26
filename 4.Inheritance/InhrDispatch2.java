

class A{
      int i,j,k;

       A(){
          i=2;
	  j=3;
	  k=4;
          }

       A(int x,int y,int z)
        {
        i=x;
        j=y;
        k=z;
        }
        
       A(A ob)//object as parameter type constructor
        {
        i=ob.i;
        j=ob.j;
        k=ob.k;
        }

	void show()
	     {
	     System.out.println("i="+i+" j="+j+" k="+k);
	     }
}



class B extends A {
        int l;

        B()
         {
         super();
         l=4;
         show();
         }

        B(int x,int y,int z,int p)
         {
         super(x,y,z);
         l=p;
         show();
         }

        B(B ob)
         {
	 super(ob);
         l=ob.l;
         show();
         }

        void show()
	     {
	     System.out.println("i="+i+" j="+j+" k="+k+" l="+l);
	     }
}



class InhrDispatch2{
      public static void main(String args[]) {


      A s1 = new A();
      A s2 = new A(5,6,7);
      A s3=new A(s2);

      B s4 = new B();
      B s5 = new B(8,9,10,11);
      B s6 = new B(s4);

        A ref1;
          ref1=s1;
          ref1.show();

        A ref2;
	  ref2=s2;
	  ref2.show();

	A ref3;
	  ref3=s3;
	  ref3.show();

      }
 }