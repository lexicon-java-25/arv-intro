package pack1;

public class Employee {

     protected String name;

    protected long id;

    public Employee() {
    }

    public Employee(String name, long id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }


    public void sayHello(){
        System.out.println("Hello!");
    }


}
