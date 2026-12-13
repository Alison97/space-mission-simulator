package com.alison.spacesim.domain.exception;

/** Thrown when every stage of a rocket has already been separated. */
public class NoActiveStageException extends IllegalStateException {
  private final String rocketName;

  /**
   * Creates the exception.
   *
   * @param rocketName name of the rocket without active stages
   */
  public NoActiveStageException(String rocketName) {
    super("Rocket " + rocketName + " has no active stage");
    this.rocketName = rocketName;
  }

  public String getRocketName() {
    return rocketName;
  }
}
