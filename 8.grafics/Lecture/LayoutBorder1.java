

import java.awt.*;

class LayoutBorder1 extends Frame{
	  LayoutBorder1 (){

		       setLayout (new BorderLayout());

		       Button btn1=new Button("Up");
		       Button btn2=new Button("Down");
               Button btn3=new Button("Left");
               Button btn4=new Button("Right");
               Button btn5=new Button("Middle");


		       add(btn1,BorderLayout.NORTH);
		       add(btn2,BorderLayout.SOUTH);
               add(btn3,BorderLayout.EAST);
               add(btn4,BorderLayout.WEST);
               add(btn5,BorderLayout.CENTER);

	            setSize(400,300);

                setVisible(true);
			    }

 public static void main(String args[]){
	    {
		new LayoutBorder1();
	    }

}

}