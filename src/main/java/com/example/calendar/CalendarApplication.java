package com.example.calendar;

import com.google.api.core.ApiFuture;
import com.google.api.gax.rpc.ApiStreamObserver;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.google.firebase.internal.NonNull;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.handler.SimpleUrlHandlerMapping;
import org.threeten.bp.LocalDate;
import org.threeten.bp.format.DateTimeFormatter;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLOutput;
import java.time.Month;
import java.util.*;
import java.util.concurrent.ExecutionException;

@SpringBootApplication
@Controller
public class CalendarApplication {

	public static void main(String[] args)
			throws ExecutionException, InterruptedException, IOException {
		SpringApplication.run(CalendarApplication.class, args);

	}

	@GetMapping("/")
	public  String home(Model model) throws IOException, ExecutionException, InterruptedException {

		LocalDate localDate = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM", Locale.ENGLISH);

		String newDay = localDate.format(formatter);
		model.addAttribute("localDate",newDay);


		Firebase firebase = new Firebase();
		firebase.create();

		Map<String, ArrayList<String>> list = firebase.prelucreazaCuDublaBucla();
		model.addAttribute("list", list);

		System.out.println(list);

		return "index.html";
	}

	@GetMapping("/about.html")
	public String about(){
		return "about.html";
	}    


	@GetMapping("/calendar.html")
	public String calendar(Model model){
		LocalDate localDate = LocalDate.now();

		DateTimeFormatter formatter_luna = DateTimeFormatter.ofPattern("MMMM", Locale.ENGLISH);
		DateTimeFormatter formatter_an = DateTimeFormatter.ofPattern("yyyy", Locale.ENGLISH);

		String luna = localDate.format(formatter_luna);
		String an_nou = localDate.format(formatter_an);

		System.out.println(luna);

		 model.addAttribute("luna", luna);
		 model.addAttribute("an",an_nou);

         //CALENDAR

        calendar_test calendarTest = new calendar_test();
        ArrayList<String> list = calendarTest.genereaza_vizual_luna();
        model.addAttribute("list",list);


		List<String> lunile = new ArrayList<>(List.of(
				"January", "February", "March", "April",
				"May", "June", "July", "August",
				"September", "October", "November", "December"));

		model.addAttribute("lunile",lunile);

		return "calendar.html";
	}

	@RequestMapping("/index")
	public String index(@RequestParam("data") String zi,  @RequestParam("luna_noua_selectata") String luna,
						@RequestParam(name = "an", required = false) Integer an){

		if (luna == null || luna.isBlank()) {
			luna = "December";
		}
		if (an == null) {
			an = 2027;
		}

		int data = Integer.parseInt(zi);
		int monthNumber = Month.valueOf(luna.toUpperCase()).getValue();
		int an_nou = an;

		System.out.println(data + " " + monthNumber + " " + an_nou);
		return "index.html";
	}





}
