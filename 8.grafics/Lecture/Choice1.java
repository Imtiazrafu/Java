import java.awt.*;

class Choice1{
	  public static void main(String args[]){

      Frame frm=new Frame("java Label");

            frm.setBounds(10,10,500,300);

            Panel pl=new Panel();

                  Choice c=new Choice();

                  c.add("RED");
                  c.add("GGREEN");
                  c.add("BLUE");

            pl.add(c);
            frm.add(pl);

     		frm.setVisible(true);



            }
}