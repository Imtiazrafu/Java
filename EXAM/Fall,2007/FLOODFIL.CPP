
 #include <graphics.h>
 #include <stdio.h>
 #include <conio.h>

 void main()
 {
    /* request auto detection */
    int gdriver = DETECT, gmode;

    /* initialize graphics, local variables*/
    initgraph(&gdriver, &gmode, "c:\\tc\\bgi");

    /* draw a border around the screen */
    rectangle(0, 0, getmaxx(), getmaxy());

    /* wait for a key */
    getch();

    /* fill in bounded region */
    floodfill(2, 2, getmaxcolor());

    getch();
    closegraph();
 }
