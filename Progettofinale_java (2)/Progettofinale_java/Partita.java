public class Partita {
    private int id;
    private String data;
    private String squadraCasa;
    private String squadraOspite;

    public Partita(int id, String data, String squadraCasa, String squadraOspite) {
        this.id = id;
        this.data = data;
        this.squadraCasa = squadraCasa;
        this.squadraOspite = squadraOspite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getSquadraCasa() {
        return squadraCasa;
    }

    public void setSquadraCasa(String squadraCasa) {
        this.squadraCasa = squadraCasa;
    }

    public String getSquadraOspite() {
        return squadraOspite;
    }

    public void setSquadraOspite(String squadraOspite) {
        this.squadraOspite = squadraOspite;
    }

    @Override
    public String toString() {
        return squadraCasa + " vs " + squadraOspite + " (" + data + ")";
    }
}