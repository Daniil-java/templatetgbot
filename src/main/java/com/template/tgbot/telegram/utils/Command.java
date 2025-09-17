package com.template.tgbot.telegram.utils;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum Command {
    START("/start"),
    GENERAL("/general"),
    GENERATE("/generate")
    ;

    private final String commandText;
}
