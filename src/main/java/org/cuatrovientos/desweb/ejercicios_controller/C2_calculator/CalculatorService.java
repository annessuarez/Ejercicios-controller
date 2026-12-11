package org.cuatrovientos.desweb.ejercicios_controller.C2_calculator;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

	public int add(int left, int right) {
		return left + right;
	}

	public int sub(int left, int right) {
		return left - right;
	}

	public int mul(int left, int right) {
		return left * right;
	}

	public int div(int left, int right) {
		if (right == 0) {
			throw new IllegalArgumentException("No se puede dividir entre cero.");
		}
		return left / right;
	}
}