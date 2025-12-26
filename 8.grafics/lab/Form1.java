
import java.awt.*;

class Form1 extends Frame{
	  GridBagLayout bag=new GridBagLayout();
	  GridBagConstraints gbc=new GridBagConstraints();

      public static void main(String args[]){

      new Form1();
      }

	  Form1()
	       {

	       setTitle("From2 Example");
	       setLayout(bag);
	       gbc.fill=GridBagConstraints.BOTH;


                 setSize(500,300);

		   	     setVisible(true);




                }
}