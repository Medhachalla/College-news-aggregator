package com.cbit.aggregator.config;

import com.cbit.aggregator.model.*;
import com.cbit.aggregator.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

@Configuration
public class DataSeeder {

    @Bean
    @ConditionalOnProperty(name = "app.seed", havingValue = "true")
    CommandLineRunner seed(
            UserRepository users,
            ClubRepository clubs,
            PostRepository posts,
            AlumniRepository alumni,
            PasswordEncoder passwordEncoder // ensure a PasswordEncoder bean exists in your security config
    ) {
        return args -> {
            // USERS
            if (users.count() == 0) {
                User admin = new User();
                admin.setEmail("admin@cbit.edu");
                admin.setName("Admin");
                admin.setPasswordHash(passwordEncoder.encode("adminpass"));
                admin.setRoles(Set.of(Role.ADMIN, Role.CONTRIBUTOR));
                users.save(admin);

                User bob = new User();
                bob.setEmail("bob@cbit.edu");
                bob.setName("Bob Contributor");
                bob.setPasswordHash(passwordEncoder.encode("contrib123"));
                bob.setRoles(Set.of(Role.USER, Role.CONTRIBUTOR));
                users.save(bob);
            }

            // CLUBS
            if (clubs.count() == 0) {
                // Technical Clubs
                Club robotics = new Club();
                robotics.setName("Robotics Club");
                robotics.setDescription("Building robots and automation systems. We participate in national competitions and build innovative projects.");
                robotics.setCoreMembers(List.of("bob@cbit.edu", "alice@cbit.edu"));
                robotics.setCategories(List.of("tech","robotics","engineering"));
                clubs.save(robotics);

                Club coding = new Club();
                coding.setName("Coding Club");
                coding.setDescription("Programming, algorithms, and software development. We organize hackathons and coding competitions.");
                coding.setCoreMembers(List.of("charlie@cbit.edu", "diana@cbit.edu"));
                coding.setCategories(List.of("tech","programming","software"));
                clubs.save(coding);

                Club ai = new Club();
                ai.setName("AI & ML Club");
                ai.setDescription("Artificial Intelligence and Machine Learning research and projects.");
                ai.setCoreMembers(List.of("eve@cbit.edu", "frank@cbit.edu"));
                ai.setCategories(List.of("tech","ai","machine-learning"));
                clubs.save(ai);

                // Cultural Clubs
                Club drama = new Club();
                drama.setName("Drama Club");
                drama.setDescription("Theater, acting, and performing arts. We stage plays and cultural events.");
                drama.setCoreMembers(List.of("grace@cbit.edu", "henry@cbit.edu"));
                drama.setCategories(List.of("arts","culture","performing"));
                clubs.save(drama);

                Club music = new Club();
                music.setName("Music Club");
                music.setDescription("Musical performances, bands, and cultural events.");
                music.setCoreMembers(List.of("iris@cbit.edu", "jack@cbit.edu"));
                music.setCategories(List.of("arts","music","culture"));
                clubs.save(music);

                Club photography = new Club();
                photography.setName("Photography Club");
                photography.setDescription("Photography, videography, and visual arts.");
                photography.setCoreMembers(List.of("kate@cbit.edu", "leo@cbit.edu"));
                photography.setCategories(List.of("arts","photography","visual"));
                clubs.save(photography);

                // Sports Clubs
                Club cricket = new Club();
                cricket.setName("Cricket Club");
                cricket.setDescription("Cricket team and tournaments. We participate in inter-college competitions.");
                cricket.setCoreMembers(List.of("mike@cbit.edu", "nina@cbit.edu"));
                cricket.setCategories(List.of("sports","cricket","athletics"));
                clubs.save(cricket);

                Club football = new Club();
                football.setName("Football Club");
                football.setDescription("Football team and matches. Regular practice sessions and tournaments.");
                football.setCoreMembers(List.of("oscar@cbit.edu", "penny@cbit.edu"));
                football.setCategories(List.of("sports","football","athletics"));
                clubs.save(football);

                // Academic Clubs
                Club debate = new Club();
                debate.setName("Debate Society");
                debate.setDescription("Debating, public speaking, and critical thinking. We participate in national debate competitions.");
                debate.setCoreMembers(List.of("quinn@cbit.edu", "rachel@cbit.edu"));
                debate.setCategories(List.of("academic","debate","public-speaking"));
                clubs.save(debate);

                Club quiz = new Club();
                quiz.setName("Quiz Club");
                quiz.setDescription("Quiz competitions, trivia, and knowledge sharing.");
                quiz.setCoreMembers(List.of("sam@cbit.edu", "tina@cbit.edu"));
                quiz.setCategories(List.of("academic","quiz","knowledge"));
                clubs.save(quiz);
            }

            // ALUMNI PROFILES
            if (alumni.count() == 0) {
                AlumniProfile alumni1 = new AlumniProfile();
                alumni1.setName("Dr. Sarah Johnson");
                alumni1.setBatch("2015");
                alumni1.setCompany("Google");
            //    alumni1.setDomains("Machine Learning, AI Research");
                alumni1.setBio("Senior Research Scientist at Google AI. PhD in Computer Science from Stanford. Published 20+ papers in top-tier conferences.");
                alumni1.setContact("sarah.johnson@google.com");
                alumni.save(alumni1);

                AlumniProfile alumni2 = new AlumniProfile();
                alumni2.setName("Rajesh Kumar");
                alumni2.setBatch("2018");
                alumni2.setCompany("Microsoft");
            //    alumni2.setDomains("Cloud Computing, Azure");
                alumni2.setBio("Senior Software Engineer at Microsoft Azure. Expert in distributed systems and cloud architecture. Led multiple high-scale projects.");
                alumni2.setContact("rajesh.kumar@microsoft.com");
                alumni.save(alumni2);

                AlumniProfile alumni3 = new AlumniProfile();
                alumni3.setName("Priya Sharma");
                alumni3.setBatch("2017");
                alumni3.setCompany("Amazon");
            //    alumni3.setDomains("Data Science, Analytics");
                alumni3.setBio("Principal Data Scientist at Amazon. Specialized in recommendation systems and big data analytics. Mentor to junior data scientists.");
                alumni3.setContact("priya.sharma@amazon.com");
                alumni.save(alumni3);

                AlumniProfile alumni4 = new AlumniProfile();
                alumni4.setName("Amit Patel");
                alumni4.setBatch("2016");
                alumni4.setCompany("Netflix");
            //    alumni4.setDomains("Backend Engineering, Streaming");
                alumni4.setBio("Staff Software Engineer at Netflix. Expert in microservices architecture and real-time streaming systems. Contributed to Netflix's global infrastructure.");
                alumni4.setContact("amit.patel@netflix.com");
                alumni.save(alumni4);

                AlumniProfile alumni5 = new AlumniProfile();
                alumni5.setName("Dr. Neha Gupta");
                alumni5.setBatch("2014");
                alumni5.setCompany("Tesla");
            //    alumni5.setDomains("Autonomous Vehicles, Computer Vision");
                alumni5.setBio("Senior Autopilot Engineer at Tesla. PhD in Robotics. Leading research in autonomous vehicle perception systems.");
                alumni5.setContact("neha.gupta@tesla.com");
                alumni.save(alumni5);

                AlumniProfile alumni6 = new AlumniProfile();
                alumni6.setName("Vikram Singh");
                alumni6.setBatch("2019");
                alumni6.setCompany("Uber");
            //    alumni6.setDomains("Mobile Development, iOS/Android");
                alumni6.setBio("Senior Mobile Engineer at Uber. Expert in iOS and Android development. Led the development of Uber's driver app.");
                alumni6.setContact("vikram.singh@uber.com");
                alumni.save(alumni6);

                AlumniProfile alumni7 = new AlumniProfile();
                alumni7.setName("Dr. Ananya Reddy");
                alumni7.setBatch("2013");
                alumni7.setCompany("Meta (Facebook)");
            //    alumni7.setDomains("Virtual Reality, AR/VR");
                alumni7.setBio("Research Scientist at Meta Reality Labs. PhD in Computer Graphics. Working on next-generation VR and AR technologies.");
                alumni7.setContact("ananya.reddy@meta.com");
                alumni.save(alumni7);

                AlumniProfile alumni8 = new AlumniProfile();
                alumni8.setName("Suresh Kumar");
                alumni8.setBatch("2020");
                alumni8.setCompany("Flipkart");
            //    alumni8.setDomains("E-commerce, Full Stack Development");
                alumni8.setBio("Senior Software Engineer at Flipkart. Expert in e-commerce platforms and payment systems. Led the development of Flipkart's checkout system.");
                alumni8.setContact("suresh.kumar@flipkart.com");
                alumni.save(alumni8);
            }

            // POSTS
            if (posts.count() == 0) {
                // Sample user posts
                Post welcome = new Post();
                welcome.setTitle("Welcome to CBIT Tribune");
                welcome.setBody("This is a sample post created by the seeder. Welcome to our news aggregator platform!");
                welcome.setFromScraper(false);
                welcome.setAuthorUserId("admin@cbit.edu");
                posts.save(welcome);

                Post roboticsPost = new Post();
                roboticsPost.setTitle("Robotics Club Workshop - Arduino Basics");
                roboticsPost.setBody("Join us for an exciting Arduino workshop this Saturday. Learn the basics of microcontrollers and build your first robot!");
                roboticsPost.setFromScraper(false);
                roboticsPost.setAuthorUserId("bob@cbit.edu");
                roboticsPost.setTags(List.of("workshop", "arduino", "robotics"));
                posts.save(roboticsPost);

                Post codingPost = new Post();
                codingPost.setTitle("Coding Club Hackathon 2024");
                codingPost.setBody("Annual coding hackathon is here! 24-hour coding competition with amazing prizes. Register now!");
                codingPost.setFromScraper(false);
                codingPost.setAuthorUserId("charlie@cbit.edu");
                codingPost.setTags(List.of("hackathon", "coding", "competition"));
                posts.save(codingPost);

                Post dramaPost = new Post();
                dramaPost.setTitle("Drama Club Auditions - Shakespeare's Hamlet");
                dramaPost.setBody("Auditions for our upcoming production of Hamlet are open. All students welcome to try out!");
                dramaPost.setFromScraper(false);
                dramaPost.setAuthorUserId("grace@cbit.edu");
                dramaPost.setTags(List.of("auditions", "drama", "shakespeare"));
                posts.save(dramaPost);

                // Sample scraped posts (these would normally come from the scraper)
                Post scrapedPost1 = new Post();
                scrapedPost1.setTitle("CBIT Announces New AI Research Center");
                scrapedPost1.setBody("CBIT has announced the opening of a new AI research center with state-of-the-art facilities for machine learning research.");
                scrapedPost1.setFromScraper(true);
                scrapedPost1.setSourceUrl("https://www.cbit.ac.in/news/ai-research-center");
                scrapedPost1.setTags(List.of("ai", "research", "announcement"));
                posts.save(scrapedPost1);

                Post scrapedPost2 = new Post();
                scrapedPost2.setTitle("CBIT Cricket Team Wins Inter-College Championship");
                scrapedPost2.setBody("Congratulations to our cricket team for winning the inter-college championship! Outstanding performance by all players.");
                scrapedPost2.setFromScraper(true);
                scrapedPost2.setSourceUrl("https://www.cbit.ac.in/sports/cricket-championship");
                scrapedPost2.setTags(List.of("cricket", "championship", "sports"));
                posts.save(scrapedPost2);
            }
        };
    }
}
