
package classes;


public class Product {
    //atributos
    private String code;
    private String name;
    private int stock;

    public Product() {
        this.code = "";
        this.name = "";
        this.stock = 0;
    }

    public Product(String code, String name, int stock) {
        this.code = code;
        this.name = name;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Product{" + "code=" + code + ", name=" + name + ", stock=" + stock + '}';
    }
    
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    
    
    
    
    
}
