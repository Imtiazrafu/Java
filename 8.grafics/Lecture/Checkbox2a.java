import java.awt.*;

class Checkbox2a{
	  public static void main(String args[]){

      Frame frm=new Frame("java Label");

            frm.setBounds(10,10,500,300);

            Panel pl=new Panel();

                  CheckboxGroup cbg=new CheckboxGroup();

                  pl.add(new Checkbox("Male",cbg,true));
                  pl.add(new Checkbox("Female",cbg,false));

                   CheckboxGroup cbg2=new CheckboxGroup();

				        pl.add(new Checkbox("Child",cbg2,true));
				        pl.add(new Checkbox("Adult",cbg2,false));



            frm.add(pl);

     		frm.setVisible(true);


            }
}