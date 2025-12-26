#include<stdio.h>
#include<conio.h>

void main()
{
   clrscr();
   FILE *fp;
   char ch;

   fp=fopen("c:\\work\\dest.txt","r");
   printf("The dest.txt contains: ");

   while((ch=getc(fp))!=EOF)
   {
      printf("%c ",ch);
   }
   fclose(fp);
   getch();
}