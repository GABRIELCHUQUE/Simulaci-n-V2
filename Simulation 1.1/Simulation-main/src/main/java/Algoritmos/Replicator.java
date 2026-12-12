package Algoritmos;

/** Contrato del patrón Prototype: un objeto crea una nueva instancia a partir de sí mismo. */
public interface Replicator<T> {
    T replicate();
}
