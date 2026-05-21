package br.com.zenon.fraud.service;

import br.com.zenon.fraud.dtos.Origin;
import br.com.zenon.fraud.dtos.Recipient;
import br.com.zenon.fraud.dtos.Transaction;
import br.com.zenon.fraud.dtos.Type;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class TransactionIngestor {

    public static List<Transaction> readFileAsTransactionList(String fileName) {

        long initTime = System.currentTimeMillis();

        List<Transaction> transactions = new ArrayList<>();

        Path path = Paths.get(fileName);

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int count = 0;
            int maxLines = 1001;

            while ((line = reader.readLine()) != null && count < maxLines) {

                if (count > 0) {

                    String[] fragmententedLine = line.split(",");
                    Transaction transaction = new Transaction(Integer.valueOf(fragmententedLine[0]),
                            Type.valueOf(fragmententedLine[1]),
                            Double.valueOf(fragmententedLine[2]),
                            new Origin(fragmententedLine[3],
                                    Double.valueOf(fragmententedLine[4]),
                                    Double.valueOf(fragmententedLine[5])),
                            new Recipient(
                                    fragmententedLine[6],
                                    Double.valueOf(fragmententedLine[7]),
                                    Double.valueOf(fragmententedLine[8])),
                            parseBoolean(fragmententedLine[9]),
                            parseBoolean(fragmententedLine[10]));

                    transactions.add(transaction);
                }

                count++;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Execution time: " + (System.currentTimeMillis() - initTime) + " ms");

        return transactions;
    }

    public static boolean parseBoolean(String value) {
        return "1".equals(value);
    }

}
