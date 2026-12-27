package com.github.pawelkrol.CPU6502

import scala.util.Using.resource

trait ResourceLoader {

  protected def loadResource(fileName: String): Array[Byte] =
    resource(getClass.getResourceAsStream(fileName))(_.readAllBytes)
}
