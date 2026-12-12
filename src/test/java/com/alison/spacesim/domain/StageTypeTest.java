package com.alison.spacesim.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

@Disabled("ALI-7")
class StageTypeTest {

  @Test
  void values_areBoosterUpperStageAndCapsule() {
    assertThat(StageType.values())
        .containsExactly(StageType.BOOSTER, StageType.UPPER_STAGE, StageType.CAPSULE);
  }

  @Test
  void fuelPerStep_hasTheValueOfEachType() {
    assertThat(StageType.BOOSTER.fuelPerStep()).isEqualTo(120.0);
    assertThat(StageType.UPPER_STAGE.fuelPerStep()).isEqualTo(40.0);
    assertThat(StageType.CAPSULE.fuelPerStep()).isEqualTo(5.0);
  }

  @ParameterizedTest
  @EnumSource(StageType.class)
  void fuelPerStep_isAlwaysPositive(StageType type) {
    assertThat(type.fuelPerStep()).isPositive();
  }
}
