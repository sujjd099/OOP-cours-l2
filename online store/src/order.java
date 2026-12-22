public class order {
    private product [] products;
    private customer customer;
    public order (customer customer ,product [] products){
        this.products=products;
        this.customer=customer;
    }
    public product [] getproducts(){
        return this.products;
    }
 public customer getcustomer(){
        return this.customer;
    }
}
