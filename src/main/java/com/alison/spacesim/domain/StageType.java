package com.alison.spacesim.domain;

/** The types of rocket stage. Each one burns a fixed amount of fuel per mission step. */
public enum StageType {
  BOOSTER(120.0),
  UPPER_STAGE(40.0),
  CAPSULE(5.0);

  private final double fuelPerStep;

  StageType(double fuelPerStep) {
    this.fuelPerStep = fuelPerStep;
  }

  /** Fuel burned by a stage of this type in one mission step. */
  public double fuelPerStep() {
    return fuelPerStep;
  }
}
