package com.example.data

import com.example.model.HokkienPhrase
import com.example.model.HokkienTopic
import com.example.model.QuizQuestion
import com.example.model.TopicGroup

internal fun curriculumTopicsPart1(): List<HokkienTopic> = listOf(
    topic(
        1, "Ailments & Treatments", "Visiting a Penang clinic or pharmacy", TopicGroup.HOME_LIFE,
        "In Penang, 'khak4 sook3' (cough) and 'hoat1 sio1' (fever) are common phrases heard at traditional Chinese medical halls.",
        listOf(
            p("1_1", "thau2 thia3", "tow-tee-ah", "頭痛", "Headache", "Sakit kepala", "Wa1 thau2 thia3.", "I have a headache."),
            p("1_2", "hoat1 sio1", "hwat-see-oh", "發燒", "Fever", "Demam", "Yi1 hoat1 sio1 liau4.", "He has a fever."),
            p("1_3", "khak4 sook3", "kahk-sook", "咳嗽", "Cough", "Batuk", "Jiak4 khak4 sook3 yok3.", "Take cough medicine."),
            p("1_4", "lau3 pang1 sai4", "lau-pang-sai", "漏屎", "Diarrhea / upset stomach", "Cirit-birit", "Wa1 pak1 tor4 thia3.", "My stomach hurts.")
        ),
        QuizQuestion("What does 'thau2 thia3' mean?", listOf("Headache", "Sore throat", "Fever", "Bandage"), 0, "'Thau2' means head and 'thia3' means pain.")
    ),
    topic(
        2, "Anatomy", "Parts of the body in Penang Hokkien", TopicGroup.HOME_LIFE,
        "Penang Hokkien keeps classic Min Nan body words like 'bak3 chew1' (eyes) and 'chwee3' (mouth).",
        listOf(
            p("2_1", "thau2 khak3", "tow-kahk", "頭殼", "Head", "Kepala", "Thau2 khak3 ho2.", "Good head / smart."),
            p("2_2", "bak3 chew1", "bahk-chyoo", "目睭", "Eyes", "Mata", "Bak3 chew1 tua3.", "Big eyes."),
            p("2_3", "hee3 khang1", "hee-kahng", "耳孔", "Ear", "Telinga", "Hee3 khang1 thia3.", "Ear ache."),
            p("2_4", "kha1 chiew4", "kah-chyoo", "腳手", "Limbs / hands & feet", "Kaki & tangan", "Chiew4 jin2 leng3.", "Very nimble hands.")
        ),
        QuizQuestion("Which word means 'eyes' in Penang Hokkien?", listOf("Chwee3", "Bak3 chew1", "Phia1", "Kha1"), 1, "'Bak3 chew1' means eyes.")
    ),
    topic(
        3, "Animals", "Everyday creatures around island & kampung", TopicGroup.NATURE_WORLD,
        "Look out for 'kau4' (dog), 'niau1' (cat), and Georgetown's cheeky 'kau3' (monkeys) near Penang Hill!",
        listOf(
            p("3_1", "niau1", "nee-ow", "貓", "Cat", "Kucing", "Cit1 ceak3 niau1 jin2 ho2 khee3.", "This cat is very friendly."),
            p("3_2", "kau4", "kow", "狗", "Dog", "Anjing", "Ah1 Beng3 eh2 kau4.", "Ah Beng's dog."),
            p("3_3", "cheau4", "chee-ow", "鳥", "Bird", "Burung", "Cheau4 ti3 chiew3 teng4.", "The bird is on the tree."),
            p("3_4", "hoo2", "hoo", "虎", "Tiger", "Harimau", "Ho3 chia1 hoo2.", "As fierce as a tiger.")
        ),
        QuizQuestion("How do you say 'cat' in Penang Hokkien?", listOf("Kau4", "Niau1", "Goo2", "Ti1"), 1, "'Niau1' mimics a cat's meow!")
    ),
    topic(
        4, "Bible Vocabulary", "Scriptural terms in Penang Hokkien", TopicGroup.PEOPLE_CULTURE,
        "Many Penang churches hold Hokkien services using classic Romanised hymnals and Bible translations.",
        listOf(
            p("4_1", "Siang3 Tay3", "Syang-Tay", "上帝", "God", "Tuhan", "Siang3 Tay3 thia3 lu1.", "God loves you."),
            p("4_2", "Seng3 Keng1", "Seng-Keng", "聖經", "Bible", "Alkitab", "Thak3 Seng3 Keng1.", "Read the Bible."),
            p("4_3", "Ia2 Sor1", "Yah-Soh", "耶穌", "Jesus", "Yesus", "Ia2 Sor1 Ki1 Tok3.", "Jesus Christ.")
        ),
        QuizQuestion("What is 'Seng3 Keng1'?", listOf("Church", "Bible", "Prayer", "Hymn"), 1, "'Seng3 Keng1' means Holy Scripture / Bible.")
    ),
    topic(
        5, "Buildings", "Shophouses, temples, and city landmarks", TopicGroup.PENANG_PLACES,
        "George Town's iconic pre-war shophouses are called 'tiam3 chu3' (shop-houses).",
        listOf(
            p("5_1", "tiam3 chu3", "tyam-choo", "店厝", "Shophouse", "Rumah kedai", "Kiao2 Si1 tiam3 chu3.", "George Town shophouses."),
            p("5_2", "bio3", "byoh", "廟", "Temple", "Tokong", "Kek3 Lok3 Si3 bio3.", "Kek Lok Si temple."),
            p("5_3", "or3 tng2", "oh-tng", "學堂", "School", "Sekolah", "Khee3 or3 tng2.", "Go to school."),
            p("5_4", "pa1 sat3", "pah-saht", "巴剎", "Wet market", "Pasar", "Chow3 Ras3 Ta3 pa1 sat3.", "Chowrasta Market.")
        ),
        QuizQuestion("What is a 'pa1 sat3' (from Malay 'pasar')?", listOf("Hospital", "Market", "Temple", "Post office"), 1, "Penang Hokkien borrows 'pasar' as 'pa1 sat3'!")
    ),
    topic(
        6, "Christianity-related Words", "Church & worship vocabulary", TopicGroup.PEOPLE_CULTURE,
        "Useful when visiting Penang's historic churches like St. George's or Church of the Assumption.",
        listOf(
            p("6_1", "le4 pai3 tng2", "lay-pai-tng", "禮拜堂", "Church", "Gereja", "Le4 pai3 jit3 khee3 le4 pai3.", "Go to church on Sunday."),
            p("6_2", "ki2 tor4", "kee-toh", "祈禱", "Pray", "Berdoa", "Lan1 lai2 ki2 tor4.", "Let us pray."),
            p("6_3", "kam4 sia3", "kahm-syah", "感謝", "Give thanks", "Bersyukur", "Kam4 sia3 Siang3 Tay3.", "Thank God.")
        ),
        QuizQuestion("What does 'le4 pai3' literally link to in Penang?", listOf("Sunday / worship", "Festival", "Wedding", "Food"), 0, "'Le4 pai3' refers to worship and Sunday.")
    ),
    topic(
        7, "Cities in Penang", "George Town, Butterworth, Bayan Lepas & more", TopicGroup.PENANG_PLACES,
        "Locals often call George Town 'Tanjung' (the Cape) or 'Poh1 Cheng2' (Town).",
        listOf(
            p("7_1", "Tan1 Jong1 / Poh1 Cheng2", "Tahn-Jong", "丹絨 / 坡底", "George Town", "George Town", "Wa1 ti3 Poh1 Cheng2.", "I am in George Town."),
            p("7_2", "Pak3 Hai4", "Pahk-Hai", "北海", "Butterworth", "Butterworth", "Kuo3 hai4 khee3 Pak3 Hai4.", "Cross the sea to Butterworth."),
            p("7_3", "Air1 Itam1", "Ah-yer Ee-tahm", "亞依淡", "Air Itam", "Air Itam", "Air1 Itam1 Laksa.", "Air Itam Laksa."),
            p("7_4", "Bayan1 Lepas1", "Bah-yahn Luh-pahs", "峇六拜", "Bayan Lepas", "Bayan Lepas", "Ki1 tiang2 ti3 Bayan1 Lepas1.", "The airport is in Bayan Lepas.")
        ),
        QuizQuestion("What is George Town traditionally called by Penang locals?", listOf("Tan1 Jong1", "Pak3 Hai4", "Bukit Mertajam", "Gelugor"), 0, "'Tanjung' comes from Malay for cape (Tanjung Penaga).")
    ),
    topic(
        8, "Colours", "Spot shades at markets and Nyonya kebayas", TopicGroup.ESSENTIALS,
        "In Penang Hokkien, 'ang2' (red) is auspicious, while 'or1' is black (like Kopi-O!).",
        listOf(
            p("8_1", "ang2 sek3", "ahng-sek", "紅色", "Red", "Merah", "Ang2 pau1.", "Red packet."),
            p("8_2", "peh3 sek3", "peh-sek", "白色", "White", "Putih", "Kopi1 peh3.", "White coffee."),
            p("8_3", "or1 sek3", "oh-sek", "黑色", "Black", "Hitam", "Kopi1 O1.", "Black coffee."),
            p("8_4", "cheng1 sek3", "cheng-sek", "青色", "Green", "Hijau", "Cheng1 chye3.", "Green vegetables.")
        ),
        QuizQuestion("Why is black coffee called 'Kopi-O' in Penang?", listOf("'O' means sweet", "'Or1' means black in Hokkien", "'O' means iced", "'O' means strong"), 1, "'Or1' (O) is Hokkien for black!")
    ),
    topic(
        9, "Common Chinese Surnames", "Tan, Lim, Khoo, Ong, Lee in Penang", TopicGroup.PEOPLE_CULTURE,
        "Penang street signs and clan jetties (Chew Jetty, Tan Jetty, Lim Jetty) reflect Hokkien surname spellings!",
        listOf(
            p("9_1", "Tan2", "Tahn", "陳", "Tan (Chen)", "Tan", "Tan2 Kong3 Si1.", "Tan Clan Kongsi."),
            p("9_2", "Lim2", "Leem", "林", "Lim (Lin)", "Lim", "Lim2 Kio2.", "Lim Jetty."),
            p("9_3", "Khoo1", "Koo", "邱", "Khoo (Qiu)", "Khoo", "Khoo1 Kong3 Si1.", "Khoo Kongsi."),
            p("9_4", "Ong2", "Ong", "王", "Ong (Wang)", "Ong", "Ong2 Sin1 Se1.", "Mr. Ong.")
        ),
        QuizQuestion("Why is 'Chen' spelled 'Tan' on Penang signs?", listOf("British typo", "Hokkien pronunciation", "Malay translation", "Mandarin slang"), 1, "Romanised surnames in Penang follow Hokkien pronunciation!")
    ),
    topic(
        10, "Cooking Terms", "Wok hei, stir-fry, steam & hawker prep", TopicGroup.FOOD_MARKET,
        "Hearing 'char3' (fried), 'cheng3' (steamed), or 'tng1' (soup) helps you decode any Penang hawker sign!",
        listOf(
            p("10_1", "char4", "chah", "炒", "Stir-fry", "Goreng", "Char3 Koay3 Teow2.", "Stir-fried flat rice noodles."),
            p("10_2", "pook3", "pook", "煲 / 滾", "Boil / simmer", "Rebus", "Pook3 tng1.", "Boil soup."),
            p("10_3", "chay1", "chay", "炊", "Steam", "Kukus", "Chay1 hoo2.", "Steamed fish."),
            p("10_4", "hang1", "hahng", "烘", "Grill / toast", "Bakar", "Hang1 loti1.", "Toasted bread.")
        ),
        QuizQuestion("What does 'char4' mean in 'Char Koay Teow'?", listOf("Steamed", "Stir-fried", "Boiled", "Raw"), 1, "'Char4/Char3' means stir-fried!")
    ),
    topic(
        11, "Countries", "Talk about where you are visiting from", TopicGroup.NATURE_WORLD,
        "Locals love asking visitors 'Lu tui3 toh4 lok3 lai2?' (Where are you from?).",
        listOf(
            p("11_1", "Ma4 Lai2 Si1 A3", "Mah-Lai-See-Ah", "馬來西亞", "Malaysia", "Malaysia", "Wa1 ti3 Ma4 Lai2 Si1 A3.", "I am in Malaysia."),
            p("11_2", "Sin1 Ka1 Por1", "Seen-Kah-Poh", "新加坡", "Singapore", "Singapura", "Sin1 Ka1 Por1 lang2.", "Singaporean."),
            p("11_3", "Eng1 Kok3", "Eng-Kok", "英國", "United Kingdom", "United Kingdom", "Wa1 tui3 Eng1 Kok3 lai2.", "I come from the UK."),
            p("11_4", "Ji3 Pun4", "Jee-Poon", "日本", "Japan", "Jepun", "Ji3 Pun4 chye3.", "Japanese food.")
        ),
        QuizQuestion("How do you say 'Japan' in Penang Hokkien?", listOf("Ji3 Pun4", "Tiong1 Kok3", "Tai2 Wan2", "Bi4 Kok3"), 0, "'Ji3 Pun4' is Japan in Hokkien.")
    ),
    topic(
        12, "Crazy in Penang Hokkien", "Expressive Penang slang for wild or eccentric", TopicGroup.PEOPLE_CULTURE,
        "Penangites use playful words like 'siaw4' or Malay-borrowed 'gi1 la1' with friends!",
        listOf(
            p("12_1", "siaw4", "syow", "瘋", "Crazy / silly (friendly)", "Gila", "Lu1 siaw4 ah3!", "You're crazy!"),
            p("12_2", "gi1 la1", "gee-lah", "神經", "Crazy (from Malay gila)", "Gila", "Gi1 la1 eh2 ho2 jiak4!", "Insanely delicious!"),
            p("12_3", "bo3 tak3 kang1", "boh-tahk-kahng", "無端端", "Senseless / for no reason", "Tak tentu pasal", "Mai4 kong4 bo3 tak3 kang1 eh2 wa3.", "Don't talk nonsense.")
        ),
        QuizQuestion("What does 'siaw4' mean in playful conversation?", listOf("Sleepy", "Crazy / silly", "Hungry", "Rich"), 1, "'Siaw4' is the classic Hokkien word for crazy.")
    ),
    topic(
        13, "Cuts of Pork", "Order bak kut teh & roast pork like a pro", TopicGroup.FOOD_MARKET,
        "Whether at a roast meat stall or bak kut teh shop, knowing cuts gets you the best bowl!",
        listOf(
            p("13_1", "sam1 chan3 bak3", "sahm-chahn-bahk", "三層肉", "Pork belly", "Daging babi tiga lapis", "Sam1 chan3 bak3 jin2 pui2.", "The pork belly is tender."),
            p("13_2", "pai2 kut3", "pai-koot", "排骨", "Pork ribs", "Tulang rusuk", "Pai2 kut3 tng1.", "Pork rib soup."),
            p("13_3", "sio1 bak3", "syoh-bahk", "燒肉", "Crispy roast pork", "Babi panggang", "Sio1 bak3 pui3.", "Roast pork rice.")
        ),
        QuizQuestion("What is 'sam1 chan3 bak3'?", listOf("Pork liver", "Three-layer pork belly", "Minced pork", "Pork bone"), 1, "'Sam1 chan3' literally means 'three layers'!")
    ),
    topic(
        14, "Durian Terms", "Bargain at Balik Pulau & Macalister stalls", TopicGroup.FOOD_MARKET,
        "Penang is famous for Balik Pulau durians like Musang King ('Mau1 San1 Ong2') and Black Thorn ('Or1 Chi3')!",
        listOf(
            p("14_1", "liu2 lian2", "lyoo-lyahn", "榴槤", "Durian", "Durian", "Penang liu2 lian2 te3 it1 ho2.", "Penang durian is number one."),
            p("14_2", "Or1 Chi3", "Oh-Chee", "黑刺", "Black Thorn durian", "Duri Hitam", "Or1 Chi3 jin2 tiam2.", "Black Thorn is rich & sweet."),
            p("14_3", "kor1 / kho2", "koh", "苦", "Bitter-sweet (prized taste)", "Pahit manis", "Kor1 kor1 tiam2 tiam2.", "Bitter-sweet creamy taste.")
        ),
        QuizQuestion("What does 'Or1 Chi3' mean?", listOf("Red Prawn", "Black Thorn", "Green Skin", "Golden Phoenix"), 1, "'Or1' is black and 'chi3' is thorn!")
    ),
    topic(
        15, "Dim Sum Dishes", "Morning yum cha in George Town", TopicGroup.FOOD_MARKET,
        "Even though dim sum is Cantonese in origin, Penang Hokkien speakers have their own local pronunciations.",
        listOf(
            p("15_1", "char1 sio1 pau1", "chah-syoh-pow", "叉燒包", "BBQ pork bun", "Pau char siew", "Nng3 liap3 char1 sio1 pau1.", "Two BBQ pork buns."),
            p("15_2", "lor1 mai2 kai1", "loh-mai-kai", "糯米雞", "Steamed glutinous rice with chicken", "Pulut ayam", "Lor1 mai2 kai1 ho2 jiak4.", "Glutinous rice chicken is tasty."),
            p("15_3", "tey2", "tay", "茶", "Tea", "Teh", "Lim1 tey2.", "Drink tea.")
        ),
        QuizQuestion("How do you say 'drink tea' in Penang Hokkien?", listOf("Lim1 tey2", "Jiak4 png3", "Char3 mee2", "Lim1 kopi1"), 0, "'Lim1' means drink and 'tey2' means tea.")
    ),
    topic(
        16, "Emotional States", "Share feelings with Penang friends", TopicGroup.PEOPLE_CULTURE,
        "Show warmth with 'hwa1 hee4' (happy) or empathy with 'kan1 khor4' (hard/exhausted).",
        listOf(
            p("16_1", "hwa1 hee4", "hwah-hee", "歡喜", "Happy / delighted", "Gembira", "Wa1 jin2 hwa1 hee4.", "I am very happy."),
            p("16_2", "kia1", "kyah", "驚", "Scared / afraid", "Takut", "M1 bian4 kia1.", "Don't be afraid."),
            p("16_3", "siong1 sim1", "syong-seem", "傷心", "Sad / heartbroken", "Sedih", "Mai4 siong1 sim1.", "Don't be sad."),
            p("16_4", "siu3 khee3", "syoo-kee", "受氣", "Angry", "Marah", "Yi1 siu3 khee3 liau4.", "He got angry.")
        ),
        QuizQuestion("What does 'hwa1 hee4' express?", listOf("Anger", "Happiness", "Hunger", "Sleepiness"), 1, "'Hwa1 hee4' means joyful or happy!")
    ),
    topic(
        17, "English Loanwords", "Unique Straits English words in Hokkien", TopicGroup.ESSENTIALS,
        "Penang Hokkien seamlessly blends English words like 'pasai' (pass by / because), 'taksi' (taxi), and 'stamp'!",
        listOf(
            p("17_1", "pa1 sai1", "pah-sai", "因為 / 經過", "Because / pass by", "Sebab / lalu", "Pa1 sai1 lok3 hor3.", "Because it's raining."),
            p("17_2", "tek1 si1", "tek-see", "的士", "Taxi", "Teksi", "Chey3 tek1 si1.", "Take a taxi."),
            p("17_3", "lek1 cha1", "lek-chah", "講座 / 訓話", "Lecture / scold", "Ceramah / marah", "Kena1 lek1 cha1.", "Got lectured.")
        ),
        QuizQuestion("Penang Hokkien borrows many everyday words from which languages?", listOf("Only Japanese", "Malay and English", "Only French", "Only Thai"), 1, "Penang's multicultural port history shaped its Hokkien with Malay and English loanwords.")
    ),
    topic(
        18, "English Loanwords via Malay", "Words that traveled English → Malay → Hokkien", TopicGroup.ESSENTIALS,
        "Words like 'polis' (police), 'bas' (bus), and 'pos ofis' entered Hokkien through Bahasa Melayu!",
        listOf(
            p("18_1", "po1 lis1", "poh-lees", "警察", "Police", "Polis", "Po1 lis1 kio3.", "Police station."),
            p("18_2", "bas1", "bahs", "巴士", "Bus", "Bas", "Tan4 bas1.", "Wait for the bus."),
            p("18_3", "ti1 ket1", "tee-ket", "票", "Ticket", "Tiket", "Bay4 ti1 ket1.", "Buy a ticket.")
        ),
        QuizQuestion("What is 'tan4 bas1'?", listOf("Drive a car", "Wait for the bus", "Wash dishes", "Buy fruit"), 1, "'Tan4' means wait and 'bas1' is bus.")
    ),
    topic(
        19, "Entertainment Terms", "Cinema, music, and night life", TopicGroup.PEOPLE_CULTURE,
        "Heading to a show or night market busking? Use 'khwa3 hee3' (watch a movie/show).",
        listOf(
            p("19_1", "khwa3 hee3", "kwah-hee", "看戲", "Watch a movie / show", "Tengok wayang", "Am3 mee2 khee3 khwa3 hee3.", "Go watch a movie tonight."),
            p("19_2", "chiong3 kua1", "chyong-kwah", "唱歌", "Sing a song", "Menyanyi", "Wa1 ai3 chiong3 kua1.", "I like to sing."),
            p("19_3", "sng4", "sng", "玩", "Play / hang out", "Main / lepak", "Khee3 sng4.", "Go out for fun.")
        ),
        QuizQuestion("What does 'khee3 sng4' mean?", listOf("Go to sleep", "Go out to have fun", "Go to work", "Go to hospital"), 1, "'Sng4' means play or enjoy yourself!")
    ),
    topic(
        20, "Family Members", "Address elders respectfully in Penang", TopicGroup.PEOPLE_CULTURE,
        "Calling older vendors 'A1 Pek3' (Uncle) or 'A1 Chi4' (Big Sister) earns instant smiles!",
        listOf(
            p("20_1", "a1 pah1 / lau3 pay3", "ah-pah", "阿爸", "Father / Dad", "Ayah", "Wa1 eh2 a1 pah1.", "My father."),
            p("20_2", "a1 mah4 / lau3 bu4", "ah-mah", "阿媽 / 媽媽", "Grandma / Mum", "Nenek / Ibu", "A1 mah4 jin2 ching1 chiat3.", "Grandma is very kind."),
            p("20_3", "a1 kor1", "ah-koh", "阿哥", "Older brother", "Abang", "A1 kor1, cit1 eh2 kui4 lui1?", "Brother, how much is this?"),
            p("20_4", "a1 chi4", "ah-chee", "阿姐", "Older sister", "Kakak", "A1 chi4, m1 goi1!", "Sister, thank you!")
        ),
        QuizQuestion("How should a visitor politely address an older male hawker?", listOf("A1 Pek3 / A1 Kor1", "Siaw4", "Kia1", "Niau1"), 0, "'A1 Pek3' (Uncle) or 'A1 Kor1' (Brother) is warm and polite.")
    ),
    topic(
        21, "Festivals", "CNY, Chap Goh Meh, Thaipusam & Phor Thor", TopicGroup.PEOPLE_CULTURE,
        "Penang celebrates Chinese New Year, Ninth Day Jade Emperor birthday ('Thi1 Kong1 Se1'), and Hungry Ghost Festival ('Phor4 Thor3').",
        listOf(
            p("21_1", "Kuo3 Ni2", "Kwoh-Nee", "過年", "Chinese New Year", "Tahun Baru Cina", "Kiong1 Hee4 Huat1 Chai2!", "Wishing you prosperity!"),
            p("21_2", "Chap3 Gor3 Mee2", "Chahp-Goh-May", "十五暝", "Chap Goh Meh (15th night)", "Cap Goh Mei", "Chap3 Gor3 Mee2 tim3 kam1.", "Tossing oranges on Chap Goh Meh."),
            p("21_3", "Thi1 Kong1 Se1", "Tee-Kong-Say", "天公誕", "Jade Emperor's Birthday", "Hari Jadi Maharaja Jed", "Bai3 Thi1 Kong1.", "Pray to the Jade Emperor.")
        ),
        QuizQuestion("What does 'Chap3 Gor3 Mee2' literally mean?", listOf("First morning", "Fifteenth night", "Mid-autumn", "Dragon boat"), 1, "'Chap3 Gor3' is 15 and 'Mee2' is night!")
    ),
    topic(
        22, "Financial Terms", "Prices, change, and paying at stalls", TopicGroup.ESSENTIALS,
        "Master 'kui4 lui1?' (how much?) and 'lui1' (money) before hitting Penang street food!",
        listOf(
            p("22_1", "kui4 lui1?", "kwee-lwee", "幾多錢?", "How much money?", "Berapa ringgit?", "Cit1 pua2 kui4 lui1?", "How much is one plate?"),
            p("22_2", "chiau3 lui1", "chyow-lwee", "找錢", "Give change", "Baki wang", "Chiau3 lui1 hor3 lu1.", "Here is your change."),
            p("22_3", "siok3 / phi2", "syok / pee", "便宜", "Cheap", "Murah", "Jin2 siok3!", "Very cheap!"),
            p("22_4", "kui3", "kwee", "貴", "Expensive", "Mahal", "Boh2 kui3 lah3.", "Not expensive.")
        ),
        QuizQuestion("How do you ask 'How much is this?' at a stall?", listOf("Jiak4 pah3 boey2?", "Cit1 eh2 kui4 lui1?", "Wa1 bo1 lui1", "Ho2 jiak4"), 1, "'Cit1 eh2 kui4 lui1?' asks the price.")
    ),
    topic(
        23, "Flowers", "Tropical blooms around the Botanical Gardens", TopicGroup.NATURE_WORLD,
        "Penang's island flower heritage includes frangipani, hibiscus ('bunga raya'), and jasmine.",
        listOf(
            p("23_1", "huey1", "hway", "花", "Flower", "Bunga", "Huey1 jin2 sui4.", "The flower is very pretty."),
            p("23_2", "chui3 koo1 huey1", "chwee-koo-hway", "水蓮 / 蓮花", "Lotus", "Teratai", "Kek3 Lok3 Si3 eh2 chui3 koo1 huey1.", "Lotus at Kek Lok Si.")
        ),
        QuizQuestion("What is the Hokkien word for 'flower'?", listOf("Huey1", "Chiew3", "Chau4", "Hioh3"), 0, "'Huey1' means flower.")
    ),
    topic(
        24, "Food in Penang Hokkien", "Essential food & ordering phrases", TopicGroup.FOOD_MARKET,
        "The unofficial Penang greeting is 'Jiak4 pah3 boey2?' — literally 'Have you eaten full yet?'",
        listOf(
            p("24_1", "Jiak4 pah3 boey2?", "Jyahk pah bway", "食飽未?", "Have you eaten yet?", "Sudah makan?", "Jiak4 pah3 liau4!", "Already eaten!"),
            p("24_2", "Ho2 jiak4!", "Hoh jyahk", "好食!", "Delicious!", "Sedap!", "Char3 Koay3 Teow2 jin2 ho2 jiak4!", "Char Koay Teow is super delicious!"),
            p("24_3", "ta1 pau1", "tah-pow", "打包", "Takeaway / pack to go", "Bungkus", "A1 chi4, wa1 ai3 ta1 pau1.", "Sister, I want takeaway."),
            p("24_4", "mai4 hiam1", "mai hyahm", "莫薟", "Not spicy please", "Tak mahu pedas", "Mai4 hiam1, m1 goi1.", "Not spicy, please.")
        ),
        QuizQuestion("How do you ask for takeaway at a Penang hawker stall?", listOf("Ta1 pau1", "Jiak4 toh1", "Mai4 hiam1", "Kopi1 O1"), 0, "'Ta1 pau1' means pack to go!")
    ),
    topic(
        25, "Fruits", "Rambutan, mangosteen, mango & tropical favorites", TopicGroup.FOOD_MARKET,
        "Chowrasta Market is full of 'kuey4 chi4' (fruits) like 'ang2 mo3 tan1' (rambutan)!",
        listOf(
            p("25_1", "ang2 mo3 tan1", "ahng-moh-tahn", "紅毛丹", "Rambutan", "Rambutan", "Ang2 mo3 tan1 jin2 tiam2.", "Rambutan is very sweet."),
            p("25_2", "mng1 kuo4", "mng-kwoh", "芒果", "Mango", "Mangga", "Chai3 mng1 kuo4.", "Pickled mango."),
            p("25_3", "kin1 cheo1", "keen-chyoh", "香蕉", "Banana", "Pisang", "Chay3 kin1 cheo1.", "Fried banana fritters."),
            p("25_4", "or1 liu2", "oh-lyoo", "山竹", "Mangosteen", "Manggis", "Or1 liu2 jin2 tiam2.", "Mangosteen is very sweet.")
        ),
        QuizQuestion("What does 'ang2 mo3 tan1' mean?", listOf("Watermelon", "Rambutan", "Papaya", "Pineapple"), 1, "'Ang2 mo3' means red-haired — referring to rambutan's hairs!")
    ),
    topic(
        26, "Funeral Terms", "Understanding clan traditions & respect", TopicGroup.PEOPLE_CULTURE,
        "Passing a traditional Hokkien procession on Penang streets? Here are respectful terms to recognize.",
        listOf(
            p("26_1", "peh3 su3", "peh-soo", "白事", "Funeral affairs", "Urusan pengebumian", "Peh3 su3 tng2.", "Funeral parlor."),
            p("26_2", "kio3 sin1", "kyoh-seen", "孝順", "Filial respect", "Taat kepada ibu bapa", "Kio3 sin1 eh2 kia4.", "Filial child.")
        ),
        QuizQuestion("Why is a funeral traditionally called 'peh3 su3'?", listOf("White affairs (mourning color)", "Red affairs", "Night affairs", "Sea affairs"), 0, "'Peh3' means white, the traditional color of mourning.")
    )
)

internal fun topic(
    id: Int,
    title: String,
    subtitle: String,
    group: TopicGroup,
    culturalTip: String,
    phrases: List<HokkienPhrase>,
    quiz: QuizQuestion,
    isLessonPath: Boolean = false
): HokkienTopic = HokkienTopic(
    id = id,
    title = title,
    subtitle = subtitle,
    group = group,
    isLessonPath = isLessonPath,
    culturalTip = culturalTip,
    phrases = phrases,
    quiz = quiz
)

internal fun p(
    id: String,
    taiji: String,
    phonetic: String,
    hanzi: String,
    english: String,
    malay: String,
    exampleHokkien: String,
    exampleEnglish: String
): HokkienPhrase = HokkienPhrase(
    id = id,
    taiji = taiji,
    phonetic = phonetic,
    hanzi = hanzi,
    english = english,
    malay = malay,
    exampleHokkien = exampleHokkien,
    exampleEnglish = exampleEnglish
)
