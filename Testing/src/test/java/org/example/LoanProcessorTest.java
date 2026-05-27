package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoanProcessorTest {

    @ParameterizedTest(name = "TC_{index}: Age={0}, Income={1}, Score={2}, Emp={3} => Expected: {4}")
    @CsvSource({
            "17, 20.0, 600, C, Invalid Input",
            "30, 4.9, 600, C, Invalid Input",
            "45, 50.0, 851, C, Invalid Input",
            "25, 15.0, 701, X, Invalid Input",

            "18, 5.0, 300, F, REJECT",
            "65, 500.0, 500, C, REJECT",
            "22, 14.9, 501, C, REJECT",
            "25, 10.0, 850, F, REJECT",
            "30, 5.0, 701, C, MANUAL REVIEW",
            "40, 15.0, 600, C, APPROVE",
            "64, 500.0, 750, C, APPROVE",
            "35, 15.0, 700, F, MANUAL REVIEW"
    })
    @DisplayName("Kiểm thử module phân loại rủi ro tín dụng")
    void testProcessLoan(int age, double income, int creditScore, String employment, String expectedResult) {
        String actualResult = LoanProcessor.processLoan(age, income, creditScore, employment);

        assertEquals(expectedResult, actualResult,
                "Lỗi tại kịch bản: age=" + age + ", income=" + income + ", score=" + creditScore + ", emp=" + employment);
    }
}