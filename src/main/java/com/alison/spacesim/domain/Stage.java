package com.alison.spacesim.domain;

/**
 * One stage of a rocket: it has its own fuel tank and can be separated from the rocket.
 *
 * <p>A stage protects its own rules: its fuel is never negative and a separated stage cannot burn
 * fuel or be separated again.
 */
public class Stage {

  private final StageType type;
  private double fuel;
  private final double maxFuel;
  private boolean separated;

  /**
   * Creates a full, attached stage.
   *
   * @param type the stage type, not null
   * @param maxFuel tank capacity, greater than 0
   */
  public Stage(StageType type, double maxFuel) {
    if (type == null) {
      throw new IllegalArgumentException("Stage type cannot be null");
    }
    this.type = type;

    if (maxFuel <= 0.0) {
      throw new IllegalArgumentException("Max fuel must be greater than 0");
    }
    this.maxFuel = maxFuel;

    this.fuel = maxFuel;
    this.separated = false;
  }

  public StageType getType() {
    return type;
  }

  public double getFuel() {
    return fuel;
  }

  public double getMaxFuel() {
    return maxFuel;
  }

  public boolean isSeparated() {
    return separated;
  }

  /** Returns true when the tank has no fuel left. */
  public boolean isEmpty() {
    return fuel <= 0.0;
  }

  /** Burns the fuel of one mission step: {@code type.fuelPerStep()}. */
  public void consumeFuel() {
    if (isSeparated()) {
      throw new IllegalStateException("Stage is separated");
    }
    double fuelToConsumePerStep = type.fuelPerStep();

    if (fuel < fuelToConsumePerStep) {
      throw new IllegalStateException(
          "Not enough fuel: requested " + fuelToConsumePerStep + ", available " + fuel);
    }
    fuel -= fuelToConsumePerStep;

    //  TODO(ALI-9): cambia la excepción de "no alcanza" por InsufficientFuelException.
  }

  /** Separates this stage from the rocket. A stage can only be separated once. */
  public void separate() {
    if (isSeparated()) {
      throw new IllegalStateException("Stage is already separated");
    }
    this.separated = true;
  }
}
