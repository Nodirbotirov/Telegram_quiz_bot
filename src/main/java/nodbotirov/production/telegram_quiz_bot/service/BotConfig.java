package nodbotirov.production.telegram_quiz_bot.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class BotConfig {
    private final QuizBot quizBot;

    public BotConfig(QuizBot quizBot) {
        this.quizBot = quizBot;
    }


    @Bean
    public TelegramBotsApi telegramBotsApi() throws Exception {
        TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
        botsApi.registerBot(quizBot);
        return botsApi;
    }
}
