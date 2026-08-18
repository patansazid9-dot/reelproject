package com.hackaton.algorithmknows.engine;

import com.hackaton.algorithmknows.models.InteractionItem;
import com.hackaton.algorithmknows.models.InterestEvolutionStep;
import com.hackaton.algorithmknows.models.InterestProfile;
import com.hackaton.algorithmknows.models.Recommendation;
import com.hackaton.algorithmknows.models.RejectedRecommendation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecommendationEngine {

    public static List<InteractionItem> getSeedReels() {
        List<InteractionItem> list = new ArrayList<>();

        list.add(new InteractionItem(
                "reel_1",
                "Java Developers When NullPointerException Appears",
                "@DevHumorCentral",
                "That classic feeling when your production build throws a NPE at 5 PM on a Friday! 😅 #Java #CodingMeme",
                "When you test locally it works fine, but in production: NullPointerException!",
                "Programming Meme",
                Arrays.asList("Java", "Programming", "Software Development", "Debugging"),
                25, 95.0, true, false, false, 1,
                88.5, 75.0, 15.0, 0, "/assets/videos/programming.mp4"
        ));

        list.add(new InteractionItem(
                "reel_2",
                "A Day in the Life of a Software Engineer",
                "@CodeWithAlex",
                "From morning standups to architectural review and code reviews. Here is what engineering actually looks like!",
                "Morning standup meeting at 9:30 AM, pair programming on backend services, reviewing pull requests.",
                "Career",
                Arrays.asList("Software Engineering", "Career", "Developer Life", "Backend"),
                45, 91.0, true, true, true, 0,
                92.0, 85.0, 10.0, 0, "/assets/videos/career.mp4"
        ));

        list.add(new InteractionItem(
                "reel_3",
                "Coding Interview Expectations vs Reality",
                "@AlgoWizard",
                "Expectation: Solve complex dynamic programming. Reality: Invert a binary tree and talk about time complexity!",
                "Interviewer: Can you optimize this solution? Candidate: Let me use a HashMap to bring it down to O(N)!",
                "Programming Meme",
                Arrays.asList("DSA", "Coding Interview", "Software Engineering", "Algorithms"),
                30, 98.0, true, true, true, 2,
                96.5, 80.0, 12.0, 0, "/assets/videos/dsa.mp4"
        ));

        list.add(new InteractionItem(
                "reel_4",
                "MacBook vs Windows Laptop for Developers",
                "@TechSetupDaily",
                "Comparing M3 Max MacBook Pro vs ThinkPad P1 for software development workflows and Docker performance.",
                "If you work with Unix tools and Docker, Apple Silicon has a huge advantage in thermal efficiency.",
                "Hardware",
                Arrays.asList("Laptop", "Developer Setup", "Hardware", "Operating Systems"),
                60, 84.0, true, false, false, 0,
                78.0, 88.0, 20.0, 0, "/assets/videos/hardware.mp4"
        ));

        list.add(new InteractionItem(
                "reel_5",
                "What Actually Happens Inside ChatGPT?",
                "@AIExplained",
                "Deep dive into Transformer architecture, self-attention mechanisms, and how next-token prediction works.",
                "Transformers process tokens in parallel using positional encoding and multi-head attention weights.",
                "AI",
                Arrays.asList("LLM", "AI", "Machine Learning", "Deep Learning"),
                55, 87.0, true, true, false, 1,
                89.0, 94.0, 18.0, 0, "/assets/videos/ai.mp4"
        ));

        list.add(new InteractionItem(
                "reel_6",
                "10 AI Tools That Will Get You a Job in 24 Hours! 🚀🔥",
                "@TechHypeGuru",
                "GUARANTEED ₹50L JOB using these secret AI tools! Developers are becoming obsolete! Click link in bio now!",
                "If you are not using these 10 secret AI prompt templates, you will lose your coding job tomorrow!",
                "Career Hype",
                Arrays.asList("AI", "Career", "Prompt Engineering", "Money"),
                40, 45.0, false, false, false, 0,
                25.0, 35.0, 92.0, 0, "/assets/videos/ai.mp4"
        ));

        list.add(new InteractionItem(
                "reel_7",
                "How HashMaps Work Under the Hood",
                "@DeepCoreCS",
                "Buckets, hashing functions, collision resolution with linked lists and red-black trees in Java & C++.",
                "When you put a key in a HashMap, hashCode computes an index. On collision, LinkedList turns into Red-Black Tree.",
                "DSA",
                Arrays.asList("Data Structures", "Algorithms", "Java", "Backend Development"),
                50, 94.0, true, true, true, 1,
                95.0, 96.0, 5.0, 0, "/assets/videos/dsa.mp4"
        ));

        list.add(new InteractionItem(
                "reel_8",
                "Why Netflix Doesn't Store Everything on One Server",
                "@SystemDesignMaster",
                "High Availability, CDN Edge caching, microservices, and database sharding explained simply!",
                "Netflix uses AWS microservices for control plane metadata and Open Connect CDN appliances.",
                "System Design",
                Arrays.asList("HLD", "Distributed Systems", "Cloud", "Scalability", "System Design"),
                58, 89.0, true, true, true, 1,
                93.0, 95.0, 8.0, 0, "/assets/videos/system.mp4"
        ));

        return list;
    }

    public static InterestProfile getInterestProfile() {
        Map<String, Integer> domainScores = new HashMap<>();
        domainScores.put("Data Structures & Algorithms", 92);
        domainScores.put("System Design", 88);
        domainScores.put("AI & LLMs", 84);
        domainScores.put("Hardware & Setup", 78);
        domainScores.put("Operating Systems", 75);

        return new InterestProfile(
                "Software Engineering / Technology",
                Arrays.asList("DSA", "System Design", "AI & LLMs"),
                Arrays.asList("System Architecture", "Low-Level Performance"),
                "High",
                "High",
                Arrays.asList(
                        "High completion rate (95%) across programming content",
                        "Saved reel: 'A Day in the Life of a Software Engineer'",
                        "Replayed 2x: 'Coding Interview Expectations vs Reality'",
                        "Multi-reel pattern: Java meme inferred as broad Technology interest"
                ),
                0.94,
                domainScores
        );
    }

    public static List<Recommendation> getRecommendations() {
        List<InteractionItem> reels = getSeedReels();
        List<Recommendation> recs = new ArrayList<>();

        recs.add(new Recommendation(
                "rec_1",
                reels.get(6), // How HashMaps Work
                "DSA",
                "Intermediate",
                94, 96, 96, 5,
                "Your interactions suggest a strong Technology interest. This Reel ('How HashMaps Work Under the Hood') deepens that interest by connecting your familiarity with foundational DSA."
        ));

        recs.add(new Recommendation(
                "rec_2",
                reels.get(7), // Netflix System Design
                "System Design",
                "Advanced",
                88, 95, 95, 8,
                "Connects your software engineering interest to real-world distributed system architectures used by Netflix."
        ));

        recs.add(new Recommendation(
                "rec_3",
                reels.get(4), // ChatGPT Transformer
                "AI & LLMs",
                "Intermediate",
                84, 94, 94, 18,
                "Explains LLM attention mechanisms technically without relying on clickbait hype."
        ));

        return recs;
    }

    public static List<RejectedRecommendation> getRejectedRecommendations() {
        List<InteractionItem> reels = getSeedReels();
        List<RejectedRecommendation> rejected = new ArrayList<>();

        rejected.add(new RejectedRecommendation(
                reels.get(5), // 10 AI Tools Hype
                92, 35,
                "REJECTED: High Hype Penalty (92%) and low educational value (35%). The system detected exaggerated clickbait claims ('GUARANTEED ₹50L JOB') and penalized it."
        ));

        return rejected;
    }

    public static List<InterestEvolutionStep> getEvolutionTimeline() {
        List<InterestEvolutionStep> steps = new ArrayList<>();

        steps.add(new InterestEvolutionStep(
                "Day 1", "Surface Consumption",
                Arrays.asList("Programming Memes"),
                "Humor & Entertainment",
                "Java Developers When NullPointerException Appears"
        ));

        steps.add(new InterestEvolutionStep(
                "Day 3", "Language Familiarity",
                Arrays.asList("Java", "Coding Interview Memes"),
                "Programming",
                "Coding Interview Expectations vs Reality"
        ));

        steps.add(new InterestEvolutionStep(
                "Day 5", "Latent Interest Discovery",
                Arrays.asList("Software Engineering", "Developer Career"),
                "Software Engineering",
                "A Day in the Life of a Software Engineer"
        ));

        steps.add(new InterestEvolutionStep(
                "Day 7", "Foundational CS & DSA",
                Arrays.asList("DSA", "Data Structures", "Java Internals"),
                "DSA & Algorithms",
                "How HashMaps Work Under the Hood"
        ));

        steps.add(new InterestEvolutionStep(
                "Day 10", "Scalable Engineering & Systems",
                Arrays.asList("Software Engineering", "System Design", "Distributed Systems"),
                "System Design & Architecture",
                "Why Netflix Doesn't Store Everything on One Server"
        ));

        return steps;
    }
}
