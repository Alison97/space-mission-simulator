package com.alison.spacesim.domain;

/**
 * One stage of a rocket: it has its own fuel tank and can be separated from the rocket.
 *
 * <p>A stage protects its own rules: its fuel is never negative and a separated stage cannot burn
 * fuel or be separated again.
 */
public class Stage {

  // TODO(ALI-8): declara los atributos PRIVADOS de la etapa:
  //  - el tipo (StageType)
  //  - el combustible actual
  //  - el combustible máximo (¿puede cambiar después de crear la etapa? → piensa en `final`)
  //  - si está separada o no

  /**
   * Creates a full, attached stage.
   *
   * @param type the stage type, not null
   * @param maxFuel tank capacity, greater than 0
   */
  public Stage(StageType type, double maxFuel) {
    // TODO(ALI-8): valida y luego asigna los atributos.
    //  - type null      → IllegalArgumentException
    //  - maxFuel <= 0   → IllegalArgumentException
    //  - La etapa nace LLENA (combustible actual = maxFuel) y NO separada.
  }

  public StageType getType() {
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  public double getFuel() {
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  public double getMaxFuel() {
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  public boolean isSeparated() {
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  /** Returns true when the tank has no fuel left. */
  public boolean isEmpty() {
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  /** Burns the fuel of one mission step: {@code type.fuelPerStep()}. */
  public void consumeFuel() {
    // TODO(ALI-8): resta type.fuelPerStep() al combustible actual.
    //  - Si la etapa está separada           → IllegalStateException
    //  - Si no alcanza el combustible        → IllegalStateException, y el combustible NO cambia
    //  Fíjate en el orden: primero validas y solo después modificas el estado.
    //  TODO(ALI-9): cambia la excepción de "no alcanza" por InsufficientFuelException.
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }

  /** Separates this stage from the rocket. A stage can only be separated once. */
  public void separate() {
    // TODO(ALI-8): marca la etapa como separada.
    //  - Si ya estaba separada → IllegalStateException
    throw new UnsupportedOperationException("TODO(ALI-8)");
  }
}
