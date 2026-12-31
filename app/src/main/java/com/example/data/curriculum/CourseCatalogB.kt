package com.example.data.curriculum

import com.example.data.model.Exercise
import com.example.data.model.LessonInfo
import com.example.data.model.ModuleInfo
import com.example.data.model.VocabItem

object CourseCatalogB {

    val modules: List<ModuleInfo> = listOf(
        // Module 9: Listening comprehension
        ModuleInfo(
            id = 9,
            titleEn = "Listening Comprehension",
            titleBn = "শুনে বোঝার অনুশীলন",
            descriptionBn = "স্বাভাবিক ও ধীর গতির ইংরেজি কথা শুনে দ্রুত অর্থ বুঝতে শেখো।",
            levelTag = "Elementary",
            skillArea = "Listening",
            lessons = listOf(
                LessonInfo(
                    id = "m9_l1",
                    moduleId = 9,
                    titleEn = "Workplace Instructions Audio",
                    titleBn = "কাজের নির্দেশ শুনে বোঝা",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "প্রথমে Slow বাটনে ক্লিক করে ধীরে শোনো, তারপর Normal গতিতে শোনো!",
                    teachingCards = listOf(
                        VocabItem("d21", "Repeat", "আবার বলা", "রিপিট", "Please repeat that slowly.", "দয়া করে ওটা ধীরে আবার বলুন।", "Listening"),
                        VocabItem("d22", "Slowly", "ধীরে", "স্লোলি", "Speak slowly, please.", "দয়া করে ধীরে বলুন।", "Listening")
                    ),
                    exercises = listOf(
                        Exercise.ListenAndChoose(
                            id = "m9_l1_e1",
                            instructionBn = "অডিওটি শুনে সঠিক অর্থ বেছে নাও:",
                            audioText = "Please bring the blue box to the second floor",
                            options = listOf(
                                "নীল বাক্সটি দ্বিতীয় তলায় নিয়ে এসো",
                                "লাল ব্যাগটি নিচে রাখো",
                                "দরজাটি বন্ধ করো",
                                "বিরতি এখন শুরু"
                            ),
                            correctIndex = 0,
                            explanationBn = "'blue box' = নীল বাক্স, 'second floor' = দ্বিতীয় তলা।"
                        ),
                        Exercise.ListenAndChoose(
                            id = "m9_l1_e2",
                            instructionBn = "সুপারভাইজার কী বললেন?",
                            audioText = "Wear your helmet and gloves before you enter",
                            options = listOf(
                                "খাবার খেয়ে এসো",
                                "ঢোকার আগে হেলমেট ও গ্লাভস পরো",
                                "বাড়ি চলে যাও",
                                "টাকা জমা দাও"
                            ),
                            correctIndex = 1,
                            explanationBn = "নিরাপত্তার জন্য হেলমেট (helmet) ও গ্লাভস (gloves) পরার নির্দেশ দেওয়া হয়েছে।"
                        )
                    )
                )
            )
        ),

        // Module 10: Pronunciation practice
        ModuleInfo(
            id = 10,
            titleEn = "Pronunciation Practice",
            titleBn = "সঠিক উচ্চারণ অনুশীলন",
            descriptionBn = "কঠিন ইংরেজি শব্দ বাংলা উচ্চারণ গাইড ও অডিওর সাথে নির্ভুলভাবে বলা শেখো।",
            levelTag = "Elementary",
            skillArea = "Speaking",
            lessons = listOf(
                LessonInfo(
                    id = "m10_l1",
                    moduleId = 10,
                    titleEn = "Clear Work & Daily Words",
                    titleBn = "স্পষ্ট উচ্চারণে দৈনন্দিন শব্দ",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "উচ্চারণে জড়তা কাটানোর সেরা উপায়: অডিও শুনে একই সাথে ৩ বার জোরে বলো।",
                    teachingCards = listOf(
                        VocabItem("d23", "Supervisor", "সুপারভাইজার", "সু-পার-ভাই-জার", "Call the supervisor.", "সুপারভাইজারকে ডাকুন।", "Pronunciation"),
                        VocabItem("d29", "Schedule", "সময়সূচি", "স্কে-ডিউল", "Check your schedule.", "তোমার সময়সূচি দেখো।", "Pronunciation"),
                        VocabItem("d37", "Passport", "পাসপোর্ট", "পাস-পোর্ট", "Show your passport.", "তোমার পাসপোর্ট দেখাও।", "Pronunciation")
                    ),
                    exercises = listOf(
                        Exercise.SpeakPhrase(
                            id = "m10_l1_e1",
                            instructionBn = "স্পষ্টভাবে বলার চেষ্টা করো:",
                            phraseEn = "Please speak slowly",
                            phraseBn = "দয়া করে ধীরে বলুন",
                            pronunciationBn = "প্লিজ স্পিক স্লোলি",
                            explanationBn = "ভালো উচ্চারণ আত্মবিশ্বাস বাড়ায়।"
                        ),
                        Exercise.SpeakPhrase(
                            id = "m10_l1_e2",
                            instructionBn = "মাইকে ট্যাপ করে বলো:",
                            phraseEn = "Could you repeat that please",
                            phraseBn = "আপনি কি ওটা আবার বলবেন",
                            pronunciationBn = "কুড ইউ রিপিট দ্যাট প্লিজ",
                            explanationBn = "ভদ্রভাবে কিছু আরেকবার শুনতে দারুণ বাক্য!"
                        )
                    )
                )
            )
        ),

        // Module 11: Speaking practice
        ModuleInfo(
            id = 11,
            titleEn = "Speaking Practice",
            titleBn = "কথা বলার অনুশীলন",
            descriptionBn = "নিজের পরিচয়, কাজ এবং অনুভূতি সহজে ইংরেজিতে প্রকাশ করো।",
            levelTag = "Intermediate",
            skillArea = "Speaking",
            lessons = listOf(
                LessonInfo(
                    id = "m11_l1",
                    moduleId = 11,
                    titleEn = "Introduce Yourself",
                    titleBn = "নিজের পরিচয় দাও",
                    durationMin = 5,
                    xpReward = 30,
                    tipBn = "ইন্টারভিউ বা নতুন জায়গায় প্রথম ৩০ সেকেন্ডে হাসিমুখে এই ৩টা লাইন বলো।",
                    teachingCards = listOf(
                        VocabItem("m11v1", "My name is Robin.", "আমার নাম রবিন।", "মাই নেইম ইজ রবিন", "Hello, my name is Robin.", "হ্যালো, আমার নাম রবিন।", "Speaking"),
                        VocabItem("m11v2", "I am from Bangladesh.", "আমি বাংলাদেশ থেকে এসেছি।", "আই অ্যাম ফ্রম বাংলাদেশ", "I am proud to be from Bangladesh.", "আমি বাংলাদেশি হিসেবে গর্বিত।", "Speaking"),
                        VocabItem("m11v3", "I am a hard worker.", "আমি একজন পরিশ্রমী কর্মী।", "আই অ্যাম আ হার্ড ওয়ার্কার", "Sir, I am a hard worker.", "স্যার, আমি একজন পরিশ্রমী কর্মী।", "Speaking")
                    ),
                    exercises = listOf(
                        Exercise.SpeakPhrase(
                            id = "m11_l1_e1",
                            instructionBn = "আত্মবিশ্বাসের সাথে বলো:",
                            phraseEn = "Hello my name is Robin I am from Bangladesh",
                            phraseBn = "হ্যালো, আমার নাম রবিন, আমি বাংলাদেশ থেকে এসেছি",
                            pronunciationBn = "হ্যালো মাই নেইম ইজ রবিন, আই অ্যাম ফ্রম বাংলাদেশ",
                            explanationBn = "চমৎকার! যেকোনো ইন্টারভিউতে এভাবে শুরু করবে।"
                        ),
                        Exercise.ArrangeWords(
                            id = "m11_l1_e2",
                            instructionBn = "পরিচয়ের বাক্যটি সাজাও:",
                            promptBn = "আমি একজন পরিশ্রমী কর্মী।",
                            wordBank = listOf("worker", "hard", "I", "a", "am"),
                            correctSentence = "I am a hard worker",
                            explanationBn = "ইন্টারভিউয়ের জন্য খুব শক্তিশালী একটি বাক্য!"
                        )
                    )
                )
            )
        ),

        // Module 12: Everyday conversations
        ModuleInfo(
            id = 12,
            titleEn = "Everyday Conversations",
            titleBn = "দৈনন্দিন কথোপকথন",
            descriptionBn = "দোকান, রেস্টুরেন্ট, বাস ও নতুন বন্ধুদের সাথে সাবলীল কথা বলা।",
            levelTag = "Intermediate",
            skillArea = "Speaking",
            lessons = listOf(
                LessonInfo(
                    id = "m12_l1",
                    moduleId = 12,
                    titleEn = "Shopping & Asking Price",
                    titleBn = "কেনাকাটা ও দাম জিজ্ঞাসা",
                    durationMin = 5,
                    xpReward = 25,
                    tipBn = "বেশি দাম মনে হলে ভদ্রভাবে বলতে পারো: 'Can you reduce the price a little?'",
                    teachingCards = listOf(
                        VocabItem("d51", "Price", "দাম", "প্রাইস", "What is the price?", "এটার দাম কত?", "Shopping"),
                        VocabItem("d52", "Cheap", "সস্তা", "চিপ", "This is cheap.", "এটা সস্তা।", "Shopping"),
                        VocabItem("d53", "Expensive", "দামি", "এক্সপেনসিভ", "It is too expensive.", "এটা খুব দামি।", "Shopping")
                    ),
                    exercises = listOf(
                        Exercise.ReadAndAnswer(
                            id = "m12_l1_e1",
                            instructionBn = "দোকানের কথোপকথন পড়ো:",
                            passageEn = "Robin: How much is this rice bag?\nShopkeeper: Twenty-five riyals.\nRobin: Okay, here is thirty riyals.",
                            passageBn = "রবিন: এই চালের ব্যাগের দাম কত?\nদোকানদার: পঁচিশ রিয়াল।\nরবিন: ঠিক আছে, এই নিন ত্রিশ রিয়াল।",
                            questionBn = "রবিন কত রিয়াল ভাংতি (change) ফেরত পাবে?",
                            options = listOf("৫ রিয়াল", "১০ রিয়াল", "১৫ রিয়াল", "২৫ রিয়াল"),
                            correctIndex = 0,
                            explanationBn = "৩০ - ২৫ = ৫ রিয়াল। 'Please give me the change.'"
                        ),
                        Exercise.SpeakPhrase(
                            id = "m12_l1_e2",
                            instructionBn = "মাইকে বলো:",
                            phraseEn = "What is the price of this",
                            phraseBn = "এটার দাম কত",
                            pronunciationBn = "হোয়াট ইজ দ্য প্রাইস অব দিস",
                            explanationBn = "যেকোনো দোকানে সহজেই কাজে লাগবে!"
                        )
                    )
                )
            )
        ),

        // Module 13: Workplace English
        ModuleInfo(
            id = 13,
            titleEn = "Workplace English",
            titleBn = "কর্মক্ষেত্রের ইংরেজি",
            descriptionBn = "সুপারভাইজারের সাথে কথা বলা, কাজ রিপোর্ট করা এবং নিরাপত্তা নির্দেশনা।",
            levelTag = "Work Ready",
            skillArea = "Workplace",
            lessons = listOf(
                LessonInfo(
                    id = "m13_l1",
                    moduleId = 13,
                    titleEn = "Reporting to Supervisor",
                    titleBn = "সুপারভাইজারের কাছে রিপোর্ট",
                    durationMin = 5,
                    xpReward = 30,
                    tipBn = "কাজ শেষ হলে সাথে সাথে জানাও: 'Sir, I have finished the work.'",
                    teachingCards = listOf(
                        VocabItem("d61", "Ready", "প্রস্তুত", "রেডি", "I am ready to start.", "আমি শুরু করতে প্রস্তুত।", "Workplace"),
                        VocabItem("d62", "Finished", "শেষ হয়েছে", "ফিনিশড", "I finished my task.", "আমি আমার কাজ শেষ করেছি।", "Workplace"),
                        VocabItem("d30", "Overtime", "অতিরিক্ত কাজ", "ওভারটাইম", "Is there overtime today?", "আজ কি ওভারটাইম আছে?", "Workplace")
                    ),
                    exercises = listOf(
                        Exercise.TranslateBnToEn(
                            id = "m13_l1_e1",
                            instructionBn = "ইংরেজিতে লেখো:",
                            banglaSentence = "আমি আমার কাজ শেষ করেছি।",
                            acceptedAnswers = listOf("I finished my work", "I finished my work.", "I have finished my work"),
                            hintWords = listOf("I", "finished", "my", "work"),
                            explanationBn = "সুপারভাইজারকে জানানোর সবচেয়ে সহজ বাক্য!"
                        ),
                        Exercise.ListenAndChoose(
                            id = "m13_l1_e2",
                            instructionBn = "কাজের নির্দেশটি শোনো:",
                            audioText = "Please tell the manager when the machine stops",
                            options = listOf(
                                "মেশিন বন্ধ হলে ম্যানেজারকে জানাও",
                                "এখন দুপুরের বিরতি",
                                "আগামীকাল ছুটি",
                                "বেতন ব্যাংক অ্যাকাউন্টে"
                            ),
                            correctIndex = 0,
                            explanationBn = "যেকোনো সমস্যা হলে ম্যানেজারকে জানানো পেশাদারিত্বের লক্ষণ।"
                        )
                    )
                )
            )
        ),

        // Module 14: Foreign job preparation
        ModuleInfo(
            id = 14,
            titleEn = "Foreign Job Preparation",
            titleBn = "বিদেশি চাকরির প্রস্তুতি",
            descriptionBn = "জব ইন্টারভিউ, বেতন-ভাতা, ওভারটাইম এবং কাজের চুক্তি বোঝার ইংরেজি।",
            levelTag = "Work Ready",
            skillArea = "Workplace",
            lessons = listOf(
                LessonInfo(
                    id = "m14_l1",
                    moduleId = 14,
                    titleEn = "Job Interview Essentials",
                    titleBn = "চাকরির ইন্টারভিউ প্রস্তুতি",
                    durationMin = 6,
                    xpReward = 35,
                    tipBn = "ইন্টারভিউতে চোখে চোখ রেখে হাসিমুখে সংক্ষিপ্ত ও স্পষ্ট উত্তর দাও।",
                    teachingCards = listOf(
                        VocabItem("m14v1", "Experience", "অভিজ্ঞতা", "এক্সপিরিয়েন্স", "I have two years of experience.", "আমার দুই বছরের অভিজ্ঞতা আছে।", "Interview"),
                        VocabItem("m14v2", "Duty hours", "কাজের সময়", "ডিউটি আওয়ার্স", "What are the duty hours?", "কাজের সময় কতক্ষণ?", "Interview"),
                        VocabItem("d8", "Salary", "বেতন", "স্যালারি", "Is food included in the salary?", "বেতনের সাথে কি খাবার অন্তর্ভুক্ত?", "Interview")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m14_l1_e1",
                            instructionBn = "ইন্টারভিউয়ার জিজ্ঞাসা করলেন 'Do you have experience?' অর্থ কী?",
                            promptText = "Do you have experience?",
                            speakText = "Do you have experience",
                            options = listOf(
                                "তোমার বয়স কত?",
                                "তোমার কি কাজের অভিজ্ঞতা আছে?",
                                "তুমি কোথায় থাকো?",
                                "তোমার পাসপোর্ট কোথায়?"
                            ),
                            correctIndex = 1,
                            explanationBn = "উত্তর দিতে পারো: 'Yes sir, I have two years of experience.'"
                        ),
                        Exercise.ArrangeWords(
                            id = "m14_l1_e2",
                            instructionBn = "কাজের সময় জানতে প্রশ্ন সাজাও:",
                            promptBn = "কাজের সময় কী?",
                            wordBank = listOf("duty", "are", "hours", "the", "What"),
                            correctSentence = "What are the duty hours",
                            explanationBn = "চাকরির আগে বেতন ও ডিউটি সময় পরিষ্কারভাবে জেনে নেওয়া জরুরি।"
                        )
                    )
                )
            )
        ),

