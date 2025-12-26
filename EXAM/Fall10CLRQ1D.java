

class Book {
	private String name;
	private String auther_name;
	double price;



    void set_name(String a){
    	 name=a;
         }

    void set_auther_name(String b){
    	 auther_name=b;
         }

    void set_price(double c){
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



class Fall10CLRQ1D{

 		public static void main(String args[]){
 			Book ob=new Book();
 			ob.set_name("JAVA 2");
 			ob.set_auther_name("Herbat shield");
 			ob.set_price(120);

 			String name=ob.get_name();
 			String auther=ob.get_auther_name();
 			double ans=ob.get_price();

 			System.out.println("ans=" +ans);
 			System.out.println("name="+name);
 			System.out.println("auther="+auther);
 		}



}