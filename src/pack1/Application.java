package pack1;



import Pack2.Class1;

import java.util.ArrayList;

public class Application {

    public void run(){


        Admin admin1 = new Admin("Bill", 1L);

        Programmer programmer1 = new Programmer();

        Designer designer1 = new Designer();

        SystemAdmin sysAdmin = new SystemAdmin(new ArrayList<>(),"high");


        Class1 class1 = new Class1(designer1, designer1);

        class1.designer1.sayHello();


        //kan ej nå designer2 pga protected och ligger i ett annat packet
        //class1.designer2.sayHello();

        admin1.saySomething();

        programmer1.saySomething();

        admin1.sayHello();



    }
}
