package a;

public class piano extends instrumento {

    public void interpretar() {
      System.out.print("Piano: ");
     for (int i = 0; i < numNotas; i++) {
          System.out.print(melodia[i] + " ");
 }
        System.out.println();
   
  }
}