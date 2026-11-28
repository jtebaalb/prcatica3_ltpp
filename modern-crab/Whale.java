import greenfoot.*;

/**
 * Write a description of class Lobster here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Whale extends Actor
{
    int numOfWorms = 0;

    public void act()
    {
        move(3);


        if (Greenfoot.getRandomNumber(100) < 10)
        {
            turn(Greenfoot.getRandomNumber(90)-45);
        }

        
        if (isAtEdge())
        {
            turn(180);
        }

        
        Worm worm = (Worm)getOneObjectAtOffset(0, 0, Worm.class);

        if (worm != null)
        {
            numOfWorms++;
            getWorld().removeObject(worm);
            aumentarTamano();
            Greenfoot.playSound("eating.wav");
        }

        
        Lobster lobster = (Lobster)getOneIntersectingObject(Lobster.class);

        if (lobster != null)
        {
            getWorld().removeObject(lobster);
            aumentarTamano();
        }

        
        Crab crab = (Crab)getOneIntersectingObject(Crab.class);

        if (crab != null)
        {
            getWorld().removeObject(crab);

            getWorld().showText("La ballena gana",
                                getWorld().getWidth()/2,
                                getWorld().getHeight()/2);

            Greenfoot.stop();
        }
    }

    public void aumentarTamano()
    {
        GreenfootImage imagen = getImage();

        int ancho = imagen.getWidth();
        int alto = imagen.getHeight();

        imagen.scale(ancho + 10, alto + 10);
    }
}