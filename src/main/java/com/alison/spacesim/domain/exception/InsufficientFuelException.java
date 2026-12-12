package com.alison.spacesim.domain.exception;

/** Thrown when a stage does not have enough fuel for the next step. */
public class InsufficientFuelException extends IllegalStateException {

  // TODO(ALI-9): ¿por qué `extends IllegalStateException` y no `extends RuntimeException`?
  //  IllegalStateException YA es una RuntimeException (unchecked). Al heredar de ella, esta
  //  excepción "es una" IllegalStateException, así que los tests de ALI-8 que esperan
  //  IllegalStateException siguen pasando. Eso es polimorfismo.

  // TODO(ALI-9): guarda requested y available en atributos privados y finales.

  /**
   * Creates the exception.
   *
   * @param requested fuel the step needs
   * @param available fuel left in the tank
   */
  public InsufficientFuelException(double requested, double available) {
    // TODO(ALI-9): el mensaje debe ser exactamente: "Requested 120.0 but only 30.0 available"
    //  - Usa String.format o "...".formatted(...) con %.1f, como en el ejemplo de la issue.
    //  - ⚠️ Trampa: tu Windows está en español, y ahí %.1f escribe "120,0" (con coma). El test
    //    usa un idioma con coma a propósito. Busca cómo pasarle un Locale a String.format
    //    para que siempre use punto (pista: Locale.ROOT).
    super("TODO(ALI-9)");
  }

  public double getRequested() {
    throw new UnsupportedOperationException("TODO(ALI-9)");
  }

  public double getAvailable() {
    throw new UnsupportedOperationException("TODO(ALI-9)");
  }
}
