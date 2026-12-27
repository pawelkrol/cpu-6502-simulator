package com.github.pawelkrol.CPU6502

import java.io.File
import java.nio.file.Files.readAllBytes

object Runner {

  private def loadFile(file: File, core: Core): Unit = {
    val bytes: Array[Byte] = readAllBytes(file.toPath)

    val loadBytes: Array[ByteVal] = bytes.take(2).map(b => ByteVal(b & 0xff))
    val loadAddr: Short = Util.byteVals2Addr(loadBytes.toSeq)

    val data: Seq[ByteVal] = bytes.drop(2).map(b => ByteVal(b & 0xff)).toSeq
    core.memory.write(loadAddr, data)

    Application.logInfo("Loaded '%s' at $%04X-$%04X".format(file.getCanonicalPath, loadAddr, (loadAddr + data.size - 1) & 0xffff))
  }

  def go(core: Core, file: File, cycleCount: Option[Int]): Unit = {
    loadFile(file, core)

    Application.logRegisters(core)

    while(true) {
      core.executeInstruction
      Application.logRegisters(core)

      cycleCount match {
        case Some(maxCycles) =>
          if (core.totalCycles >= maxCycles) {
            Application.logWarning("Maximum number of cycles (%d) reached".format(maxCycles))
            System.exit(0)
          }
        case None =>
      }
    }
  }
}
