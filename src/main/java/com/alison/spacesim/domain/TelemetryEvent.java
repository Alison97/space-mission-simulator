package com.alison.spacesim.domain;

import java.time.Instant;

/**
 * An immutable snapshot of the mission after one step.
 *
 * @param step step number, 0 or greater
 * @param status mission status after the step, not null
 * @param altitudeKm altitude in kilometers, 0 or greater
 * @param fuelLeft total fuel left, 0 or greater
 * @param message human readable description, not blank
 * @param at when the event happened, not null
 */
public record TelemetryEvent(
    int step,
    MissionStatus status,
    double altitudeKm,
    double fuelLeft,
    String message,
    Instant at) {

  /** Compact constructor: validates the data. Java assigns the fields after it runs. */
  public TelemetryEvent {
    if (step < 0) {
      throw new IllegalArgumentException("Step must be 0 or greater");
    }
    if (status == null) {
      throw new IllegalArgumentException("Status must not be null");
    }
    if (altitudeKm < 0) {
      throw new IllegalArgumentException("Altitude must be 0 or greater");
    }
    if (fuelLeft < 0) {
      throw new IllegalArgumentException("Fuel left must be 0 or greater");
    }
    if (message == null || message.isBlank()) {
      throw new IllegalArgumentException("Message must not be null or blank");
    }
    if (at == null) {
      throw new IllegalArgumentException("Timestamp must not be null");
    }
  }

  /** Creates an event that happens now. */
  public static TelemetryEvent of(
      int step, MissionStatus status, double altitudeKm, double fuelLeft, String message) {
    return new TelemetryEvent(step, status, altitudeKm, fuelLeft, message, Instant.now());
  }
}
