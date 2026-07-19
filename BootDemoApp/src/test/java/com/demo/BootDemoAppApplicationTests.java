package com.demo;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BootDemoAppApplicationTests {

	private Calculator calculator = new Calculator();

	@Test
	void contextLoads() {
	}

	@Test
	@Disabled
	void testSum() {

		int expectedResult = 17;

		int actualResult = calculator.doSum(12, 3, 2);

		assertThat(actualResult).isEqualTo(expectedResult);
	}

	@Test
	void testProduct() {

		int expectedResult = 6;

		int actualResult = calculator.doProduct(3, 2);

		assertThat(actualResult).isEqualTo(expectedResult);
	}

	@Test
	void testCompare() {

		Boolean actualResult = calculator.compareTwoNums(3, 3);

		assertThat(actualResult).isTrue();
	}
	
	
}
