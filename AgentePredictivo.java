package SMA;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;

public class AgentePredictivo extends Agent {

    @Override
    protected void setup() {
        System.out.println("-> [ACTIVO] " + getLocalName() + " (Analisis Predictivo - SLR) listo.");

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                MessageTemplate mt = MessageTemplate.MatchPerformative(ACLMessage.REQUEST);
                ACLMessage msg = myAgent.receive(mt);

                if (msg != null) {
                    System.out.println("-> [" + getLocalName() + "] Datos recibidos. Calculando regresion lineal simple...");
                    AnalizadorEntrada datos = new AnalizadorEntrada(msg.getContent());
                    String resultado = MotorPredictivo.procesar(datos);

                    ACLMessage reply = msg.createReply();
                    reply.setPerformative(ACLMessage.INFORM);
                    reply.setContent(resultado);
                    send(reply);
                } else {
                    block();
                }
            }
        });
    }
}