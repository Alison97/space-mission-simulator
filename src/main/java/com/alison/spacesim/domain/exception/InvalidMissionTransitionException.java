package com.alison.spacesim.domain.exception;

import com.alison.spacesim.domain.MissionStatus;

/** Thrown when a mission tries to move to a state that is not allowed from its current state. */
public class InvalidMissionTransitionException extends IllegalStateException {
  private final MissionStatus from;
  private final MissionStatus to;

  /**
   * Creates the exception.
   *
   * @param from current status
   * @param to requested status
   */
  public InvalidMissionTransitionException(MissionStatus from, MissionStatus to) {
    super("Cannot go from " + from + " to " + to);
    this.from = from;
    this.to = to;
  }

  public MissionStatus getFrom() {
    return from;
  }

  public MissionStatus getTo() {
    return to;
  }
}
