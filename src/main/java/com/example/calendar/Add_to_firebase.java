package com.example.calendar;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.google.firebase.database.FirebaseDatabase;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@SpringBootApplication
@Controller

public class Add_to_firebase {
    public static void main(String[] args) throws IOException, ExecutionException, InterruptedException {


        String firebaseJson = System.getenv("FIREBASE_CREDENTIALS_JSON");
        GoogleCredentials credentials;

        if (firebaseJson != null && !firebaseJson.isBlank()) {
            try (InputStream serviceAccount = new ByteArrayInputStream(firebaseJson.getBytes(StandardCharsets.UTF_8))) {
                credentials = GoogleCredentials.fromStream(serviceAccount);
            }
        } else {
            ClassPathResource resource = new ClassPathResource("calendar-bd858-firebase-adminsdk-fbsvc-5a092ffaeb.json");
            try (InputStream serviceAccount = resource.getInputStream()) {
                credentials = GoogleCredentials.fromStream(serviceAccount);
            }
        }

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(credentials)
                .build();


        Firestore db = FirestoreClient.getFirestore(FirebaseApp.initializeApp(options));

        // Religious Holidays
        Map<String, Timestamp> events = new LinkedHashMap<>();
        events.put("Venus at Greatest Western Elongation 2027", Timestamp.of(Date.from(Instant.parse("2027-01-03T00:00:00Z"))));
        events.put("Quadrantids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-01-03T00:00:00Z"))));
        events.put("New Moon January 2027", Timestamp.of(Date.from(Instant.parse("2027-01-07T20:25:00Z"))));
        events.put("Full Moon, Supermoon January 2027", Timestamp.of(Date.from(Instant.parse("2027-01-22T12:18:00Z"))));
        events.put("Mercury at Greatest Eastern Elongation February 2027", Timestamp.of(Date.from(Instant.parse("2027-02-03T00:00:00Z"))));
        events.put("New Moon February 2027", Timestamp.of(Date.from(Instant.parse("2027-02-06T15:57:00Z"))));
        events.put("Annular Solar Eclipse 2027", Timestamp.of(Date.from(Instant.parse("2027-02-06T00:00:00Z"))));
        events.put("Jupiter at Opposition 2027", Timestamp.of(Date.from(Instant.parse("2027-02-10T00:00:00Z"))));
        events.put("Mars at Opposition 2027", Timestamp.of(Date.from(Instant.parse("2027-02-19T00:00:00Z"))));
        events.put("Full Moon, Supermoon February 2027", Timestamp.of(Date.from(Instant.parse("2027-02-20T23:24:00Z"))));
        events.put("Penumbral Lunar Eclipse February 2027", Timestamp.of(Date.from(Instant.parse("2027-02-20T00:00:00Z"))));
        events.put("New Moon March 2027", Timestamp.of(Date.from(Instant.parse("2027-03-08T09:31:00Z"))));
        events.put("Mercury at Greatest Western Elongation March 2027", Timestamp.of(Date.from(Instant.parse("2027-03-17T00:00:00Z"))));
        events.put("March Equinox 2027", Timestamp.of(Date.from(Instant.parse("2027-03-20T20:26:00Z"))));
        events.put("Full Moon March 2027", Timestamp.of(Date.from(Instant.parse("2027-03-22T10:44:00Z"))));
        events.put("New Moon April 2027", Timestamp.of(Date.from(Instant.parse("2027-04-06T23:53:00Z"))));
        events.put("Full Moon April 2027", Timestamp.of(Date.from(Instant.parse("2027-04-20T22:27:00Z"))));
        events.put("Lyrids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-04-22T00:00:00Z"))));
        events.put("New Moon May 2027", Timestamp.of(Date.from(Instant.parse("2027-05-06T11:00:00Z"))));
        events.put("Eta Aquarids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-05-06T00:00:00Z"))));
        events.put("Full Moon, Blue Moon May 2027", Timestamp.of(Date.from(Instant.parse("2027-05-20T10:59:00Z"))));
        events.put("Mercury at Greatest Eastern Elongation May 2027", Timestamp.of(Date.from(Instant.parse("2027-05-28T00:00:00Z"))));
        events.put("New Moon June 2027", Timestamp.of(Date.from(Instant.parse("2027-06-04T19:41:00Z"))));
        events.put("Full Moon June 2027", Timestamp.of(Date.from(Instant.parse("2027-06-19T00:45:00Z"))));
        events.put("June Solstice 2027", Timestamp.of(Date.from(Instant.parse("2027-06-21T14:13:00Z"))));
        events.put("New Moon July 2027", Timestamp.of(Date.from(Instant.parse("2027-07-04T03:03:00Z"))));
        events.put("Mercury at Greatest Western Elongation July 2027", Timestamp.of(Date.from(Instant.parse("2027-07-15T00:00:00Z"))));
        events.put("Full Moon July 2027", Timestamp.of(Date.from(Instant.parse("2027-07-18T15:46:00Z"))));
        events.put("Penumbral Lunar Eclipse July 2027", Timestamp.of(Date.from(Instant.parse("2027-07-18T00:00:00Z"))));
        events.put("Delta Aquarids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-07-28T00:00:00Z"))));
        events.put("New Moon August 2027", Timestamp.of(Date.from(Instant.parse("2027-08-02T10:06:00Z"))));
        events.put("Total Solar Eclipse 2027", Timestamp.of(Date.from(Instant.parse("2027-08-02T00:00:00Z"))));
        events.put("Perseids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-08-12T00:00:00Z"))));
        events.put("Full Moon August 2027", Timestamp.of(Date.from(Instant.parse("2027-08-17T07:30:00Z"))));
        events.put("Penumbral Lunar Eclipse August 2027", Timestamp.of(Date.from(Instant.parse("2027-08-17T00:00:00Z"))));
        events.put("New Moon August 31, 2027", Timestamp.of(Date.from(Instant.parse("2027-08-31T10:06:00Z"))));
        events.put("Full Moon September 2027", Timestamp.of(Date.from(Instant.parse("2027-09-15T23:05:00Z"))));
        events.put("September Equinox 2027", Timestamp.of(Date.from(Instant.parse("2027-09-23T06:04:00Z"))));
        events.put("Mercury at Greatest Eastern Elongation September 2027", Timestamp.of(Date.from(Instant.parse("2027-09-24T00:00:00Z"))));
        events.put("Neptune at Opposition 2027", Timestamp.of(Date.from(Instant.parse("2027-09-28T00:00:00Z"))));
        events.put("New Moon September 2027", Timestamp.of(Date.from(Instant.parse("2027-09-30T02:36:00Z"))));
        events.put("Draconids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-10-07T00:00:00Z"))));
        events.put("Full Moon October 2027", Timestamp.of(Date.from(Instant.parse("2027-10-15T13:48:00Z"))));
        events.put("Saturn at Opposition 2027", Timestamp.of(Date.from(Instant.parse("2027-10-18T00:00:00Z"))));
        events.put("Orionids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-10-21T00:00:00Z"))));
        events.put("New Moon October 2027", Timestamp.of(Date.from(Instant.parse("2027-10-29T13:37:00Z"))));
        events.put("Mercury at Greatest Western Elongation November 2027", Timestamp.of(Date.from(Instant.parse("2027-11-04T00:00:00Z"))));
        events.put("Taurids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-11-04T00:00:00Z"))));
        events.put("Full Moon November 2027", Timestamp.of(Date.from(Instant.parse("2027-11-14T03:27:00Z"))));
        events.put("Leonids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-11-17T00:00:00Z"))));
        events.put("New Moon November 2027", Timestamp.of(Date.from(Instant.parse("2027-11-28T03:25:00Z"))));
        events.put("Uranus at Opposition 2027", Timestamp.of(Date.from(Instant.parse("2027-11-30T00:00:00Z"))));
        events.put("Full Moon December 2027", Timestamp.of(Date.from(Instant.parse("2027-12-13T16:10:00Z"))));
        events.put("Geminids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-12-13T00:00:00Z"))));
        events.put("Ursids Meteor Shower 2027", Timestamp.of(Date.from(Instant.parse("2027-12-21T00:00:00Z"))));
        events.put("December Solstice 2027", Timestamp.of(Date.from(Instant.parse("2027-12-22T02:45:00Z"))));
        events.put("New Moon December 2027", Timestamp.of(Date.from(Instant.parse("2027-12-27T20:13:00Z"))));


        db.collection("Evenimente").document("\uD83E\uDE90 Astronomical events").set(events).get();

        System.out.println("verifica firenase!!");

    }
}
