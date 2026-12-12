package com.alison.spacesim.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@Disabled("ALI-8")
class RocketTest {

  private final Stage booster = new Stage(StageType.BOOSTER, 360.0);
  private final Stage upperStage = new Stage(StageType.UPPER_STAGE, 120.0);
  private final Stage capsule = new Stage(StageType.CAPSULE, 20.0);

  private Rocket newRocket() {
    return new Rocket("Aurora", 50_000.0, List.of(booster, upperStage, capsule));
  }

  @Test
  void constructor_keepsNameMassAndStagesInOrder() {
    Rocket rocket = newRocket();

    assertThat(rocket.getName()).isEqualTo("Aurora");
    assertThat(rocket.getMassKg()).isEqualTo(50_000.0);
    assertThat(rocket.getStages()).containsExactly(booster, upperStage, capsule);
  }

  @ParameterizedTest
  @NullAndEmptySource
  @ValueSource(strings = {"   "})
  void constructor_rejectsBlankName(String name) {
    List<Stage> stages = List.of(booster);

    assertThrows(IllegalArgumentException.class, () -> new Rocket(name, 1_000.0, stages));
  }

  @ParameterizedTest
  @ValueSource(doubles = {0.0, -1.0})
  void constructor_rejectsNonPositiveMass(double massKg) {
    List<Stage> stages = List.of(booster);

    assertThrows(IllegalArgumentException.class, () -> new Rocket("Aurora", massKg, stages));
  }

  @Test
  void constructor_rejectsNullStages() {
    assertThrows(IllegalArgumentException.class, () -> new Rocket("Aurora", 1_000.0, null));
  }

  @Test
  void constructor_rejectsEmptyStages() {
    List<Stage> noStages = List.of();

    assertThrows(IllegalArgumentException.class, () -> new Rocket("Aurora", 1_000.0, noStages));
  }

  @Test
  void constructor_copiesTheStageList() {
    List<Stage> stages = new ArrayList<>(List.of(booster, upperStage));
    Rocket rocket = new Rocket("Aurora", 1_000.0, stages);

    stages.add(capsule);

    assertThat(rocket.getStages()).containsExactly(booster, upperStage);
  }

  @Test
  void getStages_cannotBeModified() {
    Rocket rocket = newRocket();
    List<Stage> stages = rocket.getStages();

    assertThrows(UnsupportedOperationException.class, () -> stages.add(capsule));
  }

  @Test
  void activeStage_isTheFirstStageAtStart() {
    assertThat(newRocket().activeStage()).isSameAs(booster);
  }

  @Test
  void separateActiveStage_makesTheNextStageActive() {
    Rocket rocket = newRocket();

    rocket.separateActiveStage();

    assertThat(booster.isSeparated()).isTrue();
    assertThat(rocket.activeStage()).isSameAs(upperStage);
  }

  @Test
  void activeStage_whenAllStagesAreSeparated_throws() {
    Rocket rocket = newRocket();
    rocket.separateActiveStage();
    rocket.separateActiveStage();
    rocket.separateActiveStage();

    assertThrows(IllegalStateException.class, rocket::activeStage);
    assertThrows(IllegalStateException.class, rocket::separateActiveStage);
  }
}
