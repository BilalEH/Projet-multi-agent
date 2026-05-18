package ma.emsi.sma;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class PlanningAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("Proactive Agent " + getLocalName() + " is ready and monitoring the planning.");

        // We add the Behaviour inside the setup() method
        addBehaviour(new CyclicBehaviour(this) {

            @Override
            public void action() {
                // Receive any incoming message
                ACLMessage msg = receive();
                if (msg != null) {
                    System.out.println("-> " + getLocalName() + " received a message from " + msg.getSender().getLocalName());
                    System.out.println("   Content: " + msg.getContent());

                    // Simulate verifying the planning
                    System.out.println("   " + getLocalName() + " verifies planning: Slot is available.");

                    // Forward the message to the PrioriteAgent
                    ACLMessage forwardMsg = new ACLMessage(ACLMessage.INFORM);
                    forwardMsg.addReceiver(new jade.core.AID("PrioriteAgent", jade.core.AID.ISLOCALNAME));
                    forwardMsg.setContent(msg.getContent());
                    send(forwardMsg);
                    System.out.println("<- " + getLocalName() + " forwarded the request to PrioriteAgent.");

                } else {
                    block(); // Now the IDE knows this belongs to the CyclicBehaviour
                }
            }
        }); // End of CyclicBehaviour
    }
}