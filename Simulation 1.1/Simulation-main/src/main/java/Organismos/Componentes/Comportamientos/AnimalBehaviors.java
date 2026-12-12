package Organismos.Componentes.Comportamientos;

/** Flyweight: una única instancia sin estado de cada comportamiento, compartida por todos los animales. */
public class AnimalBehaviors {
    public static final Behavior EXPLORE = new Explore();
    public static final Behavior FLEE = new Flee();
    public static final Behavior GRAZING = new Grazing();
    public static final Behavior HUNT = new Hunt();
    public static final Behavior FORAGE = new Forage();
    public static final Behavior MATING = new Mating();
    public static final Behavior REST = new Rest();
}
