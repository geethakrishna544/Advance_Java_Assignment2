package com.tshirtsearchhibernate.loader;

import com.tshirtsearchhibernate.dao.TShirtDAO;
import com.tshirtsearchhibernate.model.TShirt;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.File;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CSVLoader {
    private final TShirtDAO dao = new TShirtDAO();

    public void load(File f) throws Exception {
        try (FileReader fr = new FileReader(f, StandardCharsets.UTF_8);
             CSVParser parser = new CSVParser(fr, CSVFormat.DEFAULT.withFirstRecordAsHeader().withTrim())) {
            List<TShirt> list = new ArrayList<>();
            for (CSVRecord r : parser) {
                String name = r.get("name");
                String color = r.get("color");
                String gender = r.get("gender");
                String size = r.get("size");
                double price = Double.parseDouble(r.get("price"));
                double rating = Double.parseDouble(r.get("rating"));
                boolean available = Boolean.parseBoolean(r.get("available"));
                String brand = f.getName().replaceFirst("\\.csv$", "");
                TShirt t = new TShirt(name, color, gender, size, price, rating, available, brand);
                list.add(t);
            }
            if (!list.isEmpty()) {
                dao.saveAll(list);
            }
        }
    }
}