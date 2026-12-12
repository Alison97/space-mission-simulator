package com.alison.spacesim.domain;

/** The types of rocket stage. Each one burns a fixed amount of fuel per mission step. */
public enum StageType {
  // TODO(ALI-7): cada tipo necesita su consumo de combustible por paso:
  //  - BOOSTER       → 120.0
  //  - UPPER_STAGE   →  40.0
  //  - CAPSULE       →   5.0
  //  Pasos:
  //  1. Agrega el valor entre paréntesis a cada constante: BOOSTER(120.0), ...
  //  2. Declara un campo `private final double fuelPerStep;`
  //  3. Escribe el constructor del enum que lo recibe y lo guarda.
  //  4. Haz que fuelPerStep() devuelva el campo.
  BOOSTER,
  UPPER_STAGE,
  CAPSULE;

  /** Fuel burned by a stage of this type in one mission step. */
  public double fuelPerStep() {
    throw new UnsupportedOperationException("TODO(ALI-7)");
  }
}
