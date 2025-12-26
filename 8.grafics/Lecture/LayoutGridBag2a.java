
import java.awt.*;
class LayoutGridBag2a extends Frame{
	  GridBagLayout bag=new GridBagLayout();
	  GridBagConstraints gbc=new GridBagConstraints();


	  LayoutGridBag2a()
	       {

	       setTitle("From2 Example");
	       setLayout(bag);
	       gbc.fill=GridBagConstraints.BOTH;
	       gbc.insets=new Insets(5,5,5,5);
	       gbc.weightx=10;
	       gbc.weighty=10;

	       addComponent(0,0,1,1,new Label("Name"));
	       addComponent(0,1,1,4,new TextField("Rahim",30));
           addComponent(1,0,1,1,new Label("Gender"));
           addComponent(1,1,1,2,radio());


           addComponent(2,0,1,4,new Label());
           addComponent(3,0,1,4,new Label());

           addComponent(4,0,1,2,new Button("submit"));
           addComponent(2,2,1,2,new Button("cancel"));

                 setSize(500,300);

		   	     setVisible(true);

          }


          Component radio(){
			        Panel p=new Panel ();
			        CheckboxGroup cbg= new CheckboxGroup();
			             p.add( new Checkbox ("M",cbg,true));

                         p.add( new Checkbox("F",cbg,false));
                         return p;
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
		new LayoutGridBag2a();
	    }



}

}