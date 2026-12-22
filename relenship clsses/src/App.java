public class App {
    public static void main(String[] args) throws Exception {
        //اولا تنشئ الجزء التي لايتحتوي الاخر
        card c=new card(123);
        student s=new student("yuzoo",c);
        teatcher t=new teatcher("albert");
        s.set(t);
        System.out.println(s.getname()+" "+s.getcard().getcode()+" "+s.getteatcher().getname());
    }
}
