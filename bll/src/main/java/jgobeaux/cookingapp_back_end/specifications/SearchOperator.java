package jgobeaux.cookingapp_back_end.specifications;

public enum SearchOperator {
    EQ,        // Égal à
    NE,        // Pas égal à
    GT,        // Greater Than (>)
    GTE,       // Greater Than or Equal (>=)
    LT,        // Less Than (<)
    LTE,       // Less Than or Equal (<=)
    START,     // Commence par
    END,       // Finit par
    CONTAINS,  // Contient
    IN,        // Dans une liste
    NIN        // Pas dans une liste
}
