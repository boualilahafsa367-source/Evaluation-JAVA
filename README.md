# Évaluation Java : Gestion d'une agence de location de véhicules

## 1. Introduction

Cette évaluation consiste à développer une application Java permettant de gérer les locations de véhicules au sein d'une agence proposant des voitures et des motos.

L'objectif principal est de mettre en pratique les notions fondamentales de la programmation orientée objet (POO), notamment les classes abstraites, l'héritage, le polymorphisme, l'encapsulation et les associations entre classes.

L'application permet de créer des clients, de définir différents types de véhicules, d'effectuer des locations pour une durée déterminée et de calculer automatiquement le montant de chaque location selon les caractéristiques du véhicule.

Le projet est réalisé en Java, en respectant le diagramme de classes UML fourni dans l'énoncé.


### Description des fichiers

**Vehicule.java**

Cette classe abstraite représente le modèle général d'un véhicule. Elle contient les attributs communs aux voitures et aux motos : l'immatriculation, la marque et le tarif journalier.

Elle définit également le constructeur, la méthode `getTarifJournalier()`, la méthode abstraite `calculerCout()` et la méthode `afficherDetails()`.

**Voiture.java**

Cette classe hérite de `Vehicule`. Elle ajoute l'attribut `nbPlaces` et redéfinit la méthode `calculerCout()`.

Le calcul dépend du nombre de places : les voitures de cinq places ou moins appliquent le tarif normal, tandis que les voitures de plus de cinq places appliquent un supplément de 50 DH par jour.

**Moto.java**

Cette classe hérite également de `Vehicule`. Elle ajoute l'attribut `cylindree` et redéfinit la méthode `calculerCout()`.

Une réduction de 10 % est appliquée lorsque la durée de location est supérieure ou égale à cinq jours.

**Client.java**

Cette classe représente un client de l'agence. Elle contient trois attributs privés : `id`, `nom` et `prenom`.

Son constructeur initialise les informations du client et la méthode `toString()` permet d'afficher ses informations sous forme de texte.

**Location.java**

Cette classe représente une location effectuée par un client.

Elle contient la durée de location ainsi que deux références vers les objets `Client` et `Vehicule`.

Elle définit deux méthodes principales :

- `calculerMontant()` : calcule le coût de la location en utilisant la méthode `calculerCout()` du véhicule concerné.
- `afficherRecapitulatif()` : affiche les informations du client, du véhicule, la durée et le montant de la location.

**Main.java**

Cette classe contient la méthode principale `main()`. Elle permet de tester l'ensemble de l'application.

Elle réalise la création des clients et des véhicules, leur stockage dans des tableaux, la création des locations, l'affichage des récapitulatifs et le calcul du montant total.


## 7. Résultats obtenus
<img width="1182" height="841" alt="image" src="https://github.com/user-attachments/assets/d6cd2209-b07d-4a14-a12e-ae0d0921fe43" />

<img width="997" height="808" alt="image" src="https://github.com/user-attachments/assets/56312030-54d7-446e-b4b5-5907500b0277" />
L'exécution du programme permet d'afficher les informations des trois véhicules, puis les récapitulatifs des trois locations.

Premièrement : affichage des véhicules

Le programme parcourt le tableau Vehicule[] et affiche les informations de chaque véhicule. Cette opération permet de vérifier la création des objets Voiture et Moto, ainsi que le fonctionnement de la méthode afficherDetails() héritée de la classe Vehicule.

Deuxièmement : affichage des locations

Le programme parcourt le tableau Location[]. Pour chaque location, la méthode afficherRecapitulatif() affiche les informations du client, celles du véhicule associé, la durée de location et le montant à payer.

Troisièmement : calcul du montant total

À chaque passage dans la boucle, le montant de la location est calculé avec calculerMontant() puis ajouté à la variable montantTotal.

Le programme termine en affichant le montant total de l'ensemble des locations.

Cette exécution permet de vérifier le fonctionnement des différentes classes, les associations entre les objets, le polymorphisme et les règles de calcul définies dans l'application.
