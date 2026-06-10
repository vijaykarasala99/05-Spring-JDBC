package com.vijay;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class Application implements CommandLineRunner {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// Create Table
		jdbcTemplate.execute("CREATE TABLE employee(id INT PRIMARY KEY, name VARCHAR(50))");
		System.out.println("Table Created...");

		// Insert: saveAll
		jdbcTemplate.update("INSERT INTO employee(id,name) VALUES(?,?)", 1, "Vijay");
		jdbcTemplate.update("INSERT INTO employee(id,name) VALUES(?,?)", 2, "Harsha");
		System.out.println("Data Inserted Successfully...");

		// Update
		jdbcTemplate.update("UPDATE employee SET name=? WHERE id=?", "Ramesh", 1);
		System.out.println("Data Updated Successfully...");

		// Fetch One
		String name = jdbcTemplate.queryForObject("SELECT name FROM employee WHERE id=?", String.class, 1);
		System.out.println("Employee Name : " + name);

		// Fetch All
		List<Map<String, Object>> employees = jdbcTemplate.queryForList("SELECT * FROM employee");
		employees.forEach(System.out::println);

		// Delete
		jdbcTemplate.update("DELETE FROM employee WHERE id=?", 2);
		System.out.println("Data Deleted Successfully...");

	}
}
