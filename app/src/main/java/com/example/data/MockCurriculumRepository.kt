package com.example.data

object MockCurriculumRepository {

    val stateOptions = listOf(
        "All India",
        "बिहार (Bihar)",
        "उत्तर प्रदेश (Uttar Pradesh)",
        "राजस्थान (Rajasthan)",
        "झारखंड (Jharkhand)",
        "महाराष्ट्र (Maharashtra)",
        "मध्य प्रदेश (MP)",
        "दिल्ली (Delhi)"
    )

    val classOptions = listOf(
        "UKG", "LKG",
        "कक्षा 1", "कक्षा 2", "कक्षा 3", "कक्षा 4", "कक्षा 5",
        "कक्षा 6", "कक्षा 7", "कक्षा 8", "कक्षा 9", "कक्षा 10",
        "कक्षा 11", "कक्षा 12"
    )

    val mediumOptions = listOf("हिंदी", "English")

    val homeFilterChips = listOf(
        "सभी क्लासेस (All India)",
        "कक्षा 10",
        "बिहार",
        "उत्तर प्रदेश",
        "UKG-LKG",
        "गणित",
        "विज्ञान",
        "अंग्रेज़ी"
    )

    val featuredLiveClass = LiveClassSession(
        id = "live_phy_light_10",
        title = "प्रकाश का परावर्तन व अपवर्तन",
        classLabel = "कक्षा 10 • विज्ञान (भौतिकी)",
        subjectLabel = "भौतिक विज्ञान (Physics)",
        teacher = "शिक्षक: नीतीश सर",
        viewerCount = "1.2k+ छात्र जुड़े हैं",
        youtubeVideoId = "S52N_iC16f8",
        description = "दर्पण सूत्र, लेंस नियम और महत्वपूर्ण बोर्ड प्रश्नोत्तर — बिल्कुल मुफ़्त लाइव क्लास।",
        stateTag = "All India",
        durationText = "लाइव • 45 मिनट"
    )

    val todaySchedule = listOf(
        ScheduleClassItem(
            id = "sched_ukg_01",
            classLabel = "UKG / LKG",
            title = "अक्षर ज्ञान व कविताएं",
            subtitle = "रिकॉर्डेड • 25 मिनट",
            isLiveUpcoming = false,
            timeText = "उपलब्ध",
            teacher = "प्रिया मैम",
            categoryTags = setOf("सभी क्लासेस (All India)", "UKG-LKG", "हिंदी"),
            youtubeVideoId = "hq3yfQnllfQ",
            noteTitle = "वर्णमाला व कविता वर्कशीट PDF"
        ),
        ScheduleClassItem(
            id = "sched_math_08",
            classLabel = "कक्षा 8",
            title = "गणित: रैखिक समीकरण",
            subtitle = "लाइव शाम 6:00 बजे",
            isLiveUpcoming = true,
            timeText = "शाम 6:00 बजे",
            teacher = "नीतीश सर",
            categoryTags = setOf("सभी क्लासेस (All India)", "गणित", "बिहार", "उत्तर प्रदेश"),
            youtubeVideoId = "l3XzepN03KQ",
            noteTitle = "समीकरण हल करने के शॉर्टकट PDF"
        ),
        ScheduleClassItem(
            id = "sched_chem_12",
            classLabel = "कक्षा 12",
            title = "रसायन विज्ञान: विलयन (Solutions)",
            subtitle = "रिकॉर्डेड • नोट्स उपलब्ध",
            isLiveUpcoming = false,
            timeText = "उपलब्ध",
            teacher = "राकेश सर",
            categoryTags = setOf("सभी क्लासेस (All India)", "विज्ञान", "बिहार", "उत्तर प्रदेश"),
            youtubeVideoId = "FSyAehMdpyI",
            noteTitle = "रसायन विज्ञान अध्याय 1 नोट्स PDF"
        ),
        ScheduleClassItem(
            id = "sched_sci_10",
            classLabel = "कक्षा 10",
            title = "विज्ञान: रासायनिक अभिक्रियाएं",
            subtitle = "रिकॉर्डेड • 38 मिनट",
            isLiveUpcoming = false,
            timeText = "उपलब्ध",
            teacher = "नीतीश सर",
            categoryTags = setOf("सभी क्लासेस (All India)", "कक्षा 10", "विज्ञान", "बिहार"),
            youtubeVideoId = "2S6e11NBwiw",
            noteTitle = "अभिक्रियाएं एवं समीकरण नोट्स PDF"
        ),
        ScheduleClassItem(
            id = "sched_eng_10",
            classLabel = "कक्षा 10",
            title = "अंग्रेज़ी: Tense & Grammar Practice",
            subtitle = "लाइव शाम 7:30 बजे",
            isLiveUpcoming = true,
            timeText = "शाम 7:30 बजे",
            teacher = "अंजलि मैम",
            categoryTags = setOf("सभी क्लासेस (All India)", "कक्षा 10", "अंग्रेज़ी", "उत्तर प्रदेश"),
            youtubeVideoId = "S52N_iC16f8",
            noteTitle = "English Grammar Cheat Sheet PDF"
        )
    )

