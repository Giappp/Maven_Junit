import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FactorialTest {
    Factorial testClass;
    @BeforeEach
    void initTest(){
        testClass = new Factorial();
    }
    @Test
    void test0Fact(){
        assertEquals(1, testClass.fact(0),"Factorial of 0 should be 1");
    }
    @Test
    void test1Fact(){
        assertEquals(1, testClass.fact(1),"Factorial of 1 should equals 1");
    }
    @Test
    void test5Fact(){
        assertEquals(120, testClass.fact(5),"Factorial of 5 should equals 5");
    }
    @ParameterizedTest(name = "{0}! = {1}",quoteTextArguments = false)
    @CsvSource(textBlock = """
            0,1
            1,1
            2,2
            3,6
            4,24
            5,120
            6,720
            """)
    void parameterizedTestFact(int testcase,int expectedResult){
        assertEquals(expectedResult,testClass.fact(testcase),
                () -> testcase + "! should equal " + expectedResult);
    }
}
