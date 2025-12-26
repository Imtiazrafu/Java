import java.io.*;

class Box{

private int width;
private int height;
private int depth;

Box(int a,int b, int c){
	width=a;
	height=b;
	depth=c;
	}

Box(Box ob){
    width=ob.width;
    height=ob.height;
    depth=ob.depth;
    }

void print(){
 	System.out.println("Box width="+width);
 	System.out.println("Box height="+height);
 	System.out.println("Box depth="+depth);
 	}

int w(){
	return width;
	}

int h(){
	return height;
	}

int d(){
	return depth;
	}

}

class Boxweight extends Box{

	int weight;

Boxweight(Boxweight ob){
	super(ob);
	weight=ob.weight;
	}

Boxweight(int d,int e,int f,int g){
	super(d,e,f);
	weight=g;
	}

void print(){
	super.print();
	System.out.println("Box weight="+weight);
    }

}

class Shipment extends Boxweight{

	double cost;
	double volume;

Shipment(Shipment ob){
	super(ob);
	cost=ob.cost;
    }

Shipment(int h,int i,int j,int k,double l){
	super(h,i,j,k);
	cost=l;
    }

void volume(){
	int m,n,o;
	m=super.w();
	n=super.h();
	o=super.d();
	volume=m*n*o;
    }

void print(){
	super.print();
	System.out.println("Box volume="+volume);
	System.out.println("Box cost="+cost);
}
}


class Mainclass3{

public static void main(String args[])throws IOException
{


		Shipment ship[]=new Shipment[2];

for(int p=0;p<3;p++){

	int q,r,s,t;
	float u;


	BufferedReader x1=new BufferedReader(new InputStreamReader(System.in));
	String s1;
	int i1;
	s1=x1.readLine();
	i1=Integer.parseInt(s1);
	q=i1;


	BufferedReader x2=new BufferedReader(new InputStreamReader(System.in));
	String s2;
	int i2;
	s2=x2.readLine();
	i2=Integer.parseInt(s2);
	r=i2;


	BufferedReader x3=new BufferedReader(new InputStreamReader(System.in));
	String s3;
	int i3;
	s3=x3.readLine();
	i3=Integer.parseInt(s3);
	s=i3;

	BufferedReader x4=new BufferedReader(new InputStreamReader(System.in));
	String s4;
	int i4;
	s4=x4.readLine();
	i4=Integer.parseInt(s4);
	t=i4;

	BufferedReader x5=new BufferedReader(new InputStreamReader(System.in));
	String s5;
	float i5;
	s5=x5.readLine();
	i5=Float.parseFloat(s5);
	u=i5;



    ship[p]=new Shipment(q,r,s,t,u);
    ship[p].volume();
	ship[p].print();

	}
	}
}



