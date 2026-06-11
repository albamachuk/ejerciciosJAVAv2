package a;

public class campana extends instrumento {

    @Override
    public void interpretar() {
        System.out.print("Campana: ");
        for (int i = 0; i < numNotas; i++) {
            System.out.print(melodia[i] + " ");
        }
        System.out.println();
    }
}
