========================================
Fil rouge - Le monde des blocs
Unité YSINL5D2 : Aide à la décision et intelligence artificielle
Université de Caen Normandie - L3 Informatique
Année universitaire 2026-2027
Encadré par : M. Grégory Bonnet
========================================

MEMBRES DU GROUPE:
- TALAMALEK Nour El Houda - 22409404
- MOALI Amayas - 22412456

CONTENU DE L'ARCHIVE
--------------------
src/blocksworld/  -> package du fil rouge (le code principal)
src/cp/           -> solveurs CSP du cours
src/planning/     -> planificateurs du cours
src/datamining/   -> extraction de motifs et de règles
src/modelling/    -> variables et contraintes du cours
build.xml         -> script Ant pour compiler et exécuter
rapport_ia.pdf -> le rapport (à la racine)
README.txt        -> ce fichier

Remarque : les bibliothèques fournies (blocksworld.jar, bwgenerator.jar,
tests.jar) ne sont PAS incluses dans l'archive, conformément à l'énoncé.


COMPILATION ET EXÉCUTION
------------------------
Nous utilisons un script Ant (build.xml) pour faciliter la compilation
et l'exécution. Placez-vous à la racine de l'archive et tapez :

1. Compiler le projet :
   ant compile

2. Lancer l'interface graphique principale (nécessite un écran) :
   ant run

3. Lancer les démos en console (planification, CSP, fouille) :
   ant demo

4. Nettoyer les fichiers compilés (.class) :
   ant clean


CLASSES EXÉCUTABLES (point d'entrée de chaque partie)
-----------------------------------------------------
Toutes les classes ci-dessous ont une méthode main() et peuvent être
lancées avec : java -cp "build:lib/*" blocksworld.X

- blocksworld.ConstsDemo : démo des contraintes (exercice 5).
- blocksworld.PlanningDemo : démo de planification (exercice 8).
- blocksworld.CSPDemo : démo CSP (exercices 9 et 10).
- blocksworld.DMiningDemo : démo de fouille (exercice 12).
- blocksworld.Main : démo planification + simulation graphique.
- blocksworld.BWHome : interface graphique unifiée (bonus).


STRUCTURE DU PACKAGE blocksworld
--------------------------------
- BWVars          : variables on_b, fixed_b, free_p (partie 1)
- BWBoolVars      : variables booléennes (partie 4)
- BWConsts        : contraintes de base (exercice 2)
- RegularConsts   : contraintes de régularité (exercice 3)
- IncreasingConsts: contraintes de croissance (exercice 4)
- OnePileConsts   : contraintes "une seule pile" (exercice 5, optionnel)
- AlternatingConsts: contraintes d'alternance (exercice 5, optionnel)
- BWActs          : les 4 types d'actions (exercice 6)
- MisplacedBHeuristic : heuristique H1 (exercice 7)
- MisplacedSHeuristic : heuristique H2 (exercice 7)
- BWGui, BWHome, PlanUI, CSPUI, MiningUI : interface graphique
- ConstsDemo, PlanningDemo, CSPDemo, DMiningDemo, Main : classes exécutables


REMARQUES
---------
- L'archive a été nettoyée : pas de fichiers .class, pas de dossier build/.
- Les bibliothèques lib/*.jar sont celles fournies sur la page du cours et n'ont pas été modifiées.
============================================================