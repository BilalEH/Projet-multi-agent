package ma.emsi.sma;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class NotificationAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("Reactive Agent " + getLocalName() + " is ready to notify.");

        addBehaviour(new CyclicBehaviour(this) {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    System.out.println("-> " + getLocalName() + " received final decision from " + msg.getSender().getLocalName());

                    String roomAssigned = msg.getContent();

                    // Send confirmation back to the original sender (Professeur1)
                    ACLMessage reply = new ACLMessage(ACLMessage.INFORM);
                    reply.addReceiver(new jade.core.AID("Professeur1", jade.core.AID.ISLOCALNAME));
                    reply.setContent("Réservation confirmée pour : " + roomAssigned);
                    send(reply);

                    System.out.println("<- " + getLocalName() + " sent final confirmation to Professeur1.");
                } else {
                    block();
                }
            }
        });
    }
}