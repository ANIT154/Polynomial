package components.polynomial;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

import org.junit.Test;

/**
 * JUnit test fixture for the constructors, kernel methods, and
 * {@code Standard} methods of {@code Polynomial1L}.
 *
 * Expected polynomial values are built with {@code createFromArgs} and
 * compared with actual values using {@code assertEquals}.
 */
public final class Polynomial1LTest {

    /*
     * Helpers ----------------------------------------------------------------
     */

    /**
     * Creates a polynomial from its coefficients, constant term first. For
     * example, {@code createFromArgs(5, -1, 3)} is {@code 3x^2 - x + 5},
     * and {@code createFromArgs()} is the zero polynomial.
     *
     * @param coefficients
     *            the coefficients, from the constant term upward
     * @return the new polynomial
     */
    private static Polynomial createFromArgs(int... coefficients) {
        Polynomial polynomial = new Polynomial1L();
        for (int exponent = 0; exponent < coefficients.length; exponent++) {
            if (coefficients[exponent] != 0) {
                polynomial.setCoefficient(exponent, coefficients[exponent]);
            }
        }
        return polynomial;
    }

    /*
     * Constructor tests ------------------------------------------------------
     */

    @Test
    public void testNoArgumentConstructorIsZero() {
        Polynomial p = new Polynomial1L();
        assertEquals(createFromArgs(), p);
    }

    @Test
    public void testArrayConstructorEmptyArray() {
        Polynomial p = new Polynomial1L(new int[] {});
        assertEquals(createFromArgs(), p);
    }

    @Test
    public void testArrayConstructorAllZeros() {
        Polynomial p = new Polynomial1L(new int[] {0, 0, 0});
        assertEquals(createFromArgs(), p);
    }

    @Test
    public void testArrayConstructorConstant() {
        Polynomial p = new Polynomial1L(new int[] {7});
        assertEquals(createFromArgs(7), p);
    }

