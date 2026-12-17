import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * David Pla Cortés
 * Pavel Naumov Mogylko
 * El escenario principal del juego
 * Tiempos, probabilidad de gusanos especiales, frames y spawneo
 * 
 */
public class CrabWorld extends World
{
    private int timeLeft = 10; //Tiempo máximo en segundos
    private int specialWormChance = 20; //Probabilidad de que un gusano sea especial
    private int timeElapsed = 0; //Tiempo transcurrido en frames
    private int fps = 60; //A cuantos frames va Greenfoot para cálculos de tiempo
    public CrabWorld()
    {   super(600, 400, 1); //Uso super porque no encuentro métodos para poner las dimensiones del mundo
        prepare(); //Spawneamos las cosas en el mundo (método debajo del todo)
        Greenfoot.start(); //Comienza el juego                      
    }
    public void incrementTime(int seconds) {
    timeLeft += seconds; //Sumar el tiempo extra dado a los segundos restantes
    showText("Time: " + timeLeft, 50, 20); //Actualizar el tiempo en pantalla
    }
    public void act() {
    timeElapsed++; //Contamos los segundos que han pasado
    
    if (getObjects(Worm.class).isEmpty()) { //Si no quedan más gusanos
        endGame("¡¡¡Ganaste!!! No quedan más gusanos");
    }    
    
    if (timeElapsed % fps == 0) { //Cada 60 frames pasa 1 segundo
        timeLeft--; //Asi que le restamos un segundo al tiempo
        showText("Time: " + timeLeft, 50, 20); //Actualizamos el tiempo en pantalla
    }
    
    if (timeLeft <= 0) { //Si no queda tiempo
        endGame("¡¡Perdiste!! Se acabó el tiempo!"); //Pierdes
    }

    
    }
     private void prepare() { //Nuestro populate
        Crab crab = new Crab(); //Nuevo cangrejo
        addObject(crab, getWidth() / 2, getHeight() / 2); //Cangrejo en el medio

        int wormCount = Greenfoot.getRandomNumber(10) + 10; //Entre 10 y 20 gusanos asignados a wormCount
        for (int i = 0; i < wormCount; i++) { //Por cada gusano
            Worm worm; //Inicializamos worm para usarlo en ifs
            if (Greenfoot.getRandomNumber(100) < specialWormChance) { //Si entra en el 20% de probabilidad de ser gusano especial
                worm = new SpecialWorm(); //Es un gusano especial
            } else {
                worm = new Worm(); //Es un gusano normal
            }
            addObject(worm, Greenfoot.getRandomNumber(getWidth()), Greenfoot.getRandomNumber(getHeight())); //Se añaden los gusanos aleatóriamente por las dimensiones del escenario
        }
    }

    public void endGame(String message) { //Método para terminar la partida
        showText(message, getWidth() / 2, getHeight() / 2); //Se imprime en medio de la pantalla un mensaje que será diferente depende de las condiciones
        Greenfoot.stop(); //Pausamos la partida
    }
}

