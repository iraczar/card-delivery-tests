package ru.netology.delivery;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class CardDeliveryTest {

    // Метод для генерации даты на нужное количество дней вперед
    private String generateDate(int addDays) {
        return LocalDate.now().plusDays(addDays).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    @Test
    void shouldSubmitFormSuccessfully() {
        // Открываем браузер на нужной странице
        open("http://localhost:9999");

        // Заполняем поле "Город"
        $("[data-test-id='city'] input").setValue("Москва");

        // Очищаем поле "Дата" и вводим новую дату (сегодня + 3 дня)
        $("[data-test-id='date'] input").sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        $("[data-test-id='date'] input").setValue(generateDate(3));

        // Заполняем поле "Имя и Фамилия"
        $("[data-test-id='name'] input").setValue("Иван Иванов");

        // Заполняем поле "Телефон"
        $("[data-test-id='phone'] input").setValue("+79991234567");

        // Ставим галочку "Я соглашаюсь с условиями..."
        $("[data-test-id='agreement']").click();

        // Нажимаем кнопку "Забронировать"
        $("button.button").click();

        // Проверяем, что появилось сообщение об успешной отправке
        // Ждем до 15 секунд появления элемента с классом "notification__content"
        $(".notification__content")
                .shouldHave(Condition.text("Встреча успешно забронирована на " + generateDate(3)), Duration.ofSeconds(15));
    }
}