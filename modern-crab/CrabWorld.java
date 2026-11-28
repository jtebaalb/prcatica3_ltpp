import greenfoot.*;

/**
 * Write a description of class Lobster here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CrabWorld extends World
{
    long tiempoInicio = System.currentTimeMillis();
    int tiempoTotal = 60;

    Crab crab = new Crab();
    Lobster lobster = new Lobster();
    Whale whale = new Whale();

    public CrabWorld()
    {
        super(560, 560, 1);

        addObject(crab, getWidth()/2, getHeight()/2);
        addObject(lobster, 100, 100);
        addObject(whale, 450, 450);

        int numWorms = 10;
        for (int i = 0; i < numWorms; i++)
        {
            boolean especial = Greenfoot.getRandomNumber(100) < 20;

            Worm worm = new Worm(especial);

            addObject(worm, Greenfoot.getRandomNumber(getWidth()),
                            Greenfoot.getRandomNumber(getHeight()));
        }
    }

    public void aumentarTiempo(int segundos)
    {
        tiempoTotal += segundos;
    }

    public void act()
    {
        showText("Cangrejo: " + crab.numOfWorms, 100, 50);
        showText("Langosta: " + lobster.numOfWorms, 450, 50);
        showText("Ballena: " + whale.numOfWorms, 280, 50);

        if (getObjects(Worm.class).isEmpty())
        {
            if (lobster.getWorld() == null ||
                crab.numOfWorms > lobster.numOfWorms)
            {
                showText("El cangrejo gana",
                         getWidth()/2, getHeight()/2);
            }
            else if (lobster.numOfWorms > crab.numOfWorms)
            {
                showText("La langosta gana",
                         getWidth()/2, getHeight()/2);
            }
            else
            {
                showText("Empate",
                         getWidth()/2, getHeight()/2);
            }

            Greenfoot.stop();
            return;
        }

        long tiempoTranscurrido =
            (System.currentTimeMillis() - tiempoInicio)/1000;

        long tiempoRestante = tiempoTotal - tiempoTranscurrido;

        showText("Tiempo: " + tiempoRestante, 280, 20);

        if (tiempoRestante <= 0)
        {
            showText("El cangrejo ha perdido",
                     getWidth()/2, getHeight()/2);

            Greenfoot.stop();
        }
    }
}