    val subjectFilterChips = listOf(
        "सभी विषय", "विज्ञान", "गणित", "सामाजिक विज्ञान", "अंग्रेज़ी", "हिंदी"
    )

    val subjects = listOf(
        SubjectItem(
            id = "sub_science",
            nameHi = "विज्ञान",
            nameEn = "Science",
            subtitle = "Physics / Chemistry / Biology • NCERT",
            progressPercent = 64,
            completedLectures = 28,
            totalLectures = 45,
            videosCount = 45,
            notesCount = 42,
            testsCount = 12,
            accentType = "blue",
            filterTag = "विज्ञान",
            chapters = listOf(
                ChapterItem("ch_sci_1", 1, "रासायनिक अभिक्रियाएं एवं समीकरण", "अभिक्रियाओं के प्रकार व संतुलन", "38 मिनट", true, "2S6e11NBwiw", "अध्याय 1: संपूर्ण नोट्स PDF", "note_phy_01"),
                ChapterItem("ch_sci_2", 2, "अम्ल, क्षारक एवं लवण", "pH स्केल और दैनिक जीवन में उपयोग", "42 मिनट", true, "FSyAehMdpyI", "अध्याय 2: सूत्र एवं प्रश्न बैंक PDF", "note_sci_02"),
                ChapterItem("ch_sci_3", 3, "धातु एवं अधातु", "भौतिक व रासायनिक गुणधर्म", "36 मिनट", true, "S52N_iC16f8", "अध्याय 3: महत्वपूर्ण अंतर PDF", "note_sci_03"),
                ChapterItem("ch_sci_4", 4, "प्रकाश का परावर्तन तथा अपवर्तन", "गोलीय दर्पण, लेंस व किरण आरेख", "52 मिनट", false, "S52N_iC16f8", "अध्याय 4: प्रकाश फॉर्मूला शीट PDF", "note_sci_04"),
                ChapterItem("ch_sci_5", 5, "मानव नेत्र तथा रंगबिरंगा संसार", "दृष्टि दोष एवं प्रिज्म वर्ण विक्षेपण", "40 मिनट", false, "2S6e11NBwiw", "अध्याय 5: रिवीजन नोट्स PDF", "note_sci_05")
            )
        ),
        SubjectItem(
            id = "sub_maths",
            nameHi = "गणित",
            nameEn = "Mathematics",
            subtitle = "NCERT व ऑल इंडिया बोर्ड सिलेबस",
            progressPercent = 42,
            completedLectures = 18,
            totalLectures = 40,
            videosCount = 40,
            notesCount = 35,
            testsCount = 15,
            accentType = "orange",
            filterTag = "गणित",
            chapters = listOf(
                ChapterItem("ch_m_1", 1, "वास्तविक संख्याएं (Real Numbers)", "यूक्लिड विभाजन व HCF/LCM", "35 मिनट", true, "l3XzepN03KQ", "अध्याय 1: हल सहित प्रश्न PDF", "note_math_01"),
                ChapterItem("ch_m_2", 2, "बहुपद (Polynomials)", "शून्यक एवं गुणांक संबंध", "40 मिनट", true, "l3XzepN03KQ", "अध्याय 2: अभ्यास शीट PDF", "note_math_02"),
                ChapterItem("ch_m_3", 3, "दो चर वाले रैखिक समीकरण", "प्रतिस्थापन व विलोपन विधि", "48 मिनट", false, "l3XzepN03KQ", "अध्याय 3: सूत्र संग्रह PDF", "note_math_03"),
                ChapterItem("ch_m_4", 4, "द्विघात समीकरण", "गुणनखंड व श्रीधराचार्य सूत्र", "44 मिनट", false, "l3XzepN03KQ", "अध्याय 4: बोर्ड स्पेशल PDF", "note_math_04")
            )
        ),
        SubjectItem(
            id = "sub_sst",
            nameHi = "सामाजिक विज्ञान",
            nameEn = "Social Science",
            subtitle = "History / Geography / Civics / Economics",
            progressPercent = 10,
            completedLectures = 3,
            totalLectures = 32,
            videosCount = 32,
            notesCount = 30,
            testsCount = 8,
            accentType = "green",
            filterTag = "सामाजिक विज्ञान",
            chapters = listOf(
                ChapterItem("ch_sst_1", 1, "यूरोप में राष्ट्रवाद का उदय", "इतिहास • महत्वपूर्ण तिथियां व प्रश्न", "32 मिनट", true, "S52N_iC16f8", "इतिहास अध्याय 1 नोट्स PDF", "note_sst_01"),
                ChapterItem("ch_sst_2", 2, "संसाधन एवं विकास", "भूगोल • मृदा व संसाधन संरक्षण", "29 मिनट", false, "2S6e11NBwiw", "भूगोल मानचित्र अभ्यास PDF", "note_sst_02"),
                ChapterItem("ch_sst_3", 3, "सत्ता की साझेदारी", "नागरिक शास्त्र • लोकतंत्र के आधार", "27 मिनट", false, "FSyAehMdpyI", "नागरिक शास्त्र सार PDF", "note_sst_03")
            )
        ),
        SubjectItem(
            id = "sub_eng",
            nameHi = "अंग्रेज़ी",
            nameEn = "English Grammar & Literature",
            subtitle = "Prose, Poetry, Essay & Spoken Basics",
            progressPercent = 0,
            completedLectures = 0,
            totalLectures = 24,
            videosCount = 24,
            notesCount = 20,
            testsCount = 6,
            accentType = "purple",
            filterTag = "अंग्रेज़ी",
            chapters = listOf(
                ChapterItem("ch_eng_1", 1, "A Letter to God (Prose)", "सारांश एवं महत्वपूर्ण प्रश्नोत्तर", "28 मिनट", false, "hq3yfQnllfQ", "Summary & Q&A PDF", "note_eng_01"),
                ChapterItem("ch_eng_2", 2, "Tenses & Active-Passive Voice", "व्याकरण के आसान नियम", "36 मिनट", false, "hq3yfQnllfQ", "Grammar Rules Chart PDF", "note_eng_02"),
                ChapterItem("ch_eng_3", 3, "Letter & Application Writing", "बोर्ड परीक्षा प्रारूप व उदाहरण", "22 मिनट", false, "hq3yfQnllfQ", "Writing Format Pack PDF", "note_eng_03")
            )
        ),
        SubjectItem(
            id = "sub_hin",
            nameHi = "हिंदी",
            nameEn = "व्याकरण व साहित्य",
            subtitle = "गद्य, पद्य, निबंध एवं पत्र लेखन",
            progressPercent = 0,
            completedLectures = 0,
            totalLectures = 28,
            videosCount = 28,
            notesCount = 26,
            testsCount = 7,
            accentType = "navy",
            filterTag = "हिंदी",
            chapters = listOf(
                ChapterItem("ch_hin_1", 1, "संधि, समास एवं उपसर्ग-प्रत्यय", "हिंदी व्याकरण पूर्ण अभ्यास", "34 मिनट", false, "hq3yfQnllfQ", "व्याकरण सार नोट्स PDF", "note_hin_01"),
                ChapterItem("ch_hin_2", 2, "सूरदास के पद (काव्य खंड)", "भावार्थ एवं परीक्षा प्रश्न", "26 मिनट", false, "hq3yfQnllfQ", "काव्य खंड व्याख्या PDF", "note_hin_02"),
                ChapterItem("ch_hin_3", 3, "निबंध एवं औपचारिक पत्र लेखन", "उच्च अंक प्राप्त करने की ट्रिक्स", "20 मिनट", false, "hq3yfQnllfQ", "मॉडल निबंध संग्रह PDF", "note_hin_03")
            )
        )
    )

