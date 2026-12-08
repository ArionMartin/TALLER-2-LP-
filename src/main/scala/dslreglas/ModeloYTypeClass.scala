package dslreglas

final case class Pedido(
    monto: Double,
    edadCliente: Int,
    cupon: Option[String]
)

final case class ResultadoRegla(
    nombre: String,
    aprobada: Boolean,
    motivo: String
)

trait Evaluador[-R]:
  def evaluar(regla: R, pedido: Pedido): ResultadoRegla

object Evaluador:
  given Evaluador[Pedido => ResultadoRegla] with
    def evaluar(regla: Pedido => ResultadoRegla, pedido: Pedido): ResultadoRegla =
      regla(pedido)

  given Evaluador[(String, Pedido => Boolean, String)] with
    def evaluar(
        regla: (String, Pedido => Boolean, String),
        pedido: Pedido
    ): ResultadoRegla =
      val (nombre, predicado, mensajeError) = regla
      if predicado(pedido) then
        ResultadoRegla(nombre, aprobada = true, s"$nombre: OK")
      else
        ResultadoRegla(nombre, aprobada = false, s"$nombre: $mensajeError")