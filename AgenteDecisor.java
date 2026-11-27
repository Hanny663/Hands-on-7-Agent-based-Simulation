package SMA;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.Behaviour;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;
import java.util.Scanner;

public class AgenteDecisor extends Agent {

    @Override
    protected void setup() {
        System.out.println("-> [INICIO] " + getLocalName() + " (Interfaz / Decisor) iniciado.");
        addBehaviour(new DecisorCiclicoBehaviour());
    }

    private class DecisorCiclicoBehaviour extends Behaviour {
        private int estado = 0;
        private boolean finalizado = false;
        private String ultimoAgenteConsultado = "";
        private final Scanner scanner = new Scanner(System.in);

        @Override
        public void action() {
            switch (estado) {
                case 0:
                    try {
                        Thread.sleep(400);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    System.out.println("\n=======================================================");
                    System.out.println("  SISTEMA MULTIAGENTE - MENU DE CONSULTAS");
                    System.out.println("=======================================================");
                    System.out.println("Ejemplos (clave=valor separados por ;):");
                    System.out.println("  - SLR:         X=1,2,3,4,5; Y=2.1,3.9,6.2,8.0,10.1");
                    System.out.println("  - Hit-or-Miss: N=1000; limite=6.0; maximo=10.0");
                    System.out.println("  - Escribe 'salir' para terminar.");
                    System.out.print("\nIngresa los datos: ");

                    String entradaCruda = scanner.nextLine();

                    if (entradaCruda == null || entradaCruda.trim().equalsIgnoreCase("salir")) {
                        System.out.println("-> [FINALIZADO] Cerrando Agente Decisor.");
                        finalizado = true;
                        myAgent.doDelete();
                        return;
                    }

                    if (entradaCruda.trim().isEmpty()) {
                        System.out.println("-> [AVISO] Entrada vacia, intenta de nuevo.");
                        return;
                    }

                    AnalizadorEntrada analizador = new AnalizadorEntrada(entradaCruda);
                    String agenteDestino = inferirAgenteEspecialista(analizador);

                    if (agenteDestino == null) {
                        System.out.println("-> [ERROR] Formato no reconocido. Verifica las claves (X, Y o N).");
                        return;
                    }

                    ultimoAgenteConsultado = agenteDestino;

                    System.out.println("\n-------------------------------------------------------");
                    System.out.println("  [DECISOR] Estructura analizada sin calcular.");
                    System.out.println("  [DECISOR] Delegando tarea a -> " + agenteDestino);
                    System.out.println("-------------------------------------------------------");

                    ACLMessage req = new ACLMessage(ACLMessage.REQUEST);
                    req.addReceiver(new AID(agenteDestino, AID.ISLOCALNAME));
                    req.setContent(entradaCruda);
                    myAgent.send(req);

                    estado = 1;
                    break;

                case 1:
                    MessageTemplate mt = MessageTemplate.MatchPerformative(ACLMessage.INFORM);
                    ACLMessage respuesta = myAgent.receive(mt);

                    if (respuesta != null) {
                        System.out.println("\n*******************************************************");
                        System.out.println("  RESULTADO FINAL (Enviado por: " + respuesta.getSender().getLocalName() + ")");
                        System.out.println("*******************************************************");
                        if (ultimoAgenteConsultado.equals("estocastico")) {
                            System.out.println("Probabilidad de falla SLA: " + respuesta.getContent() + "%");
                        } else {
                            System.out.println(respuesta.getContent());
                        }
                        System.out.println("*******************************************************\n");

                        estado = 0;
                    } else {
                        block();
                    }
                    break;
            }
        }

        private String inferirAgenteEspecialista(AnalizadorEntrada datos) {
            boolean tieneY = datos.contieneClave("y");
            boolean tieneX = datos.contieneClave("x");
            boolean tieneN = datos.contieneClave("n");

            if (tieneX && tieneY) {
                return "predictivo";
            }
            if (tieneN && !tieneY) {
                return "estocastico";
            }
            return null;
        }

        @Override
        public boolean done() {
            return finalizado;
        }
    }
}