## <a name="commit"></a> Format des Messages de Commit

*Cette spécification est inspirée du [format de messages de commit de AngularJS](https://docs.google.com/document/d/1QrDFcIiPjSLDn3EL15IJygNPiHORgU1_OOAqWjiDU5Y/edit#heading=h.uyo6cb12dt6w).*

Les messages de commit sont fait d'une manière précise.

Chaque messages de commit consiste en un **header**, un **body**, et un **footer**.


```
<header>
<LIGNE BLANCHE>
<body>
<LIGNE BLANCHE>
<footer>
```

Le `header` est obligatoire et doit être conforme au format des [Header des Messages de Commit](#commit-header).

Le `body` est obligatoire et doit être conforme au format des [Body des Messages de Commit](#commit-body).

Le `footer` est optionnel et doit être conforme au format des [Footer des Messages de Commit](#commit-footer).



### <a name="commit-header"></a>Header des Messages de Commit

```
<type>(<scope>): <short summary>
  │       │             │
  │       │             └─⫸ Court, au présent et à l'impératif.
  │       │
  │       └─⫸ Portée : Nom du package ou du ficher qui est affecté.
  │
  └─⫸  Type du Commit : docs|feat|fix|perf|refactor|style|test
```

#### Type

Doit être l'un des suivants :

* **docs**: Documentation
* **feat**: Ajout d'une fonctionnalité
* **fix**: Correction de bogue
* **perf**: Amélioration des performences
* **refactor**: Changement du code qui ne change rien au fonctionnement
* **style**: Changement du style du code
* **test**: Modification des tests

### <a name="commit-body"></a>Body des Messages de Commit

Comme dans le sommaire, utiliser l'impératif et le présent.

Expliquer les motivations pour le changement dans le body du message de commit.

Le message de commit doit expliquer _pourquoi_ on fait un changement.





### <a name="commit-footer"></a>Footer des Messages de Commit


Le footer peut faire référence aux litiges (Gitlab issues) que ce commit résout ou fait référence.

Par exemple :

```
Close #<numéro du litige(issue number)>
```