package no.hvl.dat100.oppgave4;

import java.io.*;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave3.*;

public class SkrivBlogg {

	public static boolean skriv(Blogg samling, String mappe, String filnavn) {
		File parentDirectory = new File(mappe);
		String filePath = mappe + filnavn;
		try (FileWriter writer = new FileWriter(filePath)){
			if (!parentDirectory.exists()) throw new Exception(parentDirectory.toString() + " (Directory does not exist)");
			writer.write(samling.toString());
			System.out.println(mappe + ": Content successfully written to " + filnavn);
		} catch (Exception e) {
			System.err.println("Error: " + e.getMessage());
			return false;
		}

		return true;
	}
}
