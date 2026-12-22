import java.util.ArrayList;
import java.util.List;
public class hospital {
    
    private String name;
    List<service> services=new ArrayList<>();
    public hospital (String name){
        this.name=name;
    }
    public String getname(){
        return this.name;
    }



}
