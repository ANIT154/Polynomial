package components.polynomial;

import components.standard.Standard;

/**
 * Polynomial kernel component with primary methods.
 *
 * Each pair in the model represents one term. The first entry is a
 * non-negative exponent, and the second entry is a nonzero coefficient.
 * Each exponent appears in at most one pair. For example,
 * {@code 3x^2 - x + 5} is represented by {@code {(2, 3), (1, -1), (0, 5)}}.
 * The empty set represents the zero polynomial.
 *
 * @mathmodel type PolynomialKernel is modeled by finite set of
 *            (exponent: integer, coefficient: integer)
 * @initially <pre>
 * ():
 *  ensures
 *   this = {}
 * </pre>
 */
public interface PolynomialKernel extends Standard<Polynomial> {

    /**
     * Sets the coefficient of the term with the given exponent.
     *
     * @param exponent
     *            the exponent of the term to set
     * @param coefficient
     *            the new coefficient of the term
     * @updates this
     * @requires exponent >= 0
     * @ensures If coefficient is 0, this has no pair with the given exponent.
     *          Otherwise, this contains the pair (exponent, coefficient).
     *          The pairs with all other exponents are the same in this and #this.
     */
    void setCoefficient(int exponent, int coefficient);

    /**
     * Reports the coefficient of the term with the given exponent.
     *
     * @param exponent
     *            the exponent of the term to look up
     * @return the coefficient of the term, or 0 if the term is absent
     * @requires exponent >= 0
     * @ensures If this contains a pair with the given exponent, coefficient is
     *          the second entry of that pair. Otherwise, coefficient is 0.
     */
    int coefficient(int exponent);

    /**
     * Reports the degree of this polynomial.
     *
     * @return the largest exponent, or 0 for the zero polynomial
     * @ensures If this is empty, degree is 0. Otherwise, degree is the largest
     *          exponent among the pairs in this.
     */
    int degree();

}
