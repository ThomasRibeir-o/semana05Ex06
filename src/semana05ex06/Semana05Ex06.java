
package semana05ex06;

import classes.Product;
import java.util.Scanner;
import classes.ProductManager;

public class Semana05Ex06 {

    public static Product fill(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("preencha os dados");
        System.out.println("codigo do produto");
        String code = leitor.nextLine();
        System.out.println("nome do produto");
        String name = leitor.nextLine();
        System.out.println("estoque do produto");
        int stock = leitor.nextInt();
        
        Product p1 = new Product(code, name, stock);
        
        return p1;
        
    }


    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        ProductManager products = new ProductManager();
        
        int option = 0;
        
        do{
            System.out.println("---------escolha uma opcao---------");
            System.out.println("1: adicionar produto");
            System.out.println("2: cancelar produto");
            System.out.println("3: pesquisar um produto pelo codigo");
            System.out.println("4: mostrar pdrodutos");
        
            option = leitor.nextInt();
            if(option == 1){//add
                Product p = fill();
                products.addProduct(p);
                System.out.println("seuProduto foi adicionado");
            }
            if(option == 2){//reemove Product
                System.out.println("informe o codigo do produto para ser removido");
                String code = leitor.nextLine();
                boolean findedProductToRemove = products.removeProduct(code);
                if(findedProductToRemove){
                    System.out.println("produto removido");
                }else{
                System.out.println("produto nao encontrado");
                }
            }
            if(option == 3){//search Product
                System.out.println("informe o codigo do produto para pesquisa");
                String code = leitor.nextLine();
                Product findedProduct = products.searchProduct(code);
                findedProduct.toString();
            }
            if(option == 4){//list Products
                String allProducts = products.productsToString();
                System.out.println(allProducts);
            }
            if(option == 5){//O usuário pode atualizar a quantidade em estoque de um produto existente informando o código do produto e a nova quantidade
                System.out.println("informe o codigo do produto para alteraçao do estoque");
                String code = leitor.nextLine();
                System.out.println("informe o novo estoque");
                int newStock = leitor.nextInt();
                products.updatesStock(code, newStock);
                System.out.println("estoque atualizado");
            }
        
        }while(option != 0);
    }
}
    

