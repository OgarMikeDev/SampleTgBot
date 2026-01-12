import com.fasterxml.jackson.databind.ObjectMapper;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.io.FileWriter;

public class Bot extends TelegramLongPollingBot {
    /*
    TODO
     В метод onUpdateReceived(Update update)
     попадаем при наличии действий
     в переписке с ботом,
     напр-р, при отправке сообщений
     или нажатий на кнопки
     */
    @Override
    public void onUpdateReceived(Update update) {
        System.out.println("update_id: " + update.getUpdateId());
        System.out.println("message: " + update.getMessage());
        try {
            //TODO objectMapper для преобразования текста в формат .json
            ObjectMapper objectMapper = new ObjectMapper();
            /*
            TODO writeValueAsString(Object value)
             для получения объекта и
             преобразования его в формат json
             */
            String updateJson = objectMapper.writeValueAsString(update);

            FileWriter fileWriter = new FileWriter("src/main/resources/update.json");
            fileWriter.write(updateJson);
            fileWriter.close();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        forWorkWithText(update);
    }

    public void forWorkWithText(Update update) {
        //TODO hasMessage() означает проверку на наличие текстового сообщения
        if (update.hasMessage()) {
            String text = update.getMessage().getText();
            Long userId = update.getMessage().getFrom().getId();
            System.out.println("Text: " + text);

            SendMessage sendMessage = new SendMessage();
            sendMessage.setChatId(userId);

            if (text.equals("/start")) {
                sendMessage.setText("Вас приветствует тг-бот по работе с Java");
            } else if (text.equals("/description")) {
                sendMessage.setText(
                        "1) Печать текущего времени\n" +
                        "2) Печать firstName отправителя сообщений");
            }
            /*
            TODO
             Задание:
             при команде "/time"
             выводить в консоль текущие дату и время(String.valueOf(LocalDateTime.now()))
             */

            try {
                execute(sendMessage);
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    @Override
    public String getBotUsername() {
        return "@my_first_telegram_ogar_bot";
    }

    @Override
    public String getBotToken() {
        return "8230551894:AAGjx7nndaZ1CPqAxBFxcJSkxrrwO_ZEzw4";
    }
}
