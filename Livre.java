public classe Livre{
    private String titre;
    private String auteur;
    private String isbn;
    private boolean disponible;

    public Livre(String titre,string auteur, String isbn){

    
    this.titre = titre;
    this.auteur = auteur;
    this.isbn = isbn;
    this.disponible = true //par defaut un livre est disponible
    }

    // Getters
    public String getTitre(){
        return titre;
    }

    public String getAuteur(){
        return auteur;
    }

    public String getIsbn(){
        return isbn;
    }

    public boolean isDisponible(){
        return disponible;
    }
    public void setDisponible(boolean disponible){
        this.disponible =disponible;
    }

public void emprunter(){
    if(disponible){
        disponible = false;
        System.out.println(x:"Le livre a été emprunté");
    }
    else{
        System.out.println(x:"Le livre n'est pas disponible");
    }
}

    //Annotation
    @Override

    public String tostring(){
        return "Livre{"+
                "titre='" + titre +"', auteur='"+ auteur +"', isbn='" isbn +"'}";
    }
}