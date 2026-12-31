package com.example.data.curriculum

import com.example.data.model.Exercise
import com.example.data.model.LessonInfo
import com.example.data.model.ModuleInfo
import com.example.data.model.VocabItem

object CourseCatalogA {

    val modules: List<ModuleInfo> = listOf(
        // Module 1: English alphabet and letters
        ModuleInfo(
            id = 1,
            titleEn = "English Alphabet & Letters",
            titleBn = "ইংরেজি বর্ণমালা ও অক্ষর",
            descriptionBn = "একদম শূন্য থেকে A–Z অক্ষর, উচ্চারণ এবং Vowel চেনার সহজ নিয়ম।",
            levelTag = "Zero Start",
            skillArea = "Reading",
            lessons = listOf(
                LessonInfo(
                    id = "m1_l1",
                    moduleId = 1,
                    titleEn = "Vowels: A, E, I, O, U",
                    titleBn = "স্বরবর্ণ: A, E, I, O, U",
                    durationMin = 4,
                    xpReward = 20,
                    tipBn = "ইংরেজিতে মোট ২৬টি অক্ষর আছে। এর মধ্যে A, E, I, O, U হলো স্বরবর্ণ (Vowel)—এগুলো ছাড়া প্রায় কোনো শব্দ হয় না!",
                    teachingCards = listOf(
                        VocabItem("m1v1", "Apple (A)", "আপেল", "অ্যাপল", "A is for Apple.", "A দিয়ে আপেল।", "Alphabet"),
                        VocabItem("m1v2", "Egg (E)", "ডিম", "এগ", "E is for Egg.", "E দিয়ে ডিম।", "Alphabet"),
                        VocabItem("m1v3", "India (I)", "ভারত", "ইন্ডিয়া", "I is for India.", "I দিয়ে ইন্ডিয়া।", "Alphabet"),
                        VocabItem("m1v4", "Open (O)", "খোলা", "ওপেন", "Open the door.", "দরজাটি খোলো।", "Alphabet"),
                        VocabItem("m1v5", "Umbrella (U)", "ছাতা", "আম্ব্রেলা", "I need an umbrella.", "আমার একটি ছাতা দরকার।", "Alphabet")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m1_l1_e1",
                            instructionBn = "সঠিক Vowel অক্ষরটি বেছে নাও:",
                            promptText = "Apple শব্দের প্রথম অক্ষর কোনটি?",
                            speakText = "Apple",
                            options = listOf("A", "E", "O", "U"),
                            correctIndex = 0,
                            explanationBn = "Apple (অ্যাপল) শুরু হয় 'A' দিয়ে।",
                            skillTag = "Reading"
                        ),
                        Exercise.MatchPairs(
                            id = "m1_l1_e2",
                            instructionBn = "ইংরেজি শব্দের সাথে বাংলা অর্থ মেলাও:",
                            pairs = listOf("Apple" to "আপেল", "Egg" to "ডিম", "Open" to "খোলা", "Umbrella" to "ছাতা"),
                            explanationBn = "খুব ভালো! এই শব্দগুলো Vowel চেনার সহজ উদাহরণ।"
                        ),
                        Exercise.ListenAndChoose(
                            id = "m1_l1_e3",
                            instructionBn = "শোনো এবং সঠিক শব্দটি বেছে নাও:",
                            audioText = "Open the door",
                            options = listOf("Open the door", "Close the door", "Apple is red", "Good morning"),
                            correctIndex = 0,
                            explanationBn = "এখানে বলা হয়েছে 'Open the door' (দরজাটি খোলো)।",
                            skillTag = "Listening"
                        ),
                        Exercise.IdentifySpelling(
                            id = "m1_l1_e4",
                            instructionBn = "সঠিক বানানটি খুঁজে বের করো:",
                            meaningBn = "ছাতা",
                            options = listOf("Ambrella", "Umbrella", "Umbrela", "Ombrella"),
                            correctIndex = 1,
                            explanationBn = "সঠিক বানান হলো U-m-b-r-e-l-l-a (আম্ব্রেলা)।"
                        )
                    )
                ),
                LessonInfo(
                    id = "m1_l2",
                    moduleId = 1,
                    titleEn = "Capital & Small Letters",
                    titleBn = "বড় ও ছোট হাতের অক্ষর",
                    durationMin = 5,
                    xpReward = 20,
                    isReview = false,
                    tipBn = "নাম (Robin, Riyad), বাক্যের প্রথম অক্ষর এবং 'I' (আমি) সবসময় বড় হাতের অক্ষর (Capital letter) হয়।",
                    teachingCards = listOf(
                        VocabItem("m1v6", "Book (B)", "বই", "বুক", "I have a book.", "আমার একটি বই আছে।", "Alphabet"),
                        VocabItem("m1v7", "Cup (C)", "কাপ", "কাপ", "A cup of tea.", "এক কাপ চা।", "Alphabet"),
                        VocabItem("m1v8", "Door (D)", "দরজা", "ডোর", "Close the door.", "দরজাটি বন্ধ করো।", "Alphabet"),
                        VocabItem("m1v9", "Name (N)", "নাম", "নেইম", "My name is Robin.", "আমার নাম রবিন।", "Alphabet")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m1_l2_e1",
                            instructionBn = "সঠিক Capital এবং Small অক্ষর জোড়া কোনটি?",
                            promptText = "B - ?",
                            options = listOf("d", "p", "b", "q"),
                            correctIndex = 2,
                            explanationBn = "বড় B এর ছোট রূপ হলো 'b' (পেট ডান দিকে)।"
                        ),
                        Exercise.FixGrammar(
                            id = "m1_l2_e2",
                            instructionBn = "বড় হাতের অক্ষরের ভুলটি ঠিক করো:",
                            wrongSentence = "my name is robin.",
                            options = listOf("My name is Robin.", "my Name is robin.", "My name is robin.", "MY name Is robin."),
                            correctIndex = 0,
                            explanationBn = "বাক্যের প্রথম অক্ষর (My) ও মানুষের নাম (Robin) বড় হাতের হবে।"
                        ),
                        Exercise.SpeakPhrase(
                            id = "m1_l2_e3",
                            instructionBn = "ধীরে ও স্পষ্টভাবে বলো:",
                            phraseEn = "My name is Robin",
                            phraseBn = "আমার নাম রবিন",
                            pronunciationBn = "মাই নেইম ইজ রবিন",
                            explanationBn = "নিজের নাম ইংরেজিতে বলা খুব দরকারি প্রথম দক্ষতা!"
                        )
                    )
                ),
                LessonInfo(
                    id = "m1_l3",
                    moduleId = 1,
                    titleEn = "Module 1 Review Quiz",
                    titleBn = "মডিউল ১ রিভিউ কুইজ",
                    durationMin = 4,
                    xpReward = 25,
                    isReview = true,
                    tipBn = "এখন পর্যন্ত যা শিখলে তার একটি ছোট পরীক্ষা—নির্ভয়ে উত্তর দাও!",
                    teachingCards = emptyList(),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m1_l3_e1",
                            instructionBn = "কোন অক্ষরটি Vowel নয়?",
                            promptText = "A, E, B, I, O, U",
                            options = listOf("A", "E", "B", "O"),
                            correctIndex = 2,
                            explanationBn = "B একটি Consonant (ব্যঞ্জনবর্ণ)। Vowel হলো A, E, I, O, U।"
                        ),
                        Exercise.FillBlank(
                            id = "m1_l3_e2",
                            instructionBn = "সঠিক শব্দটি বসাও:",
                            sentenceWithBlank = "___ the door, please.",
                            sentenceBn = "দয়া করে দরজাটি খোলো।",
                            options = listOf("Open", "Egg", "Apple", "Name"),
                            correctOption = "Open",
                            explanationBn = "'Open' অর্থ খোলা।"
                        )
                    )
                )
            )
        ),

        // Module 2: Basic English reading
        ModuleInfo(
            id = 2,
            titleEn = "Basic English Reading",
            titleBn = "সহজ ইংরেজি পড়া",
            descriptionBn = "সাইনবোর্ড, লেবেল, ছোট শব্দ এবং নিত্যদিনের লেখা সহজে পড়তে শেখো।",
            levelTag = "Zero Start",
            skillArea = "Reading",
            lessons = listOf(
                LessonInfo(
                    id = "m2_l1",
                    moduleId = 2,
                    titleEn = "Daily Signs & Words",
                    titleBn = "দৈনন্দিন সাইনবোর্ড ও শব্দ",
                    durationMin = 5,
                    xpReward = 20,
                    tipBn = "রাস্তা, বিমানবন্দর বা অফিসে দরজায় লেখা PUSH, PULL, EXIT শব্দগুলো খুব কাজে লাগে।",
                    teachingCards = listOf(
                        VocabItem("m2v1", "Exit", "বাইরে যাওয়ার পথ", "এক্সিট", "Follow the exit sign.", "এক্সিট সাইন অনুসরণ করো।", "Signs"),
                        VocabItem("m2v2", "Entry", "প্রবেশ পথ", "এন্ট্রি", "No entry here.", "এখানে প্রবেশ নিষেধ।", "Signs"),
                        VocabItem("m2v3", "Push", "ধাক্কা দিন", "পুশ", "Push the door.", "দরজাটি ধাক্কা দিন।", "Signs"),
                        VocabItem("m2v4", "Pull", "টানুন", "পুল", "Pull to open.", "খুলতে টানুন।", "Signs")
                    ),
                    exercises = listOf(
                        Exercise.MatchPairs(
                            id = "m2_l1_e1",
                            instructionBn = "সাইনবোর্ডের অর্থ মেলাও:",
                            pairs = listOf("Exit" to "বের হওয়ার পথ", "Entry" to "প্রবেশ পথ", "Push" to "ধাক্কা দিন", "Pull" to "টানুন"),
                            explanationBn = "চমৎকার! বিদেশে শপিং মল বা এয়ারপোর্টে এই ৪টা শব্দ প্রতিদিন দেখবে।"
                        ),
                        Exercise.ReadAndAnswer(
                            id = "m2_l1_e2",
                            instructionBn = "ছোট লেখাটি পড়ে উত্তর দাও:",
                            passageEn = "DANGER! Staff Only. No Entry.",
                            passageBn = "বিপদ! শুধুমাত্র কর্মীদের জন্য। প্রবেশ নিষেধ।",
                            questionBn = "এখানে সাধারণ মানুষের ঢোকা কি ঠিক?",
                            options = listOf("হ্যাঁ, ঢোকা যাবে", "না, প্রবেশ নিষেধ", "শুধু রাতে", "বলা নেই"),
                            correctIndex = 1,
                            explanationBn = "'No Entry' মানে এখানে ঢোকা নিষেধ।"
                        ),
                        Exercise.IdentifySpelling(
                            id = "m2_l1_e3",
                            instructionBn = "সঠিক বানান কোনটি?",
                            meaningBn = "বের হওয়ার পথ",
                            options = listOf("Exet", "Exit", "Axit", "Exitt"),
                            correctIndex = 1,
                            explanationBn = "E-x-i-t (এক্সিট) মানে বের হওয়ার পথ।"
                        )
                    )
                ),
                LessonInfo(
                    id = "m2_l2",
                    moduleId = 2,
                    titleEn = "Reading Short Sentences",
                    titleBn = "ছোট বাক্য পড়ার অনুশীলন",
                    durationMin = 5,
                    xpReward = 25,
                    isReview = true,
                    tipBn = "একবারে পুরো বাক্য দেখে ভয় পেয়ো না—একটা একটা শব্দ আলাদা করে পড়ো।",
                    teachingCards = listOf(
                        VocabItem("m2v5", "Closed", "বন্ধ", "ক্লোজড", "The shop is closed.", "দোকানটি বন্ধ।", "Signs"),
                        VocabItem("m2v6", "Stop", "থামুন", "স্টপ", "Stop at the red light.", "লাল বাতিতে থামুন।", "Signs"),
                        VocabItem("m2v7", "Wait", "অপেক্ষা করুন", "ওয়েট", "Please wait here.", "দয়া করে এখানে অপেক্ষা করুন।", "Signs")
                    ),
                    exercises = listOf(
                        Exercise.ReadAndAnswer(
                            id = "m2_l2_e1",
                            instructionBn = "নোটিশটি পড়ো:",
                            passageEn = "Lunch Break: 1:00 PM to 2:00 PM. Office is closed.",
                            passageBn = "দুপুরের খাবারের বিরতি: ১টা থেকে ২টা। অফিস বন্ধ।",
                            questionBn = "অফিস কয়টা থেকে কয়টা পর্যন্ত বন্ধ?",
                            options = listOf("সকাল ৮টা–৯টা", "দুপুর ১টা–২টা", "রাত ৮টা–৯টা", "সারাদিন"),
                            correctIndex = 1,
                            explanationBn = "1:00 PM to 2:00 PM মানে দুপুর ১টা থেকে ২টা।"
                        ),
                        Exercise.ListenAndChoose(
                            id = "m2_l2_e2",
                            instructionBn = "শোনো এবং সঠিক বাক্যটি বেছে নাও:",
                            audioText = "Please wait here",
                            options = listOf("Please wait here", "Please go home", "The shop is open", "Stop the car"),
                            correctIndex = 0,
                            explanationBn = "অডিওতে বলা হয়েছে 'Please wait here' (দয়া করে এখানে অপেক্ষা করুন)।"
                        )
                    )
                )
            )
        ),

        // Module 3: Essential everyday vocabulary
        ModuleInfo(
            id = 3,
            titleEn = "Essential Everyday Vocabulary",
            titleBn = "নিত্যপ্রয়োজনীয় শব্দভাণ্ডার",
            descriptionBn = "পানি, খাবার, বাড়ি, টাকা, সাহায্য—প্রতিদিন সবচেয়ে বেশি ব্যবহৃত শব্দ।",
            levelTag = "Beginner",
            skillArea = "Vocabulary",
            lessons = listOf(
                LessonInfo(
                    id = "m3_l1",
                    moduleId = 3,
                    titleEn = "Basic Daily Needs",
                    titleBn = "প্রতিদিনের দরকারি জিনিস",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "'I need...' (আমার দরকার) বসিয়ে এই শব্দগুলো বললেই দারুণ বাক্য তৈরি হয়!",
                    teachingCards = listOf(
                        VocabItem("d1", "Water", "পানি", "ওয়াটার", "I need water.", "আমার পানি দরকার।", "Everyday"),
                        VocabItem("d2", "Food", "খাবার", "ফুড", "I want food.", "আমি খাবার চাই।", "Everyday"),
                        VocabItem("d7", "Money", "টাকা", "মানি", "I need money.", "আমার টাকা দরকার।", "Everyday"),
                        VocabItem("d9", "Help", "সাহায্য", "হেল্প", "Please help me.", "দয়া করে আমাকে সাহায্য করুন।", "Everyday")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m3_l1_e1",
                            instructionBn = "সঠিক বাংলা অর্থটি বেছে নাও:",
                            promptText = "Water",
                            pronunciationHint = "উচ্চারণ: ওয়াটার",
                            speakText = "Water",
                            options = listOf("খাবার", "পানি", "বাড়ি", "রাস্তা"),
                            correctIndex = 1,
                            explanationBn = "Water (ওয়াটার) অর্থ পানি। যেমন: I need water.",
                            vocabWord = VocabItem("d1", "Water", "পানি", "ওয়াটার", "I need water.", "আমার পানি দরকার।", "Everyday")
                        ),
                        Exercise.ArrangeWords(
                            id = "m3_l1_e2",
                            instructionBn = "শব্দগুলো সাজিয়ে ইংরেজি বাক্য বানাও:",
                            promptBn = "আমার পানি দরকার।",
                            wordBank = listOf("need", "I", "water"),
                            correctSentence = "I need water",
                            explanationBn = "সঠিক ক্রম: I (আমি) + need (দরকার) + water (পানি)।"
                        ),
                        Exercise.TranslateBnToEn(
                            id = "m3_l1_e3",
                            instructionBn = "বাংলা বাক্যটি ইংরেজিতে লেখো:",
                            banglaSentence = "দয়া করে আমাকে সাহায্য করুন।",
                            acceptedAnswers = listOf("Please help me", "Please help me."),
                            hintWords = listOf("Please", "help", "me"),
                            explanationBn = "'Please help me' বললেই ভদ্রভাবে সাহায্য চাওয়া হয়।"
                        ),
                        Exercise.MatchPairs(
                            id = "m3_l1_e4",
                            instructionBn = "সঠিক জোড়া মেলাও:",
                            pairs = listOf("Food" to "খাবার", "Money" to "টাকা", "Help" to "সাহায্য", "Water" to "পানি"),
                            explanationBn = "দারুণ! প্রতিদিনের সবচেয়ে জরুরি ৪টি শব্দ এখন তোমার জানা।"
                        )
                    )
                ),
                LessonInfo(
                    id = "m3_l2",
                    moduleId = 3,
                    titleEn = "Polite Greetings",
                    titleBn = "ভদ্র সম্ভাষণ ও ধন্যবাদ",
                    durationMin = 4,
                    xpReward = 20,
                    isReview = false,
                    tipBn = "কথা শুরু করতে 'Excuse me', ধন্যবাদ দিতে 'Thank you', আর ভুল হলে 'Sorry' বলো।",
                    teachingCards = listOf(
                        VocabItem("d14", "Good morning", "সুপ্রভাত", "গুড মর্নিং", "Good morning, sir.", "সুপ্রভাত, স্যার।", "Greetings"),
                        VocabItem("d16", "Thank you", "ধন্যবাদ", "থ্যাংক ইউ", "Thank you very much.", "আপনাকে অনেক ধন্যবাদ।", "Greetings"),
                        VocabItem("d17", "Sorry", "দুঃখিত", "সরি", "Sorry, I am late.", "দুঃখিত, আমার দেরি হয়েছে।", "Greetings"),
                        VocabItem("d18", "Excuse me", "শুনুন / মাফ করবেন", "এক্সকিউজ মি", "Excuse me, where is the gate?", "শুনুন, গেটটি কোথায়?", "Greetings")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m3_l2_e1",
                            instructionBn = "অপরিচিত কারও দৃষ্টি আকর্ষণ করতে কী বলবে?",
                            promptText = "শুনুন / মাফ করবেন",
                            options = listOf("Good night", "Excuse me", "I am tired", "No problem"),
                            correctIndex = 1,
                            explanationBn = "ভদ্রভাবে কারও সাথে কথা শুরু করতে 'Excuse me' ব্যবহার করো।"
                        ),
                        Exercise.SpeakPhrase(
                            id = "m3_l2_e2",
                            instructionBn = "মাইকে ট্যাপ করে বলো:",
                            phraseEn = "Thank you very much",
                            phraseBn = "আপনাকে অনেক ধন্যবাদ",
                            pronunciationBn = "থ্যাংক ইউ ভেরি মাচ",
                            explanationBn = "এই একটি বাক্য মানুষের মন জয় করে দেয়!"
                        )
                    )
                )
            )
        ),

        // Module 4: Numbers, dates and time
        ModuleInfo(
            id = 4,
            titleEn = "Numbers, Dates & Time",
            titleBn = "সংখ্যা, তারিখ ও সময়",
            descriptionBn = "বেতন, ডিউটি সময়, ফ্লাইট তারিখ এবং দাম বুঝতে সংখ্যা ও সময় শেখো।",
            levelTag = "Beginner",
            skillArea = "Vocabulary",
            lessons = listOf(
                LessonInfo(
                    id = "m4_l1",
                    moduleId = 4,
                    titleEn = "Telling Time",
                    titleBn = "ইংরেজিতে সময় বলা ও শোনা",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "সকাল বোঝাতে AM, আর দুপুর ১২টার পর থেকে রাত বোঝাতে PM বলা হয়।",
                    teachingCards = listOf(
                        VocabItem("d10", "Time", "সময়", "টাইম", "What time is it?", "এখন কয়টা বাজে?", "Time"),
                        VocabItem("d11", "Today", "আজ", "টুডে", "Today is Sunday.", "আজ রবিবার।", "Time"),
                        VocabItem("d12", "Tomorrow", "আগামীকাল", "টুমরো", "See you tomorrow.", "আগামীকাল দেখা হবে।", "Time"),
                        VocabItem("d13", "Yesterday", "গতকাল", "ইয়েস্টারডে", "I came yesterday.", "আমি গতকাল এসেছি।", "Time")
                    ),
                    exercises = listOf(
                        Exercise.ListenAndChoose(
                            id = "m4_l1_e1",
                            instructionBn = "মনোযোগ দিয়ে সময়টি শোনো:",
                            audioText = "My work starts at eight o'clock in the morning",
                            options = listOf("সকাল ৮টা", "রাত ৮টা", "সকাল ৬টা", "দুপুর ১২টা"),
                            correctIndex = 0,
                            explanationBn = "'Eight o'clock in the morning' মানে সকাল ৮টা।"
                        ),
                        Exercise.FillBlank(
                            id = "m4_l1_e2",
                            instructionBn = "সঠিক Preposition বসাও:",
                            sentenceWithBlank = "My shift starts ___ 7 AM.",
                            sentenceBn = "আমার শিফট সকাল ৭টায় শুরু।",
                            options = listOf("in", "at", "on", "to"),
                            correctOption = "at",
                            explanationBn = "ঘড়ির নির্দিষ্ট সময়ের আগে সবসময় 'at' বসে।"
                        ),
                        Exercise.ArrangeWords(
                            id = "m4_l1_e3",
                            instructionBn = "শব্দ সাজিয়ে প্রশ্নটি বানাও:",
                            promptBn = "এখন কয়টা বাজে?",
                            wordBank = listOf("is", "time", "What", "it"),
                            correctSentence = "What time is it",
                            explanationBn = "সময় জানতে বলো: 'What time is it?'"
                        )
                    )
                ),
                LessonInfo(
                    id = "m4_l2",
                    moduleId = 4,
                    titleEn = "Days & Salary Dates",
                    titleBn = "সপ্তাহের দিন ও বেতনের তারিখ",
                    durationMin = 4,
                    xpReward = 20,
                    tipBn = "সপ্তাহের যেকোনো বারের আগে 'on' বসবে। যেমন: on Friday (শুক্রবারে)।",
                    teachingCards = listOf(
                        VocabItem("m4v1", "Friday", "শুক্রবার", "ফ্রাইডে", "Friday is my off day.", "শুক্রবার আমার ছুটির দিন।", "Time"),
                        VocabItem("m4v2", "Month", "মাস", "মান্থ", "Next month I will send money.", "আগামী মাসে আমি টাকা পাঠাবো।", "Time")
                    ),
                    exercises = listOf(
                        Exercise.FixGrammar(
                            id = "m4_l2_e1",
                            instructionBn = "সঠিক বাক্যটি বেছে নাও:",
                            wrongSentence = "My holiday is in Friday.",
                            options = listOf("My holiday is on Friday.", "My holiday is at Friday.", "My holiday on Friday is.", "My holiday Friday."),
                            correctIndex = 0,
                            explanationBn = "বারের নামের আগে সবসময় 'on' বসে।"
                        ),
                        Exercise.ChooseTranslation(
                            id = "m4_l2_e2",
                            instructionBn = "'Tomorrow' শব্দের অর্থ কী?",
                            promptText = "Tomorrow",
                            speakText = "Tomorrow",
                            options = listOf("গতকাল", "আজ", "আগামীকাল", "এখন"),
                            correctIndex = 2,
                            explanationBn = "Today = আজ, Tomorrow = আগামীকাল, Yesterday = গতকাল।"
                        )
                    )
                )
            )
        ),

        // Module 5: Basic sentence construction
        ModuleInfo(
            id = 5,
            titleEn = "Basic Sentence Construction",
            titleBn = "সহজ বাক্য তৈরি",
            descriptionBn = "Subject + Verb + Object এই সহজ সূত্রে নিজেই শত শত বাক্য বানাতে শেখো।",
            levelTag = "Beginner",
            skillArea = "Sentence",
            lessons = listOf(
                LessonInfo(
                    id = "m5_l1",
                    moduleId = 5,
                    titleEn = "Simple 3-Word Sentences",
                    titleBn = "তিন শব্দের সহজ বাক্য",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "ইংরেজিতে বাক্যের ক্রম: কে (I) + কাজ (eat) + কী (rice)। বাংলায় আমরা বলি 'আমি ভাত খাই', ইংরেজিতে 'I eat rice'।",
                    teachingCards = listOf(
                        VocabItem("m5v1", "I drink water.", "আমি পানি পান করি।", "আই ড্রিঙ্ক ওয়াটার", "I drink cold water.", "আমি ঠান্ডা পানি পান করি।", "Sentence"),
                        VocabItem("m5v2", "I like tea.", "আমি চা পছন্দ করি।", "আই লাইক টি", "I like hot tea.", "আমি গরম চা পছন্দ করি।", "Sentence"),
                        VocabItem("m5v3", "I need rest.", "আমার বিশ্রাম দরকার।", "আই নিড রেস্ট", "I am tired, I need rest.", "আমি ক্লান্ত, আমার বিশ্রাম দরকার।", "Sentence")
                    ),
                    exercises = listOf(
                        Exercise.ArrangeWords(
                            id = "m5_l1_e1",
                            instructionBn = "ইংরেজি বাক্যটি সাজাও:",
                            promptBn = "আমি চা পছন্দ করি।",
                            wordBank = listOf("tea", "like", "I"),
                            correctSentence = "I like tea",
                            explanationBn = "Subject (I) + Verb (like) + Object (tea)।"
                        ),
                        Exercise.TranslateBnToEn(
                            id = "m5_l1_e2",
                            instructionBn = "ইংরেজিতে অনুবাদ করো:",
                            banglaSentence = "আমি এখানে কাজ করি।",
                            acceptedAnswers = listOf("I work here", "I work here."),
                            hintWords = listOf("I", "work", "here"),
                            explanationBn = "খুব সহজ: I (আমি) + work (কাজ করি) + here (এখানে)।"
                        ),
                        Exercise.FillBlank(
                            id = "m5_l1_e3",
                            instructionBn = "সঠিক শব্দটি বেছে নাও:",
                            sentenceWithBlank = "I ___ ready to work.",
                            sentenceBn = "আমি কাজের জন্য প্রস্তুত।",
                            options = listOf("am", "is", "are", "do"),
                            correctOption = "am",
                            explanationBn = "'I' এর সাথে সবসময় 'am' বসে।"
                        )
                    )
                ),
                LessonInfo(
                    id = "m5_l2",
                    moduleId = 5,
                    titleEn = "Negative Sentences (Don't)",
                    titleBn = "'না' সূচক বাক্য তৈরি",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "কোনো কিছু না বুঝলে 'I no understand' বলবে না—সঠিক হলো 'I don't understand'!",
                    teachingCards = listOf(
                        VocabItem("d20", "Understand", "বুঝতে পারা", "আন্ডারস্ট্যান্ড", "I do not understand.", "আমি বুঝতে পারছি না।", "Communication"),
                        VocabItem("m5v4", "I don't know", "আমি জানি না", "আই ডোন্ট নো", "Sorry, I don't know.", "দুঃখিত, আমি জানি না।", "Communication")
                    ),
                    exercises = listOf(
                        Exercise.FixGrammar(
                            id = "m5_l2_e1",
                            instructionBn = "ভুল বাক্যটি ঠিক করো:",
                            wrongSentence = "I no understand.",
                            options = listOf("I don't understand.", "I not understand.", "I am no understand.", "I doesn't understand."),
                            correctIndex = 0,
                            explanationBn = "সঠিক ইংরেজি হলো 'I don't understand' (আমি বুঝতে পারছি না)।"
                        ),
                        Exercise.SpeakPhrase(
                            id = "m5_l2_e2",
                            instructionBn = "অডিও শুনে বলো:",
                            phraseEn = "I do not understand",
                            phraseBn = "আমি বুঝতে পারছি না",
                            pronunciationBn = "আই ডু নট আন্ডারস্ট্যান্ড",
                            explanationBn = "কাজে কিছু না বুঝলে নির্ভয়ে এই বাক্যটি ব্যবহার করো!"
                        )
                    )
                )
            )
        ),

        // Module 6: Pronouns and verbs
        ModuleInfo(
            id = 6,
            titleEn = "Pronouns & Action Verbs",
            titleBn = "সর্বনাম এবং ক্রিয়া (Verb)",
            descriptionBn = "I, You, He, She, We, They এবং প্রতিদিনের কাজের Verb গুলো শেখো।",
            levelTag = "Beginner",
            skillArea = "Grammar",
            lessons = listOf(
                LessonInfo(
                    id = "m6_l1",
                    moduleId = 6,
                    titleEn = "Am, Is, Are Mastery",
                    titleBn = "Am, Is, Are এর সঠিক ব্যবহার",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "I → am | He, She, It → is | You, We, They → are। ব্যস, এটুকু মনে রাখলেই হবে!",
                    teachingCards = listOf(
                        VocabItem("m6v1", "He is", "সে হয় (ছেলে)", "হি ইজ", "He is my supervisor.", "তিনি আমার সুপারভাইজার।", "Grammar"),
                        VocabItem("m6v2", "We are", "আমরা হই", "উই আর", "We are from Bangladesh.", "আমরা বাংলাদেশ থেকে এসেছি।", "Grammar"),
                        VocabItem("m6v3", "They are", "তারা হয়", "দে আর", "They are busy now.", "তারা এখন ব্যস্ত।", "Grammar")
                    ),
                    exercises = listOf(
                        Exercise.FillBlank(
                            id = "m6_l1_e1",
                            instructionBn = "সঠিক Verb বসাও:",
                            sentenceWithBlank = "We ___ ready for the shift.",
                            sentenceBn = "আমরা শিফটের জন্য প্রস্তুত।",
                            options = listOf("am", "is", "are", "was"),
                            correctOption = "are",
                            explanationBn = "We (আমরা) বহুবচন, তাই 'are' বসবে।"
                        ),
                        Exercise.MatchPairs(
                            id = "m6_l1_e2",
                            instructionBn = "সঠিক জোড়া মেলাও:",
                            pairs = listOf("I" to "am", "He" to "is", "They" to "are", "We" to "are"),
                            explanationBn = "অসাধারণ! এখন আর am/is/are নিয়ে ভুল হবে না।"
                        ),
                        Exercise.TranslateBnToEn(
                            id = "m6_l1_e3",
                            instructionBn = "ইংরেজিতে লেখো:",
                            banglaSentence = "তিনি আমার সুপারভাইজার।",
                            acceptedAnswers = listOf("He is my supervisor", "He is my supervisor.", "He's my supervisor"),
                            hintWords = listOf("He", "is", "my", "supervisor"),
                            explanationBn = "He (তিনি) + is + my supervisor (আমার সুপারভাইজার)।"
                        )
                    )
                )
            )
        ),

        // Module 7: English grammar fundamentals
        ModuleInfo(
            id = 7,
            titleEn = "Grammar Fundamentals",
            titleBn = "ইংরেজি ব্যাকরণের মূল ভিত্তি",
            descriptionBn = "Present, Past ও Future Tense এবং He/She এর সাথে s/es এর সহজ নিয়ম।",
            levelTag = "Elementary",
            skillArea = "Grammar",
            lessons = listOf(
                LessonInfo(
                    id = "m7_l1",
                    moduleId = 7,
                    titleEn = "Present, Past & Future",
                    titleBn = "বর্তমান, অতীত ও ভবিষ্যৎ কাল",
                    durationMin = 6,
                    xpReward = 30,
                    tipBn = "গতকালের কাজ = Past (finished) | আজকের কাজ = Present (finish) | আগামীকালের কাজ = Future (will finish)।",
                    teachingCards = listOf(
                        VocabItem("d62", "Finished", "শেষ করেছি", "ফিনিশড", "I finished my duty.", "আমি আমার ডিউটি শেষ করেছি।", "Grammar"),
                        VocabItem("m7v1", "Will go", "যাবো", "উইল গো", "I will go tomorrow.", "আমি আগামীকাল যাবো।", "Grammar"),
                        VocabItem("m7v2", "Went", "গিয়েছিলাম", "ওয়েন্ট", "I went to the shop.", "আমি দোকানে গিয়েছিলাম।", "Grammar")
                    ),
                    exercises = listOf(
                        Exercise.FixGrammar(
                            id = "m7_l1_e1",
                            instructionBn = "ভুলটি ঠিক করো:",
                            wrongSentence = "He work every day.",
                            options = listOf("He works every day.", "He working every day.", "He am work every day.", "He are works every day."),
                            correctIndex = 0,
                            explanationBn = "He/She এর সাথে Present Tense এ Verb-এর শেষে 's' বসে → works।"
                        ),
                        Exercise.FillBlank(
                            id = "m7_l1_e2",
                            instructionBn = "ভবিষ্যৎ বোঝাতে সঠিক শব্দ বসাও:",
                            sentenceWithBlank = "I ___ finish this job tomorrow.",
                            sentenceBn = "আমি আগামীকাল এই কাজটি শেষ করবো।",
                            options = listOf("am", "will", "did", "was"),
                            correctOption = "will",
                            explanationBn = "ভবিষ্যতের কাজ বোঝাতে 'will' ব্যবহার হয়।"
                        ),
                        Exercise.ReadAndAnswer(
                            id = "m7_l1_e3",
                            instructionBn = "বাক্যটি পড়ে উত্তর দাও:",
                            passageEn = "Yesterday I cleaned room 204. Today I will clean room 208.",
                            passageBn = "গতকাল আমি রুম ২০৪ পরিষ্কার করেছি। আজ আমি রুম ২০৮ পরিষ্কার করবো।",
                            questionBn = "আজ কোন রুমটি পরিষ্কার করা হবে?",
                            options = listOf("রুম ২০৪", "রুম ২০৮", "দুটোই", "কোনোটিই না"),
                            correctIndex = 1,
                            explanationBn = "'Today I will clean room 208' মানে আজ ২০৮ নম্বর রুম।"
                        )
                    )
                )
            )
        ),

        // Module 8: Questions and answers
        ModuleInfo(
            id = 8,
            titleEn = "Questions & Answers",
            titleBn = "প্রশ্ন ও উত্তর করার কৌশল",
            descriptionBn = "What, Where, When, How এবং Do/Does দিয়ে আত্মবিশ্বাসে প্রশ্ন করো।",
            levelTag = "Elementary",
            skillArea = "Grammar",
            lessons = listOf(
                LessonInfo(
                    id = "m8_l1",
                    moduleId = 8,
                    titleEn = "Wh- Questions Essentials",
                    titleBn = "What, Where, When, How",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "What = কী | Where = কোথায় | When = কখন | Who = কে | How much = দাম কত।",
                    teachingCards = listOf(
                        VocabItem("m8v1", "Where is...?", "...কোথায়?", "হোয়্যার ইজ", "Where is the washroom?", "ওয়াশরুম কোথায়?", "Questions"),
                        VocabItem("m8v2", "How much?", "দাম কত?", "হাউ মাচ", "How much is this?", "এটার দাম কত?", "Questions"),
                        VocabItem("m8v3", "When?", "কখন?", "হোয়েন", "When does the bus come?", "বাস কখন আসে?", "Questions")
                    ),
                    exercises = listOf(
                        Exercise.MatchPairs(
                            id = "m8_l1_e1",
                            instructionBn = "প্রশ্ন শব্দের বাংলা অর্থ মেলাও:",
                            pairs = listOf("Where" to "কোথায়", "When" to "কখন", "Who" to "কে", "What" to "কী"),
                            explanationBn = "চমৎকার! এই ৪টি শব্দ দিয়ে প্রায় সব দরকারি প্রশ্ন করা যায়।"
                        ),
                        Exercise.ArrangeWords(
                            id = "m8_l1_e2",
                            instructionBn = "সাজিয়ে সঠিক প্রশ্ন বানাও:",
                            promptBn = "বাসস্টপ কোথায়?",
                            wordBank = listOf("bus stop", "the", "is", "Where"),
                            correctSentence = "Where is the bus stop",
                            explanationBn = "Where is + যে জায়গার নাম খুঁজছো।"
                        ),
                        Exercise.ChooseTranslation(
                            id = "m8_l1_e3",
                            instructionBn = "দোকানে দাম জানতে কোন প্রশ্ন করবে?",
                            promptText = "এটার দাম কত?",
                            options = listOf("Where is this?", "How much is this?", "Who is this?", "When is this?"),
                            correctIndex = 1,
                            explanationBn = "দাম জানতে সবসময় 'How much is this?' বলো।"
                        )
                    )
                )
            )
        )
    )
}
