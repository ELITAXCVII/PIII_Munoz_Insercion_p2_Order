import java.util.ArrayList;
import java.util.List;

public class Taller {
    private List<Motocicleta> taller;

    public Taller(){
        taller=new ArrayList<Motocicleta>();
        predefinir();
    }

    public void predefinir(){
        taller.add(new Motocicleta(1, "HD",200,2011, 1999f));
        taller.add(new Motocicleta(20, "Kawasaki",600,2025, 5000f));
        taller.add(new Motocicleta(5, "Honda",500,2022, 1555f));
        taller.add(new Motocicleta(88, "HD",230,2015, 1995f));
        taller.add(new Motocicleta(44, "Suzuki",300,2019, 2999f));
    }

    public void agregar(Motocicleta moto){
        taller.add(moto);
    }

    public void ordenarId(){

        Motocicleta aux;

        for (int i = 0; i<taller.size()-1; i++){
            for (int j=i+1; j<taller.size(); j++){
                if(taller.get(i).getCodigo()>taller.get(j).getCodigo()){
                    aux=taller.get(i);
                    taller.set(i, taller.get(j));
                    taller.set(j, aux);
                }
            }
        }
    }

    public void ordenarPrecio(){
        Motocicleta aux;
        int j;

        for (int i=1; i<taller.size(); i++){
             aux = taller.get(i);
             j=i-1;

             while (j>=0 && aux.getPrecio()<taller.get(j).getPrecio()) {
                 taller.set(j + 1, taller.get(j));
                 j--;
             }
             taller.set(j+1, aux);
        }
    }

    public void ordenarCilindraje(){
        Motocicleta aux;
        int j;

        for (int i=1; i<taller.size(); i++){
            aux = taller.get(i);
            j=i-1;

            while (j>=0 && aux.getCilindraje()>taller.get(j).getCilindraje()) {
                taller.set(j + 1, taller.get(j));
                j--;
            }
            taller.set(j+1, aux);
        }
    }

    public List<Motocicleta> getTaller() {
        return taller;
    }
}
