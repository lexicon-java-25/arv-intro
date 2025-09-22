package pack1;

import java.util.ArrayList;

public class SystemAdmin extends Admin{


    private String authorizationLevel;

    public SystemAdmin(ArrayList<String> adminTools, String authorizationLevel) {
        super(adminTools);
        this.authorizationLevel = authorizationLevel;
    }

    public SystemAdmin(String name, long id, String authorizationLevel) {
        super(name, id);
        this.authorizationLevel = authorizationLevel;
    }

    public SystemAdmin(ArrayList<String> adminTools) {
        super(adminTools);
    }

    public SystemAdmin(String name, long id) {
        super(name, id);
    }
}
