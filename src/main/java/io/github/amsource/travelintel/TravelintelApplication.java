package io.github.amsource.travelintel;

import io.github.amsource.travelintel.client.OpenMeteoClient;
import io.github.amsource.travelintel.model.WeatherSnapshot;
import io.github.amsource.travelintel.repository.WeatherSnapShotRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TravelintelApplication {

	private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(TravelintelApplication.class);


	@Autowired
	private OpenMeteoClient openMeteoClient;

	public static void main(String[] args) {
		SpringApplication.run(TravelintelApplication.class, args);
	}


	// @Bean
	// public CommandLineRunner demo(WeatherSnapShotRepository repository) {
	// 	return (args) -> {
	// 		// // save a few customers
	// 		// repository.save(new WeatherSnapshot(new WeatherSnapshot.Coordinates(37.7749, -122.4194)));
	// 		// repository.save(new WeatherSnapshot(new WeatherSnapshot.Coordinates(34.0522, -118.2437)));

	// 		// // fetch all customers
	// 		// logger.info("Weather snapshots found with findAll():");
	// 		// logger.info("-------------------------------");
	// 		// repository.findAll().forEach(snapshot -> {
	// 		// 	logger.info(snapshot.toString());
	// 		// });
	// 		// logger.info("");

	// 		// // fetch an individual customer by ID
	// 		// Optional<WeatherSnapshot> snapshot = repository.findById(1L);
	// 		// logger.info("Weather snapshot found with findById(1L):");
	// 		// logger.info("--------------------------------");
	// 		// snapshot.ifPresent(value -> logger.info(value.toString()));
	// 		// logger.info("");

	// 		// logger.info("Fetching weather snapshot for San Francisco...");
	// 		// var openMeteoResponse = openMeteoClient.fetchWeatherSnapshot(37.7749, -122.4194);
	// 		// logger.info("Fetched weather snapshot for San Francisco: {}", openMeteoResponse.toString());



	// 	};
	// }

}
