package dslreglas

import munit.FunSuite

class ReglasDslSpec extends FunSuite:

  val reglasBase: Politica = politica("Reglas de Pedido"): b =>
    b.exigir("Monto minimo")(_.tieneMontoMinimo(1000.0))("Monto insuficiente")
    b.exigir("Mayoria de edad")(_.esMayorDe(18))("Menor de edad")
    b.exigir("Cupon valido") {
      case Pedido(_, _, None)           => true
      case Pedido(_, _, CuponValido(_)) => true
      case _                            => false
    }("Cupon no reconocido")

  test("Caso valido: pedido con monto alto, adulto y cupon valido en minusculas"):
    val p = Pedido(monto = 5000.0, edadCliente = 30, cupon = Some("estudiante20"))
    assertEquals(reglasBase.esValido(p), true)
    assertEquals(p.estadoCupon, "Cupon valido (ESTUDIANTE20)")

  test("Caso limite: valores exactos en el borde (monto 1000.0, edad 18, sin cupon)"):
    val p = Pedido(monto = 1000.0, edadCliente = 18, cupon = None)
    assertEquals(reglasBase.esValido(p), true)
    assertEquals(p.estadoCupon, "Sin cupon")

  test("Caso erroneo: monto bajo, edad bajo el limite y cupon invalido"):
    val p = Pedido(monto = 999.99, edadCliente = 17, cupon = Some("NOEXISTE"))
    assertEquals(reglasBase.esValido(p), false)
    val fallos = reglasBase.validar(p).filterNot(_.aprobada)
    assertEquals(fallos.size, 3)