package com.example.calendar;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.Timestamp;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.core.io.ClassPathResource;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Test_exercise {
    public static void main(String[] args) throws Exception {

        String firebaseJson = System.getenv("FIREBASE_CREDENTIALS_JSON");
        GoogleCredentials credentials;

        if (firebaseJson != null && !firebaseJson.isBlank()) {
            try (InputStream serviceAccount = new ByteArrayInputStream(firebaseJson.getBytes(StandardCharsets.UTF_8))) {
                credentials = GoogleCredentials.fromStream(serviceAccount);
            }
        } else {
            ClassPathResource resource = new ClassPathResource("calendar-bd858-firebase-adminsdk-fbsvc-f67c831991.json");
            try (InputStream serviceAccount = resource.getInputStream()) {
                credentials = GoogleCredentials.fromStream(serviceAccount);
            }
        }

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(credentials)
                .build();

        FirebaseApp.initializeApp(options);

        Firestore db = FirestoreClient.getFirestore();
        // Science
        // Tech
        // Art, Culture and Language
        // Historical
        // Sport
        // Food and Drinks
        // Biodiversity
        // General / International Observances
    /*    Map<String, Object> events = new LinkedHashMap<>();

        // Ianuarie
        events.put("Public Domain Day", Timestamp.of(Date.from(Instant.parse("2026-01-01T14:50:00Z"))));
        events.put("National Science Fiction Day", Timestamp.of(Date.from(Instant.parse("2026-01-02T14:51:00Z"))));
        events.put("Dating Sunday", Timestamp.of(Date.from(Instant.parse("2026-01-04T14:52:00Z"))));
        events.put("Distaff Day", Timestamp.of(Date.from(Instant.parse("2026-01-07T14:53:00Z"))));
        events.put("Handsel Monday", Timestamp.of(Date.from(Instant.parse("2026-01-12T14:54:00Z"))));
        events.put("National Nothing Day", Timestamp.of(Date.from(Instant.parse("2026-01-16T14:55:00Z"))));
        events.put("International Fetish Day", Timestamp.of(Date.from(Instant.parse("2026-01-16T14:56:00Z"))));
        events.put("National Use Your Gift Card Day", Timestamp.of(Date.from(Instant.parse("2026-01-17T14:57:00Z"))));
        events.put("Blue Monday", Timestamp.of(Date.from(Instant.parse("2026-01-19T14:58:00Z"))));
        events.put("National Hugging Day", Timestamp.of(Date.from(Instant.parse("2026-01-21T14:59:00Z"))));
        events.put("National Pie Day", Timestamp.of(Date.from(Instant.parse("2026-01-23T15:00:00Z"))));
        events.put("School Day of Non-violence and Peace", Timestamp.of(Date.from(Instant.parse("2026-01-30T15:01:00Z"))));

// Februarie
        events.put("La Poutine Week", Timestamp.of(Date.from(Instant.parse("2026-02-01T15:02:00Z"))));
        events.put("National Weatherperson's Day", Timestamp.of(Date.from(Instant.parse("2026-02-05T15:03:00Z"))));
        events.put("Ice Cream for Breakfast Day", Timestamp.of(Date.from(Instant.parse("2026-02-07T15:04:00Z"))));
        events.put("Super Bowl Sunday", Timestamp.of(Date.from(Instant.parse("2026-02-08T15:05:00Z"))));
        events.put("Darwin Day", Timestamp.of(Date.from(Instant.parse("2026-02-12T15:06:00Z"))));
        events.put("Galentine's Day", Timestamp.of(Date.from(Instant.parse("2026-02-13T15:07:00Z"))));
        events.put("Palentine's Day", Timestamp.of(Date.from(Instant.parse("2026-02-13T15:08:00Z"))));
        events.put("Valentine Phantom", Timestamp.of(Date.from(Instant.parse("2026-02-14T15:09:00Z"))));
        events.put("Singles Awareness Day", Timestamp.of(Date.from(Instant.parse("2026-02-15T15:10:00Z"))));
        events.put("Random Acts of Kindness Day", Timestamp.of(Date.from(Instant.parse("2026-02-17T15:11:00Z"))));
        events.put("International Pipe Smoking Day", Timestamp.of(Date.from(Instant.parse("2026-02-20T15:12:00Z"))));
        events.put("Twosday", Timestamp.of(Date.from(Instant.parse("2026-02-22T15:13:00Z"))));

// Martie
        events.put("Employee Appreciation Day", Timestamp.of(Date.from(Instant.parse("2026-03-06T15:14:00Z"))));
        events.put("State Patty's Day", Timestamp.of(Date.from(Instant.parse("2026-03-07T15:15:00Z"))));
        events.put("Pi Day", Timestamp.of(Date.from(Instant.parse("2026-03-14T15:16:00Z"))));
        events.put("White Day", Timestamp.of(Date.from(Instant.parse("2026-03-14T15:17:00Z"))));
        events.put("Steak and Blowjob Day", Timestamp.of(Date.from(Instant.parse("2026-03-14T15:18:00Z"))));
        events.put("Unofficial Saint Patrick's Day", Timestamp.of(Date.from(Instant.parse("2026-03-14T15:19:00Z"))));
        events.put("World Contact Day", Timestamp.of(Date.from(Instant.parse("2026-03-15T15:20:00Z"))));
        events.put("Transit Driver Appreciation Day", Timestamp.of(Date.from(Instant.parse("2026-03-18T15:21:00Z"))));
        events.put("International Client's Day", Timestamp.of(Date.from(Instant.parse("2026-03-19T15:22:00Z"))));
        events.put("Sun-Earth Day", Timestamp.of(Date.from(Instant.parse("2026-03-20T15:23:00Z"))));
        events.put("Document Freedom Day", Timestamp.of(Date.from(Instant.parse("2026-03-25T15:24:00Z"))));
        events.put("Shutdown Day", Timestamp.of(Date.from(Instant.parse("2026-03-28T15:25:00Z"))));
        events.put("Opening Day", Timestamp.of(Date.from(Instant.parse("2026-03-29T15:26:00Z"))));
        events.put("World Backup Day", Timestamp.of(Date.from(Instant.parse("2026-03-31T15:27:00Z"))));

// Aprilie
        events.put("April Fools' Day", Timestamp.of(Date.from(Instant.parse("2026-04-01T15:28:00Z"))));
        events.put("First Contact Day", Timestamp.of(Date.from(Instant.parse("2026-04-05T15:29:00Z"))));
        events.put("Aberri Eguna", Timestamp.of(Date.from(Instant.parse("2026-04-05T15:30:00Z"))));
        events.put("National Beer Day (United States)", Timestamp.of(Date.from(Instant.parse("2026-04-07T15:31:00Z"))));
        events.put("Day of Silence", Timestamp.of(Date.from(Instant.parse("2026-04-10T15:32:00Z"))));
        events.put("Black Day (South Korea)", Timestamp.of(Date.from(Instant.parse("2026-04-14T15:33:00Z"))));
        events.put("Cake and Cunnilingus Day", Timestamp.of(Date.from(Instant.parse("2026-04-14T15:34:00Z"))));
        events.put("Day of Dialogue", Timestamp.of(Date.from(Instant.parse("2026-04-15T15:35:00Z"))));
        events.put("Record Store Day", Timestamp.of(Date.from(Instant.parse("2026-04-18T15:36:00Z"))));
        events.put("Hardware Freedom Day", Timestamp.of(Date.from(Instant.parse("2026-04-18T15:37:00Z"))));
        events.put("International Pixel-Stained Technopeasant Day", Timestamp.of(Date.from(Instant.parse("2026-04-23T15:38:00Z"))));
        events.put("Newman Day", Timestamp.of(Date.from(Instant.parse("2026-04-26T15:39:00Z"))));
        events.put("UnFreedom Day", Timestamp.of(Date.from(Instant.parse("2026-04-27T15:40:00Z"))));
        events.put("Honesty Day", Timestamp.of(Date.from(Instant.parse("2026-04-30T15:41:00Z"))));

// Mai
        events.put("May Day (Washington College)", Timestamp.of(Date.from(Instant.parse("2026-05-01T15:42:00Z"))));
        events.put("No Pants Day", Timestamp.of(Date.from(Instant.parse("2026-05-01T15:43:00Z"))));
        events.put("World Laughter Day", Timestamp.of(Date.from(Instant.parse("2026-05-03T15:44:00Z"))));
        events.put("Star Wars Day", Timestamp.of(Date.from(Instant.parse("2026-05-04T15:45:00Z"))));
        events.put("National Cartoonist Day", Timestamp.of(Date.from(Instant.parse("2026-05-05T15:46:00Z"))));
        events.put("International No Diet Day", Timestamp.of(Date.from(Instant.parse("2026-05-06T15:47:00Z"))));
        events.put("National Day of Reason", Timestamp.of(Date.from(Instant.parse("2026-05-07T15:48:00Z"))));
        events.put("National Public Gardens Day", Timestamp.of(Date.from(Instant.parse("2026-05-08T15:49:00Z"))));
        events.put("World Ballet Day", Timestamp.of(Date.from(Instant.parse("2026-05-19T15:50:00Z"))));
        events.put("World Metrology Day", Timestamp.of(Date.from(Instant.parse("2026-05-20T15:51:00Z"))));
        events.put("Everybody Draw Mohammed Day", Timestamp.of(Date.from(Instant.parse("2026-05-20T15:52:00Z"))));
        events.put("World Goth Day", Timestamp.of(Date.from(Instant.parse("2026-05-22T15:53:00Z"))));
        events.put("World Fiddle Day", Timestamp.of(Date.from(Instant.parse("2026-05-23T15:54:00Z"))));
        events.put("Geek Pride Day", Timestamp.of(Date.from(Instant.parse("2026-05-25T15:55:00Z"))));
        events.put("Towel Day", Timestamp.of(Date.from(Instant.parse("2026-05-25T15:56:00Z"))));
        events.put("National Paper Airplane Day", Timestamp.of(Date.from(Instant.parse("2026-05-26T15:57:00Z"))));

// Iunie
        events.put("National Donut Day", Timestamp.of(Date.from(Instant.parse("2026-06-05T15:58:00Z"))));
        events.put("National Streaming Day", Timestamp.of(Date.from(Instant.parse("2026-06-06T15:59:00Z"))));
        events.put("Loving Day", Timestamp.of(Date.from(Instant.parse("2026-06-12T16:00:00Z"))));
        events.put("Bloomsday", Timestamp.of(Date.from(Instant.parse("2026-06-16T16:01:00Z"))));
        events.put("Autistic Pride Day", Timestamp.of(Date.from(Instant.parse("2026-06-18T16:02:00Z"))));
        events.put("Fogueres d'Alacant", Timestamp.of(Date.from(Instant.parse("2026-06-19T16:03:00Z"))));
        events.put("International Surfing Day", Timestamp.of(Date.from(Instant.parse("2026-06-20T16:04:00Z"))));
        events.put("Solstice Cyclists", Timestamp.of(Date.from(Instant.parse("2026-06-20T16:05:00Z"))));
        events.put("Go Skateboarding Day", Timestamp.of(Date.from(Instant.parse("2026-06-21T16:06:00Z"))));
        events.put("Summerween", Timestamp.of(Date.from(Instant.parse("2026-06-22T16:07:00Z"))));
        events.put("Ratcatcher's Day", Timestamp.of(Date.from(Instant.parse("2026-06-26T16:08:00Z"))));

// Iulie
        events.put("World UFO Day", Timestamp.of(Date.from(Instant.parse("2026-07-02T16:09:00Z"))));
        events.put("Alice Day (observance)", Timestamp.of(Date.from(Instant.parse("2026-07-04T16:10:00Z"))));
        events.put("X-Day (Church of the SubGenius)", Timestamp.of(Date.from(Instant.parse("2026-07-05T16:11:00Z"))));
        events.put("National Fried Chicken Day", Timestamp.of(Date.from(Instant.parse("2026-07-06T16:12:00Z"))));
        events.put("World Rock Day", Timestamp.of(Date.from(Instant.parse("2026-07-13T16:13:00Z"))));
        events.put("World Emoji Day", Timestamp.of(Date.from(Instant.parse("2026-07-17T16:14:00Z"))));
        events.put("Christmas in July", Timestamp.of(Date.from(Instant.parse("2026-07-25T16:15:00Z"))));
        events.put("System Administrator Appreciation Day", Timestamp.of(Date.from(Instant.parse("2026-07-31T16:16:00Z"))));

// August
        events.put("International Beer Day", Timestamp.of(Date.from(Instant.parse("2026-08-07T16:17:00Z"))));
        events.put("International Cat Day", Timestamp.of(Date.from(Instant.parse("2026-08-08T16:18:00Z"))));
        events.put("Book Lovers Day", Timestamp.of(Date.from(Instant.parse("2026-08-09T16:19:00Z"))));
        events.put("Prisoners' Justice Day", Timestamp.of(Date.from(Instant.parse("2026-08-10T16:20:00Z"))));
        events.put("International Apostrophe Day", Timestamp.of(Date.from(Instant.parse("2026-08-21T16:21:00Z"))));
        events.put("National Dog Day", Timestamp.of(Date.from(Instant.parse("2026-08-26T16:22:00Z"))));

// Septembrie
        events.put("Star Trek Day", Timestamp.of(Date.from(Instant.parse("2026-09-08T16:23:00Z"))));
        events.put("World Physical Therapy Day", Timestamp.of(Date.from(Instant.parse("2026-09-08T16:24:00Z"))));
        events.put("Devendrar Jayanti", Timestamp.of(Date.from(Instant.parse("2026-09-11T16:25:00Z"))));
        events.put("Mindfulness Day", Timestamp.of(Date.from(Instant.parse("2026-09-12T16:26:00Z"))));
        events.put("International Talk Like a Pirate Day", Timestamp.of(Date.from(Instant.parse("2026-09-19T16:27:00Z"))));
        events.put("Plunderathon", Timestamp.of(Date.from(Instant.parse("2026-09-19T16:28:00Z"))));
        events.put("Software Freedom Day", Timestamp.of(Date.from(Instant.parse("2026-09-19T16:29:00Z"))));
        events.put("Culture Freedom Day", Timestamp.of(Date.from(Instant.parse("2026-09-19T16:30:00Z"))));
        events.put("September (song)", Timestamp.of(Date.from(Instant.parse("2026-09-21T16:31:00Z"))));
        events.put("Hobbit Day", Timestamp.of(Date.from(Instant.parse("2026-09-22T16:32:00Z"))));
        events.put("Arthur's Day", Timestamp.of(Date.from(Instant.parse("2026-09-24T16:33:00Z"))));
        events.put("Ask a Stupid Question Day", Timestamp.of(Date.from(Instant.parse("2026-09-27T16:34:00Z"))));
        events.put("Blasphemy Day", Timestamp.of(Date.from(Instant.parse("2026-09-30T16:35:00Z"))));

// Octombrie
        events.put("World Sake Day", Timestamp.of(Date.from(Instant.parse("2026-10-01T16:36:00Z"))));
        events.put("National Boyfriend Day", Timestamp.of(Date.from(Instant.parse("2026-10-03T16:37:00Z"))));
        events.put("Cassette Store Day", Timestamp.of(Date.from(Instant.parse("2026-10-10T16:38:00Z"))));
        events.put("White Flower Day", Timestamp.of(Date.from(Instant.parse("2026-10-15T16:39:00Z"))));
        events.put("Spirit Day", Timestamp.of(Date.from(Instant.parse("2026-10-15T16:40:00Z"))));
        events.put("Persons Day", Timestamp.of(Date.from(Instant.parse("2026-10-18T16:41:00Z"))));
        events.put("Mole Day", Timestamp.of(Date.from(Instant.parse("2026-10-23T16:42:00Z"))));
        events.put("Mischief Night", Timestamp.of(Date.from(Instant.parse("2026-10-30T16:43:00Z"))));
        events.put("Thevar Jayanthi", Timestamp.of(Date.from(Instant.parse("2026-10-30T16:44:00Z"))));
        events.put("Nickanan Night", Timestamp.of(Date.from(Instant.parse("2026-10-30T16:45:00Z"))));

// Noiembrie
        events.put("One Web Day", Timestamp.of(Date.from(Instant.parse("2026-11-03T16:46:00Z"))));
        events.put("Singles' Day", Timestamp.of(Date.from(Instant.parse("2026-11-11T16:47:00Z"))));
        events.put("World Kindness Day", Timestamp.of(Date.from(Instant.parse("2026-11-13T16:48:00Z"))));
        events.put("Sadie Hawkins Day", Timestamp.of(Date.from(Instant.parse("2026-11-13T16:49:00Z"))));
        events.put("Children's Day (India)", Timestamp.of(Date.from(Instant.parse("2026-11-14T16:50:00Z"))));
        events.put("International Students' Day", Timestamp.of(Date.from(Instant.parse("2026-11-17T16:51:00Z"))));
        events.put("Evolution Day", Timestamp.of(Date.from(Instant.parse("2026-11-24T16:52:00Z"))));
        events.put("Black Friday (shopping)", Timestamp.of(Date.from(Instant.parse("2026-11-27T16:53:00Z"))));
        events.put("Cyber Black Friday", Timestamp.of(Date.from(Instant.parse("2026-11-27T16:54:00Z"))));
        events.put("Buy Nothing Day", Timestamp.of(Date.from(Instant.parse("2026-11-27T16:55:00Z"))));
        events.put("Brown Friday", Timestamp.of(Date.from(Instant.parse("2026-11-27T16:56:00Z"))));
        events.put("National Day of Listening", Timestamp.of(Date.from(Instant.parse("2026-11-27T16:57:00Z"))));
        events.put("Remember Everyone Deployed", Timestamp.of(Date.from(Instant.parse("2026-11-27T16:58:00Z"))));
        events.put("Small Business Saturday", Timestamp.of(Date.from(Instant.parse("2026-11-28T16:59:00Z"))));
        events.put("Cyber Monday", Timestamp.of(Date.from(Instant.parse("2026-11-30T17:00:00Z"))));
        events.put("Travel Tuesday", Timestamp.of(Date.from(Instant.parse("2026-12-01T17:01:00Z"))));
        events.put("Blue Beanie Day", Timestamp.of(Date.from(Instant.parse("2026-11-30T17:02:00Z"))));

// Decembrie
        events.put("Crate Day", Timestamp.of(Date.from(Instant.parse("2026-12-04T17:03:00Z"))));
        events.put("Small Business Saturday (UK)", Timestamp.of(Date.from(Instant.parse("2026-12-05T17:04:00Z"))));
        events.put("Monkey Day", Timestamp.of(Date.from(Instant.parse("2026-12-14T17:05:00Z"))));
        events.put("Black Friday (partying)", Timestamp.of(Date.from(Instant.parse("2026-12-18T17:06:00Z"))));
        events.put("Super Saturday", Timestamp.of(Date.from(Instant.parse("2026-12-19T17:07:00Z"))));
        events.put("Bundle Day", Timestamp.of(Date.from(Instant.parse("2026-12-19T17:08:00Z"))));
        events.put("The Annual Global Orgasm for Peace", Timestamp.of(Date.from(Instant.parse("2026-12-22T17:09:00Z"))));
        events.put("Festivus", Timestamp.of(Date.from(Instant.parse("2026-12-23T17:10:00Z"))));
        events.put("Chrismukkah", Timestamp.of(Date.from(Instant.parse("2026-12-25T17:11:00Z"))));
        events.put("Good Riddance Day", Timestamp.of(Date.from(Instant.parse("2026-12-28T17:12:00Z"))));

             db.collection("Evenimente").document("\uD83C\uDF89 Unofficial Observances")
                .set(events).get();

        System.out.println("Toul bine! Verifica Firestore acum :)");

*/
    }
}
