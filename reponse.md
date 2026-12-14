Etape 1
3. Failure ou Error ?
    error 
    C'est une Error et non une Failure car la zone 9 n'existe pas, donc le code ne retourne pas une mauvaise valeur mais lève une exception, c'est donc le test qui a tort.
4. Le test qui m'a évité de livrer un nouveau défaut est celui d'un étudiant de 60 ans en zone 2. Il permet de vérifier que la réduction senior est bien appliquée et qu'elle n'est pas remplacée par la réduction étudiante lorsque les deux conditions sont réunies.

Etape 2
1. maven ne signal  aucun erreur il dit BUILD SUCCESS.
Avec age < 5, un enfant de 5 ans paie, donc y != 0, on rentre dans le if, on vérifie.Avec age <= 5, un enfant de 5 ans devient gratuit, donc y = 0, on ne rentre plus dans le if, on ne vérifie plus rien.Le test reste vert alors que le code est faux. Il ne protège rien.

2. Les 3 défauts sur ce test
    -Nom illisible : test2 ne dit pas ce qu'il teste.
    -2 tests en 1 : il mélange un senior en zone 3 et un  enfant de 5 ans en zone 1. Si ça casse, on ne sait pas lequel.
    -Le if (y != 0) cache l'échec : si y = 0, les assertions ne s'exécutent jamais et le test passe à tort. C'est le plus grave.


Etape 3 
Tableau de la chasse aux sabotages
N°	|Sabotage effectué	                            |Test devenu rouge
1	|le prix de la zone 1 passe de 200 à 250	    |prixCalcule()[2]
2	|le prix de la zone 2 passe de 400 à 450	    |prixCalcule()[4], [5],[6], [7], [8]
3	|age < 5 devient age < 4	                    |prixCalcule()[3]
5	|age >= 60 devient age > 60	                    |prixCalcule()[7]
6	|age >= 60 devient age >= 59	                |prixCalcule()[8]
7	|la réduction étudiante passe de 25 à 20	    |prixCalcule()[5]
8	|les blocs étudiant et senior sont échangés	    |prixCalcule()[7]
9	|age < 0 devient age <= 0	                    |prixCalcule() (cas de l'âge 0)
10	|le contrôle de l’âge négatif est supprimé	    |ageNegatifEstRefuseAvecSonMessageExact
11	|on ajoute case 4 -> 800;                       |zoneInconnueEstRefusee
12	|dans Conversion, 655.957 devient 655.0	        |francs655957DonneMilleEuros et milleFrancsDonneEnviron1Euro52




 BONUS

1. Le voisin gênant

    -Pourquoi le test a-t-il échoué ?
        Les deux tests utilisent la même liste static. Les valeurs ajoutées par le premier test restent dans la liste et sont donc visibles par le deuxième test. La liste contient alors deux éléments au lieu d'un seul.

    Correction :
        J'ai utilisé l'annotation @BeforeEach pour vider la liste avant chaque test :
        @BeforeEach
        void nettoyerListe() {
            prix.clear();
        }
        Après cette correction, les deux tests passent correctement.

 2. Le troisième sabotage

    Modification effectuée :
        J'ai remplacé :
        if (etudiant) {
            reduction = 25;
        }


        par :
        if (etudiant && age == 20) {
            reduction = 25;
        }


    Résultat obtenu :
Les 19 tests passent avec Failures: 0 et BUILD SUCCESS.

Est-ce un défaut ou le code se comporte-t-il pareil ?

C'est un défaut. La réduction étudiante est désormais accordée uniquement aux étudiants âgés de 20 ans. Les étudiants d'autres âges ne bénéficient plus de cette réduction.

Les tests ne détectent pas ce défaut parce qu'aucun test ne vérifie ce cas particulier.
