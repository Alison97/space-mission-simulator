package com.alison.spacesim.domain;

/**
 * The states a mission goes through, in order.
 *
 * <p>PLANNED → FUELING → LIFTOFF → STAGE_SEPARATION → ORBIT → COMPLETED. Any non-final state can
 * also go to FAILED.
 */
public enum MissionStatus {
  PLANNED(false),
  FUELING(false),
  LIFTOFF(false),
  STAGE_SEPARATION(false),
  ORBIT(false),
  COMPLETED(true),
  FAILED(true);

  private final boolean isFinal;

  MissionStatus(boolean isFinal) {
    this.isFinal = isFinal;
  }

  /** Returns true if the mission cannot advance from this state. */
  public boolean isFinal() {
    return isFinal;
  }
}
