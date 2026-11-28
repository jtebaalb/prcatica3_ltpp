import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Worm here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Worm extends Actor
{
    /**
     * Act - do whatever the Worm wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private boolean especial;

    public Worm(boolean especial)
    {
        this.especial = especial;
    }

    public boolean isEspecial()
    {
        return especial;
    }
    public void act()
    {
        move(2);
        if(getX() <= 5 || getX() >= getWorld().getWidth() - 5){
            turn(180);
        }
        if (especial && Greenfoot.getRandomNumber(100) < 25){
            turn(180);
        }
    }    
}
