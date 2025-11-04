public class Hund extends Djur {
    private String ras;

    public Hund(String namn, String ras) {

        super(namn);
        this.ras = ras;
    }

     public String getRas() {
        return ras;
    }

    public void voffa() {
        System.out.println(getNamn() + "Voff Voff :D");
    }
}