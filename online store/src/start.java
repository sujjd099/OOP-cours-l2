public class start {
    public static void main(String[] args) throws Exception {
        customer c1=new customer("soujoud","soujoud@gmail.com");
        product p1 =new product ("drees",100);
        product p2=new product("skirt",150);
        product [] list={p1,p2};
        order order =new order(c1,list);
        System.out.println(order.getcustomer().getname() +" "+ order.getcustomer().getemail());
        System.out.println(order.getproducts()[0].getname()+" "+order.getproducts()[0].getprice());
        System.out.println(order.getproducts()[1].getname()+" "+order.getproducts()[1].getprice());


    
    }
}