        // Module 15: Middle East survival English
        ModuleInfo(
            id = 15,
            titleEn = "Middle East Survival English",
            titleBn = "মধ্যপ্রাচ্য সার্ভাইভাল ইংরেজি",
            descriptionBn = "এয়ারপোর্ট, ইমিগ্রেশন, হাসপাতাল, ক্যাম্প, দিকনির্দেশনা ও জরুরি সাহায্য।",
            levelTag = "Survival Pro",
            skillArea = "Workplace",
            lessons = listOf(
                LessonInfo(
                    id = "m15_l1",
                    moduleId = 15,
                    titleEn = "Airport & Immigration",
                    titleBn = "এয়ারপোর্ট ও ইমিগ্রেশন",
                    durationMin = 5,
                    xpReward = 35,
                    tipBn = "পাসপোর্ট, ভিসা এবং কোম্পানির ঠিকানা হাতে রেডি রাখো। শান্তভাবে উত্তর দাও।",
                    teachingCards = listOf(
                        VocabItem("d37", "Passport", "পাসপোর্ট", "পাসপোর্ট", "Here is my passport.", "এই যে আমার পাসপোর্ট।", "Travel"),
                        VocabItem("d38", "Work visa", "কাজের ভিসা", "ওয়ার্ক ভিসা", "I came on a work visa.", "আমি কাজের ভিসায় এসেছি।", "Travel"),
                        VocabItem("d41", "Hospital", "হাসপাতাল", "হসপিটাল", "Please take me to the hospital.", "দয়া করে আমাকে হাসপাতালে নিয়ে চলুন।", "Emergency")
                    ),
                    exercises = listOf(
                        Exercise.ReadAndAnswer(
                            id = "m15_l1_e1",
                            instructionBn = "ইমিগ্রেশন অফিসারের প্রশ্ন পড়ো:",
                            passageEn = "Officer: Why are you visiting Riyadh?\nRobin: I am here for work. Here is my visa and company letter.",
                            passageBn = "অফিসার: আপনি কেন রিয়াদে এসেছেন?\nরবিন: আমি কাজের জন্য এসেছি। এই যে আমার ভিসা ও কোম্পানির চিঠি।",
                            questionBn = "রবিনের উত্তর কেমন হয়েছে?",
                            options = listOf("স্পষ্ট ও ভদ্র", "ভুল", "অসম্পূর্ণ", "অস্পষ্ট"),
                            correctIndex = 0,
                            explanationBn = "কাজের উদ্দেশ্য ও কাগজপত্র সরাসরি দেখানোই সবচেয়ে সঠিক নিয়ম।"
                        ),
                        Exercise.SpeakPhrase(
                            id = "m15_l1_e2",
                            instructionBn = "জরুরি অবস্থার জন্য অনুশীলন করো:",
                            phraseEn = "I need a doctor please help me",
                            phraseBn = "আমার একজন ডাক্তার দরকার, দয়া করে সাহায্য করুন",
                            pronunciationBn = "আই নিড আ ডক্টর, প্লিজ হেল্প মি",
                            explanationBn = "বিদেশে জরুরি মুহূর্তে এই একটি বাক্য জীবন বাঁচাতে পারে।"
                        )
                    )
                ),
                LessonInfo(
                    id = "m15_l2",
                    moduleId = 15,
                    titleEn = "Emergency & Safety First",
                    titleBn = "জরুরি অবস্থা ও নিরাপত্তা",
                    durationMin = 5,
                    xpReward = 40,
                    isReview = true,
                    tipBn = "বিপদ দেখলে চিৎকার করে 'Help! Emergency!' বলো এবং সুপারভাইজারকে ডাকো।",
                    teachingCards = listOf(
                        VocabItem("d28", "Danger", "বিপদ", "ডেঞ্জার", "Danger! Stop the machine.", "বিপদ! মেশিন বন্ধ করুন।", "Safety"),
                        VocabItem("d44", "Fever", "জ্বর", "ফিভার", "I have a fever today.", "আজ আমার জ্বর হয়েছে।", "Emergency")
                    ),
                    exercises = listOf(
                        Exercise.ChooseTranslation(
                            id = "m15_l2_e1",
                            instructionBn = "অসুস্থ লাগলে সুপারভাইজারকে কী বলবে?",
                            promptText = "আমি অসুস্থ বোধ করছি, আজ বিশ্রাম দরকার।",
                            options = listOf(
                                "I am feeling sick, I need rest.",
                                "I want overtime today.",
                                "Here is my ticket.",
                                "Turn left after the bank."
                            ),
                            correctIndex = 0,
                            explanationBn = "স্পষ্টভাবে নিজের শরীরের অবস্থা জানালে সঠিক সাহায্য পাবে।"
                        )
                    )
                )
            )
        )
    )
}
