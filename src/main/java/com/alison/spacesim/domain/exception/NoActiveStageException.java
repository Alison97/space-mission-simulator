package com.alison.spacesim.domain.exception;

/** Thrown when every stage of a rocket has already been separated. */
public class NoActiveStageException extends IllegalStateException {

  // TODO(ALI-9): guarda el nombre del cohete en un atributo privado y final.

  /**
   * Creates the exception.
   *
   * @param rocketName name of the rocket without active stages
   */
  public NoActiveStageException(String rocketName) {
    // TODO(ALI-9): el mensaje debe ser exactamente: "Rocket Aurora has no active stage"
    super("TODO(ALI-9)");
  }

  public String getRocketName() {
    throw new UnsupportedOperationException("TODO(ALI-9)");
  }
}
