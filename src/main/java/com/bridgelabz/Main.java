package com.bridgelabz;


import com.bridgelabz.model.AppConfig;
import com.bridgelabz.model.Vehicle;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

public class Main {
    static void main() {

        //xml based configuration.
//        ApplicationContext context=new ClassPathXmlApplicationContext("bean.xml");
//        Vehicle vehicle=(Vehicle) context.getBean("Vehicle");
//        vehicle.display();

//        BeanFactory factory= new XmlBeanFactory(new ClassPathResource("bean.xml"));

        //Java-class based configuration.
//        ApplicationContext context =
//                new AnnotationConfigApplicationContext(AppConfig.class);
//        Vehicle vehicle=context.getBean(Vehicle.class);
//        vehicle.display();

        //Annotation based configuration
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Vehicle vehicle =
                context.getBean(Vehicle.class);

        vehicle.setVehicleName("SCOOTY");

        vehicle.display();

    }
}
