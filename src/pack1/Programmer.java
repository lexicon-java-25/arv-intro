package pack1;

import java.util.ArrayList;

public class Programmer extends Employee {

    private String name;

    private long id;

    private ArrayList<String> programmaingLanguages;


    public String getName() {
        return name;


    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public ArrayList<String> getProgrammaingLanguages() {
        return programmaingLanguages;
    }

    public void setProgrammaingLanguages(ArrayList<String> programmaingLanguages) {
        this.programmaingLanguages = programmaingLanguages;
    }

    public void saySomething(){
        super.sayHello();
        System.out.println("Im an programmer!");
    }
}
