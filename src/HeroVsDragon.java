import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random random = new Random();
        Dragon[] dragons = new Dragon[3];
        dragons[0] = new Dragon(1000, 200);
        dragons[1] = new Dragon(1000, 200);
        dragons[2] = new Dragon(3000,300);
        //int dragon1HP = 100;
        //int dragon1Damage = 20;
        //int dragon2HP = 100;
        //int dragon2Damage = 20;
        //int dragon3HP = 100;
        //int dragon3Damage = 20;

        System.out.println(
                " **********************  \n" +
                        " **The final battle!!** \n" +
                        " ********************** ");
        System.out.println();

        String dragonArt1 = "                                       \\/\n" +
                "                                       ^`'.\n" +
                "                                       ^   `'.\n" +
                "             (                         ^      `'.\n" +
                "           )  )        \\/              ^         `'.\n" +
                "         (   ) @       /^              ^            `'.\n" +
                "       )  )) @@  )    /  ^             ^               `'.\n" +
                "      ( ( ) )@@      /    ^            ^                  `'.\n" +
                "    ))  ( @@ @ )    /      ^           ^                     `'.\n" +
                "   ( ( @@@@@(@     /       |\\_/|,      ^                        `'.\n" +
                "  )  )@@@(@@@     /      _/~/~/~|C     ^                           `'.\n" +
                "((@@@(@@@@@(     /     _(@)~(@)~/\\C    ^                              `'.\n" +
                "  ))@@@(@@)@@   /     /~/~/~/~/`\\~`C   ^             __.__               `'.\n" +
                "   )@@@@(@@)@@@(     (o~/~o)^,) \\~ \\C  ^          .' -_'-'\"...             `.\n" +
                "    ( (@@@)@@@(@@@@@@_~^~^~,-/\\~ \\~ \\C/^        /`-~^,-~-`_~-^`;_           `.\n" +
                "      @ )@@@(@@@@@@@   \\^^^/  (`^\\.~^ C^.,  /~^~^~^/_^-_`~-`~-~^\\- /`'-./`'-. ;\n" +
                "       (@ (@@@@(@@      `''  (( ~  .` .,~^~^-`-^~`/'^`-~ _`~-`_^-~\\         ^^\n" +
                "           @jgs@             (((` ~ .-~-\\ ~`-_~`-/_-`~ `- ~-_- `~`;\n" +
                "          /                 /~((((` . ~-~\\` `  ~ |:`-_-~_~`  ~ _`-`;\n" +
                "         /   Art by        /~-((((((`.\\-~-\\ ~`-`~^\\- ^_-~ ~` -_~-_`~`;\n" +
                "        /     joan stark  /-~-/(((((((`\\~-~\\~`^-`~`\\ -~`~\\-^ -_~-_`~-`;\n" +
                "       /                 /~-~/  `((((((|-~-|((`.-~.`Y`_,~`\\ `,- ~-_`~-`;\n" +
                "      /              ___/-~-/     `\"\"\"\"|~-~|\"''    /~-^ .'    `:~`-_`~-~`;\n" +
                "     /         _____/  /~-~/           |-~-|      /-~-~.`      `:~^`-_`^-:\n" +
                "    /    _____/        ((((            ((((      (((((`           `:~^-_~-`;\n" +
                "    \\___/                                                          `:_^-~`;\n" +
                "                                                                    `:~-^`:\n" +
                "                                                                  ,`~-~`,`\n" +
                "                                                                 ,\"`~.,'\n" +
                "                                                               ,\"-`,\"`\n" +
                "                                                             ,\"_`,\"\n" +
                "                                                            ,\",\"`\n" +
                "                                                         ;~-~_~~;\n" +
                "                                                          '. ~.'\n";


        String dragonArt2 = "          /                            )\n" +
                "          (                             |\\\n" +
                "         /|                              \\\\\n" +
                "        //                                \\\\\n" +
                "       ///                                 \\|\n" +
                "      /( \\                                  )\\\n" +
                "      \\\\  \\_                               //)\n" +
                "       \\\\  :\\__                           ///\n" +
                "        \\\\     )                         // \\\n" +
                "         \\\\:  /                         // |/\n" +
                "          \\\\ / \\                       //  \\\n" +
                "           /)   \\   ___..-'           (|  \\_|\n" +
                "          //     /   _.'              \\ \\  \\\n" +
                "         /|       \\ \\________          \\ | /\n" +
                "        (| _ _  __/          '-.       ) /.'\n" +
                "         \\\\ .  '-.__            \\_    / / \\\n" +
                "          \\\\_'.     > --._ '.     \\  / / /\n" +
                "           \\ \\      \\     \\  \\     .' /.'\n" +
                "            \\ \\  '._ /     \\ )    / .' |\n" +
                "             \\ \\_     \\_   |    .'_/ __/\n" +
                "              \\  \\      \\_ |   / /  _/ \\_\n" +
                "               \\  \\       / _.' /  /     \\\n" +
                "               \\   |     /.'   / .'       '-,_\n" +
                "                \\   \\  .'   _.'_/             \\\n" +
                "   /\\    /\\      ) ___(    /_.'           \\    |\n" +
                "  | _\\__// \\    (.'      _/               |    |\n" +
                "  \\/_  __  /--'`    ,                   __/    /\n" +
                "  (_ ) /b)  \\  '.   :            \\___.-'_/ \\__/\n" +
                "  /:/:  ,     ) :        (      /_.'__/-'|_ _ /\n" +
                " /:/: __/\\ >  __,_.----.__\\    /        (/(/(/\n" +
                "(_(,_/V .'/--'    _/  __/ |   /\n" +
                " VvvV  //`    _.-' _.'     \\   \\\n" +
                "   n_n//     (((/->/        |   /\n" +
                "   '--'         ~='          \\  |\n" +
                "                              | |_,,,\n" +
                "                 snd          \\  \\  /\n" +
                "                               '.__)\n";
        String dragonArt3 = "       \\(______     ______)/\n" +
                "       /`.----.\\   /.----.`\\\n" +
                "      } /      :} {:      \\ {\n" +
                "     / {        } {        } \\\n" +
                "     } }      ) } { (      { {\n" +
                "    / {      /|\\}!{/|\\      } \\\n" +
                "    } }     ( (.\"^\".) )     { {\n" +
                "   / {       (d\\   /b)       } \\\n" +
                "   } }       |\\~   ~/|       { {\n" +
                "  / /        | )   ( |        \\ \\\n" +
                " { {        _)(,   ,)(_        } }\n" +
                "  } }      //  `\";\"`  \\\\      { {\n" +
                " / /      //     (     \\\\      \\ \\\n" +
                "{ {      {(     -=)     )}      } }\n" +
                " \\ \\     /)    -=(=-     (\\    / /\n" +
                "  `\\\\  /'/    /-=|\\-\\    \\`\\  //'\n" +
                "    `\\{  |   ( -===- )   |  }/'\n" +
                "      `  _\\   \\-===-/   /_  '\n" +
                "  jgs   (_(_(_)'-=-'(_)_)_)\n" +
                "        `\"`\"`\"       \"`\"`\"`\n";

        String win =
                "Congrats you won hero!\n" + "                                               :\n" +
                        "                                              ::\n" +
                        "                                             ::\n" +
                        "                                             ::\n" +
                        "                                            ::\n" +
                        "                                            ::\n" +
                        "                              __           ::\n" +
                        "   _..-'/-¯¯--/_          ,.--. ''.     |`\\=,..\n" +
                        "-:--.---''-..  /_         |\\\\_\\..  \\    `-.=._/\n" +
                        ".-|¯         '.  \\         \\_ \\-`/\\ |    ::`\n" +
                        "  /  @  \\      \\  -_   _..--|-\\¯¯``'--.-/_\\\n" +
                        "  |   .-'|      \\  \\\\-'\\_/     ¯/-.|-.\\_\\_/\n" +
                        "  \\_./` /        \\_//-''/    .-'\n" +
                        "       |           '-/'@====/              _.--.\n" +
                        "   __.'             /¯¯'-. \\-'.          _/   /¯'\n" +
                        ".''____|   /       |'--\\__\\/-._        .'    |\n" +
                        " \\ \\_. \\  |       _| -/        \\-.__  /     /\n" +
                        "  \\___\\ '/   _.  ('-..| /       '_  ''   _.'\n" +
                        "        /  .'     ¯¯¯¯ /        | ``'--''\n" +
                        "       (  / ¯```¯¯¯¯¯|-|        |\n" +
                        "        \\ \\_.         \\ \\      /\n" +
                        "         \\___\\         '.'.   /\n" +
                        "                         /    |\n" +
                        "                        /   .'\n" +
                        "                       /  .' |\n" +
                        "                     .'  / \\  \\\n" +
                        "                    /___| /___'";
        String lose =
                "You Lost oh well\n" +
                        "     .-\"\"\"\"\"\"-.\n" +
                        "   .'          '.\n" +
                        "  /   O      O   \\\n" +
                        " :           `    :\n" +
                        " |                |   sad\n" +
                        " :    .------.    :\n" +
                        "  \\  '        '  /\n" +
                        "   '.          .'\n" +
                        "    '-......-'\n";

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter hero hit points ");
        int heroHP = scanner.nextInt();

        System.out.println("Enter Hero damage points ");
        int heroDamage = scanner.nextInt();

        System.out.println("Hero has " + heroHP + " HP and deals up to " + heroDamage + " damage");
        System.out.println("Dragon 1 has " + dragon1HP + " HP");
        System.out.println("Dragon 2 has " + dragon2HP + " HP");
        System.out.println("Dragon 3 has " + dragon3HP + " HP");

        boolean heroWins = false;

        while (true) {

            System.out.println("\nHero has " + heroHP + " HP");
            System.out.println("---------------");
            System.out.println("Dragons Status");
            System.out.println("---------------");
            System.out.println("Dragon 1: " + dragon1HP);
            System.out.println("Dragon 2: " + dragon2HP);
            System.out.println("Dragon 3: " + dragon3HP);

            if (heroHP <= 0) {
                heroWins = false;
                break;
            }

            if (dragon1HP <= 0 && dragon2HP <= 0 && dragon3HP <= 0) {
                heroWins = true;
                break;
            }

            int dragonChoice = 0;

            while (dragonChoice < 1 || dragonChoice > 3) {

                System.out.println();
                System.out.println(dragonArt1 + dragonArt3 + dragonArt2);
                System.out.println("Which dragon do you attack? (1,2,3)");

                dragonChoice = scanner.nextInt();

                int heroHitsForDmg = random.nextInt(heroDamage) + 1;

                if (dragonChoice == 1) {
                    if (dragon1HP <= 0) {
                        System.out.println("Dragon 1 is already dead!");
                        dragonChoice = 0;
                    } else {
                        dragon1HP -= heroHitsForDmg;
                        System.out.println("You hit Dragon 1 for " + heroHitsForDmg);
                    }
                }

                else if (dragonChoice == 2) {
                    if (dragon2HP <= 0) {
                        System.out.println("Dragon 2 is already dead!");
                        dragonChoice = 0;
                    } else {
                        dragon2HP -= heroHitsForDmg;
                        System.out.println("You hit Dragon 2 for " + heroHitsForDmg);
                    }
                }

                else if (dragonChoice == 3) {
                    if (dragon3HP <= 0) {
                        System.out.println("Dragon 3 is already dead!");
                        dragonChoice = 0;
                    } else {
                        dragon3HP -= heroHitsForDmg;
                        System.out.println("You hit Dragon 3 for " + heroHitsForDmg);
                    }
                }
            }

            if (dragon1HP > 0) {
                int dmg = random.nextInt(dragon1Damage) + 1;
                heroHP -= dmg;
                System.out.println("Dragon 1 hits you for " + dmg);
            }

            if (dragon2HP > 0) {
                int dmg = random.nextInt(dragon2Damage) + 1;
                heroHP -= dmg;
                System.out.println("Dragon 2 hits you for " + dmg);
            }

            if (dragon3HP > 0) {
                int dmg = random.nextInt(dragon3Damage) + 1;
                heroHP -= dmg;
                System.out.println("Dragon 3 hits you for " + dmg);
            }
        }

        System.out.println("\nBattle Outcome");
        System.out.println("--------------");

        if (heroWins) {
            System.out.println("You are a hero!!");
            System.out.println(win);
        } else {
            System.out.println("You Were Defeated!");
            System.out.println(lose);
        }

        scanner.close();
    }
}