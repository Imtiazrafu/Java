
import java.awt.*;

class Form1a extends Frame{
	  GridBagLayout bag=new GridBagLayout();
	  GridBagConstraints gbc=new GridBagConstraints();

      public static void main(String args[]){

      new Form1a();
      }

	  Form1a()
	       {

	       setTitle("From2 Example");
	       setLayout(bag);
	       gbc.fill=GridBagConstraints.BOTH;


                 setSize(500,300);

		   	     setVisible(true);




                }
}