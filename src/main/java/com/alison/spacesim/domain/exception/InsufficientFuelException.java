package com.alison.spacesim.domain.exception;

import java.util.Locale;

/** Thrown when a stage does not have enough fuel for the next step. */
public class InsufficientFuelException extends IllegalStateException {
  private final double requested;
  private final double available;

  /**
   * Creates the exception.
   *
   * @param requested fuel the step needs
   * @param available fuel left in the tank
   */
  public InsufficientFuelException(double requested, double available) {
    super(
        String.format(Locale.ROOT, "Requested %.1f but only %.1f available", requested, available));
    this.requested = requested;
    this.available = available;
  }

  public double getRequested() {
    return requested;
  }

  public double getAvailable() {
    return available;
  }
}
