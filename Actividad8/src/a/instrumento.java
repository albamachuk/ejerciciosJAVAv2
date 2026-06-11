package a;

public abstract class instrumento {
	protected int max=100;
	protected nota[]melodia;
	protected int numNotas = melodia.length;
	
	
	
	public instrumento() {
        melodia = new nota[max];
        numNotas = 0;
    }

    public boolean add(nota n) {
        if (numNotas < max) {
            melodia[numNotas] = n;
            numNotas++;
            return true;
        }
        return false;
    }
    public abstract void interpretar();
    }
  
