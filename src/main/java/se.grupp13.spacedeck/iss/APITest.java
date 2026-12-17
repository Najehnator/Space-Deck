package se.grupp13.spacedeck.iss;

import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import se.grupp13.spacedeck.iss.model.ISSPosition;

import java.net.URI;

public class APITest {

    public static void main(String[] args) throws InterruptedException {

       HämtaISS hämtaISS = new HämtaISS();
        ISSPosition position = hämtaISS.getISS();
        System.out.println(position.toString());
        Thread.sleep(5000);
        position = hämtaISS.getISS();
        System.out.println(position.toString());






    }

}
