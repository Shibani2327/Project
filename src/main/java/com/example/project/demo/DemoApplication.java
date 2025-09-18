package com.example.project.demo;

import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		connection();
	}
	public static void connection()
	{
		String url="jdbc:mysql://localhost:3306/demo";
		String user="root";
		String pass="root";
		
		try (Connection conn=DriverManager.getConnection(url, user, pass)){
		if(conn!=null) {
			System.out.print("Connection Successfull");
		}}
		catch(SQLException e) {
			System.out.print("Connection unsuccessful"+e.getMessage());
		}
	}

}
