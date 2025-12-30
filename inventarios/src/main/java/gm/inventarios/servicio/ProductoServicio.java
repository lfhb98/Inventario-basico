package gm.inventarios.servicio;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gm.inventarios.modelo.Producto;
import gm.inventarios.repositorio.ProductoRepositorio;

@Service
public class ProductoServicio implements IProductoServicio{

    @Autowired
    private ProductoRepositorio productoRepositorio;
    @Override
    public Producto buscarProductoPorId(Integer idProducto) {
       
        Producto producto = this.productoRepositorio.findById(idProducto).orElse(null);
        return producto;
    }

    @Override
    public void eliminaProductoPorId(Integer idProducto) {
        this.productoRepositorio.deleteById(idProducto);
        
    }

    @Override
    public Producto guardarProducto(Producto producto) {
        return this.productoRepositorio.save(producto);
        
    }

    @Override
    public List<Producto> listaProductos() {
                
        return this.productoRepositorio.findAll();
    }
    

}
