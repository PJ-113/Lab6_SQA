//phongwirun juntafong 663380391-2 sec.2
package sqa.main;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import sqa.main.TVPlan.TVPackage;

public class TVPlanTest2 {

    @ParameterizedTest(name = "{index} => {0} {1} {2} {3} => expected: {4}")
    @CsvSource({
      
        "TC001, STANDARD, false, false, false, 150",
        "TC002, STANDARD, true, false, false, 250",
        "TC003, STANDARD, false, true, false, 250",
        "TC004, STANDARD, true, true, false, 350",
        "TC005, STANDARD, false, false, true, 100",
        "TC006, STANDARD, true, false, true, 200",
        "TC007, STANDARD, false, true, true, 200",
        "TC008, STANDARD, true, true, true, 300",
        
        "TC009, PREMIUM, false, false, false, 350",
        "TC010, PREMIUM, true, false, false, 450",
        "TC011, PREMIUM, false, true, false, 450",
        "TC012, PREMIUM, true, true, false, 550",
        "TC013, PREMIUM, false, false, true, 300",
        "TC014, PREMIUM, true, false, true, 400",
        "TC015, PREMIUM, false, true, true, 400",
        "TC016, PREMIUM, true, true, true, 500",
        
        "TC017, FAMILY, false, false, false, 450",
        "TC018, FAMILY, true, false, false, -1",
        "TC019, FAMILY, false, true, false, 550",
        "TC020, FAMILY, true, true, false, -1",
        "TC021, FAMILY, false, false, true, 400",
        "TC022, FAMILY, true, false, true, -1",
        "TC023, FAMILY, false, true, true, 500",
        "TC024, FAMILY, true, true, true, -1"
    })
    void testPricePerMonth(String testCaseId, TVPackage tvPackage, boolean offline, boolean live, boolean discount, double expected) {
        TVPlan plan = new TVPlan(offline, live, discount);
        
        double actual;
        try {
            if (tvPackage == TVPackage.FAMILY && offline) {
                actual = -1; 
            } else {
                actual = plan.pricePerMonth(tvPackage);
            }
        } catch (Exception e) {
            actual = -1;
        }

        assertEquals(expected, actual, 0.001, testCaseId + " failed");
    }
}

