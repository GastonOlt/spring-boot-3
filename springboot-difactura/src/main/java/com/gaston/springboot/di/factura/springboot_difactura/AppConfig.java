package com.gaston.springboot.di.factura.springboot_difactura;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

import com.gaston.springboot.di.factura.springboot_difactura.models.Item;
import com.gaston.springboot.di.factura.springboot_difactura.models.Product;

@Configuration
@PropertySource(value = "classpath:data.properties",encoding = "UTF-8")
public class AppConfig {

    @Primary
    @Bean
    List<Item> itemsInvoice(){  
        Product p1 = new Product("Camara", 600);
        return Arrays.asList(new Item(p1, 2),new Item(new Product("Ropa", 1000), 4));
    }

    @Bean("default")
    List<Item> itemsInvoiceOficce(){  
        Product p1 = new Product("lapiz", 50);
        Product p2 = new Product("silla", 300);
        Product p3 = new Product("agua", 300);
        Product p4 = new Product("mesa", 200);
        return Arrays.asList(new Item(p1, 2),new Item(p2, 2),new Item(p3, 1),new Item(p4, 4));
    }
}
