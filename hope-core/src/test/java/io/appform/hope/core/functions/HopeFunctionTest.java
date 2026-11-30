package io.appform.hope.core.functions;

import io.appform.hope.core.functions.testFunction1.TestFunction1;
import io.appform.hope.core.values.BooleanValue;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class HopeFunctionTest {

    @Test
    void returnTypeIsResolvedAndMemoised() {
        final TestFunction1 function = new TestFunction1();
        assertEquals(BooleanValue.class, function.getReturnType().getRawType());
        assertSame(function.getReturnType(), function.getReturnType());
    }
}
