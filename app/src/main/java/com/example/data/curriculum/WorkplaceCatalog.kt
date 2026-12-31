package com.example.data.curriculum

import com.example.data.model.DialogueLine
import com.example.data.model.RoleplayScenario
import com.example.data.model.VocabItem
import com.example.data.model.WorkplacePath

object WorkplaceCatalog {

    val allPaths: List<WorkplacePath> = listOf(
        WorkplacePath(
            id = "petrol_station",
            titleEn = "Petrol & Gas Station",
            titleBn = "পেট্রল পাম্প ও গ্যাস স্টেশন",
            subtitleBn = "জ্বালানি, বিল, কার্ড, রসিদ, সমস্যা ও নিরাপত্তা",
            phrases = listOf(
                VocabItem("wp1", "Fill it with petrol, please.", "দয়া করে পেট্রল দিন।", "ফিল ইট উইথ পেট্রল, প্লিজ", "Fill it with petrol, please.", "দয়া করে পেট্রল দিন।", "Petrol station"),
                VocabItem("wp2", "How much would you like?", "কত টাকার দিতে চান?", "হাউ মাচ উড ইউ লাইক?", "How much would you like, sir?", "স্যার, কত টাকার দিতে চান?", "Petrol station"),
                VocabItem("wp3", "Please fill it for twenty dollars.", "বিশ ডলারের তেল দিন।", "প্লিজ ফিল ইট ফর টুয়েন্টি ডলার্স", "Please fill it for twenty dollars.", "বিশ ডলারের তেল দিন।", "Petrol station"),
                VocabItem("wp4", "Cash or card?", "নগদ নাকি কার্ড?", "ক্যাশ অর কার্ড?", "Total is twenty dollars. Cash or card?", "মোট বিশ ডলার। নগদ নাকি কার্ড?", "Petrol station"),
                VocabItem("wp5", "Would you like a receipt?", "আপনি কি রসিদ চান?", "উড ইউ লাইক আ রিসিট?", "Thank you! Would you like a receipt?", "ধন্যবাদ! আপনি কি রসিদ চান?", "Petrol station"),
                VocabItem("wp6", "Please turn off your engine.", "দয়া করে ইঞ্জিন বন্ধ করুন।", "প্লিজ টার্ন অফ ইয়োর ইঞ্জিন", "For safety, turn off your engine.", "নিরাপত্তার জন্য ইঞ্জিন বন্ধ করুন।", "Safety")
            ),
            roleplay = RoleplayScenario(
                id = "rp_petrol",
                titleEn = "Petrol Station Worker & Customer",
                titleBn = "পেট্রল পাম্পে কাস্টমার সার্ভিস রোলপ্লে",
                category = "Petrol station",
                contextBn = "রবিন পেট্রল পাম্পে কর্মী হিসেবে একজন কাস্টমারকে সার্ভিস দিচ্ছে।",
                lines = listOf(
                    DialogueLine("Robin", true, "Welcome sir! Petrol or diesel?", "স্বাগতম স্যার! পেট্রল নাকি ডিজেল?", "ওয়েলকাম স্যার! পেট্রল অর ডিজেল?"),
                    DialogueLine("Customer", false, "Fill it with petrol, please.", "দয়া করে পেট্রল দিন।", "ফিল ইট উইথ পেট্রল, প্লিজ।"),
                    DialogueLine("Robin", true, "How much would you like?", "কত টাকার দিতে চান?", "হাউ মাচ উড ইউ লাইক?"),
                    DialogueLine("Customer", false, "Please fill it for twenty dollars.", "বিশ ডলারের তেল দিন।", "প্লিজ ফিল ইট ফর টুয়েন্টি ডলার্স।"),
                    DialogueLine("Robin", true, "Okay, please turn off your engine. Cash or card?", "ঠিক আছে, ইঞ্জিন বন্ধ করুন। নগদ নাকি কার্ড?", "ওকে, প্লিজ টার্ন অফ ইয়োর ইঞ্জিন। ক্যাশ অর কার্ড?"),
                    DialogueLine("Customer", false, "Cash, please. Here is fifty dollars.", "নগদ। এই নিন পঞ্চাশ ডলার।", "ক্যাশ, প্লিজ। হেয়ার ইজ ফিফটি ডলার্স।"),
                    DialogueLine("Robin", true, "Here is thirty dollars change. Would you like a receipt?", "এই নিন ত্রিশ ডলার ভাংতি। আপনি কি রসিদ চান?", "হেয়ার ইজ থার্টি ডলার্স চেঞ্জ। উড ইউ লাইক আ রিসিট?"),
                    DialogueLine("Customer", false, "Yes, thank you!", "হ্যাঁ, ধন্যবাদ!", "ইয়েস, থ্যাংক ইউ!")
                )
            )
        ),
        WorkplacePath(
            id = "construction",
            titleEn = "Construction Workers",
            titleBn = "নির্মাণ শ্রমিক",
            subtitleBn = "সাইট নিরাপত্তা, টুলস ও ফোরম্যানের নির্দেশনা",
            phrases = listOf(
                VocabItem("wc1", "Wear your helmet.", "তোমার হেলমেট পরো।", "ওয়্যার ইয়োর হেলমেট", "Always wear your helmet on site.", "সাইটে সবসময় হেলমেট পরবে।", "Construction"),
                VocabItem("wc2", "Bring the hammer.", "হাতুড়িটা নিয়ে এসো।", "ব্রিং দ্য হ্যামার", "Please bring the hammer and nails.", "দয়া করে হাতুড়ি আর পেরেক নিয়ে এসো।", "Construction"),
                VocabItem("wc3", "Be careful, wet floor.", "সাবধান, মেঝে ভেজা।", "বি কেয়ারফুল, ওয়েট ফ্লোর", "Be careful, cement is still wet.", "সাবধান, সিমেন্ট এখনো ভেজা।", "Safety")
            ),
            roleplay = RoleplayScenario(
                id = "rp_const",
                titleEn = "Site Safety Briefing",
                titleBn = "সাইট নিরাপত্তা ও ফোরম্যানের সাথে কথা",
                category = "Construction",
                contextBn = "রবিন নতুন নির্মাণ সাইটে ফোরম্যানের সাথে কাজের আগে কথা বলছে।",
                lines = listOf(
                    DialogueLine("Foreman", false, "Good morning, Robin. Do you have your safety shoes and helmet?", "সুপ্রভাত রবিন। তোমার সেফটি শু এবং হেলমেট কি আছে?", "গুড মর্নিং রবিন। ডু ইউ হ্যাভ ইয়োর সেফটি শুজ অ্যান্ড হেলমেট?"),
                    DialogueLine("Robin", true, "Yes sir, I am wearing my helmet, gloves, and vest.", "জি স্যার, আমি হেলমেট, গ্লাভস এবং ভেস্ট পরেছি।", "ইয়েস স্যার, আই অ্যাম ওয়্যারিং মাই হেলমেট, গ্লাভস অ্যান্ড ভেস্ট।"),
                    DialogueLine("Foreman", false, "Good. Carry these bricks to the third floor safely.", "ভালো। এই ইটগুলো সাবধানে তৃতীয় তলায় নিয়ে যাও।", "গুড। ক্যারি দিজ ব্রিকস টু দ্য থার্ড ফ্লোর সেফলি।"),
                    DialogueLine("Robin", true, "Okay sir, I will finish it carefully.", "ঠিক আছে স্যার, আমি সাবধানে শেষ করবো।", "ওকে স্যার, আই উইল ফিনিশ ইট কেয়ারফুলি।")
                )
            )
        ),
        WorkplacePath(
            id = "factory",
            titleEn = "Factory Workers",
            titleBn = "ফ্যাক্টরি ও কারখানা",
            subtitleBn = "মেশিন অপারেশন, প্যাকিং ও শিফট রিপোর্ট",
            phrases = listOf(
                VocabItem("wf1", "The machine stopped.", "মেশিনটি বন্ধ হয়ে গেছে।", "দ্য মেশিন স্টপড", "Sir, the machine stopped suddenly.", "স্যার, মেশিনটি হঠাৎ বন্ধ হয়ে গেছে।", "Factory"),
                VocabItem("wf2", "Check the quality.", "মান পরীক্ষা করো।", "চেক দ্য কোয়ালিটি", "Please check the quality before packing.", "প্যাকিংয়ের আগে মান পরীক্ষা করো।", "Factory"),
                VocabItem("wf3", "Target is complete.", "আজকের টার্গেট পূর্ণ হয়েছে।", "টার্গেট ইজ কমপ্লিট", "Our line target is complete.", "আমাদের লাইনের টার্গেট পূর্ণ হয়েছে।", "Factory")
            ),
            roleplay = RoleplayScenario(
                id = "rp_factory",
                titleEn = "Reporting a Machine Fault",
                titleBn = "মেশিন নষ্ট হলে রিপোর্ট করা",
                category = "Factory",
                contextBn = "প্যাকিং লাইনে মেশিন থেমে গেছে—রবিন সুপারভাইজারকে জানাচ্ছে।",
                lines = listOf(
                    DialogueLine("Robin", true, "Excuse me sir, machine number four stopped.", "শুনুন স্যার, চার নম্বর মেশিনটি বন্ধ হয়ে গেছে।", "এক্সকিউজ মি স্যার, মেশিন নাম্বার ফোর স্টপড।"),
                    DialogueLine("Supervisor", false, "Thank you for telling me quickly. Did you turn off the switch?", "দ্রুত জানানোর জন্য ধন্যবাদ। তুমি কি সুইচ বন্ধ করেছো?", "থ্যাংক ইউ ফর টেলিং মি কুইকলি। ডিড ইউ টার্ন অফ দ্য সুইচ?"),
                    DialogueLine("Robin", true, "Yes sir, I turned off the main switch for safety.", "জি স্যার, নিরাপত্তার জন্য মেইন সুইচ বন্ধ করেছি।", "ইয়েস স্যার, আই টার্নড অফ দ্য মেইন সুইচ ফর সেফটি।")
                )
            )
        ),
        WorkplacePath(
            id = "hotel",
            titleEn = "Hotel & Restaurant",
            titleBn = "হোটেল ও রেস্টুরেন্ট",
            subtitleBn = "অতিথি আপ্যায়ন, অর্ডার নেওয়া ও ভদ্র ভাষা",
            phrases = listOf(
                VocabItem("wh1", "Welcome, please have a seat.", "স্বাগতম, দয়া করে বসুন।", "ওয়েলকাম, প্লিজ হ্যাভ আ সিট", "Welcome to our restaurant.", "আমাদের রেস্টুরেন্টে স্বাগতম।", "Hospitality"),
                VocabItem("wh2", "Here is the menu.", "এই নিন মেনু।", "হেয়ার ইজ দ্য মেনু", "Would you like water or tea?", "আপনি কি পানি নাকি চা পছন্দ করবেন?", "Hospitality"),
                VocabItem("wh3", "Enjoy your meal.", "খাবার উপভোগ করুন।", "এনজয় ইয়োর মিল", "Thank you, enjoy your meal, sir.", "ধন্যবাদ, খাবার উপভোগ করুন স্যার।", "Hospitality")
            ),
            roleplay = RoleplayScenario(
                id = "rp_hotel",
                titleEn = "Serving a Guest",
                titleBn = "অতিথির অর্ডার নেওয়া",
                category = "Hotel",
                contextBn = "রবিন একজন অতিথির কাছ থেকে ভদ্রভাবে খাবারের অর্ডার নিচ্ছে।",
                lines = listOf(
                    DialogueLine("Robin", true, "Good evening, sir. Welcome! Here is the menu.", "শুভ সন্ধ্যা স্যার। স্বাগতম! এই নিন মেনু।", "গুড ইভিনিং স্যার। ওয়েলকাম! হেয়ার ইজ দ্য মেনু।"),
                    DialogueLine("Guest", false, "Thank you. One chicken biryani and cold water, please.", "ধন্যবাদ। একটি চিকেন বিরিয়ানি আর ঠান্ডা পানি দিন।", "থ্যাংক ইউ। ওয়ান চিকেন বিরিয়ানি অ্যান্ড কোল্ড ওয়াটার, প্লিজ।"),
                    DialogueLine("Robin", true, "Certainly, sir. I will bring it in ten minutes.", "অবশ্যই স্যার। আমি দশ মিনিটের মধ্যে নিয়ে আসছি।", "সার্টেইনলি স্যার। আই উইল ব্রিং ইট ইন টেন মিনিটস।")
                )
            )
        ),
        WorkplacePath(
            id = "cleaning",
            titleEn = "Cleaning & Housekeeping",
            titleBn = "ক্লিনিং ও হাউসকিপিং",
            subtitleBn = "রুম সার্ভিস, কেমিক্যাল নিরাপত্তা ও পরিষ্কার-পরিচ্ছন্নতা",
            phrases = listOf(
                VocabItem("wcl1", "Housekeeping! May I come in?", "হাউসকিপিং! আমি কি আসতে পারি?", "হাউসকিপিং! মে আই কাম ইন?", "Knock twice and say housekeeping.", "দুবার নক করে হাউসকিপিং বলো।", "Housekeeping"),
                VocabItem("wcl2", "I changed the bedsheets.", "আমি বিছানার চাদর বদলেছি।", "আই চেঞ্জড দ্য বেডশিটস", "The room is clean and ready.", "রুমটি পরিষ্কার এবং প্রস্তুত।", "Housekeeping")
            ),
            roleplay = RoleplayScenario(
                id = "rp_clean",
                titleEn = "Entering a Hotel Room",
                titleBn = "হোটেল রুম পরিষ্কারের অনুমতি",
                category = "Cleaning",
                contextBn = "রবিন অতিথির রুম পরিষ্কার করার জন্য অনুমতি চাইছে।",
                lines = listOf(
                    DialogueLine("Robin", true, "Good morning, housekeeping. May I clean your room now?", "সুপ্রভাত, হাউসকিপিং। আমি কি এখন আপনার রুম পরিষ্কার করতে পারি?", "গুড মর্নিং, হাউসকিপিং। মে আই ক্লিন ইয়োর রুম নাউ?"),
                    DialogueLine("Guest", false, "Yes, please change the towels too.", "হ্যাঁ, দয়া করে তোয়ালেগুলোও বদলে দিও।", "ইয়েস, প্লিজ চেঞ্জ দ্য টাওয়েলস টু।"),
                    DialogueLine("Robin", true, "Sure, I will replace them with fresh towels.", "নিশ্চয়ই, আমি পরিষ্কার তোয়ালে দিয়ে দেবো।", "শিওর, আই উইল রিপ্লেস দেম উইথ ফ্রেশ টাওয়েলস।")
                )
            )
        ),
        WorkplacePath(
            id = "driver",
            titleEn = "Drivers & Delivery",
            titleBn = "ড্রাইভার ও ডেলিভারি",
            subtitleBn = "লোকেশন, ট্রাফিক, কাস্টমার কল ও পার্সেল ডেলিভারি",
            phrases = listOf(
                VocabItem("wd1", "Please share your location.", "দয়া করে লোকেশন পাঠান।", "প্লিজ শেয়ার ইয়োর লোকেশন", "I am outside your building.", "আমি আপনার বিল্ডিংয়ের বাইরে আছি।", "Delivery"),
                VocabItem("wd2", "Cash or card?", "নগদ নাকি কার্ড?", "ক্যাশ অর কার্ড?", "Your total bill is forty riyals.", "আপনার মোট বিল চল্লিশ রিয়াল।", "Delivery")
            ),
            roleplay = RoleplayScenario(
                id = "rp_driver",
                titleEn = "Delivery Arrival Call",
                titleBn = "ডেলিভারি পৌঁছে কাস্টমারকে কল",
                category = "Delivery",
                contextBn = "রবিন পার্সেল নিয়ে বিল্ডিংয়ের নিচে দাঁড়িয়ে কাস্টমারকে ফোন করছে।",
                lines = listOf(
                    DialogueLine("Robin", true, "Hello sir, I am your delivery driver. I am outside.", "হ্যালো স্যার, আমি আপনার ডেলিভারি ড্রাইভার। আমি বাইরে আছি।", "হ্যালো স্যার, আই অ্যাম ইয়োর ডেলিভারি ড্রাইভার। আই অ্যাম আউটসাইড।"),
                    DialogueLine("Customer", false, "Okay, please come to apartment 3B.", "ঠিক আছে, দয়া করে ৩বি অ্যাপার্টমেন্টে আসুন।", "ওকে, প্লিজ কাম টু অ্যাপার্টমেন্ট থ্রি-বি।"),
                    DialogueLine("Robin", true, "Thank you, I am coming up now.", "ধন্যবাদ, আমি এখন উপরে আসছি।", "থ্যাংক ইউ, আই অ্যাম কামিং আপ নাউ।")
                )
            )
        ),
        WorkplacePath(
            id = "warehouse",
            titleEn = "Warehouse Workers",
            titleBn = "ওয়্যারহাউস ও স্টোর",
            subtitleBn = "ইনভেন্টরি, লোডিং, স্ক্যানার ও ভারী মালামাল নিরাপত্তা",
            phrases = listOf(
                VocabItem("ww1", "Handle with care.", "সাবধানে নাড়াচাড়া করুন।", "হ্যান্ডেল উইথ কেয়ার", "Glass items—handle with care.", "কাঁচের জিনিস—সাবধানে রাখো।", "Warehouse"),
                VocabItem("ww2", "Load this pallet.", "এই প্যালেটটি লোড করো।", "লোড দিস প্যালেট", "Put heavy boxes at the bottom.", "ভারী বাক্সগুলো নিচে রাখো।", "Warehouse")
            ),
            roleplay = RoleplayScenario(
                id = "rp_warehouse",
                titleEn = "Checking Shipment Count",
                titleBn = "মালপত্র গণনা ও রিপোর্ট",
                category = "Warehouse",
                contextBn = "ডেলিভারি ট্রাক এসেছে—রবিন বক্স গুনে সুপারভাইজারকে বলছে।",
                lines = listOf(
                    DialogueLine("Supervisor", false, "Robin, how many boxes arrived today?", "রবিন, আজ কয়টা বাক্স এসেছে?", "রবিন, হাউ মেনি বক্সেস অ্যারাইভড টুডে?"),
                    DialogueLine("Robin", true, "Fifty boxes arrived, sir. Two are slightly damaged.", "পঞ্চাশটা বাক্স এসেছে স্যার। দুটি সামান্য ক্ষতিগ্রস্ত।", "ফিফটি বক্সেস অ্যারাইভড, স্যার। টু আর স্লাইটলি ড্যামেজড।"),
                    DialogueLine("Supervisor", false, "Good job checking carefully. Keep those two aside.", "সাবধানে দেখার জন্য ধন্যবাদ। ওই দুটি আলাদা রাখো।", "গুড জব চেকিং কেয়ারফুলি। কিপ দোজ টু অ্যাসাইড।")
                )
            )
        ),
        WorkplacePath(
            id = "retail",
            titleEn = "Shop & Retail",
            titleBn = "শপ ও রিটেইল সেলস",
            subtitleBn = "কাস্টমার সাহায্য, দাম বলা ও ক্যাশিয়ার ইংরেজি",
            phrases = listOf(
                VocabItem("wr1", "How can I help you?", "আমি আপনাকে কীভাবে সাহায্য করতে পারি?", "হাউ ক্যান আই হেল্প ইউ?", "Good day! How can I help you?", "শুভ দিন! কীভাবে সাহায্য করতে পারি?", "Retail"),
                VocabItem("wr2", "Here is your receipt.", "এই নিন আপনার রসিদ।", "হেয়ার ইজ ইয়োর রিসিট", "Thank you for shopping with us.", "আমাদের কাছ থেকে কেনাকাটার জন্য ধন্যবাদ।", "Retail")
            ),
            roleplay = RoleplayScenario(
                id = "rp_retail",
                titleEn = "Helping a Shopper",
                titleBn = "ক্রেতাকে সাহায্য করা",
                category = "Retail",
                contextBn = "একজন ক্রেতা দোকানে নির্দিষ্ট সাইজের শার্ট খুঁজছেন।",
                lines = listOf(
                    DialogueLine("Robin", true, "Hello, how can I help you today?", "হ্যালো, আজ আমি আপনাকে কীভাবে সাহায্য করতে পারি?", "হ্যালো, হাউ ক্যান আই হেল্প ইউ টুডে?"),
                    DialogueLine("Customer", false, "Do you have this shirt in large size?", "এই শার্টটি কি লার্জ সাইজে আছে?", "ডু ইউ হ্যাভ দিস শার্ট ইন লার্জ সাইজ?"),
                    DialogueLine("Robin", true, "Yes, please follow me. Here is large size.", "জি আছে, দয়া করে আমার সাথে আসুন। এই যে লার্জ সাইজ।", "ইয়েস, প্লিজ ফলো মি। হেয়ার ইজ লার্জ সাইজ।")
                )
            )
        ),
        WorkplacePath(
            id = "caregiving",
            titleEn = "Caregiving & Service",
            titleBn = "কেয়ারগিভিং ও সেবা",
            subtitleBn = "রোগীর যত্ন, ওষুধের সময় ও সহানুভূতিশীল ভাষা",
            phrases = listOf(
                VocabItem("wcg1", "Time for your medicine.", "আপনার ওষুধের সময় হয়েছে।", "টাইম ফর ইয়োর মেডিসিন", "Please drink water with your medicine.", "ওষুধের সাথে পানি পান করুন।", "Caregiving"),
                VocabItem("wcg2", "Do you feel pain?", "আপনার কি ব্যথা লাগছে?", "ডু ইউ ফিল পেইন?", "Let me call the nurse right away.", "আমি এখনই নার্সকে ডাকছি।", "Caregiving")
            ),
            roleplay = RoleplayScenario(
                id = "rp_care",
                titleEn = "Helping a Patient",
                titleBn = "রোগীর খোঁজখবর নেওয়া",
                category = "Caregiving",
                contextBn = "রবিন যত্ন নিয়ে একজন বয়স্ক রোগীকে ওষুধ দিচ্ছে।",
                lines = listOf(
                    DialogueLine("Robin", true, "Good afternoon, uncle. It is time for your medicine.", "শুভ অপরাহ্ণ আংকেল। আপনার ওষুধের সময় হয়েছে।", "গুড আফটারনুন আংকেল। ইট ইজ টাইম ফর ইয়োর মেডিসিন।"),
                    DialogueLine("Patient", false, "Thank you, Robin. Can I get warm water?", "ধন্যবাদ রবিন। আমি কি হালকা গরম পানি পেতে পারি?", "থ্যাংক ইউ রবিন। ক্যান আই গেট ওয়ার্ম ওয়াটার?"),
                    DialogueLine("Robin", true, "Of course, I will bring warm water now.", "অবশ্যই, আমি এখনই হালকা গরম পানি আনছি।", "অব কোর্স, আই উইল ব্রিং ওয়ার্ম ওয়াটার নাউ।")
                )
            )
        )
    )

