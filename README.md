# SOS Intervention

## Présentation du projet

SOS Intervention est une application mobile Android native qui permet aux utilisateurs de trouver rapidement des professionnels spécialisés dans les services d'intervention à domicile.

L'application facilite la recherche d'experts selon leur spécialité, leur disponibilité et leur tarif horaire.

Mini-projet (DS 2) - Développement Mobile - 3ème BI - FSEGT - 2026-2027

## Équipe

| Membre | Branche Git | Partie réalisée |
|---|---|---|
| Kenza Wahabi |kenza| Modèle de données, annuaire (MainActivity), adaptateur, filtre |
| Takwa BenSalem | takwa | Fiche d'intervention (DetailActivity), Intents implicites |


## Objectifs

Faciliter la recherche de professionnels à domicile.

Afficher les informations détaillées des experts.

Permettre de filtrer les experts disponibles.

Faciliter la prise de contact avec les professionnels.

Localiser les experts et demander un devis.

## Fonctionnalités

### Écran 1 : l'annuaire (MainActivity)
- Liste de 12 experts chargée en mémoire dans une `ArrayList<Expert>`.
- Case à cocher **« Afficher uniquement les disponibles »** : la liste est mise à jour avec `notifyDataSetChanged()` sur le **même** `ExpertAdapter`, sans nouvelle instance.
- Chaque ligne affiche : l'icône de la spécialité, le nom en gras, la spécialité, le tarif (ex. `45 DT/h`) et une pastille verte (disponible) ou rouge (indisponible).
- Règle d'affichage conditionnel dans `getView()` : si l'expert est **indisponible ET** son tarif est **strictement supérieur à 50 DT**, la ligne passe en gris clair et le tarif s'affiche en rouge barré.
- Un clic sur une ligne ouvre `DetailActivity` avec un Intent explicite, en transmettant toutes les informations de l'expert et sa position dans la liste affichée.

### Écran 2 : la fiche d'intervention (DetailActivity)
- Profil complet de l'expert avec son rang (ex. « Intervenant n°4 sur 12 »).
- Trois actions rapides par Intents implicites :
  - **Appeler** : composeur téléphonique pré-rempli (`ACTION_DIAL`).
  - **Localiser** : application de cartographie sur les coordonnées GPS de l'expert (`geo:`).
  - **Demander un devis** : application de messagerie avec destinataire, objet et corps pré-remplis (`ACTION_SENDTO`), le message se terminant par la signature (nom et prénom complets).
- Avant chaque `startActivity()` implicite, vérification avec `intent.resolveActivity(getPackageManager())`. Si aucune application compatible n'existe, un `Toast` informe l'utilisateur.

## Technologies

- Java
- Android SDK, ListView et ArrayAdapter
- Intents explicites et implicites
- Git et GitHub (une branche par membre)
