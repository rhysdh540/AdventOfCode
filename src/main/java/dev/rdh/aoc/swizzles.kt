@file:Suppress("unused")

package dev.rdh.aoc

// region Vec2i

val Vec2i.xx get() = v(x, x)
val Vec2i.xy get() = v(x, y)
val Vec2i.yx get() = v(y, x)
val Vec2i.yy get() = v(y, y)

val Vec2i.xxx get() = v(x, x, x)
val Vec2i.xxy get() = v(x, x, y)
val Vec2i.xyx get() = v(x, y, x)
val Vec2i.xyy get() = v(x, y, y)

val Vec2i.yxx get() = v(y, x, x)
val Vec2i.yxy get() = v(y, x, y)
val Vec2i.yyx get() = v(y, y, x)
val Vec2i.yyy get() = v(y, y, y)

// endregion
// region Vec3i

val Vec3i.xx get() = v(x, x)
val Vec3i.xy get() = v(x, y)
val Vec3i.xz get() = v(x, z)

val Vec3i.yx get() = v(y, x)
val Vec3i.yy get() = v(y, y)
val Vec3i.yz get() = v(y, z)

val Vec3i.zx get() = v(z, x)
val Vec3i.zy get() = v(z, y)
val Vec3i.zz get() = v(z, z)

val Vec3i.xxx get() = v(x, x, x)
val Vec3i.xxy get() = v(x, x, y)
val Vec3i.xxz get() = v(x, x, z)
val Vec3i.xyx get() = v(x, y, x)
val Vec3i.xyy get() = v(x, y, y)
val Vec3i.xyz get() = v(x, y, z)
val Vec3i.xzx get() = v(x, z, x)
val Vec3i.xzy get() = v(x, z, y)
val Vec3i.xzz get() = v(x, z, z)

val Vec3i.yxx get() = v(y, x, x)
val Vec3i.yxy get() = v(y, x, y)
val Vec3i.yxz get() = v(y, x, z)
val Vec3i.yyx get() = v(y, y, x)
val Vec3i.yyy get() = v(y, y, y)
val Vec3i.yyz get() = v(y, y, z)
val Vec3i.yzx get() = v(y, z, x)
val Vec3i.yzy get() = v(y, z, y)
val Vec3i.yzz get() = v(y, z, z)

val Vec3i.zxx get() = v(z, x, x)
val Vec3i.zxy get() = v(z, x, y)
val Vec3i.zxz get() = v(z, x, z)
val Vec3i.zyx get() = v(z, y, x)
val Vec3i.zyy get() = v(z, y, y)
val Vec3i.zyz get() = v(z, y, z)
val Vec3i.zzx get() = v(z, z, x)
val Vec3i.zzy get() = v(z, z, y)
val Vec3i.zzz get() = v(z, z, z)

val Vec3i.r get() = x
val Vec3i.g get() = y
val Vec3i.b get() = z

val Vec3i.rr get() = v(x, x)
val Vec3i.rg get() = v(x, y)
val Vec3i.rb get() = v(x, z)

val Vec3i.gr get() = v(y, x)
val Vec3i.gg get() = v(y, y)
val Vec3i.gb get() = v(y, z)

val Vec3i.br get() = v(z, x)
val Vec3i.bg get() = v(z, y)
val Vec3i.bb get() = v(z, z)

val Vec3i.rrr get() = v(x, x, x)
val Vec3i.rrg get() = v(x, x, y)
val Vec3i.rrb get() = v(x, x, z)
val Vec3i.rgr get() = v(x, y, x)
val Vec3i.rgg get() = v(x, y, y)
val Vec3i.rgb get() = v(x, y, z)
val Vec3i.rbr get() = v(x, z, x)
val Vec3i.rbg get() = v(x, z, y)
val Vec3i.rbb get() = v(x, z, z)

val Vec3i.grr get() = v(y, x, x)
val Vec3i.grg get() = v(y, x, y)
val Vec3i.grb get() = v(y, x, z)
val Vec3i.ggr get() = v(y, y, x)
val Vec3i.ggg get() = v(y, y, y)
val Vec3i.ggb get() = v(y, y, z)
val Vec3i.gbr get() = v(y, z, x)
val Vec3i.gbg get() = v(y, z, y)
val Vec3i.gbb get() = v(y, z, z)

val Vec3i.brr get() = v(z, x, x)
val Vec3i.brg get() = v(z, x, y)
val Vec3i.brb get() = v(z, x, z)
val Vec3i.bgr get() = v(z, y, x)
val Vec3i.bgg get() = v(z, y, y)
val Vec3i.bgb get() = v(z, y, z)
val Vec3i.bbr get() = v(z, z, x)
val Vec3i.bbg get() = v(z, z, y)
val Vec3i.bbb get() = v(z, z, z)

