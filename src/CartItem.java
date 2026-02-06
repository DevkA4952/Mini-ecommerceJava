import java.math.BigDecimal;

public class CartItem {
    private int pid;
    private int cartId;
    private String pname;
    private BigDecimal price;
    private int quantity;
    private BigDecimal total;

    public CartItem(){}

    public int getPid() {
        return this.pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public int getCartId() {
        return this.cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public String getPname() {
        return this.pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getTotal() {
        return this.total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    @Override
    public String toString(){
       return String.format ("%-20s | Price: Rs%s | Qty: %s | Subtotal: Rs%s",pname,price,quantity,total);
    }

}
