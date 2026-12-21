package structural.decorator.marioEg1;

public class HeightUpAbility extends CharacterDecorator{

    HeightUpAbility(ICharacter iCharacter){
        super(iCharacter);
    }

    @Override
    public String getAbilities() {
        return character.getAbilities() + " height increased";
    }
}
