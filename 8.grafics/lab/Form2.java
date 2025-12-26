
import java.awt.*;
class Form2 extends Frame{
public static void main(String args[]){

	new Form2();
    }

	Form2(){



	      setTitle("Frame Example");
	       add(new Label("Name"));//not working

		   add (new TextField("Rahim",30));

	      setSize(500,300);

	      setVisible(true);

          }
}
