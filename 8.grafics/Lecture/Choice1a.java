import java.awt.*;

class Choice1a{
	  public static void main(String args[]){

      Frame frm=new Frame("java Label");

            frm.setBounds(10,10,500,300);

            Panel pl=new Panel();

                  Choice c=new Choice();

                         c.add("RED");
                         c.add("GGREEN");
                         c.add("BLUE");

                    Choice d=new Choice();

				           d.add("A");
				           d.add("B");
				           d.add("c");

            pl.add(c);
            pl.add(d);

            frm.add(pl);

     		frm.setVisible(true);



            }
}