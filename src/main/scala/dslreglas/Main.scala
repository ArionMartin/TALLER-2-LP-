package dslreglas

@main def runDslEjemplo(): Unit =
  val politicaCompra = politica("Compra Segura"): b =>
    b.exigir("Monto minimo")(_.tieneMontoMinimo(1000.0))("El monto debe ser al menos 1000.0")
    b.exigir("Edad minima")(_.esMayorDe(18))("El cliente debe tener 18 anos o mas")
    b.exigir("Cupon valido si existe") { p =>
      p.cupon match
        case None           => true
        case CuponValido(_) => true
        case Some(_)        => false
    }("El cupon ingresado no existe")

  val pedidoEjemplo = Pedido(monto = 2500.0, edadCliente = 21, cupon = Some("vip10"))
  println(s"Estado cupon: ${pedidoEjemplo.estadoCupon}")
  println(s"Valido?: ${politicaCompra.esValido(pedidoEjemplo)}")
  politicaCompra.validar(pedidoEjemplo).foreach(r => println(s" - ${r.motivo}"))