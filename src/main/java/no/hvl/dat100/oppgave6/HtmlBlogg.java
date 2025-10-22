package no.hvl.dat100.oppgave6;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.Innlegg;
import no.hvl.dat100.oppgave3.Blogg;

import java.util.Collection;

public class HtmlBlogg extends Blogg {

	public HtmlBlogg() {
		super();
	}
	
	private static String HTMLPREFIX = 
			"<html>\n\t<head>\n\t\t<title>DAT100 Blogg</title>\n\t</head>\n\t<body>\n";
	
	private static String HTMLPOSTFIX = 
			"\t</body>\n</html>";
	
	@Override
	public String toString() {
		String returnString = HTMLPREFIX;

		for (int i = 0; i < super.getAntall(); i++) {
			returnString = returnString + this.getSamling()[i].toHTML() + "<hr>\n";
		}

		returnString = returnString + HTMLPOSTFIX;
		return returnString;
	}
}
