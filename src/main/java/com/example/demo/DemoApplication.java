package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

@SpringBootApplication
@RestController
public class DemoApplication {
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@GetMapping("/ReadFile")
	public String contents(@RequestParam(defaultValue = "note.txt") String fileName) {
		String contents = "";
		try{
			File file = new File(fileName);
			Scanner sc = new Scanner(file);
			while (sc.hasNextLine()) {
				String line = sc.nextLine();
				contents += line;
			}
			sc.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return contents;
    }

	@GetMapping("/WriteFile")
	public void write(@RequestParam(defaultValue = "note.txt") String fileName ,@RequestParam(defaultValue = "Hello World") String write){
		try{
			FileWriter file = new FileWriter(fileName);
			file.write(write);
			file.close();
			System.out.println("Succesfully written to the file!");
		} catch (Exception e){
			e.printStackTrace();
		}
	}
}
