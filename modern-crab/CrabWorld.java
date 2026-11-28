import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class CrabWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CrabWorld extends World
{
    long tiempoInicio = System.currentTimeMillis();
    int tiempoTotal = 60;

    public CrabWorld()
    {
        super(560, 560, 1);

        // Crear el cangrejo en el centro
        Crab crab = new Crab();
        addObject(crab, getWidth()/2, getHeight()/2);

        // Crear los gusanos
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
        long tiempoTranscurrido =
            (System.currentTimeMillis() - tiempoInicio)/1000;

        long tiempoRestante = tiempoTotal - tiempoTranscurrido;

        showText("Tiempo: " + tiempoRestante, 100, 20);

        if (tiempoRestante <= 0)
        {
            if (!getObjects(Worm.class).isEmpty())
            {
                showText("Has perdido", getWidth()/2, getHeight()/2);
            }

            Greenfoot.stop();
        }
    }
}
