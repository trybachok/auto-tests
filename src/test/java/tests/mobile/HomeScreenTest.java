package tests.mobile;

import org.testng.annotations.Test;
import pages.mobile.HomeScreen;

import static org.assertj.core.api.Assertions.assertThat;

public class HomeScreenTest extends BaseMobileTest {

    @Test(description = "MOB-01. Открытие главного экрана Wikipedia")
    public void shouldOpenHomeScreen() {
        HomeScreen homeScreen = new HomeScreen(driver);

        assertThat(homeScreen.isCommunityTabVisible())
            .as("Приложение должно отображать вкладку «Сообщество»")
            .isTrue();

        assertThat(homeScreen.isForYouTabVisible())
            .as("Приложение должно отображать вкладку «Для вас»")
            .isTrue();

        assertThat(homeScreen.isNavigationBarVisible())
            .as("Нижняя панель навигации должна отображаться")
            .isTrue();

        assertThat(homeScreen.isHomeTabSelected())
            .as("Вкладка «Главная» должна быть выбрана")
            .isTrue();

        assertThat(homeScreen.isSearchTabAvailable())
            .as("Кнопка «Поиск» должна быть доступна")
            .isTrue();
    }
}
