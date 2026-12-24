package com.example.data

/**
 * Batch 3 of 4 (Formulas #65–#96):
 * Rektio (16 high-frequency verb & adjective rections) + Participles & Infinitive/Clause substitutes (16).
 */
internal val grammarBatch3: List<GrammarFormula> = listOf(
    GrammarFormula(
        id = "rektio_verbit",
        level = "B1",
        category = "Rektio",
        titleVi = "Nguyên tắc Rektio — Động từ quyết định cách",
        rulePattern = "Động từ bắt buộc danh từ đi kèm phải ở một cách cụ thể (Mistä / Mihin / Millä / Ketä)",
        memoryTipVi = "Đừng dịch giới từ tiếng Anh/Việt sang từng từ rời. Hãy học cụm động từ + câu hỏi cách đi kèm như một khối liền nhau.",
        commonMistakeVi = "Viết 'Pidän suomen kieli' → Đúng: 'Pidän suomen kielestä' (pitää đòi Elatiivi -sta/-stä).",
        examples = listOf(
            "Pidän suomen kielestä ja kahvista." to "Tôi thích tiếng Phần Lan và cà phê.",
            "Saavumme Helsinkiin iltapäivällä." to "Chúng tôi đến Helsinki vào buổi chiều."
        )
    ),
    GrammarFormula(
        id = "rektio_pitaa_tykata",
        level = "A1",
        category = "Rektio",
        titleVi = "Rektio Elatiivi: pitää, tykätä, nauttia + -sta/-stä",
        rulePattern = "pitää / tykätä / nauttia / innostua + Elatiivi (mistä?)",
        memoryTipVi = "Các động từ diễn tả thích thú, tận hưởng thường đòi cách Elatiivi (-sta/-stä), không dùng Partitiivi như rakastaa.",
        commonMistakeVi = "Viết 'Tykkään sinua' → Đúng: 'Tykkään sinusta' (tykätä đòi Elatiivi).",
        examples = listOf(
            "Tykkään tästä rauhallisesta kahvilasta." to "Tôi thích quán cà phê yên tĩnh này.",
            "Nautimme lämpimästä kesäillasta." to "Chúng tôi tận hưởng buổi tối mùa hè ấm áp."
        )
    ),
    GrammarFormula(
        id = "rektio_etsia_odottaa_auttaa",
        level = "A2",
        category = "Rektio",
        titleVi = "Rektio Partitiivi: auttaa, odottaa, etsiä, pelätä + -a/-ä",
        rulePattern = "auttaa / odottaa / etsiä / pelätä / rakastaa / kokeilla + Partitiivi (ketä/mitä?)",
        memoryTipVi = "Đây là nhóm động từ Partitiivi cốt lõi: ngay cả ở câu khẳng định, tân ngữ vẫn đứng ở Partitiivi.",
        commonMistakeVi = "Viết 'Odotan bussi' hoặc 'Autan ystävän' → Đúng: 'Odotan bussia', 'Autan ystävää'.",
        examples = listOf(
            "Etsin uutta asuntoa keskustan läheltä." to "Tôi đang tìm căn hộ mới gần trung tâm.",
            "Autan naapuria kantamaan ostoksia." to "Tôi giúp hàng xóm xách đồ mua sắm."
        )
    ),
    GrammarFormula(
        id = "rektio_tutustua_osallistua",
        level = "A2",
        category = "Rektio",
        titleVi = "Rektio Illatiivi: tutustua, osallistua, ihastua + mihin",
        rulePattern = "tutustua / osallistua / ihastua / luottaa / kyllästyä + Illatiivi (mihin?)",
        memoryTipVi = "Nhóm động từ hướng tâm trí hoặc hành động 'đi vào' một đối tượng đều đòi Illatiivi (-Vn / -hVn / -seen).",
        commonMistakeVi = "Viết 'Osallistun kurssissa' → Đúng: 'Osallistun kurssiin' (tham gia VÀO khóa học).",
        examples = listOf(
            "Osallistun ensi viikolla kielikurssiin." to "Tuần tới tôi tham gia khóa học ngôn ngữ.",
            "Tutustuin uusiin työkavereihin nopeasti." to "Tôi đã làm quen với đồng nghiệp mới rất nhanh."
        )
    ),
    GrammarFormula(
        id = "rektio_unohtaa_jaada_jattaa",
        level = "A2",
        category = "Rektio",
        titleVi = "Rektio Mihin: jäädä, jättää, unohtaa (ở lại / để quên ở đâu)",
        rulePattern = "jäädä / jättää / unohtaa / rakentaa / perustaa + Illatiivi/Allatiivi (mihin/mille?)",
        memoryTipVi = "Khác với tiếng Việt ('quên ở nhà' nghe như vị trí tĩnh), tiếng Phần Lan coi hành động để lại/quên lại là hướng TỚI nơi đó → dùng mihin/mille!",
        commonMistakeVi = "Viết 'Unohdin avaimet pöydällä' → Đúng: 'Unohdin avaimet pöydälle' (Allatiivi).",
        examples = listOf(
            "Jäin eilen kotiin lepäämään." to "Hôm qua tôi đã ở lại nhà nghỉ ngơi.",
            "Unohdin sateenvarjon junaan." to "Tôi đã để quên ô trên tàu."
        )
    ),
    GrammarFormula(
        id = "rektio_loytaa_ostaa_hakea",
        level = "A2",
        category = "Rektio",
        titleVi = "Rektio Mistä: ostaa, löytää, hakea, lukea (mua/tìm/đọc từ đâu)",
        rulePattern = "ostaa / löytää / hakea / kuulla / lukea + Elatiivi/Ablatiivi (mistä/miltä?)",
        memoryTipVi = "Khi bạn lấy đồ vật hoặc thông tin RA TỪ một nơi (cửa hàng, báo, mạng), tiếng Phần Lan dùng Mistä (-sta/-stä, -lta/-ltä), không dùng Missä!",
        commonMistakeVi = "Viết 'Ostin maitoa kaupassa' → Đúng: 'Ostin maitoa kaupasta' (mua TỪ cửa hàng).",
        examples = listOf(
            "Löysin hyvän reseptin netistä." to "Tôi tìm thấy một công thức ngon trên mạng.",
            "Hain paketin postista töiden jälkeen." to "Tôi đã lấy bưu kiện ở bưu điện sau giờ làm."
        )
    ),
    GrammarFormula(
        id = "rektio_kysya_pyytaa_vastata",
        level = "B1",
        category = "Rektio",
        titleVi = "Rektio giao tiếp: kysyä (-lta), pyytää (-lta), vastata (-Vn/-lle)",
        rulePattern = "kysyä joltakulta (-lta) | pyytää joltakulta (-lta) | vastata jollekin / johonkin (-lle / -Vn)",
        memoryTipVi = "Hỏi/xin AI thì lấy thông tin TỪ người đó (-lta/-ltä); trả lời AI/CÁI GÌ thì hướng TỚI người/vật đó (-lle / Illatiivi).",
        commonMistakeVi = "Viết 'Kysyin opettajalle' → Đúng: 'Kysyin opettajalta' (hỏi TỪ giáo viên).",
        examples = listOf(
            "Kysyin neuvoa virkailijalta." to "Tôi đã hỏi lời khuyên từ nhân viên hành chính.",
            "Vastaan viestiisi heti huomenna." to "Tôi sẽ trả lời tin nhắn của bạn ngay ngày mai."
        )
    ),
    GrammarFormula(
        id = "rektio_kertoa_puhua_keskustella",
        level = "A2",
        category = "Rektio",
        titleVi = "Rektio nói chuyện: kertoa, puhua, keskustella + mistä (-sta/-stä)",
        rulePattern = "kertoa (kenelle -lle) + mistä (-sta/-stä) | puhua / keskustella + mistä (-sta/-stä)",
        memoryTipVi = "Chủ đề được nói tới luôn ở Elatiivi (-sta/-stä: về cái gì). Người nghe tin ở Allatiivi (-lle: cho ai).",
        commonMistakeVi = "Viết 'Puhumme sää' → Đúng: 'Puhumme säästä' (chúng tôi nói về thời tiết).",
        examples = listOf(
            "Kerron sinulle uudesta työpaikastani." to "Tôi kể cho bạn nghe về công việc mới của tôi.",
            "Keskustelimme pitkään tulevaisuudesta." to "Chúng tôi đã thảo luận lâu về tương lai."
        )
    ),
    GrammarFormula(
        id = "rektio_olla_kiinnostunut_ylpea",
        level = "B1",
        category = "Rektio",
        titleVi = "Rektio tính từ Elatiivi: kiinnostunut, ylpeä, varma, huolissaan + -sta",
        rulePattern = "olla kiinnostunut / ylpeä / varma / huolissaan / riippuvainen + Elatiivi (-sta/-stä)",
        memoryTipVi = "Cả một nhóm tính từ cảm xúc/trạng thái cực hay gặp trong đề YKI B1–B2 đều đi kèm Elatiivi (-sta/-stä).",
        commonMistakeVi = "Viết 'Olen kiinnostunut musiikki' → Đúng: 'Olen kiinnostunut musiikista'.",
        examples = listOf(
            "Olen kiinnostunut suomalaisesta arkkitehtuurista." to "Tôi quan tâm đến kiến trúc Phần Lan.",
            "Olemme ylpeitä tästä tuloksesta." to "Chúng tôi tự hào về kết quả này."
        )
    ),
    GrammarFormula(
        id = "rektio_olla_tyytyvainen_valmis",
        level = "B1",
        category = "Rektio",
        titleVi = "Rektio tính từ Illatiivi: tyytyväinen, valmis, kyllästynyt + mihin",
        rulePattern = "olla tyytyväinen / valmis / kyllästynyt / tottunut + Illatiivi (mihin?)",
        memoryTipVi = "Hài lòng VỚI, sẵn sàng CHO, quen VỚI đều dùng Illatiivi (-Vn / -seen) — đừng nhầm với 'kanssa'!",
        commonMistakeVi = "Viết 'Olen tyytyväinen tuloksen kanssa' → Đúng: 'Olen tyytyväinen tulokseen'.",
        examples = listOf(
            "Olen todella tyytyväinen uuteen puhelimeen." to "Tôi thực sự hài lòng với chiếc điện thoại mới.",
            "Oletko valmis kokeeseen?" to "Bạn đã sẵn sàng cho kỳ thi chưa?"
        )
    ),
    GrammarFormula(
        id = "rektio_vaikuttaa_johtua_riippua",
        level = "B2",
        category = "Rektio",
        titleVi = "Rektio nguyên nhân–kết quả: vaikuttaa (-Vn), johtua (-sta), riippua (-sta)",
        rulePattern = "vaikuttaa johonkin (Illatiivi) | johtua jostakin (Elatiivi) | riippua jostakin (Elatiivi)",
        memoryTipVi = "Bộ ba cực đắt giá cho bài viết luận YKI B2: tác động VÀO (-Vn), bắt nguồn TỪ (-sta), phụ thuộc VÀO (-sta).",
        commonMistakeVi = "Viết 'Se riippuu säähän' → Đúng: 'Se riippuu säästä' (riippua đòi Elatiivi!).",
        examples = listOf(
            "Uni vaikuttaa suoraan keskittymiskykyyn." to "Giấc ngủ ảnh hưởng trực tiếp đến khả năng tập trung.",
            "Retken ajankohta riippuu säästä." to "Thời điểm chuyến dã ngoại phụ thuộc vào thời tiết."
        )
    ),
    GrammarFormula(
        id = "rektio_muistuttaa_verrata_erota",
        level = "B2",
        category = "Rektio",
        titleVi = "Rektio so sánh: verrata (-Vn), erota (-sta), muistuttaa (-a/-sta)",
        rulePattern = "verrata A:ta B:hen (Illatiivi) | erota jostakin (Elatiivi) | muistuttaa jotakuta (giống) / jostakin (nhắc nhở)",
        memoryTipVi = "Chú ý động từ muistuttaa có 2 rektio khác nghĩa: + Partitiivi = trông giống ai/cái gì; + Elatiivi = nhắc nhở về việc gì.",
        commonMistakeVi = "Viết 'Verrata vanhaan kanssa' → Đúng: 'Verrata uutta vanhaan' (Illatiivi).",
        examples = listOf(
            "Tämä kahvila muistuttaa minua lapsuudestani." to "Quán cà phê này gợi nhớ cho tôi về tuổi thơ.",
            "Suomen ilmasto eroaa paljon Vietnamin ilmastosta." to "Khí hậu Phần Lan khác nhiều so với khí hậu Việt Nam."
        )
    ),
    GrammarFormula(
        id = "rektio_kuulua_sopia_kelvata",
        level = "B1",
        category = "Rektio",
        titleVi = "Rektio phù hợp: sopia (-lle/-Vn), kuulua (-Vn), maistua (-lta)",
        rulePattern = "sopia jollekin (-lle: hợp với ai) / johonkin (-Vn: hợp với dịp nào) | maistua / näyttää / tuntua + Ablatiivi (-lta/-ltä)",
        memoryTipVi = "Mọi động từ giác quan (trông có vẻ, nghe có vẻ, có vị, cảm thấy) đều đi với Ablatiivi (-lta/-ltä)!",
        commonMistakeVi = "Viết 'Ruoka maistuu hyvä' → Đúng: 'Ruoka maistuu hyvältä'.",
        examples = listOf(
            "Tiistai sopii minulle mainiosti." to "Thứ Ba rất phù hợp với tôi.",
            "Idea kuulostaa todella järkevältä." to "Ý tưởng nghe có vẻ rất hợp lý."
        )
    ),
    GrammarFormula(
        id = "rektio_onnistua_epaonnistua_parjata",
        level = "B1",
        category = "Rektio",
        titleVi = "Rektio Inessiivi: onnistua, epäonnistua, pärjätä, käydä + -ssa/-ssä",
        rulePattern = "onnistua / epäonnistua / pärjätä / käydä + Inessiivi (-ssa/-ssä) hoặc Adessiivi (-lla/-llä)",
        memoryTipVi = "Lưu ý cực quan trọng: 'käydä' (ghé qua rồi về) luôn dùng Missä (-ssa/-lla), KHÁC với 'mennä' (đi tới → mihin)!",
        commonMistakeVi = "Viết 'Kävin kauppaan' → Đúng: 'Kävin kaupassa' (ghé qua cửa hàng).",
        examples = listOf(
            "Onnistuin hyvin työhaastattelussa." to "Tôi đã làm tốt trong buổi phỏng vấn xin việc.",
            "Käyn nopeasti apteekissa kotimatkalla." to "Tôi ghé nhanh hiệu thuốc trên đường về nhà."
        )
    ),
    GrammarFormula(
        id = "rektio_huolehtia_valittaa_huomauttaa",
        level = "B1",
        category = "Rektio",
        titleVi = "Rektio chăm lo & phản ánh: huolehtia, välittää, valittaa + -sta/-stä",
        rulePattern = "huolehtia / pitää huolta / välittää / valittaa + Elatiivi (-sta/-stä)",
        memoryTipVi = "Cả 'chăm sóc/quan tâm' (huolehtia, välittää) lẫn 'phàn nàn' (valittaa) đều đòi Elatiivi (-sta/-stä).",
        commonMistakeVi = "Viết 'Huolehdin koiraa' → Đúng: 'Huolehdin koirasta' (chăm sóc chú chó).",
        examples = listOf(
            "Hän huolehtii kasveista huolellisesti." to "Cô ấy chăm sóc cây cối rất cẩn thận.",
            "Asiakas valitti hitaasta palvelusta." to "Khách hàng đã phàn nàn về dịch vụ chậm."
        )
    ),
    GrammarFormula(
        id = "rektio_paattaa_yrittaa_aikoa",
        level = "A2",
        category = "Rektio",
        titleVi = "Động từ + A-infinitiivi (haluta, yrittää, päättää, aikoa + V-nguyên mẫu)",
        rulePattern = "haluta / aikoa / yrittää / päättää / unohtaa / muistaa / uskaltaa + A-infinitiivi (dạng từ điển)",
        memoryTipVi = "Nhóm động từ ý chí/kế hoạch đi trực tiếp với động từ nguyên mẫu dạng 1 (không chia -maan/-mään).",
        commonMistakeVi = "Viết 'Päätin opiskelemaan suomea' → Đúng: 'Päätin opiskella suomea'.",
        examples = listOf(
            "Aion lukea tänään kymmenen sivua." to "Hôm nay tôi dự định đọc mười trang.",
            "Yritän nukkua joka yö kahdeksan tuntia." to "Tôi cố gắng ngủ tám tiếng mỗi đêm."
        )
    ),
    GrammarFormula(
        id = "va_partisiippi_aktiivi",
        level = "B1",
        category = "Phân từ (-nut/-va/-tava/-maton)",
        titleVi = "Phân từ hiện tại chủ động (VA-partisiippi: -va/-vä)",
        rulePattern = "Thân mạnh (ngôi he bỏ -vat) + -va/-vä → đứng trước danh từ thay cho 'joka tekee...'",
        memoryTipVi = "Dịch là '...đang làm / ...hay làm'. Chia đồng dạng với danh từ đứng sau giống tính từ bình thường.",
        commonMistakeVi = "Dùng thân yếu như 'nukkuva' thành 'nukuva' → Đúng: thân mạnh 'nukkuva' (đang ngủ).",
        examples = listOf(
            "Naapurissa asuva perhe on ystävällinen." to "Gia đình sống ở nhà bên rất thân thiện.",
            "Keskustaan menevä bussi lähtee pian." to "Chuyến xe buýt đi vào trung tâm sắp khởi hành."
        )
    ),
    GrammarFormula(
        id = "nut_partisiippi_attribuutti",
        level = "B1",
        category = "Phân từ (-nut/-va/-tava/-maton)",
        titleVi = "Phân từ quá khứ chủ động làm định ngữ (NUT-partisiippi: -nut → -nee-)",
        rulePattern = "Động từ + -nut/-nyt (số ít Nom.) → khi biến cách đổi thành -nee- + đuôi cách (đồng dạng với danh từ)",
        memoryTipVi = "Thay cho 'joka on tehnyt...' (đã làm gì). Hễ biến cách sang -n, -ssa, -sta... thì -nut/-nyt biến thành -nee-!",
        commonMistakeVi = "Viết 'Suomeen muuttanutta opiskelijaa' đúng, nhưng viết 'muuttanut opiskelijan' là SAI đồng dạng → Đúng: 'muuttaneen opiskelijan'.",
        examples = listOf(
            "Suomeen muuttaneet opiskelijat opiskelevat ahkerasti." to "Những sinh viên đã chuyển đến Phần Lan học rất chăm chỉ.",
            "Tapasin kurssilta valmistuneen ystävän." to "Tôi đã gặp một người bạn vừa tốt nghiệp khóa học."
        )
    ),
    GrammarFormula(
        id = "tava_partisiippi_passiivi",
        level = "B2",
        category = "Phân từ (-nut/-va/-tava/-maton)",
        titleVi = "Phân từ hiện tại bị động (TAVA-partisiippi: -tava/-tävä, -ttava/-ttävä)",
        rulePattern = "Thân bị động + -va/-vä → nghĩa: 'được làm', 'có thể làm' hoặc 'phải làm' (joka tehdään / voidaan tehdä)",
        memoryTipVi = "Cực phổ biến trên biển báo và văn bản hành chính: 'juotava vesi' (nước uống được), 'myytävä asunto' (căn hộ đang bán).",
        commonMistakeVi = "Nhầm với -va chủ động: 'lukeva kirja' (cuốn sách biết đọc — vô nghĩa!) → Đúng: 'luettava kirja' (cuốn sách đáng đọc/phải đọc).",
        examples = listOf(
            "Tämä on erittäin mielenkiintoinen ja luettava kirja." to "Đây là một cuốn sách rất thú vị và đáng đọc.",
            "Minulla on tänään paljon tehtäviä asioita." to "Hôm nay tôi có nhiều việc cần phải làm."
        )
    ),
    GrammarFormula(
        id = "tu_partisiippi_passiivi",
        level = "B1",
        category = "Phân từ (-nut/-va/-tava/-maton)",
        titleVi = "Phân từ quá khứ bị động làm định ngữ (TU-partisiippi: -tu/-ty, -ttu/-tty)",
        rulePattern = "Dạng bị động quá khứ bỏ -in → -tu/-ty, -ttu/-tty + đuôi cách (có biến âm K-P-T: tt → t)",
        memoryTipVi = "Thay cho 'joka on tehty' (đã được làm). Chú ý K-P-T thuận khi biến cách: paistettu → paistetun, käytetty → käytetyn!",
        commonMistakeVi = "Quên K-P-T viết 'käytettyn auton' → Đúng: 'käytetyn auton' (tt → t).",
        examples = listOf(
            "Ostin käytetyn polkupyörän torilta." to "Tôi đã mua một chiếc xe đạp đã qua sử dụng ở chợ.",
            "Pöydällä on vastapaistettua leipää." to "Trên bàn có bánh mì mới nướng."
        )
    ),
    GrammarFormula(
        id = "agenttipartisiippi_ma",
        level = "B2",
        category = "Phân từ (-nut/-va/-tava/-maton)",
        titleVi = "Phân từ tác nhân (Agenttipartisiippi: Genetiivi + -ma/-mä)",
        rulePattern = "Tác nhân (Genetiivi hoặc đuôi sở hữu) + thân mạnh động từ + -ma/-mä + cách → thay cho 'joka X teki'",
        memoryTipVi = "Rất sang và tự nhiên ở trình độ B2: thay vì 'kirja, jonka äiti kirjoitti' → nói gọn 'äidin kirjoittama kirja' (cuốn sách mẹ viết).",
        commonMistakeVi = "Bỏ quên tác nhân ở Genetiivi: không nói 'kirjoittama kirja' đứng trơ trọi mà phải có tác nhân ('äidin kirjoittama' hoặc 'kirjoittamani').",
        examples = listOf(
            "Äidin leipoma pulla maistuu parhaalta." to "Bánh pulla do mẹ nướng ngon nhất.",
            "Luin suosittelemasi artikkelin heti." to "Tôi đã đọc ngay bài viết bạn giới thiệu."
        )
    ),
    GrammarFormula(
        id = "maton_partisiippi",
        level = "B1",
        category = "Phân từ (-nut/-va/-tava/-maton)",
        titleVi = "Phân từ phủ định -maton/-mätön (không / chưa được...)",
        rulePattern = "Thân mạnh động từ + -maton/-mätön → khi biến cách đổi thành -mattoma-/-mättömä- (K-P-T ngược: t → tt!)",
        memoryTipVi = "Diễn tả điều chưa làm hoặc không thể làm. Nhớ đổi -ton → -ttoma- khi gắn đuôi cách!",
        commonMistakeVi = "Viết 'maksamaton laskun' → Đúng: 'maksamattoman laskun' (t → tt + -ma- + -n).",
        examples = listOf(
            "Maksamaton lasku pitää hoitaa pian." to "Hóa đơn chưa thanh toán cần xử lý sớm.",
            "Tämä on uskomattoman kaunis maisema." to "Đây là một khung cảnh đẹp đến khó tin."
        )
    ),
    GrammarFormula(
        id = "olla_tava_taytyy_rakenne",
        level = "B2",
        category = "Phân từ (-nut/-va/-tava/-maton)",
        titleVi = "Cấu trúc bắt buộc trang trọng: Genetiivi + on + TAVA-partisiippi",
        rulePattern = "Minun / Meidän + on + -tava/-tävä, -ttava/-ttävä (tương đương 'täytyy tehdä')",
        memoryTipVi = "Thường dùng trong email công việc, thông báo và bài viết B2 để diễn tả nghĩa vụ trang trọng hơn 'täytyy'.",
        commonMistakeVi = "Chia động từ 'olla' sang số nhiều ('Meidän ovat tehtävä') → Đúng: 'olla' luôn ở ngôi 3 số ít 'on' ('Meidän on tehtävä').",
        examples = listOf(
            "Meidän on päätettävä aikataulu tänään." to "Chúng ta phải quyết định lịch trình hôm nay.",
            "Hakemus on lähetettävä perjantaihin mennessä." to "Đơn ứng tuyển phải được gửi chậm nhất trước thứ Sáu."
        )
    ),
    GrammarFormula(
        id = "lauseenvastike_tessa",
        level = "B2",
        category = "Lauseenvastike & Infinitiivi",
        titleVi = "Cụm thời gian đồng thời: E-infinitiivi Inessiivi (-essa/-essä: 'khi đang...')",
        rulePattern = "Thân A-infinitiivi (a/ä → e) + -ssa/-ssä + đuôi sở hữu (cùng chủ ngữ) hoặc Genetiivi + -essa (khác chủ ngữ)",
        memoryTipVi = "Thay thế gọn gàng cho mệnh đề 'kun...' khi hai hành động xảy ra đồng thời: 'Kun juon kahvia' → 'Juodessani kahvia'.",
        commonMistakeVi = "Quên đổi nguyên âm cuối a/ä thành e trước -ssa: viết 'kävellässään' → Đúng: 'kävellessään'.",
        examples = listOf(
            "Kuuntelen podcastia kävellessäni töihin." to "Tôi nghe podcast khi đang đi bộ đến chỗ làm.",
            "Auringon laskiessa ilma viilenee nopeasti." to "Khi mặt trời lặn, không khí mát đi nhanh chóng."
        )
    ),
    GrammarFormula(
        id = "lauseenvastike_tua",
        level = "B2",
        category = "Lauseenvastike & Infinitiivi",
        titleVi = "Cụm thời gian kế tiếp: TU-partisiippi Partitiivi (-tua/-tyä: 'sau khi...')",
        rulePattern = "Dạng bị động quá khứ (-ttu/-tu) + -a/-ä + đuôi sở hữu (cùng chủ ngữ) hoặc Genetiivi + -tua (khác chủ ngữ)",
        memoryTipVi = "Thay cho 'sen jälkeen kun...': 'Kun olin syönyt' → 'Syötyäni'. Các gốc bị động như syöty, herätty, päätytty ghép trực tiếp với -a/-ä và đuôi sở hữu (syötyäni, herättyäni).",
        commonMistakeVi = "Quên đuôi sở hữu khi cùng chủ ngữ: viết 'Syötyä lähdin ulos' → Đúng: 'Syötyäni lähdin ulos'.",
        examples = listOf(
            "Herättyäni keitän heti kupin kahvia." to "Sau khi thức dậy, tôi pha ngay một tách cà phê.",
            "Kokouksen päätyttyä menimme lounaalle." to "Sau khi cuộc họp kết thúc, chúng tôi đi ăn trưa."
        )
    ),
    GrammarFormula(
        id = "lauseenvastike_en_tapa",
        level = "B2",
        category = "Lauseenvastike & Infinitiivi",
        titleVi = "Cụm cách thức: E-infinitiivi Instruktiivi (-en: 'vừa... vừa / bằng cách...')",
        rulePattern = "Thân E-infinitiivi + -n (-en / -ten / -den)",
        memoryTipVi = "Diễn tả cách thức thực hiện hành động chính: juosten (chạy bộ), hymyillen (mỉm cười), nauraen (vừa cười vừa...).",
        commonMistakeVi = "Dùng sai thân ở nhóm 1: viết 'juostaen' → Đúng: 'juosten' (gốc juos- + -ten).",
        examples = listOf(
            "Hän vastasi kysymykseen hymyillen." to "Cô ấy trả lời câu hỏi với nụ cười trên môi.",
            "Tulin asemalle juosten, etten myöhästyisi." to "Tôi chạy tới nhà ga để không bị trễ."
        )
    ),
    GrammarFormula(
        id = "lauseenvastike_kseni_tarkoitus",
        level = "B1",
        category = "Lauseenvastike & Infinitiivi",
        titleVi = "Cụm mục đích: A-infinitiivi Translatiivi (-kse- + đuôi sở hữu: 'để mà...')",
        rulePattern = "A-infinitiivi + -kse- + đuôi sở hữu (-ni, -si, -nsa, -mme, -nne) → thay cho 'jotta + động từ'",
        memoryTipVi = "Chỉ dùng khi hai vế CÙNG MỘT CHỦ NGỮ. Không bao giờ đứng thiếu đuôi sở hữu ở cuối!",
        commonMistakeVi = "Quên đuôi sở hữu viết 'Opiskelen oppiakse' → Đúng: 'Opiskelen oppiakseni suomea'.",
        examples = listOf(
            "Harjoittelen joka päivä oppiakseni puhumaan sujuvasti." to "Tôi luyện tập mỗi ngày để học nói trôi chảy.",
            "Lähdimme aikaisin ehtiäksemme ensimmäiseen junaan." to "Chúng tôi đi sớm để kịp chuyến tàu đầu tiên."
        )
    ),
    GrammarFormula(
        id = "lauseenvastike_malla_keino",
        level = "B1",
        category = "Lauseenvastike & Infinitiivi",
        titleVi = "Cụm phương tiện: MA-infinitiivi Adessiivi (-malla/-mällä: 'bằng cách...')",
        rulePattern = "Thân mạnh + -malla/-mällä",
        memoryTipVi = "Cách diễn đạt cực hay và dễ ăn điểm ở YKI B1–B2: 'học bằng cách đọc', 'giữ sức khỏe bằng cách vận động'.",
        commonMistakeVi = "Dùng nhầm -ssa thay -lla: 'oppimassa' là 'đang học', còn 'bằng cách học' phải là 'oppimalla'.",
        examples = listOf(
            "Sanasto karttuu parhaiten lukemalla joka päivä." to "Vốn từ tăng tốt nhất bằng cách đọc mỗi ngày.",
            "Voit säästää rahaa tekemällä ruokaa kotona." to "Bạn có thể tiết kiệm tiền bằng cách nấu ăn ở nhà."
        )
    ),
    GrammarFormula(
        id = "lauseenvastike_matta_ilman",
        level = "B1",
        category = "Lauseenvastike & Infinitiivi",
        titleVi = "Cụm phủ định hành động: MA-infinitiivi Abessiivi (-matta/-mättä: 'mà không...')",
        rulePattern = "Thân mạnh + -matta/-mättä (tương đương 'ilman että...')",
        memoryTipVi = "Rất ngắn gọn và tự nhiên: 'lähteä sanomatta mitään' (rời đi mà không nói gì), 'jäädä tekemättä' (chưa được làm).",
        commonMistakeVi = "Viết thừa chữ 'ilman' trước -matta ('ilman sanomatta') → Đúng: chỉ cần 'sanomatta'.",
        examples = listOf(
            "Hän lähti kotoa syömättä aamupalaa." to "Anh ấy rời khỏi nhà mà không ăn sáng.",
            "Yksi tärkeä sähköposti jäi vielä lähettämättä." to "Một email quan trọng vẫn chưa được gửi."
        )
    ),
    GrammarFormula(
        id = "referatiivirakenne_van_neen",
        level = "B2",
        category = "Lauseenvastike & Infinitiivi",
        titleVi = "Cấu trúc tường thuật rút gọn (Referatiivirakenne: -van/-vän, -neen)",
        rulePattern = "Động từ nhận thức/nói (luulla, tietää, sanoa, huomata) + Genetiivi + -van/-vän (hiện tại) hoặc -neen (quá khứ)",
        memoryTipVi = "Thay thế mệnh đề 'että...' trong báo chí và văn viết B2: 'Tiedän, että hän tulee' → 'Tiedän hänen tulevan'. Cùng chủ ngữ thì gắn đuôi sở hữu: 'Luulen olevani oikeassa'.",
        commonMistakeVi = "Dùng sai dạng quá khứ: viết 'Kuulin hänen tuli' → Đúng: 'Kuulin hänen tulleen'.",
        examples = listOf(
            "Tiedän hänen asuvan Tampereella." to "Tôi biết anh ấy sống ở Tampere.",
            "Hän kertoi opiskelleensa suomea kolme vuotta." to "Cô ấy kể rằng mình đã học tiếng Phần Lan ba năm."
        )
    ),
    GrammarFormula(
        id = "olla_tekevinani_rakenne",
        level = "B2",
        category = "Phân từ (-nut/-va/-tava/-maton)",
        titleVi = "Cấu trúc giả vờ / hình như: olla + -vina- / -vinä- + đuôi sở hữu",
        rulePattern = "olla + thân mạnh + -vina-/-vinä- + đuôi sở hữu (-ni, -si, -an...)",
        memoryTipVi = "Diễn đạt cực sinh động trong cả văn nói và văn viết: 'hän oli nukkuvinaan' (nó giả vờ ngủ) hoặc 'olin näkevinäni' (tôi hình như đã thấy).",
        commonMistakeVi = "Quên đuôi sở hữu ở cuối: viết 'Hän oli nukkuvina' → Đúng: 'Hän oli nukkuvinaan'.",
        examples = listOf(
            "Kissa oli nukkuvinaan sohvalla." to "Chú mèo giả vờ như đang ngủ trên ghế sofa.",
            "Olin kuulevinani tutun äänen käytävältä." to "Tôi hình như nghe thấy giọng nói quen thuộc ngoài hành lang."
        )
    ),
    GrammarFormula(
        id = "olla_tekemaisillaan",
        level = "B2",
        category = "Lauseenvastike & Infinitiivi",
        titleVi = "Sắp sửa làm gì ngay tức khắc: olla + -maisilla-/-mäisillä- + đuôi sở hữu",
        rulePattern = "olla + thân mạnh + -maisilla-/-mäisillä- + đuôi sở hữu (-ni, -si, -an...)",
        memoryTipVi = "Tương đương 'be about to...' trong tiếng Anh — diễn tả hành động ngay sát khoảnh khắc xảy ra.",
        commonMistakeVi = "Dùng sai cách viết '-maisissa' → Đúng: luôn dùng Adessiivi số nhiều '-maisilla-' + đuôi sở hữu.",
        examples = listOf(
            "Olin juuri lähtemäisilläni, kun puhelin soi." to "Tôi vừa mới sắp bước ra khỏi cửa thì điện thoại reo.",
            "Juna on pysähtymäisillään asemalle." to "Đoàn tàu đang sắp dừng hẳn tại nhà ga."
        )
    )
)
