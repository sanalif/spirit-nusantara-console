# Spirit nusantara console

Educational Java console exploration game with in-memory sign-up/login, a five-by-five map and local versus corporate support scores.

## Origin and attribution

Local documentation draft for `sanalif/105223004_THT8PBO`. The original repository name and existing source authorship are retained. This repository is preserved as an educational Java/PBO assignment, not presented as a production system. The identifier in the original repository name is retained for traceability; no new authorship claim is made.

## Features

- Register then login flow
- W/A/S/D bounded map movement and Q exit
- One-time tile events with visited tracking
- Local and corporate support clamped to valid bounds

## Technology and requirements

- JDK with javac and java; exact version not declared
- Java Standard Library only; no third-party imports found

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations and compile obstacles

Passwords are plain strings stored only in memory. Use throwaway credentials, never real passwords. register() returns false even on success to keep the login loop active; this mixes registration outcome with login state. Invalid or blocked moves still trigger the current tile action.

## Source guide

- `AuthSystem.java`
- `Main.java`
- `Map.java`
- `Player.java`

## Inspection evidence

- `Main.java:4`
- `AuthSystem.java:8`
- `AuthSystem.java:19`
- `Map.java:64`
- `Player.java:12`

## Scope and licensing

Only the downloaded default branch (`main`) was inspected, not repository history. No source or remote GitHub changes were made. No license file was found in the collected snapshot; this draft does not select a license or grant reuse rights. Runtime remains untested.
## Repository identity

Current repository: `sanalif/spirit-nusantara-console`. Original repository identifier: `105223004_THT8PBO`. The original coursework context and contribution history are retained.
