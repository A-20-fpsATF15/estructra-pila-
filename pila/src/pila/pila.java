package pila;

public class pila <T1>{
    Nodo<T1> tope;
    
    public pila(){
        this.tope=null;
    }
    //limpiar 
    public void clear(){
        tope=tope.sig;
    }
    //verifica si esta null
    public boolean isEmpty(){
        return (tope==null);
    }
    //obtiene tope si no tiene nada null sino retorna eldato
    public T1 getTope()
    {
        return (isEmpty())? null :  tope.dato ;
    }
    //falso si esta vacio sino eliman el dato y retorna true
    public boolean pop()
    {
            if(isEmpty())
            {
                   return false;
            }else{
                           tope=tope.sig;
                           return true;
            }
                
    }
    //ingresa un dato
    public void push (T1 dato){
        tope=new Nodo(dato, tope);
    }

    @Override
    public String toString() {
        String cad="";
        Nodo<T1> aux=tope;
        
        while(aux!=null){
            cad+=aux.dato+",";
            aux=aux.sig;
        }
        cad+="TERMINO ";
        return cad;
    }
    
}
