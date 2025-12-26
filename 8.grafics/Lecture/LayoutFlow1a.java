
import java.awt.*;

class LayoutFlow1a extends Frame{
	  LayoutFlow1()
	             {
		         setLayout (new FlowLayout());

		    		 add (new Button("ok"));


	             setSize(400,300);

                 setVisible(true);
			     }

 public static void main(String args[]){
	    {
		new LayoutFlow1();
	    }

}

}