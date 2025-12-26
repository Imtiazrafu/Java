
#include <graphics.h>
#include <stdio.h>
#include <conio.h>

void main()
{
   /* select a driver and mode that supports */
   /* multiple drawing colors.               */
   int gdriver = EGA, gmode = EGAHI;
   int x, y;
   char msg[80];

   /* initialize graphics and local variables */
   initgraph(&gdriver, &gmode, "c:\\tc\\bgi");

   x = getmaxx() / 2;
   y = getmaxy() / 2;

      /* select a new background color */
      setcolor(BLUE);

      /* output a messsage */
      sprintf(msg, "Color: BLUE");
      outtextxy(x, y, msg);
      getch();

   closegraph();
}
