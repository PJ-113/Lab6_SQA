//phongwirun juntafong 663380391-2 sec.2
package sqa.main;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import sqa.main.TVPlan.TVPackage;

public class TVPlanTest {
    @ParameterizedTest
    @CsvSource({
        "1, STANDARD, false, false, false, 150",
        "2, STANDARD, true, false, false, 250",
        "3, STANDARD, false, true, false, 250",
        "4, STANDARD, false, false, true, 100",
        "5, STANDARD, true, true, false, 350",
        "6, STANDARD, true, false, true, 200",
        "7, STANDARD, false, true, true, 200",
        "8, STANDARD, true, true, true, 300",
        "9, PREMIUM, false, false, false, 350",
        "10, PREMIUM, true, false, false, 450",
        "11, PREMIUM, false, true, false, 450",
        "12, PREMIUM, false, false, true, 300",
        "13, PREMIUM, true, true, false, 550",
        "14, PREMIUM, true, false, true, 400",
        "15, PREMIUM, false, true, true, 400",
        "16, PREMIUM, true, true, true, 500",
        "17, FAMILY, false, false, false, 450",
        "18, FAMILY, true, false, false, 550",
        "19, FAMILY, false, true, false, 550",
        "20, FAMILY, false, false, true, 400",
        "21, FAMILY, true, true, false, 650",
        "22, FAMILY, true, false, true, 500",
        "23, FAMILY, false, true, true, 500",
        "24, FAMILY, true, true, true, 600"
    })
    void testPricePerMonth(
            int caseNo, TVPackage pkg, boolean offline, boolean live, boolean discount, double expected) {
        TVPlan plan = new TVPlan(offline, live, discount);
        double result = plan.pricePerMonth(pkg);
        assertEquals(expected, result, "Case " + caseNo + " failed");
    }
}
