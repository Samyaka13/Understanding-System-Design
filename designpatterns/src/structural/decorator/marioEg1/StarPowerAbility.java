package structural.decorator.marioEg1;

public class StarPowerAbility extends CharacterDecorator{
    StarPowerAbility(ICharacter character){
        super(character);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " Star Power Abilities";
    }
}
