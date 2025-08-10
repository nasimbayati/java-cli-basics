package src;

import src.cli.ArgsParser;
import src.commands.BannerCommand;
import src.commands.SumCommand;
import src.commands.StatsCommand;

public class App {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java -cp . src.App <command> [options]");
            System.out.println("Commands: banner, sum, stats");
            return;
        }

        String command = args[0];
        String[] commandArgs = ArgsParser.dropFirst(args);

        switch (command.toLowerCase()) {
            case "banner":
                new BannerCommand().run(commandArgs);
                break;
            case "sum":
                new SumCommand().run(commandArgs);
                break;
            case "stats":
                new StatsCommand().run(commandArgs);
                break;
            default:
                System.out.println("Unknown command: " + command);
                break;
        }
    }
}
