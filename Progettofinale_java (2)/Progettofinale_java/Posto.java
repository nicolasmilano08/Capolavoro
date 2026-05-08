public class Posto {
    private int numero;
    private String settore;
    private boolean disponibile;

    public Posto(int numero, String settore) {
        this.numero = numero;
        this.settore = settore;
        this.disponibile = true;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getSettore() {
        return settore;
    }

    public void setSettore(String settore) {
        this.settore = settore;
    }

    public boolean isDisponibile() {
        return disponibile;
    }

    public void setDisponibile(boolean disponibile) {
        this.disponibile = disponibile;
    }
}