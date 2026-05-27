package com.example.session11_it211_bai1;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class ShippingFeeCalculatorTest {
    private final ShippingFeeCalculator calculator =
            new ShippingFeeCalculator();

    @Test
    void shouldCalculateFeeForWeightLessThanOrEqualOneKg() {
        double fee = calculator.calculateFee(1, 5);

        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void shouldCalculateFeeForIntegerWeightAndDistanceBetween10And50() {
        double fee = calculator.calculateFee(3, 20);

        // 50000 + 2*10000 + (20-10)*5000
        assertThat(fee).isEqualTo(120000);
    }

    @Test
    void shouldCalculateFeeForDecimalWeightAndDistanceGreaterThan50() {
        double fee = calculator.calculateFee(2.3, 60);

        // weight:
        // 50000 + ceil(1.3)*10000 = 70000
        //
        // distance:
        // 40*5000 + 10*4000 = 240000
        //
        // total = 310000

        assertThat(fee).isEqualTo(310000);
    }

    @Test
    void shouldCalculateFeeAtBoundary10Km() {
        double fee = calculator.calculateFee(1, 10);

        // distance fee = 0
        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void shouldCalculateFeeAtBoundary50Km() {
        double fee = calculator.calculateFee(1, 50);
        // 40*5000 = 200000
        // total = 250000
        assertThat(fee).isEqualTo(250000);
    }

    @Test
    void shouldThrowExceptionWhenWeightIsInvalid() {
        assertThatThrownBy(() ->
                calculator.calculateFee(0, 30))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    void shouldThrowExceptionWhenDistanceIsInvalid() {
        assertThatThrownBy(() ->
                calculator.calculateFee(1, -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}