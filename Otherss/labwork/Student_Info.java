class Student_Info{

String name;
long ID;
int mark;

char m[][]=new char[5][2];



void calculate_Grade(int i,int j){

if(mark>=80){
m[i][j]='A';
m[i][j+1]='+';
}
else if((mark>=75)&&(mark<80)){
m[i][j]='A';


}
else if((mark>=70)&&(mark<75)){
m[i][j]='A';
m[i][j+1]='-';
}
else if((mark>=65)&&(mark<70)){
m[i][j]='B';
m[1][j+1]='+';
}
else if((mark>=60)&&(mark<65)){
m[i][j]='B';


}
else if((mark>=55)&&(mark<60)){
m[i][j]='B';
m[i][j+1]='-';
}
else if((mark>=50)&&(mark<55)){
m[i][j]='C';
m[i][j+1]='+';
}
else if((mark>=45)&&(mark<50)){
m[i][j]='C';


}
else if((mark>=40)&&(mark<50)){
m[i][j]='D';


}
else
{
m[i][j]='F';

}

}



void display(){
int i,j=0;
for(i=0;i<5;i++){

System.out.println("Student Grade : "+m[i][j]+m[i][j+1]);
System.out.println("\n");
}

}

} 