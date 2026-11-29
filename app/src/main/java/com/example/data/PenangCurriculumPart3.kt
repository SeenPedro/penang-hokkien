package com.example.data

import com.example.model.HokkienTopic
import com.example.model.QuizQuestion
import com.example.model.TopicGroup

internal fun curriculumTopicsPart3(): List<HokkienTopic> = listOf(
    topic(
        53, "Things around the House", "Tables, chairs, fans & lights", TopicGroup.HOME_LIFE,
        "Staying in a Penang heritage homestay? Here's what's around the house ('chu3 lai3').",
        listOf(
            p("53_1", "toh3", "toh", "桌", "Table", "Meja", "Chay3 ti3 toh3 pi1.", "Sit beside the table."),
            p("53_2", "ee4", "ee", "椅", "Chair", "Kerusi", "Cit1 tiu1 ee4.", "One chair."),
            p("53_3", "hong1 si3", "hong-see", "風扇", "Electric fan", "Kipas", "Khui1 hong1 si3.", "Turn on the fan."),
            p("53_4", "teng1", "teng", "燈", "Lamp / light", "Lampu", "Khui1 teng1.", "Turn on the light.")
        ),
        QuizQuestion("How do you ask someone to turn on the fan?", listOf("Khui1 hong1 si3", "Kuan1 mng2", "Jiak4 png3", "Phah4 teng1"), 0, "'Khui1' means open / switch on, and 'hong1 si3' is fan!")
    ),
    topic(
        54, "Things in the Bathroom", "Soap, towel, water & toilet terms", TopicGroup.HOME_LIFE,
        "Remember 'sa1 bun1' (soap) and 'jam1 ban1' (toilet, borrowed from Malay jamban)!",
        listOf(
            p("54_1", "jam1 ban1 / toh1 let1", "jahm-bahn / toh-let", "廁所", "Toilet / bathroom", "Tandas / Jamban", "Jam1 ban1 ti3 toh4 lok3?", "Where is the toilet?"),
            p("54_2", "sa1 bun1", "sah-boon", "雪文 / 肥皂", "Soap (from Malay sabun)", "Sabun", "Sa1 bun1 ti3 toh4 lok3?", "Where is the soap?"),
            p("54_3", "bin3 kin1", "been-keen", "面巾", "Towel", "Tuala", "Chhat3 bin3 kin1.", "Wipe with a towel.")
        ),
        QuizQuestion("Where does 'sa1 bun1' (soap) come from?", listOf("Mandarin", "Malay 'sabun'", "English", "Thai"), 1, "Penang Hokkien adopted 'sabun' as 'sa1 bun1'!")
    ),
    topic(
        55, "Things in the Bedroom", "Bed, pillow, blanket & sleep", TopicGroup.HOME_LIFE,
        "Rest comfortably after a long Penang food crawl ('khun3 ho2 ho2').",
        listOf(
            p("55_1", "bin2 chhng2", "been-chng", "眠床", "Bed", "Katil", "Bin2 chhng2 jin2 nng4.", "The bed is very soft."),
            p("55_2", "chim4 thau2", "cheem-tow", "枕頭", "Pillow", "Bantal", "Nng3 liap3 chim4 thau2.", "Two pillows."),
            p("55_3", "phuey3", "pway", "被", "Blanket / quilt", "Selimut", "Kam4 phuey3.", "Cover with a blanket.")
        ),
        QuizQuestion("What does 'khun3' mean?", listOf("Eat", "Sleep", "Run", "Shop"), 1, "'Khee3 khun3' means go to sleep!")
    ),
    topic(
        56, "Things in the Classroom", "Pen, paper, desk & study words", TopicGroup.HOME_LIFE,
        "Helpful for school visits or talking with students in Penang.",
        listOf(
            p("56_1", "pit3", "peet", "筆", "Pen / pencil", "Pen / pensel", "Hor3 wa1 cit1 ki1 pit3.", "Lend me a pen."),
            p("56_2", "chua4", "chwah", "紙", "Paper", "Kertas", "Cit1 tiu1 chua4.", "One sheet of paper."),
            p("56_3", "hek1 pan4", "hek-pahn", "黑板", "Blackboard", "Papan hitam", "Sia4 ti3 hek1 pan4.", "Write on the board.")
        ),
        QuizQuestion("What is a 'pit3'?", listOf("Eraser", "Pen", "Ruler", "Bag"), 1, "'Pit3' means pen or writing brush.")
    ),
    topic(
        57, "Things in the Kitchen", "Wok, knife, kettle & stove", TopicGroup.HOME_LIFE,
        "Step into a Penang Nyonya kitchen and recognize the 'tia4' (wok)!",
        listOf(
            p("57_1", "tia4", "tyah", "鼎", "Wok / pan", "Kuali", "Tia4 jin2 sio1.", "The wok is very hot."),
            p("57_2", "toh1", "toh", "刀", "Knife", "Pisau", "Chhai3 toh1.", "Kitchen cleaver."),
            p("57_3", "tey2 ko4", "tay-koh", "茶壺", "Teapot / kettle", "Teko teh", "Pook3 chui4 tey2 ko4.", "Boil water in the kettle.")
        ),
        QuizQuestion("What is a 'tia4' in a hawker stall?", listOf("Menu board", "The cooking wok", "The cash box", "The table"), 1, "'Tia4' is the Hokkien wok — source of wok hei!")
    ),
    topic(
        58, "Things People Wear", "Clothes, shoes, hats & batik", TopicGroup.HOME_LIFE,
        "Dress light for Penang's warm weather ('sa1' shirt, 'khoo3' pants, 'eh2' shoes).",
        listOf(
            p("58_1", "sa1", "sah", "衫", "Shirt / top", "Baju", "Chheng3 sin1 sa1.", "Wear a new shirt."),
            p("58_2", "khoo3", "koo", "褲", "Trousers / shorts", "Seluar", "Te4 khoo3.", "Shorts."),
            p("58_3", "eh2", "ay", "鞋", "Shoes / sandals", "Kasut", "Thng3 eh2.", "Take off your shoes.")
        ),
        QuizQuestion("What does 'Thng3 eh2' mean when entering a Penang temple or home?", listOf("Put on a hat", "Take off your shoes", "Wash your hands", "Sit down"), 1, "'Thng3' means take off and 'eh2' means shoes!")
    ),
    topic(
        59, "Throwing Water", "Idioms & playful phrases around water", TopicGroup.PEOPLE_CULTURE,
        "Learn expressive Penang phrases like 'phuah3 chui4' (splashing water) and 'lok3 hor3' (raining).",
        listOf(
            p("59_1", "phuah3 chui4", "pwah-chwee", "潑水", "Splash / throw water", "Simbah air", "Mai4 phuah3 chui4!", "Don't splash water!"),
            p("59_2", "lok3 hor3", "lok-hoh", "落雨", "Raining", "Hujan turun", "Ua1, lok3 tua3 hor3!", "Whoa, heavy rain!")
        ),
        QuizQuestion("What does 'lok3 hor3' mean?", listOf("Sunny day", "It's raining", "Windy", "Hot weather"), 1, "'Lok3' means falling and 'hor3' means rain.")
    ),
    topic(
        60, "Tongue Twisters", "Fun Penang Hokkien speaking challenges", TopicGroup.PEOPLE_CULTURE,
        "Challenge your travel buddies with a classic Hokkien tone twister!",
        listOf(
            p("60_1", "Chit3 chiah3 goo2, jiak4 chit3 chiah3 chhau4", "Cheet chyah goo...", "一隻牛食一隻草", "One cow eats one clump of grass", "Seekor lembu makan rumput", "Repeat 3x fast!", "Great warm-up for Hokkien tones."),
            p("60_2", "Si3 chap3 si3", "See chahp see", "四十四", "Forty-four (tone test!)", "Empat puluh empat", "Si3 chap3 si3 khoo1.", "Forty-four ringgit.")
        ),
        QuizQuestion("Why is 'Si3 chap3 si3' tricky?", listOf("Rapid tone shifts on 'si3'", "It uses French", "It's silent", "It has 10 words"), 0, "The 'si3' (four) vs 'chap3' (ten) tone contrast is classic!")
    ),
    topic(
        61, "Trees", "Coconut palms, betel nut & Penang island flora", TopicGroup.NATURE_WORLD,
        "Penang ('Pulau Pinang') is literally named after the Areca / Betel Nut palm ('pin1 nng2 chiew3')!",
        listOf(
            p("61_1", "pin1 nng2 chiew3", "peen-nng-chyoo", "檳榔樹", "Betel nut palm (Pinang tree)", "Pokok Pinang", "Penang eh2 mia2 tui3 pin1 nng2 lai2.", "Penang's name comes from the Pinang tree!"),
            p("61_2", "ya2 chiew3", "yah-chyoo", "椰樹", "Coconut tree", "Pokok kelapa", "Lim1 ya2 chui4.", "Drink coconut water.")
        ),
        QuizQuestion("Which tree gave Penang ('Pulau Pinang') its name?", listOf("Banana tree", "Betel nut palm (Pin1 nng2)", "Durian tree", "Rubber tree"), 1, "'Pinang' is the betel nut palm — 'Pin1 nng2' in Hokkien!")
    ),
    topic(
        62, "Vegetables", "Kangkung, bean sprouts & greens at hawker stalls", TopicGroup.FOOD_MARKET,
        "Add crisp 'tau3 gay2' (bean sprouts) or 'eng1 chye3' (kangkung) to your meal!",
        listOf(
            p("62_1", "eng1 chye3", "eng-chye", "蕹菜", "Water spinach (Kangkung)", "Kangkung", "Char3 eng1 chye3.", "Stir-fried kangkung."),
            p("62_2", "tau3 gay2", "tow-gay", "豆芽", "Bean sprouts", "Tauge", "Char3 Koay3 Teow2 bo2 tau3 gay2.", "Char Koay Teow without bean sprouts."),
            p("62_3", "chye3 thau2", "chye-tow", "菜頭", "White radish (for Chai Tow Kway)", "Lobak putih", "Chye3 thau2 koay4.", "Fried radish cake.")
        ),
        QuizQuestion("How do you ask for Char Koay Teow WITHOUT bean sprouts?", listOf("Bo2 tau3 gay2", "Ka1 tau3 gay2", "Mai4 char3", "Nng3 pua2"), 0, "'Bo2 tau3 gay2' means without bean sprouts!")
    ),
    topic(
        63, "Water-related Terms", "Ice, rain, river & sea phrases", TopicGroup.NATURE_WORLD,
        "Order 'chui4 peng1' (ice water) or 'lim1 peng1 eh2' (iced drinks) in Penang's tropical heat!",
        listOf(
            p("63_1", "chui4", "chwee", "水", "Water", "Air", "Hor3 wa1 cit1 puey1 chui4.", "Give me a glass of water."),
            p("63_2", "peng1", "peng", "冰", "Ice / iced", "Ais", "Tey2 peng1.", "Iced milk tea."),
            p("63_3", "hai4", "hai", "海", "Sea / ocean", "Laut", "Batu Ferringhi eh2 hai4.", "The sea at Batu Ferringhi.")
        ),
        QuizQuestion("When ordering 'Teh Peng' or 'Kopi Peng', what does 'peng1' mean?", listOf("Hot", "Iced", "Sweet", "No milk"), 1, "'Peng1' means ice / iced!")
    ),
    topic(
        64, "Wedding in Penang Hokkien", "Peranakan & Hokkien wedding blessings", TopicGroup.PEOPLE_CULTURE,
        "Traditional Penang weddings feature tea ceremonies ('pang1 tey2') and joyful red banners.",
        listOf(
            p("64_1", "chiak4 chiu4", "jyahk-chyoo", "食酒", "Attend a wedding banquet", "Hadiri kenduri kahwin", "Am3 mee2 khee3 chiak4 chiu4.", "Going to a wedding dinner tonight."),
            p("64_2", "pang1 tey2", "pahng-tay", "捧茶", "Wedding tea ceremony", "Upacara teh perkahwinan", "Sin1 niau2 pang1 tey2.", "The bride serves tea.")
        ),
        QuizQuestion("What does 'chiak4 chiu4' mean in Penang?", listOf("Go swimming", "Attend a celebratory/wedding banquet", "Buy groceries", "Go fishing"), 1, "'Chiak4 chiu4' (literally 'eat wine') means attending a celebratory banquet!")
    ),
    topic(
        65, "Taiji Romanisation System", "Learn the 4-tone Penang Hokkien writing system", TopicGroup.ESSENTIALS,
        "Taiji Romanisation uses simple tone numbers 1 (high), 2 (rising/low), 3 (mid), and 4 (falling/entering) — no diacritics needed!",
        listOf(
            p("65_1", "Tone 1 (High flat)", "e.g. 'wa1' (I), 'ti1' (pig)", "第一聲", "Tone 1 — High steady pitch", "Nada 1 (Tinggi)", "Wa1 lai2.", "I'm coming."),
            p("65_2", "Tone 2 (Low/Rising)", "e.g. 'lang2' (person), 'ho2' (good)", "第二聲", "Tone 2 — Rising/low pitch", "Nada 2", "Ho2 lang2.", "Good person."),
            p("65_3", "Tone 3 (Mid/Low)", "e.g. 'khee3' (go), 'thia3' (pain)", "第三聲", "Tone 3 — Mid falling", "Nada 3", "Khee3 toh4 lok3?", "Where are you going?"),
            p("65_4", "Tone 4 (Short/Falling)", "e.g. 'jiak4' (eat), 'pah4' (hit)", "第四聲", "Tone 4 — Short emphatic stop", "Nada 4", "Jiak4 pah3 boey2?", "Have you eaten?")
        ),
        QuizQuestion("What makes Taiji Romanisation easy for visitors to read?", listOf("It uses numbers 1-4 for tones instead of complex accents", "It has 12 tones", "It uses Cyrillic", "It omits vowels"), 0, "Taiji Romanisation marks tones simply with digits 1–4!"),
        isLessonPath = true
    ),
    topic(
        66, "Penang Hokkien Grammar Lessons", "Pronouns, questions & sentence order", TopicGroup.ESSENTIALS,
        "Good news: Penang Hokkien has NO verb conjugations or gendered nouns — word order is SVO like English!",
        listOf(
            p("66_1", "Wa1 / Lu1 / Yi1", "Wah / Loo / Yee", "我 / 汝 / 伊", "I / You / He or She", "Saya / Awak / Dia", "Wa1 chin2 hwa1 hee4 sek3 lu1.", "Nice to meet you."),
            p("66_2", "Lan1 / Goon4", "Lahn / Goon", "咱 / 阮", "We (inclusive) / We (exclusive)", "Kita / Kami", "Lan1 khee3 jiak4!", "Let's (all of us) go eat!"),
            p("66_3", "... boh2? / ... boey2?", "... boh? / ... bway?", "...無? / ...未?", "Yes/no question endings", "... ke? / ... belum?", "Ho2 boh2?", "Is it good? / Okay?")
        ),
        QuizQuestion("What is the difference between 'Lan1' and 'Goon4'?", listOf("'Lan1' includes the listener; 'Goon4' excludes them", "Past vs future", "Formal vs slang", "Male vs female"), 0, "'Lan1' is inclusive 'we' (kita), while 'Goon4' is exclusive 'we' (kami)!"),
        isLessonPath = true
    ),
    topic(
        67, "Penang Hokkien for Beginners", "Start from scratch: 5 magic visitor phrases", TopicGroup.ESSENTIALS,
        "If you learn only 5 phrases before landing at Penang Airport, make it these five!",
        listOf(
            p("67_1", "Ho2!", "Hoh", "好!", "Hello / Good / Okay!", "Baik / Helo", "A1 pek3, ho2!", "Hello uncle!"),
            p("67_2", "M1 goi1 / Kam4 sia3", "Mm goy / Kahm syah", "唔該 / 感謝", "Thank you / Excuse me", "Terima kasih", "M1 goi1, cit1 pua2!", "Please/Thank you, one plate!"),
            p("67_3", "Chiam3 si2 / Pai4 seh3", "Pai-say", "歹勢", "Excuse me / Sorry", "Maaf", "Pai4 seh3, wa1 beh3 hiau4 kong4 Hokkien.", "Sorry, I don't speak Hokkien well."),
            p("67_4", "Wa1 ai3...", "Wah ai...", "我愛...", "I want...", "Saya mahu...", "Wa1 ai3 cit1 eh2.", "I want this one.")
        ),
        QuizQuestion("How do you politely say 'Excuse me / Sorry' in Penang Hokkien?", listOf("Pai4 seh3", "Ho2 jiak4", "Siaw4", "Bo2 lui1"), 0, "'Pai4 seh3' is warm, humble, and used everywhere!"),
        isLessonPath = true
    ),
    topic(
        68, "Learn to Speak Penang Hokkien", "Build natural spoken sentences fast", TopicGroup.ESSENTIALS,
        "Combine a subject + 'ai3' (want) or 'khee3' (go) + place/food to speak immediately!",
        listOf(
            p("68_1", "Wa1 ai3 khee3...", "Wah ai kee...", "我愛去...", "I want to go to...", "Saya mahu pergi...", "Wa1 ai3 khee3 Kek3 Lok3 Si3.", "I want to go to Kek Lok Si."),
            p("68_2", "Lu1 beh3 khee3 toh4 lok3?", "Loo bay kee toh lok?", "汝欲去佗落?", "Where are you going?", "Awak nak pergi mana?", "Khee3 Poh1 Cheng2.", "Going to town."),
            p("68_3", "An4 chua4 kia2?", "Ahn chwah kyah?", "按怎行?", "How do I get there?", "Macam mana nak pergi?", "Tui3 chia1 tit3 tit3 khee3.", "Go straight from here.")
        ),
        QuizQuestion("What does 'tit3 tit3 khee3' mean when asking for directions?", listOf("Turn back", "Go straight ahead", "Stop here", "Take a ferry"), 1, "'Tit3 tit3' means straight ahead!"),
        isLessonPath = true
    ),
    topic(
        69, "Penang Hokkien Reading Material", "Read short stories & George Town dialogues", TopicGroup.ESSENTIALS,
        "Practice reading a short real-life dialogue at a George Town kopitiam!",
        listOf(
            p("69_1", "Thau2 kay1: Lu1 ai3 lim1 sim1 mee3?", "Loo ai leem seem mee?", "頭家：汝愛飲甚麼?", "Owner: What would you like to drink?", "Tauke: Nak minum apa?", "Kopitiam greeting.", "Always friendly and quick!"),
            p("69_2", "Visitor: Wa1 ai3 Kopi1 Peng1, kiu1 siu1 siok3 thng2.", "Kopi Peng, less sugar", "我愛咖啡冰，少糖。", "I'd like Iced Coffee, less sugar.", "Kopi ais, kurang manis.", "Clear kopitiam order.", "Easy and natural!"),
            p("69_3", "Thau2 kay1: Ho2, tan4 cit1 eh3 ah3!", "Hoh, tahn cheet ay ah", "好，等一下啊!", "Owner: Okay, wait just a moment!", "Baik, tunggu sekejap!", "Polite reply.", "Typical hawker reply.")
        ),
        QuizQuestion("What does 'sim1 mee3' mean in 'Lu1 ai3 lim1 sim1 mee3?'", listOf("Who", "What", "When", "Why"), 1, "'Sim1 mee3' means 'what'!"),
        isLessonPath = true
    ),
    topic(
        70, "Penang Hokkien Vocabulary", "Core 100-word visitor starter pack", TopicGroup.ESSENTIALS,
        "High-frequency adjectives and verbs you'll hear on every corner of Penang.",
        listOf(
            p("70_1", "tua3 / sey3", "twah / say", "大 / 細", "Big / Small", "Besar / Kecil", "Cit1 pua2 tua3 eh2.", "One large plate."),
            p("70_2", "sio1 / leng4", "syoh / leng", "燒 / 冷", "Hot / Cold", "Panas / Sejuk", "Sio1 kopi1.", "Hot coffee."),
            p("70_3", "kin4 / ban3", "keen / bahn", "緊 / 慢", "Fast / Slow", "Cepat / Lambat", "Kong4 ban3 tam3 por3.", "Speak a little slower please.")
        ),
        QuizQuestion("How do you ask someone to speak a little slower?", listOf("Kong4 ban3 tam3 por3", "Jiak4 kin4", "Tua3 sia1", "Bo2 mng2"), 0, "'Kong4' (speak) + 'ban3' (slow) + 'tam3 por3' (a little)!"),
        isLessonPath = true
    ),
    topic(
        71, "Penang Hokkien for Native Speakers", "Bridge spoken fluency to Taiji writing", TopicGroup.ESSENTIALS,
        "Already speak Penang Hokkien by ear? Here's how tone sandhi affects spelling vs pronunciation.",
        listOf(
            p("71_1", "Citation vs Sandhi", "Base tone shifts in phrases", "變調", "First syllable shifts tone in compounds", "Perubahan nada", "Hok1 (1) + Kian3 (3).", "Learn citation tones cleanly."),
            p("71_2", "Nasal vowels (-n / -ng / ~)", "e.g. 'sa1' (three), 'mia2' (name)", "鼻音", "Penang Hokkien preserves rich nasalized vowels", "Vokal sengau", "Wa1 eh2 mia2...", "My name is...")
        ),
        QuizQuestion("In Taiji Romanisation, which tone typically keeps its base citation form?", listOf("The last syllable of a phrase", "Only the first word", "Only verbs", "None"), 0, "In Hokkien tone sandhi, the final syllable of a phrase keeps its base tone!"),
        isLessonPath = true
    ),
    topic(
        72, "Belajar Hokkien Penang (Bahasa Melayu)", "Panduan mudah pelawat berbahasa Melayu", TopicGroup.ESSENTIALS,
        "Ramai perkataan Hokkien Penang berasal daripada Bahasa Melayu — sangat mudah dipelajari!",
        listOf(
            p("72_1", "Lu1 ho2 boh2?", "Loo hoh boh?", "你好嗎?", "Apa khabar?", "Apa khabar?", "Wa1 jin2 ho2, kam4 sia3!", "Saya sihat, terima kasih!"),
            p("72_2", "A1 gak1 a1 gak1", "Ah-gahk ah-gahk", "大概", "Agak-agak (kira-kira)", "Agak-agak", "A1 gak1 chap3 min1 nit1.", "Lebih kurang sepuluh minit."),
            p("72_3", "Ka1 chau4", "Kah-chow", "騷擾", "Kacau (ganggu)", "Kacau", "Mai4 ka1 chau4!", "Jangan kacau!")
        ),
        QuizQuestion("Perkataan Hokkien Penang manakah dipinjam terus daripada Bahasa Melayu?", listOf("Ka1 chau4 (Kacau)", "Thau2", "Bak3", "Chu3"), 0, "'Ka1 chau4' dan 'a1 gak1' datang terus daripada Bahasa Melayu!"),
        isLessonPath = true
    ),
    topic(
        73, "Videos & Dialogues in Hokkien Penang", "Interactive mini-scripts & roleplay scenes", TopicGroup.PEOPLE_CULTURE,
        "Practice real Penang visitor scenarios — or jump into the AI Tutor tab to roleplay them live!",
        listOf(
            p("73_1", "Scene: Ordering at Chew Jetty", "A1 chi4, cit1 puey1 Peng1 Tey2!", "阿姐，一杯冰茶!", "Sister, one glass of iced tea!", "Kakak, satu teh ais!", "Roleplay in Tutor tab!", "Tap Tutor to practice with Uncle Beng."),
            p("73_2", "Scene: Trishaw Tour", "A1 pek3, khee3 Armenian Street kui4 lui1?", "阿伯，去Armenian Street幾多錢?", "Uncle, how much to Armenian Street?", "Pakcik, berapa ke Armenian Street?", "Ask politely first.", "Friendly negotiation tip.")
        ),
        QuizQuestion("Where can you roleplay Penang street dialogues live?", listOf("In the Tutor AI chat tab", "Settings", "Dialer", "Calendar"), 0, "Uncle Beng in the Tutor tab can roleplay any Penang scene with you!"),
        isLessonPath = true
    ),
    topic(
        74, "Penang Hokkien Nursery Rhymes", "Beloved childhood rhymes & folk ditties", TopicGroup.PEOPLE_CULTURE,
        "Hum along to classic Hokkien rhymes passed down across generations in George Town!",
        listOf(
            p("74_1", "Thi1 Or1 Or1, Beh3 Lok3 Hor3", "Tee Oh-Oh, Bay Lok Hoh", "天烏烏，欲落雨", "The sky is dark, about to rain", "Langit gelap, nak hujan", "A1 kong1 kia2 ti1 toh1...", "Grandpa takes a hoe..."),
            p("74_2", "E1 Ko3 Si3 E1", "Ay Koh See Ay", "搖子歌", "Traditional Hokkien lullaby", "Lagu buaian tradisional", "Gueh3 niu2 kong1...", "Moonlight bright...")
        ),
        QuizQuestion("What does 'Thi1 or1 or1, beh3 lok3 hor3' describe?", listOf("A sunny beach", "Dark clouds before rain", "A night market", "A dragon dance"), 1, "One of the most famous Hokkien rhymes in Penang and Taiwan!"),
        isLessonPath = true
    ),
    topic(
        75, "Penang Hokkien Culture & History", "How Penang became a vibrant Hokkien hub", TopicGroup.PEOPLE_CULTURE,
        "Since 1786, Hokkien merchants, Peranakan Babas & Nyonyas, and Malay neighbors shaped a distinct northern Hokkien dialect.",
        listOf(
            p("75_1", "Ba1 ba1 Nyo1 nya1", "Bah-bah Nyoh-nyah", "峇峇娘惹", "Straits-born Peranakan heritage", "Warisan Baba Nyonya", "Nyo1 nya1 koay4!", "Traditional Nyonya kuih!"),
            p("75_2", "Kong3 Si1", "Kong-see", "公司", "Clan association (e.g. Khoo Kongsi)", "Persatuan klan", "Khoo1 Kong3 Si1 ti3 Cannon Square.", "Khoo Kongsi is at Cannon Square.")
        ),
        QuizQuestion("What is a 'Kong3 Si1' in historic George Town?", listOf("A bakery", "A heritage clan house/association", "A ferry pier", "A spice garden"), 1, "Ornate clan houses like Khoo Kongsi are icons of Penang Hokkien heritage!"),
        isLessonPath = true
    ),
    topic(
        76, "Resources on Hokkien", "Dictionaries, podcasts & heritage walks in Penang", TopicGroup.ESSENTIALS,
        "Explore Penang Hokkien deeper using the AI Search Grounding toggle in the Tutor tab or local heritage trails!",
        listOf(
            p("76_1", "Taiji Romanisation Guide", "Penang Hokkien phonetic standard", "太極羅馬字", "Modern tone-numbered Romanisation", "Tulisan Rumi Taiji", "Use numbers 1-4.", "Matches this app's lessons!"),
            p("76_2", "George Town Heritage Trail", "Armenian St, Khoo Kongsi & Clan Jetties", "喬治市古蹟區", "Practice reading signs in person", "Jejak Warisan", "Snap signs in Translator!", "Use photo analysis in Translator.")
        ),
        QuizQuestion("Which tool in this app helps you read real Penang street signs?", listOf("Snap Photo Analyzer in Translator", "Volume button", "Airplane mode", "Clock"), 0, "Snap or pick any Penang menu or sign in the Translator tab!"),
        isLessonPath = true
    ),
    topic(
        77, "Issues Affecting Penang Hokkien", "Keeping the living heritage alive today", TopicGroup.PEOPLE_CULTURE,
        "Speaking even a few words of Penang Hokkien with hawkers and elders helps keep this UNESCO-city living language thriving!",
        listOf(
            p("77_1", "Kong4 Hokkien wa3", "Kong Hok-kyahn wah", "講福建話", "Speak Penang Hokkien", "Bercakap Hokkien Penang", "Mai4 kia1 kong4 cho4!", "Don't be shy about making mistakes!"),
            p("77_2", "Chhuan2 thung4", "chwan-toong", "傳統", "Heritage & tradition", "Tradisi & warisan", "Po4 hoo3 chhuan2 thung4.", "Preserve heritage.")
        ),
        QuizQuestion("What is the best way for a visitor to support Penang Hokkien?", listOf("Never speak it", "Try friendly phrases warmly with locals!", "Only whisper", "Avoid hawkers"), 1, "Penang locals love when visitors try phrases like 'Ho2 jiak4' and 'M1 goi1'!"),
        isLessonPath = true
    )
)
