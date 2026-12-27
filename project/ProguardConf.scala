object ProguardConf {

  val cpu6502Simulator =
"""
-adaptresourcefilecontents META-INF/services/*
-dontnote
-dontwarn
-libraryjars <java.home>/jmods(!**.jar;!module-info.class)
-optimizations "code/allocation/*,code/merging,code/removal/*,code/simplification/*,class/marking/*,class/merging/*,class/unboxing/*,field/*,method/inlining/*,method/marking/*,method/propagation/*,method/removal/*"
-printmapping mappings.txt

-keepclassmembers class * {
  ** *$lzy*;
  ** MODULE$;
}

-keep public class ch.qos.logback.core.ConsoleAppender {
  *;
}

-keep public class ch.qos.logback.core.FileAppender {
  *;
}

-keep public class ch.qos.logback.classic.LoggerContext {
  *;
}

-keep public class ch.qos.logback.classic.spi.LogbackServiceProvider {
  *;
}

-keep public class ch.qos.logback.core.pattern.PatternLayoutEncoderBase {
  *;
}

-keep public class org.slf4j.spi.SLF4JServiceProvider {
  *;
}

-keep public class scopt.OptionParser {
  *;
}
"""
}
