package com.example.data

/**
 * Batch 16 of 16 (Formulas #121–#128):
 * Duration cases, numerals + partitive, ordinals & dates, noun stem types (-nen/-i and -e/-as/-in/-us), derivations (-minen/-ja), YKI politeness & argumentation.
 */
internal val grammarDetailBatch16: Map<String, GrammarFormulaDetail> = mapOf(
    "ajanilmaisut_kesto_kuinka_kauan" to GrammarFormulaDetail(
        formulaId = "ajanilmaisut_kesto_kuinka_kauan",
        meaningAndUsageVi = """
            Trong tiếng Phần Lan, khoảng thời gian (thời lượng) KHÔNG đi với một giới từ chung chung như "for / in" trong tiếng Anh, mà thay đổi CÁCH NGỮ PHÁP tùy vào ý nghĩa chính xác:
            1. Làm suốt bao lâu (khẳng định) → Tổng thời lượng (giống quy tắc tân ngữ toàn phần: -n / Nom. / số từ).
            2. Không làm trong bao lâu (phủ định) → Partitiivi (hoặc Illatiivi với nghĩa "suốt cả ... qua không làm").
            3. Hoàn thành XONG trong vòng bao lâu → Inessiivi (-ssa/-ssä).
            4. Dự định ở/mượn cho khoảng thời gian bao lâu → Translatiivi (-ksi).
            5. Tần suất bao nhiêu lần trong 1 đơn vị thời gian → Inessiivi (-ssa/-ssä).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Thời lượng diễn ra trọn vẹn (Kuinka kauan?) — Khẳng định",
                "• 1 đơn vị với động từ chủ động → đuôi -n (tunnin, päivän, viikon, kuukauden, vuoden): 'Opiskelin tunnin.'\n• 1 đơn vị với bị động / mệnh lệnh / täytyy → KHÔNG có -n (Nominatiivi): 'Odota hetki!', 'Minun täytyy nukkua tunti.', 'Me odotettiin tunti.'\n• Số ≥ 2 → số + Partitiivi sg.: 'Opiskelin kaksi tuntia / kolme vuotta.'"
            ),
            GrammarFormationStep(
                "Bước 2: Thời lượng trong câu PHỦ ĐỊNH",
                "• 'không được nổi X' → Partitiivi (+ -kaan/-kään): 'En nukkunut tuntiakaan.' (Tôi chẳng ngủ nổi 1 tiếng).\n• 'đã không làm trong suốt X qua' → Illatiivi (-Vn): 'En ole käynyt siellä vuoteen / kuukauteen / viikkoon.' (Cả năm/tháng/tuần nay tôi chưa ghé đó)."
            ),
            GrammarFormationStep(
                "Bước 3: Hoàn thành XONG trong vòng bao lâu (Kuinka nopeasti?) → Inessiivi (-ssa)",
                "Luin kirjan tunnissa (trong vòng 1 tiếng). | Korjasimme auton kahdessa päivässä (trong vòng 2 ngày). | Olen oppinut suomea vuodessa (trong vòng 1 năm)."
            ),
            GrammarFormationStep(
                "Bước 4: Dự kiến / Mượn / Đi trong bao lâu (Kuinka pitkäksi aikaa?) → Translatiivi (-ksi)",
                "Dùng với động từ chỉ di chuyển, lưu trú, mượn, thuê (lähteä, matkustaa, jäädä, tulla, lainata, vuokrata): 'Lähden lomalle viikoksi.' (Đi nghỉ 1 tuần), 'Lainaan kirjan kahdeksi viikoksi.' (Mượn sách cho 2 tuần)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "So sánh 5 cách chia thời lượng với từ 'tunti' & 'viikko'",
                headers = listOf("Ý nghĩa", "Cách dùng", "1 đơn vị", "2 đơn vị"),
                rows = listOf(
                    listOf("Làm suốt... (+)", "-n / Nom.*", "Odotin tunnin / viikon.", "Odotin kaksi tuntia / viikkoa."),
                    listOf("Không làm suốt... (-)", "Part. / Ill.", "En odottanut tuntiakaan / viikkoon.", "En odottanut kahta tuntia."),
                    listOf("Xong trong vòng...", "Inessiivi (-ssa)", "Tein sen tunnissa / viikossa.", "Tein sen kahdessa tunnissa."),
                    listOf("Đi/mượn cho khoảng...", "Translatiivi (-ksi)", "Menen sinne tunniksi / viikoksi.", "Menen sinne kahdeksi viikoksi."),
                    listOf("Tần suất (mỗi...)", "Inessiivi (-ssa)", "kerran tunnissa / viikossa", "kolme kertaa viikossa")
                ),
                footnoteVi = "*Với mệnh lệnh, bị động và 'täytyy/pitää', 1 đơn vị bỏ -n: 'Odota tunti!', 'Me odotettiin tunti', 'Minun täytyy levätä hetki'."
            )
        ),
        exceptionsVi = listOf(
            "Rất nhiều người Việt nhầm giữa 'tunnin' (làm trong 1 tiếng, chưa chắc xong hay nhấn vào quá trình) với 'tunnissa' (hoàn tất trọn vẹn công việc chỉ mất 1 tiếng): 'Luin kirjaa tunnin' (Tôi đọc sách suốt 1 tiếng) vs. 'Luin kirjan tunnissa' (Tôi đọc xong cả cuốn sách trong 1 tiếng).",
            "Cụm Illatiivi phủ định ('en ole nähnyt häntä vuoteen / kolmeen vuoteen') cực kỳ tự nhiên và chuẩn bản xứ khi nói 'đã bao lâu rồi chưa làm gì'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Kävelin puistossa **tunnin** ja lepäsin sitten kotona.", "Tôi đã đi bộ trong công viên một tiếng rồi về nhà nghỉ.", "Thời lượng khẳng định 1 đơn vị → -n (tunnin)."),
            GrammarRichExample("Dễ", "Käyn kuntosalilla kolme kertaa **viikossa**.", "Tôi đi phòng gym ba lần một tuần.", "Tần suất → Inessiivi 'viikossa'."),
            GrammarRichExample("Trung bình", "Luin koko raportin loppuun **kahdessa tunnissa**.", "Tôi đã đọc hết toàn bộ báo cáo trong vòng hai tiếng.", "Hoàn thành trong bao lâu → Inessiivi (cả số và danh từ!)."),
            GrammarRichExample("Trung bình", "Matkustamme Lappiin **viikoksi** hiihtolomalla.", "Chúng tôi đi du lịch Lapland trong một tuần vào kỳ nghỉ trượt tuyết.", "Thời hạn dự kiến ở lại → Translatiivi 'viikoksi'."),
            GrammarRichExample("Khó", "En ole nähnyt vanhaa ystävääni **kahteen vuoteen**.", "Tôi đã không gặp người bạn cũ suốt hai năm nay rồi.", "Phủ định 'suốt X qua chưa...' → Illatiivi 'kahteen vuoteen'."),
            GrammarRichExample("Khó", "Meidän täytyy odottaa vielä **hetki**, ennen kuin voimme lainata auton **kolmeksi päiväksi**.", "Chúng ta phải đợi thêm một lát trước khi có thể mượn xe cho ba ngày.", "Sau 'täytyy' dùng 'hetki' (không -n); mượn cho 3 ngày dùng Translatiivi 'kolmeksi päiväksi'.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Lähden lomalle Espanjaan viikon.",
                rightFi = "Lähden lomalle Espanjaan viikoksi.",
                reasonVi = "Với động từ di chuyển/lưu trú 'lähteä / matkustaa / mennä / jäädä' chỉ thời hạn dự kiến ở nơi đến, phải dùng Translatiivi ('viikoksi'), không dùng 'viikon'."
            ),
            GrammarMistakeItem(
                wrongFi = "Luin kirjan loppuun kaksi tuntia.",
                rightFi = "Luin kirjan loppuun kahdessa tunnissa.",
                reasonVi = "Chỉ tốc độ hoàn thành xong một việc trong vòng bao lâu phải dùng Inessiivi ('kahdessa tunnissa')."
            ),
            GrammarMistakeItem(
                wrongFi = "Odota tunnin!",
                rightFi = "Odota tunti!",
                reasonVi = "Mệnh lệnh không dùng đuôi -n cho danh từ thời lượng đơn ('Odota tunti / hetki!', giống tân ngữ mệnh lệnh)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "viikon vs. viikossa vs. viikoksi vs. viikkoon",
                differenceVi = "'viikon' = suốt 1 tuần (Olin siellä viikon); 'viikossa' = hoàn thành trong 1 tuần hoặc mỗi tuần (Tein sen viikossa / kerran viikossa); 'viikoksi' = đi/mượn cho 1 tuần (Menen sinne viikoksi); 'viikkoon' = cả tuần nay không (En ole syönyt sitä viikkoon).",
                exampleFi = "Olin Lapissa viikon. / Menen Lappiin viikoksi.",
                exampleVi = "Tôi đã ở Lapland suốt một tuần. / Tôi đi Lapland (dự kiến ở đó) một tuần."
            )
        ),
        registerComparisonVi = "Sự phân biệt 4 cách thời lượng (-n / -ssa / -ksi / -Vn phủ định) áp dụng giống hệt nhau trong cả văn viết và văn nói. Đây là điểm ngữ pháp rất hay ra trong đề thi YKI B1–B2.",
        registerPairs = listOf(
            "Odotin siellä tunnin." to "Mä ootin siel tunnin.",
            "Lähdemme mökille viikoksi." to "Me lähdetään mökille viikoks.",
            "En ole käynyt siellä vuoteen." to "Mä en oo käyny siel vuoteen."
        ),
        memoryTipDetailedVi = "Nhớ bộ tứ thời lượng: SUỐT (-n: tunnin) | XONG TRONG (-ssa: tunnissa) | ĐI/MƯỢN CHO (-ksi: tunniksi) | SUỐT BAO LÂU CHƯA (-Vn phủ định: vuoteen)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chọn đúng dạng của 'kuukausi': 'Muutan Tampereelle ___ (cho khoảng 3 tháng).'",
                answerFi = "kolmeksi kuukaudeksi",
                explanationVi = "Thời hạn lưu trú dự kiến sau 'muuttaa' dùng Translatiivi số ít cho cả số lẫn danh từ."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn đúng dạng của 'päivä': 'Kirjoitin esseen valmiiksi ___ (trong vòng 2 ngày).'",
                answerFi = "kahdessa päivässä",
                explanationVi = "Hoàn thành xong trong vòng bao lâu dùng Inessiivi."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn đúng: 'En ole käynyt uimassa ___ (vuosi / vuoden / vuoteen).'",
                answerFi = "vuoteen",
                explanationVi = "Câu phủ định nghĩa 'cả năm nay chưa làm gì' dùng Illatiivi 'vuoteen'."
            )
        )
    ),

    "lukusanat_partitiivi" to GrammarFormulaDetail(
        formulaId = "lukusanat_partitiivi",
        meaningAndUsageVi = """
            Số đếm (perusluvut) trong tiếng Phần Lan có một quy tắc ngữ pháp cực kỳ đặc trưng mà người học tiếng Anh rất dễ sai:
            • Số 1 (yksi) + danh từ Nominatiivi số ít: yksi auto.
            • Số 0 (nolla) và MỌI số từ 2 trở lên (kaksi, kolme, viisi, sata...) ở Nominatiivi đi với danh từ ở PARTITIIVI SỐ ÍT (KHÔNG phải số nhiều!): kaksi autoa, viisi euroa, sata ihmistä.
            • Khi cả cụm số đi vào cách khác (-ssa, -sta, -lle, -lla...), CẢ SỐ LẪN DANH TỪ cùng biến cách ở SỐ ÍT: kahdessa autossa, kolmelle ystävälle!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Nắm mặt chữ số đếm cơ bản 0–1000",
                "0 nolla, 1 yksi, 2 kaksi, 3 kolme, 4 neljä, 5 viisi, 6 kuusi, 7 seitsemän, 8 kahdeksan, 9 yhdeksän, 10 kymmenen | 11–19: +toista (yksitoista, kaksitoista...) | 20–90: +kymmentä (kaksikymmentä, kolmekymmentä...) | 100 sata, 200 kaksisataa, 1000 tuhat, 2000 kaksituhatta."
            ),
            GrammarFormationStep(
                "Bước 2: Quy tắc Nominatiivi (làm chủ ngữ hoặc tân ngữ toàn phần) — Partitiivi SỐ ÍT!",
                "yksi talo (1 nhà) | nolla astetta (0 độ) | kaksi taloa (2 nhà) | viisi uutta opiskelijaa (5 học viên mới — tính từ đứng giữa cũng Partitiivi số ít!) | sata vuotta (100 năm)."
            ),
            GrammarFormationStep(
                "Bước 3: Khi cụm số ở cách khác — CẢ SỐ, TÍNH TỪ VÀ DANH TỪ đều chia cách ở SỐ ÍT!",
                "yksi → yhde- (yhdessä talossa) | kaksi → kahde- (kahdessa talossa) | kolme → kolme- (kolmessa talossa) | neljä → neljä- (neljässä talossa) | viisi → viide- (viidessä talossa) | kuusi → kuude- | seitsemän → seitsemä- | kahdeksan → kahdeksa- | yhdeksän → yhdeksä- | kymmenen → kymmene-."
            ),
            GrammarFormationStep(
                "Bước 4: Chia động từ khi cụm số làm chủ ngữ — NGÔI 3 SỐ ÍT!",
                "Khi chủ ngữ là cụm số chưa xác định, động từ chia NGÔI 3 SỐ ÍT: 'Kaksi lasta leikkii pihalla.' (Hai đứa trẻ đang chơi ngoài sân), 'Viisi opiskelijaa tuli kurssille.'"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Biến cách 10 số đầu tiên (Nominatiivi, Genetiivi, Partitiivi, Inessiivi)",
                headers = listOf("Số", "Nom.", "Gen. (-n)", "Partitiivi", "Inessiivi (-ssa)"),
                rows = listOf(
                    listOf("1", "yksi", "yhden", "yhtä", "yhdessä"),
                    listOf("2", "kaksi", "kahden", "kahta", "kahdessa"),
                    listOf("3", "kolme", "kolmen", "kolmea", "kolmessa"),
                    listOf("4", "neljä", "neljän", "neljää", "neljässä"),
                    listOf("5", "viisi", "viiden", "viittä", "viidessä"),
                    listOf("6", "kuusi", "kuuden", "kuutta", "kuudessa"),
                    listOf("7", "seitsemän", "seitsemän", "seitsemää", "seitsemässä"),
                    listOf("8", "kahdeksan", "kahdeksan", "kahdeksaa", "kahdeksassa"),
                    listOf("9", "yhdeksän", "yhdeksän", "yhdeksää", "yhdeksässä"),
                    listOf("10", "kymmenen", "kymmenen", "kymmentä", "kymmenessä")
                ),
                footnoteVi = "Các số ghép như 25 khi chia cách biến đổi MỌI thành phần: kahdessakymmenessäviidessä eurossa (nhưng trong số 11–19, '-toista' giữ nguyên: kahdessatoista talossa)."
            )
        ),
        exceptionsVi = listOf(
            "Danh từ luôn ở số nhiều theo cặp/bộ (plurale tantum: housut, sakset, silmälasit, kengät [khi chỉ đôi], häät, syntymäpäivät) đòi SỐ ĐẾM SỐ NHIỀU + danh từ số nhiều: yhdet housut (1 chiếc quần), kahdet silmälasit (2 cặp kính), kolmet häät (3 đám cưới).",
            "Khi cụm số làm chủ ngữ đã xác định rõ ràng (thường có đại từ chỉ định hoặc sở hữu đi trước), động từ chia số nhiều: 'Nuo kaksi opiskelijaa asuvat Espoossa' (Hai bạn sinh viên kia sống ở Espoo)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Meillä on **kaksi kissaa** ja **yksi koira**.", "Nhà chúng tôi có hai con mèo và một con chó.", "yksi + Nom. (koira); kaksi + Part. sg. (kissaa)."),
            GrammarRichExample("Dễ", "Tämä takki maksaa **kahdeksankymmentä euroa**.", "Chiếc áo khoác này giá tám mươi euro.", "80 + Partitiivi số ít 'euroa'."),
            GrammarRichExample("Trung bình", "**Kolme opiskelijaa odottaa** luokassa opettajaa.", "Ba học viên đang đợi giáo viên trong lớp.", "Cụm số làm chủ ngữ → động từ ngôi 3 số ít 'odottaa'."),
            GrammarRichExample("Trung bình", "Olen asunut elämäni aikana **neljässä eri kaupungissa**.", "Trong đời mình tôi đã sống ở bốn thành phố khác nhau.", "Cả số 'neljässä' lẫn danh từ 'kaupungissa' chia Inessiivi số ít!"),
            GrammarRichExample("Khó", "Lähetin kutsun **viidelle hyvälle ystävälle** ja ostin **kahdet uudet kengät**.", "Tôi đã gửi thiệp mời cho năm người bạn thân và mua hai đôi giày mới.", "'viidelle ystävälle' (Allatiivi sg.); 'kahdet kengät' (số nhiều cho cặp/đôi)."),
            GrammarRichExample("Khó", "Tapahtumaan osallistui yli **kaksisataa ihmistä** **kymmenestä maasta**.", "Hơn hai trăm người từ mười quốc gia đã tham dự sự kiện.", "kaksisataa ihmistä (Part. sg.) + kymmenestä maasta (Elat. sg.).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Ostin kaupasta kolme omenoita.",
                rightFi = "Ostin kaupasta kolme omenaa.",
                reasonVi = "Sau số đếm ≥ 2, danh từ BẮT BUỘC ở Partitiivi SỐ ÍT ('omenaa'), không dùng Partitiivi số nhiều ('omenoita')."
            ),
            GrammarMistakeItem(
                wrongFi = "Asun kaksi huoneessa.",
                rightFi = "Asun kahdessa huoneessa.",
                reasonVi = "Khi cụm số chia cách (Inessiivi), số đếm cũng phải biến cách cùng danh từ: kaksi → kahdessa."
            ),
            GrammarMistakeItem(
                wrongFi = "Kaksi lasta leikkivät pihalla.",
                rightFi = "Kaksi lasta leikkii pihalla.",
                reasonVi = "Chủ ngữ là cụm số chưa xác định ('Kaksi lasta') đi với động từ ngôi 3 SỐ ÍT ('leikkii')."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "kaksi lasta (số đếm + Part. sg.) vs. monta lasta / paljon lapsia",
                differenceVi = "'monta' (nhiều) hành xử y hệt số đếm → đi với Partitiivi SỐ ÍT ('monta lasta, monta kirjaa'). Ngược lại, 'paljon' và 'vähän' đi với Partitiivi SỐ NHIỀU ('paljon lapsia, vähän kirjoja') cho vật đếm được!",
                exampleFi = "Monta ystävää ↔ Paljon ystäviä.",
                exampleVi = "Nhiều người bạn (monta + sg. ↔ paljon + pl.)."
            )
        ),
        registerComparisonVi = "Quy tắc 'số ≥ 2 + Partitiivi số ít' và 'cùng biến cách ở số ít' đúng tuyệt đối trong cả văn viết và văn nói ('kaks taloo, kahessa talossa'). Chỉ khác ở chỗ văn nói rút gọn âm cuối của số (yks, kaks, viis, kakskyt).",
        registerPairs = listOf(
            "Meillä on kaksi autoa." to "Meillä on kaks autoo.",
            "Asun kolmessa huoneessa." to "Mä asun kolmes huonees.",
            "Se maksaa viisikymmentä euroa." to "Se maksaa viiskyt euroo."
        ),
        memoryTipDetailedVi = "Luật vàng số đếm: 2 trở lên = PARTITIIVI SỐ ÍT (kaksi taloa, viisi euroa — nhớ 'monta' cũng y hệt: monta euroa!). Gặp cách khác (-ssa/-lle/-sta) → CẢ SỐ LẪN DANH TỪ cùng biến cách số ít (kahdessa talossa)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Điền dạng đúng: 'Kurssilla on ___ (12) ___ (uusi opiskelija).'",
                answerFi = "kaksitoista uutta opiskelijaa",
                explanationVi = "Sau số 12, cả tính từ và danh từ đều ở Partitiivi số ít."
            ),
            GrammarSelfCheckItem(
                promptVi = "Biến đổi sang Allatiivi ('cho 5 khách hàng'): 'viisi asiakas' → ?",
                answerFi = "viidelle asiakkaalle",
                explanationVi = "viisi → thân viide- + -lle → viidelle; asiakas → asiakkaalle."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn dạng đúng của 'lapsi': (a) 'monta ___', (b) 'paljon ___'.",
                answerFi = "(a) lasta | (b) lapsia",
                explanationVi = "'monta' theo luật số đếm dùng Partitiivi số ít (lasta); 'paljon' dùng Partitiivi số nhiều (lapsia)."
            )
        )
    ),

    "jarjestysluvut_paivamaarat" to GrammarFormulaDetail(
        formulaId = "jarjestysluvut_paivamaarat",
        meaningAndUsageVi = """
            Số thứ tự (järjestysluvut: thứ nhất, thứ hai, tầng bốn, ngày mùng 6 tháng 12...) dùng để chỉ thứ tự, số tầng nhà và ngày tháng trong năm.
            Trong tiếng Phần Lan, khi viết bằng chữ số, số thứ tự BẮT BUỘC có DẤU CHẤM phía sau (1. = ensimmäinen, 6. = kuudes). Và khi đọc ngày tháng, tên tháng đứng sau số thứ tự phải chia ở PARTITIIVI (kuudes joulukuuta = ngày 6 tháng 12)!
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Học 10 số thứ tự đầu tiên (1 và 2 bất quy tắc, 3–10 thêm -s)",
                "1. ensimmäinen, 2. toinen (bất quy tắc) | 3. kolmas, 4. neljäs, 5. viides, 6. kuudes, 7. seitsemäs, 8. kahdeksas, 9. yhdeksäs, 10. kymmenes. (11. yhdestoista, 12. kahdestoista, 20. kahdeskymmenes, 21. kahdeskymmenesensimmäinen, 30. kolmaskymmenes)."
            ),
            GrammarFormationStep(
                "Bước 2: Biến cách số thứ tự — nhóm -nen (1., 2.) và nhóm -nte-/-nne- (3.–10.+)",
                "• 1. & 2. biến cách như nhóm -nen: ensimmäinen → ensimmäisen, ensimmäisessä, ensimmäisenä | toinen → toisen, toisessa, toisena.\n• 3. trở lên: đổi -s → -nte- (mạnh) / -nne- (yếu, K-P-T nt:nn!): kolmas → kolmannen, kolmannessa, kolmanteen, kolmantena; neljäs → neljännen, neljännessä; viides → viidennen, viidennessä, viidentenä."
            ),
            GrammarFormationStep(
                "Bước 3: Hai cách nói 'Hôm nay là ngày mấy?' (Mikä päivä tänään on?)",
                "• Cách 1 (phổ biến nhất): Số thứ tự (Nom.) + Tháng (PARTITIIVI): 'kuudes joulukuuta' (6.12.), 'ensimmäinen toukokuuta' (1.5.).\n• Cách 2: Tháng (GENETIIVI) + Số thứ tự (Nom.) + päivä: 'joulukuun kuudes päivä'."
            ),
            GrammarFormationStep(
                "Bước 4: Nói 'Vào ngày mấy tháng mấy / Vào năm nào?' (Milloin?)",
                "• Cách 1: Số thứ tự chia ESSIIVI (-na/-nä) + Tháng (PARTITIIVI): 'kuudentena joulukuuta' (vào ngày 6/12), 'ensimmäisenä toukokuuta' (vào ngày 1/5). Khi viết số tắt: '6. joulukuuta' hoặc '6.12.'!\n• Cách 2: Tháng (Gen.) + Số thứ tự (Ess.) + päivänä: 'joulukuun kuudentena päivänä'.\n• Năm: 'vuonna 2026' (vào năm 2026)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Biến cách số thứ tự 1–10 (Nom., Gen., Iness., Ess.)",
                headers = listOf("Số", "Nominatiivi", "Genetiivi", "Inessiivi (tầng...)", "Essiivi (vào ngày...)"),
                rows = listOf(
                    listOf("1.", "ensimmäinen", "ensimmäisen", "ensimmäisessä", "ensimmäisenä"),
                    listOf("2.", "toinen", "toisen", "toisessa", "toisena"),
                    listOf("3.", "kolmas", "kolmannen", "kolmannessa", "kolmantena"),
                    listOf("4.", "neljäs", "neljännen", "neljännessä", "neljäntenä"),
                    listOf("5.", "viides", "viidennen", "viidennessä", "viidentenä"),
                    listOf("6.", "kuudes", "kuudennen", "kuudennessa", "kuudentena"),
                    listOf("7.", "seitsemäs", "seitsemännen", "seitsemännessä", "seitsemäntenä"),
                    listOf("8.", "kahdeksas", "kahdeksannen", "kahdeksannessa", "kahdeksantena"),
                    listOf("9.", "yhdeksäs", "yhdeksännen", "yhdeksännessä", "yhdeksäntenä"),
                    listOf("10.", "kymmenes", "kymmenennen", "kymmenennessä", "kymmenentenä")
                )
            )
        ),
        exceptionsVi = listOf(
            "Từ ngày 11–19, hậu tố '-toista' không biến cách: 'yhdestoista → yhdennellätoista / yhdentenätoista', 'kahdestoista → kahdennellatoista / kahdentenatoista'.",
            "Khi viết ngày bằng chữ số đầy đủ trong tiếng Phần Lan, dùng định dạng NGÀY.THÁNG.NĂM KHÔNG có số 0 đứng trước: '5.5.2026' (chứ không cần '05.05.2026', trừ biểu mẫu máy tính).",
            "Khi viết số thứ tự có hậu tố cách nối sau chữ số, dùng dấu HAI CHẤM thay cho dấu chấm: 'Asun 4:nnessä kerroksessa' (hoặc gọn hơn là viết chữ: 'Asun neljännessä kerroksessa')."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Suomen itsenäisyyspäivä on **kuudes joulukuuta**.", "Ngày Độc lập của Phần Lan là ngày 6 tháng 12.", "Số thứ tự Nom. + tháng Partitiivi 'joulukuuta'."),
            GrammarRichExample("Dễ", "Asun **neljännessä kerroksessa**, ja hissi on rikki.", "Tôi sống ở tầng bốn, và thang máy đang bị hỏng.", "neljäs → neljännessä (K-P-T nt → nn)."),
            GrammarRichExample("Trung bình", "Uusi kurssi alkaa **ensimmäisenä syyskuuta**.", "Khóa học mới bắt đầu vào ngày 1 tháng 9.", "Vào ngày nào → Essiivi 'ensimmäisenä' + tháng Partitiivi."),
            GrammarRichExample("Trung bình", "Olen syntynyt **viidentenätoista maaliskuuta** **vuonna** 1995.", "Tôi sinh vào ngày 15 tháng 3 năm 1995.", "viides + -toista → viidentenätoista; năm dùng 'vuonna'."),
            GrammarRichExample("Khó", "Tämä on jo **kolmas** kerta, kun käyn Lapissa, mutta **ensimmäinen** kerta talvella.", "Đây đã là lần thứ ba tôi tới Lapland, nhưng là lần đầu tiên vào mùa đông.", "kolmas kerta, ensimmäinen kerta."),
            GrammarRichExample("Khó", "Hakemus on jätettävä viimeistään **30. huhtikuuta** (= **kolmantenakymmenentenä huhtikuuta**).", "Hồ sơ phải được nộp muộn nhất vào ngày 30 tháng 4.", "Viết tắt số thứ tự luôn có dấu chấm sau số (30.).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Tänään on viides toukokuu.",
                rightFi = "Tänään on viides toukokuuta.",
                reasonVi = "Khi tên tháng đứng sau số thứ tự ngày, tháng PHẢI ở Partitiivi ('toukokuuta', không phải 'toukokuu')."
            ),
            GrammarMistakeItem(
                wrongFi = "Asun kolmassa kerroksessa.",
                rightFi = "Asun kolmannessa kerroksessa.",
                reasonVi = "Số thứ tự từ 3 trở lên biến thân thành -nte- (mạnh) / -nne- (yếu): kolmas → kolmannessa (Inessiivi đóng âm tiết nên K-P-T nt → nn!)."
            ),
            GrammarMistakeItem(
                wrongFi = "Kokous pidetään 15 maaliskuuta.",
                rightFi = "Kokous pidetään 15. maaliskuuta.",
                reasonVi = "Số thứ tự viết bằng chữ số trong tiếng Phần Lan BẮT BUỘC có dấu chấm phía sau (15. = viidentenätoista)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "viides toukokuuta (Nom.) vs. viidentenä toukokuuta (Ess.)",
                differenceVi = "Hỏi 'Hôm nay là ngày mấy?' dùng Nominatiivi ('Tänään on viides toukokuuta'); hỏi 'Sự kiện diễn ra vào ngày mấy?' dùng Essiivi ('Juhla on viidentenä toukokuuta').",
                exampleFi = "Huomenna on toinen kesäkuuta. / Lähden toisena kesäkuuta.",
                exampleVi = "Ngày mai là mùng 2 tháng 6. / Tôi khởi hành vào mùng 2 tháng 6."
            )
        ),
        registerComparisonVi = "Trong văn nói, khi nói ngày tháng dài như ngày 24/12, người Phần Lan hay đọc tắt số thứ tự dạng ngắn hoặc rút gọn âm: 'kahestoist päivä', 'kahdeskymmenesneljäs' đọc nhanh thành 'kakskytneljäs'. Trong văn viết luôn dùng số có dấu chấm (24.12. / 24. joulukuuta).",
        registerPairs = listOf(
            "Asun kolmannessa kerroksessa." to "Mä asun kolmannes kerrokses.",
            "Tapaaminen on kymmenentenä toukokuuta." to "Tapaaminen on kymmenes päivä toukokuuta.",
            "Ensimmäinen kerta." to "Eka kerta. (toinen → toka, kolmas → kolmas)"
        ),
        memoryTipDetailedVi = "Mẹo 3 gạch đầu dòng ngày tháng: (1) Số thứ tự viết tắt LUÔN có DẤU CHẤM (6.12.); (2) Tháng đứng sau số ngày = PARTITIIVI (-kuuta); (3) Thân số thứ tự 3+ đổi '-s → -nne-' (yếu: kolmannessa) và '-nte-' (mạnh: kolmantena)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Viết bằng chữ cụm 'ở tầng thứ 5' (viides kerros):",
                answerFi = "viidennessä kerroksessa",
                explanationVi = "viides → thân yếu viidenne- + -ssä → viidennessä."
            ),
            GrammarSelfCheckItem(
                promptVi = "Đọc thành chữ cụm 'ngày 1 tháng 5' (trả lời 'Mikä päivä tänään on?'):",
                answerFi = "ensimmäinen toukokuuta",
                explanationVi = "1. = ensimmäinen, tháng 5 Partitiivi = toukokuuta."
            ),
            GrammarSelfCheckItem(
                promptVi = "Đổi cụm 'vào ngày 6 tháng 12' sang dạng Essiivi đầy đủ bằng chữ:",
                answerFi = "kuudentena joulukuuta",
                explanationVi = "kuudes → thân mạnh kuudente- + Essiivi -na → kuudentena."
            )
        )
    ),

    "sanatyypit_nen_i" to GrammarFormulaDetail(
        formulaId = "sanatyypit_nen_i",
        meaningAndUsageVi = """
            Trong tiếng Phần Lan, nhiều danh từ và tính từ KHÔNG giữ nguyên mặt chữ gốc khi gắn đuôi cách — chúng biến đổi THÂN TỪ (sanatyypit). Nắm 4 nhóm cơ bản nhất (-nen, -i mới, -i cũ, và -si) giúp bạn chia đúng gần một nửa vốn từ tiếng Phần Lan ở trình độ A1–B1!
            • Nhóm -nen (nainen, suomalainen, sininen): -nen → -se- / -s-.
            • Nhóm -i mới (pankki, bussi, kahvi): giữ nguyên -i- ở số ít, đổi -e- ở số nhiều.
            • Nhóm -i cũ (ovi, Suomi, kieli, pieni): đổi -i → -e- ở số ít, rụng -e- ở số nhiều.
            • Nhóm -si (uusi, vesi, vuosi, käsi): đổi luân phiên -de- / -te- / -t- / -si-.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Nhóm -nen (100% đều đặn, KHÔNG K-P-T!)",
                "Bỏ '-nen', thay bằng '-se-' cho mọi cách số ít trừ Partitiivi: nainen → naisen, naisessa, naiseen, naisena. Partitiivi số ít thay bằng '-sta/-stä': naista, ihmistä, suomalaista. Số nhiều dùng thân '-si-': naisia, naisissa, suomalaisia."
            ),
            GrammarFormationStep(
                "Bước 2: Nhóm -i MỚI (thường là từ vay mượn hiện đại: pankki, bussi, posti, lasi, tuoli, paperi, kahvi, koti, äiti)",
                "Giữ nguyên '-i-' ở tất cả các cách số ít (có K-P-T nếu có k/p/t): pankki → pankin, pankkia, pankkiin, pankissa. Ở số nhiều, -i gốc đổi thành -e- trước -i-/-j-: pankkeja, pankeissa, busseja, tuoleja."
            ),
            GrammarFormationStep(
                "Bước 3: Nhóm -i CŨ (từ thuần Phần Lan lâu đời: ovi, nimi, järvi, kivi, talvi, Suomi, kieli, pieni, nuori, suuri, lumi, meri)",
                "Đổi '-i' thành '-e-' ở thân nguyên âm số ít: ovi → oven, ovessa, oveen; kieli → kielen, kielessä, kieleen. Chú ý Partitiivi số ít: từ có l, n, r trước -i dùng thân phụ âm (-ta/-tä: kieltä, pientä, nuorta, suurta, merta, lunta); từ có v, m, h, k, p dùng thân -e- (-a/-ä: ovea, nimeä, järveä, talvea, Suomea). Số nhiều bỏ -e- trước -i-: ovia, kieliä, pieniä."
            ),
            GrammarFormationStep(
                "Bước 4: Nhóm -si (từ thuần Phần Lan: uusi, vesi, vuosi, käsi, kuukausi, viisi, kuusi, tosi)",
                "Nhớ 4 thân cố định: (1) Thân yếu -de- (uuden, uudessa, veden, käden); (2) Thân mạnh -te- (Ill. uuteen, veteen, käteen; Ess. uutena, kätenä — riêng vuosi là 'vuonna'!); (3) Part. sg. -tta/-ttä (uutta, vettä, vuotta, kättä); (4) Số nhiều -si- (uusia, vesiä, vuosia, käsiä)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "So sánh 4 nhóm thân danh từ (-nen, -i mới, -i cũ, -si)",
                headers = listOf("Nhóm / Gốc", "Genetiivi", "Partitiivi sg.", "Illatiivi sg.", "Partitiivi pl."),
                rows = listOf(
                    listOf("-nen: nainen", "naisen", "naista", "naiseen", "naisia"),
                    listOf("-nen: suomalainen", "suomalaisen", "suomalaista", "suomalaiseen", "suomalaisia"),
                    listOf("-i mới: pankki", "pankin", "pankkia", "pankkiin", "pankkeja"),
                    listOf("-i mới: bussi", "bussin", "bussia", "bussiin", "busseja"),
                    listOf("-i cũ: ovi", "oven", "ovea", "oveen", "ovia"),
                    listOf("-i cũ: kieli", "kielen", "kieltä", "kieleen", "kieliä"),
                    listOf("-i cũ: pieni", "pienen", "pientä", "pieneen", "pieniä"),
                    listOf("-si: uusi", "uuden", "uutta", "uuteen", "uusia"),
                    listOf("-si: vesi", "veden", "vettä", "veteen", "vesiä"),
                    listOf("-si: käsi", "käden", "kättä", "käteen", "käsiä")
                )
            )
        ),
        exceptionsVi = listOf(
            "Từ 'lapsi' (trẻ em) KHÔNG đi theo nhóm -si (*lapden sai!): Gen. lapsen, Part. sg. lasta (bỏ -p-!), Ill. lapseen, Part. pl. lapsia.",
            "Từ 'veitsi' (con dao): Gen. veitsen, Part. sg. veistä, Ill. veitseen, Part. pl. veitsiä.",
            "Từ 'vuosi' (năm) có Essiivi bất quy tắc là 'vuonna' (tänä vuonna, vuonna 2026) thay vì 'vuotena' (tuy 'vuotena' vẫn dùng được khi có tính từ mô tả như 'hyvänä vuotena').",
            "Từ 'lasi' (cái ly) và 'kurssi' (khóa học) là từ vay mượn (-i mới), KHÔNG thuộc nhóm -si: lasin, lasia, lasiin (không phải *laden!)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Ostin **uuden** puhelimen ja **sinisen** takin.", "Tôi đã mua một chiếc điện thoại mới và một chiếc áo khoác màu xanh dương.", "uusi → uuden (-si); sininen → sinisen (-nen)."),
            GrammarRichExample("Dễ", "Laita **ovi** kiinni ja juo lasi **vettä**.", "Đóng cửa lại và uống một ly nước đi.", "vesi → vettä (Partitiivi nhóm -si)."),
            GrammarRichExample("Trung bình", "Muutimme **uuteen** asuntoon **pienessä** kaupungissa.", "Chúng tôi đã chuyển tới căn hộ mới ở một thành phố nhỏ.", "uusi → uuteen (Ill.); pieni → pienessä (-i cũ)."),
            GrammarRichExample("Trung bình", "Opiskelen suomen **kieltä** ja puhun monien **suomalaisten** kanssa.", "Tôi học tiếng Phần Lan và nói chuyện với nhiều người Phần Lan.", "kieli → kieltä; suomalainen → Gen. pl. suomalaisten."),
            GrammarRichExample("Khó", "Kaupungissa on paljon **busseja** ja vanhoja **pankkeja**.", "Trong thành phố có nhiều xe buýt và các ngân hàng cũ.", "Nhóm -i mới đổi -i → -e- ở số nhiều: busseja, pankkeja."),
            GrammarRichExample("Khó", "Pese **kädet** lämpimällä **vedellä**, ennen kuin annat **lapselle** ruokaa.", "Rửa tay bằng nước ấm trước khi cho đứa trẻ ăn.", "käsi → kädet, vesi → vedellä, ngoại lệ lapsi → lapselle.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Ostin uusin auton.",
                rightFi = "Ostin uuden auton.",
                reasonVi = "'uusi' thuộc nhóm -si nên Genetiivi/Akkusatiivi là 'uuden'! Còn 'uusin' là tính từ so sánh nhất ('mới nhất')!"
            ),
            GrammarMistakeItem(
                wrongFi = "Puhun suomen kieliä.",
                rightFi = "Puhun suomen kieltä.",
                reasonVi = "'kieli' là danh từ -i cũ có chữ 'l' nên Partitiivi số ít là 'kieltä' (nói 1 ngôn ngữ); còn 'kieliä' là số nhiều ('nhiều ngôn ngữ')."
            ),
            GrammarMistakeItem(
                wrongFi = "Meillä on kaksi lapsia.",
                rightFi = "Meillä on kaksi lasta.",
                reasonVi = "Sau số 2 dùng Partitiivi SỐ ÍT; mà Partitiivi số ít bất quy tắc của 'lapsi' là 'lasta' (bỏ -p-)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "lasi (-i mới) vs. vesi / uusi (-si cổ)",
                differenceVi = "'lasi' là từ vay mượn ('glass') nên giữ nguyên -i: lasin, lasia, lasissa. Chỉ các từ gốc Phần Lan cổ đuôi -si (uusi, vesi, vuosi, käsi, kuukausi, viisi, kuusi) mới biến -de-/-te-/-t-.",
                exampleFi = "Lasissa on vettä.",
                exampleVi = "Trong ly có nước. (lasi → lasissa; vesi → vettä)"
            )
        ),
        registerComparisonVi = "Các quy tắc đổi thân -nen, -i mới, -i cũ và -si là nền tảng cứng của tiếng Phần Lan, dùng giống nhau hoàn toàn ở cả văn viết và văn nói (văn nói chỉ có thể rụng nhẹ âm cuối: 'uudes talos, pienes huonees').",
        registerPairs = listOf(
            "Asun uudessa talossa." to "Mä asun uudes talos.",
            "Juon kylmää vettä." to "Mä juon kylmää vettä.",
            "Puhun suomen kieltä." to "Mä puhun suomee / suomen kieltä."
        ),
        memoryTipDetailedVi = "Mẹo nhận diện nhanh nhóm -i: (1) Từ mượn giống tiếng Anh (pankki, bussi, posti, lasi, paperi) = -i MỚI (giữ i, số nhiều -eja); (2) Thiên nhiên/đời sống cổ (ovi, kivi, järvi, talvi, Suomi, kieli, pieni) = -i CŨ (đổi -e-); (3) Ngũ đại gia -si: uusi, vesi, vuosi, käsi, kuukausi → uuden–uutta–uuteen!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chia sang Genetiivi, Partitiivi số ít và Illatiivi từ 'käsi' (bàn tay):",
                answerFi = "käden, kättä, käteen",
                explanationVi = "Nhóm -si: thân yếu käde-, thân phụ âm kät- + -tä, thân mạnh käte- + -en."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chia sang Partitiivi số nhiều: (a) 'pankki' (-i mới), (b) 'ovi' (-i cũ), (c) 'ihminen' (-nen).",
                answerFi = "(a) pankkeja | (b) ovia | (c) ihmisiä",
                explanationVi = "-i mới → -eja; -i cũ rụng e → -ia; -nen → -sia/-siä."
            ),
            GrammarSelfCheckItem(
                promptVi = "Điền dạng đúng của 'lapsi' (Partitiivi số ít): 'Perheessä on kolme ___.'",
                answerFi = "lasta",
                explanationVi = "Ngoại lệ: lapsi → Partitiivi số ít 'lasta'."
            )
        )
    ),

    "sanatyypit_e_as_in_us" to GrammarFormulaDetail(
        formulaId = "sanatyypit_e_as_in_us",
        meaningAndUsageVi = """
            Bốn nhóm danh từ/tính từ trình độ B1 (-e, -as/-äs, -in, và -us/-ys) xuất hiện dày đặc trong văn bản công sở, báo chí và đề thi YKI.
            Điểm cần nắm thật chắc:
            • Ba nhóm đầu (-e, -as/-äs, -in) đều có K-P-T NGƯỢC (từ gốc là bậc yếu, khi biến cách nhảy lên bậc MẠNH: osoite → osoitteen, asiakas → asiakkaan, soitin → soittimen!).
            • Nhóm đuôi -us/-ys có HAI phân nhóm riêng biệt (rất hay bị nhầm!):
              1. Danh từ sự việc/đồ vật phái sinh từ động từ/danh từ → thân -ukse-/-ykse- (kokous → kokouksen, vastaus → vastauksen, kysymys → kysymyksen).
              2. Danh từ trừu tượng chỉ tính chất phái sinh từ tính từ → thân -ude-/-yde- (terveys → terveyden, vapaus → vapauden, ystävyys → ystävyyden).
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Nhóm -e (huone, perhe, osoite, vaate, parveke, tarve, kone) — K-P-T ngược!",
                "Thân nguyên âm kéo dài -e → -ee- (+ K-P-T mạnh): huone → huoneen, huoneessa; osoite → osoitteen; parveke → parvekkeen; tarve → tarpeen. Partitiivi sg. gắn -tta/-ttä vào gốc yếu: huonetta, osoitetta, parveketta. Illatiivi sg.: -seen (huoneeseen, osoitteeseen). Số nhiều: -ita/-itä (huoneita, vaatteita)."
            ),
            GrammarFormationStep(
                "Bước 2: Nhóm -as / -äs (asiakas, rikas, sairas, hammas, puhdas, lammas, vieras, lounas) — K-P-T ngược!",
                "Bỏ -s, kéo dài -a/-ä → -aa-/-ää- (+ K-P-T mạnh): asiakas → asiakkaan, asiakkaassa; rikas → rikkaan; hammas → hampaan; puhdas → puhtaan; lammas → lampaan. Partitiivi sg.: gốc + -ta/-tä (asiakasta, hammasta, puhdasta). Illatiivi sg.: -seen (asiakkaaseen). Số nhiều: -aita/-äitä (asiakkaita, hampaita)."
            ),
            GrammarFormationStep(
                "Bước 3: Nhóm -in (puhelin, avain, eläin, soitin, keitin, tuuletin, lämmitin) — K-P-T ngược!",
                "Đổi -in → -ime- (+ K-P-T mạnh): puhelin → puhelimen, puhelimessa, puhelimeen; avain → avaimen; soitin → soittimen; keitin → keittimen. Partitiivi sg.: gốc + -ta/-tä (puhelinta, avainta, soitinta). Số nhiều: -imia/-imiä (puhelimia, avaimia, soittimia)."
            ),
            GrammarFormationStep(
                "Bước 4: Nhóm -us / -ys — PHÂN BIỆT 2 PHÂN NHÓM (-ukse- vs. -ude-)",
                "• Phân nhóm A (sự kiện, kết quả, nơi chốn — từ động từ/danh từ: kokous, vastaus, kysymys, yritys, harjoitus, rakennus, keskus): thân -ukse-/-ykse- (kokouksen, kokousta, kokoukseen, kokouksia; kysymyksen, kysymystä, kysymyksiä).\n• Phân nhóm B (tính chất trừu tượng — từ tính từ: terveys, vapaus, rakkaus, vaikeus, ystävyys, tyytyväisyys): thân yếu -ude-/-yde- (terveyden, terveydessä), thân mạnh -ute-/-yte- (Ill. terveyteen, Ess. terveytenä), Part. sg. -utta/-yttä (terveyttä, vapautta), số nhiều -uksi-/-yksi- (vaikeuksia, mahdollisuuksia)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng biến cách 5 mẫu thân từ B1 (kèm K-P-T ngược)",
                headers = listOf("Nhóm / Gốc", "Genetiivi", "Partitiivi sg.", "Illatiivi sg.", "Partitiivi pl."),
                rows = listOf(
                    listOf("-e: huone", "huoneen", "huonetta", "huoneeseen", "huoneita"),
                    listOf("-e (KPT): osoite", "osoitteen", "osoitetta", "osoitteeseen", "osoitteita"),
                    listOf("-e (KPT): tarve", "tarpeen", "tarvetta", "tarpeeseen", "tarpeita"),
                    listOf("-as (KPT): asiakas", "asiakkaan", "asiakasta", "asiakkaaseen", "asiakkaita"),
                    listOf("-as (KPT): hammas", "hampaan", "hammasta", "hampaaseen", "hampaita"),
                    listOf("-in: puhelin", "puhelimen", "puhelinta", "puhelimeen", "puhelimia"),
                    listOf("-in (KPT): soitin", "soittimen", "soitinta", "soittimeen", "soittimia"),
                    listOf("-us (A): kokous", "kokouksen", "kokousta", "kokoukseen", "kokouksia"),
                    listOf("-ys (A): kysymys", "kysymyksen", "kysymystä", "kysymykseen", "kysymyksiä"),
                    listOf("-(u)us (B): terveys", "terveyden", "terveyttä", "terveyteen", "terveyksiä*")
                ),
                footnoteVi = "*Danh từ trừu tượng đếm được ở số nhiều dùng -uksia/-yksiä: vaikeus → vaikeuden (sg.), vaikeuksia (pl.); mahdollisuus → mahdollisuuden (sg.), mahdollisuuksia (pl.)."
            )
        ),
        exceptionsVi = listOf(
            "Vài từ đuôi -e KHÔNG kéo dài thành -ee- mà chia bình thường: 'kolme → kolmen' (số 3), 'nukke → nuken' (búp bê), 'itse → itsen' (bản thân), và tên riêng như 'Kalle → Kallen', 'Ville → Villen'.",
            "Mẹo phân biệt nhanh -ukse- và -ude-: Nếu từ đó gốc là ĐỘNG TỪ (vastata → vastaus, kysyä → kysymys, harjoitella → harjoitus, yrittää → yritys) thì 99% là -ukse-/-ykse-. Nếu gốc là TÍNH TỪ (terve → terveys, vapaa → vapaus, vaikea → vaikeus, mahdollinen → mahdollisuus) thì 100% là -ude-/-yde-!",
            "Các danh từ đuôi -os / -ös / -es (tulos, ostos, vihannes, päätös) cũng chia giống hệt Phân nhóm A (-okse-/-ökse-/-ekse-): tulos → tuloksen, päätös → päätöksen, vihannes → vihanneksen."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Varaamme **neuvotteluhuoneen** aamupäiväksi.", "Chúng tôi đặt phòng họp cho buổi sáng.", "huone → huoneen (-e → -ee-)."),
            GrammarRichExample("Dễ", "Voitko lähettää minulle uuden **osoitteen** ja **puhelimen** numeron?", "Bạn có thể gửi cho tôi địa chỉ mới và số điện thoại không?", "osoite → osoitteen (K-P-T ngược); puhelin → puhelimen."),
            GrammarRichExample("Trung bình", "**Asiakkaan** **tyytyväisyys** ja hyvä **terveys** ovat tärkeitä.", "Sự hài lòng của khách hàng và sức khỏe tốt là những điều quan trọng.", "asiakas → asiakkaan (K-P-T ngược)."),
            GrammarRichExample("Trung bình", "Sain **vastauksen** **kysymykseeni** heti **kokouksen** jälkeen.", "Tôi đã nhận được câu trả lời cho câu hỏi của mình ngay sau cuộc họp.", "Cả 3 từ đều thuộc phân nhóm -ukse-/-ykse-!"),
            GrammarRichExample("Khó", "Meillä on paljon **mahdollisuuksia**, vaikka alussa oli pieniä **vaikeuksia**.", "Chúng tôi có nhiều cơ hội dù ban đầu có những khó khăn nhỏ.", "Số nhiều của phân nhóm -ude- là -uksia/-yksiä!"),
            GrammarRichExample("Khó", "Ostin uusia **vaatteita**, kävin **hammaslääkärissä** **hampaan** takia ja huolsin **kahvinkeittimen**.", "Tôi đã mua quần áo mới, đi nha sĩ vì cái răng và bảo dưỡng máy pha cà phê.", "vaate → vaatteita, hammas → hampaan, keitin → keittimen.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Laitan sinulle puhelinin numeron.",
                rightFi = "Laitan sinulle puhelimen numeron.",
                reasonVi = "Nhóm danh từ đuôi '-in' (chỉ dụng cụ/vật) đổi thành '-ime-': puhelin → puhelimen, avain → avaimen."
            ),
            GrammarMistakeItem(
                wrongFi = "Sain vastauden sähköpostiin.",
                rightFi = "Sain vastauksen sähköpostiin.",
                reasonVi = "'vastaus' phái sinh từ động từ 'vastata' nên thuộc phân nhóm '-ukse-' (vastauksen), KHÔNG phải '-ude-' (*vastauden)!"
            ),
            GrammarMistakeItem(
                wrongFi = "Hänen osoiten on muuttunut.",
                rightFi = "Hänen osoitteensa on muuttunut.",
                reasonVi = "'osoite' thuộc nhóm '-e' có K-P-T ngược: kéo dài -ee- và gấp đôi -tt- (osoite → osoitteen → osoitteensa)."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "kokous → kokouksen (-ukse-) vs. terveys → terveyden (-ude-)",
                differenceVi = "Cùng kết thúc bằng '-us/-ys' nhưng khác hẳn gốc từ: phái sinh từ động từ/danh từ (kokous, vastaus, kysymys, harjoitus, rakennus) dùng '-ukse-/-ykse-'; tính chất trừu tượng từ tính từ (terveys, vapaus, vaikeus, ystävyys) dùng '-ude-/-yde-'.",
                exampleFi = "Kokouksen aihe ↔ Terveyden hoito.",
                exampleVi = "Chủ đề của cuộc họp ↔ Chăm sóc sức khỏe."
            )
        ),
        registerComparisonVi = "Mọi biến đổi thân từ này đều bắt buộc ở cả văn viết và văn nói (người bản xứ luôn nói 'puhelimen, huoneen, asiakkaan, kokouksen, terveyden'). Nắm vững bảng này sẽ loại bỏ 80% lỗi biến cách danh từ ở trình độ B1.",
        registerPairs = listOf(
            "Odotan vastausta kysymykseeni." to "Mä ootan vastaust mun kysymykseen.",
            "Missä minun avaimeni ovat?" to "Missä mun avaimet on?",
            "Asunnossa on parveke." to "Asunnos on parveke."
        ),
        memoryTipDetailedVi = "Nhớ nhanh 5 công thức vàng: -e → -ee- (huoneen) | -as → -aa- (asiakkaan) | -in → -ime- (puhelimen) | -us từ ĐỘNG TỪ → -ukse- (vastauksen) | -(u)us từ TÍNH TỪ → -ude- (terveyden). Và 3 nhóm đầu đều BẬT K-P-T MẠNH!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chia sang Genetiivi (-n) 4 từ sau: 'parveke', 'hammas', 'soitin', 'kysymys'.",
                answerFi = "parvekkeen, hampaan, soittimen, kysymyksen",
                explanationVi = "K-P-T ngược ở 3 từ đầu (k→kk, mm→mp, t→tt) và phân nhóm -ykse- ở 'kysymys'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Phân biệt Genetiivi của 'harjoitus' (bài tập) và 'vaikeus' (sự khó khăn):",
                answerFi = "harjoituksen, vaikeuden",
                explanationVi = "'harjoitus' từ động từ 'harjoitella' → -ukse-; 'vaikeus' từ tính từ 'vaikea' → -ude-."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chia sang Illatiivi ('vào trong...'): 'uusi huone' và 'tärkeä kokous'.",
                answerFi = "uuteen huoneeseen, tärkeään kokoukseen",
                explanationVi = "Nhóm -e dùng Illatiivi '-seen' (huoneeseen); nhóm -ukse- dùng '-een' (kokoukseen)."
            )
        ),
        correctedRulePattern = "-e → -ee- (huoneen) | -as → -aa- (asiakkaan) | -in → -ime- (puhelimen) | -us/-ys (từ V/N) → -ukse- (kokouksen) | -(u)us (từ Adj) → -ude- (terveyden)"
    ),

    "johdokset_minen_ja_us" to GrammarFormulaDetail(
        formulaId = "johdokset_minen_ja_us",
        meaningAndUsageVi = """
            Hệ thống hậu tố cấu tạo từ (johdokset) là siêu năng lực giúp bạn tự nhân gấp 3–4 lần vốn từ vựng tiếng Phần Lan chỉ từ các động từ và tính từ đã biết:
            1. -minen (biến MỌI động từ thành danh từ chỉ hành động — "việc làm gì"): lukea → lukeminen (việc đọc), uida → uiminen (việc bơi).
            2. -ja / -jä (biến động từ thành danh từ chỉ người thực hiện/nghề nghiệp — "người làm gì"): opettaa → opettaja (giáo viên), opiskella → opiskelija (học viên).
            3. -us/-ys & -(u)us/-(y)ys (tạo danh từ kết quả/sự kiện từ động từ và danh từ trừu tượng từ tính từ): vastata → vastaus, terve → terveys.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Tạo danh từ hành động '-minen' từ THÂN MẠNH (ngôi 'he' bỏ -vat/-vät)",
                "Lấy động từ chia ngôi 'he', bỏ '-vat/-vät', gắn '-minen' (KHÔNG cần hòa âm — luôn là -minen!): lukea (lukevat) → lukeminen | uida (uivat) → uiminen | opiskella (opiskelevat) → opiskeleminen | pelata (pelaavat) → pelaaminen | valita (valitsevat) → valitseminen | tehdä (tekevät) → tekeminen."
            ),
            GrammarFormationStep(
                "Bước 2: Biến cách '-minen' y hệt nhóm danh từ '-nen' (-mise- / -mista)",
                "uiminen → uimisen (Gen.), uimista (Part. sg.), uimisesta (Elat.), uimiseen (Ill.). VD: 'Pidän lukemisesta' (Tôi thích việc đọc sách), 'Kielen oppiminen vaatii aikaa.'"
            ),
            GrammarFormationStep(
                "Bước 3: Tạo danh từ chỉ người '-ja / -jä' từ THÂN MẠNH + quy tắc ĐỔI -e- → -i-!",
                "Lấy thân mạnh (ngôi 'he' bỏ -vat/-vät) + -ja/-jä theo hòa âm: opettaa → opettaja, laulaa → laulaja, myydä → myyjä, pelata → pelaaja, siivota → siivooja.\nQUAN TRỌNG: Nếu thân mạnh kết thúc bằng chữ '-e-' (như VT3, VT1 -ea/-eä, tehdä, nähdä), chữ '-e-' ĐỔI THÀNH '-i-' trước -ja/-jä! VD: lukea (luke-) → lukija, opiskella (opiskele-) → opiskelija, kuunnella (kuuntele-) → kuuntelija, tehdä (teke-) → tekijä, nähdä (näke-) → näkijä!"
            ),
            GrammarFormationStep(
                "Bước 4: Tạo danh từ trừu tượng/kết quả với -us/-ys và -(u)us/-(y)ys",
                "• Từ tính từ → -(u)us/-(y)ys (biến cách -ude-): vapaa → vapaus, terve → terveys, ystävä → ystävyys, vaikea → vaikeus, mahdollinen → mahdollisuus.\n• Từ động từ → -us/-ys (biến cách -ukse-): vastata → vastaus, kysyä → kysymys, harjoitella → harjoitus, kouluttaa → koulutus."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bảng phái sinh '-minen' và '-ja/-jä' qua 6 nhóm động từ",
                headers = listOf("Động từ (VT)", "Thân mạnh (he-)", "Hành động (-minen)", "Người làm (-ja/-jä)"),
                rows = listOf(
                    listOf("opettaa (VT1)", "opetta-", "opettaminen", "opettaja"),
                    listOf("lukea (VT1 -ea)", "luke-", "lukeminen", "lukija (-e-→-i-!)"),
                    listOf("myydä (VT2)", "myy-", "myyminen", "myyjä"),
                    listOf("opiskella (VT3)", "opiskele-", "opiskeleminen", "opiskelija (-e-→-i-!)"),
                    listOf("kuunnella (VT3)", "kuuntele-", "kuunteleminen", "kuuntelija (-e-→-i-!)"),
                    listOf("pelata (VT4)", "pelaa-", "pelaaminen", "pelaaja"),
                    listOf("valita (VT5)", "valitse-", "valitseminen", "valitsija (-e-→-i-!)"),
                    listOf("tehdä (bất quy tắc)", "teke-", "tekeminen", "tekijä (-e-→-i-!)")
                )
            )
        ),
        exceptionsVi = listOf(
            "Chú ý phân biệt tân ngữ của danh từ '-minen': tân ngữ đứng TRƯỚC '-minen' phải chuyển sang GENETIIVI! VD: 'lukea kirjaa' → 'kirjan lukeminen' (việc đọc sách); 'oppia kieltä' → 'kielen oppiminen' (việc học ngôn ngữ).",
            "Các danh từ chỉ người đuôi '-ja/-jä' biến cách theo danh từ thông thường kết thúc bằng -a/-ä (opettaja → opettajan, opettajaa, opettajia; opiskelija → opiskelijan, opiskelijaa, opiskelijoita)."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "Pidän **lukemisesta** ja **uimisesta**.", "Tôi thích việc đọc sách và bơi lội.", "pitää + Elatiivi: lukeminen → lukemisesta."),
            GrammarRichExample("Dễ", "Hän on kokenut **opettaja**, ja minä olen uusi **opiskelija**.", "Cô ấy là giáo viên giàu kinh nghiệm, còn tôi là học viên mới.", "opettaa → opettaja; opiskella → opiskelija (-e- → -i-)."),
            GrammarRichExample("Trung bình", "Uuden kielen **oppiminen** vaatii säännöllistä **harjoittelua**.", "Việc học một ngôn ngữ mới đòi hỏi sự luyện tập đều đặn.", "Tân ngữ 'uuden kielen' ở Genetiivi trước 'oppiminen'."),
            GrammarRichExample("Trung bình", "Tämän kirjan **kirjoittaja** on saanut paljon kiitosta **lukijoilta**.", "Tác giả cuốn sách này đã nhận được nhiều lời khen từ độc giả.", "kirjoittaa → kirjoittaja; lukea → lukija (Abl. pl. lukijoilta)."),
            GrammarRichExample("Khó", "Tupakan **polttaminen** on kielletty parvekkeella **terveyden** ja **turvallisuuden** vuoksi.", "Việc hút thuốc bị cấm ngoài ban công vì sức khỏe và sự an toàn.", "polttaminen (-minen), terveys → terveyden, turvallisuus → turvallisuuden."),
            GrammarRichExample("Khó", "Työn **hakeminen** voi tuntua raskaalta, mutta hyvä **koulutus** avaa uusia **mahdollisuuksia**.", "Việc xin việc có thể gây mệt mỏi, nhưng nền giáo dục tốt mở ra nhiều cơ hội mới.", "Kết hợp nhuần nhuyễn -minen, -us và -uus (rất hay cho bài luận YKI!).")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Olen suomen kielen opiskeleja.",
                rightFi = "Olen suomen kielen opiskelija.",
                reasonVi = "Khi thân mạnh kết thúc bằng '-e-' (opiskele-, luke-, kuuntele-, teke-), chữ '-e-' PHẢI đổi thành '-i-' trước '-ja/-jä' → opiskelija, lukija, tekijä!"
            ),
            GrammarMistakeItem(
                wrongFi = "Kirjoitan kirja lukeminen.",
                rightFi = "Kirjan lukeminen on hyödyllistä.",
                reasonVi = "Khi dùng '-minen' làm danh từ hóa, tân ngữ đặt TRƯỚC nó phải chia ở Genetiivi ('kirjan lukeminen', không phải 'kirja lukeminen')."
            ),
            GrammarMistakeItem(
                wrongFi = "Pidän lukeminesta.",
                rightFi = "Pidän lukemisesta.",
                reasonVi = "'-minen' biến cách giống nhóm '-nen' (-mise-): Elatiivi là 'lukemisesta', Partitiivi là 'lukemista'."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "On kivaa uida (A-infinitiivi) vs. Uiminen on kivaa (-minen)",
                differenceVi = "Cùng diễn đạt 'bơi lội thật vui', nhưng '-minen' biến hành động thành một DANH TỪ thực thụ nên có thể chia mọi cách (uimisesta, uimiseen, uimista) — đặc biệt tiện sau các động từ đòi cách như 'pitää + -sta', 'väsyä + -Vn', 'aloittaa + Part.'.",
                exampleFi = "Tykkään uimisesta. (= Tykkään uida.)",
                exampleVi = "Tôi thích bơi lội."
            )
        ),
        registerComparisonVi = "Danh từ hóa bằng '-minen' và danh từ trừu tượng '-(u)us' là dấu ấn của văn viết học thuật và bài thi YKI B1–B2. Trong văn nói, người ta vẫn dùng 'uiminen, lukeminen, opiskelija, tekijä' rất thường xuyên, nhưng đôi khi thích dùng động từ trực tiếp ('Mä tykkään uida' thay cho 'Pidän uimisesta').",
        registerPairs = listOf(
            "Pidän ruoan laittamisesta." to "Mä tykkään kokata / laittaa ruokaa.",
            "Hän on hyvä kirjoittaja." to "Se on hyvä kirjoittaja.",
            "Kielen oppiminen on tärkeää." to "Kielen oppiminen on tärkee(tä)."
        ),
        memoryTipDetailedVi = "Cả '-minen' và '-ja/-jä' đều lấy từ THÂN MẠNH ngôi 'he'! Chỉ nhớ đúng 1 ngoại lệ vàng cho '-ja/-jä': thân kết thúc bằng '-e-' thì đổi '-e- → -i-' (luke- → lukija, opiskele- → opiskelija, teke- → tekijä)!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Tạo danh từ chỉ người (-ja/-jä) từ 3 động từ: 'kuunnella', 'tehdä', 'siivota'.",
                answerFi = "kuuntelija, tekijä, siivooja",
                explanationVi = "kuuntele- → kuuntelija (-e-→-i-), teke- → tekijä (-e-→-i- + ä), siivoa- → siivooja (thân mạnh VT4 kéo dài)."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chia đúng dạng của 'opiskella' (-minen): 'Olen innostunut suomen ___ (pitää/innostua + Elatiivi -sta).'",
                answerFi = "opiskelemisesta",
                explanationVi = "opiskella → opiskeleminen → Elatiivi 'opiskelemisesta'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chuyển cụm 'ostaa asunto' (mua căn hộ) thành danh từ ghép/cụm với '-minen':",
                answerFi = "asunnon ostaminen",
                explanationVi = "Tân ngữ đứng trước '-minen' chia Genetiivi: asunto → asunnon + ostaminen."
            )
        )
    ),

    "kohteliaisuus_muodot" to GrammarFormulaDetail(
        formulaId = "kohteliaisuus_muodot",
        meaningAndUsageVi = """
            Văn hóa lịch sự Phần Lan KHÔNG nằm ở những lời ca tụng hoa mỹ mà nằm ở sự ngắn gọn, tôn trọng không gian cá nhân, dùng Konditionaali (-isi-) và xưng hô 'te' (Teitittely) đúng hoàn cảnh.
            Công thức này tổng hợp trọn bộ mẫu mở đầu, nhờ vả, xin lỗi, cảm ơn và kết thư chuẩn cho email công việc, liên hệ Kela/trường học/công ty và bài viết Viesti (Thư tín) trong kỳ thi YKI B1–B2.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Chọn lời chào mở đầu phù hợp mức độ trang trọng",
                "• Bạn bè / thân mật: Moi Matti! / Hei Anna!\n• Đồng nghiệp, giáo viên, liên hệ phổ thông (rất chuẩn ở Phần Lan!): Hei Matti, / Hei!\n• Trang trọng (cơ quan, khách hàng, đơn xin việc, YKI thư chính thức): Hyvä vastaanottaja, / Hyvä asiakaspalvelu, / Arvoisa johtaja,.\nLưu ý: Sau lời chào có dấu phẩy (Hei Matti,), dòng tiếp theo vẫn VIẾT HOA chữ cái đầu tiên theo chuẩn Phần Lan!"
            ),
            GrammarFormationStep(
                "Bước 2: Nhờ vả & hỏi thông tin bằng Konditionaali (-isi-) để giảm độ ra lệnh",
                "• Thân mật/đồng nghiệp: Voisitko...? / Saisinko...? / Haluaisin kysyä...\n• Trang trọng/công sở: Voisitteko ystävällisesti...? / Olisiko mahdollista, että...? / Haluaisin tiedustella, onko... / Olisin erittäin kiitollinen, jos voisitte..."
            ),
            GrammarFormationStep(
                "Bước 3: Xin lỗi, khiếu nại lịch sự và cảm ơn",
                "• Xin lỗi: Olen pahoillani viivästyksestä. / Pahoittelen aiheutunutta vaivaa.\n• Phản ánh lịch sự: Haluaisin huomauttaa, että... / Toivoisin, että asia voitaisiin korjata mahdollisimman pian.\n• Cảm ơn: Kiitos jo etukäteen! / Kiitos nopeasta vastauksesta! / Kiitos avustanne!"
            ),
            GrammarFormationStep(
                "Bước 4: Chọn lời kết thư chuẩn (và ký tên rõ ràng)",
                "• Trang trọng chuẩn mực: Ystävällisin terveisin, / Parhain terveisin,\n• Trung tính / đồng nghiệp: Terveisin,\n• Thân mật: Terveisin / Moikka / Nähdään pian,\n(Theo Kotus, có dấu phẩy hoặc không dấu phẩy sau 'Ystävällisin terveisin' đều đúng chuẩn!)"
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Khung mẫu Email / YKI Viesti theo 2 cấp độ",
                headers = listOf("Phần thư", "Thân mật (Epämuodollinen)", "Trang trọng (Muodollinen)"),
                rows = listOf(
                    listOf("Mở đầu", "Moi Liisa! / Hei Mikko,", "Hyvä asiakaspalvelu, / Hei,"),
                    listOf("Mục đích", "Kirjoitan sulle, koska...", "Otan teihin yhteyttä koskien..."),
                    listOf("Nhờ vả", "Voisitko auttaa mua...?", "Voisitteko ystävällisesti lähettää...?"),
                    listOf("Hỏi lịch sự", "Onks sulla aikaa...?", "Haluaisin tiedustella, olisiko mahdollista..."),
                    listOf("Xin lỗi", "Anteeksi, etten pääse!", "Pahoittelen, etten valitettavasti pääse."),
                    listOf("Cảm ơn", "Kiitti jo etukäteen!", "Kiitos avustanne jo etukäteen."),
                    listOf("Kết thư", "Terveisin, Minh / Nähdään!", "Ystävällisin terveisin, Minh Nguyen")
                )
            )
        ),
        exceptionsVi = listOf(
            "Ở Phần Lan, sinh viên gọi giáo viên và nhân viên gọi sếp bằng TÊN RIÊNG và 'sinä' là chuyện hoàn toàn bình thường (Hei Pekka,). Tuy nhiên trong bài thi YKI khi viết cho cơ quan, công ty, chủ nhà lạ mặt hoặc khách hàng, dùng 'te' (Voisitteko / Teidän) luôn an toàn và ghi điểm trang trọng cao hơn!",
            "Tuyệt đối KHÔNG dịch 'Dear Mr. X / Dear Teacher' sang 'Rakas opettaja'! Chữ 'rakas' trong tiếng Phần Lan nghĩa là 'người yêu dấu / thân yêu nhất', chỉ dùng cho gia đình, người yêu hoặc bạn cực thân. Thay vào đó dùng 'Hei [Tên],' hoặc 'Hyvä [Chức danh],'."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Hei** Anna, **voisitko** lähettää minulle kurssin aikataulun?", "Chào Anna, bạn có thể gửi cho mình lịch học của khóa không?", "Email bán trang trọng gửi giáo viên/bạn học."),
            GrammarRichExample("Dễ", "**Kiitos** nopeasta vastauksesta! **Terveisin**, Minh", "Cảm ơn bạn đã trả lời nhanh! Thân mến, Minh", "Kết thư gọn gàng, chuẩn văn hóa Phần Lan."),
            GrammarRichExample("Trung bình", "**Hyvä asiakaspalvelu**, **haluaisin tiedustella**, onko tilaukseni jo lähetetty.", "Kính gửi bộ phận chăm sóc khách hàng, tôi muốn hỏi thăm liệu đơn hàng của tôi đã được gửi đi chưa.", "Dùng 'haluaisin tiedustella' + câu hỏi gián tiếp '-ko'."),
            GrammarRichExample("Trung bình", "**Olen pahoillani**, mutta en valitettavasti pääse osallistumaan huomiseen kokoukseen.", "Tôi rất lấy làm tiếc, nhưng tiếc rằng tôi không thể tham dự cuộc họp ngày mai.", "Xin lỗi lịch sự khi báo vắng mặt."),
            GrammarRichExample("Khó", "**Olisiko mahdollista** siirtää vastaanottoaikaani ensi viikon tiistaille? **Kiitos avustanne jo etukäteen!**", "Liệu có thể dời lịch hẹn của tôi sang thứ Ba tuần sau được không ạ? Xin cảm ơn sự hỗ trợ của quý vị trước!", "Mẫu vàng cho thư liên hệ phòng khám / Kela / YKI."),
            GrammarRichExample("Khó", "**Olisin erittäin kiitollinen**, jos **voisitte** korjata virheellisen laskun mahdollisimman pian. **Ystävällisin terveisin**, Minh Nguyen", "Tôi sẽ vô cùng biết ơn nếu quý vị có thể sửa lại hóa đơn bị sai sớm nhất có thể. Trân trọng, Minh Nguyen", "Thư khiếu nại lịch sự chuẩn YKI B1–B2.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Rakas asiakaspalvelu, lähetä minulle uusi lasku!",
                rightFi = "Hyvä asiakaspalvelu, voisitteko lähettää minulle uuden laskun?",
                reasonVi = "Hai lỗi lớn: (1) Không dùng 'Rakas' cho công ty/người lạ (phải dùng 'Hyvä / Hei'); (2) Không dùng mệnh lệnh trần 'lähetä' mà dùng Konditionaali lịch sự 'voisitteko lähettää'."
            ),
            GrammarMistakeItem(
                wrongFi = "Haluan kysyä, jos voitte auttaa minua.",
                rightFi = "Haluaisin kysyä, voisitteko auttaa minua.",
                reasonVi = "Dùng 'Haluaisin' thay 'Haluan' cho mềm mại, và dùng '-ko' ('voisitteko') thay cho 'jos' trong câu hỏi gián tiếp."
            ),
            GrammarMistakeItem(
                wrongFi = "Hei Matti, minä kirjoitan sinulle...",
                rightFi = "Hei Matti,\nKirjoitan sinulle...",
                reasonVi = "Trong email tiếng Phần Lan, lời chào đứng riêng một dòng, xuống dòng viết hoa chữ đầu đoạn nội dung (và không cần lặp chữ 'minä')."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "Voisitko...? (sinuttelu) vs. Voisitteko...? (teitittely)",
                differenceVi = "Cả hai đều lịch sự nhờ Konditionaali, nhưng 'Voisitko' dùng cho người quen, đồng nghiệp, bạn bè; 'Voisitteko' dùng cho cơ quan, công ty, người lạ lớn tuổi hoặc thư hành chính trang trọng.",
                exampleFi = "Voisitko tarkistaa tämän? ↔ Voisitteko ystävällisesti tarkistaa tämän?",
                exampleVi = "Bạn kiểm tra giúp cái này được không? ↔ Quý vị vui lòng kiểm tra giúp mục này được không ạ?"
            )
        ),
        registerComparisonVi = "Phần Lan coi trọng tính nhất quán về mức độ trang trọng (sävy). Trong kỳ thi YKI thường có 1 bức thư thân mật gửi bạn bè (dùng Moi!, sinä, giọng tự nhiên) và 1 bức thư trang trọng gửi công ty/chủ nhà/cơ quan (dùng Hyvä / Hei, teitittely, Konditionaali, Ystävällisin terveisin). Đừng trộn hai phong cách này trong cùng một bài!",
        registerPairs = listOf(
            "Voisitteko ystävällisesti auttaa?" to "Voiks sä vähän jeesata?",
            "Pahoittelen myöhästymistäni." to "Anteeks et mä oon myöhässä!",
            "Ystävällisin terveisin," to "Terkkuja / Moikka,"
        ),
        memoryTipDetailedVi = "Công thức 4 bước viết thư YKI không bao giờ mất điểm: (1) Mở: 'Hei / Hyvä...' (CẤM 'Rakas'!), (2) Yêu cầu: luôn có '-isi-' ('Voisitteko / Haluaisin / Olisiko mahdollista'), (3) Chốt: 'Kiitos jo etukäteen!', (4) Kết: 'Ystävällisin terveisin,'!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Chuyển yêu cầu thô sau thành câu lịch sự trang trọng: 'Lähetä minulle todistus!'",
                answerFi = "Voisitteko ystävällisesti lähettää minulle todistuksen?",
                explanationVi = "Dùng Konditionaali 'Voisitteko' + 'ystävällisesti', và nhớ tân ngữ 'todistuksen' có -n vì không còn là mệnh lệnh!"
            ),
            GrammarSelfCheckItem(
                promptVi = "Tại sao KHÔNG nên mở đầu email gửi hiệu trưởng bằng 'Rakas rehtori,'?",
                answerFi = "Vì 'rakas' chỉ dùng cho người thân/người yêu; với hiệu trưởng phải dùng 'Hyvä rehtori,' hoặc 'Arvoisa rehtori,' (hoặc 'Hei [Tên],').",
                explanationVi = "Tránh dịch máy chữ 'Dear' tiếng Anh sang 'Rakas'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Viết lời kết thư trang trọng chuẩn nhất trong tiếng Phần Lan:",
                answerFi = "Ystävällisin terveisin,",
                explanationVi = "'Ystävällisin terveisin' là lời kết chuẩn cho mọi email công việc, hành chính và thư trang trọng YKI."
            )
        )
    ),

    "mielipide_perustelu_yki" to GrammarFormulaDetail(
        formulaId = "mielipide_perustelu_yki",
        meaningAndUsageVi = """
            Trong bài thi YKI B1–B2 (cả phần Viết 'Mielipidekirjoitus' lẫn phần Nói 'Puheenvuoro'), điểm cao không đến từ những từ vựng quá hiếm mà đến từ TÍNH MẠCH LẠC (koheesio) và LẬP LUẬN HAI CHIỀU (perustelu + vastaväite).
            Công thức cuối cùng (#128) trang bị cho bạn bộ từ nối chuẩn xác theo 6 chức năng: Nêu quan điểm, Liệt kê ý, Đưa ví dụ, Phản biện/Đối lập, Nguyên nhân–Kết quả, và Kết luận tổng kết.
        """.trimIndent(),
        formationSteps = listOf(
            GrammarFormationStep(
                "Bước 1: Mở bài — Nêu chủ đề & quan điểm rõ ràng",
                "Nykyään keskustellaan paljon siitä, ... (Ngày nay người ta bàn luận nhiều về việc...) | Mielestäni / Minusta / Olen sitä mieltä, että... (Theo tôi / Tôi cho rằng...)."
            ),
            GrammarFormationStep(
                "Bước 2: Phát triển luận điểm & dẫn chứng — Liệt kê mạch lạc",
                "Ensinnäkin... (Trước hết là...) → Toiseksi... (Thứ hai là...) → Lisäksi... (Ngoài ra...) → Esimerkiksi... / Muun muassa... (Ví dụ như / Trong số đó...)."
            ),
            GrammarFormationStep(
                "Bước 3: Đưa góc nhìn đối lập / phản biện (Chìa khóa ăn điểm B2!)",
                "Toisaalta... (Mặt khác...) | Kuitenkin... (Tuy nhiên...) | Sen sijaan... (Thay vào đó...) | Siitä huolimatta... (Mặc dù vậy...) | On totta, että..., mutta... (Đúng là..., nhưng...)."
            ),
            GrammarFormationStep(
                "Bước 4: Nguyên nhân–Kết quả & Kết luận sắc gọn",
                "• Hệ quả: Siksi... / Tämän vuoksi... / Tästä syystä... / Näin ollen... (Vì vậy / Do đó...).\n• Kết luận: Lopuksi... / Kaiken kaikkiaan... / Yhteenvetona voidaan todeta, että... (Tóm lại có thể nhận định rằng...).\nCHÚ Ý DẤU PHẨY: Trong tiếng Phần Lan, KHÔNG đặt dấu phẩy sau một từ nối đơn đứng đầu câu ('Ensinnäkin etätyö säästää aikaa.' — khác tiếng Anh 'Firstly,'!)."
            )
        ),
        tables = listOf(
            GrammarInflectionTable(
                titleVi = "Bộ 6 nhóm từ nối lập luận chuẩn YKI B1–B2",
                headers = listOf("Chức năng", "Từ nối chuẩn kirjakieli", "Nghĩa tiếng Việt"),
                rows = listOf(
                    listOf("Nêu ý kiến", "Mielestäni / Olen sitä mieltä, että...", "Theo tôi / Tôi cho rằng..."),
                    listOf("Liệt kê", "Ensinnäkin... Toiseksi... Lisäksi...", "Trước hết... Thứ hai... Ngoài ra..."),
                    listOf("Dẫn chứng", "Esimerkiksi / Kuten / Muun muassa", "Ví dụ như / Như là / Trong số đó"),
                    listOf("Đối lập", "Toisaalta / Kuitenkin / Sen sijaan", "Mặt khác / Tuy nhiên / Thay vào đó"),
                    listOf("Hệ quả", "Siksi / Tämän vuoksi / Tästä syystä", "Vì vậy / Vì lý do này / Do đó"),
                    listOf("Kết luận", "Lopuksi / Kaiken kaikkiaan / Yhteenvetona...", "Cuối cùng / Nhìn chung / Tóm lại...")
                ),
                footnoteVi = "Quy tắc dấu phẩy Kotus: KHÔNG có dấu phẩy sau 'Ensinnäkin, Toiseksi, Lisäksi, Toisaalta, Siksi, Esimerkiksi' khi chúng đứng đầu câu đơn!"
            )
        ),
        exceptionsVi = listOf(
            "Từ nối 'kuitenkin' (tuy nhiên) trong tiếng Phần Lan tự nhiên nhất khi đặt ở VỊ TRÍ THỨ 2 trong câu thay vì đầu câu: 'Etätyö on kätevää. Se voi kuitenkin aiheuttaa yksinäisyyttä.' (tự nhiên hơn nhiều so với đặt 'Kuitenkin' ở đầu câu!).",
            "Tránh lặp máy móc cặp 'Ensinnäkin... Toiseksi... Kolmanneksi... Neljänneksi...' quá dài — chỉ cần 'Ensinnäkin... Toiseksi... Lisäksi... Toisaalta... Lopuksi...' là đủ trọn vẹn 1 bài viết YKI chuẩn mực."
        ),
        richExamples = listOf(
            GrammarRichExample("Dễ", "**Mielestäni** suomen kielen opiskelu on tärkeää, **koska** se helpottaa työllistymistä.", "Theo tôi, việc học tiếng Phần Lan rất quan trọng vì nó giúp tìm việc dễ hơn.", "Nêu quan điểm + nguyên nhân 'koska' (có phẩy trước koska)."),
            GrammarRichExample("Dễ", "**Ensinnäkin** julkinen liikenne säästää rahaa. **Lisäksi** se on ympäristöystävällistä.", "Trước hết giao thông công cộng tiết kiệm tiền. Ngoài ra nó còn thân thiện với môi trường.", "KHÔNG đặt dấu phẩy sau 'Ensinnäkin' và 'Lisäksi'."),
            GrammarRichExample("Trung bình", "Etätyö tuo joustavuutta arkeen, mutta **toisaalta** se voi vähentää työyhteisön yhteenkuuluvuutta.", "Làm việc từ xa mang lại sự linh hoạt cho đời sống, nhưng mặt khác nó có thể làm giảm tính gắn kết của tập thể.", "Lập luận 2 chiều với 'toisaalta'."),
            GrammarRichExample("Trung bình", "Asumiskustannukset ovat nousseet. **Tämän vuoksi** yhä useammat harkitsevat muuttoa pienempiin kaupunkeihin.", "Chi phí nhà ở đã tăng lên. Vì lý do này, ngày càng nhiều người cân nhắc chuyển về các thành phố nhỏ hơn.", "'Tämän vuoksi' nối hệ quả tự nhiên."),
            GrammarRichExample("Khó", "Digitaaliset palvelut nopeuttavat asiointia. Kaikilla ikäihmisillä ei **kuitenkin** ole tarvittavia digitaitoja, ja **sen sijaan** he tarvitsisivat henkilökohtaista neuvontaa.", "Các dịch vụ số đẩy nhanh thủ tục. Tuy nhiên không phải người cao tuổi nào cũng có kỹ năng số cần thiết, và thay vào đó họ cần sự tư vấn trực tiếp.", "Đặt 'kuitenkin' ở giữa câu và dùng 'sen sijaan'."),
            GrammarRichExample("Khó", "**Kaiken kaikkiaan** olen sitä mieltä, että hybridityö yhdistää molempien mallien parhaat puolet, ja **yhteenvetona voidaan todeta, että** sitä kannattaa tukea.", "Nhìn chung tôi cho rằng làm việc kết hợp hội tụ ưu điểm của cả hai mô hình, và tóm lại có thể nhận định rằng nên ủng hộ mô hình này.", "Đoạn kết bài chuẩn điểm cao YKI B2.")
        ),
        commonMistakes = listOf(
            GrammarMistakeItem(
                wrongFi = "Ensinnäkin, etätyö säästää paljon aikaa.",
                rightFi = "Ensinnäkin etätyö säästää paljon aikaa.",
                reasonVi = "Tiếng Phần Lan KHÔNG đặt dấu phẩy sau trạng từ liên kết đầu câu (Ensinnäkin, Toiseksi, Lisäksi, Siksi, Esimerkiksi) — đừng bê thói quen dấu phẩy từ tiếng Anh sang!"
            ),
            GrammarMistakeItem(
                wrongFi = "Minä tykkään asua kaupungissa ja siellä on kauppoja ja busseja ja sitten siellä on kivaa.",
                rightFi = "Pidän kaupungissa asumisesta. Ensinnäkin palvelut ja julkinen liikenne ovat lähellä. Lisäksi kaupungissa on paljon harrastusmahdollisuuksia.",
                reasonVi = "Nối hàng loạt câu bằng 'ja... ja... sitten...' khiến bài viết rơi về mức A2. Chia câu rõ ràng với 'Ensinnäkin / Lisäksi / Toisaalta' giúp nâng điểm mạch lạc lên B1–B2 ngay lập tức."
            ),
            GrammarMistakeItem(
                wrongFi = "Tämän vuoksi, suosittelen tätä ratkaisua.",
                rightFi = "Tämän vuoksi suosittelen tätä ratkaisua.",
                reasonVi = "Không có dấu phẩy sau 'Tämän vuoksi' hay 'Tästä syystä' ở đầu câu."
            )
        ),
        comparisons = listOf(
            GrammarComparisonItem(
                otherStructureVi = "toisaalta (mặt khác) vs. sen sijaan (thay vào đó)",
                differenceVi = "'toisaalta' bổ sung mặt trái/khía cạnh khác của CÙNG một vấn đề (ưu điểm ↔ nhược điểm); 'sen sijaan' đưa ra một phương án/sự vật KHÁC thay thế hẳn phương án trước.",
                exampleFi = "Auto on kätevä, mutta toisaalta kallis. / En ostanut autoa, vaan ostin sen sijaan sähköpyörän.",
                exampleVi = "Ô tô tiện, nhưng mặt khác lại đắt. / Tôi không mua ô tô mà thay vào đó mua xe đạp điện."
            )
        ),
        registerComparisonVi = "Các từ nối 'Ensinnäkin, Toiseksi, Lisäksi, Toisaalta, Tämän vuoksi, Yhteenvetona voidaan todeta' là bộ khung chuẩn vàng cho cả YKI Viết lẫn bài nói độc thoại trình bày quan điểm (Mielipidepuheenvuoro). Khi nói đời thường, bạn có thể dùng phiên bản nhẹ hơn như 'Ekaks, sit, lisäks, toisaalta, siks'.",
        registerPairs = listOf(
            "Ensinnäkin haluan sanoa..." to "Ekaks mä haluun sanoo...",
            "Tämän vuoksi en päässyt." to "Sen takia mä en päässy.",
            "Kaiken kaikkiaan se oli hyvä." to "Kaiken kaikkiaan se oli hyvä."
        ),
        memoryTipDetailedVi = "Khung dàn ý 5 bước bất bại cho mọi đề YKI B1–B2: (1) Mielestäni..., (2) Ensinnäkin... (Esimerkiksi...), (3) Lisäksi..., (4) Toisaalta... kuitenkin..., (5) Tämän vuoksi / Kaiken kaikkiaan.... Nhớ: KHÔNG đặt dấu phẩy sau từ nối đầu câu!",
        selfCheckQuestions = listOf(
            GrammarSelfCheckItem(
                promptVi = "Sửa lỗi dấu phẩy và vị trí tự nhiên trong câu: 'Toisaalta, etätyö voi olla yksinäistä.'",
                answerFi = "Toisaalta etätyö voi olla yksinäistä.",
                explanationVi = "Bỏ dấu phẩy sau trạng từ liên kết đầu câu 'Toisaalta'."
            ),
            GrammarSelfCheckItem(
                promptVi = "Chọn từ nối thích hợp nhất ('Tämän vuoksi' hay 'Toisaalta'): 'Liikunta parantaa unta ja mielialaa. ___ suosittelen säännöllistä ulkoilua kaikille.'",
                answerFi = "Tämän vuoksi",
                explanationVi = "Câu sau là kết quả/đề xuất suy ra từ câu trước ('Vì lý do này...')."
            ),
            GrammarSelfCheckItem(
                promptVi = "Điền từ nối còn thiếu mở đầu kết luận: '___ voidaan todeta, että kielen oppiminen on elinikäinen matka.'",
                answerFi = "Yhteenvetona",
                explanationVi = "'Yhteenvetona voidaan todeta, että...' (Tóm lại có thể nhận định rằng...) là mẫu câu kết rất chuẩn cho B2."
            )
        )
    )
)
