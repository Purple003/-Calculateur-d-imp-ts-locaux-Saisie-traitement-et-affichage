# Calculateur d'impôts locaux

Application Android réalisée pour le cours **Programmation Mobile (Android avec Java)**.  
Elle calcule le montant total des impôts locaux à partir de la surface, du nombre de pièces et de la présence d'une piscine.

## Fonctionnalités
- Saisie de la surface (m²) et du nombre de pièces.
- Case à cocher pour indiquer la présence d'une piscine.
- Calcul et affichage :
  - Impôt de base = surface × 2
  - Supplément = pièces × 50 + 100 (si piscine)
  - Total = base + supplément

## Installation / Exécution
1. Ouvrir le projet dans **Android Studio**.
2. Build → **Rebuild Project**.
3. Lancer un émulateur ou brancher un appareil Android.
4. Cliquer sur **Run**.

## Exemple d'utilisation
- Surface : `200`  
- Nombre de pièces : `3`  
- Piscine : cochée  
Résultat affiché :
- Impôt de base : 400.00 DH
- impôt supplémentaire : 250.00 DH
- impôt Total :650.00 DH
## Démonstration
### Interface principale  
<img width="659" height="698" alt="Screenshot 2025-11-12 003924" src="https://github.com/user-attachments/assets/56c9014a-d07a-4619-a2f3-6e949d1a96f6" />

### Vidéo démonstrative  


https://github.com/user-attachments/assets/7089a39e-dd1f-4cea-9b9b-f7535cf6ddc9


---

## Fichiers importants
- `app/src/main/res/layout/activity_main.xml` — interface utilisateur
- `app/src/main/java/.../MainActivity.java` — logique Java

## Auteur
*Arroche Aya* — Novembre 2025

