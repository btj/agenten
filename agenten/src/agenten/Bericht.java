package agenten;

public record Bericht(String inhoud, Tegenpartij tegenpartij, int tegenpartijReferentie) {

	// Formele specificaties bij record-constructors doen FSC4J crashen!
	/*
	 * @pre | inhoud != null
	 * @pre | tegenpartij != null
	 * @pre | 0 <= tegenpartijReferentie
	 * @post | inhoud().equals(inhoud)
	 * @post | tegenpartij().equals(tegenpartij)
	 * @post | tegenpartijReferentie() == tegenpartijReferentie
	 */
	public Bericht {
	}
	
	/**
	 * @pre | agent != null
	 * @post | result == tegenpartij().isGeldigBericht(inhoud(), tegenpartijReferentie(), agent, index)
	 */
	public boolean isGeldigBericht(Agent agent, int index) {
		return tegenpartij.isGeldigBericht(inhoud, tegenpartijReferentie, agent, index);
	}

}
