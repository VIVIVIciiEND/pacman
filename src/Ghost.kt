import kotlin.random.Random
import kotlin.random.nextInt

class Ghost (x: Int, y:Int): Entity(x,y,"👻"){
    fun RandomMove(field: Field) {
        val direction = listOf(
            Pair(0, -1),
            Pair(0, 1),
            Pair(-1, 0),
            Pair(1, 0)
        )
        while (true) {
            val (dx, dy) = direction.random()
            val newx = x + dx
            val newy = y + dy
            if (!field.isWall(newx, newy)){
                x= newx
                y= newy
                break
            }
        }
    }
}
