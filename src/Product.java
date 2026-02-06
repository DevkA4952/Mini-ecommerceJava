import java.math.BigDecimal;


public class Product {
    private int pid;
    private String pname;
    private BigDecimal price;
    private int stock;

    public Product() {

    }

    public void setPid(int pid) {
        this.pid = pid;
    }


    public int getPid() {
        return this.pid;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getPname() {
        return this.pname;
    }

    public int getStock() {
        return this.stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}