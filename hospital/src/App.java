public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, to the hospital");
        hospital h=new hospital("be healthy");
        service s1=new service("accedent",01);
        service s2=new service("crime",02);
        h.services.add(s1);
        h.services.add(s2);
        System.err.println("the hospital is: "+h.getname());
        System.out.println("the services we have now is: ");
        for(int i=0;i<h.services.size();i++){
            System.out.println(h.services.get(i).getname());
            System.out.println(h.services.get(i).getemergency());
        }
        h.services.remove(s2);
        System.out.println("after remove the services we have now is: ");
         for(int i=0;i<h.services.size();i++){
            System.out.println(h.services.get(i).getname());
            System.out.println(h.services.get(i).getemergency());
        }


    
    }
}
