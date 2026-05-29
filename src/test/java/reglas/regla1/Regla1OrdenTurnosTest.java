package reglas.regla1;

import battle.BattleSystem;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pokemon.DefaultPokemon;
import pokemon.Pokemon;
import pokemon.PokemonFactory;

import static moves.MoveType.NORMAL;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Regla1OrdenTurnosTest {

    @Test
    @DisplayName("Regla 1 - Orden de turnos: el Pokemon con mayor velocidad ataca primero")
    void fasterPokemonAttacksFirst() {
        BattleSystem battleSystem = new BattleSystem();
        Pokemon pikachu = PokemonFactory.createPokemon(25);
        Pokemon bulbasaur = PokemonFactory.createPokemon(1);

        // Pikachu tiene velocidad 90 y Bulbasaur velocidad 45, por eso Pikachu debe iniciar.
        assertTrue(battleSystem.playerAttacksFirst(pikachu, bulbasaur));

        // Al invertir el orden, Bulbasaur no debe iniciar porque es mas lento.
        assertFalse(battleSystem.playerAttacksFirst(bulbasaur, pikachu));
    }

    @Test
    @DisplayName("Regla 1 - Orden de turnos: si tienen la misma velocidad se mantiene un orden consistente")
    void sameSpeedKeepsPlayerFirstAsConsistentOrder() {
        BattleSystem battleSystem = new BattleSystem();
        Pokemon player = new DefaultPokemon(200, "Player", NORMAL, null, 300, 40, 50, 40, 50, 40, 60);
        Pokemon enemy = new DefaultPokemon(201, "Enemy", NORMAL, null, 300, 40, 50, 40, 50, 40, 60);

        // Ambos Pokemon tienen velocidad 60. La actividad pide un orden consistente,
        // por eso el sistema toma siempre al jugador como primero en caso de empate.
        assertTrue(battleSystem.playerAttacksFirst(player, enemy));
    }
}
