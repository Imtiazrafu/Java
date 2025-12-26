

import java.awt.*;

class Checkbox1{
	  public static void main(String args[]){

      Frame frm=new Frame("java Label");

            frm.setBounds(10,10,500,300);

            Panel pl=new Panel();
                  pl.add(new Checkbox("Red"));
                  pl.add(new Checkbox("Green"));
                  pl.add(new Checkbox("Blue",true));

            frm.add(pl);
       		frm.setVisible(true);



            }
}