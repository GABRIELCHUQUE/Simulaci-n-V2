package Organismos.Componentes.Estados;

import Organismos.Componentes.Estados.Animal.AnimalState;
import Organismos.Componentes.Estados.Animal.AsleepAState;
import Organismos.Componentes.Estados.Animal.AwakeAState;
import Organismos.Componentes.Estados.Animal.DeadAState;
import Organismos.Componentes.Estados.Plantas.DayPState;
import Organismos.Componentes.Estados.Plantas.DeadPState;
import Organismos.Componentes.Estados.Plantas.NightPState;
import Organismos.Componentes.Estados.Plantas.PlantState;

/** Flyweight: un único objeto sin estado por estado, compartido por todos los organismos. */
public final class LifeformsStates {
    public static final PlantState PLANT_IN_DAY = new DayPState();
    public static final PlantState PLANT_IN_NIGHT = new NightPState();
    public static final PlantState PLANT_IS_DEAD = new DeadPState();

    public static final AnimalState ANIMAL_AWAKE = new AwakeAState();
    public static final AnimalState ANIMAL_ASLEEP = new AsleepAState();
    public static final AnimalState ANIMAL_IS_DEAD = new DeadAState();
}
