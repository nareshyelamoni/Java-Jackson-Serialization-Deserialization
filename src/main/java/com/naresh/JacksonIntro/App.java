package com.naresh.JacksonIntro;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.naresh.JacksonIntro.model.Customer;

public class App {
    public static void main(String[] args) throws IOException {
        Customer customer1=new Customer(1, "Naresh", "Hyderbad");
        Customer customer2=new Customer(2, "Mahesh", "Hyderbad");
        Customer customer3=new Customer(3, "Suresh", "Hyderbad");
        ObjectMapper mapper=new ObjectMapper();
        String json = mapper.writeValueAsString(customer1);
        System.out.println(json);
        List<Customer> list = Arrays.asList(customer1,customer2,customer3);
        String ja = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(list);
        System.out.println(ja);
        Customer obj = mapper.readValue(new File("json/sample.json"), Customer.class);
        System.out.println(obj);
    }
}
