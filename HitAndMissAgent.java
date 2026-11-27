package SMA;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class HitAndMissAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("Agente Hit and Miss iniciado");

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage mensaje = receive();

                if (mensaje != null) {
                    AnalizadorEntrada datos = new AnalizadorEntrada(mensaje.getContent());

                    HitAndMiss modelo = new HitAndMiss();
                    double resultado = modelo.calcular(datos);

                    ACLMessage respuesta = mensaje.createReply();
                    respuesta.setPerformative(ACLMessage.INFORM);
                    respuesta.setContent(String.valueOf(resultado));

                    send(respuesta);

                    System.out.println("Probabilidad de falla SLA: " + resultado + "%");
                } else {
                    block();
                }
            }
        });
    }
}