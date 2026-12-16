
# Battle Sector Document

1. Ontwikkelomgeving

Voor het ontwikkelen van Battle Sector heb ik Android Studio gebruikt. Dit is de officiële ontwikkelomgeving voor Android-app's.
Binnen Android Studio heb ik de code geschreven, de gebruikersinterface ontworpen en de applicatie getest met behulp van een Android-emulator.

2. Programmeertaal

Voor het ontwikkelen van Battle Sector heb ik Kotlin gebruikt. 
Kotlin is een programmeertaal die speciaal geschikt is voor Android-ontwikkeling. Voor het maken van de gebruikersinterface heb ik gebruikgemaakt van Jetpack Compose.
Hiermee kan ik de verschillende schermen en onderdelen van de applicatie opbouwen met Kotlin-code.

3. Hardwarespecifieke functionaliteit

Battle Sector maakt gebruik van de standaardfunctionaliteiten van een Android-apparaat, 
zoals het touchscreen om door de applicatie te navigeren en gegevens in te voeren. De applicatie maakt geen gebruik van speciale hardware zoals een camera, GPS, microfoon of sensoren.
Hierdoor zijn er weinig specifieke hardwarevereisten zodat de app toegankelijk is voor iedereen.

4. Het plan van aanpak
Inventarisatie:
- Must Have
  - List building een simpele lijst maken met je selectie aan units
  - Meerdere factions zodat je meerdere soorten lists kan maken 
  - Je Lijst een naam kunnen geven zodat je hem makelijk kan terug vinden
  - objectives en victory points registreren;
  - Het eind resultaat van je spel kunnen bewaren
  - Een start scherm 
  - Battle log waar je je punten kan noteren
  - Minimaal twee factions zodat je meer dan 1 soort lijst kan maken
    
- Could Have
  - Als er een punten update is een melding sturen
  - Fotos voor de Units die je kan selecteren
  - Fotos voor de Factions die je kan kiezen
  - Meerdere Factions zodat er meer variatie is
  - Meer soorten van units
    
- Should have
  - Exit knop zodat je de app op andere manieren kan sluiten
  - Terug knop zodat je terug kan gaan naar het scherm waar je kiest tussen Battle log of army list builder
  - Limieten op de hoeveelheid die je kan hebben van een soort unit
    
- Wont have
  - Een manier om fotos te laten zien aan andere gebruikers van de app
  - Een Command point teller
  - Een Timer voor heo lang een game heeft geduurd



Week Planning:
- Week1,
  - Onderzoek doen naar andere apps
  - Alle external files enz instaleren zodat android studio werkt
  - Een project aanmaken in android studio
  - Wireframe maken
- Week2-3,
  - Een basic layout hebben voor de startscreen en een button waarmee ik de rest van de app acces
  - Een basic database maken die informatie kan opslaan zoals:
  - Army - id - name - faction
  - Unit - id - armyId - name - points
  - Battle - id - date - armyId - opponent - result - victoryPoints
- Week4,
  - Battle Log - name - faction - points
  - Melding sturen/ trillen als er een verandering is in punten

Tijdens de ontwikkeling heb ik de werkzaamheden in verschillende stappen verdeeld:
- Voorbereiding: bepalen wat de applicatie moet kunnen en welke functies nodig zijn.
- Ontwerp: bedenken hoe de schermen eruit moeten zien en hoe de gebruiker door de applicatie navigeert.
- Basisontwikkeling: het opzetten van het Android-project en het maken van de belangrijkste schermen.
- Functionaliteiten ontwikkelen: het toevoegen van functies zoals het aanmaken van legers, het selecteren van Factions en Units en het bijhouden van gevechten.
- Gegevens opslaan: ervoor zorgen dat aangemaakte Army Lists en gevechtsgegevens bewaard blijven.
- Testen: de applicatie uitvoeren op een Android-emulator en controleren of de functies correct werken.
- Verbeteren: gevonden problemen oplossen en de applicatie verder verbeteren.

Deze volgorde is logisch, omdat eerst de basis van de applicatie wordt gemaakt. Daarna worden de functies toegevoegd en getest.

5. Type applicatie

Battle Sector is een native Android-applicatie. De applicatie is ontwikkeld voor Android-apparaten en is bedoeld als hulpmiddel voor spelers van Warhammer 40,000. 
Gebruikers kunnen onder andere army Lists samenstellen, Factions kiezen, Units toevoegen en Battle Results bijhouden.

6. Type database en waarom heb ik daarvoor gekozen?

Voor Battle Sector heb ik geen aparte externe database gebruikt. De gegevens worden lokaal op het Android-apparaat opgeslagen met behulp van SharedPreferences. 
De gegevens worden in JSON-formaat opgeslagen. Hierdoor kunnen bijvoorbeeld legerlijsten, gekozen facties, eenheden en gevechtsresultaten worden bewaard en opnieuw worden ingeladen wanneer de gebruiker 
de applicatie opnieuw opent. Ik heb voor deze manier van opslaan gekozen omdat de applicatie relatief kleine hoeveelheden gegevens bewaart en geen online database of gebruikersaccounts nodig heeft. 
Lokale opslag is eenvoudig te implementeren en zorgt ervoor dat de gegevens ook zonder internetverbinding beschikbaar blijven. Een nadeel is dat de gegevens niet automatisch tussen verschillende apparaten worden gesynchroniseerd.