    val featuredQuiz = QuizPack(
        id = "quiz_live_light",
        title = "आज का लाइव क्विज़ (Live Daily Quiz)",
        subtitle = "कक्षा 10वीं • विज्ञान: प्रकाश का परावर्तन (Light)",
        subjectTag = "विज्ञान",
        classLabel = "कक्षा 10",
        durationMinutes = 15,
        totalMarks = 150,
        participantsText = "4,200+ छात्रों ने भाग लिया",
        isFeatured = true,
        questions = listOf(
            QuizQuestion(
                id = "q_l_1",
                question = "समतल दर्पण (Plane Mirror) द्वारा बना प्रतिबिंब हमेशा कैसा होता है?",
                options = listOf("वास्तविक और उल्टा", "आभासी और सीधा", "वास्तविक और छोटा", "उल्टा और बड़ा"),
                correctIndex = 1,
                explanation = "समतल दर्पण हमेशा आभासी (Virtual), सीधा (Erect) और वस्तु के बराबर आकार का प्रतिबिंब बनाता है।"
            ),
            QuizQuestion(
                id = "q_l_2",
                question = "प्रकाश के परावर्तन के नियम के अनुसार आपतन कोण (i) किसके बराबर होता है?",
                options = listOf("अपवर्तन कोण", "परावर्तन कोण (r)", "90° के", "विचलन कोण"),
                correctIndex = 1,
                explanation = "परावर्तन के प्रथम नियम के अनुसार आपतन कोण (∠i) सदैव परावर्तन कोण (∠r) के बराबर होता है।"
            ),
            QuizQuestion(
                id = "q_l_3",
                question = "वाहनों में पीछे का दृश्य देखने के लिए किस दर्पण का उपयोग होता है?",
                options = listOf("अवतल दर्पण", "उत्तल दर्पण", "समतल दर्पण", "बेलनाकार दर्पण"),
                correctIndex = 1,
                explanation = "उत्तल दर्पण (Convex Mirror) का दृष्टि क्षेत्र बहुत विस्तृत होता है और यह हमेशा सीधा एवं छोटा प्रतिबिंब बनाता है।"
            ),
            QuizQuestion(
                id = "q_l_4",
                question = "निर्वात (Vacuum) में प्रकाश की चाल कितनी होती है?",
                options = listOf("3 × 10⁶ m/s", "3 × 10⁸ m/s", "2 × 10⁸ m/s", "3 × 10⁵ m/s"),
                correctIndex = 1,
                explanation = "निर्वात में प्रकाश की गति लगभग 3 × 10⁸ मीटर प्रति सेकंड होती है।"
            ),
            QuizQuestion(
                id = "q_l_5",
                question = "लेंस की क्षमता (Power of Lens) का SI मात्रक क्या है?",
                options = listOf("मीटर", "वाट", "डायोप्टर (D)", "न्यूटन"),
                correctIndex = 2,
                explanation = "लेंस की क्षमता का SI मात्रक डायोप्टर (Dioptre, D) होता है, जहाँ P = 1/f (मीटर में)।"
            )
        )
    )

