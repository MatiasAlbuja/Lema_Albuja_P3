import java.util.ArrayList;
import java.util.List;

public class InventarioProductos {
    List<Producto> productos ;

    public InventarioProductos(){
        productos = new ArrayList<Producto>();
    }

    public void agregarProductos(){
        productos.add(new Producto(2,"LG","Monitor", 5));
        productos.add(new Producto(5,"HP","Teclado",1));
        productos.add(new Producto(1,"Nvidia","Grafica",3));
        productos.add(new Producto(4,"Intel","Procesador",2));
        productos.add(new Producto(6,"AMD","Procesador",4));
        productos.add(new Producto(3,"Samsung","Monitor",8));
    }

    public Producto buscar(int id){
        for (Producto p : productos){
            if (p.getId() == id){
                return p;
            }
        }
        return null;

    }

    public boolean editar(Producto producto,int id){

        int i = 0;
        int s = productos.size() - 1;
        int c;

        while (i<=s){
            c = (i+s)/2;
            if (id == productos.get(c).getId()){
                productos.set(c,producto);
                return true;
            } else if (id<productos.get(c).getId()){
                s = c - 1;
            } else
                i = c + 1;
        }
        return false;
    }

    public void ordenar (){
        Producto paux;
        for (int i = 0; i<productos.size()-1;i++){
            for (int j = i+1; j<productos.size();j++){
                if(productos.get(i).getId()>productos.get(j).getId()){
                    paux = productos.get(i);
                    productos.set(i,productos.get(j));
                    productos.set(j,paux);
                }
            }
        }
    }


    public List<Producto>pr(){
        return productos;
    }
}
