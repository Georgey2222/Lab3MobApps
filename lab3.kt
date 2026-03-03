import kotlin.random.Random
import kotlin.math.min
open class Fighter(
    val name:String,
    var health:Int,
    val maxAttack:Int,
    val maxDefense:Int,
) {
    fun generateAttack():Int
    {
        return Random.nextInt(1,maxAttack+1);
    }
    fun generateDefense():Int
    {
        return Random.nextInt(1,maxDefense+1);
    }
    fun isAlive():Boolean
    {
        return health>0;
    }
}

class Hero(
    name: String,
    health:Int,
    maxAttack:Int,
    maxDefense:Int
): Fighter(name,health,maxAttack,maxDefense)

class Dragon(
    name: String,
    health:Int,
    maxAttack:Int,
    maxDefense:Int
): Fighter(name,health,maxAttack,maxDefense)

fun main()
{
    val hero = Hero("Добриня Микитич",180,22,35);
    val dragon = Dragon("Змій Горинич",250,20,10);
    var round = 1;
    while(hero.isAlive()&&dragon.isAlive())
    {
        print("Раунд $round:\n");
        var heroChoice=Random.nextInt(0,2);
        var dragonChoice=Random.nextInt(0,2);
        if(dragonChoice==1&&heroChoice==1)
        {
            var dragonAttack=dragon.generateAttack();
            print("Дракон атакує з силою $dragonAttack\n");
            var heroAttack=hero.generateAttack();
            print("Герой атакує з силою $heroAttack\n");           
            if(dragonAttack==heroAttack)
            {
                print("Обидва пошкоджені, пошкодження становить ${heroAttack/2}\n")
                hero.health-=min(dragonAttack/2,hero.health);
                dragon.health-=min(heroAttack/2,dragon.health);
                print("Здоров'я дракона ${dragon.name}: ${dragon.health} | Здоров'я героя ${hero.name}: ${hero.health}\n");
            }
            if(dragonAttack>heroAttack)
            {
                print("Перемагає ${dragon.name}, пошкодження герою ${hero.name} становить ${dragonAttack}\n")
                hero.health-=min(dragonAttack,hero.health);
                print("Здоров'я дракона ${dragon.name}: ${dragon.health} | Здоров'я героя ${hero.name}: ${hero.health}\n");
            }
            if(dragonAttack<heroAttack)
            {
                print("Перемагає ${hero.name}, пошкодження дракону ${dragon.name} становить ${heroAttack}\n")
                dragon.health-=min(heroAttack,dragon.health);
                print("Здоров'я дракона ${dragon.name}: ${dragon.health} | Здоров'я героя ${hero.name}: ${hero.health}\n");
            }
        }
        if(dragonChoice==1&&heroChoice==0)
        {
            var heroDefense=hero.generateDefense();
            var dragonAttack=dragon.generateAttack();
            print("${dragon.name} атакує з силою $dragonAttack\n");
            print("${hero.name} захищається на $heroDefense\n")
            if(dragonAttack>heroDefense)
            {
                hero.health-=min((dragonAttack-heroDefense),hero.health);
                print("Герою ${hero.name} нанесено шкоди ${dragonAttack-heroDefense}\n")
                print("Здоров'я дракона ${dragon.name}: ${dragon.health} | Здоров'я героя ${hero.name}: ${hero.health}\n");
            }
            else
            {
                print("Атака відбита!\n");
                print("Здоров'я дракона ${dragon.name}: ${dragon.health} | Здоров'я героя ${hero.name}: ${hero.health}\n");
            }
        }
        if(heroChoice==1&&dragonChoice==0)
        {
            var dragonDefense=dragon.generateDefense();
            var heroAttack=hero.generateAttack();
            print("${hero.name} атакує з силою $heroAttack\n");
            print("${dragon.name} захищається на $dragonDefense\n")
            if(heroAttack>dragonDefense)
            {
                dragon.health-=min((heroAttack-dragonDefense),dragon.health);
                print("Дракону ${dragon.name} нанесено шкоди ${heroAttack-dragonDefense}\n")
                print("Здоров'я дракона ${dragon.name}: ${dragon.health} | Здоров'я героя ${hero.name}: ${hero.health}\n");
            }
            else
            {
                print("Атака відбита!\n");
                print("Здоров'я дракона ${dragon.name}: ${dragon.health} | Здоров'я героя ${hero.name}: ${hero.health}\n");
            }
        }
        if(heroChoice==0&&dragonChoice==0)
        {
            print("Обоє захищаються, нічия!\n");
            print("Здоров'я дракона ${dragon.name}: ${dragon.health} | Здоров'я героя ${hero.name}: ${hero.health}\n");
        }
        if(!dragon.isAlive())
        {
            print("\n${hero.name} переміг!\n");
            break;
        }
        if(!hero.isAlive())
        {
            print("\n${dragon.name} переміг!\n");
            break;
        }
        print("\n");
        round++;
    }
}