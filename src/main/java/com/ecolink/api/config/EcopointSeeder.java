package com.ecolink.api.config;

import com.ecolink.api.model.Ecopoint;
import com.ecolink.api.model.GPSLocations;
import com.ecolink.api.repository.EcopointRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component

//simuleret testdata med rigtige locationer i databasen lokalt. Kan kun bruges med @Profile("dev").
@Profile("dev")
public class EcopointSeeder implements CommandLineRunner {
    private final EcopointRepository repository;

    public EcopointSeeder(EcopointRepository repository){
        this.repository = repository;
    }

    @Override
    public void run(String... args){
        //Indsætter ikke testdata hvis databasen har indhold i forvejen.
        if (repository.count() > 0) return;

        HashMap<String, GPSLocations> points = new HashMap<>();
        points.put("AAU København Hovedindgang",   new GPSLocations(55.6505052,
                12.5428032));
        points.put("AAU København B-bygning",      new GPSLocations(55.6496122,
                12.5417175));
        points.put("AAU CCT Grupperum",            new GPSLocations(55.6498480,
                12.5415099));
        points.put("AAU C-bygning Indgang",        new GPSLocations(55.6491063,
                12.5421807));
        points.put("AAU København Globegangen",    new GPSLocations(55.6503206,
                12.5426869));
        points.put("AAU København Klimagangen",    new GPSLocations(55.6506660,
                12.5430127));
        points.put("AAU København Pool Lokale",    new GPSLocations(55.6502322,
                12.5432527));
        points.put("AAU København Kantine",        new GPSLocations(55.6505033,
                12.5433225));

        for (Map.Entry<String, GPSLocations> entry : points.entrySet()) {
            Ecopoint ep = new Ecopoint();
            ep.setEcopointName(entry.getKey());
            ep.setEcopointLocation(entry.getValue());
            repository.save(ep);
        }
    }
}
