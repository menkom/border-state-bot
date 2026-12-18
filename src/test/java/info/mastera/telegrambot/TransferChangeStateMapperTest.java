package info.mastera.telegrambot;

import info.mastera.telegrambot.controller.dto.StateChangeType;
import info.mastera.telegrambot.controller.dto.Status;
import info.mastera.telegrambot.controller.dto.TransferChangeState;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

class TransferChangeStateMapperTest {

    private final TransferChangeStateMapper mapper = new TransferChangeStateMapper();

    @Test
    void addsForecastToOrderChange() {
        var state = new TransferChangeState("1111AA1", StateChangeType.ORDER_ID, Status.ARRIVED, Status.ARRIVED,
                40, 34, 17, 388, LocalDateTime.parse("2026-12-17T20:05:00"));

        Assertions.assertEquals("""
                        Транспорт с номером 1111AA1 сменил номер в очереди с 40 на 34
                        Ориентировочно вызовут около 20:05 (17.12). \
                        За последний час из зоны ожидания отправили 17 машин этого типа, за сутки 388.""",
                mapper.convert(state));
    }

    @Test
    void keepsMessageWithoutForecastAsBefore() {
        var state = new TransferChangeState("1111AA1", StateChangeType.STATUS, Status.ARRIVED, Status.CALLED,
                1, null, null, null, null);

        Assertions.assertEquals("Транспорт с номером 1111AA1 сменил статус с ПРИБЫЛ на ВЫЗВАН К ГРАНИЦЕ",
                mapper.convert(state));
    }
}
