package com.example.ai

import com.example.data.curriculum.ReferenceCatalog
import com.example.data.curriculum.VocabDatabase

data class GeneratedQuizQuestion(
    val promptBn: String,
    val englishHint: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanationBn: String
)

/**
 * Offline-first personal AI coach engine for Ariyan Riyad (AR.6.0.6).
 * Runs 100% locally with zero Firebase, login, or exposed API secrets.
 * Simulates petrol station customers, shop customers, managers, interviews,
 * corrects mistakes, and explains grammar in simple Bangla tailored to Robin.
 */
class AriyanCoachEngine {

    fun replyToRobin(userMessage: String, learnerLevel: String, completedModules: Int): String {
        val lower = userMessage.lowercase()

        return when {
            lower.contains("petrol") || lower.contains("diesel") || lower.contains("পেট্রল") || lower.contains("পাম্প") || lower.contains("gas") || lower.contains("fuel") -> """
                চলো পেট্রল পাম্পের কাস্টমার রোলপ্লে করি! ⛽
                
                আমি কাস্টমার হয়ে বলছি:
                Customer: "Hello! Fill it with petrol, please."
                (হ্যালো! দয়া করে পেট্রল দিন।)
                
                তুমি (রবিন) এভাবে উত্তর দাও:
                "Welcome sir! How much would you like?"
                (স্বাগতম স্যার! কত টাকার দিতে চান?)
                
                তারপর জিজ্ঞাসা করবে:
                • "Cash or card?" (নগদ নাকি কার্ড?)
                • "Would you like a receipt?" (রসিদ লাগবে?)
                • "Please turn off your engine." (ইঞ্জিন বন্ধ করুন।)
                
                এখন বলো: কাস্টমার '20 dollars' চাইলে কী বলবে?
            """.trimIndent()

            lower.contains("shop") || lower.contains("দোকান") || lower.contains("retail") || lower.contains("customer") || lower.contains("কাস্টমার") || lower.contains("ক্রেতা") -> """
                চলো দোকানের কাস্টমার সার্ভিস প্র্যাকটিস করি! 🛒
                
                Customer: "Excuse me, how much is this bottle?"
                (শুনুন, এই বোতলটির দাম কত?)
                
                তুমি (রবিন) ভদ্রভাবে বলো:
                • "This bottle is ten riyals, sir."
                • "Today there is a ten percent discount." (১০% ছাড় আছে।)
                • "Sorry, it is out of stock." (স্টক শেষ।)
                • "Here is your change and receipt!" (ভাংতি ও রসিদ।)
                
                সবসময় হাসিমুখে বলবে: "Thank you for shopping with us!"
            """.trimIndent()

            lower.contains("yesterday") || lower.contains("i go work") || lower.contains("ভুল") || lower.contains("ঠিক কর") || lower.contains("correct") -> """
                দারুণ চেষ্টা রবিন ভাই! ভুল থেকে শেখাই আসল শক্তি। 😊
                
                সঠিক বাক্য:
                "I went to work yesterday."
                বাংলা: আমি গতকাল কাজে গিয়েছিলাম।
                উচ্চারণ: আই ওয়েন্ট টু ওয়ার্ক ইয়েস্টারডে।
                
                সহজ নিয়ম:
                গতকালের কথা বললে 'go' → 'went' হয়।
                আর 'I is' নয় → সবসময় 'I am'!
            """.trimIndent()

            lower.contains("am") || lower.contains("is") || lower.contains("are") || lower.contains("grammar") || lower.contains("ব্যাকরণ") -> """
                একদম সহজ ব্যাকরণ, রবিন ভাই! 📘
                
                • I + am  → I am ready. (আমি প্রস্তুত।)
                • He/She + is → He is the manager. (তিনি ম্যানেজার।)
                • You/We/They + are → We are open. (আমরা খোলা আছি।)
                
                পেট্রল পাম্পে কাজে লাগবে:
                ✓ "Pump two is out of order."
                ✗ "Pump two are out of order."
            """.trimIndent()

            lower.contains("ম্যানেজার") || lower.contains("manager") || lower.contains("problem") || lower.contains("spill") || lower.contains("অভিযোগ") -> """
                ম্যানেজারের সাথে কথা বলার সহজ বাক্য: 👔
                
                • "Sir, pump three has a problem." (স্যার, ৩ নম্বর পাম্পে সমস্যা।)
                • "There is a fuel spill near pump two." (তেল ছড়িয়ে পড়েছে।)
                • "The card machine is not working." (কার্ড মেশিন কাজ করছে না।)
                • "A customer wants to speak to you." (ক্রেতা আপনার সাথে কথা বলতে চান।)
                
                ভয় পাবে না—ধীরে ও স্পষ্টভাবে বলো!
            """.trimIndent()

            lower.contains("ইন্টারভিউ") || lower.contains("interview") || lower.contains("দুবাই") || lower.contains("job") -> """
                চলো চাকরির ইন্টারভিউ প্র্যাকটিস করি! 🎯
                
                আমি প্রশ্ন করছি:
                "Hello Robin! Tell me about yourself."
                
                তুমি এভাবে বলবে:
                "Good morning, sir. My name is Robin. I am from Bangladesh. I am honest, polite, and a hard worker. I can work at a petrol station or shop."
                
                এখন তুমি নিচে নিজের সম্পর্কে ১টা ছোট ইংরেজি বাক্য লিখে পাঠাও!
            """.trimIndent()

            lower.contains("উচ্চারণ") || lower.contains("pronunciation") || lower.contains("receipt") || lower.contains("supervisor") -> """
                সহজ বাংলা উচ্চারণ গাইড: 🔊
                
                • Receipt → রি-সিট ('p' উচ্চারণ হবে না!)
                • Supervisor → সু-পার-ভাই-জার
                • Schedule → স্কে-ডিউল
                • Nozzle → ন-জল
                • Gasoline → গ্যা-সো-লিন
                • Diesel → ডি-জেল
                • Customer → কাস-টা-মার
                
                টিপস: Practice → 'কথা বলা' ট্যাবে গিয়ে ধীরে শুনে ৩ বার বলো!
            """.trimIndent()

            lower.contains("শব্দ") || lower.contains("word") || lower.contains("vocab") -> {
                val words = VocabDatabase.allWords.shuffled().take(5)
                buildString {
                    appendLine("আজকের ৫টি জরুরি শব্দ (৩,৫০০+ ভান্ডার থেকে): 📚")
                    appendLine()
                    words.forEachIndexed { idx, w ->
                        appendLine("${idx + 1}. ${w.english} (${w.banglaPronunciation}) — ${w.banglaMeaning}")
                        appendLine("   \"${w.exampleEn}\"")
                    }
                }.trim()
            }

            else -> {
                val sample = VocabDatabase.allWords.ifEmpty { ReferenceCatalog.dictionaryWords }.random()
                """
                আমি তোমার পাশে আছি, রবিন ভাই! 🌟
                লেভেল: $learnerLevel ($completedModules/17 মডিউল সম্পন্ন)
                
                আজকের টিপস শব্দ:
                • ${sample.english} (${sample.banglaPronunciation})
                • বাংলা: ${sample.banglaMeaning}
                • উদাহরণ: "${sample.exampleEn}"
                  (${sample.exampleBn})
                
                আমাকে বলো:
                • "পেট্রল পাম্প রোলপ্লে করাও"
                • "দোকানের কাস্টমার রোলপ্লে করাও"
                • "ম্যানেজারের সাথে কথা বলাও"
                • "ইন্টারভিউ প্র্যাকটিস"
                • "৫টি নতুন শব্দ দাও"
                """.trimIndent()
            }
        }
    }

