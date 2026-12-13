package com.ebooklibrary.ebook_library;

import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableMongoAuditing
@SpringBootApplication
public class EbookLibraryApplication {

	public static void main(String[] args) {
		SpringApplication.run(EbookLibraryApplication.class, args);
	}

}
