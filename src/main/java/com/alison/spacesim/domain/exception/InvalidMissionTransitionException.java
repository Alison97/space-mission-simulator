package com.alison.spacesim.domain.exception;

import com.alison.spacesim.domain.MissionStatus;

/** Thrown when a mission tries to move to a state that is not allowed from its current state. */
public class InvalidMissionTransitionException extends IllegalStateException {

  // TODO(ALI-9): guarda `from` y `to` en atributos privados y finales.
  //  Esta excepción todavía no la usa nadie: la usarás en la Fase 3, cuando la misión avance
  //  paso a paso.

  /**
   * Creates the exception.
   *
   * @param from current status
   * @param to requested status
   */
  public InvalidMissionTransitionException(MissionStatus from, MissionStatus to) {
    // TODO(ALI-9): el mensaje debe ser exactamente: "Cannot go from COMPLETED to FUELING"
    super("TODO(ALI-9)");
  }

  public MissionStatus getFrom() {
    throw new UnsupportedOperationException("TODO(ALI-9)");
  }

  public MissionStatus getTo() {
    throw new UnsupportedOperationException("TODO(ALI-9)");
  }
}
