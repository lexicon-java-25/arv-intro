package pack1;

import java.util.ArrayList;
import java.util.List;

public class Designer extends Employee {


    private List<String> designTools;


    public Designer() {
    }

    public Designer(List<String> designTools) {
        this.designTools = designTools;
    }

    public List<String> getDesignTools() {
        return designTools;



    }

    public void setDesignTools(ArrayList<String> designTools) {
        this.designTools = designTools;
    }
}
