#include<stdio.h>
#include<conio.h>

struct student
{
   char name[50];
   char roll[10];
   float quiz[4];
};

void main()
{
   clrscr();
   struct student std[100];
   int N,i,j;
   float average,sum,max;

   printf("How many students?\nAns:");
   scanf("%d",&N);

   for(i=0;i<N;i++)
   {
      sum=0.0;
      max=0;
      printf("\n\nStudent: %d\n",i+1);
      printf("Name: ");
      scanf("%s",std[i].name);
      printf("Roll: ");
      scanf("%s",std[i].roll);
      printf("\nGive 4 quiz marks: \n");
      for(j=0;j<4;j++)
      {
	 printf("Quiz %d: ",j+1);
	 scanf("%f",&std[i].quiz[j]);
	 sum+=std[i].quiz[j];
	 if(std[i].quiz[j]>max)
	 {
	    max=std[i].quiz[j];
	 }
      }
      average=sum/4;
      printf("Average quiz number of student %d is: %.3f\n",(i+1),average);
      printf("Maximum of 4 quiz number of student %d is: %f",(i+1),max);
   }
   getch();
}