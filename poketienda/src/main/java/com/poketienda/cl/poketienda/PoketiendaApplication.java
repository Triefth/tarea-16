package com.poketienda.cl.poketienda;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class PoketiendaApplication implements CommandLineRunner {
	private final JdbcTemplate jdbcTemplate;
	
	// Inyectamos JdbcTemplate (Spring Boot lo configura automáticamente)
    public PoketiendaApplication(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }	
	
	public static void main(String[] args) {
		SpringApplication.run(PoketiendaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		String sql = "SELECT COUNT(*) FROM productos";
        int count = jdbcTemplate.queryForObject(sql, Integer.class);
        System.out.println("Numero de registros: " + count);
	}

}
