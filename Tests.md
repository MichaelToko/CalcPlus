# Plan de tests CalcPlus

## Calculatrice
| # | Action | Attendu | A14 | A17 |
|---|---|---|---|---|
| C1 | 125 × 4 ÷ 8 = | 62,5 | ? | ? |
| C2 | 12 + 3 × 4 = | 24 | ? | ? |
| C3 | 7,5 × 2 = | 15 | ? | ? |
| C4 | 5 − 3 = | 2 | ? | ? |
| C5 | 1 ÷ 0 = | Message « Division par zéro impossible », pas de plantage | ? | ? |
| C6 | 5 × = | « Saisie incomplète » | ? | ? |
| C7 | = sans rien saisir | Pas de plantage | ? | ? |
| C8 | 5 + puis × | L'opérateur est remplacé (5×) | ? | ? |
| C9 | 1 , 2 , 3 | La deuxième virgule est ignorée | ? | ? |
| C10 | ⌫ sur saisie vide | Rien ne se passe | ? | ? |
| C11 | Après un résultat, taper un chiffre | Nouveau calcul, ancien résultat effacé | ? | ? |
| C12 | AC après plusieurs calculs | Écran remis à 0, historique conservé | ? | ? |
| C13 | 1 ÷ 3 = | Résultat lisible, entièrement visible sur l'écran | ? | ? |
| C14 | 999999999 × 999999999 = | Résultat entièrement visible | ? | ? |
| C15 | − 5 + 5 = | `−` accepté en premier caractère, résultat 0 | ? | ? |
| C16 | − 5 × 3 = | -15 | ? | ? |
| C17 | + (ou ×) en premier caractère | Ignoré, la saisie reste vide | ? | ? |
| C18 | − puis + | Le `+` est ignoré, la saisie reste « − » | ? | ? |

## Convertisseur
| # | Action | Attendu | A14 | A17 |
|---|---|---|---|---|
| V1 | 100000 FCFA vers EUR | 152,45 | ? | ? |
| V2 | Même montant vers USD | 166,67 | ? | ? |
| V3 | ⇅ puis 1 (euro) | 656 FCFA | ? | ? |
| V4 | Champ vide | Un tiret, pas d'erreur | ? | ? |
| V5 | abc | « Montant invalide » | ? | ? |
| V6 | -5 | « Montant invalide » | ? | ? |
| V7 | 1,5 et 100 000 (avec espace) | Acceptés | ? | ? |
| V8 | 999999999999 | Résultat entièrement visible | ? | ? |

## Navigation et historique
| # | Action | Attendu | A14 | A17 |
|---|---|---|---|---|
| N1 | Saisie, changement d'onglet, retour | La saisie est conservée | ? | ? |
| N2 | Rotation de l'écran sur chaque écran | Rien n'est perdu | ? | ? |
| N3 | H puis bouton Retour | L'historique se ferme | ? | ? |
| N4 | Toucher une entrée | Résultat dans la saisie | ? | ? |
| N5 | Croix, puis « Tout effacer » | Suppression, puis message de liste vide | ? | ? |
| N6 | Deux calculs puis H | Le plus récent est en haut | ? | ? |

## Affichage
| # | Action | Attendu | A14 | A17 |
|---|---|---|---|---|
| A1 | Thème sombre du système | Les trois écrans sont lisibles | ? | ? |
| A2 | Taille de police maximale (Réglages → Affichage) | Rien n'est coupé ni illisible | ? | ? |
| A3 | Mode paysage | Non pris en charge en v1 : orientation verrouillée en portrait | ? | ? |