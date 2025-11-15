/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.examenrestaurante;

/**
 *
 * @author °Jeferson°
 */
public class ExamenRestaurante {

    public static void main(String[] args) {
        package com.mycompany.examenrestaurante;

import java.util.ArrayList;
import java.util.Scanner;

public class ExamenRestaurante {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<registroRestaurante> listaPedidos = new ArrayList<>();
        String continuar;
        
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE GESTIÓN DE PEDIDOS - RESTAURANTE          ║");
        System.out.println("║              'LOS 3 COCHINITOS'                           ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");
        
        do {
            System.out.println("┌─────────────────────────────────────┐");
            System.out.println("│   INGRESO DE NUEVO PEDIDO           │");
            System.out.println("└─────────────────────────────────────┘");
            
            System.out.print("Código del pedido: ");
            String codigo = scanner.nextLine();
            
            System.out.print("Nombre del alimento: ");
            String alimento = scanner.nextLine();
            
            int cantidad = 0;
            boolean cantidadValida = false;
            while (!cantidadValida) {
                try {
                    System.out.print("Cantidad: ");
                    cantidad = Integer.parseInt(scanner.nextLine());
                    if (cantidad > 0) {
                        cantidadValida = true;
                    } else {
                        System.out.println("⚠ La cantidad debe ser mayor a 0");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("⚠ Por favor ingrese un número válido");
                }
            }
            
            double precio = 0;
            boolean precioValido = false;
            while (!precioValido) {
                try {
                    System.out.print("Precio unitario: Q");
                    precio = Double.parseDouble(scanner.nextLine());
                    if (precio > 0) {
                        precioValido = true;
                    } else {
                        System.out.println("⚠ El precio debe ser mayor a 0");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("⚠ Por favor ingrese un precio válido");
                }
            }
            
            registroRestaurante pedido = new registroRestaurante(codigo, alimento, cantidad, precio);
            listaPedidos.add(pedido);
            
            System.out.println("\n✓ Pedido registrado exitosamente!");
            System.out.println("   Total del pedido: Q" + String.format("%.2f", pedido.calcularTotal()));
            
            System.out.print("\n¿Desea ingresar otro pedido? (si/no): ");
            continuar = scanner.nextLine();
            System.out.println();
            
        } while (continuar.equalsIgnoreCase("si") || continuar.equalsIgnoreCase("s"));
        
        if (listaPedidos.isEmpty()) {
            System.out.println("\n⚠ No se registraron pedidos.");
        } else {
            mostrarResumen(listaPedidos);
        }
        
        scanner.close();
    }
    
    private static void mostrarResumen(ArrayList<registroRestaurante> listaPedidos) {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              RESUMEN DE PEDIDOS REGISTRADOS                                   ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════════════════════════════════╝");
        System.out.println("Total de pedidos registrados: " + listaPedidos.size() + "\n");
        
        System.out.println("─────────────────────────────────────────────────────────────────────────────────────────────────");
        
        for (int i = 0; i < listaPedidos.size(); i++) {
            System.out.println((i + 1) + ". " + listaPedidos.get(i));
        }
        
        System.out.println("─────────────────────────────────────────────────────────────────────────────────────────────────");
        
        int totalProductos = 0;
        double totalGeneral = 0;
        double pedidoMasCaro = 0;
        double pedidoMasBarato = Double.MAX_VALUE;
        
        for (registroRestaurante pedido : listaPedidos) {
            totalProductos += pedido.getCantidad();
            double totalPedido = pedido.calcularTotal();
            totalGeneral += totalPedido;
            
            if (totalPedido > pedidoMasCaro) {
                pedidoMasCaro = totalPedido;
            }
            if (totalPedido < pedidoMasBarato) {
                pedidoMasBarato = totalPedido;
            }
        }
        
        System.out.println("\n╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║                    ESTADÍSTICAS                           ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝");
        System.out.println("📊 Total de productos:        " + totalProductos);
        System.out.println("💰 Total general a pagar:     Q" + String.format("%.2f", totalGeneral));
        System.out.println("📈 Pedido más caro:           Q" + String.format("%.2f", pedidoMasCaro));
        System.out.println("📉 Pedido más barato:         Q" + String.format("%.2f", pedidoMasBarato));
        System.out.println("📊 Promedio por pedido:       Q" + String.format("%.2f", totalGeneral / listaPedidos.size()));
        System.out.println("─────────────────────────────────────────────────────────────");
        System.out.println("\n✓ Gracias por usar nuestro sistema!");
    }
}
```

---

## 🎯 **Resumen Visual:**
```
📦 com.mycompany.examenrestaurante
 │
 ├── 📄 Pedido.java (CLASE PADRE)
 │    └── Atributos: codigo, alimento, cantidad
 │    └── Getters y Setters
 │
 ├── 📄 registroRestaurante.java (CLASE HIJA)
 │    └── Hereda de Pedido
 │    └── Agrega: precio
 │    └── Método: calcularTotal()
 │
 └── 📄 ExamenRestaurante.java (CLASE MAIN) ⭐
      └── Contiene el método main()
      └── Lógica del programa
      └── Método mostrarResumen();
    }
}