// endregion
// region Vec2d

val Vec2d.xx get() = v(x, x)
val Vec2d.xy get() = v(x, y)
val Vec2d.yx get() = v(y, x)
val Vec2d.yy get() = v(y, y)

val Vec2d.xxx get() = v(x, x, x)
val Vec2d.xxy get() = v(x, x, y)
val Vec2d.xyx get() = v(x, y, x)
val Vec2d.xyy get() = v(x, y, y)

val Vec2d.yxx get() = v(y, x, x)
val Vec2d.yxy get() = v(y, x, y)
val Vec2d.yyx get() = v(y, y, x)
val Vec2d.yyy get() = v(y, y, y)

// endregion
// region Vec3d

val Vec3d.xx get() = v(x, x)
val Vec3d.xy get() = v(x, y)
val Vec3d.xz get() = v(x, z)

val Vec3d.yx get() = v(y, x)
val Vec3d.yy get() = v(y, y)
val Vec3d.yz get() = v(y, z)

val Vec3d.zx get() = v(z, x)
val Vec3d.zy get() = v(z, y)
val Vec3d.zz get() = v(z, z)

val Vec3d.xxx get() = v(x, x, x)
val Vec3d.xxy get() = v(x, x, y)
val Vec3d.xxz get() = v(x, x, z)
val Vec3d.xyx get() = v(x, y, x)
val Vec3d.xyy get() = v(x, y, y)
val Vec3d.xyz get() = v(x, y, z)
val Vec3d.xzx get() = v(x, z, x)
val Vec3d.xzy get() = v(x, z, y)
val Vec3d.xzz get() = v(x, z, z)

val Vec3d.yxx get() = v(y, x, x)
val Vec3d.yxy get() = v(y, x, y)
val Vec3d.yxz get() = v(y, x, z)
val Vec3d.yyx get() = v(y, y, x)
val Vec3d.yyy get() = v(y, y, y)
val Vec3d.yyz get() = v(y, y, z)
val Vec3d.yzx get() = v(y, z, x)
val Vec3d.yzy get() = v(y, z, y)
val Vec3d.yzz get() = v(y, z, z)

val Vec3d.zxx get() = v(z, x, x)
val Vec3d.zxy get() = v(z, x, y)
val Vec3d.zxz get() = v(z, x, z)
val Vec3d.zyx get() = v(z, y, x)
val Vec3d.zyy get() = v(z, y, y)
val Vec3d.zyz get() = v(z, y, z)
val Vec3d.zzx get() = v(z, z, x)
val Vec3d.zzy get() = v(z, z, y)
val Vec3d.zzz get() = v(z, z, z)

val Vec3d.r get() = x
val Vec3d.g get() = y
val Vec3d.b get() = z

val Vec3d.rr get() = v(x, x)
val Vec3d.rg get() = v(x, y)
val Vec3d.rb get() = v(x, z)

val Vec3d.gr get() = v(y, x)
val Vec3d.gg get() = v(y, y)
val Vec3d.gb get() = v(y, z)

val Vec3d.br get() = v(z, x)
val Vec3d.bg get() = v(z, y)
val Vec3d.bb get() = v(z, z)

val Vec3d.rrr get() = v(x, x, x)
val Vec3d.rrg get() = v(x, x, y)
val Vec3d.rrb get() = v(x, x, z)
val Vec3d.rgr get() = v(x, y, x)
val Vec3d.rgg get() = v(x, y, y)
val Vec3d.rgb get() = v(x, y, z)
val Vec3d.rbr get() = v(x, z, x)
val Vec3d.rbg get() = v(x, z, y)
val Vec3d.rbb get() = v(x, z, z)

val Vec3d.grr get() = v(y, x, x)
val Vec3d.grg get() = v(y, x, y)
val Vec3d.grb get() = v(y, x, z)
val Vec3d.ggr get() = v(y, y, x)
val Vec3d.ggg get() = v(y, y, y)
val Vec3d.ggb get() = v(y, y, z)
val Vec3d.gbr get() = v(y, z, x)
val Vec3d.gbg get() = v(y, z, y)
val Vec3d.gbb get() = v(y, z, z)

val Vec3d.brr get() = v(z, x, x)
val Vec3d.brg get() = v(z, x, y)
val Vec3d.brb get() = v(z, x, z)
val Vec3d.bgr get() = v(z, y, x)
val Vec3d.bgg get() = v(z, y, y)
val Vec3d.bgb get() = v(z, y, z)
val Vec3d.bbr get() = v(z, z, x)
val Vec3d.bbg get() = v(z, z, y)
val Vec3d.bbb get() = v(z, z, z)