    @Test
    public void testArrayConstructorTypical() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        assertEquals(createFromArgs(5, 0, -3, 2), p);
    }

    @Test
    public void testArrayConstructorIgnoresTrailingZeros() {
        Polynomial p = new Polynomial1L(new int[] {1, 2, 0, 0});
        assertEquals(createFromArgs(1, 2), p);
    }

    @Test
    public void testArrayConstructorDoesNotAliasArray() {
        int[] coefficients = {1, 2, 3};
        Polynomial p = new Polynomial1L(coefficients);
        coefficients[0] = 100;
        coefficients[2] = 0;
        assertEquals(createFromArgs(1, 2, 3), p);
    }

    /*
     * Kernel method tests: setCoefficient ------------------------------------
     */

    @Test
    public void testSetCoefficientConstantOnZero() {
        Polynomial p = new Polynomial1L();
        p.setCoefficient(0, 4);
        assertEquals(createFromArgs(4), p);
        assertEquals(0, p.degree());
        assertEquals(4, p.coefficient(0));
    }

    @Test
    public void testSetCoefficientHighExponentOnZero() {
        Polynomial p = new Polynomial1L();
        p.setCoefficient(3, 2);
        assertEquals(createFromArgs(0, 0, 0, 2), p);
        assertEquals(3, p.degree());
        assertEquals(2, p.coefficient(3));
        assertEquals(0, p.coefficient(0));
        assertEquals(0, p.coefficient(1));
        assertEquals(0, p.coefficient(2));
    }

    @Test
    public void testSetCoefficientAddsNewTermBelowDegree() {
        Polynomial p = new Polynomial1L(new int[] {1, 0, 0, 1});
        p.setCoefficient(1, -6);
        assertEquals(createFromArgs(1, -6, 0, 1), p);
    }

    @Test
    public void testSetCoefficientAddsNewTermAboveDegree() {
        Polynomial p = new Polynomial1L(new int[] {1, 1});
        p.setCoefficient(4, 3);
        assertEquals(createFromArgs(1, 1, 0, 0, 3), p);
    }

    @Test
    public void testSetCoefficientReplacesExistingTerm() {
        Polynomial p = new Polynomial1L(new int[] {1, 2, 3});
        p.setCoefficient(1, 9);
        assertEquals(createFromArgs(1, 9, 3), p);
    }

    @Test
    public void testSetCoefficientNegative() {
        Polynomial p = new Polynomial1L(new int[] {1, 2, 3});
        p.setCoefficient(2, -3);
        assertEquals(createFromArgs(1, 2, -3), p);
    }

    @Test
    public void testSetCoefficientZeroRemovesMiddleTerm() {
        Polynomial p = new Polynomial1L(new int[] {1, 2, 3});
        p.setCoefficient(1, 0);
        assertEquals(createFromArgs(1, 0, 3), p);
    }

    @Test
    public void testSetCoefficientZeroRemovesLeadingTermAndLowersDegree() {
        Polynomial p = new Polynomial1L(new int[] {1, 2, 0, 0, 5});
        p.setCoefficient(4, 0);
        assertEquals(createFromArgs(1, 2), p);
    }

    @Test
    public void testSetCoefficientZeroRemovesOnlyTerm() {
        Polynomial p = new Polynomial1L(new int[] {0, 0, 8});
        p.setCoefficient(2, 0);
        assertEquals(createFromArgs(), p);
    }

    @Test
    public void testSetCoefficientZeroOnMissingTermChangesNothing() {
        Polynomial p = new Polynomial1L(new int[] {1, 0, 3});
        p.setCoefficient(1, 0);
        p.setCoefficient(10, 0);
        assertEquals(createFromArgs(1, 0, 3), p);
    }

    @Test
    public void testSetCoefficientExtremeValues() {
        Polynomial p = new Polynomial1L();
        p.setCoefficient(0, Integer.MIN_VALUE);
        p.setCoefficient(1, Integer.MAX_VALUE);
        assertEquals(createFromArgs(Integer.MIN_VALUE, Integer.MAX_VALUE),
                p);
        assertEquals(1, p.degree());
        assertEquals(Integer.MIN_VALUE, p.coefficient(0));
        assertEquals(Integer.MAX_VALUE, p.coefficient(1));
    }

    /*
     * Kernel method tests: coefficient ---------------------------------------
     */

    @Test
    public void testCoefficientOfZeroPolynomial() {
        Polynomial p = new Polynomial1L();
        assertEquals(0, p.coefficient(0));
        assertEquals(0, p.coefficient(7));
        assertEquals(createFromArgs(), p);
    }

    @Test
    public void testCoefficientPresentTerm() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        assertEquals(-3, p.coefficient(2));
        assertEquals(createFromArgs(5, 0, -3, 2), p);
    }

    @Test
    public void testCoefficientConstantTerm() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        assertEquals(5, p.coefficient(0));
        assertEquals(createFromArgs(5, 0, -3, 2), p);
    }

    @Test
    public void testCoefficientMissingTermBelowDegree() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        assertEquals(0, p.coefficient(1));
        assertEquals(createFromArgs(5, 0, -3, 2), p);
    }

    @Test
    public void testCoefficientAboveDegree() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        assertEquals(0, p.coefficient(4));
        assertEquals(createFromArgs(5, 0, -3, 2), p);
    }

    /*
     * Kernel method tests: degree --------------------------------------------
     */

    @Test
    public void testDegreeOfZeroPolynomial() {
        Polynomial p = new Polynomial1L();
        assertEquals(0, p.degree());
        assertEquals(createFromArgs(), p);
    }

    @Test
    public void testDegreeOfNonZeroConstant() {
        Polynomial p = new Polynomial1L(new int[] {-4});
        assertEquals(0, p.degree());
        assertEquals(createFromArgs(-4), p);
    }

    @Test
    public void testDegreeOfLinear() {
        Polynomial p = new Polynomial1L(new int[] {0, 1});
        assertEquals(1, p.degree());
        assertEquals(createFromArgs(0, 1), p);
    }

    @Test
    public void testDegreeOfTypical() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        assertEquals(3, p.degree());
        assertEquals(createFromArgs(5, 0, -3, 2), p);
    }

    @Test
    public void testDegreeOfSparseHighDegree() {
        final int highExponent = 1000;
        Polynomial p = new Polynomial1L();
        p.setCoefficient(highExponent, 1);
        p.setCoefficient(0, 1);
        assertEquals(highExponent, p.degree());
        assertEquals(1, p.coefficient(highExponent));
        assertEquals(0, p.coefficient(highExponent - 1));
        assertEquals(1, p.coefficient(0));
    }

    /*
     * Standard method tests: clear -------------------------------------------
     */

    @Test
    public void testClearOnZero() {
        Polynomial p = new Polynomial1L();
        p.clear();
        assertEquals(createFromArgs(), p);
    }

    @Test
    public void testClearOnNonZero() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        p.clear();
        assertEquals(createFromArgs(), p);
    }

    @Test
    public void testClearThenReuse() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        p.clear();
        p.setCoefficient(1, 1);
        assertEquals(createFromArgs(0, 1), p);
    }

    /*
     * Standard method tests: newInstance -------------------------------------
     */

    @Test
    public void testNewInstanceFromZero() {
        Polynomial p = new Polynomial1L();
        Polynomial q = p.newInstance();
        assertEquals(createFromArgs(), q);
        assertEquals(createFromArgs(), p);
        assertNotSame(p, q);
    }

    @Test
    public void testNewInstanceFromNonZero() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        Polynomial q = p.newInstance();
        assertEquals(createFromArgs(), q);
        assertEquals(createFromArgs(5, 0, -3, 2), p);
        assertNotSame(p, q);
    }

    @Test
    public void testNewInstanceHasSameDynamicType() {
        Polynomial p = new Polynomial1L(new int[] {1});
        Polynomial q = p.newInstance();
        assertEquals(p.getClass(), q.getClass());
    }

    @Test
    public void testNewInstanceIsIndependent() {
        Polynomial p = new Polynomial1L(new int[] {1, 2});
        Polynomial q = p.newInstance();
        q.setCoefficient(3, 3);
        assertEquals(createFromArgs(1, 2), p);
        assertEquals(createFromArgs(0, 0, 0, 3), q);
    }

    /*
     * Standard method tests: transferFrom ------------------------------------
     */

    @Test
    public void testTransferFromNonZeroIntoZero() {
        Polynomial p = new Polynomial1L();
        Polynomial source = new Polynomial1L(new int[] {5, 0, -3, 2});
        p.transferFrom(source);
        assertEquals(createFromArgs(5, 0, -3, 2), p);
        assertEquals(createFromArgs(), source);
    }

    @Test
    public void testTransferFromZeroIntoNonZero() {
        Polynomial p = new Polynomial1L(new int[] {5, 0, -3, 2});
        Polynomial source = new Polynomial1L();
        p.transferFrom(source);
        assertEquals(createFromArgs(), p);
        assertEquals(createFromArgs(), source);
    }

    @Test
    public void testTransferFromNonZeroIntoNonZero() {
        Polynomial p = new Polynomial1L(new int[] {1, 1});
        Polynomial source = new Polynomial1L(new int[] {0, 0, 4});
        p.transferFrom(source);
        assertEquals(createFromArgs(0, 0, 4), p);
        assertEquals(createFromArgs(), source);
    }

    @Test
    public void testTransferFromLeavesNoAlias() {
        Polynomial p = new Polynomial1L();
        Polynomial source = new Polynomial1L(new int[] {1, 2});
        p.transferFrom(source);
        source.setCoefficient(0, 9);
        assertEquals(createFromArgs(1, 2), p);
        assertEquals(createFromArgs(9), source);
    }
}
