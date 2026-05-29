package reglas.regla4;

import battle.BattleSystem;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pokemon.Pokemon;
import pokemon.PokemonFactory;
import trainer.Trainer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Regla4CondicionDerrotaTest {

    @Test
    @DisplayName("Regla 4 - Condicion de derrota: un Pokemon queda derrotado cuando su HP llega a cero")
    void pokemonIsDefeatedWhenHpReachesZero() {
        Pokemon charmander = PokemonFactory.createPokemon(4);

        // Charmander tiene 39 HP; un dano de 1000 fuerza la condicion de derrota.
        charmander.receiveDamage(1000);

        assertEquals(0, charmander.getHp());
        assertTrue(charmander.isFainted());
    }

    @Test
    @DisplayName("Regla 4 - Condicion de derrota: un Pokemon derrotado no vuelve a atacar")
    void defeatedEnemyDoesNotAttackBack() {
        BattleSystem battleSystem = new BattleSystem();
        Pokemon charmander = PokemonFactory.createPokemon(4);
        Pokemon bulbasaur = PokemonFactory.createPokemon(1);

        // Charmander usa Flamethrower contra Bulbasaur y lo derrota en el primer golpe.
        // Si la regla se cumple, Bulbasaur ya no puede ejecutar su movimiento de respuesta.
        battleSystem.executeTurn(charmander, bulbasaur, 1, 1);

        assertTrue(bulbasaur.isFainted());

        // Charmander sigue vivo porque el enemigo derrotado no llego a atacar.
        assertTrue(charmander.isAlive());
    }

    @Test
    @DisplayName("Regla 4 - Condicion de derrota: el sistema ignora Pokemon derrotados al elegir combatiente")
    void firstAlivePokemonSkipsDefeatedPokemon() {
        Trainer trainer = new Trainer("Player");
        Pokemon defeated = PokemonFactory.createPokemon(25);
        Pokemon alive = PokemonFactory.createPokemon(26);

        // Pikachu queda con HP 0, asi que no debe ser elegido para continuar la batalla.
        defeated.receiveDamage(1000);
        trainer.addPokemon(defeated);
        trainer.addPokemon(alive);

        // Raichu fue agregado despues, pero es el primer Pokemon disponible que sigue vivo.
        assertSame(alive, trainer.getFirstAlivePokemon());
        assertTrue(trainer.hasAlivePokemons());
    }

    @Test
    @DisplayName("Regla 4 - Condicion de derrota: no hay Pokemon disponibles si todo el equipo esta derrotado")
    void trainerHasNoAlivePokemonWhenWholeTeamIsDefeated() {
        Trainer trainer = new Trainer("Player");
        Pokemon pikachu = PokemonFactory.createPokemon(25);

        // El unico Pokemon del equipo queda derrotado, por eso no debe existir combatiente disponible.
        pikachu.receiveDamage(1000);
        trainer.addPokemon(pikachu);

        assertNull(trainer.getFirstAlivePokemon());
        assertFalse(trainer.hasAlivePokemons());
    }
}
