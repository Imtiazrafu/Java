import java.awt.*;
import java.awt.event.*;


class MenuItem1 extends Frame{
public static void main(String args[]){

	Frame frm=new Frame();

	      frm.setTitle("Java Form");
	      frm.setSize(400,200);

	      MenuBar mbr=new MenuBar();
		          frm.setMenuBar(mbr);


		          Menu fmenu=new Menu("File");

                       fmenu.add(new MenuItem("new"));
		               fmenu.addSeparator();
                  mbr.add(fmenu);


                  Menu fmenu1=new Menu("Exit");

			           fmenu1.add(new MenuItem("Reload"));
			           fmenu1.add(new MenuItem("Shutdown"));
			           fmenu1.addSeparator();
			      mbr.add(fmenu1);


			      Menu fmenu2=new Menu("View");

				  	   fmenu2.add(new MenuItem("Fullscreen"));
				  	   fmenu2.add(new MenuItem("Documents"));
				  	   fmenu2.addSeparator();
			      mbr.add(fmenu2);


        frm.setSize(300,200);
	    frm.setVisible(true);




  }
}

