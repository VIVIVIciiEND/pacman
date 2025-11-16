class Field {
    val wall = "⬛"
    val path = "️▫️"
    val field = arrayOf(
        arrayOf(wall, wall, wall, wall, wall, wall, wall, wall, wall, wall, wall, wall, wall),
        arrayOf(wall, path, path, path, wall, path, path, path, wall, path, path, path, wall),
        arrayOf(wall, path, wall, path, path, path, wall, path, path, path, wall, path, wall),
        arrayOf(wall, path, wall, wall, path, wall, wall, wall, path, wall, wall, path, wall),
        arrayOf(wall, path, path, path, path, path, path, path, path, path, path, path, wall),
        arrayOf(wall, path, wall, wall, path, path, wall, path, path, wall, wall, path, wall),
        arrayOf(wall, path, wall, path, path, path, path, path, path, path, wall, path, wall),
        arrayOf(wall, path, path, path, wall, path, path, path, wall, path, path, path, wall),
        arrayOf(wall, wall, wall, path, wall, wall, wall, wall, wall, path, wall, wall, wall),
        arrayOf(wall, path, path, path, path, path, path, path, path, path, path, path, wall),
        arrayOf(wall, wall, wall, wall, wall, wall, wall, wall, wall, wall, wall, wall, wall)
    )

    val width = 13
    val height = 11
    fun isWall(x: Int, y:Int): Boolean
    {
        return field[y][x] == wall
    }

    fun printField(entities: List<Entity>){
        for ( y in field.indices){
            for ( x in field[y].indices){
                var print = false
                for ( entity in entities){
                    if (entity.x == x && entity.y == y) {
                        print(entity.symbol)
                        print = true
                        break
                    }
                }
                if ( !print){
                    print(field[y][x])
                }
            }
            println()
        }
    }
}
