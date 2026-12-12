package com.alison.spacesim.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@Disabled("ALI-10")
class TelemetryEventTest {

  private static final Instant AT = Instant.parse("2026-12-14T10:00:00Z");

  @Test
  void constructor_keepsAllValues() {
    TelemetryEvent event =
        new TelemetryEvent(2, MissionStatus.LIFTOFF, 12.5, 480.0, "Liftoff!", AT);

    assertThat(event.step()).isEqualTo(2);
    assertThat(event.status()).isEqualTo(MissionStatus.LIFTOFF);
    assertThat(event.altitudeKm()).isEqualTo(12.5);
    assertThat(event.fuelLeft()).isEqualTo(480.0);
    assertThat(event.message()).isEqualTo("Liftoff!");
    assertThat(event.at()).isEqualTo(AT);
  }

  @Test
  void zeroValues_areValid() {
    TelemetryEvent event = new TelemetryEvent(0, MissionStatus.PLANNED, 0.0, 0.0, "Ready", AT);

    assertThat(event.step()).isZero();
  }

  @Test
  void eventsWithTheSameData_areEqual() {
    TelemetryEvent first = new TelemetryEvent(1, MissionStatus.FUELING, 0.0, 500.0, "Fuel", AT);
    TelemetryEvent second = new TelemetryEvent(1, MissionStatus.FUELING, 0.0, 500.0, "Fuel", AT);

    assertThat(first).isEqualTo(second).hasSameHashCodeAs(second);
    assertThat(first.toString()).contains("FUELING", "Fuel");
  }

  @Test
  void constructor_rejectsNegativeStep() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new TelemetryEvent(-1, MissionStatus.PLANNED, 0.0, 0.0, "Ready", AT));
  }

  @Test
  void constructor_rejectsNullStatus() {
    assertThrows(
        IllegalArgumentException.class, () -> new TelemetryEvent(0, null, 0.0, 0.0, "Ready", AT));
  }

  @Test
  void constructor_rejectsNegativeAltitude() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new TelemetryEvent(0, MissionStatus.PLANNED, -0.1, 0.0, "Ready", AT));
  }

  @Test
  void constructor_rejectsNegativeFuel() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new TelemetryEvent(0, MissionStatus.PLANNED, 0.0, -0.1, "Ready", AT));
  }

  @ParameterizedTest
  @NullAndEmptySource
  @ValueSource(strings = {"   "})
  void constructor_rejectsBlankMessage(String message) {
    assertThrows(
        IllegalArgumentException.class,
        () -> new TelemetryEvent(0, MissionStatus.PLANNED, 0.0, 0.0, message, AT));
  }

  @Test
  void constructor_rejectsNullInstant() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new TelemetryEvent(0, MissionStatus.PLANNED, 0.0, 0.0, "Ready", null));
  }

  @Test
  void of_usesTheCurrentInstant() {
    Instant before = Instant.now();

    TelemetryEvent event = TelemetryEvent.of(3, MissionStatus.ORBIT, 400.0, 20.0, "In orbit");

    Instant after = Instant.now();
    assertThat(event.at()).isBetween(before, after);
    assertThat(event.step()).isEqualTo(3);
    assertThat(event.status()).isEqualTo(MissionStatus.ORBIT);
  }

  @Test
  void of_alsoValidates() {
    assertThrows(
        IllegalArgumentException.class,
        () -> TelemetryEvent.of(-1, MissionStatus.ORBIT, 400.0, 20.0, "In orbit"));
  }
}
