package mementoeditor;

import java.util.Scanner;

public class MementoEditor {

    public static void main(String[] args) {

        TextEditor editor = new TextEditor();
        History history = new History();
        Scanner scanner = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("        EDITOR DE TEXTO - PATRON MEMENTO      ");
        System.out.println("==============================================");

        boolean ejecutando = true;

        while (ejecutando) {
            System.out.println("\n----------------------------------------------");
            System.out.println("                   MENU PRINCIPAL             ");
            System.out.println("----------------------------------------------");
            System.out.println("  1. Escribir / modificar texto");
            System.out.println("  2. Guardar estado");
            System.out.println("  3. Deshacer ultimo cambio guardado");
            System.out.println("  4. Ver texto actual");
            System.out.println("  5. Salir");
            System.out.println("----------------------------------------------");
            System.out.print("  Seleccione una opcion: ");

            String opcionStr = scanner.nextLine().trim();

            switch (opcionStr) {
                case "1":
                    opcionEscribir(editor, scanner);
                    break;

                case "2":
                    opcionGuardar(editor, history);
                    break;

                case "3":
                    opcionDeshacer(editor, history);
                    break;

                case "4":
                    opcionVerTexto(editor, history);
                    break;

                case "5":
                    System.out.println("\n  Hasta luego! Cerrando el editor...");
                    ejecutando = false;
                    break;

                default:
                    System.out.println("\n  Opcion no valida. Ingrese un numero del 1 al 5.");
            }
        }

        scanner.close();
    }

    private static void opcionEscribir(TextEditor editor, Scanner scanner) {
        System.out.println("\n  ESCRIBIR / MODIFICAR TEXTO");
        System.out.println("  Texto actual: \"" + editor.getContent() + "\"");
        System.out.println("\n  Que desea hacer?");
        System.out.println("  a) Reemplazar todo el texto");
        System.out.println("  b) Agregar texto al final");
        System.out.print("  Seleccione (a/b): ");

        String subOpcion = scanner.nextLine().trim().toLowerCase();

        if (subOpcion.equals("a")) {
            System.out.print("  Ingrese el nuevo texto: ");
            String nuevoTexto = scanner.nextLine();
            editor.setContent(nuevoTexto);
            System.out.println("  Texto reemplazado.");
        } else if (subOpcion.equals("b")) {
            System.out.print("  Ingrese el texto a agregar: ");
            String textoAdicional = scanner.nextLine();
            editor.appendContent(textoAdicional);
            System.out.println("  Texto agregado.");
        } else {
            System.out.println("  Opcion no reconocida. Volviendo al menu principal.");
        }
    }

    private static void opcionGuardar(TextEditor editor, History history) {
        System.out.println("\n  GUARDAR ESTADO");
        TextMemento memento = editor.save();
        history.save(memento);
        System.out.println("  Estado guardado: \"" + editor.getContent() + "\"");
    }

    private static void opcionDeshacer(TextEditor editor, History history) {
        System.out.println("\n  DESHACER ULTIMO CAMBIO");

        if (!history.hasHistory()) {
            System.out.println("  No hay estados guardados para deshacer.");
            return;
        }

        String textoAntes = editor.getContent();
        TextMemento memento = history.undo();
        editor.restore(memento);
        System.out.println("  Estado restaurado.");
        System.out.println("  Antes : \"" + textoAntes + "\"");
        System.out.println("  Ahora : \"" + editor.getContent() + "\"");
    }

    private static void opcionVerTexto(TextEditor editor, History history) {
        System.out.println("\n  TEXTO ACTUAL");
        if (editor.getContent().isEmpty()) {
            System.out.println("  (El editor esta vacio)");
        } else {
            System.out.println("  \"" + editor.getContent() + "\"");
        }
        System.out.println("  Checkpoints guardados: " + history.size());
    }
}