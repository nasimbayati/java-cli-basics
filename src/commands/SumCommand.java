package src.commands;

import src.cli.ArgsParser;

public class SumCommand {

    public void run(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide integers to sum.");
            return;
        }
        int[] numbers = ArgsParser.toIntArray(args);
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        System.out.println("Sum = " + sum);
    }
}
