public class Horse extends Djur {
    private double höjd;

        public Horse(String namn, double höjd) {
        super(namn);
        this.höjd = höjd;
    }

    public double getHöjd(){
        return höjd;
    }

    public void galoppera() {
        System.out.println(getNamn() + "galopperar i full fart");
    }
}