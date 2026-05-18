package ma.emsi.sma;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.WakerBehaviour;
import jade.lang.acl.ACLMessage;

public class ProfAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("Hello! ProfAgent " + getLocalName() + " is ready. Waiting 40 seconds to allow Sniffer setup...");

        // 1. Wait 15 seconds before sending the message
        addBehaviour(new WakerBehaviour(this, 40000) {
            @Override
            protected void onWake() {
                String demande = "Demande de salle: TP informatique, 10h, 35 étudiants";
                ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                msg.addReceiver(new AID("PlanningAgent", AID.ISLOCALNAME));
                msg.setContent(demande);
                send(msg);
                System.out.println("<- " + getLocalName() + " sent request: " + demande);
            }
        });

        // 2. Listen for the final confirmation (keep your existing code here)
        addBehaviour(new CyclicBehaviour(this) {
            @Override
            public void action() {
                ACLMessage reply = receive();
                if (reply != null) {
                    System.out.println("-> " + getLocalName() + " received final notification: [ " + reply.getContent() + " ]");
                } else {
                    block();
                }
            }
        });
    }
}