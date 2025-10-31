package its.interview.leandrov.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

/**
 * Validator to check if a given string matches any constant in the specified enum class.
 */
public class EnumValidator implements ConstraintValidator<ValidEnum, String> {

  private Class<? extends Enum<?>> enumClass;

  @Override
  public void initialize(ValidEnum constraintAnnotation) {
    this.enumClass = constraintAnnotation.enumClass();
  }

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    if (value == null) return true;

    return Arrays.stream(enumClass.getEnumConstants())
            .map(Enum::name)
            .anyMatch(name -> name.equalsIgnoreCase(value));
  }
}
