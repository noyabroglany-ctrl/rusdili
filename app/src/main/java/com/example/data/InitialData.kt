package com.example.data

object InitialData {
    val regions = listOf(
        RegionEntity(
            id = 1,
            titleTkm = "Şekil Eserler Şäheri",
            descriptionTkm = "Zat atlarynyň we zatlaryň dünýäsi. Bu ýerde zatlary tanamagy we atlandirmagy öwrenersiňiz.",
            isUnlocked = true,
            iconName = "ic_city",
            requiredLevel = 1
        ),
        RegionEntity(
            id = 2,
            titleTkm = "İşlikler Togaylygy",
            descriptionTkm = "Hereketleriň we işleriň jadyly oňat ýeri. Hereket bildirýän sözleri özleşdiriň.",
            isUnlocked = false,
            iconName = "ic_forest",
            requiredLevel = 2
        ),
        RegionEntity(
            id = 3,
            titleTkm = "Sypat Doly Dolulyk",
            descriptionTkm = "Reňkleriň, häsiýetleriň we görnüşleriň jadyly jülgesi. Zatlary has janly beýan ediň.",
            isUnlocked = false,
            iconName = "ic_valley",
            requiredLevel = 3
        ),
        RegionEntity(
            id = 4,
            titleTkm = "Alty Ýagdaý Galasy",
            descriptionTkm = "Rus diliniň iň möhüm we güýçli gala-syny ýeňip geçiň. 6 sany gyzykly падеж we 6 boss.",
            isUnlocked = false,
            iconName = "ic_fortress",
            requiredLevel = 4
        ),
        RegionEntity(
            id = 5,
            titleTkm = "Sözlemler Diňi",
            descriptionTkm = "Doly we dogry sözlemleri gurmak üçin belent diňe çykyň.",
            isUnlocked = false,
            iconName = "ic_tower",
            requiredLevel = 6
        ),
        RegionEntity(
            id = 6,
            titleTkm = "Erkin Söz Akademiýasy",
            descriptionTkm = "Hakyky erkin söz ussady boluň! Iň ýokary bilime we diplom eýe boluň.",
            isUnlocked = false,
            iconName = "ic_academy",
            requiredLevel = 8
        )
    )

