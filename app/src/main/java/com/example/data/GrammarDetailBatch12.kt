package com.example.data

/**
 * Rich grammar formula details — Batch 12 (Formulas #89–#96):
 * TU-partisiippi Partitiivi (-tua/-tyä), E-infinitiivi Instruktiivi (-en),
 * A-infinitiivi Translatiivi (-kseni), MA-infinitiivi Adessiivi (-malla),
 * MA-infinitiivi Abessiivi (-matta), Referatiivirakenne (-van/-neen),
 * Olla + -vina- + sở hữu (giả vờ), Olla + -maisilla- + sở hữu (sắp/suýt).
 */
val grammarDetailBatch12: Map<String, GrammarFormulaDetail> = mapOf(
    "lauseenvastike_tua" to GrammarFormulaDetail(
        formulaId = "lauseenvastike_tua",
        meaningAndUsageVi = """
            **Mệnh đề rút gọn kế tiếp — TU-partisiippi Partitiivi (*-tua / -tyä · -ttua / -ttyä*):** diễn tả hành động **xảy ra XONG TRƯỚC ("sau khi đã...")**, thay thế cực kỳ gọn và trang trọng cho mệnh đề ***sen jälkeen kun + Perfekti / Pluskvamperfekti***!

            **2 kiểu chủ ngữ (y hệt *-essa/-essä* #88):**
            1. **CÙNG chủ ngữ** → gắn **Hậu tố sở hữu** vào *-tua/-tyä*:
               - ***Syötyäni** lähdin ulos.* (= *Sen jälkeen kun olin syönyt, lähdin ulos.* — Sau khi ăn xong, tôi ra ngoài.)
               - ***Herättyään** hän keitti kahvia.* (= *Sen jälkeen kun hän oli herännyt...* — Sau khi thức dậy, anh ấy pha cà phê.)
            2. **KHÁC chủ ngữ** → đặt chủ ngữ ở **Genetiivi** phía trước:
               - ***Kokouksen loputtua** menimme lounaalle.* (= *Sen jälkeen kun kokous oli loppunut...* — Sau khi cuộc họp kết thúc, chúng tôi đi ăn trưa.)
               - ***Kesän tultua** ihmiset viettävät aikaa ulkona.* (= *Sen jälkeen kun kesä on tullut...*)
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Tạo dạng -tua/-tyä / -ttua/-ttyä = TU-partisiippi + -a / -ä (LUÔN THÂN MẠNH!)",
                detailVi = "• **QUY TẮC 100% KHÔNG NGOẠI LỆ:** Lấy **TU-partisiippi** (#84: đổi *-tiin → -tu/-ty*) rồi gắn **-a / -ä** (vì là Partitiivi số ít nên KHÔNG hạ K-P-T!):\n  - **VT1, 4, 5, 6 (-ttua/-ttyä, 2 chữ t):** *luettu → **luettua***, *ostettu → **ostettua***, *herätty → **herättyä***, *tavattu → **tavattua***, *loputtu → **loputtua***, *valittu → **valittua***.\n  - **VT2, 3 (-tua/-tyä, 1 chữ t):** *syöty → **syötyä***, *tehty → **tehtyä***, *käyty → **käytyä***, *tultu → **tultua***, *menty → **mentyä***, *pesty → **pestyä***, *noustu → **noustua***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Gắn Hậu tố sở hữu (cùng chủ ngữ) hoặc Genetiivi phía trước (khác chủ ngữ)",
                detailVi = "• **Cùng chủ ngữ:** *-tuani/-tyäni, -tuasi/-tyäsi, -tuaan/-tyään, -tuamme/-tyämme, -tuanne/-tyänne*.\n  - Ví dụ với *tulla*: *tultuani, tultuasi, tultuaan, tultuamme, tultuanne, tultuaan*.\n  - Ví dụ với *syödä*: *syötyäni, syötyäsi, syötyään, syötyämme, syötyänne, syötyään*.\n• **Khác chủ ngữ:** *Genetiivi + -tua/-tyä* (*Elokuvan **loputtua***, *Sateen **lakattua***, ***Minun lähdettyäni*** [đại từ vẫn cần hậu tố sở hữu!])."
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · KHÔNG đặt dấu phẩy và giữ nguyên tân ngữ như câu đầy đủ",
                detailVi = "• ***Luet**tuani **kirjan*** *palautin sen kirjastoon.* (Sau khi đọc xong cuốn sách, tôi trả nó về thư viện.)\n• ***Pestyään** **kädet*** *lapset tulivat pöytään.* (Lưu ý: tân ngữ số ít ở đây dùng **Nominatiivi** *kädet/kirja* hoặc *-n* *kirjan* đều chuẩn trong văn hiện đại; chuẩn phổ biến nhất với chủ ngữ có hậu tố sở hữu là **-n**: *luettuani kirjan*, *ostettuani auton*!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tạo -tua/-tyä theo 6 nhóm động từ (khác chủ ngữ & cùng chủ ngữ)",
                headers = listOf("Nhóm", "Nguyên mẫu", "Khác CN (Gen. + ...)", "Cùng CN (minä / hän)"),
                rows = listOf(
                    listOf("VT1 (2 tt)", "lukea / lähteä", "luettua / lähdettyä", "luettuani / lähdettyään"),
                    listOf("VT1 (2 tt)", "loppua / muuttaa", "loputtua / muutettua", "muutettuani / muutettuaan"),
                    listOf("VT2 (1 t)", "syödä / tehdä / käydä", "syötyä / tehtyä / käytyä", "syötyäni / tehtyään"),
                    listOf("VT3 (1 t)", "tulla / mennä / pestä", "tultua / mentyä / pestyä", "tultuani / mentyään"),
                    listOf("VT4 (2 tt)", "herätä / tavata", "herättyä / tavattua", "herättyäni / tavattuaan"),
                    listOf("VT5 & VT6 (2 tt)", "valita / lämmetä", "valittua / lämmettyä", "valittuani / lämmettyään")
                ),
                footnoteVi = "Cẩn thận: dù dùng hình thức bị động TU-partisiippi, cấu trúc -tua/-tyä lại mang nghĩa CHỦ ĐỘNG ('sau khi tôi ăn xong: syötyäni', KHÔNG phải 'sau khi tôi bị ăn'!)."
            )
        ),
        exceptionsVi = listOf(
            "**Tư duy rất thú vị của tiếng Phần Lan:** dù *syötyäni* mượn hình thức bị động *syöty*, nghĩa của nó hoàn toàn **chủ động** (*sau khi tôi ăn xong*). Chính vì mượn thân bị động nên nhớ K-P-T giống hệt bị động quá khứ (*lähteä → lähdettiin → **lähdettyäni***, *loppua → loputtiin → **loputtua***, *herätä → herättiin → **herättyäni***)!"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Syötyäni** lähdin ulos kävelylle.", "Sau khi ăn xong, tôi ra ngoài đi dạo.", "syödä → syötyä + -ni (cùng chủ ngữ minä)."),
            GrammarRichExample("Dễ", "**Sateen lakattua** aurinko alkoi paistaa.", "Sau khi trời tạnh mưa, mặt trời bắt đầu chiếu sáng.", "Khác chủ ngữ: sade → sateen (Gen.) + lakata → lakattua."),
            GrammarRichExample("Trung bình", "**Herättyään** hän keitti kahvia ja luki uutiset.", "Sau khi thức dậy, anh ấy pha cà phê và đọc tin tức.", "herätä → herättiin → herättyään (ngôi 3 -än!)."),
            GrammarRichExample("Trung bình", "**Kokouksen loputtua** menimme yhdessä lounaalle.", "Sau khi cuộc họp kết thúc, chúng tôi cùng nhau đi ăn trưa.", "kokous → kokouksen; loppua (pp→p!) → loputtua."),
            GrammarRichExample("Khó", "**Valmistuttuani** yliopistosta muutin Helsinkiin, ja **saatuani** ensimmäisen työpaikan vuokrasin oman asunnon.", "Sau khi tốt nghiệp đại học tôi chuyển đến Helsinki, và sau khi có công việc đầu tiên tôi thuê căn hộ riêng.", "valmistua → valmistuttuani; saada → saatuani."),
            GrammarRichExample("Khó", "**Päästyämme** kotiin ja **purettuamme** matkalaukut huomasimme, että **meidän lähdettyämme** naapuri oli kastellut kukat.", "Sau khi chúng tôi về đến nhà và dỡ xong hành lý, chúng tôi nhận ra rằng sau khi chúng tôi rời đi hàng xóm đã tưới hoa giúp.", "päästä → päästyämme; purkaa → purettuamme (rk→r!); khác chủ ngữ 'meidän lähdettyämme'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Syötyäni, menin nukkumaan.", "Syötyäni menin nukkumaan.", "KHÔNG đặt dấu phẩy sau cụm rút gọn -tua/-tyä (khác với 'Sen jälkeen kun olin syönyt,')!"),
            GrammarMistakeItem("Lähdetyäni kotiin / Herätyään aamulla.", "Lähdettyäni kotiin / Herättyään aamulla.", "VT1 và VT4 có 2 chữ t (-ttua/-ttyä) vì lấy từ bị động quá khứ (lähdettiin → lähdettyäni, herättiin → herättyään)!"),
            GrammarMistakeItem("Kokous loputtua menimme kotiin.", "Kokouksen loputtua menimme kotiin.", "Khi khác chủ ngữ, danh từ chủ ngữ đứng trước BẮT BUỘC chia Genetiivi (kokouksen)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Sen jälkeen kun olin syönyt (B1) vs. Syötyäni (B2)",
                differenceVi = "Nghĩa giống hệt nhau! Mệnh đề *sen jälkeen kun* dùng trong cả nói và viết; dạng rút gọn *-tua/-tyä* ngắn gọn, súc tích và cực kỳ ghi điểm phong cách trong văn viết B2.",
                exampleFi = "**Sen jälkeen kun** elokuva oli loppunut, lähdimme. = Elokuvan **loputtua** lähdimme.",
                exampleVi = "Thử thay 1–2 câu 'sen jälkeen kun' bằng '-tua/-tyä' trong bài thi viết YKI B2!"
            )
        ),
        registerComparisonVi = "Cấu trúc *-tua/-tyä* là dấu ấn rõ rệt của **kirjakieli** (tin tức Yle, sách báo, văn viết B2). Trong **puhekieli**, người Phần Lan dùng **sen jälkeen ku** hoặc **ku ... oli ...** (*Ku mä olin syöny, mä lähdin ulos*).",
        registerPairs = listOf(
            "Syötyäni lähdin heti ulos." to "Ku mä olin syöny, mä lähdin heti ulos.",
            "Kokouksen loputtua menimme kahville." to "Ku kokous loppu, me mentiin kahville.",
            "Herättyään hän joi kahvia." to "Sen jälkeen ku se heräs, se joi kahvii."
        ),
        memoryTipDetailedVi = "**Mẹo 'Đổi -TIIN → -TUA/-TYÄ + Sở hữu':** Lấy bị động quá khứ (*syötiin, tultiin, herättiin, loputtiin*), thay *-tiin* bằng **-tua/-tyä** (*syötyä, tultua, herättyä, loputtua*). Cùng chủ ngữ → gắn **-ni/-si/-Vn/-mme/-nne**; khác chủ ngữ → chủ ngữ ở **Genetiivi**; và **không dấu phẩy**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Rút gọn dùng -tua/-tyä: 'Sen jälkeen kun olin lukenut kirjan, menin nukkumaan.'", "Luettuani kirjan menin nukkumaan.", "lukea → luettiin → luettua + -ni (bỏ dấu phẩy!)."),
            GrammarSelfCheckItem("2. Rút gọn dùng -tua/-tyä: 'Sen jälkeen kun talvi oli loppunut, lumi suli.'", "Talven loputtua lumi suli.", "Khác chủ ngữ: talvi → talven (Gen.); loppua → loputtiin → loputtua."),
            GrammarSelfCheckItem("3. Tạo dạng -tua/-tyä cho ngôi 'he' (cùng chủ ngữ): tulla, tehdä, herätä.", "tultuaan / tehtyään / herättyään", "tultiin→tultuaan; tehtiin→tehtyään; herättiin→herättyään.")
        )
    ),

    "lauseenvastike_en_tapa" to GrammarFormulaDetail(
        formulaId = "lauseenvastike_en_tapa",
        meaningAndUsageVi = """
            **Mệnh đề rút gọn cách thức — E-infinitiivi Instruktiivi (*-en / -den / -len / -ten*):** diễn tả **cách thức hoặc hành động đi kèm song song** với động từ chính ("bằng cách...", "vừa [làm A] vừa [làm B]").

            **Khi nào dùng:**
            • **Phương thức di chuyển / cách làm hành động:** *Menen töihin **kävellen / pyöräillen / juosten*** (Tôi đi làm bằng cách đi bộ / đạp xe / chạy bộ).
            • **Thái độ / biểu cảm đi kèm:** *Hän vastasi **hymyillen*** (Cô ấy vừa mỉm cười vừa trả lời), *Lapsi lähti **itkien*** (Đứa bé vừa khóc vừa đi), *Keskustelimme **nauraen*** (Chúng tôi vừa cười vừa trò chuyện).
            • **Các cụm thành ngữ mở câu cực hay cho YKI B1–B2:** ***totta puhuen*** (nói thật thì), ***suoraan sanoen*** (nói thẳng ra thì), ***lyhyesti sanoen*** (nói ngắn gọn là), ***toisin sanoen*** (nói cách khác), ***kaikesta huolimatta*** (bất chấp mọi thứ).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Dùng CÙNG THÂN với -essa/-essä (#88), chỉ thay -essa/-essä bằng -EN (KHÔNG hòa âm!)",
                detailVi = "• **VT1 thường:** bỏ *-a/-ä* + **-en** (*nauraa → **nauraen***, *puhua → **puhuen***, *sanoa → **sanoen***, *istua → **istuen***, *laulaa → **laulaen***).\n• **VT1 đuôi -ea/-eä (ĐỔI e → i!):** *lukea → **lukien***, *itkeä → **itkien***, *kulkea → **kulkien***, *lähteä → **lähtien***.\n• **VT2 (giữ d):** *syödä → **syöden***, *juoda → **juoden***, *tehdä → **tehden***, *nähdä → **nähden***.\n• **VT3 (giữ l/n/r/s+t):** *kävellä → **kävellen***, *hymyillä → **hymyillen***, *pyöräillä → **pyöräillen***, *juosta → **juosten***, *tulla → **tullen***, *mennä → **mennen***.\n• **VT4–6 (giữ t yếu):** *pelata → **pelaten***, *verrata → **verraten***, *haluta → **haluten***, *valita → **valiten***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · KHÔNG gắn hậu tố sở hữu (dạng -en hoàn toàn bất biến!)",
                detailVi = "• Dù chủ ngữ là *minä, sinä, hän, me, te, he*, dạng **-en** giữ nguyên 100%: *Minä tulen **kävellen***, *He tulivat **kävellen***, *Hän vastasi **hymyillen***."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng E-infinitiivi Instruktiivi (-en) theo 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "Dạng -en", "Nghĩa tiếng Việt"),
                rows = listOf(
                    listOf("VT1 thường", "puhua / nauraa / sanoa", "puhuen / nauraen / sanoen", "vừa nói / vừa cười / nói..."),
                    listOf("VT1 (-ea/-eä → i!)", "lukea / itkeä / lähteä", "lukien / itkien / lähtien", "vừa đọc / vừa khóc / kể từ..."),
                    listOf("VT2 (-den)", "tehdä / syödä / nähdä", "tehden / syöden / nähden", "vừa làm / vừa ăn / so với..."),
                    listOf("VT3 (-len/-ten)", "kävellä / hymyillä / juosta", "kävellen / hymyillen / juosten", "đi bộ / vừa cười / chạy bộ"),
                    listOf("VT4 (-ten)", "verrata / haluta", "verraten / haluten", "khá là / muốn..."),
                    listOf("VT5 (-ten)", "valita / harkita", "valiten / harkiten", "lựa chọn / cân nhắc kỹ")
                ),
                footnoteVi = "Cụm thời gian cố định dùng -en: 'vuodesta 2020 lähtien' (kể từ năm 2020 trở đi — từ 'lähteä' → lähtien!) và 'tästä lähtien' (từ nay trở đi)!"
            )
        ),
        exceptionsVi = listOf(
            "**Elatiivi + lähtien / alkaen** (= 'kể từ ... trở đi'): *maanantaista **lähtien*** (từ thứ Hai trở đi), *tästä **lähtien*** (từ giờ trở đi), *syksystä **alkaen*** (bắt đầu từ mùa thu) — rất hay dùng trong thông báo và YKI!",
            "**mukaan lukien** = bao gồm cả (*Hinta on 50 euroa **mukaan lukien** aamiainen* — từ *lukea → lukien*!).",
            "**verraten** (từ *verrata*) còn đứng độc lập làm trạng từ nghĩa là **'tương đối / khá'** (*Ilma on **verraten** lämmin*)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Menen töihin **kävellen** tai **pyöräillen**.", "Tôi đi làm bằng cách đi bộ hoặc đạp xe.", "kävellä → kävellen; pyöräillä → pyöräillen."),
            GrammarRichExample("Dễ", "Hän tervehti minua **hymyillen** ja lähti **juosten** bussipysäkille.", "Cô ấy mỉm cười chào tôi rồi chạy ra trạm xe buýt.", "hymyillä → hymyillen; juosta → juosten."),
            GrammarRichExample("Trung bình", "**Totta puhuen** en tiennyt asiasta mitään, ja **suoraan sanoen** olen yllättynyt.", "Nói thật thì tôi không biết gì về chuyện đó, và nói thẳng ra là tôi rất bất ngờ.", "2 cụm thành ngữ vàng mở câu cực tự nhiên!"),
            GrammarRichExample("Trung bình", "Lapset tulivat kotiin **laulaen** ja **nauraen**, vaikka ulkona satoi.", "Lũ trẻ vừa hát vừa cười đi về nhà dù ngoài trời đang mưa.", "laulaa → laulaen; nauraa → nauraen."),
            GrammarRichExample("Khó", "Ensi maanantaista **lähtien** kahvila on auki joka päivä, sunnuntait **mukaan lukien**.", "Kể từ thứ Hai tới, quán cà phê mở cửa mỗi ngày, bao gồm cả Chủ nhật.", "Elatiivi + lähtien; mukaan lukien."),
            GrammarRichExample("Khó", "Hän toimi **harkiten** ja ratkaisi kiistan **kuunnellen** molempia osapuolia rauhallisesti.", "Ông ấy hành động đầy cân nhắc và giải quyết tranh chấp trong khi bình tĩnh lắng nghe cả hai phía.", "harkita → harkiten; kuunnella → kuunnellen.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän lähti itkeen / lukeen.", "Hän lähti itkien / lukien.", "Động từ VT1 đuôi -ea/-eä đổi -e- thành -i- trước -en (itkeä → itkien, lukea → lukien, lähteä → lähtien)!"),
            GrammarMistakeItem("Menen töihin kävellessäni (khi ý muốn nói 'đi làm bằng cách đi bộ').", "Menen töihin kävellen (hoặc: jalan).", "-essa/-essä diễn tả thời gian đồng thời ('trong khi đang đi bộ'); phương thức di chuyển phải dùng -en (kävellen, pyöräillen, juosten)!"),
            GrammarMistakeItem("Hän vastasi hymyillenään.", "Hän vastasi hymyillen.", "E-infinitiivi Instruktiivi (-en) KHÔNG BAO GIỜ mang hậu tố sở hữu!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "-en (cách thức/đồng hành: kävellen, hymyillen) vs. -malla/-mällä (phương tiện/giải pháp: harjoittelemalla, #92)",
                differenceVi = "**-en** thiên về **tư thế, biểu cảm, cách di chuyển trực quan** đi cùng hành động (*kävellen, hymyillen, laulaen, itkien*). **-malla/-mällä** nhấn mạnh **phương pháp, công cụ, nguyên nhân đạt được kết quả** (*Opin suomea **lukemalla** ja **puhumalla***).",
                exampleFi = "Hän tuli sisään **hymyillen** (biểu cảm). ≠ Hän voitti **harjoittelemalla** (phương pháp).",
                exampleVi = "Hai dạng bổ sung cho nhau rất tự nhiên!"
            )
        ),
        registerComparisonVi = "Các dạng *-en* phổ biến như **kävellen, pyöräillen, juosten, hymyillen, totta puhuen, suoraan sanoen, tästä lähtien** được dùng hàng ngày trong cả **puhekieli** lẫn **kirjakieli**!",
        registerPairs = listOf(
            "Menen tänään töihin kävellen." to "Mä meen tänään töihin kävellen.",
            "Totta puhuen en tiedä." to "Totta puhuen mä en tiiä.",
            "Tästä lähtien opiskelen enemmän." to "Täst lähtien mä opiskelen enemmän."
        ),
        memoryTipDetailedVi = "**Mẹo 'Cắt -essa thành -EN · Không sở hữu · Nhớ VT1 e→i':** *kävellä → **kävellen**, hymyillä → **hymyillen**, juosta → **juosten**, lukea → **lukien**, lähteä → **lähtien***. Ghi nhớ thêm 3 cụm vàng YKI: **totta puhuen**, **suoraan sanoen**, **tästä lähtien**!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Tạo dạng -en cho: kävellä, juosta, itkeä, tehdä.", "kävellen / juosten / itkien / tehden", "kävellä→kävellen; juosta→juosten; itkeä (e→i!)→itkien; tehdä (-den)→tehden."),
            GrammarSelfCheckItem("2. Điền cụm cố định phù hợp: '____ (nói thẳng ra) en pidä tästä ideasta, mutta ensi viikosta ____ (kể từ) kokeilen sitä.'", "Suoraan sanoen / lähtien", "suoraan sanoen; Elatiivi + lähtien."),
            GrammarSelfCheckItem("3. Dịch: 'Cô ấy rời phòng vừa khóc vừa nói nhỏ.'", "Hän lähti huoneesta itkien ja hiljaa puhuen.", "itkeä → itkien; puhua → puhuen (không gắn hậu tố sở hữu).")
        )
    ),

    "lauseenvastike_kseni_tarkoitus" to GrammarFormulaDetail(
        formulaId = "lauseenvastike_kseni_tarkoitus",
        meaningAndUsageVi = """
            **Mệnh đề rút gọn mục đích — A-infinitiivi Translatiivi (*-kse- + hậu tố sở hữu*):** diễn tả **mục đích ("để / cốt để...")** một cách cực kỳ gọn gàng và trang trọng, thay thế cho mệnh đề ***jotta + động từ*** **khi CẢ HAI VẾ CÓ CÙNG CHỦ NGỮ**!

            **2 ứng dụng vàng (B1–B2):**
            1. **Chỉ mục đích hành động (cùng chủ ngữ):**
               - *Opiskelen suomea **löytääkseni** hyvän työpaikan.* (= *...jotta löytäisin hyvän työpaikan* — Tôi học tiếng Phần để tìm được việc tốt.)
               - *Hän säästää rahaa **ostaakseen** asunnon.* (= *...jotta hän voisi ostaa asunnon.*)
            2. **Các cụm mở đầu ý kiến & trình độ kiến thức cực hay cho YKI B1–B2:**
               - ***tietääkseni*** (theo tôi được biết) · ***muistaakseni*** (theo tôi nhớ) · ***nähdäkseni*** (theo tôi thấy) · ***käsittääkseni*** (theo tôi hiểu) · ***ymmärtääkseni*** (theo cách hiểu của tôi)!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy NGUYÊN MẪU TỪ ĐIỂN (A-infinitiivi) giữ nguyên 100% + -kse-",
                detailVi = "• **QUY TẮC DỄ NHẤT TRONG TẤT CẢ CÁC MỆNH ĐỀ RÚT GỌN:** KHÔNG cần tìm thân, KHÔNG cần đổi K-P-T, KHÔNG cần hòa âm! Cứ lấy nguyên si dạng từ điển rồi dán **-kse-** vào đuôi!\n  - *oppia → oppiakse-* | *löytää → löytääkse-* | *tehdä → tehdäks-* → *tehdäkse-* | *nähdä → nähdäkse-* | *opiskella → opiskellakse-* | *tavata → tavatakse-* | *päästä → päästäkse-* | *saada → saadakse-*."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · BẮT BUỘC gắn Hậu tố sở hữu khớp với CHỦ NGỮ câu!",
                detailVi = "• *minä* → **-kseni** (*oppiakseni*)\n• *sinä* → **-ksesi** (*oppiaksesi*)\n• *hän / he* → **-kseen** (*oppiakseen* — ngôi 3 kéo dài *e* + *n*!)\n• *me* → **-ksemme** (*oppiaksemme*)\n• *te* → **-ksenne** (*oppiaksenne*)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Kiểm tra điều kiện CÙNG CHỦ NGỮ & KHÔNG đặt dấu phẩy!",
                detailVi = "• Chỉ dùng khi chủ ngữ làm hành động chính **CŨNG CHÍNH LÀ** chủ ngữ làm hành động mục đích.\n• Nếu 2 vế **khác chủ ngữ** (*Tôi nói chậm để **bạn** hiểu*) → **KHÔNG** dùng *-kseni*, phải dùng ***jotta*** (*Puhun hitaasti, **jotta** sinä ymmärrät*)!\n• **KHÔNG có dấu phẩy** trước cụm *-kseni*!"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia A-infinitiivi Translatiivi đủ 6 ngôi (mẫu: oppia, tehdä, päästä)",
                headers = listOf("Chủ ngữ", "oppia (học được)", "tehdä (làm)", "päästä (đạt/vào được)"),
                rows = listOf(
                    listOf("minä", "oppiakseni", "tehdäkseni", "päästäkseni"),
                    listOf("sinä", "oppiaksesi", "tehdäksesi", "päästäksesi"),
                    listOf("hän", "oppiakseen", "tehdäkseen", "päästäkseen"),
                    listOf("me", "oppiaksemme", "tehdäksemme", "päästäksemme"),
                    listOf("te", "oppiaksenne", "tehdäksenne", "päästäksenne"),
                    listOf("he", "oppiakseen", "tehdäkseen", "päästäkseen")
                ),
                footnoteVi = "Cụm mở ý kiến cực đắt giá (ngôi minä): tietääkseni, muistaakseni, nähdäkseni, ymmärtääkseni, käsittääkseni!"
            )
        ),
        exceptionsVi = listOf(
            "**Tân ngữ toàn phần số ít** trong cụm *-kseni* vẫn chia **-n** bình thường (*Säästän rahaa **ostaakseni uuden auton*** — giống câu chủ động *ostan uuden auton*!).",
            "Khi mệnh đề chính là **bị động hoặc câu ngôi 0** (không nêu chủ thể cụ thể), hậu tố sở hữu ở *-kse-* mặc định dùng ngôi 3 **-kseen**: ***Opiskellakseen** tehokkaasti täytyy nukkua hyvin* (= Để học hiệu quả thì phải ngủ ngon)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Opiskelen kovasti **päästäkseni** yliopistoon.", "Tôi học chăm chỉ để đậu vào đại học.", "päästä + -kse- + -ni (minä); không có dấu phẩy!"),
            GrammarRichExample("Dễ", "**Tietääkseni** kauppa on tänään auki yhdeksään asti.", "Theo tôi được biết thì hôm nay cửa hàng mở cửa tới 9 giờ.", "tietää → tietääkseni."),
            GrammarRichExample("Trung bình", "Hän heräsi kuudelta **ehtiäkseen** ensimmäiseen junaan.", "Anh ấy thức dậy lúc 6 giờ để kịp chuyến tàu đầu tiên.", "ehtiä + -kse- + -en (ngôi 3 hän)."),
            GrammarRichExample("Trung bình", "**Muistaakseni** tapasimme ensi kerran Tampereella kaksi vuotta sitten.", "Theo tôi nhớ thì chúng ta gặp nhau lần đầu ở Tampere hai năm trước.", "muistaa → muistaakseni."),
            GrammarRichExample("Khó", "Teimme kovasti töitä **saadaksemme** projektin valmiiksi ajoissa ja **tehdäksemme** hyvän vaikutuksen asiakkaaseen.", "Chúng tôi đã làm việc hết mình để hoàn thành dự án đúng hạn và tạo ấn tượng tốt với khách hàng.", "me → saadaksemme, tehdäksemme."),
            GrammarRichExample("Khó", "**Nähdäkseni** tämä uudistus on tarpeellinen, mutta **onnistuakseen** se vaatii lisää resursseja.", "Theo tôi thấy cuộc cải cách này là cần thiết, nhưng để thành công thì nó đòi hỏi thêm nguồn lực.", "nähdäkseni (tôi thấy); onnistuakseen (chủ ngữ là 'se' → ngôi 3!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Opiskelen suomea, löytääkseni työtä.", "Opiskelen suomea löytääkseni työtä.", "KHÔNG đặt dấu phẩy trước cụm rút gọn mục đích (-kseni)!"),
            GrammarMistakeItem("Hän lähti ajoissa ehtiäkse junaan.", "Hän lähti ajoissa ehtiäkseen junaan.", "BẮT BUỘC phải có hậu tố sở hữu sau -kse- (hän → -kseen, minä → -kseni)!"),
            GrammarMistakeItem("Puhun hitaasti ymmärtääksesi paremmin.", "Puhun hitaasti, jotta sinä ymmärtäisit paremmin.", "Chủ ngữ chính (minä) KHÁC chủ ngữ mục đích (sinä) → KHÔNG được dùng -ksesi, phải dùng mệnh đề 'jotta'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "-kse- + sở hữu (cùng chủ ngữ) vs. jotta (cùng hoặc khác chủ ngữ)",
                differenceVi = "*Säästän rahaa **ostaakseni** auton* = *Säästän rahaa, **jotta** voisin ostaa auton*. Khi cùng chủ ngữ, dùng *-kseni* làm văn viết cô đọng, chuyên nghiệp hơn hẳn (đặc biệt trong email & bài luận YKI B1–B2!).",
                exampleFi = "Kirjoitan teille **kysyäkseni** kurssin aikataulusta.",
                exampleVi = "Câu mở đầu email trang trọng chuẩn mực bậc nhất!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cụm mục đích *-kseni* ít dùng (thay bằng *et*: *Mä heräsin aikasin, et mä ehdin junaan*), NHƯNG các cụm cố định **tietääkseni, muistaakseni, käsittääkseni** lại cực kỳ thông dụng cả trong lời nói hàng ngày!",
        registerPairs = listOf(
            "Heräsin aikaisin ehtiäkseni junaan." to "Mä heräsin aikasii, et mä ehdin junaan.",
            "Tietääkseni hän asuu Espoossa." to "Tietääkseni se asuu Espoos.",
            "Muistaakseni kokous alkaa kymmeneltä." to "Muistaakseni kokous alkaa kymmenelt."
        ),
        memoryTipDetailedVi = "**Mẹo 'Từ điển + -KSE- + Sở hữu (Không phẩy!)':** *oppia → oppiakseni, tehdä → tehdäkseni, päästä → päästäkseen*. Nhớ 3 cụm vàng bỏ túi thi YKI: **tietääkseni** (theo tôi biết), **muistaakseni** (theo tôi nhớ), **Kirjoitan teille kysyäkseni...** (Tôi viết thư để hỏi...)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Rút gọn dùng -kse- + sở hữu: 'Hän muutti Suomeen, jotta hän opiskelisi yliopistossa.'", "Hän muutti Suomeen opiskellakseen yliopistossa.", "Nguyên mẫu 'opiskella' + -kse- + -en (hän); bỏ dấu phẩy!"),
            GrammarSelfCheckItem("2. Điền dạng đúng: 'Teemme parhaamme ____ (onnistua — me) kokeessa.'", "onnistuaksemme", "onnistua + -kse- + -mme (chủ ngữ me)."),
            GrammarSelfCheckItem("3. Câu nào KHÔNG thể rút gọn bằng -kse-: (A) Säästän rahaa, jotta matkustaisin; (B) Selitän tarkasti, jotta sinä ymmärtäisit?", "(B) vì 2 mệnh đề khác chủ ngữ (minä vs. sinä)!", "Cấu trúc -kse- chỉ dùng khi 2 hành động có cùng chủ ngữ.")
        )
    ),

    "lauseenvastike_malla_keino" to GrammarFormulaDetail(
        formulaId = "lauseenvastike_malla_keino",
        meaningAndUsageVi = """
            **MA-infinitiivi Adessiivi (*-malla / -mällä*):** diễn tả **phương tiện, phương pháp hoặc cách thức** để làm/đạt được điều gì đó ("bằng cách làm..."). Đây là một trong những cấu trúc dễ dùng nhất, xuất hiện cực nhiều trong cả văn nói lẫn văn viết YKI B1–B2!

            **Khi nào dùng:**
            • Trả lời câu hỏi *"Miten? Millä tavalla?"* (Bằng cách nào?):
              - *Opin suomea **puhumalla** ja **kuuntelemalla**.* (Tôi học tiếng Phần bằng cách nói và nghe.)
              - *Säästät rahaa **tekemällä** ruokaa itse.* (Bạn tiết kiệm tiền bằng cách tự nấu ăn.)
              - *Hän paransi kuntoaan **kävelemällä** joka päivä.* (Anh ấy cải thiện sức khỏe bằng cách đi bộ mỗi ngày.)
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân ngôi 'he' (bỏ -vat/-vät, LUÔN THÂN MẠNH!) + -malla / -mällä",
                detailVi = "• **Có a, o, u → -malla:** *puhua → **puhumalla***, *lukea → **lukemalla***, *ostaa → **ostamalla***, *harjoitella → **harjoittelemalla***, *kuunnella → **kuuntelemalla***, *siivota → **siivoamalla***, *tapaamalla*.\n• **Chỉ có ä, ö, y, e, i → -mällä:** *tehdä → **tekemällä***, *nähdä → **näkemällä***, *syödä → **syömällä***, *kävellä → **kävelemällä***, *opiskella → **opiskelemalla***, *vähentää → **vähentämällä***, *valita → **valitsemalla***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · KHÔNG gắn hậu tố sở hữu, KHÔNG đặt dấu phẩy!",
                detailVi = "• Dạng **-malla/-mällä** giống hệt nhau cho cả 6 ngôi (*minä, sinä, hän, me, te, he*) và cả câu ngôi 0 (*Harjoittelemalla oppii!* = Có luyện tập mới giỏi!).\n• Tân ngữ đi kèm vẫn chia bình thường (*tekemällä **ruokaa***, *lukemalla **tämän kirjan***)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tạo -malla / -mällä cho cả 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "Thân ngôi he", "-malla / -mällä"),
                rows = listOf(
                    listOf("VT1", "puhua / lukea / säästää", "puhu- / luke- / säästä-", "puhumalla / lukemalla / säästämällä"),
                    listOf("VT2", "syödä / tehdä / käydä", "syö- / teke- / käy-", "syömällä / tekemällä / käymällä"),
                    listOf("VT3", "kävellä / harjoitella", "kävele- / harjoittele-", "kävelemällä / harjoittelemalla"),
                    listOf("VT4", "siivota / pelata / varata", "siivoa- / pelaa- / varaa-", "siivoamalla / pelaamalla / varaamalla"),
                    listOf("VT5", "valita / merkitä", "valitse- / merkitse-", "valitsemalla / merkitsemällä"),
                    listOf("VT6", "vähetä / lämmetä", "vähene- / lämpene-", "vähenemällä / lämpenemällä")
                ),
                footnoteVi = "Mẹo học ngôn ngữ nổi tiếng ở Phần Lan: 'Tekemällä oppii!' (Làm nhiều khắc giỏi!)"
            )
        ),
        exceptionsVi = listOf(
            "**Tương phản cực đẹp:** muốn nhấn mạnh làm bằng cách A **chứ không phải** B, ghép trực tiếp với **-matta/-mättä** (#93) hoặc *ei*: *Autat luontoa **kierrättämällä** etkä **heittämällä** roskia luontoon.*"
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Tekemällä** oppii ja **harjoittelemalla** tulee mestariksi!", "Làm nhiều khắc giỏi và luyện tập nhiều sẽ thành bậc thầy!", "Ngôi 0 cực tự nhiên."),
            GrammarRichExample("Dễ", "Säästän rahaa **tekemällä** ruokaa kotona ja **kulkemalla** pyörällä.", "Tôi tiết kiệm tiền bằng cách tự nấu ăn ở nhà và đi lại bằng xe đạp.", "tehdä → tekemällä; kulkea → kulkemalla."),
            GrammarRichExample("Trung bình", "Voit parantaa suomen taitoasi **lukemalla** selkouutisia ja **kuuntelemalla** podcasteja.", "Bạn có thể cải thiện trình độ tiếng Phần bằng cách đọc tin tức dễ hiểu và nghe podcast.", "lukea → lukemalla; kuunnella → kuuntelemalla (K-P-T ngược nt!)."),
            GrammarRichExample("Trung bình", "Pääset asemalle nopeimmin **ottamalla** raitiovaunun numero kolme.", "Bạn đến ga nhanh nhất bằng cách bắt tàu điện số 3.", "ottaa → ottamalla (giữ tt mạnh!)."),
            GrammarRichExample("Khó", "Yritys lisäsi myyntiään **kehittämällä** verkkokauppaa ja **kuuntelemalla** asiakkaiden toiveita.", "Công ty đã tăng doanh số bằng cách phát triển cửa hàng trực tuyến và lắng nghe mong muốn của khách hàng.", "kehittää → kehittämällä (giữ tt mạnh!)."),
            GrammarRichExample("Khó", "Jokainen voi torjua ilmastonmuutosta **vähentämällä** kulutusta, **valitsemalla** julkisen liikenteen ja **kierrättämällä** jätteet.", "Mỗi người đều có thể chống biến đổi khí hậu bằng cách giảm tiêu dùng, chọn giao thông công cộng và tái chế rác thải.", "Câu mẫu lập luận giải pháp cực mạnh cho bài viết YKI B2!")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Opin suomea puhulla / tehmällä.", "Opin suomea puhumalla / tekemällä.", "Phải lấy thân ngôi 'he' (tekevät → tekemällä) + -malla/-mällä!"),
            GrammarMistakeItem("Säästän rahaa otamalla bussin.", "Säästän rahaa ottamalla bussin.", "MA-infinitiivi dùng THÂN MẠNH (ottavat → ottamalla, không hạ tt→t)!"),
            GrammarMistakeItem("Opin puhumallani suomea.", "Opin puhumalla suomea.", "-malla/-mällä KHÔNG nhận hậu tố sở hữu!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "-malla/-mällä (bằng cách làm) vs. -matta/-mättä (mà không làm)",
                differenceVi = "Cặp khẳng định ↔ phủ định hoàn hảo của MA-infinitiivi! Cùng lấy từ thân ngôi *he* (MẠNH), chỉ đổi đuôi **-malla ↔ -matta**!",
                exampleFi = "Opin **harjoittelemalla** (bằng cách luyện tập) ≠ En opi **harjoittelematta** (nếu không luyện tập).",
                exampleVi = "Hai đuôi cực dễ nhớ và hiệu quả cao nhất khi lập luận!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **-malla/-mällä** dùng cực kỳ phổ biến y hệt kirjakieli, chỉ rút gọn nhẹ âm cuối thành **-mal/-mäl** (*tekemäl, puhumal, harjoittelemal*).",
        registerPairs = listOf(
            "Opin parhaiten kuuntelemalla ja puhumalla." to "Mä opin parhaiten kuuntelemal ja puhumal.",
            "Säästät rahaa tekemällä ruokaa itse." to "Sä säästät rahaa tekemäl ruokaa ite.",
            "Pääset perille kääntymällä vasemmalle." to "Sä pääset perille kääntymäl vasemmalle."
        ),
        memoryTipDetailedVi = "**Mẹo 'Thân HE + -MALLA/-MÄLLÄ = BẰNG CÁCH...':** Gặp câu hỏi giải pháp trong thi Nói/Viết YKI (*Miten voimme parantaa...?*), cứ bung ngay chuỗi **tekemällä, vähentämällä, valitsemalla, harjoittelemalla** — dễ nhớ, ít lỗi, điểm ngữ pháp cực cao!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng -malla/-mällä: 'Pysyt terveenä ____ (syödä) monipuolisesti ja ____ (nukkua) tarpeeksi.'", "syömällä / nukkumalla", "syövät → syömällä; nukkuvat → nukkumalla (giữ kk mạnh!)."),
            GrammarSelfCheckItem("2. Điền đúng dạng -malla/-mällä: 'Voit auttaa ____ (tehdä) ruokaa ja ____ (siivota) keittiön.'", "tekemällä / siivoamalla", "tekevät → tekemällä; siivoavat → siivoamalla."),
            GrammarSelfCheckItem("3. Dịch: 'Bạn sẽ học tiếng Phần Lan nhanh hơn bằng cách đọc báo mỗi ngày.'", "Opit suomea nopeammin lukemalla lehtiä joka päivä.", "lukevat → lukemalla.")
        )
    ),

    "lauseenvastike_matta_ilman" to GrammarFormulaDetail(
        formulaId = "lauseenvastike_matta_ilman",
        meaningAndUsageVi = """
            **MA-infinitiivi Abessiivi (*-matta / -mättä*):** diễn tả ý **"mà không làm gì"** (dạng phủ định của *-malla/-mällä* #92) hoặc **"vẫn chưa được làm xong"** khi đi với *olla / jäädä*!

            **2 cách dùng cực kỳ phổ biến mỗi ngày:**
            1. **Làm việc A mà KHÔNG làm việc B:**
               - *Hän lähti **sanomatta** mitään.* (Anh ấy rời đi mà không nói lời nào.)
               - *Lähdin kotoa **syömättä** aamupalaa.* (Tôi ra khỏi nhà mà không ăn sáng.)
               - *Hän läpäisi kokeen **lukematta** yhtään!* (Cậu ấy qua môn mà chẳng học tí nào!)
            2. **Trạng thái "vẫn chưa được làm" (với *olla* hoặc *jäädä*):**
               - *Lasku on vielä **maksamatta**.* (Hóa đơn vẫn chưa được trả.)
               - *Kotitehtävät jäivät **tekemättä**.* (Bài tập về nhà bị bỏ dở chưa làm.)
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân ngôi 'he' (bỏ -vat/-vät, LUÔN THÂN MẠNH!) + -matta / -mättä",
                detailVi = "• **Có a, o, u → -matta:** *sanoa → **sanomatta***, *lukea → **lukematta***, *maksaa → **maksamatta***, *odottaa → **odottamatta***, *katsoa → **katsomatta***, *siivota → **siivoamatta***, *huomata → **huomaamatta***.\n• **Chỉ có ä, ö, y, e, i → -mättä:** *syödä → **syömättä***, *tehdä → **tekemättä***, *nähdä → **näkemättä***, *pestä → **pesemättä***, *tietää → **tietämättä***, *kysyä → **kysymättä***, *välittää → **välittämättä***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · BẮT BUỘC chia tân ngữ bên trong cụm -matta/-mättä ở PARTITIIVI!",
                detailVi = "• Vì *-matta/-mättä* mang nghĩa **PHỦ ĐỊNH**, mọi tân ngữ đi kèm phải chia **Partitiivi**:\n  - *Lähdin kotoa syömättä **aamupalaa**.* (KHÔNG dùng *aamupalan*!)\n  - *Hän meni pois sanomatta **sanaakaan**.* (không nói một lời nào!)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · ĐẶC BIỆT: Khi khác chủ ngữ (chủ thể khác không biết/không thấy) → đặt Genetiivi phía trước!",
                detailVi = "• *Lähdin **kenenkään huomaamatta**.* (Tôi rời đi mà không ai hay biết!)\n• *He järjestivät juhlat **minun tietämättäni**.* (Họ tổ chức tiệc mà tôi không hề biết — đại từ có thể thêm hậu tố sở hữu!)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng tạo -matta / -mättä cho cả 6 nhóm động từ",
                headers = listOf("Nhóm", "Nguyên mẫu", "Thân ngôi he", "-matta / -mättä"),
                rows = listOf(
                    listOf("VT1", "sanoa / maksaa / kysyä", "sano- / maksa- / kysy-", "sanomatta / maksamatta / kysymättä"),
                    listOf("VT2", "syödä / tehdä / nähdä", "syö- / teke- / näke-", "syömättä / tekemättä / näkemättä"),
                    listOf("VT3", "pestä / ajatella / kuunnella", "pese- / ajattele- / kuuntele-", "pesemättä / ajattelematta / kuuntelematta"),
                    listOf("VT4", "huomata / siivota / pelätä", "huomaa- / siivoa- / pelkää-", "huomaamatta / siivoamatta / pelkäämättä"),
                    listOf("VT5", "häiritä / valita", "häiritse- / valitse-", "häiritsemättä / valitsematta"),
                    listOf("VT6", "vanheta / lämmetä", "vanhene- / lämpene-", "vanhenematta / lämpenemättä")
                ),
                footnoteVi = "Cụm cực hay dùng: 'jäädä tekemättä / maksamatta / näkemättä' (bị bỏ sót chưa làm/trả/xem) và 'silti / siitä välittämättä' (bất chấp điều đó)."
            )
        ),
        exceptionsVi = listOf(
            "**KHÔNG BAO GIỜ ghép *ilman* đứng trước *-matta/-mättä*!** (*ilman syömättä* ❌ → chỉ nói ***syömättä*** ✅; giống hệt lỗi lặp *ilman rahatta* ở #23!).",
            "**sanoa → sanomattakin selvä** (rõ ràng không cần nói cũng biết!) và **ajasta riippumatta** (bất kể thời gian — từ *riippua*!), **säästä riippumatta** (bất kể thời tiết — cụm B2 siêu đẹp!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Hän lähti pois **sanomatta** mitään.", "Anh ấy bỏ đi mà không nói gì cả.", "sanoa → sanomatta + Part. 'mitään'."),
            GrammarRichExample("Dễ", "Vuokra on vielä **maksamatta**, ja astiat ovat **pesemättä**.", "Tiền thuê nhà vẫn chưa được trả, và bát đĩa vẫn chưa được rửa.", "olla + -matta/-mättä (trạng thái chưa xong)."),
            GrammarRichExample("Trung bình", "Kiireen takia lähdin töihin **syömättä** aamupalaa, ja sähköpostini jäi **lähettämättä**.", "Vì vội tôi đi làm mà không ăn sáng, và email của tôi bị quên chưa gửi.", "syömättä + Part. 'aamupalaa'; jäädä + lähettämättä."),
            GrammarRichExample("Trung bình", "Tule käymään **epäröimättä**, ja kysy rohkeasti **pelkäämättä** virheitä!", "Hãy ghé chơi đừng ngần ngại, và cứ mạnh dạn hỏi mà không sợ sai nhé!", "pelätä (∅→k ở thân he: pelkäävät!) → pelkäämättä."),
            GrammarRichExample("Khó", "Ulkoilemme joka päivä **säästä riippumatta**, ja yritän puhua suomea **välittämättä** pienistä virheistä.", "Chúng tôi ra ngoài mỗi ngày bất kể thời tiết, và tôi cố gắng nói tiếng Phần mà không bận tâm đến những lỗi nhỏ.", "Elatiivi + riippumatta; välittämättä + Elatiivi."),
            GrammarRichExample("Khó", "Lapsi hiipi ulos huoneesta **kenenkään huomaamatta** ja otti keksin **kysymättä** lupaa.", "Đứa bé lẻn ra khỏi phòng mà không ai hay biết và lấy bánh quy mà không xin phép.", "Khác chủ ngữ: kenenkään (Gen.) huomaamatta; kysymättä + Part. 'lupaa'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Lähdin kotoa ilman syömättä.", "Lähdin kotoa syömättä.", "Tuyệt đối KHÔNG thêm 'ilman' trước -matta/-mättä vì bản thân -matta đã có nghĩa 'không'!"),
            GrammarMistakeItem("Hän lähti lukematta kirjan.", "Hän lähti lukematta kirjaa.", "Cụm -matta/-mättä mang nghĩa phủ định nên tân ngữ BẮT BUỘC chia Partitiivi (kirjaa)!"),
            GrammarMistakeItem("Työ jäi tehmättä / pelämättä.", "Työ jäi tekemättä / pelkäämättä.", "Lấy từ thân ngôi 'he' (tekevät → tekemättä; pelkäävät → pelkäämättä)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Työ jäi tekemättä (bị bỏ dở chưa làm) vs. En tehnyt työtä (tôi đã không làm)",
                differenceVi = "*En tehnyt työtä* chỉ đơn thuần tường thuật tôi không làm (chủ động). *Työ **jäi tekemättä*** nhấn mạnh nhẹ nhàng rằng vì bận/quên/hoàn cảnh mà công việc bị sót lại chưa làm xong — rất lịch sự và tự nhiên trong tiếng Phần Lan!",
                exampleFi = "Kiireen takia tämä tehtävä **jäi tekemättä**.",
                exampleVi = "Cách diễn đạt giảm nhẹ lỗi cực kỳ thông dụng ở công sở Phần Lan!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, **-matta/-mättä** dùng cực kỳ nhiều mỗi ngày y hệt kirjakieli, chỉ rút gọn nhẹ âm cuối đôi khi (*tekemättä / tekemät*, *sanomatta*, *jäi maksamatta*, *lähti syömättä*)!",
        registerPairs = listOf(
            "Lähdin kotoa syömättä aamupalaa." to "Mä lähdin kotoo syömättä aamupalaa.",
            "Lasku jäi maksamatta." to "Lasku jäi maksamatta.",
            "Hän meni pois sanomatta mitään." to "Se meni pois sanomatta mitää."
        ),
        memoryTipDetailedVi = "**Mẹo 'KHÔNG ILMAN + THÂN HE + -MATTA + PARTITIIVI':** Chỉ cần nhớ 3 mẫu vàng dùng quanh năm: **sanomatta mitään** (không nói lời nào), **jäi tekemättä / maksamatta** (bị sót chưa làm/trả), và **säästä riippumatta** (bất kể thời tiết)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Điền đúng dạng: 'Hän meni ulos ____ (ottaa) ____ (takki) mukaan.'", "ottamatta takkia", "ottavat → ottamatta (giữ tt mạnh!); tân ngữ Partitiivi 'takkia'."),
            GrammarSelfCheckItem("2. Sửa 2 lỗi trong câu: 'Hän lähti ilman syömättä aamupalan.'", "Hän lähti syömättä aamupalaa.", "1) Bỏ 'ilman'; 2) Đổi 'aamupalan' sang Partitiivi 'aamupalaa'."),
            GrammarSelfCheckItem("3. Dịch: 'Bài tập về nhà vẫn chưa làm (tehdä) và email bị bỏ sót chưa gửi (lähettää).'", "Kotitehtävät ovat vielä tekemättä, ja sähköposti jäi lähettämättä.", "olla tekemättä; jäädä lähettämättä.")
        )
    ),

    "referatiivirakenne_van_neen" to GrammarFormulaDetail(
        formulaId = "referatiivirakenne_van_neen",
        meaningAndUsageVi = """
            **Referatiivirakenne (Cấu trúc tường thuật rút gọn — *-van/-vän* · *-neen*):** là một trong những cấu trúc đỉnh cao của tiếng Phần Lan B2–C1, xuất hiện dày đặc trên **báo Yle, tin tức thời sự và văn bản học thuật**, dùng để **rút gọn mệnh đề phụ *että*** sau các động từ nhận thức, giác quan và phát ngôn (*sanoa, kertoa, tietää, luulla, uskoa, huomata, nähdä, kuulla, väittää, arvioida, todeta*)!

            **Nhìn 2 ví dụ là hiểu ngay bản chất:**
            • Mệnh đề *että* (B1): *Tiedän, **että hän asuu** Helsingissä.* → Referatiivi (B2): *Tiedän **hänen asuvan** Helsingissä.* (hành động cùng thời điểm / tương lai → **-van/-vän**).
            • Mệnh đề *että* (B1): *Kuulin, **että hän muutti** Turkuun.* → Referatiivi (B2): *Kuulin **hänen muuttaneen** Turkuun.* (hành động đã xảy ra trước đó → **-neen**).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Chọn thì của phân từ: Đồng thời / Tương lai (-van/-vän) vs. Đã xảy ra trước (-neen)",
                detailVi = "• **Hành động diễn ra CÙNG LÚC hoặc SAU động từ chính:** dùng **VA-partisiippi Genetiivi (-van / -vän)** (*tulevan, asuvan, tekevän, olevan, voivan*).\n• **Hành động ĐÃ XẢY RA TRƯỚC động từ chính:** dùng **NUT-partisiippi Genetiivi (-neen / -leen / -reen / -seen)** (*tulleen, asuneen, tehneen, olleen, muuttaneen, nousseen*)."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · Xử lý CHỦ NGỮ của mệnh đề 'että' (Khác chủ ngữ vs. Cùng chủ ngữ!)",
                detailVi = "• **KHÁC chủ ngữ:** chuyển chủ ngữ của mệnh đề *että* sang **Genetiivi** (cả số ít lẫn số nhiều!) đặt trước phân từ:\n  - *Näin, että **bussi tulee*** → *Näin **bussin tulevan**.*\n  - *Tiedän, että **lapset nukkuvat*** → *Tiedän **lasten nukkuvan**.* (phân từ LUÔN ở số ít *-van / -neen*, KHÔNG chia số nhiều!)\n• **CÙNG chủ ngữ:** bỏ chủ ngữ lặp, gắn **Hậu tố sở hữu** trực tiếp vào phân từ (nhớ rụng *-n* cuối trước hậu tố sở hữu!):\n  - *Hän sanoi, että hän tulee* → *Hän sanoi **tulevansa**.*\n  - *Hän kertoi, että hän on käynyt Lapissa* → *Hän kertoi **käyneensä** Lapissa.*\n  - *Uskon, että onnistun* → *Uskon **onnistuvani**.*\n  - *Muistamme, että näimme hänet* → *Muistamme **nähneemme** hänet.*"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Dạng Bị động trong Referatiivirakenne (-tavan/-ttavan · -tun/-ttun)",
                detailVi = "• **Hiện tại / tương lai bị động:** *Uskon päätöksen **tehtävän** huomenna.* (= *Uskon, että päätös tehdään huomenna.*) | *Kuulin talon **rakennettavan** tänne.*\n• **Quá khứ bị động:** *Luin uutisista sillan **avatun** eilen.* (= *...että silta avattiin eilen.*) | *Tiesin lippujen **myydyn** loppuun.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chuyển đổi nhanh từ mệnh đề 'että' sang Referatiivirakenne",
                headers = listOf("Loại câu", "Mệnh đề 'että' (B1)", "Referatiivirakenne (B2)"),
                rows = listOf(
                    listOf("Khác CN · Hiện tại/TL", "Tiedän, että hän asuu täällä.", "Tiedän hänen asuvan täällä."),
                    listOf("Khác CN · Quá khứ", "Kuulin, että hän muutti pois.", "Kuulin hänen muuttaneen pois."),
                    listOf("Khác CN · Số nhiều", "Näin, että lapset leikkivät.", "Näin lasten leikkivän."),
                    listOf("Cùng CN · Hiện tại/TL", "Hän sanoi, että hän tulee.", "Hän sanoi tulevansa."),
                    listOf("Cùng CN · Quá khứ", "Hän sanoi, että hän kävi siellä.", "Hän sanoi käyneensä siellä."),
                    listOf("Bị động · Hiện tại/TL", "Arvioin, että työ tehdään.", "Arvioin työn tehtävän."),
                    listOf("Bị động · Quá khứ", "Kuulin, että talo myytiin.", "Kuulin talon myydyn.")
                ),
                footnoteVi = "QUY TẮC VÀNG: Phân từ trong Referatiivirakenne LUÔN ở dạng số ít (-van/-neen), kể cả khi chủ ngữ Genetiivi là số nhiều (lasten nukkuvan)!"
            )
        ),
        exceptionsVi = listOf(
            "**KHÔNG dùng Referatiivirakenne cho câu *että* PHỦ ĐỊNH!** Nếu mệnh đề phụ có *ei*, hãy giữ nguyên mệnh đề *että* (*Tiedän, **ettei** hän tule* — KHÔNG rút gọn sang *-van*!).",
            "**KHÔNG có dấu phẩy** trước Referatiivirakenne (*Tiedän **hänen asuvan** täällä* — bỏ dấu phẩy so với *Tiedän, että...*!).",
            "Động từ **toivoa** (hy vọng) và **pelätä** (sợ) dùng rất hay với Referatiivi khi cùng chủ ngữ hoặc khác chủ ngữ (*Toivon **pääseväni** kurssille* = Tôi hy vọng mình sẽ đậu vào khóa học!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Kuulin **linnun laulavan** puussa.", "Tôi nghe thấy con chim đang hót trên cây.", "Khác chủ ngữ, đồng thời: lintu → linnun (Gen.) + laulavan."),
            GrammarRichExample("Dễ", "Hän sanoi **tulevansa** kokoukseen huomenna.", "Anh ấy nói rằng anh ấy sẽ đến cuộc họp ngày mai.", "Cùng chủ ngữ hän → tulevan + -nsa → tulevansa (rụng -n!)."),
            GrammarRichExample("Trung bình", "Toivon **pääseväni** yliopistoon ja uskon **selviäväni** kokeesta hyvin.", "Tôi hy vọng mình sẽ vào được đại học và tin rằng mình sẽ vượt qua kỳ thi tốt.", "Cùng chủ ngữ minä → pääseväni, selviäväni."),
            GrammarRichExample("Trung bình", "Huomasin **hänen unohtaneen** sateenvarjonsa eteiseen.", "Tôi nhận ra rằng anh ấy đã quên ô ở hành lang.", "Hành động xảy ra trước → unohtaneen (NUT-partisiippi Gen.)."),
            GrammarRichExample("Khó", "Tutkijat arvioivat **talouden kasvavan** ensi vuonna ja **työttömyyden laskeneen** viime kuukausina.", "Các nhà nghiên cứu đánh giá rằng nền kinh tế sẽ tăng trưởng năm tới và tỷ lệ thất nghiệp đã giảm trong vài tháng qua.", "Văn phong báo chí Yle chuẩn mực: kasvavan (tương lai) vs. laskeneen (quá khứ)."),
            GrammarRichExample("Khó", "Luin lehdestä uuden kirjaston **avattavan** syksyllä ja vanhan rakennuksen **myydyn** yksityiselle ostajalle.", "Tôi đọc trên báo rằng thư viện mới sẽ được mở vào mùa thu và tòa nhà cũ đã được bán cho người mua tư nhân.", "Referatiivi bị động: avattavan (TL) và myydyn (QK).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Tiedän lasten nukkuvien.", "Tiedän lasten nukkuvan.", "Trong Referatiivirakenne, phân từ LUÔN ở dạng số ít (-van/-vän / -neen), tuyệt đối KHÔNG chia số nhiều (-vien)!"),
            GrammarMistakeItem("Hän sanoi tulevannsa / Hän kertoi, tulevansa.", "Hän sanoi tulevansa.", "1) Rụng -n trước hậu tố sở hữu (tulevan + -nsa → tulevansa); 2) KHÔNG đặt dấu phẩy!"),
            GrammarMistakeItem("Tiedän, että hänen asuvan täällä.", "Tiedän hänen asuvan täällä (hoặc: Tiedän, että hän asuu täällä).", "Không bao giờ giữ lại chữ 'että' khi đã chuyển sang Referatiivirakenne!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Referatiivirakenne (-van / -neen) vs. Mệnh đề 'että'",
                differenceVi = "Cả hai đều 100% đúng ngữ pháp. Dùng *että* khi nói chuyện bình thường hoặc khi mệnh đề phụ ở dạng **phủ định**. Dùng **Referatiivirakenne** trong báo chí, bài luận YKI B2 và các câu ngắn gọn cực tự nhiên như *Toivon pääseväni, Uskon onnistuvani, Näin hänen tulevan*!",
                exampleFi = "Uskon, **että onnistun**. = Uskon **onnistuvani**.",
                exampleVi = "Đặc biệt khi đọc báo Yle, bạn sẽ gặp Referatiivirakenne ở gần như MỌI bản tin!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, Referatiivirakenne ít dùng (thay bằng *et*: *Se sano, et se tulee*), nhưng một số câu ngắn gọn như *Mä näin sen tulevan*, *Mä luulen selviäväni*, *Se väitti nähneensä sen* vẫn rất tự nhiên!",
        registerPairs = listOf(
            "Hän sanoi tulevansa huomenna." to "Se sano, et se tulee huomenna.",
            "Kuulin hänen muuttaneen Ouluun." to "Mä kuulin, et se muutti Ouluun.",
            "Toivon pääseväni mukaan." to "Toivon, et pääsen mukaan."
        ),
        memoryTipDetailedVi = "**Mẹo 'Bỏ ETTÄ · Chủ ngữ sang Gen./Sở hữu · Động từ sang -VAN (cùng lúc/TL) hoặc -NEEN (trước đó)':** Nhớ luôn 3 khóa an toàn: (1) Phân từ **LUÔN số ít** (*lasten nukkuvan*); (2) **KHÔNG dấu phẩy**; (3) Câu phụ **phủ định** thì cứ giữ nguyên *että + ei*!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Rút gọn sang Referatiivirakenne: 'Tiedän, että hän opiskelee lääketiedettä.'", "Tiedän hänen opiskelevan lääketiedettä.", "hän → hänen (Gen.); opiskelee (hiện tại) → opiskelevan; bỏ phẩy & että."),
            GrammarSelfCheckItem("2. Rút gọn sang Referatiivirakenne: 'Hän kertoi, että hän oli asunut Japanissa.'", "Hän kertoi asuneensa Japanissa.", "Cùng chủ ngữ hän + hành động trước → asuneen + -nsa → asuneensa!"),
            GrammarSelfCheckItem("3. Rút gọn sang Referatiivirakenne: 'Kuulin, että lapset tulivat jo kotiin.'", "Kuulin lasten tulleen jo kotiin.", "lapset → lasten (Gen. pl.); phân từ số ít quá khứ 'tulleen'!")
        )
    ),

    "olla_tekevinani_rakenne" to GrammarFormulaDetail(
        formulaId = "olla_tekevinani_rakenne",
        meaningAndUsageVi = """
            **Cấu trúc giả vờ / ảo giác (*olla + -vina-/-vinä- + hậu tố sở hữu*):** là dạng Essiivi số nhiều của VA-partisiippi đi với *olla*, diễn tả hai sắc thái cực kỳ sinh động trong tiếng Phần Lan B2:
            1. **Giả vờ / làm bộ như đang làm gì:** *Hän on **nukkuvinaan*** (Anh ấy giả vờ đang ngủ), *Olin **lukevinani** kirjaa* (Tôi giả vờ đang đọc sách), *Hän oli **olevinaan** tosi kiireinen* (Anh ấy làm bộ mình bận rộn lắm).
            2. **Tưởng chừng như / có cảm giác mơ hồ là (thị giác, thính giác):** *Olin **kuulevinani** jonkin äänen* (Tôi tưởng như mình vừa nghe thấy tiếng động gì đó), *Hän oli **näkevinään** vanhan tutun* (Anh ấy thoáng tưởng như nhìn thấy người quen cũ).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Tạo VA-partisiippi từ thân ngôi 'he' (MẠNH) rồi đổi sang Essiivi số nhiều (-vina-/-vinä-)",
                detailVi = "• Lấy **VA-partisiippi** (#81: *tekevä, nukkuva, lukeva, kuuleva, näkevä, oleva, tietävä*), bỏ *-a/-ä* cuối rồi gắn **-ina / -inä**:\n  - *nukkuva → **nukkuvina-*** | *lukeva → **lukevina-*** | *tekevä → **tekevinä-***\n  - *kuuleva → **kuulevina-*** | *näkevä → **näkevinä-*** | *oleva → **olevina-*** | *tietävä → **tietävinä-*** | *kuunteleva → **kuuntelevina-***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · BẮT BUỘC gắn Hậu tố sở hữu khớp với CHỦ NGỮ câu!",
                detailVi = "• *minä* → **-vinani / -vinäni** (*olen tekevinäni*)\n• *sinä* → **-vinasi / -vinäsi** (*olet tekevinäsi*)\n• *hän / he* → **-vinaan / -vinään** (*on / ovat tekevinään* — kéo dài a/ä + n!)\n• *me* → **-vinamme / -vinämme** (*olemme tekevinämme*)\n• *te* → **-vinanne / -vinänne** (*olette tekevinänne*)"
            ),
            GrammarFormationStep(
                titleVi = "Bước 3 · Chia động từ 'olla' theo ngôi và thì mong muốn (hiện tại, quá khứ, phủ định)",
                detailVi = "• Hiện tại: *Hän **on** nukkuvinaan.* | Quá khứ: *Hän **oli** nukkuvinaan.* | Phủ định: *En **ole** nukkuvinani.*"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia 6 ngôi cấu trúc 'olla + -vina-/-vinä- + sở hữu' (mẫu: tehdä, lukea)",
                headers = listOf("Ngôi", "tehdä (giả vờ làm)", "lukea (giả vờ đọc)", "Phủ định (lukea)"),
                rows = listOf(
                    listOf("minä", "olen tekevinäni", "olen lukevinani", "en ole lukevinani"),
                    listOf("sinä", "olet tekevinäsi", "olet lukevinasi", "et ole lukevinasi"),
                    listOf("hän", "on tekevinään", "on lukevinaan", "ei ole lukevinaan"),
                    listOf("me", "olemme tekevinämme", "olemme lukevinamme", "emme ole lukevinamme"),
                    listOf("te", "olette tekevinänne", "olette lukevinanne", "ette ole lukevinanne"),
                    listOf("he", "ovat tekevinään", "ovat lukevinaan", "eivät ole lukevinaan")
                ),
                footnoteVi = "Cụm đặc biệt cực hay dùng: 'olla olevinaan' = làm bộ, làm ra vẻ ta đây (Hän on olevinaan tosi viisas = Anh ta cứ làm ra vẻ mình thông minh lắm!)."
            )
        ),
        exceptionsVi = listOf(
            "**olla olevinaan** (hai động từ *olla* nối nhau!) là thành ngữ cực phổ biến trong tiếng Phần Lan, mang nghĩa **'làm bộ, ra vẻ, cứ tưởng mình là...'**: *Hän on **olevinaan** suuri asiantuntija* (Anh ta cứ làm ra vẻ chuyên gia lớn!).",
            "Cấu trúc này cũng dùng được trong **quá khứ quá trình** với *kuulla, nähdä, tuntea* để diễn tả cảm giác thoáng qua, không chắc chắn (*Olin **kuulevinani**, että ovikello soi* = Tôi cứ tưởng như nghe thấy chuông cửa reo)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Lapsi **oli nukkuvinaan**, kun äiti tuli huoneeseen.", "Đứa bé giả vờ đang ngủ khi mẹ bước vào phòng.", "nukkua → nukkuva → nukkuvinaan (ngôi 3)."),
            GrammarRichExample("Dễ", "**Olin kuulevinani** jonkin oudon äänen ulkoa.", "Tôi tưởng như mình vừa nghe thấy một tiếng động lạ từ bên ngoài.", "kuulla → kuulevinani (ngôi minä)."),
            GrammarRichExample("Trung bình", "Hän **on tekevinään** töitä, mutta oikeasti hän selaa puhelinta.", "Anh ấy đang giả vờ làm việc, nhưng thực ra đang lướt điện thoại.", "tehdä → tekevä → tekevinään."),
            GrammarRichExample("Trung bình", "Miksi **olet tietävinäsi** kaiken, vaikka et ole edes lukenut ohjeita?", "Tại sao bạn cứ làm bộ như biết tuốt dù bạn còn chưa đọc hướng dẫn?", "tietää → tietävä → tietävinäsi (ngôi sinä)."),
            GrammarRichExample("Khó", "Koko ryhmä **oli kuuntelevinaan** luentoa tarkasti, vaikka kaikki odottivat jo taukoa.", "Cả nhóm làm bộ như đang chăm chú nghe giảng dù ai cũng đã mong đến giờ giải lao.", "kuunnella → kuunteleva → kuuntelevinaan."),
            GrammarRichExample("Khó", "**Olimme näkevinämme** hänet asemalla, ja hän **oli olevinaan** niin kiireinen, ettei huomannut meitä.", "Chúng tôi thoáng tưởng như nhìn thấy anh ấy ở ga, và anh ấy cứ làm ra vẻ bận rộn đến mức không nhận ra chúng tôi.", "me → näkevinämme; hän → oli olevinaan.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Hän on nukkuvina.", "Hän on nukkuvinaan.", "BẮT BUỘC gắn hậu tố sở hữu khớp chủ ngữ (-nani, -nasi, -naan, -namme, -nanne)!"),
            GrammarMistakeItem("Olen tehmänäni / lukevinaan (với chủ ngữ minä).", "Olen tekevinäni / lukevinani.", "1) Dùng VA-partisiippi Essiivi số nhiều (-vina-/-vinä-); 2) Khớp hậu tố sở hữu với minä (-ni)!"),
            GrammarMistakeItem("Hän on tekevään töitä.", "Hän on tekevinään töitä.", "Thiếu dấu hiệu Essiivi số nhiều '-in-' giữa -v- và -ään (teke-v-inä-än)!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "olla tekevinään (giả vờ làm) vs. teeskennellä + -vansa (giả vờ một cách có chủ đích)",
                differenceVi = "*Hän **teeskentelee** nukkuvansa* nhấn mạnh hành động cố tình đóng kịch. *Hän **on nukkuvinaan*** tự nhiên hơn, ngắn gọn hơn và còn diễn tả được cả cảm giác mơ hồ không cố ý (*Olin kuulevinani*).",
                exampleFi = "Hän **on nukkuvinaan**. ≈ Hän **teeskentelee** nukkuvansa.",
                exampleVi = "Dùng 'olla -vinaan' giúp tiếng Phần của bạn nghe cực kỳ bản xứ!"
            )
        ),
        registerComparisonVi = "Điều thú vị là dù ở trình độ B2, cấu trúc này lại **RẤT PHỔ BIẾN trong cả puhekieli** (đặc biệt là *olla olevinaan, olin kuulevinani, se oli nukkuvinaan*), chỉ rút gọn nhẹ động từ *olla* (*Mä olin kuulevinani, Se on olevinaan tosi tärkee*)!",
        registerPairs = listOf(
            "Olin kuulevinani jotakin." to "Mä olin kuulevinani jotain.",
            "Hän on olevinaan kovin kiireinen." to "Se on olevinaan hirveen kiireinen.",
            "Hän oli nukkuvinaan." to "Se oli nukkuvinaan."
        ),
        memoryTipDetailedVi = "**Mẹo 'VA + INA + SỞ HỮU = GIẢ VỜ / TƯỞNG NHƯ':** Ghép 3 mảnh như Lego: **VA-partisiippi** (*nukkuv-*) + **-ina/-inä** + **sở hữu** (*-ni/-si/-Vn/-mme/-nne*) → *nukkuvinani, kuulevinani, tekevinään, olevinaan*!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Hoàn thành câu ('giả vờ đang đọc'): 'Hän oli ____ (lukea) kirjaa.'", "lukevinaan", "lukeva → lukevina- + -an (ngôi 3 hän) → lukevinaan."),
            GrammarSelfCheckItem("2. Hoàn thành câu ('tưởng như nghe thấy'): 'Minä olin ____ (kuulla) sinun äänesi.'", "kuulevinani", "kuuleva → kuulevina- + -ni (minä) → kuulevinani."),
            GrammarSelfCheckItem("3. Dịch câu thành ngữ: 'Anh ấy làm ra vẻ rất bận rộn.'", "Hän on olevinaan todella kiireinen.", "olla → oleva → olevinaan.")
        )
    ),

    "olla_tekemaisillaan" to GrammarFormulaDetail(
        formulaId = "olla_tekemaisillaan",
        meaningAndUsageVi = """
            **Cấu trúc "sắp sửa / suýt nữa thì..." (*olla + -maisilla-/-mäisillä- + hậu tố sở hữu*):** diễn tả một hành động **đang ở ngay sát ngưỡng xảy ra trong tích tắc** (sắp làm ngay bây giờ) HOẶC **suýt nữa đã xảy ra nhưng bị cắt ngang / kịp dừng lại** (khi chia ở quá khứ *olin...*)!

            **2 sắc thái cực đắt giá:**
            1. **Sắp sửa xảy ra ngay lập tức ("đang chuẩn bị / sắp bật..."):**
               - *Juna on **lähtemäisillään**!* (Tàu sắp chạy đến nơi rồi!)
               - *Hän on **itkemäisillään**.* (Cô ấy sắp bật khóc đến nơi rồi.)
               - *Kukkaruukku on **putoamaisillaan** pöydältä!* (Chậu hoa sắp rơi khỏi bàn kìa!)
            2. **Suýt nữa thì / ngay lúc định làm thì bị cắt ngang (với quá khứ *olin / oli*):**
               - ***Olin** juuri **lähtemäisilläni**, kun puhelin soi.* (Tôi vừa mới chuẩn bị bước đi thì điện thoại reo.)
               - ***Olin nukahtamaisillani**, kun naapuri aloitti poraamisen.* (Tôi đang sắp thiếp đi thì hàng xóm bắt đầu khoan tường.)
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                titleVi = "Bước 1 · Lấy thân ngôi 'he' (bỏ -vat/-vät, LUÔN THÂN MẠNH!) + -maisilla- / -mäisillä-",
                detailVi = "• **Có a, o, u → -maisilla-:** *pudota → putoavat → **putoamaisilla-***, *nukahtaa → nukahtavat → **nukahtamaisilla-***, *alkaa → alkavat → **alkamaisilla-***, *loppua → loppuvat → **loppumaisilla-***, *kaatua → kaatuvat → **kaatumaisilla-***.\n• **Chỉ có ä, ö, y, e, i → -mäisillä-:** *lähteä → lähtevät → **lähtemäisillä-***, *itkeä → itkevät → **itkemäisillä-***, *tehdä → tekevät → **tekemäisillä-***, *päästä → pääsevät → **pääsemäisillä-***."
            ),
            GrammarFormationStep(
                titleVi = "Bước 2 · BẮT BUỘC gắn Hậu tố sở hữu khớp với CHỦ NGỮ câu!",
                detailVi = "• *minä* → **-maisillani / -mäisilläni** (*olen lähtemäisilläni*)\n• *sinä* → **-maisillasi / -mäisilläsi** (*olet lähtemäisilläsi*)\n• *hän / he / vật* → **-maisillaan / -mäisillään** (*on / ovat lähtemäisillään* — kéo dài a/ä + n!)\n• *me* → **-maisillamme / -mäisillämme** (*olemme lähtemäisillämme*)\n• *te* → **-maisillanne / -mäisillänne** (*olette lähtemäisillänne*)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng chia 6 ngôi cấu trúc 'olla + -maisilla-/-mäisillä- + sở hữu' (mẫu: lähteä, nukahtaa)",
                headers = listOf("Ngôi", "lähteä (sắp rời đi)", "nukahtaa (sắp ngủ thiếp)", "Quá khứ (suýt/vừa định...)"),
                rows = listOf(
                    listOf("minä", "olen lähtemäisilläni", "olen nukahtamaisillani", "olin lähtemäisilläni"),
                    listOf("sinä", "olet lähtemäisilläsi", "olet nukahtamaisillasi", "olit lähtemäisilläsi"),
                    listOf("hän / se", "on lähtemäisillään", "on nukahtamaisillaan", "oli lähtemäisillään"),
                    listOf("me", "olemme lähtemäisillämme", "olemme nukahtamaisillamme", "olimme lähtemäisillämme"),
                    listOf("te", "olette lähtemäisillänne", "olette nukahtamaisillanne", "olitte lähtemäisillänne"),
                    listOf("he / ne", "ovat lähtemäisillään", "ovat nukahtamaisillaan", "olivat lähtemäisillään")
                ),
                footnoteVi = "Thường đi kèm trạng từ 'juuri' (đúng lúc / vừa sắp) để tăng tính kịch tính: 'Olin juuri lähtemäisilläni, kun...'"
            )
        ),
        exceptionsVi = listOf(
            "Chú ý cấu trúc này hầu như **chỉ dùng ở câu khẳng định** (hiếm dùng phủ định *en ole lähtemäisilläni* trừ khi phủ nhận lời người khác: *En ollut vielä lähtemäisilläni* = Lúc đó tôi vẫn chưa sắp đi đâu).",
            "Các động từ **rất tự nhiên** với *-maisillaan*: *lähteä, alkaa, loppua, itkeä, nauraa, pudota, kaatua, nukahtaa, unohtaa, räjähtää* (sắp nổ tung!), *pyörtyä* (suýt ngất!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Pidä kiirettä, juna **on lähtemäisillään**!", "Nhanh lên nào, tàu sắp chạy rồi!", "lähtevät → lähtemäisillään (chủ ngữ juna → ngôi 3)."),
            GrammarRichExample("Dễ", "**Olin** juuri **lähtemäisilläni** ulos, kun alkoi sataa kaatamalla.", "Tôi vừa sắp bước ra ngoài thì trời bắt đầu mưa như trút nước.", "minä → olin lähtemäisilläni."),
            GrammarRichExample("Trung bình", "Varo! Maljakko **on putoamaisillaan** hyllyltä!", "Coi chừng! Bình hoa sắp rơi khỏi kệ kìa!", "pudota (VT4 d→t ở thân he: putoavat!) → putoamaisillaan."),
            GrammarRichExample("Trung bình", "Hän oli niin liikuttunut, että hän **oli itkemäisillään** ilosta.", "Cô ấy xúc động đến mức sắp bật khóc vì vui mừng.", "itkevät → itkemäisillään."),
            GrammarRichExample("Khó", "**Olimme** jo **luovuttamaisillamme**, kun viimein löysimme kadonneen avaimen lumesta.", "Chúng tôi đã suýt nữa bỏ cuộc thì cuối cùng lại tìm thấy chiếc chìa khóa bị mất trong tuyết.", "me → olimme luovuttamaisillamme."),
            GrammarRichExample("Khó", "Akku **on loppumaisillaan** ja bussi **on** jo **saapumaisillaan** pysäkille, joten soitan sinulle kotoa.", "Pin sắp hết đến nơi và xe buýt cũng sắp tới trạm rồi, nên về nhà tôi sẽ gọi lại cho bạn.", "loppua → loppumaisillaan; saapua → saapumaisillaan.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem("Juna on lähtemäisillä.", "Juna on lähtemäisillään.", "BẮT BUỘC phải gắn hậu tố sở hữu khớp với chủ ngữ (-ni, -si, -Vn, -mme, -nne)!"),
            GrammarMistakeItem("Olin putomaisillani / lähdemäisilläni.", "Olin putoamaisillani / lähtemäisilläni.", "Phải lấy từ THÂN NGÔI HE (MẠNH): putoavat → putoamaisillani; lähtevät → lähtemäisilläni!"),
            GrammarMistakeItem("Hän oli itkemäisillaan.", "Hän oli itkemäisillään.", "Chú ý hòa âm nguyên âm: 'itkeä' chỉ có i, e → dùng nguyên âm trước '-mäisillään'!")
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Olin lähtemäisilläni (ngay tích tắc sắp bước đi) vs. Olin lähdössä / lähtemässä (đang chuẩn bị đi)",
                differenceVi = "*Olin lähdössä* = Tôi đang chuẩn bị đi (có thể còn mặc áo, mang giày mất vài phút). *Olin **lähtemäisilläni*** = Tay đã cầm nắm cửa, chỉ 1 giây nữa là bước ra ngoài rồi (mức độ sát nút cao hơn nhiều)!",
                exampleFi = "Elokuva on **alkamassa** (sắp bắt đầu) vs. Elokuva on **alkamaisillaan** (ngay giây tới sẽ bắt đầu!).",
                exampleVi = "Rất đắt giá khi kể chuyện sinh động ở trình độ B2!"
            )
        ),
        registerComparisonVi = "Trong **puhekieli**, cấu trúc *-maisillaan* vẫn được dùng khá tự nhiên ở các câu kịch tính (*Mä olin just lähtemäisilläni, Akku on loppumaisillaan, Olin nukahtamaisillani*), song song với cách nói đời thường ***meinasin + nguyên mẫu*** (*Mä meinasin kaatua* = Tôi suýt ngã; *Mä meinasin unohtaa* = Tôi suýt quên)!",
        registerPairs = listOf(
            "Olin kaatumaisillani jäisellä tiellä." to "Mä meinasin kaatuu jäisel tiel.",
            "Olin juuri lähtemäisilläni kotiin." to "Mä olin just lähtemäisilläni / lähös kotiin.",
            "Akku on loppumaisillaan." to "Akku on ihan loppumaisillaan / loppumas."
        ),
        memoryTipDetailedVi = "**Mẹo 'Thân HE + -MAISILLA- + Sở hữu = SẮP / SUÝT TRONG 1 GIÂY':** Nhớ 3 câu mẫu sống động nhất: **Olin juuri lähtemäisilläni** (tôi vừa sắp đi thì...), **Olin nukahtamaisillani** (tôi sắp thiếp đi thì...), **Akku on loppumaisillaan** (pin sắp cạn đến nơi)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem("1. Hoàn thành câu: 'Olin juuri ____ (nukahtaa), kun puhelin soi.'", "nukahtamaisillani", "nukahtavat → nukahtamaisilla- + -ni (minä)."),
            GrammarSelfCheckItem("2. Hoàn thành câu: 'Konsertti on ____ (alkaa) ja hän on ____ (itkeä) jännityksestä.'", "alkamaisillaan / itkemäisillään", "alkaa (a → -maisillaan); itkeä (i, e → -mäisillään)."),
            GrammarSelfCheckItem("3. Dịch: 'Chúng tôi đã suýt nữa quên (unohtaa) hộ chiếu!'", "Olimme unohtamaisillamme passit!", "unohtavat → unohtamaisilla- + -mme (me).")
        )
    )
)
