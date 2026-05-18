package ma.emsi.sma;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class OptimisationAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("Proactive Agent " + getLocalName() + " is ready to optimize room allocation.");

        addBehaviour(new CyclicBehaviour(this) {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    System.out.println("-> " + getLocalName() + " received evaluated request from " + msg.getSender().getLocalName());

                    String content = msg.getContent().toLowerCase();
                    String roomAssigned = "Salle Standard"; // Default room

                    // Simple logic to assign a room based on the requested equipment or type
                    if (content.contains("informatique") || content.contains("tp")) {
                        roomAssigned = "Laboratoire Informatique (Capacité: 40)";
                    } else if (content.contains("vidéoprojecteur")) {
                        roomAssigned = "Salle avec Vidéoprojecteur (Capacité: 60)";
                    }

                    System.out.println("   " + getLocalName() + " matched constraints. Assigned room: [" + roomAssigned + "]");

                    // NEW: Forward the decision to the NotificationAgent
                    ACLMessage forwardMsg = new ACLMessage(ACLMessage.INFORM);
                    forwardMsg.addReceiver(new jade.core.AID("NotificationAgent", jade.core.AID.ISLOCALNAME));
                    forwardMsg.setContent(roomAssigned); // Send only the room name
                    send(forwardMsg);
                    System.out.println("<- " + getLocalName() + " forwarded the decision to NotificationAgent.");

                } else {
                    block();
                }
            }
        });
    }
}