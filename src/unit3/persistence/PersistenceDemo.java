package unit3.persistence;

import java.beans.*;
import java.io.*;

public class PersistenceDemo {
    public static void main(String[] args) throws IOException {
        ConfigBean config = new ConfigBean();
        config.setHost("api.example.org");
        config.setPort(9443);
        config.setSessionToken("SECRET-98765");

        File binFile = new File("config.ser");
        File xmlFile = new File("config.xml");

        // A. Binary Serialization
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(binFile))) {
            oos.writeObject(config);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(binFile))) {
            ConfigBean fromBin = (ConfigBean) ois.readObject();
            System.out.println("From Binary (.ser): " + fromBin);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        // B. XML Persistence
        try (XMLEncoder encoder = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(xmlFile)))) {
            encoder.writeObject(config);
        }
        try (XMLDecoder decoder = new XMLDecoder(new BufferedInputStream(new FileInputStream(xmlFile)))) {
            ConfigBean fromXml = (ConfigBean) decoder.readObject();
            System.out.println("From XML (.xml):     " + fromXml);
        }
    }
}
