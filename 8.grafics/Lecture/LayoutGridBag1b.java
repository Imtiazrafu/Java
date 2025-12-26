

import java.awt.*;

class LayoutGridBag1b extends Frame{
	  GridBagLayout bag=new GridBagLayout();
	  GridBagConstraints gbc=new GridBagConstraints();


	  LayoutGridBag1b()
	       {

	       setTitle("From1 Example");
	       setLayout(bag);
	       gbc.fill=GridBagConstraints.BOTH;
	       gbc.insets=new Insets(5,5,5,5);
	       gbc.weightx=10;
	       gbc.weighty=10;

	       addComponent(0,0,1,1,new Label("Name"));
	       addComponent(0,1,1,4,new TextField("Rahim",50));
           addComponent(1,0,1,1,new Label("Gender"));


           addComponent(2,0,1,4,new Label());
           addComponent(3,0,1,4,new Label());

           addComponent(4,0,1,2,new Button("submit"));
           addComponent(4,5,1,0,new Button("cancel"));

                 setSize(500,300);

		   	     setVisible(true);

          }




	    void addComponent(int row,int col, int high, int wide, Component comp)
	            {
				gbc.gridy=row;

			   	gbc.gridx=col;
			   	gbc.gridwidth=wide;
			   	gbc.gridheight=high;
			   	bag.setConstraints(comp,gbc);

	            add(comp);


                }

 public static void main(String args[]){
	    {
		new LayoutGridBag1b();
	    }



}

}