    val cases = listOf(
        GrammarCaseEntity(
            caseId = 1,
            nameRu = "Именительный падеж (Nominative)",
            nameTkm = "İminitelniý падеж (Kim? Näme?)",
            questionsRu = "Кто? Что?",
            questionsTkm = "Kim? Näme?",
            detailedExplanationTkm = "İminitelniý падеж sözlemiň esasy eýesini (подлежащее) bildirýär. Hiç hili predlog (goşulma) alanok. Hemişe baş görnüşinde bolýar. Mysal üçin: 'Книга лежит на столе' (Kitap stolun üstünde ýatyr) - 'Книга' iminitelniý падеjde.",
            prepositions = "Predlog ýok (Без предлогов)",
            endingsInfoJson = "Erkek atlar: -ý, -й, -а, -я (неодушевленные/одушевленные)\nAýal atlar: -а, -я, -ь\nOrta atlar: -о, -е, -мя",
            examplesJson = """[
                {"ru": "Это стол.", "tkm": "Bu stol."},
                {"ru": "Мама читает книгу.", "tkm": "Ejem kitap okaýar."},
                {"ru": "Солнце светит ярко.", "tkm": "Güneş ýiti nur saçýar."}
            ]""",
            isUnlocked = true,
            isBossDefeated = false,
            bossName = "İminitelniý Patyşasy - Baş Eýe",
            bossDescriptionTkm = "Bu boss sözlemiň esasy kim ýa-da nämedigini soraýar. Dogry jogap berip, onuň galkanyny döwüň!"
        ),
        GrammarCaseEntity(
            caseId = 2,
            nameRu = "Родительный падеж (Genitive)",
            nameTkm = "Roditelniý падеж (Kimiň? Nämäniň? Kimden? Nämenden?)",
            questionsRu = "Кого? Чего? Откуда? Где нет?",
            questionsTkm = "Kimiň? Nämäniň? Kimden? Nämenden?",
            detailedExplanationTkm = "Roditelniý падеж degişlilik, eýeçilik, ýokluk ýa-da çeşme bildirýär. Köplenç 'без', 'у', 'из', 'от', 'до', 'для', 'коло' predloglary bilen ulanylýar. Mysal üçin: 'У меня нет браta' (Mende dogan ýok).",
            prepositions = "у, из, от, до, для, без, около, с, после",
            endingsInfoJson = "Erkek atlar: -а, -я\nAýal atlar: -ы, -и, -ей\nOrta atlar: -а, -я",
            examplesJson = """[
                {"ru": "У меня есть книга друга.", "tkm": "Mende dostumyň kitaby bar."},
                {"ru": "Без воды нет жизни.", "tkm": "Suwsuz durmuş ýok."},
                {"ru": "Мы идем из школы.", "tkm": "Biz mekdepden gelýäris."}
            ]""",
            isUnlocked = false,
            isBossDefeated = false,
            bossName = "Roditelniý Guryly - Ýokluk Belentligi",
            bossDescriptionTkm = "Bu boss zatlaryň kimindir birine degişlidigini ýa-da ýokdugyny talap edýär. Dogry goşulmalary saýlaň!"
        ),
        GrammarCaseEntity(
            caseId = 3,
            nameRu = "Дательный падеж (Dative)",
            nameTkm = "Datelniý падеж (Kime? Nämä?)",
            questionsRu = "Кому? Чему? Куда направлен?",
            questionsTkm = "Kime? Nämä? Kime tarap?",
            detailedExplanationTkm = "Datelniý падеж hereketiň kimiň üstüne ýa-da nämä yönlendirilmegini görkezýär. 'к', 'по' predloglary bilen we käbir işlikler bilen ulanylýar. Mysal üçin: 'Я пишу письмо другу' (Men dosta hat ýazýaryn).",
            prepositions = "к, по",
            endingsInfoJson = "Erkek atlar: -у, -ю\nAýal atlar: -е, -и\nOrta atlar: -у, -ю",
            examplesJson = """[
                {"ru": "Я помогаю маме.", "tkm": "Men ejeme kömek edýärin."},
                {"ru": "Подарок сестре.", "tkm": "Aýzada sowgat."},
                {"ru": "Идем к врачу.", "tkm": "Lukmana tarap barýarys."}
            ]""",
            isUnlocked = false,
            isBossDefeated = false,
            bossName = "Datelniý Serdary - Baglanyşyk Serkerdesi",
            bossDescriptionTkm = "Kime ýa-da nämä kömek edilýändigini ýa-da barýandygyny anyklaň!"
        ),
        GrammarCaseEntity(
            caseId = 4,
            nameRu = "Винительный падеж (Accusative)",
            nameTkm = "Vinitelniý падеж (Kimi? Nämäni?)",
            questionsRu = "Кого? Что? Куда?",
            questionsTkm = "Kimi? Nämene? Nereye?",
            detailedExplanationTkm = "Vinitelniý падеж göni obýekti (прямое дополнение) bildirýär. Hereketiň gönüden-göni ýetýän zady. 'в', 'на', 'через', 'про' predloglary bilen ulanylyp bilner.",
            prepositions = "в, на, за, под, через, про",
            endingsInfoJson = "Janly atlar (одушевленные) roditelniý ýaly bolýar. Janly däl (неодушевленные) iminitelniý ýaly bolýar.",
            examplesJson = """[
                {"ru": "Я вижу красивый дом.", "tkm": "Men owadan öýi görüp durun."},
                {"ru": "Мы едим яблоко.", "tkm": "Biz alma iýýäris."},
                {"ru": "Иду в кино.", "tkm": "Kinoteatra barýaryn."}
            ]""",
            isUnlocked = false,
            isBossDefeated = false,
            bossName = "Vinitelniý Aždahasy - Göni Obýekt",
            bossDescriptionTkm = "Janly we janly däl zatlaryň tapawudyny bilmeseňiz, bu aždaha sizi ýeňer!"
        ),
        GrammarCaseEntity(
            caseId = 5,
            nameRu = "Творительный падеж (Instrumental)",
            nameTkm = "Tvoritelniý падеж (Kimiň bilen? Näme bilen? Kim tarapyndan?)",
            questionsRu = "Кем? Чем?",
            questionsTkm = "Kim bilen? Näme bilen?",
            detailedExplanationTkm = "Tvoritelniý падеж hereketiň haýsy gurallardandygyny, kim bilen amala aşyrylandygyny bildirýär. 'с', 'за', 'под', 'над', 'перед', 'между' predloglary bilen ulanylýar.",
            prepositions = "с, за, под, над, перед, между",
            endingsInfoJson = "Erkek/Orta atlar: -ом, -ем\nAýal atlar: -ой (-ою), -ей (-ею)",
            examplesJson = """[
                {"ru": "Я пишу ручкой.", "tkm": "Men ruçka bilen ýazýaryn."},
                {"ru": "Гуляю с другом.", "tkm": "Dostum bilen gezelenç edýärin."},
                {"ru": "Суп с мясом.", "tkm": "Etli çorba."}
            ]""",
            isUnlocked = false,
            isBossDefeated = false,
            bossName = "Tvoritelniý Rysary - Gural Ussasy",
            bossDescriptionTkm = "Näme bilen ýa-da kim bilen iş edilýändigini subut ediň!"
        ),
        GrammarCaseEntity(
            caseId = 6,
            nameRu = "Предложный падеж (Prepositional)",
            nameTkm = "Predložnyý падеж (Kim hakda? Näme hakda? Kimde? Nämede?)",
            questionsRu = "О ком? О чём? В ком? В чём?",
            questionsTkm = "Kim hakda? Näme hakda? Nirede?",
            detailedExplanationTkm = "Predložnyý падеж diňe predloglar bilen ulanylýar ('о', 'об', 'в', 'на', 'при'). Hiç wagt ýalňyz ulanylyp bilinmez. Biri ýa-da bir zat hakda gürrüň edilende ýa-da ýeri bildirýär.",
            prepositions = "о (об), в, на, при",
            endingsInfoJson = "Erkek/Aýal/Orta atlar: -е (köplenç)",
            examplesJson = """[
                {"ru": "Мы говорим о погоде.", "tkm": "Biz howa barada gürleşýäris."},
                {"ru": "Книга лежит на столе.", "tkm": "Kitap stoluň üstünde."},
                {"ru": "Живу в Ашхабаде.", "tkm": "Aşgabatda ýaşaýaryn."}
            ]""",
            isUnlocked = false,
            isBossDefeated = false,
            bossName = "Predložnyý Jadugeri - Sirli Pikirlenme",
            bossDescriptionTkm = "Diňe predloglar bilen ýaşaýan bu jadugeri ýeňmek üçin predloglary dogry ulanyň!"
        )
    )

