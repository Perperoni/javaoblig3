package no.hvl.dat100.oppgave3;

import no.hvl.dat100.common.TODO;
import no.hvl.dat100.oppgave1.*;

public class Blogg {

	private Innlegg[] innleggstabell;
    private int nesteledig;

	public Blogg() {
		this.innleggstabell = new Innlegg[20];
        this.nesteledig = 0;
	}

	public Blogg(int lengde) {
		this.innleggstabell = new Innlegg[lengde];
        this.nesteledig = 0;
	}

	public int getAntall() {
		return nesteledig;
	}
	
	public Innlegg[] getSamling() {
		return innleggstabell;

	}
	
	public int finnInnlegg(Innlegg innlegg) {

		for (int i = 0; i < nesteledig; i++) {
            if (innleggstabell[i].erLik(innlegg)) {
                return i;
            }
        }
        return -1;
	}

	public boolean finnes(Innlegg innlegg) {
		return finnInnlegg(innlegg) != -1;
	}

	public boolean ledigPlass() {
		return nesteledig < innleggstabell.length;

	}
	
	public boolean leggTil(Innlegg innlegg) {

		if (!finnes(innlegg) && ledigPlass()) {
            innleggstabell[nesteledig] = innlegg;
            nesteledig++;
            return true;
        } else  {
            return false;
        }
	}
	
	public String toString() {
		String resultat = nesteledig + "\n";
        for (int i = 0; i < nesteledig; i++) {
            resultat += innleggstabell[i].toString();
        }
        return resultat;
	}

	// valgfrie oppgaver nedenfor
	
	public void utvid() {
		Innlegg[] nyTabell = new Innlegg[innleggstabell.length * 2];
        for (int i = 0; i < innleggstabell.length; i++) {
            nyTabell[i] = innleggstabell[i];
        }
        innleggstabell = nyTabell;
	}
	
	public boolean leggTilUtvid(Innlegg innlegg) {

		if (!finnes(innlegg)) {
            if (!ledigPlass()) {
                utvid();
            }
            innleggstabell[nesteledig] = innlegg;
            nesteledig++;
            return true;
        }
        return false;
	}
	
	public boolean slett(Innlegg innlegg) {
		
		int index = finnInnlegg(innlegg);
        if (index != -1) {
            for (int i = index; i < nesteledig - 1; i++) {
                innleggstabell[i] = innleggstabell[i + 1];
            }
            innleggstabell[nesteledig - 1] = null;
            nesteledig--;
            return true;
        }
        return false;
	}
	
	public int[] search(String keyword) {
		
		int count = 0;

        for (int i = 0; i < nesteledig; i++) {
            if (innleggstabell[i].toString().contains(keyword)) {
                count++;
            }
        }
        int[] ids = new int[count];
        int j = 0;
        for (int i = 0; i < nesteledig; i++) {
            if (innleggstabell[i].toString().contains(keyword)) {
                ids[j] = innleggstabell[i].getId();
                j++;
            }
        }
        return ids;
	}
}