import java.util.ArrayList;
import java.util.List;

public class Equipo {
    private List<Jugador> listado;

    public Equipo(){
        listado=new ArrayList<Jugador>();
    }

    public void agregar(Jugador dato){
        listado.add(dato);
    }

    public boolean editar(int id, Jugador dato){
        int i=0;
        int s=listado.size()-1;
        int c;
        while(i<=s){
            c=(i+s)/2;
            if(id==listado.get(c).getId()){
                listado.set(c,dato);
                return true;
            }else if(id<listado.get(c).getId()){
                s=c-1;
            }else{
                i=c+1;
            }
        }
        return false;

    }

    public List<Jugador> todos(){
        return listado;
    }

    public int sumarRecursivo(int i) {
        if (listado.size() == i){
            //Caso base
            return 0;
        } else {
            //Caso general
            return 1 + sumarRecursivo(i+1);
        }
    }

    public int rendiminetoRecursivo(int i) {
        if ( listado.size()== i) {
            return 0;
        }else {
            int resultado = listado.get(i).getId() % 2;
            if (resultado != 0){
                return rendiminetoRecursivo(i+1) + listado.get(i).getRendimiento();
            }
            return rendiminetoRecursivo(i+1);
        }
    }
}
