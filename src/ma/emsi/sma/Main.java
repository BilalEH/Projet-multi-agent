package ma.emsi.sma;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. Get the JADE Runtime instance
            Runtime runtime = Runtime.instance();

            // 2. Create the Main Container Profile (This launches the JADE GUI / RMA)
            Profile profileMain = new ProfileImpl();
            profileMain.setParameter(Profile.GUI, "true");
            AgentContainer mainContainer = runtime.createMainContainer(profileMain);
            mainContainer.start();

            // 3. Create a specific container for our University System agents
            Profile profileAgents = new ProfileImpl();
            profileAgents.setParameter(Profile.MAIN_HOST, "localhost");
            profileAgents.setParameter(Profile.CONTAINER_NAME, "Reservation-Container");
            AgentContainer agentContainer = runtime.createAgentContainer(profileAgents);

            // 4. Create and deploy the agents
            System.out.println("Starting the SMA...");

            // --- ALL LISTENERS DEPLOYED FIRST ---

            // Deploy PlanningAgent
            AgentController planningAgent = agentContainer.createNewAgent(
                    "PlanningAgent",
                    "ma.emsi.sma.PlanningAgent",
                    new Object[]{}
            );
            planningAgent.start();

            // Deploy PrioriteAgent
            AgentController prioriteAgent = agentContainer.createNewAgent(
                    "PrioriteAgent",
                    "ma.emsi.sma.PrioriteAgent",
                    new Object[]{}
            );
            prioriteAgent.start();

            // Deploy OptimisationAgent
            AgentController optiAgent = agentContainer.createNewAgent(
                    "OptimisationAgent",
                    "ma.emsi.sma.OptimisationAgent",
                    new Object[]{}
            );
            optiAgent.start();

            // Deploy NotificationAgent
            AgentController notifAgent = agentContainer.createNewAgent(
                    "NotificationAgent",
                    "ma.emsi.sma.NotificationAgent",
                    new Object[]{}
            );
            notifAgent.start();

            // --- SENDER DEPLOYED LAST ---

            // Deploy ProfAgent LAST (Sender)
            AgentController profAgent = agentContainer.createNewAgent(
                    "Professeur1",
                    "ma.emsi.sma.ProfAgent",
                    new Object[]{}
            );
            profAgent.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}