package com.tshirtsearchhibernate;

import com.tshirtsearchhibernate.dao.HibernateUtil;
import com.tshirtsearchhibernate.dao.TShirtDAO;
import com.tshirtsearchhibernate.loader.CSVLoader;
import com.tshirtsearchhibernate.model.TShirt;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DaoIntegrationTest {

    @AfterAll
    static void tearDown() {
        HibernateUtil.shutdown();
    }

    @Test
    public void testLoadCsvToDb() throws Exception {
        File f = new File("data/nike.csv");
        CSVLoader loader = new CSVLoader();
        loader.load(f);

        TShirtDAO dao = new TShirtDAO();
        List<TShirt> list = dao.findAll();
        assertTrue(list.size() >= 1);
    }
}