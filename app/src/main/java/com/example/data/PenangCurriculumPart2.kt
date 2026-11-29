package com.example.data

import com.example.model.HokkienTopic
import com.example.model.QuizQuestion
import com.example.model.TopicGroup

internal fun curriculumTopicsPart2(): List<HokkienTopic> = listOf(
    topic(
        27, "Grammatical Terms", "Sentence particles, negation & aspect markers", TopicGroup.ESSENTIALS,
        "Master 'bo2' (don't have), 'm1' (not), 'liau4' (already), and 'eh2' (possessive) — the backbone of Penang Hokkien!",
        listOf(
            p("27_1", "bo2", "boh", "無", "Do not have / none", "Tiada", "Wa1 bo2 lui1.", "I have no money."),
            p("27_2", "m1", "mm", "毋", "Not / don't want", "Tidak / tak mahu", "Wa1 m1 khee3.", "I am not going."),
            p("27_3", "liau4", "lyow", "了", "Already / completed", "Sudah", "Jiak4 liau4.", "Already ate."),
            p("27_4", "eh2", "ay", "的", "Possessive ('s)", "Punya", "Wa1 eh2 chu3.", "My house.")
        ),
        QuizQuestion("Which word means 'do not have / none'?", listOf("Liau4", "Bo2", "Eh2", "Jin2"), 1, "'Bo2' (or boh) means don't have / none.")
    ),
    topic(
        28, "Groceries", "Rice, oil, soy sauce & daily essentials", TopicGroup.FOOD_MARKET,
        "Useful inside mini-markets and sundry shops ('chap3 huey3 tiam3').",
        listOf(
            p("28_1", "bee4", "bee", "米", "Uncooked rice", "Beras", "Bay4 cit1 pau1 bee4.", "Buy one bag of rice."),
            p("28_2", "tau3 yew2", "tow-yoo", "豆油", "Soy sauce", "Kicap", "Lok3 tam3 por3 tau3 yew2.", "Add a little soy sauce."),
            p("28_3", "iam2", "yahm", "鹽", "Salt", "Garam", "Kia2 iam2.", "Salty."),
            p("28_4", "thng2", "tng", "糖", "Sugar", "Gula", "Mai4 lok3 thng2.", "Don't add sugar.")
        ),
        QuizQuestion("What is 'tau3 yew2'?", listOf("Sugar", "Soy sauce", "Cooking oil", "Vinegar"), 1, "'Tau3 yew2' is soy sauce in Hokkien!")
    ),
    topic(
        29, "Herbs and Spices", "Belacan, lemongrass, galangal & star anise", TopicGroup.FOOD_MARKET,
        "Penang Nyonya cuisine relies on aromatic spices ('rempah') shared across Hokkien and Malay kitchens.",
        listOf(
            p("29_1", "bua1 la1 chan1", "bwah-lah-chahn", "峇拉煎", "Shrimp paste (Belacan)", "Belacan", "Hiam1 cheo1 bua1 la1 chan1.", "Spicy sambal belacan."),
            p("29_2", "suan3 thau2", "swan-tow", "蒜頭", "Garlic", "Bawang putih", "Phang1 suan3 thau2.", "Fragrant garlic."),
            p("29_3", "kiu1", "kyoo", "薑", "Ginger", "Halia", "Kiu1 bu4 ah3.", "Ginger duck.")
        ),
        QuizQuestion("What is 'suan3 thau2'?", listOf("Chili", "Garlic", "Ginger", "Pepper"), 1, "'Suan3 thau2' is garlic!")
    ),
    topic(
        30, "Idioms", "Colourful Penang Hokkien sayings", TopicGroup.PEOPLE_CULTURE,
        "Drop a Penang idiom in conversation and watch locals light up with surprise!",
        listOf(
            p("30_1", "Ai3 pia3 chia3 eh3 ia2", "Ai pyah chyah ay yah", "愛拚才會贏", "Strive hard to win", "Berusaha baru berjaya", "Penang lang2 ai3 pia3!", "Penangites work hard to win!"),
            p("30_2", "Chit1 ki1 chiu4 bo2 thang1 phah4", "Cheek kee chyoo boh tahng pah", "一隻手無通拍", "One hand cannot clap", "Bertepuk sebelah tangan", "Need teamwork.", "It takes two to cooperate.")
        ),
        QuizQuestion("What does 'Ai3 pia3 chia3 eh3 ia2' encourage?", listOf("Taking a nap", "Working hard to succeed", "Eating slowly", "Saving water"), 1, "It's the beloved Hokkien motto: only by striving will you win!")
    ),
    topic(
        31, "Job Terms", "Work, office, business & salary", TopicGroup.PEOPLE_CULTURE,
        "Talking about daily work ('thak3 kang1' / 'chor3 kang1') in Penang.",
        listOf(
            p("31_1", "chor3 kang1", "choh-kahng", "做工", "Work / have a job", "Bekerja", "Lu1 ti3 toh4 lok3 chor3 kang1?", "Where do you work?"),
            p("31_2", "thau2 kay1", "tow-kay", "頭家", "Boss / shop owner", "Bos / tauke", "Thau2 kay1, mai4 liao4!", "Boss, time to pay!"),
            p("31_3", "sin1 sui4", "seen-swee", "薪水", "Salary", "Gaji", "Kha1 sin1 sui4.", "Collect salary.")
        ),
        QuizQuestion("Who is the 'thau2 kay1' (tauke)?", listOf("Customer", "Boss / owner", "Waiter", "Driver"), 1, "'Thau2 kay1' became 'tauke' across Malaysia!")
    ),
    topic(
        32, "Jokes in Penang Hokkien", "Wordplay, puns & Penang humour", TopicGroup.PEOPLE_CULTURE,
        "Penangites love cheeky bilingual puns mixing Hokkien, Malay, and English!",
        listOf(
            p("32_1", "Bo1 pian3 lah3!", "Boh pyahn lah", "無變啦!", "No choice / what to do!", "Tiada pilihan lah!", "Hor3 tua3, bo1 pian3 lah3.", "Heavy rain, no choice lah!"),
            p("32_2", "Jiak4 liau4 kong4!", "Jyahk lyow kong", "食了講!", "Eat first, talk later!", "Makan dulu baru cakap!", "Mai4 chek3, jiak4 liau4 kong4!", "Don't worry, eat first!")
        ),
        QuizQuestion("What does 'Jiak4 liau4 kong4!' mean?", listOf("Eat first, talk later", "Pay before eating", "No food left", "Speak softly"), 0, "A classic Penang attitude towards good food!")
    ),
    topic(
        33, "Local Dishes", "Char Koay Teow, Hokkien Mee, Laksa & Cendol", TopicGroup.FOOD_MARKET,
        "Note: In Penang, 'Hokkien Mee' is rich prawn noodle soup, whereas in KL it's dark soy noodles!",
        listOf(
            p("33_1", "Char3 Koay3 Teow2", "Chah Kway Tyow", "炒粿條", "Wok-fried flat rice noodles", "Char Koay Teow", "Ka1 ah1 nng3!", "Add duck egg!"),
            p("33_2", "Hok1 Kian3 Mee2", "Hok-Kyahn Mee", "福建麵", "Penang Prawn Mee", "Mi Udang Penang", "Cit1 ua4 Hok1 Kian3 Mee2.", "One bowl of Penang Hokkien Mee."),
            p("33_3", "A1 Sam1 Lak1 Sa1", "Ah-Sahm Lahk-Sah", "亞參叻沙", "Penang Assam Laksa", "Asam Laksa", "A1 Sam1 Lak1 Sa1 jin2 sng1 hiam1.", "Assam Laksa is tangy & spicy."),
            p("33_4", "Oh1 Chien1", "Oh-Chyahn", "蠔煎", "Crispy oyster omelette", "Telur tiram", "Oh1 Chien1 phang1 phang1.", "Oyster omelette smells amazing.")
        ),
        QuizQuestion("What is 'Hokkien Mee' in Penang?", listOf("Dry wanton noodles", "Rich spicy prawn noodle soup", "Cold soba", "Beef porridge"), 1, "Penang Hokkien Mee is the famous prawn & pork broth noodle soup!")
    ),
    topic(
        34, "Mammals", "Bats, cows, monkeys & island wildlife", TopicGroup.NATURE_WORLD,
        "Spot dusky leaf monkeys near Penang National Park or water buffalo in Balik Pulau.",
        listOf(
            p("34_1", "kau3", "kow", "猴", "Monkey", "Monyet", "Kau3 ti3 Penang Hill.", "Monkeys on Penang Hill."),
            p("34_2", "goo2", "goo", "牛", "Cow / buffalo", "Lembu", "Goo2 ni2.", "Cow's milk."),
            p("34_3", "ti1", "tee", "豬", "Pig", "Babi", "Ti1 bak3.", "Pork.")
        ),
        QuizQuestion("Which word means 'milk' (literally cow's milk)?", listOf("Goo2 ni2", "Kau3", "Cheau4", "Hoo2"), 0, "'Goo2' is cow and 'ni2' is milk.")
    ),
    topic(
        35, "Metals", "Gold, silver, iron & pewter heritage", TopicGroup.NATURE_WORLD,
        "Goldsmith shops along Campbell Street & Pitt Street use 'kim1' (gold) and 'gin2' (silver).",
        listOf(
            p("35_1", "kim1", "keem", "金", "Gold", "Emas", "Kim1 chiu4 chi4.", "Gold ring."),
            p("35_2", "gin2", "geen", "銀", "Silver", "Perak", "Gin2 lui1.", "Silver coin."),
            p("35_3", "thih3", "teeh", "鐵", "Iron / steel", "Besi", "Thih3 mng2.", "Iron gate.")
        ),
        QuizQuestion("What does 'kim1' mean in Penang Hokkien?", listOf("Iron", "Gold", "Copper", "Wood"), 1, "'Kim1' means gold — as in 'kim1 chua4' (gold paper)!")
    ),
    topic(
        36, "Occupations", "Hawkers, doctors, drivers & teachers", TopicGroup.PEOPLE_CULTURE,
        "Respectful titles for everyday folks you meet around George Town.",
        listOf(
            p("36_1", "lor1 kun1 / yi1 seng1", "loh-koon", "醫生", "Doctor (from Malay 'dukun')", "Doktor", "Khee3 khwa3 lor1 kun1.", "Go see a doctor."),
            p("36_2", "lau3 su1", "low-soo", "老師", "Teacher", "Cikgu", "Lau3 su1 ho2.", "Hello teacher."),
            p("36_3", "sai4 chia1 eh2", "sai-chyah-ay", "司機", "Driver", "Pemandu", "Grab sai4 chia1 eh2.", "Grab driver.")
        ),
        QuizQuestion("Where does the Penang Hokkien word 'lor1 kun1' (doctor) come from?", listOf("French", "Malay 'dukun'", "Portuguese", "Japanese"), 1, "Penang Hokkien adapted Malay 'dukun' into 'lor1 kun1' for doctor!")
    ),
    topic(
        37, "Parts of the House", "Five-foot way, airwell, roof & kitchen", TopicGroup.HOME_LIFE,
        "Penang's famous covered walkway in front of shophouses is the 'ngor3 kha1 kee1' (five-foot way)!",
        listOf(
            p("37_1", "ngor3 kha1 kee1", "ngoh-kah-kee", "五腳基", "Five-foot way walkway", "Kaki lima", "Kia2 ti3 ngor3 kha1 kee1.", "Walk along the five-foot way."),
            p("37_2", "thiau1", "tyow", "廳", "Living hall", "Ruang tamu", "Chay3 ti3 thiau1.", "Sit in the living hall."),
            p("37_3", "chau3 kha1", "chow-kah", "灶腳", "Kitchen", "Dapur", "Chau3 kha1 ti3 au3 bin3.", "The kitchen is at the back.")
        ),
        QuizQuestion("What is a 'ngor3 kha1 kee1' in Penang architecture?", listOf("Roof garden", "Covered five-foot way sidewalk", "Basement", "Balcony"), 1, "'Ngor3' (five) + 'kha1' (foot) + 'kee1' (base) = Kaki lima!")
    ),
    topic(
        38, "Penang Place Names", "Kek Lok Si, Gurney Drive, Komtar & Chowrasta", TopicGroup.PENANG_PLACES,
        "Say these famous landmarks the way Penang taxi and Grab drivers understand immediately!",
        listOf(
            p("38_1", "Sin1 Kuan1 Ah1", "Seen-Kwan-Ah", "新關仔角", "Gurney Drive", "Persiaran Gurney", "Khee3 Sin1 Kuan1 Ah1 jiak4!", "Go eat at Gurney Drive!"),
            p("38_2", "Seng1 Kee2 Sua1", "Seng-Kee-Swah", "升旗山", "Penang Hill", "Bukit Bendera", "Chey3 chia1 chiang3 Seng1 Kee2 Sua1.", "Ride up Penang Hill."),
            p("38_3", "Kom3 Tar4", "Kom-Tah", "光大", "KOMTAR Tower", "KOMTAR", "Kom3 Tar4 ti3 Poh1 Cheng2.", "KOMTAR is in town.")
        ),
        QuizQuestion("What is 'Seng1 Kee2 Sua1'?", listOf("Penang Bridge", "Penang Hill", "Batu Ferringhi", "Clan Jetty"), 1, "'Seng1 Kee2 Sua1' literally means Flag-Raising Hill (Bukit Bendera)!")
    ),
    topic(
        39, "Penang Street Names", "Lebuh Chulia, Armenian Street & Campbell Street", TopicGroup.PENANG_PLACES,
        "Many Penang streets have historic Hokkien names completely different from their English signboards!",
        listOf(
            p("39_1", "Phah4 Thang2 Kay1", "Pah-Tahng-Kay", "打銅仔街", "Armenian Street (Coppersmith St.)", "Lebuh Armenian", "Phah4 Thang2 Kay1 eh2 piah3 wa3.", "Armenian Street murals."),
            p("39_2", "Goo2 Kan1 Tang2", "Goo-Kahn-Tahng", "牛干冬", "Chulia Street", "Lebuh Chulia", "Goo2 Kan1 Tang2 am3 mee2 jin2 lau3 jiat3.", "Chulia Street is lively at night."),
            p("39_3", "Sin1 Kay1", "Seen-Kay", "新街", "Campbell Street", "Lebuh Campbell", "Khee3 Sin1 Kay1 bay4 koay4.", "Buy kueh at Campbell Street.")
        ),
        QuizQuestion("Which famous mural street is known in Hokkien as 'Phah4 Thang2 Kay1'?", listOf("Chulia Street", "Armenian Street", "Beach Street", "Love Lane"), 1, "'Phah4 Thang2 Kay1' means Coppersmith Street — Armenian Street!")
    ),
    topic(
        40, "Places in Penang", "Markets, jetties, beaches & bridges", TopicGroup.PENANG_PLACES,
        "Explore 'Sin1 Kio2' (Weld Quay / Clan Jetties) and 'Penang Hai4 Kio2' (Penang Bridge).",
        listOf(
            p("40_1", "Sin1 Kio2", "Seen-Kyoh", "姓氏橋", "Clan Jetties", "Jeti Clan", "Chew2 Kio2 jin2 sui4.", "Chew Jetty is beautiful."),
            p("40_2", "Hai4 Ki1", "Hai-Kee", "海墘", "Seaside / Esplanade", "Tepi pantai", "Hai4 ki1 eh2 hong1 jin2 liang2.", "The sea breeze is cool."),
            p("40_3", "Toa3 Kio2", "Twah-Kyoh", "大橋", "Penang Bridge", "Jambatan Pulau Pinang", "Kuo3 Toa3 Kio2.", "Cross the Penang Bridge.")
        ),
        QuizQuestion("What does 'Hai4 Ki1' mean?", listOf("Mountain peak", "Seaside / waterfront", "Bus terminal", "Shopping mall"), 1, "'Hai4' is sea and 'ki1' is edge/side!")
    ),
    topic(
        41, "Places in China", "Ancestral Min Nan roots of Penang Hokkien", TopicGroup.NATURE_WORLD,
        "Penang Hokkien traces its roots primarily to Zhangzhou ('Chiang1 Chiu1') and Quanzhou ('Chuan2 Chiu1') in Fujian!",
        listOf(
            p("41_1", "Hok1 Kian3", "Hok-Kyahn", "福建", "Fujian Province", "Wilayah Fujian", "Penang Hokkien tui3 Hok1 Kian3 lai2.", "Penang Hokkien came from Fujian."),
            p("41_2", "Chiang1 Chiu1", "Chyahng-Chyoo", "漳州", "Zhangzhou", "Zhangzhou", "Penang accent resembles Chiang1 Chiu1.", "Close to Zhangzhou accent."),
            p("41_3", "E2 Mng2", "Ay-Mng", "廈門", "Xiamen (Amoy)", "Xiamen", "E2 Mng2 wa3.", "Amoy Hokkien speech.")
        ),
        QuizQuestion("Which Fujian city's accent most influenced Penang Hokkien?", listOf("Beijing", "Zhangzhou (Chiang1 Chiu1)", "Chengdu", "Harbin"), 1, "Penang Hokkien is rooted in Southern Zhangzhou Min Nan!")
    ),
    topic(
        42, "Plants", "Bamboo, ferns, pandan & tropical greenery", TopicGroup.NATURE_WORLD,
        "Pandan leaves ('pan1 tan1 hioh3') give Nyonya kueh its signature green colour and aroma.",
        listOf(
            p("42_1", "tek3", "tek", "竹", "Bamboo", "Buluh", "Tek3 na2.", "Bamboo basket."),
            p("42_2", "pan1 tan1 hioh3", "pahn-tahn-hyoh", "班蘭葉", "Pandan leaf", "Daun pandan", "Pan1 tan1 koay4.", "Pandan kueh."),
            p("42_3", "chhau4", "chow", "草", "Grass / herbs", "Rumput", "Cheng1 chhau4.", "Green grass.")
        ),
        QuizQuestion("What does 'hioh3' mean in 'pan1 tan1 hioh3'?", listOf("Root", "Leaf", "Seed", "Bark"), 1, "'Hioh3' means leaf!")
    ),
    topic(
        43, "Phrases for Doctors", "Explain symptoms clearly at a Penang clinic", TopicGroup.HOME_LIFE,
        "Practical sentences if you ever feel unwell while traveling in Penang.",
        listOf(
            p("43_1", "Wa1 beh3 song4 khoi3.", "Wah bay song kway", "我𣍐爽快。", "I am not feeling well.", "Saya tak sihat.", "Lor1 kun1, wa1 beh3 song4 khoi3.", "Doctor, I'm feeling unwell."),
            p("43_2", "Wa1 pak1 tor4 thia3.", "Wah pahk-toh tyah", "我腹肚痛。", "I have a stomachache.", "Perut saya sakit.", "Chiam2 jiak4 liau4 pak1 tor4 thia3.", "Stomach hurts after eating."),
            p("43_3", "Wa1 ai3 yok3.", "Wah ai yok", "我愛藥。", "I need medicine.", "Saya perlukan ubat.", "Cit1 eh2 yok3 an4 chua4 jiak4?", "How do I take this medicine?")
        ),
        QuizQuestion("What does 'Wa1 beh3 song4 khoi3' mean?", listOf("I am very hungry", "I am not feeling well", "I am lost", "I am happy"), 1, "'Beh3 song4 khoi3' means feeling unwell or uncomfortable.")
    ),
    topic(
        44, "Printed Matter", "Books, newspapers, menus & receipts", TopicGroup.HOME_LIFE,
        "Handy at Penang's historic bookshops or when asking for a menu or receipt.",
        listOf(
            p("44_1", "chu1 / chheh3", "cheh", "冊", "Book", "Buku", "Thak3 chheh3.", "Read a book."),
            p("44_2", "por3 chua4", "poh-chwah", "報紙", "Newspaper", "Surat khabar", "Khwa3 por3 chua4.", "Read the newspaper."),
            p("44_3", "chye3 tuan1", "chye-twan", "菜單", "Menu", "Menu", "Hor3 wa1 khwa3 chye3 tuan1.", "Let me see the menu.")
        ),
        QuizQuestion("How do you say 'book' in Penang Hokkien?", listOf("Chheh3", "Chua4", "Pia1", "Kiam2"), 0, "'Chheh3' is the classic Hokkien word for book.")
    ),
    topic(
        45, "Reptiles", "House geckos, snakes & turtles", TopicGroup.NATURE_WORLD,
        "Spot the Kek Lok Si Liberation Pond turtles ('koo1') or friendly house geckos ('sin1 siu1')!",
        listOf(
            p("45_1", "koo1", "koo", "龜", "Tortoise / turtle", "Kura-kura", "Kek3 Lok3 Si3 eh2 koo1.", "Turtles at Kek Lok Si."),
            p("45_2", "chua2", "chwah", "蛇", "Snake", "Ular", "Chua2 bio3.", "Penang Snake Temple!"),
            p("45_3", "sin1 siu1", "seen-syoo", "壁虎", "House gecko", "Cicak", "Sin1 siu1 ti3 piah3.", "Gecko on the wall.")
        ),
        QuizQuestion("What is Penang's famous 'Chua2 Bio3'?", listOf("Butterfly Farm", "Snake Temple", "Bird Park", "Spice Garden"), 1, "'Chua2' is snake and 'bio3' is temple — Bayan Lepas Snake Temple!")
    ),
    topic(
        46, "Rhyming Couplets", "Auspicious couplets on Penang shophouse doors", TopicGroup.PEOPLE_CULTURE,
        "Look above George Town doorways for red paper banners ('tui3 lian2') and auspicious phrases!",
        listOf(
            p("46_1", "Tui3 Lian2", "Twee-Lyahn", "對聯", "Rhyming door couplets", "Kain rentang tuah", "Tah1 tui3 lian2.", "Paste auspicious couplets."),
            p("46_2", "Huat1 Ah3!", "Hwaht ah", "發啊!", "Prosperity!", "Maju!", "Huat1 ah3, ong3 ah3!", "Prosper and flourish!")
        ),
        QuizQuestion("What are 'Tui3 Lian2' pasted on Penang shophouse doorways?", listOf("Parking tickets", "Auspicious rhyming couplets", "Menus", "Street maps"), 1, "Red paper couplets bring blessings for the New Year and home.")
    ),
    topic(
        47, "Speaking with Numbers", "Numbers 1-10 + counting money & portions", TopicGroup.ESSENTIALS,
        "Learn 1 to 10 in Penang Hokkien — essential for ordering portions and checking prices!",
        listOf(
            p("47_1", "cit3 / it1", "cheet", "一", "One", "Satu", "Cit3 pua2.", "One plate."),
            p("47_2", "nng3 / ji3", "nng", "二 / 兩", "Two", "Dua", "Nng3 puey1 kopi1.", "Two cups of coffee."),
            p("47_3", "sa1, si3, gor3", "sah, see, goh", "三四五", "Three, four, five", "Tiga, empat, lima", "Sa1 khoo1.", "Three ringgit."),
            p("47_4", "lak3, chit3, peh3, kau4, chap3", "lahk, cheet, peh, kow, chahp", "六七八九十", "Six, seven, eight, nine, ten", "Enam - Sepuluh", "Chap3 khoo1.", "Ten ringgit.")
        ),
        QuizQuestion("How do you say 'Two cups of coffee'?", listOf("Nng3 puey1 kopi1", "Sa1 puey1 kopi1", "Chap3 puey1 kopi1", "Cit3 puey1 kopi1"), 0, "'Nng3' is two when counting items!")
    ),
    topic(
        48, "Songs in Penang Hokkien", "Classic Hokkien melodies & karaoke favorites", TopicGroup.PEOPLE_CULTURE,
        "Walk past a Penang coffee shop or karaoke lounge and you'll hear beloved Hokkien classics.",
        listOf(
            p("48_1", "Hokkien kua1", "Hok-kyahn kwah", "福建歌", "Hokkien song", "Lagu Hokkien", "Chiong3 Hokkien kua1.", "Sing Hokkien songs."),
            p("48_2", "Gueh3 Niau2 Tai3 Pio4 Wa1 Eh2 Sim1", "Gweh Nyow...", "月亮代表我的心", "Classic love ballad", "Lagu cinta klasik", "Jin2 ho2 thia1!", "Very nice to listen to!")
        ),
        QuizQuestion("What does 'Jin2 ho2 thia1!' mean about a song?", listOf("Too loud", "Very nice to listen to", "Too fast", "Sad lyrics"), 1, "'Ho2 thia1' means pleasant to hear!")
    ),
    topic(
        49, "Streets in Penang", "How Penang streets are named: Kay, Lorong & Lebuh", TopicGroup.PENANG_PLACES,
        "In Penang Hokkien, 'Kay1' means street/road, 'Lor3' means lane, and 'Chye3 Chhee3' is market street!",
        listOf(
            p("49_1", "kay1 / lor3", "kay / loh", "街 / 路", "Street / Road", "Jalan / Lebuh", "Cit1 tiau2 kay1.", "This street."),
            p("49_2", "lor1 long2", "loh-long", "巷 / 弄", "Alley / Lane (from Malay lorong)", "Lorong", "Lor1 long2 lai3.", "Inside the lane."),
            p("49_3", "chhap3 ji3 lor3", "chahp-jee-loh", "十字路", "Crossroads / junction", "Simpang empat", "Ti3 chhap3 ji3 lor3.", "At the crossroads.")
        ),
        QuizQuestion("What is a 'lor1 long2'?", listOf("Highway", "Lane / alley (from Malay lorong)", "River", "Bridge"), 1, "Penang street signs use 'Lorong' and Hokkien speakers say 'lor1 long2'!")
    ),
    topic(
        50, "Street Names", "Decode historic George Town signboards", TopicGroup.PENANG_PLACES,
        "Walk George Town's UNESCO heritage zone knowing the colorful local nicknames of streets!",
        listOf(
            p("50_1", "Tho2 Khor3 Kay1", "Toh-Koh-Kay", "土庫街", "Beach Street (Warehouse St.)", "Lebuh Pantai", "Tho2 Khor3 Kay1 eh2 bank.", "Banks on Beach Street."),
            p("50_2", "Ya2 Bio3 Kay1", "Yah-Byoh-Kay", "椰腳街", "Pitt Street / Jalan Masjid Kapitan Keling", "Jalan Masjid Kapitan Keling", "Street of Harmony.", "Four faiths on one historic street."),
            p("50_3", "An3 San3 Kay1", "Ahn-Sahn-Kay", "愛情巷", "Love Lane", "Lorong Cinta", "An3 San3 Kay1 kafe.", "Cafes on Love Lane.")
        ),
        QuizQuestion("Why is Pitt Street called 'Ya2 Bio3 Kay1' (Coconut Temple Street)?", listOf("Coconut trees lined the temple", "It sold coconut oil", "Named after a ship", "It's on a hill"), 0, "Old Penang Hokkien names describe landmarks locals saw!")
    ),
    topic(
        51, "Tableware", "Bowls, chopsticks, spoons & cups at kopitiams", TopicGroup.FOOD_MARKET,
        "Need an extra spoon ('thang1 si2') or pair of chopsticks ('tu3')? Ask right at your table!",
        listOf(
            p("51_1", "ua4", "wah", "碗", "Bowl", "Mangkuk", "Cit1 ua4 mee2.", "One bowl of noodles."),
            p("51_2", "tu3", "too", "箸", "Chopsticks", "Penyepit", "Hor3 wa1 cit1 sang1 tu3.", "Give me one pair of chopsticks."),
            p("51_3", "thang1 si2", "tahng-see", "湯匙", "Spoon", "Sudu", "Ai3 thang1 si2 boh2?", "Do you need a spoon?"),
            p("51_4", "puey1", "pway", "杯", "Cup / glass", "Cawan / gelas", "Nng3 puey1 kopi1 peng1.", "Two glasses of iced coffee.")
        ),
        QuizQuestion("How do you ask for chopsticks?", listOf("Thang1 si2", "Tu3", "Ua4", "Pua2"), 1, "'Tu3' is the traditional Hokkien word for chopsticks!")
    ),
    topic(
        52, "Things in Penang Hokkien", "Everyday objects visitors carry & use", TopicGroup.HOME_LIFE,
        "Words for phone, bag, umbrella, and keys when out exploring Penang.",
        listOf(
            p("52_1", "chiew4 kee1", "chyoo-kee", "手機", "Mobile phone", "Telefon bimbit", "Wa1 eh2 chiew4 kee1.", "My phone."),
            p("52_2", "hor3 sua4", "hoh-swah", "雨傘", "Umbrella", "Payung", "Lok3 hor3, kia2 hor3 sua4.", "It's raining, bring an umbrella."),
            p("52_3", "pau1", "pow", "包", "Bag / pouch", "Beg", "Pau1 ti3 toh4 lok3?", "Where is the bag?"),
            p("52_4", "so4 si2", "soh-see", "鎖匙", "Key", "Kunci", "Pangk3 so4 si2.", "Room key.")
        ),
        QuizQuestion("What is a 'hor3 sua4' for Penang's sudden tropical showers?", listOf("Hat", "Umbrella", "Raincoat", "Fan"), 1, "'Hor3' is rain and 'sua4' is umbrella!")
    )
)
