import kotlin.random.Random
class Game {
    private val field = Field()
    private val pacman = Pacman(1,1)
    private val ghost = mutableListOf<Ghost>(Ghost(5,5) , Ghost(6,6) , Ghost (6,4) , Ghost(7,5))
    private val fruit = mutableListOf<Fruit>()
    private var fruits = 0
    init{
        repeat(5){
            var fx: Int
            var fy:Int
            do {
                fx = Random.nextInt(1 , field.width -1)
                fy = Random.nextInt(1,field.height - 1)
            } while(field.isWall(fx,fy))
            fruit.add(Fruit(fx,fy))
        }
    }
    fun start(){
        while(true){
            println("---------------------------------------------")
            field.printField(listOf(pacman) + ghost + fruit)

            print("Введите направление \nw - вверх \ns - вни \na- в лево \nd - в право \nввод : ")
            val input = readln()
            if (input == "w") {
                val newY = pacman.y - 1
                if (!field.isWall(pacman.x, newY))
                    pacman.y = newY
            }
            else if (input == "s") {
                val newY = pacman.y + 1
                if (!field.isWall(pacman.x, newY))
                    pacman.y = newY
            }
            else if (input == "a") {
                val newX = pacman.x - 1
                if (!field.isWall(newX, pacman.y))
                    pacman.x = newX
            }
            else if (input == "d") {
                val newX = pacman.x + 1
                if (!field.isWall(newX, pacman.y))
                    pacman.x = newX
            }
            for ( i in ghost)
                i.RandomMove(field)
            for ( f in fruit.toList()){
                if(f.x==pacman.x && f.y==pacman.y) {
                    fruits++
                    fruit.remove(f)

                }
            }
            println("собрано фруктов : $fruits")
            if (fruits == 5){
                println("вы собрали все фрукты . победа! ")
                return
            }
            for ( i in ghost) {
                if (pacman.x == i.x && pacman.y == i.y) {
                    println("пакмена поймали. игра окончена")
                    return
                }
            }
        }
    }
}