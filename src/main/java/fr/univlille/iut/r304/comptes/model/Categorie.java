package fr.univlille.iut.r304.comptes.model;

public enum Categorie {
    TRANSPORT,
    LOISIRS,
    HEBERGEMENT,
    RESTAURATION,
    AUTRES;

    public static String[] getCategories() {
        String[] categories = new String[values().length];
        for(int i = 0; i < values().length; i++) {
            categories[i] = values()[i].name();
        }
        return categories;
    }
}