
package pila;

public class mensaje {

    public static void main(String[] args) {
        pila <String> mensaje ;
        mensaje = new pila( );
        mensaje.push("hola1");
        
        mensaje.push("mundo2");
        System.out.println(mensaje.toString());
    }
    
}
