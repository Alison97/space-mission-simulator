package com.alison.spacesim.domain;

import java.util.List;

/**
 * A rocket made of stages, ordered from the bottom (first to burn) to the top.
 *
 * <p>The active stage is the first stage that has not been separated yet.
 */
public class Rocket {

  // TODO(ALI-8): declara los atributos PRIVADOS: nombre, masa en kg y la lista de etapas.

  /**
   * Creates a rocket.
   *
   * @param name rocket name, not blank
   * @param massKg dry mass in kilograms, greater than 0
   * @param stages stages in burn order, at least one
   */
  public Rocket(String name, double massKg, List<Stage> stages) {
    // TODO(ALI-8): valida y asigna.
    //  - name null o en blanco ("", "   ")  → IllegalArgumentException   (pista: String.isBlank())
    //  - massKg <= 0                        → IllegalArgumentException
    //  - stages null o vacía                → IllegalArgumentException
    //  - Guarda una COPIA de la lista, no la lista que te pasan (pista: List.copyOf).
    //    ¿Por qué? Si guardas la original, quien creó el cohete podría seguir cambiándola
    //    desde afuera y romper tus reglas. Hay un test que lo comprueba.
  }

  public String getName() {
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  public double getMassKg() {
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  /** Returns the stages in burn order. The returned list cannot be modified. */
  public List<Stage> getStages() {
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  /** Returns the first stage that is not separated. */
  public Stage activeStage() {
    // TODO(ALI-8): recorre las etapas en orden y devuelve la primera que no esté separada.
    //  - Si todas están separadas → IllegalStateException
    //  TODO(ALI-9): cambia esa excepción por NoActiveStageException.
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  /** Separates the active stage, so the next one becomes active. */
  public void separateActiveStage() {
    // TODO(ALI-8): reutiliza activeStage() y separate(). Son 1 o 2 líneas.
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }
}
