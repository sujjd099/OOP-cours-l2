public class App {
    public static void main(String[] args) throws Exception {
        car gigi=new car ("BMW",15,"pink");
        System.out.println("the module of car is :"+gigi.getmodule());
        System.out.println("the speed is:"+gigi.getspeed());
        System.out.println("the color is :"+gigi.getcolor());

    if (gigi.getspeed()==15){
        gigi.stop();
         System.out.println("the speed now is:"+gigi.getspeed());


    }
    gigi.acceleration();
     System.out.println("go with speed :"+gigi.getspeed());
        
    }
}
