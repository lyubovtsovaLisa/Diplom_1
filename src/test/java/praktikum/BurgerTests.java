package praktikum;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import static praktikum.TestData.*;

import java.util.List;


@RunWith(MockitoJUnitRunner.class)
public class BurgerTests {
    private Burger burger;
    @Mock
    Bun bunMock;
    @Mock
    Ingredient ingredientMock;
    @Mock
    Ingredient secondIngredientMock;
    @Before
    public void burgerForTest() {
        burger = new Burger();

    }
    @Test
    public void setBunsTest(){
        burger.setBuns(bunMock);
        Assert.assertEquals("Булочка не добавлена", bunMock, burger.bun);
    }
    @Test
    public void addIngredientTest(){
        burger.addIngredient(ingredientMock);
        Assert.assertEquals("Ингредиент не добавлен", List.of(ingredientMock), burger.ingredients);
    }
    @Test
    public void removeIngredientTest(){
        burger.addIngredient(ingredientMock);
        burger.addIngredient(secondIngredientMock);
        burger.removeIngredient(1);
        Assert.assertEquals("Ингредиент не удален", List.of(ingredientMock), burger.ingredients);
    }
    @Test
    public void moveIngredientTest(){
        burger.addIngredient(ingredientMock);
        burger.addIngredient(secondIngredientMock);
        burger.moveIngredient(0,1);
        Assert.assertEquals("Ингредиенты не перемещены", List.of(secondIngredientMock, ingredientMock), burger.ingredients);
    }
    @Test
    public void isReceiptCorrectTest(){
        Mockito.when(bunMock.getName()).thenReturn(BUN_TEST_NAME);
        Mockito.when(bunMock.getPrice()).thenReturn(BUN_TEST_PRICE);
        Mockito.when(ingredientMock.getName()).thenReturn(INGREDIENT_TEST_NAME);
        Mockito.when(ingredientMock.getPrice()).thenReturn(INGREDIENT_TEST_PRICE);
        Mockito.when(ingredientMock.getType()).thenReturn(IngredientType.FILLING);
        float expectedPrice = BUN_TEST_PRICE*2+INGREDIENT_TEST_PRICE;
        String expectedReceipt= String.format(RECEIPT_TEMPLATE,BUN_TEST_NAME,INGREDIENT_TEST_TYPE,INGREDIENT_TEST_NAME,BUN_TEST_NAME,expectedPrice);
        burger.setBuns(bunMock);
        burger.addIngredient(ingredientMock);
        Assert.assertEquals("Структура чека неверна",expectedReceipt,burger.getReceipt());


    }








}
