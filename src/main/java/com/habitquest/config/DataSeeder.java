
package com.habitquest.config;

import com.habitquest.model.*;
import com.habitquest.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final MissionCategoryRepository categoryRepository;
    private final AchievementRepository achievementRepository;
    private final RewardRepository rewardRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) {
        // Seed only if database is empty
        if (userRepository.count() == 0) {
            seedUsers();
            seedCategories();
            seedAchievements();
            seedRewards();
        }
    }
    
    private void seedUsers() {
        User admin = User.builder()
            .name("Admin User")
            .email("admin@habitquest.com")
            .password(passwordEncoder.encode("admin123"))
            .points(0)
            .level(1)
            .experience(0)
            .isAdmin(true)
            .build();
        
        User testUser = User.builder()
            .name("João Silva")
            .email("joao@test.com")
            .password(passwordEncoder.encode("senha123"))
            .points(0)
            .level(1)
            .experience(0)
            .isAdmin(false)
            .build();
        
        userRepository.saveAll(Arrays.asList(admin, testUser));
        System.out.println("✅ Usuários criados: admin@habitquest.com / joao@test.com");
    }
    
    private void seedCategories() {
        List<MissionCategory> categories = Arrays.asList(
            MissionCategory.builder()
                .name("Saúde")
                .description("Hábitos relacionados à saúde física e mental")
                .icon("🏥")
                .color("#ef4444")
                .build(),
            MissionCategory.builder()
                .name("Produtividade")
                .description("Hábitos de trabalho e organização")
                .icon("⚡")
                .color("#3b82f6")
                .build(),
            MissionCategory.builder()
                .name("Exercícios")
                .description("Atividades físicas e esportivas")
                .icon("💪")
                .color("#10b981")
                .build(),
            MissionCategory.builder()
                .name("Aprendizado")
                .description("Estudo e desenvolvimento pessoal")
                .icon("📚")
                .color("#f59e0b")
                .build(),
            MissionCategory.builder()
                .name("Bem-estar")
                .description("Autocuidado e qualidade de vida")
                .icon("🧘")
                .color("#8b5cf6")
                .build()
        );
        
        categoryRepository.saveAll(categories);
        System.out.println("✅ Categorias de missões criadas: " + categories.size());
    }
    
    private void seedAchievements() {
        List<Achievement> achievements = Arrays.asList(
            Achievement.builder()
                .title("Primeiro Passo")
                .description("Complete sua primeira missão")
                .icon("🎯")
                .requirement("missions_count")
                .threshold(1)
                .points(10)
                .build(),
            Achievement.builder()
                .title("Consistente")
                .description("Complete 10 missões")
                .icon("🔥")
                .requirement("missions_count")
                .threshold(10)
                .points(50)
                .build(),
            Achievement.builder()
                .title("Dedicado")
                .description("Complete 50 missões")
                .icon("⭐")
                .requirement("missions_count")
                .threshold(50)
                .points(100)
                .build(),
            Achievement.builder()
                .title("Mestre dos Hábitos")
                .description("Complete 100 missões")
                .icon("👑")
                .requirement("missions_count")
                .threshold(100)
                .points(250)
                .build(),
            Achievement.builder()
                .title("Iniciante")
                .description("Acumule 100 pontos")
                .icon("💰")
                .requirement("points_total")
                .threshold(100)
                .points(25)
                .build(),
            Achievement.builder()
                .title("Colecionador")
                .description("Acumule 500 pontos")
                .icon("💎")
                .requirement("points_total")
                .threshold(500)
                .points(75)
                .build(),
            Achievement.builder()
                .title("Milionário")
                .description("Acumule 1000 pontos")
                .icon("🏆")
                .requirement("points_total")
                .threshold(1000)
                .points(150)
                .build(),
            Achievement.builder()
                .title("Primeira Recompensa")
                .description("Resgate sua primeira recompensa")
                .icon("🎁")
                .requirement("redemptions_count")
                .threshold(1)
                .points(15)
                .build(),
            Achievement.builder()
                .title("Comprador Frequente")
                .description("Resgate 5 recompensas")
                .icon("🛍️")
                .requirement("redemptions_count")
                .threshold(5)
                .points(50)
                .build(),
            Achievement.builder()
                .title("VIP")
                .description("Resgate 10 recompensas")
                .icon("💳")
                .requirement("redemptions_count")
                .threshold(10)
                .points(100)
                .build()
        );
        
        achievementRepository.saveAll(achievements);
        System.out.println("✅ Conquistas criadas: " + achievements.size());
    }
    
    private void seedRewards() {
        List<Reward> rewards = Arrays.asList(
            Reward.builder()
                .title("Vale Café Starbucks")
                .description("Voucher de R$ 20 para usar no Starbucks")
                .pointsCost(150)
                .category("Alimentação")
                .imageUrl("/images/rewards/starbucks.jpg")
                .stock(50)
                .isAvailable(true)
                .build(),
            Reward.builder()
                .title("Desconto 10% em Livros")
                .description("Cupom de 10% de desconto na Amazon")
                .pointsCost(100)
                .category("Educação")
                .imageUrl("/images/rewards/books.jpg")
                .stock(null)
                .isAvailable(true)
                .build(),
            Reward.builder()
                .title("1 Mês Netflix")
                .description("Assinatura de 1 mês do Netflix")
                .pointsCost(300)
                .category("Entretenimento")
                .imageUrl("/images/rewards/netflix.jpg")
                .stock(20)
                .isAvailable(true)
                .build(),
            Reward.builder()
                .title("Vale Uber R$ 30")
                .description("Crédito de R$ 30 para usar no Uber")
                .pointsCost(200)
                .category("Transporte")
                .imageUrl("/images/rewards/uber.jpg")
                .stock(30)
                .isAvailable(true)
                .build(),
            Reward.builder()
                .title("Fone de Ouvido Bluetooth")
                .description("Fone de ouvido sem fio de alta qualidade")
                .pointsCost(500)
                .category("Eletrônicos")
                .imageUrl("/images/rewards/headphones.jpg")
                .stock(10)
                .isAvailable(true)
                .build(),
            Reward.builder()
                .title("Kit Academia")
                .description("Garrafa de água + toalha esportiva")
                .pointsCost(250)
                .category("Saúde")
                .imageUrl("/images/rewards/gym-kit.jpg")
                .stock(15)
                .isAvailable(true)
                .build()
        );
        
        rewardRepository.saveAll(rewards);
        System.out.println("✅ Recompensas criadas: " + rewards.size());
    }
}
