package org.vectorhub.springvectorhub;

import org.springframework.boot.SpringApplication;

public class TestSpringVectorhubApplication {

    public static void main(String[] args) {
        SpringApplication.from(SpringVectorhubApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
