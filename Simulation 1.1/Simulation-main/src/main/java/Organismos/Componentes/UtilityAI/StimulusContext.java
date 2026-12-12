package Organismos.Componentes.UtilityAI;

import Organismos.Animal;

public interface StimulusContext {
    boolean plantSeen();
    boolean preySeen(Animal observer);

    default boolean mateSeen(Animal observer) {
        return false;
    }

    default int nearestPredatorDistance(Animal observer) {
        return Integer.MAX_VALUE;
    }

    default boolean corpseSeen(Animal observer) {
        return false;
    }
}
