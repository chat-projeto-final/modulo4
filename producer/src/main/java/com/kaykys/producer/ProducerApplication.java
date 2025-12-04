package com.kaykys.producer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.kaykys.producer.entity.MathCalculation;
import com.kaykys.producer.event.MathEventProducer;

@SpringBootApplication
public class ProducerApplication implements CommandLineRunner {
	private final MathEventProducer mathEventProducer;
	public ProducerApplication(MathEventProducer mathEventProducer) {
		this.mathEventProducer = mathEventProducer;
	}

	public static void main(String[] args) {
		SpringApplication.run(ProducerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		mathEventProducer.calculate(
			new MathCalculation(
				Math.random() * 100,
				Math.random() * 100,
				switch ((int)(Math.random() * 4)) {
					case 0 -> "+";
					case 1 -> "-";
					case 2 -> "*";
					case 3 -> "/";
					default -> "+";
				}
			)
		);
	}
}
