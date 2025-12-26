


class Book {
	private String name;
	private String auther_name;
	double price;


    Book(String a,String b,double c){
    	 name=a;
    	 auther_name=b;
    	 price=c;
         }

    String get_name(){
    	   return name;
    	   }

    String get_auther_name(){
    	   return auther_name;
    	   }
    double get_price(){
    	  return price;
    	  }
 }



class Fall10CLRQ1D2{

 		public static void main(String args[]){

 			Book ob1=new Book("JAVA_2","Herbat_shield",120);

 			String name=ob1.get_name();
 			String auther=ob1.get_auther_name();
 			double ans=ob1.get_price();

 			System.out.println("ans=" +ans);
 			System.out.println("name="+name);
 			System.out.println("auther="+auther);
 		}



}