package pack1;

import java.util.ArrayList;

public class Admin extends Employee {


    ArrayList<String> adminTools;

    public Admin(ArrayList<String> adminTools) {
        this.adminTools = adminTools;
    }

    public Admin(String name, long id) {
        super(name, id);
        this.adminTools = new ArrayList<>();
    }


    public void saySomething(){
        super.sayHello();
        System.out.println("Im an admin!");
    }

    public void sayHello(){
        super.sayHello();
        System.out.println("say somethinbg else");
    }
}
