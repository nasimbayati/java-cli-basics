package src.commands;

public class BannerCommand {

    public void run(String[] args) {
        String name = (args.length > 0) ? String.join(" ", args) : "Nasim Bayati";
        System.out.println("I certify that this program is my own work");
        System.out.println("and is not the work of others.");
        System.out.println("Hello, " + name + "!");
    }
}
