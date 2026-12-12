package com.alison.spacesim.domain;

/**
 * The states a mission goes through, in order.
 *
 * <p>PLANNED → FUELING → LIFTOFF → STAGE_SEPARATION → ORBIT → COMPLETED. Any non-final state can
 * also go to FAILED.
 */
public enum MissionStatus {
  PLANNED,
  FUELING,
  LIFTOFF,
  STAGE_SEPARATION,
  ORBIT,
  COMPLETED,
  FAILED;

  // TODO(ALI-7): implementa isFinal().
  //  - Un estado es "final" cuando la misión ya no puede avanzar: COMPLETED y FAILED.
  //  - Todos los demás devuelven false.
  //  - Hay dos formas válidas, elige una:
  //      a) Un atributo: agrega un parámetro al constructor del enum, por ejemplo PLANNED(false),
  //         y guárdalo en un campo private final (mira el ejemplo Planet de la issue).
  //      b) Un switch sobre `this` que devuelva true o false.
  //  - Pregunta para pensar: ¿qué pasa con cada opción si mañana agregas un estado nuevo?

  /** Returns true if the mission cannot advance from this state. */
  public boolean isFinal() {
    throw new UnsupportedOperationException("TODO(ALI-7)");
  }
}