    val dictionaryWords = listOf(
        DictionaryWordEntity(
            wordRu = "книга",
            wordTkm = "kitap",
            partOfSpeech = "Zat atly",
            gender = "F",
            number = "Sing",
            caseFormsJson = "книга, книги, книге, книгу, книгой, о книге",
            examplesJson = """[{"ru": "Я читаю книгу.", "tkm": "Men kitap okaýaryn."}]""",
            pronunciation = "kniga"
        ),
        DictionaryWordEntity(
            wordRu = "друг",
            wordTkm = "dost",
            partOfSpeech = "Zat atly",
            gender = "M",
            number = "Sing",
            caseFormsJson = "друг, друга, другу, друга, другом, о друге",
            examplesJson = """[{"ru": "Это мой друг.", "tkm": "Bu menin dostum."}]""",
            pronunciation = "drug"
        ),
        DictionaryWordEntity(
            wordRu = "дом",
            wordTkm = "öý",
            partOfSpeech = "Zat atly",
            gender = "M",
            number = "Sing",
            caseFormsJson = "дом, дома, дому, дом, домом, о доме",
            examplesJson = """[{"ru": "Красивый дом.", "tkm": "Owadan öý."}]""",
            pronunciation = "dom"
        ),
        DictionaryWordEntity(
            wordRu = "вода",
            wordTkm = "suw",
            partOfSpeech = "Zat atly",
            gender = "F",
            number = "Sing",
            caseFormsJson = "вода, воды, воде, воду, водой, о воде",
            examplesJson = """[{"ru": "Пейте воду.", "tkm": "Suw içiň."}]""",
            pronunciation = "voda"
        ),
        DictionaryWordEntity(
            wordRu = "школа",
            wordTkm = "mekdep",
            partOfSpeech = "Zat atly",
            gender = "F",
            number = "Sing",
            caseFormsJson = "школа, школы, школе, школу, школой, о школе",
            examplesJson = """[{"ru": "Я иду в школу.", "tkm": "Men mekdebe barýaryn."}]""",
            pronunciation = "škola"
        ),
        DictionaryWordEntity(
            wordRu = "город",
            wordTkm = "şäher",
            partOfSpeech = "Zat atly",
            gender = "M",
            number = "Sing",
            caseFormsJson = "город, города, городу, город, городом, о городе",
            examplesJson = """[{"ru": "Большой город.", "tkm": "Uly şäher."}]""",
            pronunciation = "gorod"
        ),
        DictionaryWordEntity(
            wordRu = "мама",
            wordTkm = "eje",
            partOfSpeech = "Zat atly",
            gender = "F",
            number = "Sing",
            caseFormsJson = "мама, мамы, маме, маму, мамой, о маме",
            examplesJson = """[{"ru": дома мама.", "tkm": "Öýde eje bar."}]""",
            pronunciation = "mama"
        ),
        DictionaryWordEntity(
            wordRu = "солнце",
            wordTkm = "güneş",
            partOfSpeech = "Zat atly",
            gender = "N",
            number = "Sing",
            caseFormsJson = "солнце, солнца, солнцу, солнце, солнцем, о солнце",
            examplesJson = """[{"ru": "Солнце светит.", "tkm": "Güneş saçýar."}]""",
            pronunciation = "solntse"
        ),
        DictionaryWordEntity(
            wordRu = "писать",
            wordTkm = "ýazmak",
            partOfSpeech = "İşlik",
            gender = "-",
            number = "-",
            caseFormsJson = "işlik (пишу, пишешь, пишет...)",
            examplesJson = """[{"ru": "Я пишу письмо.", "tkm": "Men hat ýazýaryn."}]""",
            pronunciation = "pisat"
        ),
        DictionaryWordEntity(
            wordRu = "читать",
            wordTkm = "okamak",
            partOfSpeech = "İşlik",
            gender = "-",
            number = "-",
            caseFormsJson = "işlik (читаю, читаешь...)",
            examplesJson = """[{"ru": "Читайте книги.", "tkm": "Kitap okaň."}]""",
            pronunciation = "chitat"
        )
    )

