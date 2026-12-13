package com.alison.spacesim.domain;

import java.util.List;

/**
 * A rocket made of stages, ordered from the bottom (first to burn) to the top.
 *
 * <p>The active stage is the first stage that has not been separated yet.
 */
public class Rocket {

  private final String name;
  private final double massKg;
  private final List<Stage> stages;

  /**
   * Creates a rocket.
   *
   * @param name rocket name, not blank
   * @param massKg dry mass in kilograms, greater than 0
   * @param stages stages in burn order, at least one
   */
  public Rocket(String name, double massKg, List<Stage> stages) {

    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name cannot be null or blank");
    }
    this.name = name;

    if (massKg <= 0.0) {
      throw new IllegalArgumentException("Mass must be greater than 0");
    }
    this.massKg = massKg;

    if (stages == null || stages.isEmpty()) {
      throw new IllegalArgumentException("Stages cannot be null or empty");
    }
    this.stages = List.copyOf(stages);
  }

  public String getName() {
    return name;
  }

  public double getMassKg() {
    return massKg;
  }

  /** Returns the stages in burn order. The returned list cannot be modified. */
  public List<Stage> getStages() {
    return stages;
  }

  /** Returns the first stage that is not separated. */
  public Stage activeStage() {
    for (Stage stage : stages) {
      if (!stage.isSeparated()) {
        return stage;
      }
    }
    //  TODO(ALI-9): cambia esa excepción por NoActiveStageException.
    throw new IllegalStateException("All stages are separated");
  }

  /** Separates the active stage, so the next one becomes active. */
  public void separateActiveStage() {
    activeStage().separate();
  }
}
