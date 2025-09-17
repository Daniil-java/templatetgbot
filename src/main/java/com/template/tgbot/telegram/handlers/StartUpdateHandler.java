package com.template.tgbot.telegram.handlers;

import com.template.tgbot.entities.TelegramUser;
import com.template.tgbot.services.TelegramService;
import com.template.tgbot.telegram.utils.Command;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
@RequiredArgsConstructor
public class StartUpdateHandler implements UpdateHandler {

    private static final String START_MESSAGE = "Приветствие";
    private final TelegramService telegramService;

    @Override
    public void handle(Update update, TelegramUser telegramUser) {
        telegramService.sendReturnedMessage(update.getMessage().getChatId(), START_MESSAGE);
    }

    @Override
    public String getHandlerListName() {
        return Command.START.getCommandText();
    }
}
