package com.Git;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Demo {
	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		
		System.out.println(a+b);
        Path path = Paths.get("example.txt");

        //System.out.println("File path: " + path);
        //System.out.println("Absolute path: " + path.toAbsolutePath());
    
	}
}
