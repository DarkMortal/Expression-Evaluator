package evaluator;

import java.util.ArrayList;
import java.util.List;

/**
 * This is the interface for the ExpressionEvaluator class
 * @author Saptarshi Dey
 * @since March 2025
 * @version 1.0
 */

public interface Evaluator {

    /** Binary operators in the order in which the evaluator applies them. */
    List<Character> terminalSymbols = new ArrayList<>(){{
        add('^'); add('/'); add('*'); add('-'); add('+');
    }};

    /**
     * Evaluates an expression and formats its complex result.
     *
     * @param equation the expression to evaluate
     * @param precision the number of fractional digits used for rounding
     * @param verbose whether to print intermediate calculations
     * @return the formatted result
     * @throws Exception if the expression cannot be evaluated
     */
    String evaluateEquation(String equation,int precision, boolean verbose) throws Exception;
}