    val subjectQuizzes = listOf(
        QuizPack(
            id = "quiz_math",
            title = "गणित (Maths)",
            subtitle = "समीकरण, बहुपद एवं त्रिकोणमिति",
            subjectTag = "गणित",
            classLabel = "कक्षा 10",
            durationMinutes = 10,
            totalMarks = 50,
            participantsText = "2,850+ छात्र",
            questions = listOf(
                QuizQuestion("qm1", "यदि 2x + 5 = 15 हो, तो x का मान क्या होगा?", listOf("4", "5", "6", "10"), 1, "2x = 15 - 5 = 10, इसलिए x = 10 / 2 = 5।"),
                QuizQuestion("qm2", "sin 30° का मान क्या होता है?", listOf("1", "1/2", "√3/2", "0"), 1, "त्रिकोणमिति सारणी के अनुसार sin 30° = 1/2 होता है।"),
                QuizQuestion("qm3", "वृत्त की परिधि का सूत्र क्या है?", listOf("πr²", "2πr", "πd²", "4πr"), 1, "त्रिज्या r वाले वृत्त की परिधि 2πr होती है।")
            )
        ),
        QuizPack(
            id = "quiz_sci",
            title = "विज्ञान (Science)",
            subtitle = "अम्ल-क्षार, भौतिकी व जीव विज्ञान",
            subjectTag = "विज्ञान",
            classLabel = "कक्षा 10",
            durationMinutes = 10,
            totalMarks = 50,
            participantsText = "3,410+ छात्र",
            questions = listOf(
                QuizQuestion("qs1", "शुद्ध जल (Pure Water) का pH मान कितना होता है?", listOf("5", "7", "9", "14"), 1, "शुद्ध जल उदासीन होता है, इसलिए इसका pH मान 7 है।"),
                QuizQuestion("qs2", "विद्युत धारा का SI मात्रक क्या है?", listOf("वोल्ट", "ओम", "एम्पियर", "जूल"), 2, "विद्युत धारा (Electric Current) का SI मात्रक एम्पियर (A) है।"),
                QuizQuestion("qs3", "कोशिका का पावर हाउस किसे कहते हैं?", listOf("केंद्रक", "माइटोकॉन्ड्रिया", "राइबोसोम", "लाइसोसोम"), 1, "माइटोकॉन्ड्रिया ATP के रूप में ऊर्जा उत्पन्न करता है।")
            )
        ),
        QuizPack(
            id = "quiz_eng",
            title = "अंग्रेज़ी (English)",
            subtitle = "Grammar, Tense & Vocabulary",
            subjectTag = "अंग्रेज़ी",
            classLabel = "कक्षा 10",
            durationMinutes = 8,
            totalMarks = 40,
            participantsText = "1,980+ छात्र",
            questions = listOf(
                QuizQuestion("qe1", "Choose the correct verb: 'She ___ to school every day.'", listOf("go", "goes", "going", "gone"), 1, "Simple Present tense में singular subject 'She' के साथ 'goes' लगता है।"),
                QuizQuestion("qe2", "What is the antonym (विलोम) of 'Brave'?", listOf("Strong", "Coward", "Bold", "Kind"), 1, "'Brave' (बहादुर) का विलोम शब्द 'Coward' (कायर) होता है।"),
                QuizQuestion("qe3", "Fill in the blank: 'He is ___ honest boy.'", listOf("a", "an", "the", "no article"), 1, "'honest' का उच्चारण स्वर ध्वनि (ऑनेस्ट) से होता है, इसलिए 'an' लगेगा।")
            )
        ),
        QuizPack(
            id = "quiz_sst",
            title = "सामाजिक विज्ञान",
            subtitle = "इतिहास, भूगोल व नागरिक शास्त्र",
            subjectTag = "सामाजिक विज्ञान",
            classLabel = "कक्षा 10",
            durationMinutes = 8,
            totalMarks = 40,
            participantsText = "1,760+ छात्र",
            questions = listOf(
                QuizQuestion("qss1", "भारत का संविधान कब लागू हुआ था?", listOf("15 अगस्त 1947", "26 जनवरी 1950", "2 अक्टूबर 1948", "26 नवंबर 1949"), 1, "भारतीय संविधान 26 जनवरी 1950 को पूरे देश में लागू हुआ।"),
                QuizQuestion("qss2", "क्षेत्रफल की दृष्टि से भारत का सबसे बड़ा राज्य कौन सा है?", listOf("उत्तर प्रदेश", "मध्य प्रदेश", "राजस्थान", "महाराष्ट्र"), 2, "राजस्थान क्षेत्रफल के अनुसार भारत का सबसे बड़ा राज्य है।"),
                QuizQuestion("qss3", "भारत में पंचायती राज व्यवस्था कितने स्तरों की है?", listOf("दो स्तरीय", "तीन स्तरीय", "चार स्तरीय", "एक स्तरीय"), 1, "बलवंत राय मेहता समिति के अनुसार भारत में त्रि-स्तरीय पंचायती राज व्यवस्था है।")
            )
        )
    )

