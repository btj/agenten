package agenten;

/**
 * @immutable
 */
public record Gebruiker() implements Tegenpartij {

	/**
	 * @pre | inhoud != null
	 * @pre | agent != null
	 * @inspects |
	 * @post | result == (tegenpartijReferentie >= 0)
	 */
	public boolean isGeldigBericht(String inhoud, int tegenpartijReferentie, Agent agent, int index) {
		return tegenpartijReferentie >= 0;
	}
	
}
