package reglas.regla2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pokemon.Pokemon;
import pokemon.PokemonFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Regla2CalculoDanoTest {

    @Test
    @DisplayName("Regla 2 - Calculo de dano: el HP no aumenta y nunca queda negativo")
    void damageNeverIncreasesHpAndNeverLeavesNegativeHp() {
        Pokemon bulbasaur = PokemonFactory.createPokemon(1);
        int bulbasaurInitialHp = 45;

        // Bulbasaur tiene 45 HP y 49 de defensa. Un dano recibido de 30 queda en 0,
        // por eso su vida debe mantenerse igual y nunca aumentar.
        bulbasaur.receiveDamage(30);
        assertEquals(bulbasaurInitialHp, bulbasaur.getHp());

        // Un dano muy alto debe derrotarlo, pero la clase Pokemon limita el HP minimo a 0.
        bulbasaur.receiveDamage(1000);
        assertEquals(0, bulbasaur.getHp());
    }
}
