package com.healthadvisor.service;

import com.healthadvisor.model.Advice;
import com.healthadvisor.repository.AdviceRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdviceService {

        private final AdviceRepository adviceRepository;

        @Autowired
        public AdviceService(AdviceRepository adviceRepository) {
                this.adviceRepository = adviceRepository;
        }

        @PostConstruct
        public void initData() {
                if (adviceRepository.count() == 0) {
                        adviceRepository.saveAll(List.of(
                                        new Advice("apple", "An apple a day keeps the doctor away."),
                                        new Advice("exercise",
                                                        "Engage in regular physical activity for at least 30 minutes most days."),
                                        new Advice("water",
                                                        "Stay hydrated by drinking plenty of water throughout the day. Warm water in the morning is also beneficial."),
                                        new Advice("sleep",
                                                        "Aim for 7-8 hours of quality sleep per night and establish a consistent routine."),
                                        new Advice("stress",
                                                        "Practice mindfulness, meditation, or take short breaks to manage stress."),
                                        new Advice("diet",
                                                        "Eat a balanced diet with a variety of fruits, vegetables, legumes, and whole grains."),
                                        new Advice("sugar",
                                                        "Reduce intake of sugar and sweetened beverages to improve energy and dental health."),
                                        new Advice("salt",
                                                        "Limit salt intake to less than 5g per day to help prevent high blood pressure."),
                                        new Advice("sitting",
                                                        "Take frequent breaks from sitting; get up and move around for 5 minutes every hour."),
                                        new Advice("stretching",
                                                        "Incorporate daily stretching, especially for wrists and neck, to prevent RSI."),
                                        new Advice("screens",
                                                        "Avoid screens for at least an hour before bedtime to improve sleep quality."),
                                        new Advice("posture",
                                                        "Maintain correct ergonomics and posture at your workstation to avoid back and neck pain."),
                                        new Advice("fruit",
                                                        "Consume at least five portions of fruits and vegetables daily."),
                                        new Advice("vegetable",
                                                        "Vegetables are rich in vitamins and minerals; aim for variety in your meals."),
                                        new Advice("mental",
                                                        "Step away from work to refresh your mind; consider meditation for anxiety."),
                                        new Advice("alcohol",
                                                        "Limit alcohol consumption to reduce risks to the liver and heart."),
                                        new Advice("smoking",
                                                        "Quitting smoking significantly reduces the risk of lung and heart disease."),
                                        new Advice("coffee",
                                                        "Moderate coffee intake can improve focus, but avoid it late in the day."),
                                        new Advice("breakfast",
                                                        "Eat a protein-rich breakfast to stabilize blood sugar levels."),
                                        new Advice("fasting",
                                                        "Intermittent fasting may help with weight management, but consult a pro first."),
                                        new Advice("fiber",
                                                        "Include high-fiber foods like oats and beans for better digestion."),
                                        new Advice("probiotics",
                                                        "Yogurt and fermented foods support a healthy gut microbiome."),
                                        new Advice("vitamin d",
                                                        "Get 15 mins of midday sunlight for natural Vitamin D production."),
                                        new Advice("iron",
                                                        "Spinach and lentils are great plant-based sources of iron."),
                                        new Advice("calcium",
                                                        "Dairy and leafy greens are essential for bone strength."),
                                        new Advice("omega 3", "Fatty fish and walnuts are great for brain health."),
                                        new Advice("protein", "Lean meats and tofu are essential for muscle repair."),
                                        new Advice("carbs",
                                                        "Choose complex carbs like brown rice over refined white flour."),
                                        new Advice("nuts",
                                                        "A handful of raw nuts daily provides healthy fats and minerals."),
                                        new Advice("seeds", "Chia and flax seeds are packed with nutrients and fiber."),
                                        new Advice("hydration",
                                                        "The best indicator of hydration is light-colored urine."),
                                        new Advice("tea", "Green tea is rich in antioxidants that protect your cells."),
                                        new Advice("berries",
                                                        "Blueberries and strawberries are anti-inflammatory powerhouses."),
                                        new Advice("avocado",
                                                        "Rich in monounsaturated fats that are good for your heart."),
                                        new Advice("garlic",
                                                        "Contains allicin, which supports a healthy immune system."),
                                        new Advice("ginger", "Great for digestion and reducing nausea."),
                                        new Advice("turmeric",
                                                        "A natural anti-inflammatory agent; best with black pepper."),
                                        new Advice("eyes", "Follow the 20-20-20 rule to reduce digital eye strain."),
                                        new Advice("teeth",
                                                        "Brush twice and floss daily to prevent systemic inflammation."),
                                        new Advice("skin",
                                                        "Daily sunscreen is the best defense against aging and skin cancer."),
                                        new Advice("sun",
                                                        "Avoid peak sun (10am-4pm) to prevent burns and long-term damage."),
                                        new Advice("walking",
                                                        "Walking 10,000 steps daily improves cardiovascular health."),
                                        new Advice("strength",
                                                        "Weight training twice a week prevents muscle loss as you age."),
                                        new Advice("yoga", "Great for flexibility, balance, and stress relief."),
                                        new Advice("cardio",
                                                        "Running or swimming for 20 mins daily keeps your heart strong."),
                                        new Advice("stairs",
                                                        "Take the stairs instead of the elevator for easy calorie burning."),
                                        new Advice("cycling", "An excellent low-impact way to improve leg strength."),
                                        new Advice("swimming",
                                                        "The perfect full-body workout with zero impact on joints."),
                                        new Advice("meditation",
                                                        "Just 10 mins daily can lower cortisol and improve focus."),
                                        new Advice("breathing",
                                                        "Deep belly breathing instantly calms the nervous system."),
                                        new Advice("gratitude",
                                                        "Writing down 3 things you're grateful for boosts overall mood."),
                                        new Advice("social",
                                                        "Strong social connections are linked to a longer, healthier life."),
                                        new Advice("nature",
                                                        "Spending time in the forest (Shinrin-yoku) lowers blood pressure."),
                                        new Advice("vaccine",
                                                        "Keep your vaccinations up to date to protect yourself and others."),
                                        new Advice("checkup",
                                                        "Annual physicals can catch issues before they become serious.")));
                }
        }

        public String getAdvice(String query) {
                if (query == null || query.trim().isEmpty()) {
                        return "General Health Tip: Stay hydrated, eat balanced meals, and move regularly.";
                }

                return adviceRepository.findByKeywordIgnoreCase(query.trim())
                                .map(Advice::getMessage)
                                .orElse("General Health Tip by Default: Valid keywords include apple, diet, exercise, water, sleep, stress, sitting, stretching, screens, posture, fruit, vegetable, and mental.");
        }
}
