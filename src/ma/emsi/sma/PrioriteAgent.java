package ma.emsi.sma;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class PrioriteAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("Proactive Agent " + getLocalName() + " is ready to classify priorities.");

        addBehaviour(new CyclicBehaviour(this) {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    System.out.println("-> " + getLocalName() + " received a request to evaluate.");

                    String content = msg.getContent().toLowerCase();
                    int priorityLevel = 1;

                    if (content.contains("examen")) {
                        priorityLevel = 3;
                    } else if (content.contains("tp")) {
                        priorityLevel = 2;
                    }

                    System.out.println("   Assigned Priority Level: " + priorityLevel);

                    // NEW: Forward the message to the OptimisationAgent
                    ACLMessage forwardMsg = new ACLMessage(ACLMessage.INFORM);
                    forwardMsg.addReceiver(new jade.core.AID("OptimisationAgent", jade.core.AID.ISLOCALNAME));
                    // Append the priority to the content so the next agent knows it
                    forwardMsg.setContent(msg.getContent() + " | Priorité: " + priorityLevel);
                    send(forwardMsg);
                    System.out.println("<- " + getLocalName() + " forwarded the request to OptimisationAgent.");

                } else {
                    block();
                }
            }
        });
    }
}