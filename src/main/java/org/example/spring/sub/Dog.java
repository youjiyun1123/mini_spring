package org.example.spring.sub;

import org.example.spring.Component;
import org.example.spring.PostConstruct;

@Component(name = "myDog")
public class Dog {
    @Autowired
    Cat cat;

    @PostConstruct
    public void init() {
        System.out.println("Dog 创建完成了 里面有一只猫" + cat);
    }
}
