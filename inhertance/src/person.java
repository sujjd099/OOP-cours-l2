public class person {
    protected String name;
    protected String email;
    
public person(String name,String email){
    this.name=name;
    this.email=email;
}
public void display(){
    System.out.println("the name is: "+this.name+" xthe email is: "+this.email);
}

}
