# Desktop-Major-Division-Classifier

Lists academic majors and maps a selected enum to its division.

This is a revision exercise. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Lists academic majors and maps a selected enum to its division.

## Stack and structure

Java SE; Java SE / Swing. Build system: Maven. Verified with JDK 21.0.1. Original configured Java level: ['1.8']. The compiler source/target setting is repaired to Java 17 for its switch expressions.

`src/` contains application source where present; Maven projects use `src/main/java` and `src/test/java`. `nbproject/` and `build.xml` preserve portable NetBeans Ant build definitions.

## Prerequisites and commands

Use JDK 21 and Maven 3.8+. Run from this repository root.

```text
mvn test package
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "target/classes;lib/*" com.mycompany.classactivity4_2darr.ClassActivity4_2DArr
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `com.mycompany.classactivity4_2darr.ClassActivity4_2DArr`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

## Verification

Build passed. Interactive application flow was not exercised. 

Repairs:

- Match language level to existing switch expressions

## Known limitations

- Arrow switch requires newer Java than declared 8; first switch mislabels science and humanities as business.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