    val baseLeaderboard = listOf(
        LeaderboardEntry(1, "अमन कुमार", "Bihar", 150, 150),
        LeaderboardEntry(2, "प्रिया शर्मा", "UP", 148, 150),
        LeaderboardEntry(3, "रोहित यादव", "Rajasthan", 145, 150)
    )

    val notices = listOf(
        NoticeItem(
            id = "notice_marathon_2027",
            category = NoticeCategory.EXAM,
            badgeText = "महत्वपूर्ण घोषणा",
            badgeColorType = "red",
            title = "बोर्ड परीक्षा 2027 की तैयारी: स्पेशल लाइव मैराथन क्लास कल सुबह 9:00 बजे से!",
            description = "कक्षा 10वीं व 12वीं के विज्ञान व गणित का पूरा सिलेबस एक ही क्लास में — महत्वपूर्ण ऑब्जेक्टिव और सब्जेक्टिव प्रश्नों सहित।",
            metaTag = "Live Marathon • Free For All",
            dateText = "आज • 8:00 AM",
            actionType = "reminder",
            actionLabel = "रिमाइंडर सेट करें (Set Reminder)"
        ),
        NoticeItem(
            id = "notice_timetable_ukg5",
            category = NoticeCategory.TIMETABLE,
            badgeText = "नया टाइम-टेबल",
            badgeColorType = "blue",
            title = "UKG से कक्षा 5वीं तक की क्लासेस का नया समय",
            description = "सुबह 8:30 बजे से हिंदी व गणित की मजेदार कक्षाएं और शाम 4:00 बजे से अंग्रेज़ी कविता व कहानी सत्र।",
            metaTag = "साप्ताहिक समय-सारणी • PDF",
            dateText = "कल • 5:30 PM",
            actionType = "download",
            actionLabel = "टाइम-टेबल PDF डाउनलोड करें"
        ),
        NoticeItem(
            id = "notice_scholarship_test",
            category = NoticeCategory.EXAM,
            badgeText = "छात्रवृत्ति टेस्ट",
            badgeColorType = "amber",
            title = "रविवार को होने वाले मेगा क्विज़ टेस्ट के लिए रजिस्टर करें",
            description = "ऑल इंडिया रैंक 1 से 10 तक के छात्रों को डिजिटल प्रमाण-पत्र और विशेष स्टडी किट। भाग लेना 100% मुफ़्त है।",
            metaTag = "Mega Quiz • रविवार 11:00 AM",
            dateText = "2 दिन पहले",
            actionType = "register",
            actionLabel = "रजिस्टर करें (Register)"
        ),
        NoticeItem(
            id = "notice_formula_sheet",
            category = NoticeCategory.MATERIAL,
            badgeText = "नया स्टडी मटेरियल",
            badgeColorType = "green",
            title = "कक्षा 10वीं विज्ञान: संपूर्ण फॉर्मूला शीट PDF उपलब्ध",
            description = "भौतिकी के सभी दर्पण, लेंस, विद्युत सूत्र और रसायन के मुख्य समीकरण एक ही साफ़ PDF में।",
            metaTag = "PDF • 2.4 MB • हिंदी माध्यम",
            dateText = "3 दिन पहले",
            actionType = "open_notes",
            actionLabel = "नोट्स देखें व डाउनलोड करें"
        ),
        NoticeItem(
            id = "notice_holiday_update",
            category = NoticeCategory.HOLIDAY,
            badgeText = "अवकाश सूचना",
            badgeColorType = "amber",
            title = "गणतंत्र दिवस के अवसर पर रिकॉर्डेड क्लासेस व क्विज़ खुले रहेंगे",
            description = "26 जनवरी को लाइव क्लास के स्थान पर देशभक्ति गीत एवं सामान्य ज्ञान विशेष क्विज़ आयोजित किया जाएगा।",
            metaTag = "सामान्य सूचना",
            dateText = "4 दिन पहले",
            actionType = "reminder",
            actionLabel = "रिमाइंडर सेट करें"
        )
    )

