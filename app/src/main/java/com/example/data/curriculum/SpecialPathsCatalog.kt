package com.example.data.curriculum

import com.example.data.model.Exercise
import com.example.data.model.LessonInfo
import com.example.data.model.ModuleInfo
import com.example.data.model.VocabItem

/**
 * Priority AR.6.0.6 learning paths crafted specifically for Robin:
 * - Module 16: Petrol / Gas Station English (Topics A–S)
 * - Module 17: Shop & Customer Service English (16 core retail topics)
 */
object SpecialPathsCatalog {

    val modules: List<ModuleInfo> = listOf(
        // Module 16: Petrol / Gas Station English (PRIORITY!)
        ModuleInfo(
            id = 16,
            titleEn = "Petrol & Gas Station English",
            titleBn = "পেট্রল পাম্প ও গ্যাস স্টেশন ইংরেজি",
            descriptionBn = "কাস্টমার অভ্যর্থনা, পেট্রল/ডিজেল, বিল, কার্ড পেমেন্ট, সমস্যা সমাধান ও নিরাপত্তা।",
            levelTag = "Priority Work",
            skillArea = "Speaking",
            lessons = listOf(
                LessonInfo(
                    id = "m16_l1",
                    moduleId = 16,
                    titleEn = "Greeting, Fuel & Amount (A–D)",
                    titleBn = "অভ্যর্থনা, পেট্রল/ডিজেল ও পরিমাণ",
                    durationMin = 8,
                    xpReward = 45,
                    tipBn = "কাস্টমার এলে হাসিমুখে বলো: 'Welcome! Petrol or diesel?' এবং সবসময় ইঞ্জিন বন্ধ করতে বলো।",
                    teachingCards = listOf(
                        VocabItem("ps1", "petrol", "পেট্রল", "পেট্রল", "Fill it with petrol, please.", "দয়া করে পেট্রল দিন।", "Petrol station"),
                        VocabItem("ps2", "diesel", "ডিজেল", "ডিজেল", "Petrol or diesel, sir?", "পেট্রল নাকি ডিজেল, স্যার?", "Petrol station"),
                        VocabItem("ps3", "gasoline", "গ্যাসোলিন", "গ্যাসোলিন", "Regular gasoline, please.", "সাধারণ গ্যাসোলিন দিন।", "Petrol station"),
                        VocabItem("ps4", "full tank", "ফুল ট্যাংক", "ফুল ট্যাংক", "Would you like a full tank?", "আপনি কি ফুল ট্যাংক নেবেন?", "Petrol station"),
                        VocabItem("ps5", "nozzle", "নজল / তেলের মুখ", "নজল", "Hold the nozzle carefully.", "নজলটি সাবধানে ধরুন।", "Petrol station"),
                        VocabItem("ps6", "litre", "লিটার", "লিটার", "Please give twenty litres.", "দয়া করে বিশ লিটার দিন।", "Petrol station")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m16_l1_e1",
                            instructionBn = "কাস্টমারকে কী বলবে? (অভ্যর্থনা ও জ্বালানি)",
                            promptText = "Good evening! Petrol or diesel?",
                            speakText = "Good evening! Petrol or diesel?",
                            options = listOf(
                                "শুভ সন্ধ্যা! পেট্রল নাকি ডিজেল?",
                                "দোকান বন্ধ আছে",
                                "রসিদ নেই",
                                "কাল আসুন"
                            ),
                            correctIndex = 0,
                            explanationBn = "পাম্পে কাস্টমারকে শুরুতে এভাবে ভদ্রভাবে জিজ্ঞাসা করা হয়।",
                            skillTag = "Conversation"
                        ),
                        Exercise.ListenAndChoose(
                            id = "m16_l1_e2",
                            instructionBn = "কাস্টমার কী চাইছেন? শোনো এবং বেছে নাও:",
                            audioText = "Please fill it for twenty dollars",
                            options = listOf(
                                "বিশ ডলারের তেল দিন",
                                "দশ লিটার পানি দিন",
                                "টায়ারে হাওয়া দিন",
                                "গাড়ি ধুয়ে দিন"
                            ),
                            correctIndex = 0,
                            explanationBn = "'twenty dollars' = বিশ ডলারের জ্বালানি।",
                            skillTag = "Listening"
                        ),
                        Exercise.ArrangeWords(
                            id = "m16_l1_e3",
                            instructionBn = "শব্দগুলো সাজিয়ে পাম্পের প্রশ্ন বানাও:",
                            promptBn = "আপনি কত টাকার দিতে চান?",
                            wordBank = listOf("How", "much", "would", "you", "like?"),
                            correctSentence = "How much would you like?",
                            explanationBn = "কত টাকার বা কত লিটার তেল লাগবে তা জানতে 'How much would you like?' সবচেয়ে ভদ্র বাক্য।",
                            skillTag = "Dialogue"
                        ),
                        Exercise.SpeakPhrase(
                            id = "m16_l1_e4",
                            instructionBn = "পাম্প কর্মী হিসেবে স্পষ্টভাবে বলো:",
                            phraseEn = "Fill it with petrol, please.",
                            phraseBn = "দয়া করে পেট্রল দিন।",
                            pronunciationBn = "ফিল ইট উইথ পেট্রল, প্লিজ",
                            explanationBn = "ইঞ্জিন বন্ধ রেখে নিরাপদে জ্বালানি ভরতে বলো।",
                            skillTag = "Pronunciation"
                        )
                    )
                ),
                LessonInfo(
                    id = "m16_l2",
                    moduleId = 16,
                    titleEn = "Price, Filling & Payment (E–J)",
                    titleBn = "দাম, তেল ভরা, নগদ/কার্ড ও রসিদ",
                    durationMin = 8,
                    xpReward = 45,
                    tipBn = "তেল ভরা শেষে বলো: 'Cash or card?' এবং পেমেন্টের পর সবসময় জিজ্ঞাসা করো: 'Would you like a receipt?'",
                    teachingCards = listOf(
                        VocabItem("ps7", "receipt", "রসিদ", "রিসিট", "Would you like a receipt?", "আপনি কি রসিদ চান?", "Petrol station"),
                        VocabItem("ps8", "cash", "নগদ টাকা", "ক্যাশ", "Cash or card?", "নগদ নাকি কার্ড?", "Petrol station"),
                        VocabItem("ps9", "card", "কার্ড", "কার্ড", "Please tap your card.", "দয়া করে কার্ড ট্যাপ করুন।", "Petrol station"),
                        VocabItem("ps10", "change", "ভাংতি টাকা", "চেঞ্জ", "Here is your change.", "এই নিন আপনার ভাংতি টাকা।", "Petrol station"),
                        VocabItem("ps11", "price", "দাম", "প্রাইস", "Fuel price is on the screen.", "তেলের দাম স্ক্রিনে লেখা আছে।", "Petrol station")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m16_l2_e1",
                            instructionBn = "পেমেন্ট জানতে সঠিক ইংরেজি বাক্য:",
                            promptText = "নগদ নাকি কার্ড?",
                            speakText = "Cash or card?",
                            options = listOf("Cash or card?", "Open or close?", "Petrol or water?", "Left or right?"),
                            correctIndex = 0,
                            explanationBn = "পেমেন্টের সময় সংক্ষেপে 'Cash or card?' জিজ্ঞাসা করবে।",
                            skillTag = "Conversation"
                        ),
                        Exercise.FillBlank(
                            id = "m16_l2_e2",
                            instructionBn = "রসিদ দেওয়ার বাক্যটি পূরণ করো:",
                            sentenceWithBlank = "Would you like a ___?",
                            sentenceBn = "আপনি কি একটি রসিদ চান?",
                            options = listOf("receipt", "helmet", "tire", "spill"),
                            correctOption = "receipt",
                            explanationBn = "Receipt (রিসিট) অর্থ রসিদ — 'p' উচ্চারণ হয় না!",
                            skillTag = "Dialogue"
                        ),
                        Exercise.ReadAndAnswer(
                            id = "m16_l2_e3",
                            instructionBn = "কথোপকথনটি পড়ে উত্তর দাও:",
                            passageEn = "Worker: Your total bill is 50 riyals. Cash or card?\nCustomer: Cash. Here is 100 riyals.\nWorker: Thank you! Here is 50 riyals change and your receipt.",
                            passageBn = "কর্মী: মোট বিল ৫০ রিয়াল। নগদ নাকি কার্ড? কাস্টমার: নগদ, ১০০ দিলাম। কর্মী: ধন্যবাদ, ৫০ রিয়াল ভাংতি ও রসিদ।",
                            questionBn = "কর্মী কত রিয়াল ভাংতি ফেরত দিলেন?",
                            options = listOf("50 riyals", "100 riyals", "20 riyals", "10 riyals"),
                            correctIndex = 0,
                            explanationBn = "১০০ থেকে ৫০ বাদ দিলে ৫০ রিয়াল ভাংতি হয়।",
                            skillTag = "Reading"
                        )
                    )
                ),
                LessonInfo(
                    id = "m16_l3",
                    moduleId = 16,
                    titleEn = "Problems, Waiting & Complaints (K–N)",
                    titleBn = "অপেক্ষা, পেমেন্ট/পাম্প সমস্যা ও অভিযোগ",
                    durationMin = 8,
                    xpReward = 45,
                    tipBn = "কাস্টমার রাগ করলে শান্ত থাকো। বলো: 'Sorry sir, one moment please. I will call my manager.'",
                    teachingCards = listOf(
                        VocabItem("ps12", "declined", "কার্ড বাতিল", "ডিক্লাইনড", "Sorry, your card was declined.", "দুঃখিত, আপনার কার্ড বাতিল হয়েছে।", "Petrol station"),
                        VocabItem("ps13", "out of order", "নষ্ট / বন্ধ", "আউট অব অর্ডার", "Pump three is out of order.", "তিন নম্বর পাম্প নষ্ট।", "Petrol station"),
                        VocabItem("ps14", "complaint", "অভিযোগ", "কমপ্লেইন্ট", "I understand your complaint.", "আমি আপনার অভিযোগ বুঝতে পারছি।", "Customer service"),
                        VocabItem("ps15", "wait", "অপেক্ষা করা", "ওয়েট", "Please wait one moment.", "দয়া করে এক মুহূর্ত অপেক্ষা করুন।", "Customer service")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m16_l3_e1",
                            instructionBn = "পাম্প নষ্ট হলে কাস্টমারকে কী বলবে?",
                            promptText = "Sorry, this pump is out of order.",
                            speakText = "Sorry, this pump is out of order.",
                            options = listOf(
                                "দুঃখিত, এই পাম্পটি নষ্ট আছে।",
                                "এখানে পেট্রল ফ্রি।",
                                "ট্যাংক পূর্ণ হয়েছে।",
                                "কার্ড মেশিন ভালো আছে।"
                            ),
                            correctIndex = 0,
                            explanationBn = "'Out of order' মানে মেশিন বা পাম্প নষ্ট/কাজ করছে না।",
                            skillTag = "Conversation"
                        ),
                        Exercise.FixGrammar(
                            id = "m16_l3_e2",
                            instructionBn = "ভদ্রভাবে অপেক্ষা করতে বলার সঠিক বাক্য:",
                            wrongSentence = "Wait now no talk.",
                            options = listOf(
                                "Please wait one moment.",
                                "Wait fast here.",
                                "Stop wait you.",
                                "You wait me."
                            ),
                            correctIndex = 0,
                            explanationBn = "'Please wait one moment.' শুনতে অনেক ভদ্র ও পেশাদার।",
                            skillTag = "Grammar"
                        )
                    )
                ),
                LessonInfo(
                    id = "m16_l4",
                    moduleId = 16,
                    titleEn = "Safety, Manager & Emergency (O–S)",
                    titleBn = "নিরাপত্তা, তেল ছড়ানো, ম্যানেজার ও জরুরি অবস্থা",
                    durationMin = 8,
                    xpReward = 50,
                    tipBn = "পেট্রল পাম্পে আগুন ও ধূমপান কঠোরভাবে নিষিদ্ধ! তেল ছড়ালে সাথে সাথে ম্যানেজারকে জানাও ও বালি ব্যবহার করো।",
                    teachingCards = listOf(
                        VocabItem("ps16", "spill", "ছড়িয়ে পড়া তেল", "স্পিল", "There is a fuel spill!", "তেল ছড়িয়ে পড়েছে!", "Safety"),
                        VocabItem("ps17", "emergency", "জরুরি অবস্থা", "ইমার্জেন্সি", "Press the emergency stop.", "জরুরি বন্ধ বাটন চাপুন।", "Safety"),
                        VocabItem("ps18", "attendant", "পাম্প কর্মী", "অ্যাটেনডেন্ট", "Ask the attendant for help.", "কর্মীর সাহায্য নিন।", "Petrol station"),
                        VocabItem("ps19", "safety", "নিরাপত্তা", "সেফটি", "Safety comes first.", "নিরাপত্তা সবার আগে।", "Safety"),
                        VocabItem("ps20", "station", "স্টেশন", "স্টেশন", "Keep the station safe.", "স্টেশন নিরাপদ রাখুন।", "Petrol station")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m16_l4_e1",
                            instructionBn = "কাস্টমার সিগারেট জ্বালালে কী বলবে?",
                            promptText = "Sir, no smoking here please. It is dangerous.",
                            speakText = "Sir, no smoking here please. It is dangerous.",
                            options = listOf(
                                "স্যার, এখানে ধূমপান করবেন না। এটি বিপজ্জনক।",
                                "স্যার, ফুল ট্যাংক দেব?",
                                "স্যার, গাড়ি ধুয়ে দেব?",
                                "স্যার, রসিদ লাগবে?"
                            ),
                            correctIndex = 0,
                            explanationBn = "নিরাপত্তার কথা ভদ্রভাবে কিন্তু দৃঢ়ভাবে বলতে হবে।",
                            skillTag = "Safety"
                        ),
                        Exercise.ArrangeWords(
                            id = "m16_l4_e2",
                            instructionBn = "ম্যানেজারকে জরুরি খবর দিতে বাক্য সাজাও:",
                            promptBn = "দুই নম্বর পাম্পে তেল ছড়িয়ে পড়েছে।",
                            wordBank = listOf("There", "is", "a", "fuel", "spill", "here."),
                            correctSentence = "There is a fuel spill here.",
                            explanationBn = "তেল ছড়ানো বোঝাতে 'fuel spill' শব্দটি জরুরি।",
                            skillTag = "Safety"
                        )
                    )
                )
            )
        ),

        // Module 17: Shop & Customer Service English
        ModuleInfo(
            id = 17,
            titleEn = "Shop & Customer Service",
            titleBn = "শপ ও কাস্টমার সার্ভিস ইংরেজি",
            descriptionBn = "ক্রেতা অভ্যর্থনা, দাম, ছাড়, দরদাম, স্টক, অভিযোগ ও দোকান খোলা-বন্ধ।",
            levelTag = "Priority Work",
            skillArea = "Speaking",
            lessons = listOf(
                LessonInfo(
                    id = "m17_l1",
                    moduleId = 17,
                    titleEn = "Greeting & Customer Needs",
                    titleBn = "ক্রেতা অভ্যর্থনা ও প্রয়োজন জানা",
                    durationMin = 7,
                    xpReward = 40,
                    tipBn = "ক্রেতা দোকানে ঢুকলেই বলো: 'Welcome! How can I help you today?'",
                    teachingCards = listOf(
                        VocabItem("sh1", "customer", "ক্রেতা", "কাস্টমার", "Welcome, customer!", "স্বাগতম, ক্রেতা!", "Retail shop"),
                        VocabItem("sh2", "product", "পণ্য", "প্রোডাক্ট", "This product is new.", "এই পণ্যটি নতুন।", "Retail shop"),
                        VocabItem("sh3", "aisle", "দোকানের গলি", "আইল", "Milk is in aisle two.", "দুধ দুই নম্বর গলিতে।", "Retail shop"),
                        VocabItem("sh4", "size", "সাইজ / আকার", "সাইজ", "What size do you need?", "কোন সাইজ লাগবে?", "Retail shop")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m17_l1_e1",
                            instructionBn = "দোকানে ক্রেতা ঢুকলে কী বলবে?",
                            promptText = "Welcome! How can I help you?",
                            speakText = "Welcome! How can I help you?",
                            options = listOf(
                                "স্বাগতম! কীভাবে সাহায্য করতে পারি?",
                                "দোকান বন্ধ।",
                                "বাইরে যান।",
                                "দাম জানি না।"
                            ),
                            correctIndex = 0,
                            explanationBn = "হাসিমুখে সাহায্য চাওয়াই ভালো সেলসের প্রথম নিয়ম।",
                            skillTag = "Customer service"
                        )
                    )
                ),
                LessonInfo(
                    id = "m17_l2",
                    moduleId = 17,
                    titleEn = "Prices, Discounts & Bargaining",
                    titleBn = "দাম, ছাড় ও দরদাম",
                    durationMin = 7,
                    xpReward = 40,
                    tipBn = "নির্ধারিত দাম বোঝাতে বলো: 'Sorry sir, it is a fixed price.'",
                    teachingCards = listOf(
                        VocabItem("sh5", "discount", "ছাড়", "ডিসকাউন্ট", "Ten percent discount today.", "আজ দশ শতাংশ ছাড়।", "Retail shop"),
                        VocabItem("sh6", "fixed price", "নির্ধারিত দাম", "ফিক্সড প্রাইস", "Sorry, it is fixed price.", "দুঃখিত, এক দাম।", "Retail shop"),
                        VocabItem("sh7", "offer", "অফার", "অফার", "Special offer on oil.", "তেলে বিশেষ অফার।", "Retail shop"),
                        VocabItem("sh8", "cheap", "সস্তা", "চিপ", "This bag is cheap.", "এই ব্যাগটি সস্তা।", "Retail shop")
                    ),
                    exercises = listOf(
                        Exercise.FillBlank(
                            id = "m17_l2_e1",
                            instructionBn = "ছাড়ের বাক্যটি পূরণ করো:",
                            sentenceWithBlank = "There is a 10% ___ today.",
                            sentenceBn = "আজ ১০% ছাড় আছে।",
                            options = listOf("discount", "complaint", "receipt", "spill"),
                            correctOption = "discount",
                            explanationBn = "Discount (ডিসকাউন্ট) অর্থ ছাড়।",
                            skillTag = "Shopping"
                        )
                    )
                ),
                LessonInfo(
                    id = "m17_l3",
                    moduleId = 17,
                    titleEn = "Payments, Change & Receipts",
                    titleBn = "নগদ, কার্ড, ভাংতি ও রসিদ",
                    durationMin = 7,
                    xpReward = 40,
                    tipBn = "টাকা গুনে দুবার দেখে দাও এবং সবসময় বলো: 'Thank you for shopping with us!'",
                    teachingCards = listOf(
                        VocabItem("sh9", "cashier", "ক্যাশিয়ার", "ক্যাশিয়ার", "Pay the cashier.", "ক্যাশিয়ারকে পেমেন্ট করুন।", "Retail shop"),
                        VocabItem("sh10", "barcode", "বারকোড", "বারকোড", "Scan the barcode.", "বারকোড স্ক্যান করুন।", "Retail shop"),
                        VocabItem("sh11", "refund", "টাকা ফেরত", "রিফান্ড", "Need receipt for refund.", "টাকা ফেরতের জন্য রসিদ লাগে।", "Retail shop"),
                        VocabItem("sh12", "exchange", "বদলানো", "এক্সচেঞ্জ", "Exchange within 7 days.", "৭ দিনে বদলাতে পারবেন।", "Retail shop")
                    ),
                    exercises = listOf(
                        Exercise.ArrangeWords(
                            id = "m17_l3_e1",
                            instructionBn = "ভাংতি দেওয়ার বাক্যটি সাজাও:",
                            promptBn = "এই নিন আপনার ভাংতি টাকা।",
                            wordBank = listOf("Here", "is", "your", "change."),
                            correctSentence = "Here is your change.",
                            explanationBn = "'Here is your change.' খুব দরকারি ক্যাশিয়ার বাক্য।",
                            skillTag = "Conversation"
                        )
                    )
                ),
                LessonInfo(
                    id = "m17_l4",
                    moduleId = 17,
                    titleEn = "Stock, Opening/Closing & Manager",
                    titleBn = "স্টক, খোলা-বন্ধ, অভিযোগ ও ম্যানেজার",
                    durationMin = 8,
                    xpReward = 45,
                    tipBn = "কোনো পণ্য না থাকলে বলো: 'Sorry, it is out of stock. It will come tomorrow.'",
                    teachingCards = listOf(
                        VocabItem("sh13", "out of stock", "স্টক শেষ", "আউট অব স্টক", "This item is out of stock.", "এই পণ্যের স্টক শেষ।", "Retail shop"),
                        VocabItem("sh14", "restock", "নতুন স্টক ভরা", "রিস্টক", "Restock the shelf.", "তাকটি আবার ভরো।", "Retail shop"),
                        VocabItem("sh15", "open", "খোলা", "ওপেন", "We open at nine AM.", "আমরা সকাল ৯টায় খুলি।", "Retail shop"),
                        VocabItem("sh16", "closed", "বন্ধ", "ক্লোজড", "Sorry, we are closed.", "দুঃখিত, আমরা বন্ধ।", "Retail shop")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m17_l4_e1",
                            instructionBn = "পণ্য শেষ হয়ে গেলে কী বলবে?",
                            promptText = "Sorry, it is out of stock.",
                            speakText = "Sorry, it is out of stock.",
                            options = listOf(
                                "দুঃখিত, এটির স্টক শেষ।",
                                "এটি খুব সস্তা।",
                                "কার্ডে পেমেন্ট করুন।",
                                "দোকান খোলা আছে।"
                            ),
                            correctIndex = 0,
                            explanationBn = "'Out of stock' অর্থ দোকানে মালটি এখন শেষ।",
                            skillTag = "Retail shop"
                        )
                    )
                )
            )
        )
    )
}
