package complex;

/**
 * Arithmetic and elementary functions on complex numbers.
 * @author Saptarshi Dey
 * @since March 2025
 * @version 1.0
 */

public interface ComplexInterface {
    /**
     * Adds another complex number to this value.
     *
     * @param other the addend
     * @return the sum
     */
    Complex add(Complex other);

    /**
     * Subtracts another complex number from this value.
     *
     * @param other the value to subtract
     * @return the difference
     */
    Complex subtract(Complex other);

    /**
     * Multiplies this value by another complex number.
     *
     * @param other the complex factor
     * @return the product
     */
    Complex multiply(Complex other);

    /**
     * Scales both components by a real factor.
     *
     * @param number the scale factor
     * @return the scaled complex number
     */
    Complex multiply(double number);

    /**
     * Divides this value by another complex number.
     *
     * @param other the divisor
     * @return the quotient
     */
    Complex divide(Complex other);

    /**
     * Computes the distance from the origin in the complex plane.
     *
     * @return the modulus
     */
    double mod();

    /**
     * Computes the principal angle measured from the positive real axis.
     *
     * @return the argument in radians, between minus pi and pi inclusive
     */
    double arg();

    /**
     * Reverses the sign of the imaginary component.
     *
     * @return the complex conjugate
     */
    Complex conjugate();

    /**
     * Raises this value to a real power.
     *
     * @param power the real exponent
     * @return this value raised to the given power
     */
    Complex pow(double power);

    /**
     * Raises this value to a complex power using the principal argument.
     *
     * @param power the complex exponent
     * @return this value raised to the given power
     */
    Complex pow(Complex power);

    /**
     * Computes one divided by this value.
     *
     * @return the multiplicative inverse
     */
    Complex reciprocal();

    /**
     * Computes Euler's number raised to this value.
     *
     * @return the complex exponential
     */
    Complex exp();

    /**
     * Computes the complex sine with the real component in radians.
     *
     * @return the sine of this value
     */
    Complex sin();

    /**
     * Computes the complex cosine with the real component in radians.
     *
     * @return the cosine of this value
     */
    Complex cos();

    /**
     * Computes the principal logarithm in the given real base.
     * The real component is the natural logarithm of the modulus divided by
     * {@code ln(base)}. The imaginary component is the principal argument
     * in radians divided by the same factor.
     *
     * @param base a positive real base other than one
     * @return the complex logarithm in that base
     */
    Complex log(double base);
}
