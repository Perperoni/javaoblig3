package no.hvl.dat100.oppgave5;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.*;
import no.hvl.dat100.oppgave2.*;
import no.hvl.dat100.oppgave3.*;

import javax.swing.JOptionPane;

public class LesBlogg {

	private static String TEKST = "TEKST";
	private static String BILDE = "BILDE";

	public static Blogg les(String mappe, String filnavn) {
		String fullPath = mappe + filnavn;
		try {
			Scanner scanner = new Scanner(new File(fullPath));
			Blogg blog = new Blogg();
			int numberOfPosts = Integer.parseInt(scanner.nextLine());

			for (int i = 0; i < numberOfPosts; i++) {
				String type = scanner.nextLine();
				int id = Integer.parseInt(scanner.nextLine());
				String author = scanner.nextLine();
				String date = scanner.nextLine();
				int likes = Integer.parseInt(scanner.nextLine());
				String content = scanner.nextLine();
				String url = "";
				if (type.equals(BILDE)) url = scanner.nextLine();

				if (type.equals(TEKST)) blog.leggTil(new Tekst(id, author, date, likes, content));
				if (type.equals(BILDE)) blog.leggTil(new Bilde(id, author,date, likes, content, url));
			}
			return blog;

		}catch (Exception e) {
			System.err.println("Error: " + e.getMessage());
			return new Blogg();
		}
	}
}
