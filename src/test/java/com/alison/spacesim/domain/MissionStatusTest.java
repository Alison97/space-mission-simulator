package com.alison.spacesim.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

@Disabled("ALI-7")
class MissionStatusTest {

  @Test
  void values_areInMissionOrder() {
    assertThat(MissionStatus.values())
        .containsExactly(
            MissionStatus.PLANNED,
            MissionStatus.FUELING,
            MissionStatus.LIFTOFF,
            MissionStatus.STAGE_SEPARATION,
            MissionStatus.ORBIT,
            MissionStatus.COMPLETED,
            MissionStatus.FAILED);
  }

  @ParameterizedTest
  @EnumSource(
      value = MissionStatus.class,
      names = {"COMPLETED", "FAILED"})
  void isFinal_isTrueForCompletedAndFailed(MissionStatus status) {
    assertThat(status.isFinal()).isTrue();
  }

  @ParameterizedTest
  @EnumSource(
      value = MissionStatus.class,
      names = {"COMPLETED", "FAILED"},
      mode = EnumSource.Mode.EXCLUDE)
  void isFinal_isFalseForEveryOtherStatus(MissionStatus status) {
    assertThat(status.isFinal()).isFalse();
  }
}
