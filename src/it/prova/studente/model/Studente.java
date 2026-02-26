package it.prova.studente.model;

public class Studente {
    private String name;
    private String cognome;
    private int eta;
    private float mediaScolastica;

    public Studente(String nome, String cognome, int eta, float media){
        this.name = nome;
        this.cognome = cognome;
        this.eta = eta;
        this.mediaScolastica = media;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    public float getMediaScolastica() {
        return mediaScolastica;
    }

    public void setMediaScolastica(float mediaScolastica) {
        this.mediaScolastica = mediaScolastica;
    }

    /**
     * La funzione prende in input un array di Studenti. Se tutti gli studenti nell'array hanno età minore
     * dell'oggetto Studente considerato ritora true, altrimenti torna false.
     * @param corso array di Studente
     * @return boolean
     */
    public boolean sonoTuttiPiuGiovaniDiMe(Studente[] corso){
        for(Studente elemento: corso){
            if(this.getEta() < elemento.getEta() ){
                return false;
            }
        }
        return true;
    }

    /**
     * La funzione prende in input un array di Studenti e li confronta con l'oggetto studente. Se almeno uno
     * ha una media superiore ritorna true altrimenti false
     * @param corso array di Studente
     * @return boolean
     */
    public boolean almenoUnoHaLaMediaMiglioreDellaMia(Studente[] corso){
        for(Studente elemento: corso){
            if(this.getMediaScolastica() < elemento.getMediaScolastica()){
                return true;
            }
        }
        return false;
    }


    /**
     * La funzione prende in input un array di Studenti e verifica quanti di questi hanno lo stesso
     * nome e lo stesso cognome. Alla fine restituisce il numero di omonimi trovati.
     * @param corso array di Studente
     * @return int
     */
    public int quantiSonoOmonimi(Studente[] corso){
        int contatore = 0;
        for(Studente elemento: corso){
            if (this.getName().equals(elemento.getName()) && this.getCognome().equals(elemento.getCognome())){
                contatore++;
            }
        }
        return contatore;
    }


    /**
     * La funzione prende in input un array di Studenti e conta quanti hanno una media uguale o superiore
     * alla sufficienza. Ritorna il numero di Studenti con media superiore al 6.
     * @param corso array di Studente
     * @return int
     */
    public static int quantiMediaSopraSufficienza(Studente[] corso){
        int contatore = 0;
        for(Studente elemento: corso){
            if(elemento.getMediaScolastica() >= 6){
                contatore += 1;
            }
        }
        return contatore;
    }
}
