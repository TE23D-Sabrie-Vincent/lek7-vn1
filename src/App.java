public class App {
    public static void main(String[] args) throws Exception {

        Hund miniHund = new Hund("Joe Schmoe: ", "German sheppard");
        miniHund.voffa();
        miniHund.ät();
        System.out.println("Ras:" + miniHund.getRas());

        Horse miniHorse = new Horse("Jacob: ", 1.2);
        miniHorse.galoppera();
        miniHorse.ät();
        System.out.println("Höjd:" + miniHorse.getHöjd());

        System.out.println(
                "\n===================================================================================================");

    }
}
