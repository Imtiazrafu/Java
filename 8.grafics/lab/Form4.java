

import java.awt.*;
import java.awt.event.*;


class Form4 extends Frame{
public static void main(String args[]){

	Frame frm=new Frame();

	      frm.setTitle("Java Form");

	      frm.setSize(400,200);
	      MenuBar mbr=new MenuBar();
		          frm.setMenuBar(mbr);

		          MyActionListener ob=new MyActionListener();//???

		          Menu fmenu=new Menu("File");
		          mbr.add(fmenu);
                  MenuItem ob1 = new MenuItem("new1");
		          fmenu.add(ob1);
		          ob1.addActionListener(ob);
		          fmenu.addSeparator();

                  fmenu.add(new MenuItem("new2"));
		          fmenu.addSeparator();



                  Menu fmenu1=new Menu("Help");
			      mbr.add(fmenu1);

				  fmenu1.add(new MenuItem("new1"));
				  fmenu1.addSeparator();

				  fmenu1.add(new MenuItem("new2"));
			      fmenu1.addSeparator();




	      frm.setVisible(true);

	      frm.addWindowListener(new WindowAdapter(){
			                    public void windowClosing(WindowEvent ob){
	                                                      System.exit(0);}

	                            });

  }
}

