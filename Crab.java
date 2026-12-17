import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * David Pla Cortés
 * Pavel Naumov Mogylko
 * El cangrejo se mueve, cambia de dirección al presionar las flechas de derecha e izquierda
 * Cuando choca con un gusano se lo come
 * Si el gusano comido es un gusano especial, aumenta el tiempo de juego
 */
public class Crab extends Actor
{
    public void act() 
    {
        move(3);//El cangrejo se mueve a velocidad normal
        if (Greenfoot.isKeyDown("left")) turn(-3);//El cangrejo gira en sentido de las agujas del reloj
        if (Greenfoot.isKeyDown("right")) turn(3);//El cangrejo gira en sentido contrario a las agujas del reloj
        Worm worm = (Worm) getOneIntersectingObject(Worm.class);//Asigno gusano a la variable gusano para mejor legibilidad
        if (worm != null) {//Si se encuentra gusano
            getWorld().removeObject(worm); //Quitar gusano
            Greenfoot.playSound("eating.wav"); //Ñam sonido

            if (worm instanceof SpecialWorm) { //Si es un gusano especial
                CrabWorld world = (CrabWorld) getWorld(); //Asignamos el mundo a la variable world (para que funcione el método de debajo y sea legible)
                world.incrementTime(5); // Sumar 5 segundos al tiempo
            }

            
            
        }
    }
}

