package com.hari.hiretrack.pages;

import org.openqa.selenium.WebDriver;

public class ChatbotPage extends BasePage {
    public ChatbotPage(WebDriver driver) { super(driver); }

    public void open() { goTo("nav-assistant"); }

    public String ask(String message) {
        type("chat-input", message);
        click("chat-send");
        return visible("chat-messages").getText();
    }
}

