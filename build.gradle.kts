plugins {
    kotlin("jvm") version "2.4.0"
    application
}

repositories {
    mavenCentral()
}

application {
    // Указываем главный класс (Kotlin добавляет Kt к имени файла)
    mainClass.set("MainKt")

    // САМОЕ ВАЖНОЕ: Флаги JVM
    // -XX:+PrintCompilation выводит логи JIT-компилятора в консоль
    // -Xbatch (опционально, отключаем фоновую компиляцию, чтобы логи шли ровно, 
    // но для реалистичности оставим стандартное асинхронное поведение JIT)
    applicationDefaultJvmArgs = listOf("-XX:+PrintCompilation")
}