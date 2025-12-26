import java.awt.*;

class Label2b{
	  public static void main(String args[]){

      Frame frm=new Frame("java Label");

            frm.setBounds(10,10,500,300);

            Panel pl=new Panel();
            Label lb=new Label("NAME");

             pl.add(lb);

             frm.add(pl);




           //frm.add(lb);
         //  frm.add(lb1);
     		frm.setVisible(true);


            }
}