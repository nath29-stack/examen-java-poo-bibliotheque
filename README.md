# Gestion de Bibliotheque - Examen Java POO

## Structure
- `src/entity/Livre.java` : entite metier (attributs prives, getters/setters, toString)
- `src/service/LivreService.java` : logique metier (ajout, recherche des plus anciens, valeur totale), aucun System.out.println
- `src/view/MainView.java` : menu console, saisie clavier, affichage
- `src/Main.java` : point d'entree

## Compilation et execution
```
dir /s /b *.java > sources.txt
javac -d out @sources.txt
java -cp out Main
```