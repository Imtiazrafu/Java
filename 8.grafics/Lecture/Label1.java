import java.awt.*;

class Label1{
	  public static void main(String args[]){

      Frame frm=new Frame("java Label");

            frm.setBounds(10,10,500,300);

            Panel pl=new Panel();
                  pl.add(new Label("Enter Name"));
                  pl.add(new Label("Enter Id"));
                  //pl.add(new Label("Enter Id",Label.LEFT));

             frm.add(pl);

     		frm.setVisible(true);


            }
}