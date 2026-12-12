package com.alison.spacesim.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.alison.spacesim.domain.exception.InsufficientFuelException;
import com.alison.spacesim.domain.exception.InvalidMissionTransitionException;
import com.alison.spacesim.domain.exception.NoActiveStageException;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@Disabled("ALI-9")
class DomainExceptionsTest {

  private Locale originalLocale;

  @BeforeEach
  void useALocaleWithDecimalComma() {
    // Spanish (Colombia) writes 120,0 instead of 120.0: messages must not depend on it.
    originalLocale = Locale.getDefault();
    Locale.setDefault(Locale.forLanguageTag("es-CO"));
  }

  @AfterEach
  void restoreLocale() {
    Locale.setDefault(originalLocale);
  }

  // --- The exceptions themselves ---

  @Test
  void insufficientFuel_hasDataAndMessage() {
    InsufficientFuelException exception = new InsufficientFuelException(120.0, 30.0);

    assertThat(exception.getRequested()).isEqualTo(120.0);
    assertThat(exception.getAvailable()).isEqualTo(30.0);
    assertThat(exception).hasMessage("Requested 120.0 but only 30.0 available");
  }

  @Test
  void noActiveStage_hasDataAndMessage() {
    NoActiveStageException exception = new NoActiveStageException("Aurora");

    assertThat(exception.getRocketName()).isEqualTo("Aurora");
    assertThat(exception).hasMessage("Rocket Aurora has no active stage");
  }

  @Test
  void invalidMissionTransition_hasDataAndMessage() {
    InvalidMissionTransitionException exception =
        new InvalidMissionTransitionException(MissionStatus.COMPLETED, MissionStatus.FUELING);

    assertThat(exception.getFrom()).isEqualTo(MissionStatus.COMPLETED);
    assertThat(exception.getTo()).isEqualTo(MissionStatus.FUELING);
    assertThat(exception).hasMessage("Cannot go from COMPLETED to FUELING");
  }

  @Test
  void domainExceptions_areUncheckedIllegalStateExceptions() {
    assertThat(new InsufficientFuelException(1.0, 0.0)).isInstanceOf(IllegalStateException.class);
    assertThat(new NoActiveStageException("Aurora")).isInstanceOf(IllegalStateException.class);
    assertThat(new InvalidMissionTransitionException(MissionStatus.FAILED, MissionStatus.ORBIT))
        .isInstanceOf(RuntimeException.class);
  }

  // --- Stage and Rocket use them ---

  @Test
  void stage_withNotEnoughFuel_throwsInsufficientFuel() {
    Stage stage = new Stage(StageType.BOOSTER, 100.0);

    InsufficientFuelException exception =
        assertThrows(InsufficientFuelException.class, stage::consumeFuel);

    assertThat(exception.getRequested()).isEqualTo(120.0);
    assertThat(exception.getAvailable()).isEqualTo(100.0);
  }

  @Test
  void rocket_withoutActiveStage_throwsNoActiveStage() {
    Rocket rocket = new Rocket("Aurora", 1_000.0, List.of(new Stage(StageType.CAPSULE, 20.0)));
    rocket.separateActiveStage();

    NoActiveStageException exception =
        assertThrows(NoActiveStageException.class, rocket::activeStage);

    assertThat(exception.getRocketName()).isEqualTo("Aurora");
  }
}
