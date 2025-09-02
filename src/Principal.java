import java.util.Scanner;
public class Principal 
{
    public static void main(String[] args) {
        ProductoController controller =new ProductoController();
        Producto p=new Producto(1," lapiz ",2,25);
        System.out.print(p.toString());
        
        Producto p1=new Producto (2,"Plumón ",2.5,30);
         Producto p2=new Producto (3,"Plumón ",5,30);
         
         controller.agregarProducto(p);
         controller.agregarProducto(p1);
         controller.agregarProducto(p2);
         
         //listamos productos 
         controller.listarProducto();
         //buscar por id 
         
         System.out.print("Ingrese código a buscar ");
         Scanner linea =new Scanner (System.in );
         int cod =linea.nextInt(); // pq id es entero 
         Producto proEncontrado=controller.buscarProductoPorId(cod);
         System.out.println("Busqueda por id "+cod );
         if (proEncontrado!=null)
             System.out.println("Encontrado"+proEncontrado.toString());
         else 
         
        System.out.println("Producto con id:"+cod +" no existe ");
    }           
}
