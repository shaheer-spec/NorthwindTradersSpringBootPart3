package com.pluralsight.NorthwindTradersSpringBootPart3;

import com.pluralsight.NorthwindTradersSpringBootPart3.models.Product;
import com.pluralsight.NorthwindTradersSpringBootPart3.services.ProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class NorthwindTradersSpringBootPart3 {

    public static void main(String[] args) {
        SpringApplication.run(NorthwindTradersSpringBootPart3.class, args);
    }
}
