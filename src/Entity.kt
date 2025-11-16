open class Entity (
    var x : Int,
    var y : Int,
    var symbol : String
){
    fun move(dx: Int, dy: Int, field: Field){
        val newX= x+dx
        val newY = y+ dy
        if(!field.isWall(newY,newY)){
            x=newX
            y=newY
        }
        else{
            println("стена!")
        }
    }
}


