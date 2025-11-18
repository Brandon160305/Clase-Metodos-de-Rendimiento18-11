import java.util.ArrayList;
import java.util.List;

public class Taller {
    private List<Motocicleta> taller;
    public Taller (){
        taller=new ArrayList<Motocicleta>();
        predefinir();
    }

    public void predefinir (){
        taller.add(new Motocicleta(1, "bmw", 200, 2000,1500f));
        taller.add(new Motocicleta(2, "susuky", 2500, 2021,3500f));
        taller.add(new Motocicleta(3, "Honda", 787, 2009,1200f));
        taller.add(new Motocicleta(4, "Kawasaky", 125, 2020,5000f));
        taller.add(new Motocicleta(5, "Yamaha", 931, 2012,9800f));
    }

    public void agregar (Motocicleta moto){
        taller.add(moto);
    }

    public void ordenarID(){
        Motocicleta aux;
        for (int i=0; i<taller.size()-1;i++){
            for (int j=i+1; j<taller.size();j++){
                if (taller.get(i).getCodigo()>taller.get(j).getCodigo()){
                    aux=taller.get(i);
                    taller.set(i,taller.get(j));
                    taller.set(j,aux);
                }
            }
        }


    }

    public void ordenarPrecio (){
        Motocicleta aux;
        int j;

        for (int i=1; i<taller.size();i++){
            aux = taller.get(i);
            j=i-1;
            while (j>=0 && aux.getPrecio()<taller.get(j).getPrecio()){
                taller.set(j+1,taller.get(j));
                j--;
            }
            taller.set(j+1,aux);
        }
    }

    public List<Motocicleta> getTaller() {
        return taller;
    }
}
