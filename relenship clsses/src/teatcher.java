public class teatcher {
    private String name ;
    private student student;

    public teatcher (String name){
        this.name=name;
    }
     public String getname(){
        return this.name;
     }
     public void set(student s){
        if(this.student!=s){
        this.student=s;
        s.set(this);
        }
     }
      public student getstudent(){
        return this.student;
    }


}
