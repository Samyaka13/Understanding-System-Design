package structural.decorator.marioEg1;

public class Main {
    static void main(String[] args) {
        ICharacter character = new BasicMario();

        character = new HeightUpAbility(character);
        character = new StarPowerAbility(character);
        System.out.println(character.getAbilities());
    }
}
