package agenten.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.junit.jupiter.api.Test;

import agenten.Agent;
import agenten.Bericht;
import agenten.Gebruiker;
import agenten.Hulpmiddel;

class AgentenTests {
	
	Hulpmiddel hulpmiddel = new Hulpmiddel("bash");
	Agent agent1 = new Agent();
	Agent agent2 = new Agent();

	@Test
	void testHulpmiddelConstructor() {
		assertEquals("bash", hulpmiddel.naam());
	}
	
	@Test
	void testAgentConstructor() {
		assertTrue(agent1.getConversatie().isEmpty());
	}
	
	@Test
	void testAddGebruikerBericht() {
		agent1.addGebruikerBericht("Implementeer een Agenten-abstractie.", 0);
		assertEquals(List.of(new Bericht("Implementeer een Agenten-abstractie.", new Gebruiker(), 0)), agent1.getConversatie());
	}
	
	@Test
	void testAddHulpmiddelBericht() {
		agent1.addHulpmiddelBericht("bash", "echo 'public class Agent {}' > Agent.java", 0);
		assertEquals(List.of(new Bericht("echo 'public class Agent {}' > Agent.java", new Hulpmiddel("bash"), 0)), agent1.getConversatie());
	}
	
	@Test
	void testAddAgentBericht() {
		agent1.addGebruikerBericht("Implementeer een Agenten-abstractie.", 0);
		agent1.addAgentBericht(agent2, "Implementeer klasse Agent.");
		assertEquals(List.of(
				new Bericht("Implementeer een Agenten-abstractie.", new Gebruiker(), 0),
				new Bericht("Implementeer klasse Agent.", agent2, 0)), agent1.getConversatie());
	    assertEquals(List.of(new Bericht("Implementeer klasse Agent.", agent1, 1)), agent2.getConversatie());
	}
	
	@Test
	void testIsGeldigBericht() {
		agent1.addGebruikerBericht("Implementeer een Agenten-abstractie.", 0);
		agent1.addAgentBericht(agent2, "Implementeer klasse Agent.");
		
		assertTrue(agent2.isGeldigBericht("Implementeer klasse Agent.", 0, agent1, 1));
		assertFalse(agent2.isGeldigBericht("Implementeer klasse HashMap.", 0, agent1, 1));
		assertFalse(agent2.isGeldigBericht("Implementeer klasse Agent.", 1, agent1, 1));
		assertFalse(agent2.isGeldigBericht("Implementeer klasse Agent.", 0, agent2, 1));
		assertFalse(agent2.isGeldigBericht("Implementeer klasse Agent.", 0, agent1, 0));		
	}
	
	@Test
	void testVoorouderIterator() {
		agent1.addGebruikerBericht("Implementeer een Agenten-abstractie.", 0);
		agent1.addAgentBericht(agent2, "Implementeer klasse Agent.");
		Agent agent3 = new Agent();
		agent2.addAgentBericht(agent3, "Implementeer methode voorouderIterator().");
		ArrayList<Agent> resultaat = new ArrayList<>();
		for (Iterator<Agent> i = agent3.voorouderIterator(); i.hasNext(); )
			resultaat.add(i.next());
		assertEquals(List.of(agent2, agent1), resultaat);
	}
	
	@Test
	void testForEachAgentTegenpartij() {
		agent1.addGebruikerBericht("Implementeer een Agenten-abstractie.", 0);
		agent1.addAgentBericht(agent2, "Implementeer klasse Agent.");
		agent2.addAgentBericht(agent1, "OK, ben ermee bezig.");
		Agent agent3 = new Agent();
		agent1.addAgentBericht(agent3, "Implementeer klasse Bericht.");
		
		ArrayList<Agent> resultaat = new ArrayList<>();
		agent1.forEachAgentTegenpartij(a -> resultaat.add(a));
		assertEquals(List.of(agent2, agent2, agent3), resultaat);
	}
	
	@Test
	void testGetConversatieRepresentatieblootstelling() {
		List<Bericht> conversatie = agent1.getConversatie();
		try {
			conversatie.add(new Bericht("Fake", agent1, 0));
		} catch (Throwable t) {}
		assertEquals(List.of(), agent1.getConversatie());
	}

}
