package com.alison.spacesim.domain;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Read-only calculations over a rocket and the telemetry of its mission.
 *
 * <p>Rule for this class: no {@code for} or {@code while} loops, only streams.
 */
public class MissionReport {

  // TODO(ALI-11): declara los atributos privados: el cohete y la lista de eventos.

  /**
   * Creates a report.
   *
   * @param rocket the rocket, not null
   * @param events telemetry events, not null (may be empty)
   */
  public MissionReport(Rocket rocket, List<TelemetryEvent> events) {
    // TODO(ALI-11): rocket null o events null → IllegalArgumentException.
    //  Guarda una copia de events (como hiciste en Rocket).
  }

  /** Sum of the fuel of the stages that are not separated. */
  public double totalFuelLeft() {
    // TODO(ALI-11): stream de las etapas → filtra las no separadas → mapToDouble → sum.
    //  El ejemplo de la issue es casi esto mismo.
    throw new UnsupportedOperationException("TODO(ALI-11)");
  }

  /** Highest altitude in the telemetry, or empty if there are no events. */
  public Optional<Double> maxAltitude() {
    // TODO(ALI-11): pista: map(TelemetryEvent::altitudeKm) y luego max(...).
    //  max necesita un Comparator. Busca Comparator.naturalOrder() o Double::compare.
    throw new UnsupportedOperationException("TODO(ALI-11)");
  }

  /** Events grouped by status, keeping the original order inside each group. */
  public Map<MissionStatus, List<TelemetryEvent>> eventsByStatus() {
    // TODO(ALI-11): pista: collect(Collectors.groupingBy(...)).
    throw new UnsupportedOperationException("TODO(ALI-11)");
  }

  /** The event with the highest step number, or empty if there are no events. */
  public Optional<TelemetryEvent> lastEvent() {
    // TODO(ALI-11): "last" = el de mayor step, NO el último de la lista (pueden venir
    //  desordenados). Pista: max(Comparator.comparingInt(...)). Nunca devuelvas null.
    throw new UnsupportedOperationException("TODO(ALI-11)");
  }
}
