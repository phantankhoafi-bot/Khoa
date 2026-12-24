package com.example.data

/**
 * Batch 4 of 4 (Formulas #97–#128):
 * Everyday Puhekieli (12), Word Order & Clitics (10), YKI / Formal / Time / Quantity / Noun-Types (10).
 */
internal val grammarBatch4: List<GrammarFormula> = listOf(
    GrammarFormula(
        id = "puhekieli_pronominit",
        level = "A2",
        category = "Văn nói (Puhekieli)",
        titleVi = "Đại từ nhân xưng văn nói: mä, sä, se, me, te, ne",
        rulePattern = "minä → mä | sinä → sä | hän → se | he → ne | minun → mun | sinun → sun | hänen → sen",
        memoryTipVi = "Người Phần Lan nói chuyện hàng ngày hầu như luôn dùng 'se' cho cả người và vật, 'mä/sä' thay cho 'minä/sinä' — không hề bất lịch sự!",
        commonMistakeVi = "Dùng 'mä/sä/se' trong bài thi viết trang trọng YKI → Trong văn bản trang trọng vẫn giữ 'minä/sinä/hän'.",
        examples = listOf(
            "Mä tuun sun luo kuudelta." to "Mình qua chỗ cậu lúc sáu giờ nhé. (Văn viết: Minä tulen sinun luoksesi kuudelta.)",
            "Se sano, et ne lähtee huomenna." to "Bạn ấy bảo là họ sẽ đi vào ngày mai."
        )
    ),
    GrammarFormula(
        id = "puhekieli_me_passiivi",
        level = "A2",
        category = "Văn nói (Puhekieli)",
        titleVi = "Ngôi 'me' dùng thể bị động trong văn nói (me mennään / me ei mennä)",
        rulePattern = "me + bị động hiện tại/quá khứ (me mennään, me mentiin) | phủ định: me ei + bị động phủ định (me ei mennä, me ei menty)",
        memoryTipVi = "Đây là đặc điểm dễ nhận biết nhất của tiếng Phần Lan giao tiếp thực tế. Hễ nghe 'me syödään' là hiểu ngay = 'me syömme'.",
        commonMistakeVi = "Phủ định sai thành 'me emme mennään' → Đúng văn nói: 'me ei mennä'; đúng văn viết: 'me emme mene'.",
        examples = listOf(
            "Me mennään illalla saunaan." to "Tối nay tụi mình đi xông hơi sauna.",
            "Me ei ehditty siihen bussiin." to "Tụi mình đã không kịp chuyến xe buýt đó."
        )
    ),
    GrammarFormula(
        id = "puhekieli_ne_yksikko",
        level = "B1",
        category = "Văn nói (Puhekieli)",
        titleVi = "Ngôi 'ne' đi với động từ số ít trong văn nói (ne tulee / ne ei tuu)",
        rulePattern = "ne + động từ ngôi 3 số ít (thay cho 'he tulevat' → 'ne tulee')",
        memoryTipVi = "Trong puhekieli, chủ ngữ số nhiều 'ne' (họ/chúng) kéo động từ về dạng số ít ngắn gọn cho dễ phát âm.",
        commonMistakeVi = "Nhầm lẫn đem 'ne tulee' vào bài thi viết chính thức → Văn viết chuẩn phải là 'he tulevat'.",
        examples = listOf(
            "Ne asuu nykyään Espoossa." to "Họ hiện nay sống ở Espoo. (Văn viết: He asuvat...)",
            "Ne ei tiedä vielä varmasti." to "Họ vẫn chưa biết chắc chắn."
        )
    ),
    GrammarFormula(
        id = "puhekieli_omistus_mun_auto",
        level = "A2",
        category = "Văn nói (Puhekieli)",
        titleVi = "Bỏ đuôi sở hữu trong văn nói (mun auto thay cho minun autoni)",
        rulePattern = "mun / sun / sen / meidän / teidän / niiden + danh từ (KHÔNG gắn -ni/-si/-mme)",
        memoryTipVi = "Trong hội thoại đời thường, người bản xứ lược bỏ hầu hết đuôi sở hữu và giữ lại đại từ 'mun/sun' phía trước.",
        commonMistakeVi = "Viết bài luận YKI chỉ ghi 'minun koti' thiếu '-ni' → Văn viết chuẩn bắt buộc có đuôi sở hữu: 'minun kotini' hoặc 'kotini'.",
        examples = listOf(
            "Missä mun puhelin on?" to "Điện thoại của mình đâu rồi? (Văn viết: Missä puhelimeni on?)",
            "Meidän koira tykkää lumesta." to "Chó nhà mình thích tuyết lắm."
        )
    ),
    GrammarFormula(
        id = "puhekieli_numerot",
        level = "A1",
        category = "Văn nói (Puhekieli)",
        titleVi = "Đếm số nhanh trong văn nói (yks, kaks, kolme, neljä, viis...)",
        rulePattern = "yksi → yks | kaksi → kaks | viisi → viis | kuusi → kuus | seitsemän → seittemän | kahdeksan → kaheksan | yhdeksän → yheksän",
        memoryTipVi = "Khi nghe tính tiền siêu thị hay hỏi giờ ở Phần Lan, âm -i cuối số thường rụng mất và d trong kahdeksan/yhdeksän biến mất.",
        commonMistakeVi = "Bối rối khi thu ngân đọc 'kaheksan viiskyt' → Chính là 'kahdeksan viisikymmentä' (8,50 euro).",
        examples = listOf(
            "Tää maksaa kakskytviis euroa." to "Cái này giá hai mươi lăm euro.",
            "Nähdään puoli seittemältä!" to "Hẹn gặp lúc sáu rưỡi nhé!"
        )
    ),
    GrammarFormula(
        id = "puhekieli_kysymys_onks",
        level = "A2",
        category = "Văn nói (Puhekieli)",
        titleVi = "Câu hỏi rút gọn đuôi -ks / -s trong văn nói (Onks? Tuuks? Voiks?)",
        rulePattern = "Onko → Onks | Tuletko → Tuuks | Voitko → Voiks | Oletko → Ooks | Tiedätkö → Tiiäks",
        memoryTipVi = "Đuôi hỏi -ko/-kö trong văn nói co gọn thành -ks. Cực kỳ thông dụng khi nói chuyện với bạn bè, đồng nghiệp.",
        commonMistakeVi = "Không nhận ra khi nghe nói nhanh 'Ooks sä käyny tuol?' (= Oletko sinä käynyt tuolla?).",
        examples = listOf(
            "Onks sulla hetki aikaa?" to "Cậu có chút thời gian không?",
            "Voiks sä laittaa ikkunan kiinni?" to "Cậu đóng cửa sổ giúp mình được không?"
        )
    ),
    GrammarFormula(
        id = "puhekieli_loppuheitto_i",
        level = "B1",
        category = "Văn nói (Puhekieli)",
        titleVi = "Rụng âm cuối trong văn nói (-ssa → -s, -lla → -l, -ksi → -ks)",
        rulePattern = "talossa → talos | asemalla → asemal | bussista → bussist | anteeksi → anteeks | miksi → miks",
        memoryTipVi = "Âm nguyên âm cuối của các đuôi cách dài thường bị lược nhẹ khi nói nhanh ở miền Nam Phần Lan.",
        commonMistakeVi = "Viết kiểu rút gọn 'kaupas' vào bài thi viết chính thức → Luôn viết đủ 'kaupassa' trong văn viết.",
        examples = listOf(
            "Mä oon nyt kaupas, tuun koht." to "Mình đang ở cửa hàng, lát nữa mình về.",
            "Anteeks, mut mä en kuullu." to "Xin lỗi, nhưng mình không nghe rõ."
        )
    ),
    GrammarFormula(
        id = "puhekieli_ea_oa_vokaalit",
        level = "B1",
        category = "Văn nói (Puhekieli)",
        titleVi = "Đồng hóa nguyên âm cuối (ea → ee, oa → oo, iä → ii)",
        rulePattern = "vaikea → vaikee | nopea → nopee | sanoa → sanoo | kivaa → kivaa | haluan → haluun",
        memoryTipVi = "Khi nghe người bản xứ nói 'tosi nopee' hay 'mä haluun', hãy quy ngược về gốc văn viết: 'tosi nopea', 'minä haluan'.",
        commonMistakeVi = "Tưởng 'sanoo' trong 'mä en haluu sanoo' là ngôi 3 → Thực ra đó là nguyên mẫu 'sanoa' bị đồng hóa thành 'sanoo'!",
        examples = listOf(
            "Tää tehtävä oli tosi nopee." to "Bài tập này làm nhanh thật đấy.",
            "Mä en haluu sanoo mitään väärää." to "Mình không muốn nói điều gì sai đâu."
        )
    ),
    GrammarFormula(
        id = "puhekieli_olla_tulla_menna",
        level = "A2",
        category = "Văn nói (Puhekieli)",
        titleVi = "Động từ rút gọn siêu phổ biến: oon, tuun, meen, paan",
        rulePattern = "olen → oon | tulet → tuut | menen → meen | panen → paan | olen ollut → oon ollu",
        memoryTipVi = "Chữ -l-, -n- đứng giữa hai nguyên âm rơi rụng tạo thành nguyên âm dài. Đuôi -nut/-nyt trong quá khứ cũng bỏ -t thành -nu/-ny!",
        commonMistakeVi = "Nhầm 'tuun' với danh từ → 'mä tuun' chính là 'minä tulen' (tôi đến).",
        examples = listOf(
            "Mä oon jo käyny kaupassa." to "Mình đã đi siêu thị rồi.",
            "Meen kotiin ja syön jotain." to "Mình về nhà rồi ăn gì đó."
        )
    ),
    GrammarFormula(
        id = "puhekieli_tama_tuo_se",
        level = "A2",
        category = "Văn nói (Puhekieli)",
        titleVi = "Chỉ định văn nói: tää, toi, nää, noi",
        rulePattern = "tämä → tää | tuo → toi | nämä → nää | nuo → noi | tässä → täs | tuolla → tuol",
        memoryTipVi = "Trong hội thoại mua sắm hay chỉ đường, bạn sẽ nghe 'tää' và 'toi' liên tục thay cho 'tämä' và 'tuo'.",
        commonMistakeVi = "Không hiểu 'noi kengät' là gì → Chính là 'nuo kengät' (đôi giày đằng kia).",
        examples = listOf(
            "Tää kahvi on tosi hyvää." to "Cà phê này ngon thật sự.",
            "Toi takki sopii sulle hyvin." to "Cái áo khoác kia hợp với cậu lắm."
        )
    ),
    GrammarFormula(
        id = "puhekieli_kielto_en_ma",
        level = "B1",
        category = "Văn nói (Puhekieli)",
        titleVi = "Phủ định & nối từ văn nói: eiks, ei oo, en tiiä, mut, ku",
        rulePattern = "eikö → eiks | ei ole → ei oo | en tiedä → en tiiä | mutta → mut | kun/kuin → ku | että → et",
        memoryTipVi = "Nắm 6 từ nối rút gọn này sẽ tăng tốc độ nghe hiểu hội thoại đời thực lên rõ rệt.",
        commonMistakeVi = "Nhầm 'ku' (vì/khi/so với) với 'kuka' → 'ku' là dạng nói của 'kun' hoặc 'kuin'.",
        examples = listOf(
            "En tiiä, mut mun mielest se ei oo kallis." to "Mình không biết, nhưng theo mình cái đó không đắt đâu.",
            "Eiks me sovittu, et nähdään asemal?" to "Chẳng phải tụi mình đã hẹn gặp ở ga sao?"
        )
    ),
    GrammarFormula(
        id = "puhekieli_taytesanat",
        level = "B1",
        category = "Văn nói (Puhekieli)",
        titleVi = "Tiểu từ đệm giao tiếp tự nhiên: niinku, tota, siis, joo, no",
        rulePattern = "niinku (kiểu như) | tota (à ờ thì) | siis (tức là) | no (nào/thì...) | joo (ừ/vâng) | ai jaa (à thế à)",
        memoryTipVi = "Dùng đúng chỗ giúp bạn nói nghe tự nhiên và câu giờ suy nghĩ khi thi nói YKI, nhưng tránh lạm dụng quá nhiều trong một câu.",
        commonMistakeVi = "Lặp 'niinku' ở mọi câu làm giảm điểm mạch lạc → Dùng đa dạng 'siis', 'no', 'oikeastaan'.",
        examples = listOf(
            "No, mun mielestä tää on ihan hyvä idea." to "À thì, theo mình đây là một ý tưởng khá ổn đấy.",
            "Siis tarkoitin, että voimme siirtää tapaamista." to "Ý mình là chúng ta có thể dời lịch hẹn."
        )
    ),
    GrammarFormula(
        id = "sanajarjestys_perus",
        level = "A2",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Trật tự từ cơ bản (Thông tin cũ trước → Thông tin mới sau)",
        rulePattern = "Chủ ngữ/Bối cảnh đã biết + Động từ + Thông tin mới (S–V–O là trật tự trung tính)",
        memoryTipVi = "Tiếng Phần Lan đổi trật tự từ để nhấn mạnh, nhưng nguyên tắc vàng là cái gì đã biết đặt đầu câu, cái gì mới đặt cuối câu.",
        commonMistakeVi = "Đảo lung tung làm đổi nghĩa 'có/ở' (xem câu tồn tại): 'Kissa on pöydällä' (con mèo ở trên bàn) ≠ 'Pöydällä on kissa' (trên bàn có một con mèo).",
        examples = listOf(
            "Kirja on pöydällä." to "Cuốn sách (đã biết) đang ở trên bàn.",
            "Pöydällä on kirja." to "Trên bàn có một cuốn sách (thông tin mới)."
        )
    ),
    GrammarFormula(
        id = "eksistentiaalilause",
        level = "A2",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Câu tồn tại (Eksistentiaalilause: Địa điểm + on + Chủ ngữ)",
        rulePattern = "Địa điểm (-ssa/-lla) + on (LUÔN số ít!) + danh từ (số ít Nom. / không đếm được & số nhiều & phủ định dùng Partitiivi)",
        memoryTipVi = "Rất quan trọng: dù danh từ đứng sau là số nhiều (ihmisiä, autoja), động từ 'olla' vẫn LUÔN chia là 'on' (không dùng 'ovat')!",
        commonMistakeVi = "Viết 'Kaupungissa ovat paljon ihmisiä' → Đúng: 'Kaupungissa on paljon ihmisiä'.",
        examples = listOf(
            "Jääkaapissa ei ole maitoa." to "Trong tủ lạnh không có sữa.",
            "Puistossa on tänään paljon lapsia." to "Hôm nay trong công viên có rất nhiều trẻ em."
        )
    ),
    GrammarFormula(
        id = "liitepartikkeli_ko",
        level = "A1",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Hậu tố hỏi -ko/-kö & câu hỏi nhấn mạnh từ đứng đầu",
        rulePattern = "Từ muốn hỏi (thường là động từ) + -ko/-kö đặt ở ĐẦU câu",
        memoryTipVi = "Gắn -ko/-kö vào từ nào thì hỏi xoáy vào đúng từ đó! 'Menetkö sinä?' (Bạn có đi không?) vs 'Sinäkö menet?' (Có phải BẠN đi không?).",
        commonMistakeVi = "Gắn -ko/-kö vào câu đã có từ để hỏi (mikä, missä) → Sai: 'Missäkö asut?' (chỉ dùng khi hỏi vặn lại). Bình thường: 'Missä asut?'.",
        examples = listOf(
            "Puhutko suomea tai englantia?" to "Bạn có nói tiếng Phần Lan hay tiếng Anh không?",
            "Huomennako kurssi alkaa?" to "Có phải ngày mai khóa học bắt đầu không?"
        )
    ),
    GrammarFormula(
        id = "liitepartikkeli_kin_kaan",
        level = "A2",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Hậu tố -kin (cũng / thậm chí) và -kaan/-kään (cũng không)",
        rulePattern = "Câu khẳng định: từ + -kin | Câu phủ định/nghi vấn: từ + -kaan/-kään",
        memoryTipVi = "Bật/tắt theo cực của câu: khẳng định dùng -kin ('Minäkin tulen'), sang phủ định BẮT BUỘC đổi sang -kaan/-kään ('Minäkään en tule')!",
        commonMistakeVi = "Viết 'Minäkin en tiedä' → Đúng: 'Minäkään en tiedä' (Tôi cũng không biết).",
        examples = listOf(
            "Minäkin haluan oppia uimaan." to "Tôi cũng muốn học bơi.",
            "Hän ei ehtinyt syödä mitään, enkä minäkään." to "Anh ấy không kịp ăn gì, và tôi cũng không."
        )
    ),
    GrammarFormula(
        id = "liitepartikkeli_han_pa",
        level = "B1",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Hậu tố sắc thái -han/-hän (chứ còn gì / nhớ nhé) và -pa/-pä (thật là!)",
        rulePattern = "Từ đầu câu + -han/-hän (nhắc điều ai cũng biết / làm mềm câu hỏi) | + -pa/-pä (cảm thán / nhấn mạnh)",
        memoryTipVi = "Gắn -han/-hän giúp câu hỏi lịch sự, nhẹ nhàng hơn ('Voisitkohan auttaa?' = Bạn có thể giúp một chút được không nhỉ?).",
        commonMistakeVi = "Gắn sai hài hòa nguyên âm ('Tämähan') → Đúng: 'Tämähän' (nguyên âm trước ä → -hän).",
        examples = listOf(
            "Onhan sinulla avaimet mukana?" to "Bạn có mang theo chìa khóa rồi đúng không?",
            "Onpa tänään ihana aurinkoinen sää!" to "Trời hôm nay nắng đẹp thật đấy!"
        )
    ),
    GrammarFormula(
        id = "eika_kieltokonjunktio",
        level = "B1",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Liên từ phủ định: enkä, etkä, eikä, emmekä, ettekä, eivätkä ('và không')",
        rulePattern = "Động từ phủ định (en, et, ei, emme, ette, eivät) + -kä (gộp 'ja + ei')",
        memoryTipVi = "Tiếng Phần Lan hiếm khi viết 'ja ei' tách rời; hãy gộp lại thành 'eikä', 'enkä', 'emmekä' để câu văn tự nhiên chuẩn bản xứ.",
        commonMistakeVi = "Viết 'En juo kahvia ja en juo teetä' → Đúng và hay hơn: 'En juo kahvia enkä teetä'.",
        examples = listOf(
            "En polta enkä käytä alkoholia." to "Tôi không hút thuốc và cũng không uống rượu.",
            "Hän ei soittanut eikä lähettänyt viestiä." to "Anh ấy đã không gọi điện cũng không nhắn tin."
        )
    ),
    GrammarFormula(
        id = "parikonjunktiot_seka_etta",
        level = "B1",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Cặp liên từ song song: sekä... että, joko... tai, ei... eikä",
        rulePattern = "sekä A että B (cả A lẫn B) | joko A tai B (hoặc A hoặc B) | ei A eikä B (không A cũng không B)",
        memoryTipVi = "Cực hữu ích cho bài viết và nói YKI B1–B2 để liên kết hai ý rõ ràng, mạch lạc.",
        commonMistakeVi = "Viết nhầm 'sekä A ja B' → Đúng: 'sekä A että B' (không có dấu phẩy trước että!).",
        examples = listOf(
            "Opiskelen sekä kielioppia että sanastoa." to "Tôi học cả ngữ pháp lẫn từ vựng.",
            "Voimme tavata joko keskiviikkona tai torstaina." to "Chúng ta có thể gặp nhau vào thứ Tư hoặc thứ Năm."
        )
    ),
    GrammarFormula(
        id = "epasuora_kysymys",
        level = "B1",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Câu hỏi gián tiếp (Epäsuora kysymys: 'En tiedä, tuleeko hän')",
        rulePattern = "Mệnh đề chính + dấu phẩy + (từ hỏi mikä/missä HOẶC động từ+-ko/-kö) + S–V",
        memoryTipVi = "Không bao giờ dùng 'jos' để dịch 'whether/if' trong câu hỏi gián tiếp! Phải dùng đuôi -ko/-kö ở động từ.",
        commonMistakeVi = "Dịch kiểu tiếng Anh 'En tiedä, jos hän tulee' → Đúng: 'En tiedä, tuleeko hän'.",
        examples = listOf(
            "Voitko kertoa, missä lähin apteekki on?" to "Bạn có thể cho biết hiệu thuốc gần nhất ở đâu không?",
            "En ole varma, sataako huomenna." to "Tôi không chắc ngày mai trời có mưa không."
        )
    ),
    GrammarFormula(
        id = "nollapersoona",
        level = "B1",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Chủ ngữ ẩn / Ngôi 0 (Nollapersoona: 'Täällä voi opiskella rauhassa')",
        rulePattern = "Không nêu chủ ngữ + động từ ngôi 3 số ít (voi, saa, pitää, täytyy, huomaa, tuntee...)",
        memoryTipVi = "Dùng khi nói chung chung về trải nghiệm của bất kỳ ai ('ở đây người ta có thể...'). Khác bị động ở chỗ luôn chia ngôi 3 số ít chủ động!",
        commonMistakeVi = "Thêm 'sinä' kiểu tiếng Anh ('Täällä sinä voit...') → Tiếng Phần Lan bỏ trống chủ ngữ: 'Täällä voi...'.",
        examples = listOf(
            "Jos harjoittelee säännöllisesti, oppii nopeasti." to "Nếu luyện tập đều đặn thì ai cũng học nhanh.",
            "Kirjastossa saa lainata kirjoja ilmaiseksi." to "Ở thư viện có thể mượn sách miễn phí."
        )
    ),
    GrammarFormula(
        id = "korostus_se_joka",
        level = "B2",
        category = "Trật tự từ & Nhấn mạnh",
        titleVi = "Cấu trúc nhấn mạnh và đánh giá (On tärkeää, että... / Minusta...)",
        rulePattern = "On tärkeää / hyödyllistä / mukavaa + A-infinitiivi (hoặc 'että...') | Minun mielestäni / Minusta + mệnh đề",
        memoryTipVi = "Tính từ sau 'On + ... + A-infinitiivi' hầu như luôn đứng ở dạng PARTITIIVI (tärkeää, kivaa, vaikeaa, helppoa)!",
        commonMistakeVi = "Viết 'On tärkeä harjoitella' → Đúng và tự nhiên: 'On tärkeää harjoitella'.",
        examples = listOf(
            "On tärkeää kuunnella oikeaa puhekieltä." to "Việc nghe tiếng nói giao tiếp thực tế rất quan trọng.",
            "Minun mielestäni julkinen liikenne toimii täällä hyvin." to "Theo ý kiến của tôi, giao thông công cộng ở đây hoạt động tốt."
        )
    ),
    GrammarFormula(
        id = "ajanilmaisut_kellonaika",
        level = "A1",
        category = "Thời gian, Số lượng & YKI",
        titleVi = "Cách nói giờ & thời điểm trong ngày (kello / -lta / -lla)",
        rulePattern = "Lúc mấy giờ: kello + số (kello kahdeksan) HOẶC số + -lta/-ltä (kahdeksalta) | Buổi: aamulla, päivällä, illalla, yöllä",
        memoryTipVi = "Cực dễ nhớ: 'puoli kahdeksan' là 7:30 (nửa về phía 8 giờ), KHÔNG phải 8:30! Hãy cẩn thận kẻo trễ hẹn 1 tiếng!",
        commonMistakeVi = "Hiểu nhầm 'puoli kolme' là 3:30 → Đúng: 'puoli kolme' = 2:30 (nửa sang 3 giờ).",
        examples = listOf(
            "Tapaaminen alkaa puoli kymmeneltä." to "Cuộc hẹn bắt đầu lúc chín rưỡi.",
            "Käyn lenkillä aina aamulla ennen töitä." to "Tôi luôn đi chạy bộ vào buổi sáng trước giờ làm."
        )
    ),
    GrammarFormula(
        id = "ajanilmaisut_viikonpaivat_kuukaudet",
        level = "A1",
        category = "Thời gian, Số lượng & YKI",
        titleVi = "Thứ (Essiivi -na), Tháng (Inessiivi -ssa), Mùa (Adessiivi -lla)",
        rulePattern = "Thứ: maanantaina, perjantaina (-na) | Tháng: tammikuussa (-ssa) | Mùa: kesällä, talvella (-lla), keväällä, syksyllä",
        memoryTipVi = "Nhớ bộ 3 cách theo đơn vị thời gian: Thứ = -na, Tháng = -ssa, Mùa = -lla. (Định kỳ hàng tuần thêm số nhiều: maanantaisin).",
        commonMistakeVi = "Viết 'maanantaissa' hay 'kesässä' → Đúng: 'maanantaina', 'kesällä'.",
        examples = listOf(
            "Kurssi pidetään tiistaisin ja torstaisin." to "Khóa học được tổ chức vào mỗi thứ Ba và thứ Năm.",
            "Kesällä päivät ovat Suomessa todella pitkiä." to "Vào mùa hè, ban ngày ở Phần Lan rất dài."
        )
    ),
    GrammarFormula(
        id = "ajanilmaisut_kesto_kuinka_kauan",
        level = "B1",
        category = "Thời gian, Số lượng & YKI",
        titleVi = "Thời lượng hành động: -n / Partitiivi / -ssa / -ksi",
        rulePattern = "Bao lâu (khẳng định): tunnin / kaksi tuntia | Phủ định: tuntia | Trong vòng bao lâu (hoàn thành): tunnissa | Cho khoảng thời gian: viikoksi",
        memoryTipVi = "Phân biệt 'tunnin' (làm suốt 1 tiếng) vs 'tunnissa' (làm XONG trong vòng 1 tiếng) vs 'tunniksi' (đi/mượn cho khoảng 1 tiếng).",
        commonMistakeVi = "Viết 'Lähden lomalle viikon' khi muốn nói 'đi nghỉ trong 1 tuần (dự kiến ở đó 1 tuần)' → Đúng: 'Lähden lomalle viikoksi'.",
        examples = listOf(
            "Luin kirjan loppuun kahdessa päivässä." to "Tôi đã đọc hết cuốn sách trong vòng hai ngày.",
            "Matkustamme Lappiin viikoksi." to "Chúng tôi đi du lịch Lapland trong một tuần."
        )
    ),
    GrammarFormula(
        id = "lukusanat_partitiivi",
        level = "A1",
        category = "Thời gian, Số lượng & YKI",
        titleVi = "Số từ ≥ 2 + Danh từ Partitiivi số ít (kaksi autoa, viisi euroa)",
        rulePattern = "Số ≥ 2 (Nominatiivi) + danh từ Partitiivi SỐ ÍT | Nhưng khi biến cách sang -ssa/-sta/-lle, CẢ SỐ LẪN DANH TỪ cùng biến cách số ít!",
        memoryTipVi = "Điểm siêu đặc biệt của tiếng Phần Lan: 'kaksi taloa' dùng số ít partitiivi, không phải số nhiều! Khi ở Inessiivi: 'kahdessa talossa'.",
        commonMistakeVi = "Viết 'kolme opiskelijoita' (số nhiều) → Đúng: 'kolme opiskelijaa' (số ít partitiivi).",
        examples = listOf(
            "Meillä on kaksi kissaa ja yksi koira." to "Nhà chúng tôi có hai con mèo và một con chó.",
            "Olen asunut kolmessa eri kaupungissa." to "Tôi đã sống ở ba thành phố khác nhau."
        )
    ),
    GrammarFormula(
        id = "jarjestysluvut_paivamaarat",
        level = "A2",
        category = "Thời gian, Số lượng & YKI",
        titleVi = "Số thứ tự & Ngày tháng (ensimmäinen, toinen, kolmas... + -tta/-ttä)",
        rulePattern = "1.=ensimmäinen, 2.=toinen, 3.=kolmas, 4.=neljäs, 5.=viides... | Ngày tháng: 5.5. = viides toukokuuta / viidentenä toukokuuta",
        memoryTipVi = "Trong tiếng Phần Lan luôn đặt dấu chấm sau số thứ tự (5. toukokuuta = ngày 5 tháng 5). Tên tháng trong ngày dùng Partitiivi (-ta).",
        commonMistakeVi = "Quên chuyển tên tháng sang Partitiivi: 'viides toukokuu' → Đúng: 'viides toukokuuta'.",
        examples = listOf(
            "Suomen itsenäisyyspäivä on kuudes joulukuuta." to "Ngày Độc lập của Phần Lan là ngày 6 tháng 12.",
            "Asun neljännessä kerroksessa." to "Tôi sống ở tầng bốn."
        )
    ),
    GrammarFormula(
        id = "sanatyypit_nen_i",
        level = "A2",
        category = "Từ vựng & Cấu tạo từ",
        titleVi = "Biến đổi thân danh từ nhóm -nen & nhóm -i (uusi vs vanha -i)",
        rulePattern = "-nen → -se- (nainen → naisen) | -i mới (pankki → pankin) | -i cũ (ovi → oven) | -si (uusi → uuden, vesi → veden, käsi → käden)",
        memoryTipVi = "Gặp từ gốc thuần Phần Lan đuôi -si (uusi, vuosi, vesi, käsi, kuukausi) nhớ 3 thân: uude- (Gen.), uut- (Part. uutta), uute- (Ill. uuteen).",
        commonMistakeVi = "Viết 'uusin auto' khi muốn nói 'của chiếc xe mới' → Đúng: 'uuden auton' (uusin là so sánh nhất 'mới nhất'!).",
        examples = listOf(
            "Muutin uuteen asuntoon viime kuussa." to "Tôi đã chuyển sang căn hộ mới vào tháng trước.",
            "Suomalainen kesä on valoisa ja raikas." to "Mùa hè Phần Lan sáng rực và trong lành."
        )
    ),
    GrammarFormula(
        id = "sanatyypit_e_as_in_us",
        level = "B1",
        category = "Từ vựng & Cấu tạo từ",
        titleVi = "Biến đổi thân danh từ nhóm -e, -as/-äs, -in, -(u)us/-(y)ys",
        rulePattern = "-e → -ee- (huone → huoneen) | -as → -aa- (asiakas → asiakkaan) | -in → -ime- (puhelin → puhelimen) | -us → -ude- (terveys → terveyden)",
        memoryTipVi = "Cả 3 nhóm -e, -as, -in đều có K-P-T NGƯỢC khi biến cách! VD: tarve → tarpeen, sairas → sairaan, soitin → soittimen.",
        commonMistakeVi = "Viết 'puhelinin' hoặc 'huonen' → Đúng: 'puhelimen', 'huoneen'.",
        examples = listOf(
            "Varaamme neuvotteluhuoneen aamupäiväksi." to "Chúng tôi đặt phòng họp cho buổi sáng.",
            "Asiakkaan tyytyväisyys on meille tärkeää." to "Sự hài lòng của khách hàng rất quan trọng với chúng tôi."
        )
    ),
    GrammarFormula(
        id = "johdokset_minen_ja_us",
        level = "B1",
        category = "Từ vựng & Cấu tạo từ",
        titleVi = "Danh từ hóa động từ: -minen (việc làm...) và -ja/-jä (người làm...)",
        rulePattern = "Thân mạnh + -minen (opiskella → opiskeleminen) | Thân mạnh + -ja/-jä (opettaa → opettaja, lukea → lukija)",
        memoryTipVi = "Đuôi -minen biến MỌI động từ thành danh từ chỉ hành động (biến cách như nhóm -nen → -mise-). Rất hữu ích khi viết luận YKI!",
        commonMistakeVi = "Chia sai Partitiivi của -minen thành 'lukeminenta' → Đúng: 'lukemista' (giống nainen → naista).",
        examples = listOf(
            "Kielen oppiminen vaatii kärsivällisyyttä." to "Việc học một ngôn ngữ đòi hỏi sự kiên nhẫn.",
            "Hän on kokenut ja innostava opettaja." to "Cô ấy là một giáo viên giàu kinh nghiệm và truyền cảm hứng."
        )
    ),
    GrammarFormula(
        id = "kohteliaisuus_muodot",
        level = "B1",
        category = "Thời gian, Số lượng & YKI",
        titleVi = "Mẫu câu lịch sự & mở/kết email chuẩn Phần Lan (YKI Viesti)",
        rulePattern = "Mở: Hei [Tên], / Hyvä vastaanottaja, | Nhờ vả: Voisitteko..., Olisin kiitollinen, jos... | Kết: Ystävällisin terveisin, [Tên]",
        memoryTipVi = "Trong email hành chính (Kela, công ty, trường học), dùng Konditionaali (Voisitteko / Haluaisin) và kết bằng 'Ystävällisin terveisin' (Yst. terv.).",
        commonMistakeVi = "Mở email bằng 'Rakas opettaja' (chỉ dùng cho người thân/người yêu!) → Đúng: 'Hei [Tên]' hoặc 'Hyvä [Chức danh]'.",
        examples = listOf(
            "Voisitteko lähettää lisätietoja kurssin aikataulusta?" to "Quý vị có thể gửi thêm thông tin về lịch học của khóa không?",
            "Kiitos avustanne jo etukäteen! Ystävällisin terveisin, Minh" to "Xin cảm ơn sự hỗ trợ của quý vị trước! Trân trọng, Minh"
        )
    ),
    GrammarFormula(
        id = "mielipide_perustelu_yki",
        level = "B2",
        category = "Thời gian, Số lượng & YKI",
        titleVi = "Cụm từ lập luận & phản biện ghi điểm YKI B1–B2",
        rulePattern = "Ensinnäkin... Toiseksi... | Toisaalta... | Lisäksi... | Siksi / Tämän vuoksi... | Lopuksi / Yhteenvetona...",
        memoryTipVi = "Bài nói/viết YKI chấm rất cao tính mạch lạc (koheesio). Mỗi đoạn mở đầu bằng 1 từ nối rõ chức năng: liệt kê, đối lập, nguyên nhân, kết luận.",
        commonMistakeVi = "Chỉ nối tất cả các câu bằng 'ja... ja... sitten...' → Thay bằng 'lisäksi', 'toisaalta', 'sen vuoksi' sẽ nâng hẳn band điểm!",
        examples = listOf(
            "Etätyö säästää aikaa, mutta toisaalta se voi vähentää yhteisöllisyyttä." to "Làm việc từ xa tiết kiệm thời gian, nhưng mặt khác có thể giảm tính gắn kết.",
            "Tämän vuoksi suosittelen, että palvelua kehitetään edelleen." to "Vì lý do này, tôi đề xuất rằng dịch vụ nên được phát triển thêm."
        )
    )
)