    fun generateMiniQuiz(topic: String): List<GeneratedQuizQuestion> = listOf(
        GeneratedQuizQuestion(
            promptBn = "কাস্টমার বললেন 'Fill it with petrol, please.' — সঠিক উত্তর?",
            englishHint = "Petrol Station",
            options = listOf("How much would you like?", "Store closed.", "My name is Robin.", "Go left."),
            correctIndex = 0,
            explanationBn = "কত টাকার বা কত লিটার পেট্রল দিতে হবে তা ভদ্রভাবে জিজ্ঞাসা করো।"
        ),
        GeneratedQuizQuestion(
            promptBn = "পেমেন্ট শেষে রসিদ অফার করবে কীভাবে?",
            englishHint = "Customer Service",
            options = listOf("Give me receipt!", "Would you like a receipt?", "No receipt today.", "Pay cash now."),
            correctIndex = 1,
            explanationBn = "'Would you like a receipt?' সবচেয়ে ভদ্র বাক্য।"
        ),
        GeneratedQuizQuestion(
            promptBn = "'দুঃখিত, এই পণ্যের স্টক শেষ।' — ইংরেজিতে কী?",
            englishHint = "Retail Shop",
            options = listOf("It is very cheap.", "Cash or card?", "Sorry, it is out of stock.", "Open the door."),
            correctIndex = 2,
            explanationBn = "'Out of stock' অর্থ দোকানে মালটি এখন শেষ।"
        ),
        GeneratedQuizQuestion(
            promptBn = "কোনটি সঠিক বাক্য?",
            englishHint = "Grammar",
            options = listOf("I is ready.", "I am ready.", "I are ready.", "I be ready."),
            correctIndex = 1,
            explanationBn = "'I' এর সাথে সবসময় 'am' বসে।"
        )
    )
}
