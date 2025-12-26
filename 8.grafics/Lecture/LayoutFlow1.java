

import java.awt.*;

class LayoutFlow1 extends Frame{
	  LayoutFlow1()
	             {
		         setLayout (new FlowLayout());

		         for (int i=0;i<10;i++)
		             {
					 add (new Button("ok"+i));
				     }

	             setSize(400,300);

                 setVisible(true);
			     }

 public static void main(String args[]){
	    {
		new LayoutFlow1();
	    }

}

}