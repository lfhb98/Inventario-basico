import { Component, inject, signal, OnInit } from '@angular/core'; // Importa signal
import { Producto } from '../producto';
import { ProductoService } from '../producto.service';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-producto-lista',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './producto-lista.html',
})
export class ProductoLista implements OnInit {
  // 1. Cambiamos el array por una Signal
  productos = signal<Producto[]>([]); 

  private productoServicio = inject(ProductoService);
  private enrutador = inject(Router);
  ngOnInit() {
    this.obtenerProductos();
  }

  private obtenerProductos() {
    this.productoServicio.obtenerProductosListas().subscribe({
      next: (datos) => {
        // 2. Actualizamos la señal usando .set()
        this.productos.set(datos);
      },
      error: (error) => {
        console.error("Error al obtener los productos", error);
      }
    });
  }

  editarProducto(id: number){
    this.enrutador.navigate(['editar-producto',id]);
  }

  eliminarProducto(id:number){
    this.productoServicio.eliminarProducto(id).subscribe({
    next: (datos) => this.obtenerProductos(),
    error: (errores) => console.log(errores)
    });
  }
}