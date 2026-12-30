# Why Stacks of 16? (UNOFFICIAL)

Independent Fabric 1.21.1 port of [Why stacks of 16?](https://www.curseforge.com/minecraft/mc-mods/why-stacks-of-16) by LaidBackSloth. Based on the [Fabric 1.2 implementation](https://github.com/LaidBackSloth/WhyStacksOf16/tree/64045ebf7f7ba06bb64bfeb0470f267b5a04eed4). The [upstream MIT notice](https://github.com/LaidBackSloth/WhyStacksOf16/blob/e586489f4122e658b4150d76a0d6543ee46b320f/LICENSE) is included.

The mod uses Fabric's default item component event to raise a default stack size of 16 to 64 for vanilla and modded items. Other defaults and per-stack overrides are left alone. Mods that replace component defaults or implement custom limits may affect results.

Use matching installs on clients and servers with Java 21, Fabric Loader 0.16.14 or later and Fabric API 0.116.6 or later for Minecraft 1.21.1. Back up your world and split larger stacks before removing this mod.

Build with JDK 21 and Gradle 8.14.3 using `gradle build`. The remapped mod is in build/libs.

AI tools assisted with porting, testing and documentation.
