import java.util.Scanner;

public class Main {

    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);
int punkte = 0;

        System.out.println ( "Willkommen beim Quiz. ");
        System.out.println("Was ist dein Name?");
        String name = sc.next();
        System.out.println("Hallo, "+name+"!");
        System.out.println("Beantworten Sie bitte die Fragen! Es geht los...\nBereit? (Ja/Nein)");
        String scanned1 = sc.next();
        if(scanned1.equals ("Ja")||scanned1.equals("ja")) System.out.println("Sehr gut, dann los!😎..\n");
        else System.out.println("Wir fangen trotzdem an ! 😉\n");


        System.out.println("Erste Frage : Welcher Planet ist der Sonne am nächsten?\nA) Mars\nB) Jupiter\nC) Merkur\nD) Venus");
        String scanned = sc.next();
        if(scanned.equals ("Merkur") || scanned.equals("C")||scanned.equals("C")||scanned.equals("c")) {
            punkte++;
            System.out.println("Gut gemacht, die Antwort " + scanned + " ist richtig!🥰\n");
        }
        else {
            System.out.println("Leider falsch, die richtige Antwort lautet: C) Merkur. 😟\n");
        }
        System.out.println("Nächste Frage....");
        System.out.println("Welches Land hat die größte Fläche der Welt?");
        System.out.println("A) Kanada") ;
        System.out.println("B) China");
        System.out.println("C) USA");
        System.out.println("D) Russland");
        String scanned3 = sc.next();
        if(scanned3.equals ("Russland") || scanned3.equals("russland")||scanned3.equals("d")||scanned3.equals("D")){punkte++;System.out.println("Volltreffer!, die Antwort " + scanned+ " ist korrekt!🥰 Du hast jetzt " +punkte+ " Punkte. Jetzt wird es schwieriger...\n");
        }
        else {
            System.out.println("Leider falsch, die richtige Antwort wäre D) Russland gewesen .. Probiere es \nbei der nächsten Frage erneut! Du hast jetzt " + punkte + " Punkte.\n");
        }
        System.out.println("Welches Element hat das chemische Symbol „O“?");
        System.out.println("A) Gold");
        System.out.println("B) Sauerstoff");
        System.out.println("C) Osmium");
        System.out.println("D) Wasserstoff");
String scannedd = sc.next();
if(scannedd.equals ("D")||scannedd.equals("d")||scannedd.equals("D)")||scannedd.equals("Wasserstoff")||scannedd.equals("wasserstoff")) {
    punkte++;
    System.out.println("Sehr schön, das ist richtig! Du hast jetzt " + punkte + " Punkte. \n");
}
else {
    System.out.println("Das war leider verkehrt, es wäre D) Wasserstoff gewesen....Du hast jetzt " + punkte + " Punkte.\n");
}
System.out.println( "\nLetzte Frage...");
        System.out.println("In welchem Jahr begann der Zweite Weltkrieg?");
        System.out.println("A) 1914");
        System.out.println("B) 1933");
        System.out.println("C) 1939");
        System.out.println("D) 1945");
        String sca = sc.next();
                if(sca.equals ("C")||sca.equals("c")||sca.equals("1939")) {
                    punkte++;
                    System.out.println("Wunderbar! Du kennst dich aus. Die wahre Antwort war tatsächlich " + sca + ".\n Damit erhältst du "+punkte+" von 4 möglichen Punkten!");
                }
                else {
                    System.out.println("Leider falsch.....Kopf hoch😊 Du hast " + punkte + " von 4 möglichen Punkten.");
                }
                if (punkte==4) {
                    System.out.println("Stark!🎉 4/4!");
                }
                    if(punkte==3 ){
                        System.out.println("Nicht schlecht! " + punkte + "/4 :-D");
                    }
                    else System.out.println("😢Da geht noch mehr... "+punkte+"/4.\nNun.....");
        System.out.println(" "
        );
        System.out.println("Das war mein Quiz");
        System.out.println("Hat es dir gefallen? Ja/Nein");
        String gefallen = sc.next();
                if(gefallen.equals ("Ja")||gefallen.equals ("ja")) System.out.println("Freut mich "+ name+ ". Bis zum nächsten Mal.\nDanke fürs Quizzen :)!");
else System.out.println("Das tut mir leid, "+name+" ich werde versuchen, dass es dir beim nächsten Mal \nbesser gefällt.- Vielen Dank");

        System.out.println(" ");


    }
}



