package ch.wo0zi.hypixel.recepie;

import org.junit.jupiter.api.Test;

import javax.sound.midi.Receiver;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecipeBookTest {
    RecipeBook recipeBook = new RecipeBook();

    @Test
    void goldenPlateHasThreeIngredients(){
        Recipe findGoldenPlate = recipeBook.find("GOLDEN_PLATE");

        assertNotNull(recipeBook);
        assertEquals(3, findGoldenPlate.ingredients().size());
    }

    @Test
    void treasuriteIsRawMaterial(){
        Recipe findTreasurite = recipeBook.find("TREASURITE");

        assertNull(findTreasurite);
    }
}