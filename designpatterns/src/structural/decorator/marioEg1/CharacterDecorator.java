package structural.decorator.marioEg1;

public abstract class CharacterDecorator implements ICharacter{
   protected final ICharacter character;

    CharacterDecorator(ICharacter character){
        this.character = character;
    }
}
