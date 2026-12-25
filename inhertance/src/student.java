public class student extends person {
    private int id;
public student (int id,String name,String email){
    super(name,email);
    this.id=id;
}
public int getid(){
    return this.id;
}

}
