package Mundo.Poblacion;

import java.util.ArrayDeque;
import java.util.Deque;

public final class PopsStatistics {
    /// Atributos
    private long animalBirthCount;
    private long plantBirthCount;
    private long animalDeathCount;
    private long plantDeathCount;
    private long killCount;
    private long movementCount;
    private final Deque<String> recentEvents = new ArrayDeque<>();

    /// Métodos
    public long getBirthCount() {
        return animalBirthCount + plantBirthCount;
    }

    public long getAnimalBirthCount() {
        return animalBirthCount;
    }

    public long getPlantBirthCount() {
        return plantBirthCount;
    }

    public long getDeathCount() {
        return animalDeathCount + plantBirthCount;
    }

    public long getAnimalDeathCount() {
        return animalDeathCount;
    }

    public long getPlantDeathCount() {
        return plantDeathCount;
    }

    public long getKillCount() {
        return killCount;
    }

    public long getMovementCount() {
        return movementCount;
    }

    /// Registros
    public void recordAnimalBirth() {
        animalBirthCount++;
    }

    public void recordPlantBirth() {
        plantBirthCount++;
    }

    public void recordAnimalDeath() {
        animalDeathCount++;
    }

    public void recordPlantDeath() {
        plantDeathCount++;
    }

    public void recordKill() {
        killCount++;
    }

    public void recordMovement() {
        movementCount++;
    }

    /// Eventos
    public void addEvent(String event) {
        recentEvents.addLast(event);

        if (recentEvents.size() > 100) {
            recentEvents.removeFirst();
        }
    }

    public Deque<String> getRecentEvents() {
        return recentEvents;
    }
}
