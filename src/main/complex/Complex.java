package complex;

/**
 * A complex number in Cartesian form.
 *
 * @param real the real component
 * @param imaginary the imaginary component
 * 
 * @author Saptarshi Dey
 * @since March 2025
 * @version 1.0
 */

public record Complex(double real, double imaginary) implements complex.ComplexInterface {
    @Override
    public Complex add(Complex other) {
        return new Complex(real + other.real, imaginary + other.imaginary);
    }

    @Override
    public Complex subtract(Complex other) {
        return new Complex(real - other.real, imaginary - other.imaginary);
    }

    @Override
    public Complex multiply(Complex other) {
        return new Complex(real * other.real - imaginary * other.imaginary,
                real * other.imaginary + imaginary * other.real);
    }

    @Override
    public Complex divide(Complex other) {
        double denominator = other.real * other.real + other.imaginary * other.imaginary;
        return new Complex((real * other.real + imaginary * other.imaginary) / denominator,
                (imaginary * other.real - real * other.imaginary) / denominator);
    }

    @Override
    public double mod() {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    @Override
    public double arg() {
        return Math.atan2(imaginary, real);
    }

    @Override
    public Complex conjugate() {
        return new Complex(real, -imaginary);
    }

    @Override
    public Complex pow(double power) {
        double modulus = Math.pow(mod(), power);
        double argument = power * arg();
        return new Complex(modulus * Math.cos(argument), modulus * Math.sin(argument));
    }

    @Override
    public Complex pow(Complex power) {
        if (power.real == 0 && power.imaginary == 0)
            return new Complex(1, 0);
        if (power.imaginary == 0)
            return this.pow(power.real);
        return this.log(Math.E).multiply(power).exp();
    }

    @Override
    public Complex reciprocal() {
        double denominator = real * real + imaginary * imaginary;
        return new Complex(real / denominator, -imaginary / denominator);
    }

    @Override
    public Complex exp() {
        double expReal = Math.exp(real);
        return new Complex(expReal * Math.cos(imaginary), expReal * Math.sin(imaginary));
    }

    @Override
    public Complex sin() {
        return new Complex(Math.sin(real) * Math.cosh(imaginary), Math.cos(real) * Math.sinh(imaginary));
    }

    @Override
    public Complex cos() {
        return new Complex(Math.cos(real) * Math.cosh(imaginary), -Math.sin(real) * Math.sinh(imaginary));
    }

    @Override
    public Complex log(double base) {
        double base_ = Math.log(base);
        return new Complex(Math.log(mod()) / base_, arg() / base_);
    }

    @Override
    public Complex multiply(double number) {
        return new Complex(this.real * number, this.imaginary * number);
    }

    /**
     * Formats the number after rounding its components to the requested precision.
     *
     * @param precision Precision of fractional part of the real and imaginary
     *                  values
     * @return String representation of the Complex number
     */
    public String toString(int precision) {
        double t_real = Double.parseDouble(String.format("%." + precision + "f", real));
        double t_imaginary = Double.parseDouble(String.format("%." + precision + "f", imaginary));

        if (t_real == 0.0 && t_imaginary == 0.0)
            return String.format("%." + precision + "f", t_real);
        if (t_real == 0.0)
            return imaginary + "i";
        if (t_imaginary == 0.0)
            return Double.toString(t_real);
        if (t_imaginary == 1.0)
            return "(" + t_real + " + i)";
        String real_part = String.format("%." + precision + "f", real);
        String imaginary_part = imaginary < 0.0 ? String.format("- %.2fi", -imaginary)
                : String.format("+ %." + precision + "fi", imaginary);
        return "(" + t_real + " " + imaginary_part + ")";
    }

    @Override
    public String toString() {
        return toString(2);
    }
}