    val survivalRoleplays: List<RoleplayScenario> = listOf(
        RoleplayScenario(
            id = "surv_airport",
            titleEn = "Airport & Immigration",
            titleBn = "এয়ারপোর্ট ও ইমিগ্রেশন",
            category = "Travel",
            contextBn = "নতুন দেশে পৌঁছে ইমিগ্রেশন ডেস্কে আত্মবিশ্বাসী কথোপকথন।",
            lines = listOf(
                DialogueLine("Officer", false, "Passport and visa, please.", "পাসপোর্ট ও ভিসা দিন।", "পাসপোর্ট অ্যান্ড ভিসা, প্লিজ।"),
                DialogueLine("Robin", true, "Here is my passport and work visa, sir.", "এই নিন আমার পাসপোর্ট ও কাজের ভিসা স্যার।", "হেয়ার ইজ মাই পাসপোর্ট অ্যান্ড ওয়ার্ক ভিসা, স্যার।"),
                DialogueLine("Officer", false, "Where will you stay?", "আপনি কোথায় থাকবেন?", "হোয়্যার উইল ইউ স্টে?"),
                DialogueLine("Robin", true, "In company accommodation. Here is the address.", "কোম্পানির আবাসনে। এই যে ঠিকানা।", "ইন কোম্পানি অ্যাকোমোডেশন। হেয়ার ইজ দ্য অ্যাড্রেস।")
            )
        ),
        RoleplayScenario(
            id = "surv_hospital",
            titleEn = "Hospital & Emergency",
            titleBn = "হাসপাতাল ও জরুরি চিকিৎসা",
            category = "Emergency",
            contextBn = "জ্বর বা ব্যথা হলে ডাক্তারের সাথে সহজ ইংরেজিতে কথা বলা।",
            lines = listOf(
                DialogueLine("Doctor", false, "Hello Robin, what is the problem today?", "হ্যালো রবিন, আজ কী সমস্যা হয়েছে?", "হ্যালো রবিন, হোয়াট ইজ দ্য প্রবলেম টুডে?"),
                DialogueLine("Robin", true, "Doctor, I have a fever and headache since yesterday.", "ডাক্তার, গতকাল থেকে আমার জ্বর ও মাথাব্যথা।", "ডক্টর, আই হ্যাভ আ ফিভার অ্যান্ড হেডেক সিন্স ইয়েস্টারডে।"),
                DialogueLine("Doctor", false, "Take this medicine after meals for three days.", "তিন দিন খাবারের পর এই ওষুধটি খাবে।", "টেক দিস মেডিসিন আফটার মিলস ফর থ্রি ডেজ।")
            )
        ),
        RoleplayScenario(
            id = "surv_salary",
            titleEn = "Asking About Salary & Overtime",
            titleBn = "বেতন ও ওভারটাইম সম্পর্কে কথা",
            category = "Salary",
            contextBn = "এইচআর বা ম্যানেজারের সাথে ভদ্রভাবে বেতন ও ওভারটাইম জিজ্ঞাসা।",
            lines = listOf(
                DialogueLine("Robin", true, "Excuse me sir, may I ask about this month's overtime?", "শুনুন স্যার, আমি কি এই মাসের ওভারটাইম সম্পর্কে জানতে পারি?", "এক্সকিউজ মি স্যার, মে আই আস্ক অ্যাবাউট দিস মান্থস ওভারটাইম?"),
                DialogueLine("Manager", false, "Sure, we will pay overtime on the fifth of next month.", "অবশ্যই, আগামী মাসের ৫ তারিখে ওভারটাইম দেওয়া হবে।", "শিওর, উই উইল পে ওভারটাইম অন দ্য ফিফথ অব নেক্সট মান্থ।"),
                DialogueLine("Robin", true, "Thank you very much, sir. I understand.", "অনেক ধন্যবাদ স্যার। আমি বুঝতে পেরেছি।", "থ্যাংক ইউ ভেরি মাচ, স্যার। আই আন্ডারস্ট্যান্ড।")
            )
        )
    )
}
