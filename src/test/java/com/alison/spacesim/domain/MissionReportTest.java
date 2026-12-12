package com.alison.spacesim.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@Disabled("ALI-11")
class MissionReportTest {

  private static final Instant AT = Instant.parse("2026-12-14T10:00:00Z");

  private final TelemetryEvent fueling = event(1, MissionStatus.FUELING, 0.0);
  private final TelemetryEvent liftoff = event(2, MissionStatus.LIFTOFF, 12.5);
  private final TelemetryEvent separation1 = event(3, MissionStatus.STAGE_SEPARATION, 80.0);
  private final TelemetryEvent separation2 = event(4, MissionStatus.STAGE_SEPARATION, 95.2);

  private Rocket rocket;

  private static TelemetryEvent event(int step, MissionStatus status, double altitudeKm) {
    return new TelemetryEvent(step, status, altitudeKm, 100.0, "Step " + step, AT);
  }

  @BeforeEach
  void setUp() {
    Stage booster = new Stage(StageType.BOOSTER, 360.0);
    Stage upperStage = new Stage(StageType.UPPER_STAGE, 120.0);
    Stage capsule = new Stage(StageType.CAPSULE, 20.0);
    rocket = new Rocket("Aurora", 50_000.0, List.of(booster, upperStage, capsule));

    rocket.separateActiveStage(); // booster separated: its 360.0 no longer counts
    upperStage.consumeFuel(); // 120.0 - 40.0 = 80.0
  }

  @Test
  void totalFuelLeft_sumsOnlyStagesThatAreNotSeparated() {
    MissionReport report = new MissionReport(rocket, List.of());

    assertThat(report.totalFuelLeft()).isEqualTo(100.0); // 80.0 + 20.0
  }

  @Test
  void totalFuelLeft_isZeroWhenAllStagesAreSeparated() {
    rocket.separateActiveStage();
    rocket.separateActiveStage();

    assertThat(new MissionReport(rocket, List.of()).totalFuelLeft()).isZero();
  }

  @Test
  void maxAltitude_isTheHighestAltitude() {
    MissionReport report =
        new MissionReport(rocket, List.of(fueling, separation2, liftoff, separation1));

    assertThat(report.maxAltitude()).contains(95.2);
  }

  @Test
  void eventsByStatus_groupsEventsAndKeepsTheirOrder() {
    MissionReport report =
        new MissionReport(rocket, List.of(fueling, liftoff, separation1, separation2));

    Map<MissionStatus, List<TelemetryEvent>> byStatus = report.eventsByStatus();

    assertThat(byStatus)
        .containsOnlyKeys(
            MissionStatus.FUELING, MissionStatus.LIFTOFF, MissionStatus.STAGE_SEPARATION);
    assertThat(byStatus.get(MissionStatus.FUELING)).containsExactly(fueling);
    assertThat(byStatus.get(MissionStatus.STAGE_SEPARATION))
        .containsExactly(separation1, separation2);
  }

  @Test
  void lastEvent_isTheEventWithTheHighestStep() {
    MissionReport report =
        new MissionReport(rocket, List.of(fueling, separation2, separation1, liftoff));

    assertThat(report.lastEvent()).contains(separation2);
  }

  @Test
  void withoutEvents_optionalsAreEmptyAndTheMapToo() {
    MissionReport report = new MissionReport(rocket, List.of());

    assertThat(report.maxAltitude()).isEmpty();
    assertThat(report.lastEvent()).isEmpty();
    assertThat(report.eventsByStatus()).isEmpty();
  }

  @Test
  void constructor_copiesTheEventList() {
    List<TelemetryEvent> events = new ArrayList<>(List.of(fueling));
    MissionReport report = new MissionReport(rocket, events);

    events.add(separation2);

    assertThat(report.lastEvent()).contains(fueling);
  }

  @Test
  void constructor_rejectsNullRocket() {
    List<TelemetryEvent> events = List.of();

    assertThrows(IllegalArgumentException.class, () -> new MissionReport(null, events));
  }

  @Test
  void constructor_rejectsNullEvents() {
    assertThrows(IllegalArgumentException.class, () -> new MissionReport(rocket, null));
  }
}
