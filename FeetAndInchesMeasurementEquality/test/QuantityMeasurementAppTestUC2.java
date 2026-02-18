package FeetAndInchesMeasurementEquality;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTestUC2 {

    
    @Test
    void testFeetEquality_SameValue() {
        assertTrue(QuantityMeasurementAppUC2.areFeetEqual(1.0, 1.0));
    }

    @Test
    void testFeetEquality_DifferentValue() {
        assertFalse(QuantityMeasurementAppUC2.areFeetEqual(1.0, 2.0));
    }

    @Test
    void testFeetEquality_NullComparison() {
        QuantityMeasurementAppUC2.Feet f1 = new QuantityMeasurementAppUC2.Feet(1.0);
        assertFalse(f1.equals(null));
    }

    @Test
    void testFeetEquality_SameReference() {
        QuantityMeasurementAppUC2.Feet f1 = new QuantityMeasurementAppUC2.Feet(1.0);
        assertTrue(f1.equals(f1));
    }



    @Test
    void testInchesEquality_SameValue() {
        assertTrue(QuantityMeasurementAppUC2.areInchesEqual(5.0, 5.0));
    }

    @Test
    void testInchesEquality_DifferentValue() {
        assertFalse(QuantityMeasurementAppUC2.areInchesEqual(5.0, 10.0));
    }

    @Test
    void testInchesEquality_NullComparison() {
        QuantityMeasurementAppUC2.Inches i1 = new QuantityMeasurementAppUC2.Inches(5.0);
        assertFalse(i1.equals(null));
    }

    @Test
    void testInchesEquality_SameReference() {
        QuantityMeasurementAppUC2.Inches i1 = new QuantityMeasurementAppUC2.Inches(5.0);
        assertTrue(i1.equals(i1));
    }

    @Test
    void testNonNumericInput() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityMeasurementAppUC2.Feet(Double.NaN));

        assertThrows(IllegalArgumentException.class,
                () -> new QuantityMeasurementAppUC2.Inches(Double.POSITIVE_INFINITY));
    }
}

