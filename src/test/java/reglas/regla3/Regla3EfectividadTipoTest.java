package reglas.regla3;

import moves.MoveType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pokemon.Pokemon;
import pokemon.PokemonFactory;
import types.TypeChart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Regla3EfectividadTipoTest {

    @Test
    @DisplayName("Regla 3 - Efectividad por tipo: la tabla devuelve multiplicadores efectivo, poco efectivo, neutro y sin efecto")
    void returnsMultipliersForEffectiveResistedNeutralAndNoEffectAttacks() {
        // FIRE contra GRASS es efectivo, por eso duplica el dano base.
        assertEquals(2.0, TypeChart.getMultiplier(MoveType.FIRE, MoveType.GRASS));

        // WATER contra GRASS es poco efectivo, por eso reduce el dano a la mitad.
        assertEquals(0.5, TypeChart.getMultiplier(MoveType.WATER, MoveType.GRASS));

        // NORMAL contra NORMAL no esta configurado como ventaja o resistencia, por eso es neutro.
        assertEquals(1.0, TypeChart.getMultiplier(MoveType.NORMAL, MoveType.NORMAL));

        // ELECTRIC contra GROUND no tiene efecto en las reglas de tipos.
        assertEquals(0.0, TypeChart.getMultiplier(MoveType.ELECTRIC, MoveType.GROUND));
    }

    @Test
    @DisplayName("Regla 3 - Efectividad por tipo: ataques efectivos causan mas dano que ataques poco efectivos")
    void effectiveAttackCausesMoreDamageThanNotVeryEffectiveAttack() {
        Pokemon effectiveTarget = PokemonFactory.createPokemon(1);
        Pokemon resistedTarget = PokemonFactory.createPokemon(1);
        Pokemon charmander = PokemonFactory.createPokemon(4);
        Pokemon squirtle = PokemonFactory.createPokemon(7);

        // Charmander usa Flamethrower (FIRE), que es efectivo contra Bulbasaur (GRASS/POISON).
        charmander.useMove(1, effectiveTarget);

        // Squirtle usa Bubble Beam (WATER), que es poco efectivo contra Bulbasaur (GRASS/POISON).
        squirtle.useMove(1, resistedTarget);

        // El objetivo golpeado por un ataque efectivo debe quedar con menos HP.
        assertTrue(effectiveTarget.getHp() < resistedTarget.getHp());
    }

    @Test
    @DisplayName("Regla 3 - Efectividad por tipo: ataques neutros mantienen el dano base")
    void neutralAttackKeepsBaseDamageBehavior() {
        Pokemon charmander = PokemonFactory.createPokemon(4);
        Pokemon rattata = PokemonFactory.createPokemon(19);
        int expectedHpAfterNeutralSpecialAttack = 0;

        // Flamethrower (FIRE) contra Rattata (NORMAL) usa multiplicador neutro 1.0.
        // En este sistema el dano es spAttack 60 + poder 50 - spDefense 35 = 75.
        // Rattata solo tiene 30 HP, asi que debe quedar exactamente en 0.
        charmander.useMove(1, rattata);

        assertEquals(expectedHpAfterNeutralSpecialAttack, rattata.getHp());
    }

    @Test
    @DisplayName("Regla 3 - Efectividad por tipo: ataques sin efecto no modifican el HP")
    void attackWithNoEffectDoesNotChangeTargetHp() {
        Pokemon pikachu = PokemonFactory.createPokemon(25);
        Pokemon sandshrew = PokemonFactory.createPokemon(27);
        int sandshrewInitialHp = 50;

        // Thunder Shock (ELECTRIC) no afecta a Sandshrew porque es tipo GROUND.
        pikachu.useMove(1, sandshrew);

        assertEquals(sandshrewInitialHp, sandshrew.getHp());
    }
}
