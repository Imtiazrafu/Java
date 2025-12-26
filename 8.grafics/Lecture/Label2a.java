

import java.awt.*;

class Label2a{
	  public static void main(String args[]){

      Frame frm=new Frame("java Label");

            frm.setBounds(10,10,500,300);

            Panel pl=new Panel();
            Label lb=new Label("NAME");
                 pl.add(lb);

            String s=lb.getText();

            Label lb1=new Label();

                  lb1.setText(s);


           frm.add(pl);

           //frm.add(lb);
           // frm.add(lb1);
     	   frm.setVisible(true);


            }
}