# Stonecutter 多版本构建 —— 当前状态（2026-12-20 20:28）

## 已确证事实
1. Stonecutter 处理「branch 的 src」与「root src」，产物在 `versions/<node>/build/generated/stonecutter/main/kotlin`
2. `sc.tasks.configureSource(sourceSets.main.get())` 能把生成源加进 sourceSet（已生效，CI 日志中编译的是 generated 源）
3. `tasks.named("compileKotlin") { dependsOn("stonecutterGenerate") }` 必须有
4. **detached 模式**（`stonecutter active null`）= 所有 node 都用 generated 源
5. configureSource 只把 **本 branch 的 src** 生成 → **root src / 共享 src 没被生成**

## 当前卡点（efc9f97）
- 编译的是 generated 的 fabric loader 源（SslabMod/SslabClient/SslabFabricNet）
- 但 **共享 src（src/main/kotlin 的 block/gui/chemistry/...）不在 generated 里** → Unresolved reference

## 下一步方案（未验证）
- 把共享 src 复制到每个 loader 分支的 src（fabric/src/main/kotlin 等）
  这样 configureSource 会把它们一起生成。
  - 代价：3 份副本需要同步
  - 或者：在 build 脚本里 sourceSets 加 srcDir(root src)（未处理→条件注释两分支都活，是之前的坑）
- 另一方向：让 root src 也被处理（未找到机制）

## 其它待修编译错误（generated 生效后会露出的）
- SslabMod.kt: import FabricBlockEntityTypeBuilder 语法错（包路径错）
- SslabMod.kt: `Registry.register(Registries.MENU, ...)` 签名
- BeakerScreen: renderBg 签名（1.21.1 应是 renderBg 对，但报 overrides nothing → 看 GuiGraphics 签名）
- ItemLiquidData: 条件注释两分支都活（detached 后应该是处理过的，待验证）

## 关键提交
- efc9f97: detached 模式 + configureSource + 去手 srcDir（当前）
- eaf2373 / 58bb31a / 79cee2e / c632bab / c7834e2: 前面的尝试