    val achievements = listOf(
        AchievementEntity(
            id = 1,
            titleTkm = "Ilkinji ädim",
            descTkm = "Birinji sapagy üstünlikli tamamladyňyz.",
            iconName = "ic_star",
            isUnlocked = true,
            rewardCoins = 20,
            rewardXp = 50
        ),
        AchievementEntity(
            id = 2,
            titleTkm = "Падеж Уssady",
            descTkm = "Ähli 6 sany падеж boss-laryny ýeňdiňiz.",
            iconName = "ic_trophy",
            isUnlocked = false,
            rewardCoins = 100,
            rewardXp = 300
        ),
        AchievementEntity(
            id = 3,
            titleTkm = "Sözlük Hünärmeni",
            descTkm = "Sözlükden 20 söz öwrendiňiz.",
            iconName = "ic_book",
            isUnlocked = false,
            rewardCoins = 50,
            rewardXp = 150
        ),
        AchievementEntity(
            id = 4,
            titleTkm = "Çydamlylyk Gahrymany",
            descTkm = "Gramer survival rejiminde 10 soraga dogry jogap berdiňiz.",
            iconName = "ic_sword",
            isUnlocked = false,
            rewardCoins = 80,
            rewardXp = 200
        )
    )

    val inventoryItems = listOf(
        InventoryItemEntity(
            id = 1,
            nameTkm = "Jadyly Ruçka",
            descriptionTkm = "Grammatiki ýalňyşlyklary derrew duýdurýar. +10% XP.",
            iconName = "ic_pen",
            itemType = "weapon",
            isEquipped = true,
            isOwned = true,
            price = 0
        ),
        InventoryItemEntity(
            id = 2,
            nameTkm = "Garranlaryň Sözlügi",
            descriptionTkm = "Köne we berk bilim kitaby. Kyn sözleri ýeňilleşdirýär.",
            iconName = "ic_book",
            itemType = "book",
            isEquipped = false,
            isOwned = false,
            price = 100
        ),
        InventoryItemEntity(
            id = 3,
            nameTkm = "Gramer Galkany",
            descriptionTkm = "Boss soraglarynda ýalňyşlanda janyňyzy goraýar.",
            iconName = "ic_shield",
            itemType = "armor",
            isEquipped = false,
            isOwned = false,
            price = 150
        ),
        InventoryItemEntity(
            id = 4,
            nameTkm = "Dermanlyk Suw",
            descriptionTkm = "Ömrüňizi (janlygyňyzy) doly dikeldýär.",
            iconName = "ic_potion",
            itemType = "potion",
            isEquipped = false,
            isOwned = true,
            price = 30
        )
    )
}
