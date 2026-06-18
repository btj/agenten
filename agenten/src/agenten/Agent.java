package agenten;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.IntStream;

import logicalcollections.LogicalList;

/**
 * @invar | IntStream.range(0, getConversatie().size()).allMatch(i -> getConversatie().get(i).isGeldigBericht(this, i))
 */
public class Agent implements Tegenpartij {
	
	/**
	 * @invar | conversatie != null
	 * @invar | conversatie.stream().allMatch(b -> b != null) // Phase 2
	 * @invar | IntStream.range(0, conversatie.size()).allMatch(i -> // Phase 3
	 *        |     conversatie.get(i).tegenpartij() instanceof Agent a ?
	 *        |         conversatie.get(i).tegenpartijReferentie() < a.conversatie.size() &&
	 *        |         a.conversatie.get(conversatie.get(i).tegenpartijReferentie()).tegenpartij() == this &&
	 *        |         a.conversatie.get(conversatie.get(i).tegenpartijReferentie()).inhoud().equals(
	 *        |             conversatie.get(i).inhoud()) &&
	 *        |         (i % 2) != (conversatie.get(i).tegenpartijReferentie() % 2)
	 *        |     : true
	 *        | )
	 * 
	 * @representationObject
	 * @peerObjects
	 *     De agenten die voorkomen in de conversatie als tegenpartij.
	 *     | conversatie.stream().flatMap(b -> b.tegenpartij() instanceof Agent a ? Stream.of(a) : null).toArray()
	 */
	private List<Bericht> conversatie = new ArrayList<>();
	
	/**
	 * @post | result != null
	 * @post | result.stream().allMatch(b -> b != null)
	 * @creates | result
	 * @peerObjects
	 *     De agenten die in het resultaat voorkomen als tegenpartij.
	 *     | result.stream().flatMap(b -> b.tegenpartij() instanceof Agent a ? Stream.of(a) : null).toArray()
	 */
	public List<Bericht> getConversatie() { return List.copyOf(conversatie); }
	
	/**
	 * @post | getConversatie().isEmpty()
	 */
	public Agent() {}
	
	/**
	 * @pre | inhoud != null
	 * @pre | 0 <= tegenpartijReferentie
	 * @mutates_properties | getConversatie()
	 * @post | getConversatie().equals(LogicalList.plus(old(getConversatie()), new Bericht(inhoud, new Gebruiker(), tegenpartijReferentie)))
	 */
	public void addGebruikerBericht(String inhoud, int tegenpartijReferentie) {
		conversatie.add(new Bericht(inhoud, new Gebruiker(), tegenpartijReferentie));
	}
	
	/**
	 * @pre | naam != null
	 * @pre | inhoud != null
	 * @pre | 0 <= tegenpartijReferentie
	 * @mutates_properties | getConversatie()
	 * @post | getConversatie().equals(LogicalList.plus(old(getConversatie()), new Bericht(inhoud, new Hulpmiddel(naam), tegenpartijReferentie)))
	 */
	public void addHulpmiddelBericht(String naam, String inhoud, int tegenpartijReferentie) {
		conversatie.add(new Bericht(inhoud, new Hulpmiddel(naam), tegenpartijReferentie));
	}

	/**
	 * @pre | tegenpartij != null
	 * @pre | inhoud != null
	 * @pre | getConversatie().size() % 2 == 1
	 * @pre | tegenpartij.getConversatie().size() % 2 == 0
	 * @mutates_properties | getConversatie(), tegenpartij.getConversatie()
	 * @post | getConversatie().equals(LogicalList.plus(old(getConversatie()), new Bericht(inhoud, tegenpartij, old(tegenpartij.getConversatie().size()))))
	 * @post | tegenpartij.getConversatie().equals(LogicalList.plus(old(tegenpartij.getConversatie()), new Bericht(inhoud, this, old(getConversatie().size()))))
	 */
	public void addAgentBericht(Agent tegenpartij, String inhoud) {
		int mijnIndex = conversatie.size();
		int zijnIndex = tegenpartij.conversatie.size();
		conversatie.add(new Bericht(inhoud, tegenpartij, zijnIndex));
		tegenpartij.conversatie.add(new Bericht(inhoud, this, mijnIndex));
	}
	
	/**
	 * @pre | inhoud != null
	 * @pre | agent != null
	 * @inspects | this
	 * @post | result == (
	 *       |     tegenpartijReferentie >= 0 &&
	 *       |     tegenpartijReferentie < getConversatie().size() &&
	 *       |     getConversatie().get(tegenpartijReferentie).tegenpartij() == agent &&
	 *       |     getConversatie().get(tegenpartijReferentie).inhoud().equals(inhoud) &&
	 *       |     getConversatie().get(tegenpartijReferentie).tegenpartijReferentie() == index &&
	 *       |     (index % 2) != (tegenpartijReferentie % 2)
	 *       | )
	 */
	public boolean isGeldigBericht(String inhoud, int tegenpartijReferentie, Agent agent, int index) {
		return
				tegenpartijReferentie >= 0 &&
				tegenpartijReferentie < conversatie.size() &&
				conversatie.get(tegenpartijReferentie).tegenpartij() == agent &&
				conversatie.get(tegenpartijReferentie).inhoud().equals(inhoud) &&
				conversatie.get(tegenpartijReferentie).tegenpartijReferentie() == index &&
				(index % 2) != (tegenpartijReferentie % 2);
	}
	
	private Agent getOuder() {
		if (!conversatie.isEmpty() && conversatie.get(0).tegenpartij() instanceof Agent ouder)
			return ouder;
		return null;
	}
	
	public Iterator<Agent> voorouderIterator() {
		return new Iterator<>() {
			Agent ouder = getOuder();
			public boolean hasNext() {
				return ouder != null;
			}
			public Agent next() {
				Agent result = ouder;
				ouder = ouder.getOuder();
				return result;
			}
		};
	}
	
	public void forEachAgentTegenpartij(Consumer<? super Agent> consumer) {
		for (Bericht bericht : conversatie)
			if (bericht.tegenpartij() instanceof Agent a)
				consumer.accept(a);
	}

}
