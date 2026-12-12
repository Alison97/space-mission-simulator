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
    // TODO(ALI-10): valida cada componente. Todos los errores → IllegalArgumentException.
    //  - step < 0
    //  - status null
    //  - altitudeKm < 0
    //  - fuelLeft < 0
    //  - message null o en blanco
    //  - at null
    //  En un constructor compacto NO escribes `this.step = step`: Java lo hace por ti al final.
  }

  /** Creates an event that happens now. */
  public static TelemetryEvent of(
      int step, MissionStatus status, double altitudeKm, double fuelLeft, String message) {
    // TODO(ALI-10): crea el evento con Instant.now() como `at`.
    //  Llama al constructor (new TelemetryEvent(...)) para que también pase por la validación.
    throw new UnsupportedOperationException("TODO(ALI-10)");
  }
}
