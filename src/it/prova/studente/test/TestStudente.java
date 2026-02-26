package it.prova.studente.test;

import it.prova.studente.model.Studente;

import java.util.Random;

public class TestStudente {

    public static void main(String[] args) {

        String[] nomi = {"Alex", "Mario", "Pietro", " Tommaso", "Giulia", "Eleonora", "Franco", "Lorenzo", "Francesca"};
        String[] cognomi = {"Rossi", "Verdi", "Bianchi", "Neri", "Azzurri", "Viole", "Arancioni", "Grigi"};

        // Test 1 - sonoTuttiPiuGiovaniDiMe
        System.out.println("Inizio Test 1: ");
        Studente[] corso1 =new Studente[20];
        System.out.print("[");
        for(int i = 0; i < 20; i++){
            Random r = new Random();
            int nome =r.nextInt(nomi.length);
            int cognome = r.nextInt(cognomi.length);
            int eta = r.nextInt(5, 30);
            float media = r.nextFloat(1, 10);
            Studente s = new Studente(nomi[nome], cognomi[cognome], eta, media);
            corso1[i] = s;
            System.out.print("(\"" + nomi[nome] + "\"; " + cognomi[cognome] + "; " + eta + "; " + String.format("%1$, .2f", media ) + ")");
        }
        System.out.print("]");
        System.out.println();
        Studente s1 = new Studente("Alex", "Tesoro", 29, 8.2f);
        System.out.println(s1.sonoTuttiPiuGiovaniDiMe(corso1));
        System.out.println();

        // fine test 1

        // Test 2 - almenoUnoHaLaMediaMiglioreDellaMia
        System.out.println("Inizio Test 2:");
        Studente[] corso2 =new Studente[20];
        System.out.print("[");
        for(int i = 0; i < 20; i++){
            Random r = new Random();
            int nome =r.nextInt(nomi.length);
            int cognome = r.nextInt(cognomi.length);
            int eta = r.nextInt(5, 30);
            float media = r.nextFloat(1, 10);
            Studente s = new Studente(nomi[nome], cognomi[cognome], eta, media);
            corso2[i] = s;
            System.out.print("(\"" + nomi[nome] + "\"; " + cognomi[cognome] + "; " + eta + "; " + String.format("%1$, .2f", media ) + ")");
        }
        System.out.print("]");
        System.out.println();
        Studente s2 = new Studente("Pietro", "Romano", 27, 7.3f);
        System.out.println(s2.almenoUnoHaLaMediaMiglioreDellaMia(corso2));
        System.out.println();
        // fine test 2

        // Test 3 - quantiSonoOmonimi
        System.out.println("Inizio Test 3:");
        Studente[] corso3 = new Studente[30];
        System.out.print("[");
        for(int i = 0; i < 30; i++){
            Random r = new Random();
            int nome =r.nextInt(nomi.length);
            int cognome = r.nextInt(cognomi.length);
            int eta = r.nextInt(5, 30);
            float media = r.nextFloat(1, 10);
            Studente s = new Studente(nomi[nome], cognomi[cognome], eta, media);
            corso3[i] = s;
            System.out.print("(\"" + nomi[nome] + "\"; " + cognomi[cognome] + "; " + eta + "; " + String.format("%1$, .2f", media ) + ")");
        }
        System.out.print("]");
        System.out.println();
        Studente s3 = new Studente("Mario", "Bianchi", 22, 6.5f);
        System.out.println(s3.quantiSonoOmonimi(corso3));
        System.out.println();
        // fine test 3

        // Test 4 - quantiMediaSopraSufficienza
        System.out.println("Inizio Test 4:");
        Studente[] corso4 = new Studente[30];
        System.out.print("[");
        for(int i = 0; i < 30; i++){
            Random r = new Random();
            int nome =r.nextInt(nomi.length);
            int cognome = r.nextInt(cognomi.length);
            int eta = r.nextInt(5, 30);
            float media = r.nextFloat(1, 10);
            Studente s = new Studente(nomi[nome], cognomi[cognome], eta, media);
            corso4[i] = s;
            System.out.print("(\"" + nomi[nome] + "\"; " + cognomi[cognome] + "; " + eta + "; " + String.format("%1$, .2f", media ) + ")");
        }
        System.out.print("]");
        System.out.println();
        System.out.println(Studente.quantiMediaSopraSufficienza(corso4));
        System.out.println();
        // fine Test 4
    }
}