// endregion
// region Vec2l

val Vec2l.xx get() = v(x, x)
val Vec2l.xy get() = v(x, y)
val Vec2l.yx get() = v(y, x)
val Vec2l.yy get() = v(y, y)

val Vec2l.xxx get() = v(x, x, x)
val Vec2l.xxy get() = v(x, x, y)
val Vec2l.xyx get() = v(x, y, x)
val Vec2l.xyy get() = v(x, y, y)

val Vec2l.yxx get() = v(y, x, x)
val Vec2l.yxy get() = v(y, x, y)
val Vec2l.yyx get() = v(y, y, x)
val Vec2l.yyy get() = v(y, y, y)

// endregion
// region Vec3l

val Vec3l.xx get() = v(x, x)
val Vec3l.xy get() = v(x, y)
val Vec3l.xz get() = v(x, z)

val Vec3l.yx get() = v(y, x)
val Vec3l.yy get() = v(y, y)
val Vec3l.yz get() = v(y, z)

val Vec3l.zx get() = v(z, x)
val Vec3l.zy get() = v(z, y)
val Vec3l.zz get() = v(z, z)

val Vec3l.xxx get() = v(x, x, x)
val Vec3l.xxy get() = v(x, x, y)
val Vec3l.xxz get() = v(x, x, z)
val Vec3l.xyx get() = v(x, y, x)
val Vec3l.xyy get() = v(x, y, y)
val Vec3l.xyz get() = v(x, y, z)
val Vec3l.xzx get() = v(x, z, x)
val Vec3l.xzy get() = v(x, z, y)
val Vec3l.xzz get() = v(x, z, z)

val Vec3l.yxx get() = v(y, x, x)
val Vec3l.yxy get() = v(y, x, y)
val Vec3l.yxz get() = v(y, x, z)
val Vec3l.yyx get() = v(y, y, x)
val Vec3l.yyy get() = v(y, y, y)
val Vec3l.yyz get() = v(y, y, z)
val Vec3l.yzx get() = v(y, z, x)
val Vec3l.yzy get() = v(y, z, y)
val Vec3l.yzz get() = v(y, z, z)

val Vec3l.zxx get() = v(z, x, x)
val Vec3l.zxy get() = v(z, x, y)
val Vec3l.zxz get() = v(z, x, z)
val Vec3l.zyx get() = v(z, y, x)
val Vec3l.zyy get() = v(z, y, y)
val Vec3l.zyz get() = v(z, y, z)
val Vec3l.zzx get() = v(z, z, x)
val Vec3l.zzy get() = v(z, z, y)
val Vec3l.zzz get() = v(z, z, z)

val Vec3l.r get() = x
val Vec3l.g get() = y
val Vec3l.b get() = z

val Vec3l.rr get() = v(x, x)
val Vec3l.rg get() = v(x, y)
val Vec3l.rb get() = v(x, z)

val Vec3l.gr get() = v(y, x)
val Vec3l.gg get() = v(y, y)
val Vec3l.gb get() = v(y, z)

val Vec3l.br get() = v(z, x)
val Vec3l.bg get() = v(z, y)
val Vec3l.bb get() = v(z, z)

val Vec3l.rrr get() = v(x, x, x)
val Vec3l.rrg get() = v(x, x, y)
val Vec3l.rrb get() = v(x, x, z)
val Vec3l.rgr get() = v(x, y, x)
val Vec3l.rgg get() = v(x, y, y)
val Vec3l.rgb get() = v(x, y, z)
val Vec3l.rbr get() = v(x, z, x)
val Vec3l.rbg get() = v(x, z, y)
val Vec3l.rbb get() = v(x, z, z)

val Vec3l.grr get() = v(y, x, x)
val Vec3l.grg get() = v(y, x, y)
val Vec3l.grb get() = v(y, x, z)
val Vec3l.ggr get() = v(y, y, x)
val Vec3l.ggg get() = v(y, y, y)
val Vec3l.ggb get() = v(y, y, z)
val Vec3l.gbr get() = v(y, z, x)
val Vec3l.gbg get() = v(y, z, y)
val Vec3l.gbb get() = v(y, z, z)

val Vec3l.brr get() = v(z, x, x)
val Vec3l.brg get() = v(z, x, y)
val Vec3l.brb get() = v(z, x, z)
val Vec3l.bgr get() = v(z, y, x)
val Vec3l.bgg get() = v(z, y, y)
val Vec3l.bgb get() = v(z, y, z)
val Vec3l.bbr get() = v(z, z, x)
val Vec3l.bbg get() = v(z, z, y)
val Vec3l.bbb get() = v(z, z, z)

// endregion