package reglas.regla5;

import moves.MoveType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pokemon.Pokemon;
import pokemon.PokemonFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Regla5AtributosConstantesTest {

    @Test
    @DisplayName("Regla 5 - Atributos constantes: un ataque solo modifica el HP del Pokemon objetivo")
    void attackOnlyChangesHpAndKeepsOtherAttributesConstant() {
        Pokemon charmander = PokemonFactory.createPokemon(4);
        Pokemon bulbasaur = PokemonFactory.createPokemon(1);

        // Se guardan todos los atributos que, segun la regla 5, no deben cambiar por un ataque.
        int id = bulbasaur.getId();
        String name = bulbasaur.getName();
        MoveType type1 = bulbasaur.getType1();
        MoveType type2 = bulbasaur.getType2();
        int attack = bulbasaur.getAttack();
        int defense = bulbasaur.getDefense();
        int spAttack = bulbasaur.getSpAttack();
        int spDefense = bulbasaur.getSpDefense();
        int speed = bulbasaur.getSpeed();

        // El ataque puede reducir HP, pero no debe modificar identidad, tipos ni estadisticas base.
        charmander.useMove(1, bulbasaur);

        assertEquals(id, bulbasaur.getId());
        assertEquals(name, bulbasaur.getName());
        assertEquals(type1, bulbasaur.getType1());
        assertEquals(type2, bulbasaur.getType2());
        assertEquals(attack, bulbasaur.getAttack());
        assertEquals(defense, bulbasaur.getDefense());
        assertEquals(spAttack, bulbasaur.getSpAttack());
        assertEquals(spDefense, bulbasaur.getSpDefense());
        assertEquals(speed, bulbasaur.getSpeed());
    }
}
