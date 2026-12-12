package com.alison.spacesim.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@Disabled("ALI-8")
class StageTest {

  @Test
  void newStage_isFullAndAttached() {
    Stage stage = new Stage(StageType.BOOSTER, 360.0);

    assertThat(stage.getType()).isEqualTo(StageType.BOOSTER);
    assertThat(stage.getFuel()).isEqualTo(360.0);
    assertThat(stage.getMaxFuel()).isEqualTo(360.0);
    assertThat(stage.isSeparated()).isFalse();
    assertThat(stage.isEmpty()).isFalse();
  }

  @Test
  void constructor_rejectsNullType() {
    assertThrows(IllegalArgumentException.class, () -> new Stage(null, 100.0));
  }

  @ParameterizedTest
  @ValueSource(doubles = {0.0, -10.0})
  void constructor_rejectsNonPositiveMaxFuel(double maxFuel) {
    assertThrows(IllegalArgumentException.class, () -> new Stage(StageType.BOOSTER, maxFuel));
  }

  @Test
  void consumeFuel_burnsTheFuelPerStepOfItsType() {
    Stage booster = new Stage(StageType.BOOSTER, 360.0);
    Stage capsule = new Stage(StageType.CAPSULE, 20.0);

    booster.consumeFuel();
    capsule.consumeFuel();

    assertThat(booster.getFuel()).isEqualTo(240.0);
    assertThat(capsule.getFuel()).isEqualTo(15.0);
  }

  @Test
  void consumeFuel_untilTheTankIsEmpty() {
    Stage stage = new Stage(StageType.BOOSTER, 360.0);

    stage.consumeFuel();
    stage.consumeFuel();
    stage.consumeFuel();

    assertThat(stage.getFuel()).isZero();
    assertThat(stage.isEmpty()).isTrue();
  }

  @Test
  void consumeFuel_withNotEnoughFuel_throwsAndKeepsTheFuel() {
    Stage stage = new Stage(StageType.BOOSTER, 100.0);

    assertThrows(IllegalStateException.class, stage::consumeFuel);
    assertThat(stage.getFuel()).isEqualTo(100.0);
  }

  @Test
  void consumeFuel_onSeparatedStage_throws() {
    Stage stage = new Stage(StageType.BOOSTER, 360.0);
    stage.separate();

    assertThrows(IllegalStateException.class, stage::consumeFuel);
    assertThat(stage.getFuel()).isEqualTo(360.0);
  }

  @Test
  void separate_marksTheStageAsSeparated() {
    Stage stage = new Stage(StageType.UPPER_STAGE, 120.0);

    stage.separate();

    assertThat(stage.isSeparated()).isTrue();
  }

  @Test
  void separate_twice_throws() {
    Stage stage = new Stage(StageType.UPPER_STAGE, 120.0);
    stage.separate();

    assertThrows(IllegalStateException.class, stage::separate);
  }
}
