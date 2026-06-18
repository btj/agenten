package agenten;

/**
 * @immutable
 */
public record Hulpmiddel(String naam) implements Tegenpartij {
	
	/**
	 * @throws IllegalArgumentException | inhoud == null
	 * @throws IllegalArgumentException | agent == null
	 * @inspects |
	 * @post | result == (tegenpartijReferentie >= 0)
	 */
	public boolean isGeldigBericht(String inhoud, int tegenpartijReferentie, Agent agent, int index) {
		if (inhoud == null)
			throw new IllegalArgumentException("`inhoud` is null");
		if (agent == null)
			throw new IllegalArgumentException("`agent` is null");
		
		return tegenpartijReferentie >= 0;
	}

}
