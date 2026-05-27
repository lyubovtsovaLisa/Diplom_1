package praktikum;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;


import java.util.List;

import static praktikum.TestData.DELTA;

@RunWith(Parameterized.class)
public class BurgerParameterizedTests {

    private final float bunPrice;
    private final List<Float> ingredientPrices;
    private final float expectedPrice;

    public BurgerParameterizedTests(float bunPrice, List<Float> ingredientPrices, float expectedPrice) {
        this.bunPrice = bunPrice;
        this.ingredientPrices = ingredientPrices;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "Цена булки: {0}, Цены ингредиентов: = {1}")
    public static Object[][] getPriceData() {
        return new Object[][]{
                {100f, List.of(), 200f},
                {200f, List.of(100f),500f},
                {300f, List.of(100f, 200f, 300f), 1200f}
        };
    }

    @Test
    public void testBurgerPriceCalculation() {
        Burger burger = new Burger();
        Bun bunMock = Mockito.mock(Bun.class);
        Mockito.when(bunMock.getPrice()).thenReturn(bunPrice);
        burger.setBuns(bunMock);
        for (float price : ingredientPrices) {
            Ingredient ingredientMock = Mockito.mock(Ingredient.class);
            Mockito.when(ingredientMock.getPrice()).thenReturn(price);
            burger.addIngredient(ingredientMock);
        }
        Assert.assertEquals("Цена рассчитана неверно", expectedPrice, burger.getPrice(), DELTA);

    }

}