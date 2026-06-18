package agenten;

public interface Tegenpartij {
	
	/*
	 * Gedragssubtypering betekent dat de specificaties van overschrijvende methodes strenger moeten zijn dan
	 * de specificaties van overschreven methodes. Hiervoor volstaat het dat
	 * de preconditie van de overschreven methode strenger is (of equivalent), en de postconditie
	 * zwakker (of equivalent).
	 */
	/**
	 * @pre | inhoud != null
	 * @pre | agent != null
	 * @inspects | this
	 * @post | tegenpartijReferentie >= 0 || !result
	 */
	boolean isGeldigBericht(String inhoud, int tegenpartijReferentie, Agent agent, int index);

}
