public class student {
    private String name;
    private card card;
    private teatcher teatcher;
    
    public student (String name ,card card){
        this.name=name;
        this.card=card;
    }
    public String getname(){
        return this.name;
    }
    public card getcard(){
        return this.card;
    }
    public void set(teatcher t){
        if(this.teatcher!=t){
        this.teatcher=t;
        t.set(this);
        }
    }
     public teatcher getteatcher(){
        return this.teatcher;
    }


}
