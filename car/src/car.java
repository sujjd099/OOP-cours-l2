public class car {
   private  String module;
    private int speed;
    private String color;
public car (String module,int speed ,String color) {
    this.module=module;
    this.speed=speed;
    this.color=color;
}
public String getmodule(){
    return this.module;
}
public int getspeed(){
    return this.speed;
}
public String getcolor(){
    return this.color;
}

public void acceleration (){
   this.speed+=10;
   System.out.println("vroommmmmmm!");
}
public void stop(){
    System.out.println("stoooppppp so fast");
    this.speed=0;
}


    
}