    val initialDoubts = listOf(
        DoubtMessage(
            id = "d_1",
            subject = "विज्ञान (भौतिकी)",
            question = "अवतल और उत्तल दर्पण की फोकस दूरी के चिह्न क्या होते हैं?",
            reply = "नीतीश सर: चिह्न परिपाटी के अनुसार अवतल दर्पण की फोकस दूरी ऋणात्मक (-) और उत्तल दर्पण की धनात्मक (+) होती है।",
            timeText = "12 मिनट पहले"
        ),
        DoubtMessage(
            id = "d_2",
            subject = "गणित",
            question = "द्विघात समीकरण का विविक्तकर (Discriminant) सूत्र बताएं।",
            reply = "नीतीश सर: D = b² - 4ac होता है। यदि D > 0 हो तो दो वास्तविक एवं भिन्न मूल होते हैं।",
            timeText = "1 घंटा पहले"
        )
    )

    val allNotesLibrary = listOf(
        Triple("note_phy_01", "कक्षा 10 विज्ञान: प्रकाश का परावर्तन व अपवर्तन", "PDF • 2.4 MB • संपूर्ण फॉर्मूला शीट"),
        Triple("note_math_01", "कक्षा 10 गणित: वास्तविक संख्याएं व सूत्र संग्रह", "PDF • 1.8 MB • NCERT हल सहित"),
        Triple("note_sci_02", "कक्षा 10 विज्ञान: अम्ल, क्षारक एवं लवण नोट्स", "PDF • 2.1 MB • हिंदी माध्यम"),
        Triple("note_sst_01", "कक्षा 10 इतिहास: यूरोप में राष्ट्रवाद का उदय", "PDF • 1.5 MB • प्रश्न बैंक"),
        Triple("note_eng_01", "कक्षा 10 अंग्रेज़ी: Grammar & Tense Cheat Sheet", "PDF • 1.2 MB • आसान नियम"),
        Triple("note_hin_01", "कक्षा 10 हिंदी: संधि, समास एवं निबंध संग्रह", "PDF • 1.9 MB • बोर्ड स्पेशल")
    )

    val weeklyTimetable = listOf(
        Triple("सुबह 8:30 AM", "UKG - कक्षा 5", "अक्षर ज्ञान, पहाड़े व कविताएं (प्रिया मैम)"),
        Triple("सुबह 10:00 AM", "कक्षा 6 - कक्षा 8", "विज्ञान व सामान्य गणित (राकेश सर)"),
        Triple("दोपहर 4:00 PM", "कक्षा 9 - कक्षा 10", "भौतिक विज्ञान लाइव क्लास (नीतीश सर)"),
        Triple("शाम 6:00 PM", "कक्षा 8", "गणित: रैखिक समीकरण (नीतीश सर)"),
        Triple("शाम 7:30 PM", "कक्षा 10 - कक्षा 12", "अंग्रेज़ी व्याकरण व स्पोकन (अंजलि मैम)"),
        Triple("रात 8:30 PM", "ऑल इंडिया", "डेली लाइव प्रैक्टिस क्विज़ व लीडरबोर्ड")
    )
}
