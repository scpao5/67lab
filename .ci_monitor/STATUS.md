# 状态 2026-12-20 20:42  (commit 17f66d2)

## 里程碑
**fabric 1.21.1 编译成功**（第一个绿灯，commit 076a309）！

## 已确认的 Stonecutter 方案（生效）
- **detached 模式**: stonecutter.gradle.kts 里 `stonecutter active null`
- **共享源码必须复制到每个 loader 分支**: fabric/src, forge/src, neoforge/src 都有 block/chemistry/gui/item/registry/net
  （configureSource 只处理 branch src，root src 不被处理）
- build 脚本：
  - `sc.tasks.configureSource(sourceSets.main.get())`
  - `tasks.named("compileKotlin") { dependsOn("stonecutterGenerate") }`
  - 无手动 srcDir
- gradle.properties: `kotlin.pluginLoadedInMultipleProjects.ignore=true`
- Kotlin 插件 2.5.0（匹配 fabric-language-kotlin 的 metadata）

## 已知剩余问题
- **fabric 26.4.1 / forge 26.4.1**: 26.4 的 API 大变（SoundType→BlockSoundSet、ResourceLocation→Identifier、FabricBlockEntityTypeBuilder、sound() 要 ResourceKey）→ 需大量条件注释
- **forge 1.20.1 / 1.21.1 / neoforge 1.21.1**: 共享 src 已复制，待验证
- **fabric 1.20.1**: kotlin plugin multi-project flag 已加，待验证

## 修复历史（关键 commit）
- 076a309: fabric 1.21.1 SUCCESS（BlockEntityType.Builder for 1.21.1, renderBg 签名, BuiltInRegistries.MENU）
- 17f66d2: 共享 src 复制 forge/neoforge + kotlin flag + Identifier 条件
