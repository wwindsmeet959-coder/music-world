.class public abstract LE1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Li0/f;

.field public static b:Li0/f;

.field public static c:Li0/f;

.field public static d:Li0/f;

.field public static e:Li0/f;

.field public static f:Li0/f;

.field public static g:Li0/f;

.field public static h:Li0/f;

.field public static i:Li0/f;

.field public static final synthetic j:I


# direct methods
.method public static A(DDD)D
    .locals 1

    cmpl-double v0, p2, p4

    if-gtz v0, :cond_2

    cmpg-double v0, p0, p2

    if-gez v0, :cond_0

    return-wide p2

    :cond_0
    cmpl-double p2, p0, p4

    if-lez p2, :cond_1

    return-wide p4

    :cond_1
    return-wide p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Cannot coerce value to an empty range: maximum "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p4, p5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p4, " is less than minimum "

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const/16 p2, 0x2e

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static B(FFF)F
    .locals 2

    cmpl-float v0, p1, p2

    if-gtz v0, :cond_2

    cmpg-float v0, p0, p1

    if-gez v0, :cond_0

    return p1

    :cond_0
    cmpl-float p1, p0, p2

    if-lez p1, :cond_1

    return p2

    :cond_1
    return p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot coerce value to an empty range: maximum "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string p2, " is less than minimum "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const/16 p1, 0x2e

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static C(III)I
    .locals 2

    if-gt p1, p2, :cond_2

    if-ge p0, p1, :cond_0

    return p1

    :cond_0
    if-le p0, p2, :cond_1

    return p2

    :cond_1
    return p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot coerce value to an empty range: maximum "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " is less than minimum "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p1, 0x2e

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static D(JJJ)J
    .locals 1

    cmp-long v0, p2, p4

    if-gtz v0, :cond_2

    cmp-long v0, p0, p2

    if-gez v0, :cond_0

    return-wide p2

    :cond_0
    cmp-long p2, p0, p4

    if-lez p2, :cond_1

    return-wide p4

    :cond_1
    return-wide p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Cannot coerce value to an empty range: maximum "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p4, " is less than minimum "

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 p2, 0x2e

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static E(II)I
    .locals 2

    const v0, 0x3fffffff    # 1.9999999f

    if-gt p1, v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    move-result p0

    invoke-static {p0, v0}, Ljava/lang/Math;->min(II)I

    move-result p0

    return p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {p1, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "min (%s) must be less than or equal to max (%s)"

    invoke-static {v0, p1}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static F(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 7

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    if-ne p0, p1, :cond_0

    return v1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    if-eq v0, v2, :cond_1

    return v3

    :cond_1
    move v2, v3

    :goto_0
    if-ge v2, v0, :cond_4

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v5

    if-ne v4, v5, :cond_2

    goto :goto_1

    :cond_2
    or-int/lit8 v4, v4, 0x20

    add-int/lit8 v4, v4, -0x61

    int-to-char v4, v4

    const/16 v6, 0x1a

    if-ge v4, v6, :cond_3

    or-int/lit8 v5, v5, 0x20

    add-int/lit8 v5, v5, -0x61

    int-to-char v5, v5

    if-ne v4, v5, :cond_3

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    return v3

    :cond_4
    return v1
.end method

.method public static G([B)I
    .locals 5

    array-length v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x4

    if-lt v0, v3, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    array-length v4, p0

    if-eqz v0, :cond_1

    aget-byte v0, p0, v1

    aget-byte v1, p0, v2

    const/4 v2, 0x2

    aget-byte v2, p0, v2

    const/4 v3, 0x3

    aget-byte p0, p0, v3

    shl-int/lit8 v0, v0, 0x18

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x10

    or-int/2addr v0, v1

    and-int/lit16 v1, v2, 0xff

    shl-int/lit8 v1, v1, 0x8

    or-int/2addr v0, v1

    and-int/lit16 p0, p0, 0xff

    or-int/2addr p0, v0

    return p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v0, v1}, [Ljava/lang/Object;

    move-result-object v0

    const-string v1, "array too small: %s < %s"

    invoke-static {v1, v0}, Lm0/d;->a0(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final H()Li0/f;
    .locals 12

    sget-object v0, LE1/b;->a:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Album"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const/high16 v2, 0x41400000    # 12.0f

    const/high16 v3, 0x40000000    # 2.0f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v11

    const/high16 v7, 0x40000000    # 2.0f

    const v8, 0x40cf5c29    # 6.48f

    const v5, 0x40cf5c29    # 6.48f

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, 0x41400000    # 12.0f

    move-object v4, v11

    invoke-virtual/range {v4 .. v10}, LE2/z;->g(FFFFFF)V

    const v4, 0x408f5c29    # 4.48f

    const/high16 v5, 0x41200000    # 10.0f

    invoke-virtual {v11, v4, v5, v5, v5}, LE2/z;->o(FFFF)V

    const v4, -0x3f70a3d7    # -4.48f

    const/high16 v6, -0x3ee00000    # -10.0f

    invoke-virtual {v11, v5, v4, v5, v6}, LE2/z;->o(FFFF)V

    const v4, 0x418c28f6    # 17.52f

    invoke-virtual {v11, v4, v3, v2, v3}, LE2/z;->n(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v3, 0x41840000    # 16.5f

    invoke-virtual {v11, v2, v3}, LE2/z;->m(FF)V

    const/high16 v7, -0x3f700000    # -4.5f

    const v8, -0x3fff5c29    # -2.01f

    const v5, -0x3fe0a3d7    # -2.49f

    const/4 v6, 0x0

    const/high16 v9, -0x3f700000    # -4.5f

    const/high16 v10, -0x3f700000    # -4.5f

    move-object v4, v11

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, 0x411828f6    # 9.51f

    const/high16 v4, 0x40f00000    # 7.5f

    invoke-virtual {v11, v3, v4, v2, v4}, LE2/z;->n(FFFF)V

    const/high16 v3, 0x40900000    # 4.5f

    const v4, 0x4000a3d7    # 2.01f

    invoke-virtual {v11, v3, v4, v3, v3}, LE2/z;->o(FFFF)V

    const v4, -0x3fff5c29    # -2.01f

    const/high16 v5, -0x3f700000    # -4.5f

    invoke-virtual {v11, v4, v3, v5, v3}, LE2/z;->o(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v3, 0x41300000    # 11.0f

    invoke-virtual {v11, v2, v3}, LE2/z;->m(FF)V

    const/high16 v7, -0x40800000    # -1.0f

    const v8, 0x3ee66666    # 0.45f

    const v5, -0x40f33333    # -0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v11

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v2, 0x3ee66666    # 0.45f

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v11, v2, v3, v3, v3}, LE2/z;->o(FFFF)V

    const v2, -0x4119999a    # -0.45f

    const/high16 v4, -0x40800000    # -1.0f

    invoke-virtual {v11, v3, v2, v3, v4}, LE2/z;->o(FFFF)V

    invoke-virtual {v11, v2, v4, v4, v4}, LE2/z;->o(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    iget-object v2, v11, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LE1/b;->a:Li0/f;

    return-object v0
.end method

.method public static final I(Landroid/graphics/Bitmap;)I
    .locals 3

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v0

    if-nez v0, :cond_4

    :try_start_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getAllocationByteCount()I

    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    mul-int/2addr v1, v0

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object p0

    sget-object v0, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    if-ne p0, v0, :cond_0

    const/4 p0, 0x1

    goto :goto_1

    :cond_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    const/4 v2, 0x2

    if-ne p0, v0, :cond_1

    :goto_0
    move p0, v2

    goto :goto_1

    :cond_1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_4444:Landroid/graphics/Bitmap$Config;

    if-ne p0, v0, :cond_2

    goto :goto_0

    :cond_2
    sget-object v0, Landroid/graphics/Bitmap$Config;->RGBA_F16:Landroid/graphics/Bitmap$Config;

    if-ne p0, v0, :cond_3

    const/16 p0, 0x8

    goto :goto_1

    :cond_3
    const/4 p0, 0x4

    :goto_1
    mul-int/2addr p0, v1

    :goto_2
    return p0

    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot obtain size for recycled bitmap: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " ["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " x "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "] + "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final J()Li0/f;
    .locals 13

    sget-object v0, LE1/b;->b:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.DownloadDone"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    new-instance v2, LE2/z;

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LE2/z;-><init>(IZ)V

    const/high16 v3, 0x40c00000    # 6.0f

    const/high16 v4, 0x41900000    # 18.0f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const/high16 v4, 0x41400000    # 12.0f

    invoke-virtual {v2, v4}, LE2/z;->j(F)V

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, 0x3ee66666    # 0.45f

    const v5, 0x3f0ccccd    # 0.55f

    const/4 v6, 0x0

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, -0x4119999a    # -0.45f

    const/high16 v11, 0x3f800000    # 1.0f

    const/high16 v12, -0x40800000    # -1.0f

    invoke-virtual {v2, v4, v11, v12, v11}, LE2/z;->o(FFFF)V

    const/high16 v4, 0x41a00000    # 20.0f

    invoke-virtual {v2, v3, v4}, LE2/z;->k(FF)V

    const/high16 v7, -0x40800000    # -1.0f

    const v8, -0x4119999a    # -0.45f

    const v5, -0x40f33333    # -0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, -0x40800000    # -1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x3ee66666    # 0.45f

    invoke-virtual {v2, v4, v12, v11, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const v4, 0x413028f6    # 11.01f

    const v5, 0x415e6666    # 13.9f

    invoke-virtual {v2, v4, v5}, LE2/z;->m(FF)V

    const v7, -0x3ffd70a4    # -2.04f

    const v8, 0x3f451eb8    # 0.77f

    const v5, -0x40b851ec    # -0.78f

    const v6, 0x3f451eb8    # 0.77f

    const v9, -0x3fcb851f    # -2.82f

    const v10, -0x43dc28f6    # -0.01f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x413b3333    # 11.7f

    invoke-virtual {v2, v3, v4}, LE2/z;->k(FF)V

    const v7, -0x40f5c28f    # -0.54f

    const v8, -0x4047ae14    # -1.44f

    const v5, -0x40f33333    # -0.55f

    const v6, -0x40f33333    # -0.55f

    const v9, 0x3cf5c28f    # 0.03f

    const v10, -0x4003d70a    # -1.97f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3fb33333    # 1.4f

    const/high16 v8, -0x41000000    # -0.5f

    const v5, 0x3f0a3d71    # 0.54f

    const v6, -0x40fae148    # -0.52f

    const v9, 0x3ff5c28f    # 1.92f

    const v10, 0x3ca3d70a    # 0.02f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, 0x4119999a    # 9.6f

    const v4, 0x41366666    # 11.4f

    invoke-virtual {v2, v3, v4}, LE2/z;->k(FF)V

    const v3, 0x40cdc28f    # 6.43f

    const v4, -0x3f323d71    # -6.43f

    invoke-virtual {v2, v3, v4}, LE2/z;->l(FF)V

    const v7, 0x3fb47ae1    # 1.41f

    const v8, -0x40f5c28f    # -0.54f

    const v6, -0x40f5c28f    # -0.54f

    const v9, 0x3ff9999a    # 1.95f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, 0x3d23d70a    # 0.04f

    invoke-virtual {v2, v3, v3}, LE2/z;->l(FF)V

    const v7, 0x3f0a3d71    # 0.54f

    const v8, 0x3fb5c28f    # 1.42f

    const v6, 0x3f0a3d71    # 0.54f

    const v9, -0x43dc28f6    # -0.01f

    const v10, 0x3ffae148    # 1.96f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, -0x3f200000    # -7.0f

    const v4, 0x40ddc28f    # 6.93f

    invoke-virtual {v2, v3, v4}, LE2/z;->l(FF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LE1/b;->b:Li0/f;

    return-object v0
.end method

.method public static final K(LL2/b;)Ljava/lang/Class;
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p0, LE2/e;

    invoke-interface {p0}, LE2/e;->a()Ljava/lang/Class;

    move-result-object p0

    const-string v0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>"

    invoke-static {v0, p0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final L(LL2/b;)Ljava/lang/Class;
    .locals 2

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p0, LE2/e;

    invoke-interface {p0}, LE2/e;->a()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    move-result v0

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v1, "short"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_0

    :cond_1
    const-class p0, Ljava/lang/Short;

    goto/16 :goto_0

    :sswitch_1
    const-string v1, "float"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const-class p0, Ljava/lang/Float;

    goto :goto_0

    :sswitch_2
    const-string v1, "boolean"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    const-class p0, Ljava/lang/Boolean;

    goto :goto_0

    :sswitch_3
    const-string v1, "void"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    const-class p0, Ljava/lang/Void;

    goto :goto_0

    :sswitch_4
    const-string v1, "long"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_0

    :cond_5
    const-class p0, Ljava/lang/Long;

    goto :goto_0

    :sswitch_5
    const-string v1, "char"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_0

    :cond_6
    const-class p0, Ljava/lang/Character;

    goto :goto_0

    :sswitch_6
    const-string v1, "byte"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_0

    :cond_7
    const-class p0, Ljava/lang/Byte;

    goto :goto_0

    :sswitch_7
    const-string v1, "int"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_0

    :cond_8
    const-class p0, Ljava/lang/Integer;

    goto :goto_0

    :sswitch_8
    const-string v1, "double"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_0

    :cond_9
    const-class p0, Ljava/lang/Double;

    :goto_0
    return-object p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x4f08842f -> :sswitch_8
        0x197ef -> :sswitch_7
        0x2e6108 -> :sswitch_6
        0x2e9356 -> :sswitch_5
        0x32c67c -> :sswitch_4
        0x375194 -> :sswitch_3
        0x3db6c28 -> :sswitch_2
        0x5d0225c -> :sswitch_1
        0x685847c -> :sswitch_0
    .end sparse-switch
.end method

.method public static final M(LD0/n;JLv0/N0;)I
    .locals 4

    if-eqz p3, :cond_0

    invoke-interface {p3}, Lv0/N0;->f()F

    move-result p3

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result v0

    invoke-virtual {p0, v0}, LD0/n;->c(F)I

    move-result v0

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result v1

    invoke-virtual {p0, v0}, LD0/n;->d(I)F

    move-result v2

    sub-float/2addr v2, p3

    cmpg-float v1, v1, v2

    const/4 v2, -0x1

    if-ltz v1, :cond_3

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result v1

    invoke-virtual {p0, v0}, LD0/n;->b(I)F

    move-result v3

    add-float/2addr v3, p3

    cmpl-float v1, v1, v3

    if-lez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v1

    neg-float v3, p3

    cmpg-float v1, v1, v3

    if-ltz v1, :cond_3

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p1

    iget p0, p0, LD0/n;->d:F

    add-float/2addr p0, p3

    cmpl-float p0, p1, p0

    if-lez p0, :cond_2

    goto :goto_1

    :cond_2
    return v0

    :cond_3
    :goto_1
    return v2
.end method

.method public static final N()Li0/f;
    .locals 15

    sget-object v0, LE1/b;->e:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.MoreHoriz"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const/high16 v2, 0x40c00000    # 6.0f

    const/high16 v3, 0x41200000    # 10.0f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v2

    const/high16 v7, -0x40000000    # -2.0f

    const v8, 0x3f666666    # 0.9f

    const v5, -0x40733333    # -1.1f

    const/4 v6, 0x0

    const/high16 v9, -0x40000000    # -2.0f

    const/high16 v10, 0x40000000    # 2.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v11, 0x3f666666    # 0.9f

    const/high16 v12, 0x40000000    # 2.0f

    invoke-virtual {v2, v11, v12, v12, v12}, LE2/z;->o(FFFF)V

    const v13, -0x4099999a    # -0.9f

    const/high16 v14, -0x40000000    # -2.0f

    invoke-virtual {v2, v12, v13, v12, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v13, v14, v14, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const/high16 v4, 0x41900000    # 18.0f

    invoke-virtual {v2, v4, v3}, LE2/z;->m(FF)V

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v11, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v12, v13, v12, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v13, v14, v14, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const/high16 v4, 0x41400000    # 12.0f

    invoke-virtual {v2, v4, v3}, LE2/z;->m(FF)V

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v11, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v12, v13, v12, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v13, v14, v14, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LE1/b;->e:Li0/f;

    return-object v0
.end method

.method public static final O(LB0/i;LB0/t;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    :cond_0
    return-object p0
.end method

.method public static final P()Li0/f;
    .locals 12

    sget-object v0, LE1/b;->f:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Person"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const/high16 v2, 0x41400000    # 12.0f

    invoke-static {v2, v2}, LB/j;->d(FF)LE2/z;

    move-result-object v10

    const/high16 v6, 0x40800000    # 4.0f

    const v7, -0x401ae148    # -1.79f

    const v4, 0x400d70a4    # 2.21f

    const/4 v5, 0x0

    const/high16 v8, 0x40800000    # 4.0f

    const/high16 v9, -0x3f800000    # -4.0f

    move-object v3, v10

    invoke-virtual/range {v3 .. v9}, LE2/z;->h(FFFFFF)V

    const v3, -0x401ae148    # -1.79f

    const/high16 v4, -0x3f800000    # -4.0f

    invoke-virtual {v10, v3, v4, v4, v4}, LE2/z;->o(FFFF)V

    const v3, 0x3fe51eb8    # 1.79f

    const/high16 v5, 0x40800000    # 4.0f

    invoke-virtual {v10, v4, v3, v4, v5}, LE2/z;->o(FFFF)V

    invoke-virtual {v10, v3, v5, v5, v5}, LE2/z;->o(FFFF)V

    invoke-virtual {v10}, LE2/z;->f()V

    const/high16 v11, 0x41600000    # 14.0f

    invoke-virtual {v10, v2, v11}, LE2/z;->m(FF)V

    const/high16 v6, -0x3f000000    # -8.0f

    const v7, 0x3fab851f    # 1.34f

    const v4, -0x3fd51eb8    # -2.67f

    const/4 v5, 0x0

    const/high16 v8, -0x3f000000    # -8.0f

    const/high16 v9, 0x40800000    # 4.0f

    move-object v3, v10

    invoke-virtual/range {v3 .. v9}, LE2/z;->h(FFFFFF)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-virtual {v10, v2}, LE2/z;->r(F)V

    const v6, 0x3ee66666    # 0.45f

    const/high16 v7, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const v5, 0x3f0ccccd    # 0.55f

    const/high16 v8, 0x3f800000    # 1.0f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual/range {v3 .. v9}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10, v11}, LE2/z;->j(F)V

    const/high16 v6, 0x3f800000    # 1.0f

    const v7, -0x4119999a    # -0.45f

    const v4, 0x3f0ccccd    # 0.55f

    const/4 v5, 0x0

    const/high16 v9, -0x40800000    # -1.0f

    invoke-virtual/range {v3 .. v9}, LE2/z;->h(FFFFFF)V

    const/high16 v2, -0x40800000    # -1.0f

    invoke-virtual {v10, v2}, LE2/z;->r(F)V

    const v6, -0x3f5570a4    # -5.33f

    const/high16 v7, -0x3f800000    # -4.0f

    const/4 v4, 0x0

    const v5, -0x3fd5c28f    # -2.66f

    const/high16 v8, -0x3f000000    # -8.0f

    const/high16 v9, -0x3f800000    # -4.0f

    invoke-virtual/range {v3 .. v9}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v10}, LE2/z;->f()V

    iget-object v2, v10, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LE1/b;->f:Li0/f;

    return-object v0
.end method

.method public static final Q(Ly/b0;Lb0/d;I)J
    .locals 4

    invoke-virtual {p0}, Ly/b0;->d()Ly/D0;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Ly/D0;->a:LD0/G;

    iget-object v0, v0, LD0/G;->b:LD0/n;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Ly/b0;->c()Ls0/r;

    move-result-object p0

    sget-object v1, LD0/E;->b:LC/r;

    if-eqz v0, :cond_2

    if-nez p0, :cond_1

    goto :goto_1

    :cond_1
    const-wide/16 v2, 0x0

    invoke-interface {p0, v2, v3}, Ls0/r;->M(J)J

    move-result-wide v2

    invoke-virtual {p1, v2, v3}, Lb0/d;->h(J)Lb0/d;

    move-result-object p0

    invoke-virtual {v0, p0, p2, v1}, LD0/n;->f(Lb0/d;ILC/r;)J

    move-result-wide p0

    goto :goto_2

    :cond_2
    :goto_1
    sget-wide p0, LD0/I;->b:J

    :goto_2
    return-wide p0
.end method

.method public static final R()Li0/f;
    .locals 13

    sget-object v0, LE1/b;->g:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.RemoveCircleOutline"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const/high16 v2, 0x40e00000    # 7.0f

    const/high16 v3, 0x41400000    # 12.0f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v2

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const v6, 0x3f0ccccd    # 0.55f

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v11, 0x41000000    # 8.0f

    invoke-virtual {v2, v11}, LE2/z;->j(F)V

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, -0x4119999a    # -0.45f

    const v5, 0x3f0ccccd    # 0.55f

    const/4 v6, 0x0

    const/high16 v10, -0x40800000    # -1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, -0x4119999a    # -0.45f

    const/high16 v5, -0x40800000    # -1.0f

    invoke-virtual {v2, v4, v5, v5, v5}, LE2/z;->o(FFFF)V

    const/high16 v4, 0x41300000    # 11.0f

    invoke-virtual {v2, v11, v4}, LE2/z;->k(FF)V

    const/high16 v7, -0x40800000    # -1.0f

    const v8, 0x3ee66666    # 0.45f

    const v5, -0x40f33333    # -0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const/high16 v12, 0x40000000    # 2.0f

    invoke-virtual {v2, v3, v12}, LE2/z;->m(FF)V

    const/high16 v7, 0x40000000    # 2.0f

    const v8, 0x40cf5c29    # 6.48f

    const v5, 0x40cf5c29    # 6.48f

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, 0x41400000    # 12.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->g(FFFFFF)V

    const v4, 0x408f5c29    # 4.48f

    const/high16 v5, 0x41200000    # 10.0f

    invoke-virtual {v2, v4, v5, v5, v5}, LE2/z;->o(FFFF)V

    const v4, -0x3f70a3d7    # -4.48f

    const/high16 v6, -0x3ee00000    # -10.0f

    invoke-virtual {v2, v5, v4, v5, v6}, LE2/z;->o(FFFF)V

    const v4, 0x418c28f6    # 17.52f

    invoke-virtual {v2, v4, v12, v3, v12}, LE2/z;->n(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const/high16 v4, 0x41a00000    # 20.0f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const/high16 v7, -0x3f000000    # -8.0f

    const v8, -0x3f9a3d71    # -3.59f

    const v5, -0x3f72e148    # -4.41f

    const/4 v6, 0x0

    const/high16 v9, -0x3f000000    # -8.0f

    const/high16 v10, -0x3f000000    # -8.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, 0x4065c28f    # 3.59f

    const/high16 v4, -0x3f000000    # -8.0f

    invoke-virtual {v2, v3, v4, v11, v4}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v11, v3, v11, v11}, LE2/z;->o(FFFF)V

    const v3, -0x3f9a3d71    # -3.59f

    invoke-virtual {v2, v3, v11, v4, v11}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LE1/b;->g:Li0/f;

    return-object v0
.end method

.method public static S(Landroid/os/Bundle;)LE1/e;
    .locals 2

    const-string v0, "android.support.v4.media.session.SESSION_TOKEN2"

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p0

    check-cast p0, Landroid/os/Bundle;

    if-nez p0, :cond_0

    return-object v1

    :cond_0
    const-class v0, LE1/b;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    const-string v0, "a"

    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p0

    instance-of v0, p0, Landroidx/versionedparcelable/ParcelImpl;

    if-eqz v0, :cond_1

    check-cast p0, Landroidx/versionedparcelable/ParcelImpl;

    iget-object p0, p0, Landroidx/versionedparcelable/ParcelImpl;->d:LE1/e;

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Invalid parcel"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-object v1
.end method

.method public static final T()Li0/f;
    .locals 17

    const v0, 0x3e4ccccd    # 0.2f

    const/high16 v1, 0x41100000    # 9.0f

    const/high16 v2, 0x41400000    # 12.0f

    const/high16 v3, 0x40800000    # 4.0f

    const/high16 v4, 0x40400000    # 3.0f

    sget-object v5, LE1/b;->i:Li0/f;

    if-eqz v5, :cond_0

    return-object v5

    :cond_0
    new-instance v5, Li0/e;

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-string v7, "Rounded.VolumeUp"

    const/high16 v8, 0x41c00000    # 24.0f

    const/high16 v9, 0x41c00000    # 24.0f

    const/high16 v10, 0x41c00000    # 24.0f

    const/high16 v11, 0x41c00000    # 24.0f

    const-wide/16 v12, 0x0

    const/16 v16, 0x60

    move-object v6, v5

    invoke-direct/range {v6 .. v16}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v6, Li0/G;->a:I

    new-instance v6, Lc0/S;

    sget-wide v7, Lc0/u;->b:J

    invoke-direct {v6, v7, v8}, Lc0/S;-><init>(J)V

    new-instance v7, LE2/z;

    const/4 v8, 0x3

    const/4 v9, 0x0

    invoke-direct {v7, v8, v9}, LE2/z;-><init>(IZ)V

    const/high16 v8, 0x41200000    # 10.0f

    invoke-virtual {v7, v4, v8}, LE2/z;->m(FF)V

    invoke-virtual {v7, v3}, LE2/z;->r(F)V

    const v12, 0x3ee66666    # 0.45f

    const/high16 v13, 0x3f800000    # 1.0f

    const/high16 v14, 0x3f800000    # 1.0f

    const/high16 v15, 0x3f800000    # 1.0f

    const/4 v10, 0x0

    const v11, 0x3f0ccccd    # 0.55f

    move-object v9, v7

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v4}, LE2/z;->j(F)V

    const v4, 0x40528f5c    # 3.29f

    invoke-virtual {v7, v4, v4}, LE2/z;->l(FF)V

    const v12, 0x3fdae148    # 1.71f

    const v13, 0x3e3851ec    # 0.18f

    const v14, 0x3fdae148    # 1.71f

    const v15, -0x40ca3d71    # -0.71f

    const v10, 0x3f2147ae    # 0.63f

    const v11, 0x3f2147ae    # 0.63f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const v4, 0x40cd1eb8    # 6.41f

    invoke-virtual {v7, v2, v4}, LE2/z;->k(FF)V

    const v12, -0x4075c28f    # -1.08f

    const v13, -0x40547ae1    # -1.34f

    const v14, -0x40251eb8    # -1.71f

    const/4 v10, 0x0

    const v11, -0x409c28f6    # -0.89f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x40e00000    # 7.0f

    invoke-virtual {v7, v4, v1}, LE2/z;->k(FF)V

    invoke-virtual {v7, v3, v1}, LE2/z;->k(FF)V

    const/high16 v12, -0x40800000    # -1.0f

    const v13, 0x3ee66666    # 0.45f

    const/high16 v14, -0x40800000    # -1.0f

    const/high16 v15, 0x3f800000    # 1.0f

    const v10, -0x40f33333    # -0.55f

    const/4 v11, 0x0

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    const/high16 v1, 0x41840000    # 16.5f

    invoke-virtual {v7, v1, v2}, LE2/z;->m(FF)V

    const v12, -0x407d70a4    # -1.02f

    const v13, -0x3fad70a4    # -3.29f

    const/high16 v14, -0x3fe00000    # -2.5f

    const v15, -0x3f7f0a3d    # -4.03f

    const/4 v10, 0x0

    const v11, -0x401d70a4    # -1.77f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const v1, 0x4100cccd    # 8.05f

    invoke-virtual {v7, v1}, LE2/z;->r(F)V

    const/high16 v12, 0x40200000    # 2.5f

    const/high16 v13, -0x3ff00000    # -2.25f

    const/high16 v14, 0x40200000    # 2.5f

    const v15, -0x3f7f5c29    # -4.02f

    const v10, 0x3fbd70a4    # 1.48f

    const v11, -0x40c51eb8    # -0.73f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    const/high16 v1, 0x41600000    # 14.0f

    const v2, 0x408e6666    # 4.45f

    invoke-virtual {v7, v1, v2}, LE2/z;->m(FF)V

    invoke-virtual {v7, v0}, LE2/z;->r(F)V

    const/high16 v12, 0x3e800000    # 0.25f

    const v13, 0x3f35c28f    # 0.71f

    const v14, 0x3f19999a    # 0.6f

    const v15, 0x3f59999a    # 0.85f

    const/4 v10, 0x0

    const v11, 0x3ec28f5c    # 0.38f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const/high16 v12, 0x41980000    # 19.0f

    const v13, 0x4110f5c3    # 9.06f

    const/high16 v14, 0x41980000    # 19.0f

    const/high16 v15, 0x41400000    # 12.0f

    const v10, 0x418970a4    # 17.18f

    const v11, 0x40d0f5c3    # 6.53f

    invoke-virtual/range {v9 .. v15}, LE2/z;->g(FFFFFF)V

    const v1, -0x40170a3d    # -1.82f

    const v2, 0x40af0a3d    # 5.47f

    const v3, -0x3f733333    # -4.4f

    const/high16 v4, 0x40d00000    # 6.5f

    invoke-virtual {v7, v1, v2, v3, v4}, LE2/z;->o(FFFF)V

    const v12, -0x40e66666    # -0.6f

    const v13, 0x3ef0a3d7    # 0.47f

    const v14, -0x40e66666    # -0.6f

    const v15, 0x3f59999a    # 0.85f

    const v10, -0x4147ae14    # -0.36f

    const v11, 0x3e0f5c29    # 0.14f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v0}, LE2/z;->r(F)V

    const v12, 0x3f2147ae    # 0.63f

    const v13, 0x3f88f5c3    # 1.07f

    const v14, 0x3f9ae148    # 1.21f

    const/4 v10, 0x0

    const v11, 0x3f2147ae    # 0.63f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    const/high16 v12, 0x41a80000    # 21.0f

    const v13, 0x417d70a4    # 15.84f

    const/high16 v14, 0x41a80000    # 21.0f

    const/high16 v15, 0x41400000    # 12.0f

    const v10, 0x4194cccd    # 18.6f

    const v11, 0x4198e148    # 19.11f

    invoke-virtual/range {v9 .. v15}, LE2/z;->g(FFFFFF)V

    const v0, -0x3fe66666    # -2.4f

    const v1, -0x3f1c7ae1    # -7.11f

    const v2, -0x3f46b852    # -5.79f

    const v3, -0x3ef9999a    # -8.4f

    invoke-virtual {v7, v0, v1, v2, v3}, LE2/z;->o(FFFF)V

    const v12, -0x40651eb8    # -1.21f

    const v13, 0x3e6147ae    # 0.22f

    const v14, -0x40651eb8    # -1.21f

    const v15, 0x3f59999a    # 0.85f

    const v10, -0x40eb851f    # -0.58f

    const v11, -0x41947ae1    # -0.23f

    invoke-virtual/range {v9 .. v15}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    iget-object v0, v7, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v5, v0, v6}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v5}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LE1/b;->i:Li0/f;

    return-object v0
.end method

.method public static final U(I)Z
    .locals 1

    invoke-static {p0}, Ljava/lang/Character;->getType(I)I

    move-result p0

    const/16 v0, 0x17

    if-eq p0, v0, :cond_1

    const/16 v0, 0x14

    if-eq p0, v0, :cond_1

    const/16 v0, 0x16

    if-eq p0, v0, :cond_1

    const/16 v0, 0x1e

    if-eq p0, v0, :cond_1

    const/16 v0, 0x1d

    if-eq p0, v0, :cond_1

    const/16 v0, 0x18

    if-eq p0, v0, :cond_1

    const/16 v0, 0x15

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static final V(I)Z
    .locals 1

    invoke-static {p0}, Ljava/lang/Character;->isWhitespace(I)Z

    move-result v0

    if-nez v0, :cond_1

    const/16 v0, 0xa0

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static final W(I)Z
    .locals 2

    invoke-static {p0}, LE1/b;->V(I)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Ljava/lang/Character;->getType(I)I

    move-result v0

    const/16 v1, 0xe

    if-eq v0, v1, :cond_1

    const/16 v1, 0xd

    if-eq v0, v1, :cond_1

    const/16 v0, 0xa

    if-ne p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x0

    :goto_1
    return p0
.end method

.method public static final X(FJ)J
    .locals 1

    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_1

    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float v0, p0, v0

    if-ltz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, Lc0/u;->e(J)F

    move-result v0

    mul-float/2addr v0, p0

    invoke-static {v0, p1, p2}, Lc0/u;->c(FJ)J

    move-result-wide p1

    :cond_1
    :goto_0
    return-wide p1
.end method

.method public static final Y(Ljava/util/List;)Ljava/lang/String;
    .locals 10

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    invoke-static {v2}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_1

    :cond_0
    const/4 v4, 0x0

    :goto_1
    add-int/2addr v4, v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    const-string v1, "<get-entries>(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, LV1/h1;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LV1/h1;-><init>(I)V

    new-instance v2, LV1/i1;

    const/4 v4, 0x0

    invoke-direct {v2, v1, v4}, LV1/i1;-><init>(Ljava/util/Comparator;I)V

    invoke-static {v0, v2}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x2

    invoke-static {v0, v1}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-instance v4, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lcom/ar/music/app/data/ModelsKt;->moodLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    const/4 v7, 0x0

    const/4 v8, 0x0

    const-string v5, " & "

    const/4 v6, 0x0

    const/16 v9, 0x3e

    invoke-static/range {v4 .. v9}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_3

    const-string v0, "Your"

    :cond_3
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    if-ne p0, v3, :cond_4

    const-string p0, "play"

    goto :goto_3

    :cond_4
    const-string p0, "plays"

    :goto_3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " picks \u00b7 from your last "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static Z(J)I
    .locals 2

    const-wide/32 v0, 0x7fffffff

    cmp-long v0, p0, v0

    if-lez v0, :cond_0

    const p0, 0x7fffffff

    return p0

    :cond_0
    const-wide/32 v0, -0x80000000

    cmp-long v0, p0, v0

    if-gez v0, :cond_1

    const/high16 p0, -0x80000000

    return p0

    :cond_1
    long-to-int p0, p0

    return p0
.end method

.method public static final a(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V
    .locals 44

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v0, p2

    move/from16 v15, p3

    const v1, -0x2355746b

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v15, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v15

    goto :goto_1

    :cond_1
    move v1, v15

    :goto_1
    and-int/lit8 v4, v15, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v1, v4

    :cond_3
    move/from16 v25, v1

    and-int/lit8 v1, v25, 0x13

    const/16 v4, 0x12

    if-ne v1, v4, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    goto/16 :goto_5

    :cond_5
    :goto_3
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v13, v1

    check-cast v13, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v14, v1

    check-cast v14, LW1/b;

    sget-object v1, LV/n;->a:LV/n;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    const/4 v12, 0x6

    int-to-float v5, v12

    const/4 v6, 0x0

    const/4 v11, 0x1

    invoke-static {v1, v6, v5, v11}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v1

    sget-object v5, LV/b;->m:LV/h;

    sget-object v6, Lt/i;->f:Lt/d;

    const/16 v7, 0x36

    invoke-static {v6, v5, v0, v7}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v9, v0, LJ/p;->O:Z

    if-eqz v9, :cond_6

    invoke-virtual {v0, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_4
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v0, LJ/p;->O:Z

    if-nez v7, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8

    :cond_7
    invoke-static {v6, v0, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v9, v14, LW1/b;->k:LD0/J;

    iget-wide v7, v13, LW1/a;->d:J

    invoke-static {v4}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    and-int/lit8 v22, v25, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v10, 0x0

    move-wide/from16 v20, v7

    move-object v7, v10

    const/4 v8, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v26, v9

    move-wide/from16 v9, v16

    const/16 v16, 0x0

    move-object/from16 v11, v16

    move-object/from16 v12, v16

    const-wide/16 v16, 0x0

    move-object/from16 v27, v13

    move-object/from16 v28, v14

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0xfff8

    move-object/from16 v0, p0

    move-wide/from16 v2, v20

    move-object/from16 v20, v26

    move-object/from16 v21, p2

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    sget-object v34, LI0/y;->i:LI0/y;

    const/16 v41, 0x0

    const/16 v42, 0x0

    move-object/from16 v1, v28

    iget-object v0, v1, LW1/b;->k:LD0/J;

    const-wide/16 v30, 0x0

    const-wide/16 v32, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const v43, 0xfffffb

    move-object/from16 v29, v0

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    const v0, 0x3f99999a    # 1.2f

    invoke-static {v0}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    new-instance v12, LO0/g;

    const/4 v0, 0x6

    invoke-direct {v12, v0}, LO0/g;-><init>(I)V

    shr-int/lit8 v0, v25, 0x3

    and-int/lit8 v22, v0, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v0, v27

    iget-wide v2, v0, LW1/a;->b:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x2

    const/16 v23, 0xc00

    const v24, 0xddf8

    move-object/from16 v0, p1

    move-object/from16 v21, p2

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, p2

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_5
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_9

    new-instance v1, LV1/d;

    const/4 v2, 0x1

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v5, p3

    invoke-direct {v1, v5, v2, v3, v4}, LV1/d;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_9
    return-void
.end method

.method public static a0(LK2/d;I)LK2/b;
    .locals 2

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    if-lez p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v0, :cond_2

    iget v0, p0, LK2/b;->f:I

    if-lez v0, :cond_1

    goto :goto_1

    :cond_1
    neg-int p1, p1

    :goto_1
    new-instance v0, LK2/b;

    iget v1, p0, LK2/b;->d:I

    iget p0, p0, LK2/b;->e:I

    invoke-direct {v0, v1, p0, p1}, LK2/b;-><init>(III)V

    return-object v0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Step must be positive, was: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v0, 0x2e

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static b()LP0/c;
    .locals 2

    new-instance v0, LP0/c;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v1}, LP0/c;-><init>(FF)V

    return-object v0
.end method

.method public static b0(Ljava/util/Collection;)[I
    .locals 4

    instance-of v0, p0, Lc2/b;

    if-eqz v0, :cond_0

    check-cast p0, Lc2/b;

    iget v0, p0, Lc2/b;->e:I

    iget v1, p0, Lc2/b;->f:I

    iget-object p0, p0, Lc2/b;->d:[I

    invoke-static {p0, v0, v1}, Ljava/util/Arrays;->copyOfRange([III)[I

    move-result-object p0

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Collection;->toArray()[Ljava/lang/Object;

    move-result-object p0

    array-length v0, p0

    new-array v1, v0, [I

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v3, p0, v2

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-object v1
.end method

.method public static final c(Ljava/lang/String;LJ/p;I)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v15, p1

    move/from16 v13, p2

    const v1, -0x61c0af30

    invoke-virtual {v15, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v13, 0x6

    const/4 v2, 0x2

    if-nez v1, :cond_1

    invoke-virtual {v15, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    or-int/2addr v1, v13

    move v8, v1

    goto :goto_1

    :cond_1
    move v8, v13

    :goto_1
    and-int/lit8 v1, v8, 0x3

    if-ne v1, v2, :cond_3

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    move-object v1, v15

    goto/16 :goto_4

    :cond_3
    :goto_2
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, LW1/a;

    sget-object v1, LV/b;->n:LV/h;

    const/4 v2, 0x7

    int-to-float v2, v2

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    sget-object v3, LV/n;->a:LV/n;

    const/16 v4, 0x36

    invoke-static {v2, v1, v15, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v2, v15, LJ/p;->P:I

    invoke-virtual/range {p1 .. p1}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p1 .. p1}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_4

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_4
    invoke-virtual/range {p1 .. p1}, LJ/p;->i0()V

    :goto_3
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_5

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    :cond_5
    invoke-static {v2, v15, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_6
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Landroid/support/v4/media/session/b;->M()Li0/f;

    move-result-object v1

    iget-wide v4, v9, LW1/a;->k:J

    const/16 v2, 0xd

    int-to-float v2, v2

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    const/16 v7, 0x1b0

    const/4 v2, 0x0

    move-object/from16 v6, p1

    invoke-static/range {v1 .. v7}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/b;

    iget-object v14, v1, LW1/b;->k:LD0/J;

    and-int/lit8 v22, v8, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    iget-wide v2, v9, LW1/a;->c:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v20, v14

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0xfffa

    move-object/from16 v0, p0

    move-object/from16 v21, p1

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    move-object/from16 v1, p1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_4
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v1, LV1/w;

    const/4 v2, 0x3

    move-object/from16 v3, p0

    move/from16 v4, p2

    invoke-direct {v1, v3, v4, v2}, LV1/w;-><init>(Ljava/lang/Object;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_7
    return-void
.end method

.method public static final c0(LJ0/w;)Landroid/view/inputmethod/ExtractedText;
    .locals 4

    new-instance v0, Landroid/view/inputmethod/ExtractedText;

    invoke-direct {v0}, Landroid/view/inputmethod/ExtractedText;-><init>()V

    iget-object v1, p0, LJ0/w;->a:LD0/g;

    iget-object v1, v1, LD0/g;->a:Ljava/lang/String;

    iput-object v1, v0, Landroid/view/inputmethod/ExtractedText;->text:Ljava/lang/CharSequence;

    const/4 v2, 0x0

    iput v2, v0, Landroid/view/inputmethod/ExtractedText;->startOffset:I

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialEndOffset:I

    const/4 v1, -0x1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialStartOffset:I

    iget-wide v1, p0, LJ0/w;->b:J

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result v3

    iput v3, v0, Landroid/view/inputmethod/ExtractedText;->selectionStart:I

    invoke-static {v1, v2}, LD0/I;->d(J)I

    move-result v1

    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->selectionEnd:I

    iget-object p0, p0, LJ0/w;->a:LD0/g;

    iget-object p0, p0, LD0/g;->a:Ljava/lang/String;

    const/16 v1, 0xa

    invoke-static {p0, v1}, LN2/o;->w0(Ljava/lang/CharSequence;C)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    iput p0, v0, Landroid/view/inputmethod/ExtractedText;->flags:I

    return-object v0
.end method

.method public static d(Ljava/lang/String;Landroid/content/res/AssetManager;LI0/y;II)LI0/a;
    .locals 7

    and-int/lit8 p4, p4, 0x8

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move v5, v0

    goto :goto_0

    :cond_0
    move v5, p3

    :goto_0
    new-array p3, v0, [LI0/u;

    new-instance v6, LI0/x;

    new-instance p4, LE2/z;

    const/4 v0, 0x3

    invoke-direct {p4, v0}, LE2/z;-><init>(I)V

    iget v0, p2, LI0/y;->d:I

    const/4 v1, 0x1

    if-gt v1, v0, :cond_2

    const/16 v1, 0x3e9

    if-ge v0, v1, :cond_2

    new-instance v1, LI0/w;

    invoke-direct {v1, v0}, LI0/w;-><init>(I)V

    iget-object v0, p4, LE2/z;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    int-to-float v1, v5

    const/4 v2, 0x0

    cmpg-float v2, v2, v1

    if-gtz v2, :cond_1

    const/high16 v2, 0x3f800000    # 1.0f

    cmpg-float v2, v1, v2

    if-gtz v2, :cond_1

    new-instance v2, LI0/v;

    invoke-direct {v2, v1}, LI0/v;-><init>(F)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p4, p3}, LE2/z;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p3

    new-array p3, p3, [LI0/u;

    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [LI0/u;

    invoke-direct {v6, p3}, LI0/x;-><init>([LI0/u;)V

    new-instance p3, LI0/a;

    move-object v1, p3

    move-object v2, p1

    move-object v3, p0

    move-object v4, p2

    invoke-direct/range {v1 .. v6}, LI0/a;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;LI0/y;ILI0/x;)V

    return-object p3

    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "\'ital\' must be in 0.0f..1.0f. Actual: "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    const-string p0, "\'wght\' value must be in [1, 1000]. Actual: "

    invoke-static {v0, p0}, LB/j;->g(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static d0(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x41

    if-lt v2, v3, :cond_2

    const/16 v4, 0x5a

    if-gt v2, v4, :cond_2

    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    :goto_1
    if-ge v1, v0, :cond_1

    aget-char v2, p0, v1

    if-lt v2, v3, :cond_0

    if-gt v2, v4, :cond_0

    xor-int/lit8 v2, v2, 0x20

    int-to-char v2, v2

    aput-char v2, p0, v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-static {p0}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-object p0
.end method

.method public static final e(Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLV1/j4;LV1/S2;LV/q;LJ/p;I)V
    .locals 49

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v0, p4

    move/from16 v15, p5

    move-object/from16 v14, p7

    move-object/from16 v13, p8

    move-object/from16 v12, p9

    move/from16 v11, p10

    const v4, 0x7098d291

    invoke-virtual {v12, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v11, 0x6

    if-nez v4, :cond_2

    and-int/lit8 v4, v11, 0x8

    if-nez v4, :cond_0

    invoke-virtual {v12, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_0

    :cond_0
    invoke-virtual {v12, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    :goto_0
    if-eqz v4, :cond_1

    const/4 v4, 0x4

    goto :goto_1

    :cond_1
    const/4 v4, 0x2

    :goto_1
    or-int/2addr v4, v11

    goto :goto_2

    :cond_2
    move v4, v11

    :goto_2
    and-int/lit8 v5, v11, 0x30

    if-nez v5, :cond_4

    invoke-virtual {v12, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/16 v5, 0x20

    goto :goto_3

    :cond_3
    const/16 v5, 0x10

    :goto_3
    or-int/2addr v4, v5

    :cond_4
    and-int/lit16 v5, v11, 0x180

    if-nez v5, :cond_6

    invoke-virtual {v12, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    const/16 v5, 0x100

    goto :goto_4

    :cond_5
    const/16 v5, 0x80

    :goto_4
    or-int/2addr v4, v5

    :cond_6
    and-int/lit16 v5, v11, 0xc00

    move-object/from16 v7, p3

    if-nez v5, :cond_8

    invoke-virtual {v12, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    const/16 v5, 0x800

    goto :goto_5

    :cond_7
    const/16 v5, 0x400

    :goto_5
    or-int/2addr v4, v5

    :cond_8
    and-int/lit16 v5, v11, 0x6000

    if-nez v5, :cond_a

    invoke-virtual {v12, v0}, LJ/p;->h(Z)Z

    move-result v5

    if-eqz v5, :cond_9

    const/16 v5, 0x4000

    goto :goto_6

    :cond_9
    const/16 v5, 0x2000

    :goto_6
    or-int/2addr v4, v5

    :cond_a
    const/high16 v5, 0x30000

    and-int/2addr v5, v11

    if-nez v5, :cond_c

    invoke-virtual {v12, v15}, LJ/p;->h(Z)Z

    move-result v5

    if-eqz v5, :cond_b

    const/high16 v5, 0x20000

    goto :goto_7

    :cond_b
    const/high16 v5, 0x10000

    :goto_7
    or-int/2addr v4, v5

    :cond_c
    const/high16 v5, 0xc00000

    and-int/2addr v5, v11

    const/high16 v41, 0x1000000

    if-nez v5, :cond_f

    and-int v5, v11, v41

    if-nez v5, :cond_d

    invoke-virtual {v12, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_8

    :cond_d
    invoke-virtual {v12, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_8
    if-eqz v5, :cond_e

    const/high16 v5, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v5, 0x400000

    :goto_9
    or-int/2addr v4, v5

    :cond_f
    const/high16 v5, 0x6000000

    and-int/2addr v5, v11

    if-nez v5, :cond_11

    invoke-virtual {v12, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_10

    const/high16 v5, 0x4000000

    goto :goto_a

    :cond_10
    const/high16 v5, 0x2000000

    :goto_a
    or-int/2addr v4, v5

    :cond_11
    move/from16 v42, v4

    const v4, 0x2412493

    and-int v4, v42, v4

    const v5, 0x2412492

    if-ne v4, v5, :cond_13

    invoke-virtual/range {p9 .. p9}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_12

    goto :goto_b

    :cond_12
    invoke-virtual/range {p9 .. p9}, LJ/p;->Q()V

    move-object v0, v12

    goto/16 :goto_26

    :cond_13
    :goto_b
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v12, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LW1/a;

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v12, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/b;

    sget-object v6, Lt/i;->c:Lt/c;

    sget-object v8, LV/b;->p:LV/g;

    const/4 v10, 0x0

    invoke-static {v6, v8, v12, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v8, v12, LJ/p;->P:I

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v12, v13}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    sget-object v21, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    move-object/from16 v21, v4

    iget-boolean v4, v12, LJ/p;->O:Z

    if-eqz v4, :cond_14

    invoke-virtual {v12, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_14
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_c
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, v12, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v12, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v12, LJ/p;->O:Z

    if-nez v7, :cond_15

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v7, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_16

    :cond_15
    invoke-static {v8, v12, v8, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    sget-object v13, Lu0/j;->d:Lu0/h;

    invoke-static {v13, v12, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, LV/n;->a:LV/n;

    sget-object v7, Lx/e;->a:Lx/d;

    invoke-static {v10, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    iget-wide v0, v5, LW1/a;->j:J

    sget-object v8, Lc0/p;->a:LI0/E;

    invoke-static {v7, v0, v1, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v0

    const/16 v1, 0xa

    int-to-float v7, v1

    const/4 v8, 0x5

    int-to-float v8, v8

    invoke-static {v0, v7, v8}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v8, LV/b;->n:LV/h;

    const/4 v1, 0x6

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    const/16 v14, 0x36

    invoke-static {v1, v8, v12, v14}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v14, v12, LJ/p;->P:I

    move/from16 v22, v7

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v12, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    move-object/from16 v23, v8

    iget-boolean v8, v12, LJ/p;->O:Z

    if-eqz v8, :cond_17

    invoke-virtual {v12, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_17
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_d
    invoke-static {v4, v12, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6, v12, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v12, LJ/p;->O:Z

    if-nez v1, :cond_18

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v1, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    :cond_18
    invoke-static {v14, v12, v14, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_19
    invoke-static {v13, v12, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v0

    const/16 v1, 0xd

    int-to-float v1, v1

    invoke-static {v10, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v1

    iget-wide v7, v5, LW1/a;->h:J

    const/16 v24, 0x1b0

    move-object v14, v4

    move-object/from16 v43, v21

    move-object v4, v0

    move-object v0, v5

    const/4 v5, 0x0

    move-object/from16 v44, v6

    move-object v6, v1

    move/from16 v1, v22

    move-object/from16 v45, v23

    move-object/from16 v46, v9

    move-object/from16 v9, p9

    move-object v15, v10

    move/from16 v10, v24

    invoke-static/range {v4 .. v10}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v2, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "toUpperCase(...)"

    invoke-static {v5, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v10, v43

    iget-object v5, v10, LW1/b;->e:LD0/J;

    const-wide/high16 v6, 0x4023000000000000L    # 9.5

    invoke-static {v6, v7}, Lp3/l;->L(D)J

    move-result-wide v19

    const-wide v6, 0x3ff6666666666666L    # 1.4

    invoke-static {v6, v7}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff7d

    move-object/from16 v16, v5

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v36

    const/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v17, 0x0

    iget-wide v5, v0, LW1/a;->h:J

    move-wide/from16 v18, v5

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v39, 0x0

    const v40, 0xfffa

    move-object/from16 v16, v4

    move-object/from16 v37, p9

    invoke-static/range {v16 .. v40}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v9, 0x1

    invoke-virtual {v12, v9}, LJ/p;->q(Z)V

    const/16 v4, 0xc

    int-to-float v4, v4

    invoke-static {v15, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v12, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v16

    invoke-static/range {p9 .. p9}, LV1/C0;->w(LJ/p;)Z

    move-result v4

    if-eqz v4, :cond_1a

    const/16 v4, 0x1e

    :goto_e
    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v4

    move-wide/from16 v20, v4

    goto :goto_f

    :cond_1a
    const/16 v4, 0x26

    goto :goto_e

    :goto_f
    invoke-static/range {p9 .. p9}, LV1/C0;->w(LJ/p;)Z

    move-result v4

    if-eqz v4, :cond_1b

    const/16 v4, 0x21

    :goto_10
    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v4

    move-wide/from16 v27, v4

    goto :goto_11

    :cond_1b
    const/16 v4, 0x29

    goto :goto_10

    :goto_11
    const/16 v29, 0x0

    const/16 v30, 0x0

    iget-object v4, v10, LW1/b;->g:LD0/J;

    const-wide/16 v18, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const v31, 0xfdfffd

    move-object/from16 v17, v4

    invoke-static/range {v17 .. v31}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v36

    const/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v17, 0x0

    iget-wide v4, v0, LW1/a;->b:J

    move-wide/from16 v18, v4

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x2

    const/16 v32, 0x0

    const/16 v33, 0x3

    const/16 v34, 0x0

    const/16 v39, 0xc30

    const v40, 0xd7fa

    move-object/from16 v37, p9

    invoke-static/range {v16 .. v40}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v4, 0x7

    int-to-float v4, v4

    invoke-static {v15, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v12, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, " \u00b7 "

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    sget-object v22, LI0/y;->i:LI0/y;

    const/16 v29, 0x0

    const/16 v30, 0x0

    iget-object v4, v10, LW1/b;->j:LD0/J;

    const-wide/16 v18, 0x0

    const-wide/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    const v31, 0xfffffb

    move-object/from16 v17, v4

    invoke-static/range {v17 .. v31}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v36

    const/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v17, 0x0

    iget-wide v4, v0, LW1/a;->c:J

    move-wide/from16 v18, v4

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x2

    const/16 v32, 0x0

    const/16 v33, 0x2

    const/16 v34, 0x0

    const/16 v39, 0xc30

    const v40, 0xd7fa

    move-object/from16 v37, p9

    invoke-static/range {v16 .. v40}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static {v15, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v12, v1}, Lt/b;->b(LJ/p;LV/q;)V

    shr-int/lit8 v1, v42, 0x9

    const/16 v7, 0xe

    and-int/lit8 v38, v1, 0xe

    const/16 v35, 0x0

    iget-object v1, v10, LW1/b;->j:LD0/J;

    move-object/from16 v36, v1

    const/16 v17, 0x0

    iget-wide v4, v0, LW1/a;->c:J

    move-wide/from16 v18, v4

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x2

    const/16 v32, 0x0

    const/16 v33, 0x4

    const/16 v34, 0x0

    const/16 v39, 0xc30

    const v40, 0xd7fa

    move-object/from16 v16, p3

    move-object/from16 v37, p9

    invoke-static/range {v16 .. v40}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v1, 0x10

    int-to-float v1, v1

    invoke-static {v15, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v12, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v1, 0x9

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    move-object/from16 v4, v45

    const/16 v5, 0x36

    invoke-static {v1, v4, v12, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v4, v12, LJ/p;->P:I

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v12, v15}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    iget-boolean v7, v12, LJ/p;->O:Z

    if-eqz v7, :cond_1c

    invoke-virtual {v12, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_12

    :cond_1c
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_12
    invoke-static {v14, v12, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v1, v44

    invoke-static {v1, v12, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v12, LJ/p;->O:Z

    if-nez v1, :cond_1d

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    :cond_1d
    move-object/from16 v1, v46

    invoke-static {v4, v12, v4, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1e
    invoke-static {v13, v12, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move/from16 v1, p5

    if-eqz v1, :cond_1f

    const-string v4, "Pause"

    :goto_13
    move-object/from16 v16, v4

    goto :goto_14

    :cond_1f
    const-string v4, "Play radio"

    goto :goto_13

    :goto_14
    const v4, 0x8cfbf21

    invoke-virtual {v12, v4}, LJ/p;->V(I)V

    const/high16 v4, 0x70000

    and-int v4, v42, v4

    const/high16 v5, 0x20000

    if-ne v4, v5, :cond_20

    move v4, v9

    goto :goto_15

    :cond_20
    const/4 v4, 0x0

    :goto_15
    const/high16 v5, 0x1c00000

    and-int v5, v42, v5

    const/high16 v6, 0x800000

    if-eq v5, v6, :cond_22

    and-int v7, v42, v41

    move-object/from16 v14, p7

    if-eqz v7, :cond_21

    invoke-virtual {v12, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_21

    goto :goto_16

    :cond_21
    const/4 v7, 0x0

    goto :goto_17

    :cond_22
    move-object/from16 v14, p7

    :goto_16
    move v7, v9

    :goto_17
    or-int/2addr v4, v7

    and-int/lit8 v7, v42, 0xe

    const/4 v11, 0x4

    if-eq v7, v11, :cond_25

    and-int/lit8 v13, v42, 0x8

    if-eqz v13, :cond_23

    move-object/from16 v13, p0

    invoke-virtual {v12, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_24

    goto :goto_18

    :cond_23
    move-object/from16 v13, p0

    :cond_24
    const/16 v17, 0x0

    goto :goto_19

    :cond_25
    move-object/from16 v13, p0

    :goto_18
    move/from16 v17, v9

    :goto_19
    or-int v4, v4, v17

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    sget-object v11, LJ/l;->a:LJ/W;

    if-nez v4, :cond_26

    if-ne v9, v11, :cond_27

    :cond_26
    new-instance v9, LV1/U0;

    const/4 v4, 0x1

    invoke-direct {v9, v1, v14, v13, v4}, LV1/U0;-><init>(ZLV1/S2;Ljava/lang/Object;I)V

    invoke-virtual {v12, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_27
    move-object/from16 v17, v9

    check-cast v17, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v12, v4}, LJ/p;->q(Z)V

    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v19

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/high16 v27, 0x6030000

    const/16 v28, 0x2d4

    move-object/from16 v26, p9

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v9, 0x8cfe229

    invoke-virtual {v12, v9}, LJ/p;->V(I)V

    if-eq v5, v6, :cond_29

    and-int v9, v42, v41

    if-eqz v9, :cond_28

    invoke-virtual {v12, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_28

    goto :goto_1a

    :cond_28
    move v9, v4

    const/4 v6, 0x4

    goto :goto_1b

    :cond_29
    :goto_1a
    const/4 v6, 0x4

    const/4 v9, 0x1

    :goto_1b
    if-eq v7, v6, :cond_2b

    and-int/lit8 v6, v42, 0x8

    if-eqz v6, :cond_2a

    invoke-virtual {v12, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2a

    goto :goto_1c

    :cond_2a
    move v6, v4

    goto :goto_1d

    :cond_2b
    :goto_1c
    const/4 v6, 0x1

    :goto_1d
    or-int/2addr v6, v9

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v6, :cond_2c

    if-ne v9, v11, :cond_2d

    :cond_2c
    new-instance v9, LV1/P;

    const/4 v6, 0x3

    invoke-direct {v9, v14, v13, v6}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v12, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2d
    move-object/from16 v17, v9

    check-cast v17, LD2/a;

    invoke-virtual {v12, v4}, LJ/p;->q(Z)V

    invoke-static {}, La/a;->m0()Li0/f;

    move-result-object v20

    const/16 v24, 0x1

    const/16 v25, 0x0

    const-string v16, "View album"

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const v27, 0x6000006

    const/16 v28, 0x2ec

    move-object/from16 v26, p9

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    if-eqz p4, :cond_2e

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v6

    goto :goto_1e

    :cond_2e
    invoke-static {}, Lp3/d;->B()Li0/f;

    move-result-object v6

    :goto_1e
    move v9, v5

    if-eqz p4, :cond_2f

    iget-wide v4, v0, LW1/a;->h:J

    goto :goto_1f

    :cond_2f
    iget-wide v4, v0, LW1/a;->b:J

    :goto_1f
    const/16 v1, 0x2c

    int-to-float v1, v1

    if-eqz p4, :cond_30

    const-string v16, "Remove from Liked Songs"

    goto :goto_20

    :cond_30
    const-string v16, "Add to Liked Songs"

    :goto_20
    const v2, 0x8d005bb

    invoke-virtual {v12, v2}, LJ/p;->V(I)V

    const/high16 v2, 0x800000

    if-eq v9, v2, :cond_32

    and-int v2, v42, v41

    if-eqz v2, :cond_31

    invoke-virtual {v12, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_31

    goto :goto_22

    :cond_31
    const/4 v2, 0x0

    :goto_21
    const/4 v9, 0x4

    goto :goto_23

    :cond_32
    :goto_22
    const/4 v2, 0x1

    goto :goto_21

    :goto_23
    if-eq v7, v9, :cond_34

    and-int/lit8 v7, v42, 0x8

    if-eqz v7, :cond_33

    invoke-virtual {v12, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_33

    goto :goto_24

    :cond_33
    const/4 v7, 0x0

    goto :goto_25

    :cond_34
    :goto_24
    const/4 v7, 0x1

    :goto_25
    or-int/2addr v2, v7

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v2, :cond_35

    if-ne v7, v11, :cond_36

    :cond_35
    new-instance v7, LV1/P;

    const/4 v2, 0x4

    invoke-direct {v7, v14, v13, v2}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v12, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_36
    move-object v2, v7

    check-cast v2, LD2/a;

    const/4 v7, 0x0

    invoke-virtual {v12, v7}, LJ/p;->q(Z)V

    new-instance v11, Lc0/u;

    invoke-direct {v11, v4, v5}, Lc0/u;-><init>(J)V

    const v4, 0xe000

    and-int v4, v42, v4

    const/high16 v5, 0x180000

    or-int v17, v4, v5

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/16 v20, 0x2a4

    move-object v4, v6

    move-object v5, v2

    move-object v6, v7

    const/16 v2, 0xe

    move-object/from16 v7, v16

    move-object/from16 v47, v8

    move/from16 v8, p4

    const/4 v2, 0x1

    move-object/from16 v48, v10

    move v10, v1

    move-object v1, v11

    move/from16 v11, v18

    move-object v12, v1

    move/from16 v13, v19

    move-object/from16 v14, p9

    move-object v1, v15

    move/from16 v15, v17

    move/from16 v16, v20

    invoke-static/range {v4 .. v16}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    move-object/from16 v4, p9

    invoke-virtual {v4, v2}, LJ/p;->q(Z)V

    const/16 v5, 0xe

    int-to-float v5, v5

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v4, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v1}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v47

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " mood \u00b7 Mood radio \u00b7 AR Stream"

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v5, 0xa

    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v9

    const-wide v5, 0x3fd999999999999aL    # 0.4

    invoke-static {v5, v6}, Lp3/l;->L(D)J

    move-result-wide v14

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v5, v48

    iget-object v6, v5, LW1/b;->e:LD0/J;

    const-wide/16 v7, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v16, 0x0

    const v20, 0xffff7d

    invoke-static/range {v6 .. v20}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    const/16 v23, 0x0

    const/16 v26, 0x0

    const/4 v5, 0x0

    iget-wide v6, v0, LW1/a;->d:J

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x2

    const/16 v22, 0x0

    const/16 v27, 0xc00

    const v28, 0xdffa

    move-object v0, v4

    move-object v4, v1

    move-object/from16 v25, p9

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    :goto_26
    invoke-virtual/range {p9 .. p9}, LJ/p;->u()LJ/s0;

    move-result-object v11

    if-eqz v11, :cond_37

    new-instance v12, LV1/W0;

    move-object v0, v12

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move/from16 v10, p10

    invoke-direct/range {v0 .. v10}, LV1/W0;-><init>(Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLV1/j4;LV1/S2;LV/q;I)V

    iput-object v12, v11, LJ/s0;->d:LD2/e;

    :cond_37
    return-void
.end method

.method public static final e0(F)Ljava/lang/String;
    .locals 5

    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p0, "NaN"

    return-object p0

    :cond_0
    invoke-static {p0}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    cmpg-float p0, p0, v0

    if-gez p0, :cond_1

    const-string p0, "-Infinity"

    goto :goto_0

    :cond_1
    const-string p0, "Infinity"

    :goto_0
    return-object p0

    :cond_2
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/high16 v1, 0x41200000    # 10.0f

    float-to-double v1, v1

    int-to-double v3, v0

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v1

    double-to-float v1, v1

    mul-float/2addr p0, v1

    float-to-int v2, p0

    int-to-float v3, v2

    sub-float/2addr p0, v3

    const/high16 v3, 0x3f000000    # 0.5f

    cmpl-float p0, p0, v3

    if-ltz p0, :cond_3

    add-int/lit8 v2, v2, 0x1

    :cond_3
    int-to-float p0, v2

    div-float/2addr p0, v1

    if-lez v0, :cond_4

    invoke-static {p0}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object p0

    goto :goto_1

    :cond_4
    float-to-int p0, p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    :goto_1
    return-object p0
.end method

.method public static final f(Lcom/ar/music/app/data/Track;ZZLV1/j4;LV1/S2;ZLJ/p;I)V
    .locals 20

    move-object/from16 v10, p0

    move/from16 v11, p1

    move/from16 v12, p2

    move-object/from16 v13, p3

    move-object/from16 v14, p4

    move/from16 v15, p5

    move-object/from16 v9, p6

    move/from16 v8, p7

    const v0, -0x562d060a

    invoke-virtual {v9, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v8, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v8, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v9, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v9, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v8

    goto :goto_2

    :cond_2
    move v0, v8

    :goto_2
    and-int/lit8 v1, v8, 0x30

    if-nez v1, :cond_4

    invoke-virtual {v9, v11}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x20

    goto :goto_3

    :cond_3
    const/16 v1, 0x10

    :goto_3
    or-int/2addr v0, v1

    :cond_4
    and-int/lit16 v1, v8, 0x180

    if-nez v1, :cond_6

    invoke-virtual {v9, v12}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_5

    const/16 v1, 0x100

    goto :goto_4

    :cond_5
    const/16 v1, 0x80

    :goto_4
    or-int/2addr v0, v1

    :cond_6
    and-int/lit16 v1, v8, 0xc00

    if-nez v1, :cond_9

    and-int/lit16 v1, v8, 0x1000

    if-nez v1, :cond_7

    invoke-virtual {v9, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_5

    :cond_7
    invoke-virtual {v9, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_5
    if-eqz v1, :cond_8

    const/16 v1, 0x800

    goto :goto_6

    :cond_8
    const/16 v1, 0x400

    :goto_6
    or-int/2addr v0, v1

    :cond_9
    and-int/lit16 v1, v8, 0x6000

    if-nez v1, :cond_c

    const v1, 0x8000

    and-int/2addr v1, v8

    if-nez v1, :cond_a

    invoke-virtual {v9, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_7

    :cond_a
    invoke-virtual {v9, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_7
    if-eqz v1, :cond_b

    const/16 v1, 0x4000

    goto :goto_8

    :cond_b
    const/16 v1, 0x2000

    :goto_8
    or-int/2addr v0, v1

    :cond_c
    const/high16 v1, 0x30000

    and-int/2addr v1, v8

    if-nez v1, :cond_e

    invoke-virtual {v9, v15}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_d

    const/high16 v1, 0x20000

    goto :goto_9

    :cond_d
    const/high16 v1, 0x10000

    :goto_9
    or-int/2addr v0, v1

    :cond_e
    const v1, 0x12493

    and-int/2addr v0, v1

    const v1, 0x12492

    if-ne v0, v1, :cond_10

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_f

    goto :goto_a

    :cond_f
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object v10, v9

    goto/16 :goto_16

    :cond_10
    :goto_a
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/b;

    invoke-static/range {p0 .. p0}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getMOOD_DEFS()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/MoodDef;

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Lcom/ar/music/app/data/MoodDef;->getLabel()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_11

    goto :goto_c

    :cond_11
    :goto_b
    move-object v4, v0

    goto :goto_d

    :cond_12
    :goto_c
    const-string v0, "Normal"

    goto :goto_b

    :goto_d
    if-eqz v11, :cond_13

    const-string v0, "Continue listening"

    :goto_e
    move-object v3, v0

    goto :goto_f

    :cond_13
    if-eqz v12, :cond_14

    const-string v0, "Fresh release"

    goto :goto_e

    :cond_14
    const-string v0, "Popular right now"

    goto :goto_e

    :goto_f
    const-string v0, "toLowerCase(...)"

    if-eqz v11, :cond_15

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v4, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Pick up where you left off \u2014 this starts a fresh "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " radio with songs from different artists."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_10
    move-object v5, v0

    goto :goto_11

    :cond_15
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v4, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Fresh in the catalogue \u2014 play it to start a random, artist-diverse "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " radio built around this mood."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_10

    :goto_11
    iget-object v0, v13, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v13, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    iget-boolean v0, v13, LV1/j4;->F:Z

    if-eqz v0, :cond_16

    iget-boolean v0, v13, LV1/j4;->o:Z

    if-nez v0, :cond_16

    const/4 v0, 0x1

    :goto_12
    move v7, v0

    goto :goto_13

    :cond_16
    const/4 v0, 0x0

    goto :goto_12

    :goto_13
    sget-object v0, LV/n;->a:LV/n;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v16

    const/16 v0, 0x22

    int-to-float v2, v0

    if-eqz v15, :cond_17

    const/16 v0, 0x1e

    :goto_14
    int-to-float v0, v0

    goto :goto_15

    :cond_17
    const/16 v0, 0x14

    goto :goto_14

    :goto_15
    new-instance v1, Lt/Z;

    invoke-direct {v1, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    new-instance v0, LV1/Z0;

    move-object/from16 v17, v0

    move-object/from16 v18, v1

    move/from16 v1, p5

    move/from16 v19, v2

    move-object/from16 v2, p0

    move-object/from16 v8, p3

    move-object v10, v9

    move-object/from16 v9, p4

    invoke-direct/range {v0 .. v9}, LV1/Z0;-><init>(ZLcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLV1/j4;LV1/S2;)V

    const v0, -0x5ba5ee79

    move-object/from16 v1, v17

    invoke-static {v0, v1, v10}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/4 v3, 0x0

    const/4 v4, 0x0

    const v7, 0x30036

    const/16 v8, 0x18

    move-object/from16 v0, v16

    move/from16 v1, v19

    move-object/from16 v2, v18

    move-object/from16 v6, p6

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_16
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_18

    new-instance v9, LV1/S0;

    move-object v0, v9

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/S0;-><init>(Lcom/ar/music/app/data/Track;ZZLV1/j4;LV1/S2;ZI)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_18
    return-void
.end method

.method public static f0(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x61

    if-lt v2, v3, :cond_2

    const/16 v4, 0x7a

    if-gt v2, v4, :cond_2

    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    :goto_1
    if-ge v1, v0, :cond_1

    aget-char v2, p0, v1

    if-lt v2, v3, :cond_0

    if-gt v2, v4, :cond_0

    xor-int/lit8 v2, v2, 0x20

    int-to-char v2, v2

    aput-char v2, p0, v1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-static {p0}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-object p0
.end method

.method public static final g(Lcom/ar/music/app/data/Track;Ljava/lang/String;LV/q;LD2/a;LJ/p;I)V
    .locals 34

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v4, p2

    move-object/from16 v2, p4

    move/from16 v3, p5

    const v5, 0x4d96cdd0

    invoke-virtual {v2, v5}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v5, v3, 0x6

    if-nez v5, :cond_2

    and-int/lit8 v5, v3, 0x8

    if-nez v5, :cond_0

    invoke-virtual {v2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_0

    :cond_0
    invoke-virtual {v2, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_0
    if-eqz v5, :cond_1

    const/4 v5, 0x4

    goto :goto_1

    :cond_1
    const/4 v5, 0x2

    :goto_1
    or-int/2addr v5, v3

    goto :goto_2

    :cond_2
    move v5, v3

    :goto_2
    and-int/lit8 v7, v3, 0x30

    if-nez v7, :cond_4

    invoke-virtual {v2, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    const/16 v7, 0x20

    goto :goto_3

    :cond_3
    const/16 v7, 0x10

    :goto_3
    or-int/2addr v5, v7

    :cond_4
    and-int/lit16 v7, v3, 0x180

    if-nez v7, :cond_6

    invoke-virtual {v2, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    const/16 v7, 0x100

    goto :goto_4

    :cond_5
    const/16 v7, 0x80

    :goto_4
    or-int/2addr v5, v7

    :cond_6
    and-int/lit16 v7, v3, 0xc00

    move-object/from16 v14, p3

    if-nez v7, :cond_8

    invoke-virtual {v2, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_7

    const/16 v7, 0x800

    goto :goto_5

    :cond_7
    const/16 v7, 0x400

    :goto_5
    or-int/2addr v5, v7

    :cond_8
    and-int/lit16 v7, v5, 0x493

    const/16 v8, 0x492

    if-ne v7, v8, :cond_a

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    goto/16 :goto_c

    :cond_a
    :goto_6
    sget-object v7, LW1/c;->c:LJ/Y0;

    invoke-virtual {v2, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LW1/a;

    sget-object v7, LW1/c;->d:LJ/Y0;

    invoke-virtual {v2, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    move-object v15, v7

    check-cast v15, LW1/b;

    sget-object v7, LV/b;->h:LV/i;

    const/4 v13, 0x0

    invoke-static {v7, v13}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v7

    iget v8, v2, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v2, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    sget-object v11, Lu0/k;->c:Lu0/j;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    iget-boolean v11, v2, LJ/p;->O:Z

    if-eqz v11, :cond_b

    invoke-virtual {v2, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_b
    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    :goto_7
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v2, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v2, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v2, LJ/p;->O:Z

    if-nez v6, :cond_c

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v6, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_d

    :cond_c
    invoke-static {v8, v2, v8, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v2, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v13, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    sget-object v10, LV/n;->a:LV/n;

    const/16 v8, 0xbe

    int-to-float v8, v8

    invoke-static {v10, v8}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v8

    sget-object v3, LV/b;->i:LV/i;

    invoke-virtual {v13, v8, v3}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v3

    sget-object v8, Lx/e;->a:Lx/d;

    invoke-static {v3, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getPalette()Lcom/ar/music/app/data/Palette;

    move-result-object v8

    invoke-virtual {v8}, Lcom/ar/music/app/data/Palette;->getPaper()Ljava/lang/String;

    move-result-object v8

    move-object/from16 v18, v9

    invoke-static {v8}, LE1/b;->t(Ljava/lang/String;)J

    move-result-wide v8

    new-instance v4, Lc0/u;

    invoke-direct {v4, v8, v9}, Lc0/u;-><init>(J)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getPalette()Lcom/ar/music/app/data/Palette;

    move-result-object v8

    invoke-virtual {v8}, Lcom/ar/music/app/data/Palette;->getInk()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, LE1/b;->t(Ljava/lang/String;)J

    move-result-wide v8

    move-object/from16 v19, v11

    new-instance v11, Lc0/u;

    invoke-direct {v11, v8, v9}, Lc0/u;-><init>(J)V

    const-wide v8, 0xff1c1c1eL

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    move-object/from16 v20, v12

    new-instance v12, Lc0/u;

    invoke-direct {v12, v8, v9}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v11, v12}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const-wide/16 v8, 0x0

    const/high16 v11, 0x44160000    # 600.0f

    const/16 v12, 0xa

    invoke-static {v4, v8, v9, v11, v12}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v4

    invoke-static {v3, v4}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v3, v2, v4}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-static/range {p4 .. p4}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_e

    const/16 v3, 0xe6

    :goto_8
    int-to-float v3, v3

    goto :goto_9

    :cond_e
    const/16 v3, 0xfa

    goto :goto_8

    :goto_9
    invoke-static {v10, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    sget-object v8, LV/b;->g:LV/i;

    invoke-virtual {v13, v3, v8}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v3

    const/16 v8, 0x1a

    int-to-float v12, v8

    invoke-static {v12}, Lx/e;->a(F)Lx/d;

    move-result-object v8

    invoke-static {v3, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v8

    const/4 v3, 0x0

    const/4 v11, 0x0

    const/4 v9, 0x0

    const/16 v17, 0x7

    move-object/from16 v4, v18

    move-object/from16 v30, v10

    move-object v10, v3

    move-object/from16 v3, v19

    move/from16 v32, v12

    move-object/from16 v31, v20

    move-object/from16 v12, p3

    move-object/from16 v33, v13

    const/4 v14, 0x0

    move/from16 v13, v17

    invoke-static/range {v8 .. v13}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v8

    sget-object v9, LV/b;->d:LV/i;

    invoke-static {v9, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v9

    iget v10, v2, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v2, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    iget-boolean v12, v2, LJ/p;->O:Z

    if-eqz v12, :cond_f

    move-object/from16 v12, v31

    invoke-virtual {v2, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_f
    move-object/from16 v12, v31

    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    :goto_a
    invoke-static {v3, v2, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v2, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v9, v2, LJ/p;->O:Z

    if-nez v9, :cond_10

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_11

    :cond_10
    invoke-static {v10, v2, v10, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_11
    invoke-static {v6, v2, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget v8, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v8, v8, 0x1b0

    and-int/lit8 v9, v5, 0xe

    or-int/2addr v8, v9

    sget-object v9, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    move/from16 v10, v32

    invoke-static {v1, v9, v10, v2, v8}, Lm0/d;->r(Lcom/ar/music/app/data/Track;LV/q;FLJ/p;I)V

    const/high16 v8, 0x3f800000    # 1.0f

    move-object/from16 v9, v30

    invoke-static {v9, v8}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v8

    const/16 v10, 0x5c

    int-to-float v10, v10

    invoke-static {v8, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v8

    sget-object v10, LV/b;->k:LV/i;

    move-object/from16 v11, v33

    invoke-virtual {v11, v8, v10}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v8

    move-object/from16 v17, v15

    sget-wide v14, Lc0/u;->g:J

    new-instance v10, Lc0/u;

    invoke-direct {v10, v14, v15}, Lc0/u;-><init>(J)V

    sget-wide v13, Lc0/u;->b:J

    const v15, 0x3f1eb852    # 0.62f

    invoke-static {v15, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v13

    new-instance v15, Lc0/u;

    invoke-direct {v15, v13, v14}, Lc0/u;-><init>(J)V

    filled-new-array {v10, v15}, [Lc0/u;

    move-result-object v10

    invoke-static {v10}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    const/4 v13, 0x0

    const/16 v14, 0xe

    invoke-static {v10, v13, v14}, LI0/E;->r(Ljava/util/List;FI)Lc0/C;

    move-result-object v10

    invoke-static {v8, v10}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v8

    const/4 v10, 0x0

    invoke-static {v8, v2, v10}, Lt/n;->a(LV/q;LJ/p;I)V

    sget-object v8, LV/b;->j:LV/i;

    invoke-virtual {v11, v9, v8}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v8

    int-to-float v9, v14

    invoke-static {v8, v9}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v8

    sget-object v9, Lt/i;->c:Lt/c;

    sget-object v11, LV/b;->p:LV/g;

    invoke-static {v9, v11, v2, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v9

    iget v10, v2, LJ/p;->P:I

    invoke-virtual/range {p4 .. p4}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v2, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual/range {p4 .. p4}, LJ/p;->Z()V

    iget-boolean v13, v2, LJ/p;->O:Z

    if-eqz v13, :cond_12

    invoke-virtual {v2, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_12
    invoke-virtual/range {p4 .. p4}, LJ/p;->i0()V

    :goto_b
    invoke-static {v3, v2, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v2, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v2, LJ/p;->O:Z

    if-nez v3, :cond_13

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v3, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_14

    :cond_13
    invoke-static {v10, v2, v10, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    invoke-static {v6, v2, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "toUpperCase(...)"

    invoke-static {v4, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "AR / "

    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, v17

    iget-object v6, v4, LW1/b;->e:LD0/J;

    const/16 v7, 0x9

    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v20

    const/4 v7, 0x2

    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v25

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v18, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v27, 0x0

    const v31, 0xffff7d

    move-object/from16 v17, v6

    invoke-static/range {v17 .. v31}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v25

    sget-wide v12, Lc0/u;->d:J

    const v6, 0x3f4ccccd    # 0.8f

    invoke-static {v6, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v7

    const/16 v24, 0x0

    const/16 v27, 0x180

    const/4 v6, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v15, 0x0

    move-wide/from16 v30, v12

    move-object v12, v15

    const/4 v13, 0x0

    const-wide/16 v15, 0x0

    move/from16 v32, v14

    move-wide v14, v15

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v28, 0x0

    const v29, 0xfffa

    move/from16 v33, v5

    move-object v5, v3

    move-object/from16 v26, p4

    invoke-static/range {v5 .. v29}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v3, 0x18

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v8

    new-instance v11, LI0/s;

    const/4 v3, 0x1

    invoke-direct {v11, v3}, LI0/s;-><init>(I)V

    const/16 v17, 0x0

    const/16 v18, 0x0

    iget-object v5, v4, LW1/b;->h:LD0/J;

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    const v19, 0xfffff5

    invoke-static/range {v5 .. v19}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    shr-int/lit8 v4, v33, 0x3

    and-int/lit8 v4, v4, 0xe

    or-int/lit16 v4, v4, 0x180

    move/from16 v24, v4

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/4 v4, 0x0

    move v5, v3

    move-object v3, v4

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object v4, v2

    move-object/from16 v2, p1

    move-wide/from16 v4, v30

    move-object/from16 v23, p4

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p4

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_c
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_15

    new-instance v7, LV1/L;

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, LV1/L;-><init>(Lcom/ar/music/app/data/Track;Ljava/lang/String;LV/q;LD2/a;I)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_15
    return-void
.end method

.method public static g0(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 20

    move-object/from16 v0, p0

    const/4 v1, 0x1

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    :cond_0
    :goto_0
    const/4 v0, 0x0

    goto/16 :goto_4

    :cond_1
    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x2d

    if-ne v4, v5, :cond_2

    move v2, v1

    :cond_2
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    move-result v4

    if-ne v2, v4, :cond_3

    goto :goto_0

    :cond_3
    add-int/lit8 v4, v2, 0x1

    invoke-virtual {v0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/4 v6, -0x1

    const/16 v7, 0x80

    if-ge v5, v7, :cond_4

    sget-object v8, Lc2/c;->a:[B

    aget-byte v5, v8, v5

    goto :goto_1

    :cond_4
    sget-object v5, Lc2/c;->a:[B

    move v5, v6

    :goto_1
    if-ltz v5, :cond_0

    const/16 v8, 0xa

    if-lt v5, v8, :cond_5

    goto :goto_0

    :cond_5
    neg-int v5, v5

    int-to-long v9, v5

    int-to-long v11, v8

    const-wide/high16 v13, -0x8000000000000000L

    div-long v15, v13, v11

    :goto_2
    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v4, v5, :cond_9

    add-int/lit8 v5, v4, 0x1

    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-ge v4, v7, :cond_6

    sget-object v17, Lc2/c;->a:[B

    aget-byte v4, v17, v4

    goto :goto_3

    :cond_6
    sget-object v4, Lc2/c;->a:[B

    move v4, v6

    :goto_3
    if-ltz v4, :cond_0

    if-ge v4, v8, :cond_0

    cmp-long v17, v9, v15

    if-gez v17, :cond_7

    goto :goto_0

    :cond_7
    mul-long/2addr v9, v11

    int-to-long v3, v4

    add-long v18, v3, v13

    cmp-long v18, v9, v18

    if-gez v18, :cond_8

    goto :goto_0

    :cond_8
    sub-long/2addr v9, v3

    move v4, v5

    goto :goto_2

    :cond_9
    if-eqz v2, :cond_a

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_4

    :cond_a
    cmp-long v0, v9, v13

    if-nez v0, :cond_b

    goto :goto_0

    :cond_b
    neg-long v0, v9

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    :goto_4
    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    move-result v3

    int-to-long v3, v3

    cmp-long v1, v1, v3

    if-eqz v1, :cond_c

    goto :goto_5

    :cond_c
    invoke-virtual {v0}, Ljava/lang/Long;->intValue()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_6

    :cond_d
    :goto_5
    const/4 v3, 0x0

    :goto_6
    return-object v3
.end method

.method public static final h(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v11, p2

    move/from16 v12, p3

    const v2, -0x2825981d

    invoke-virtual {v11, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v12, 0x6

    const/4 v3, 0x4

    if-nez v2, :cond_1

    invoke-virtual {v11, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v12

    goto :goto_1

    :cond_1
    move v2, v12

    :goto_1
    and-int/lit8 v4, v12, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v11, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v2, v4

    :cond_3
    and-int/lit8 v2, v2, 0x13

    const/16 v4, 0x12

    if-ne v2, v4, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    goto :goto_4

    :cond_5
    :goto_3
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v11, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    sget-object v5, LW1/c;->d:LJ/Y0;

    invoke-virtual {v11, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/b;

    sget-object v6, LV/n;->a:LV/n;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v6

    const/16 v7, 0x1c

    int-to-float v7, v7

    int-to-float v4, v4

    new-instance v8, Lt/Z;

    invoke-direct {v8, v4, v4, v4, v4}, Lt/Z;-><init>(FFFF)V

    int-to-float v9, v3

    new-instance v3, LV1/p;

    invoke-direct {v3, v2, v5, v0, v1}, LV1/p;-><init>(LW1/a;LW1/b;Ljava/lang/String;Ljava/lang/String;)V

    const v2, 0x67e352b4

    invoke-static {v2, v3, v11}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v10

    const/16 v13, 0x10

    const/4 v14, 0x0

    const v15, 0x30db6

    move-object v2, v6

    move v3, v7

    move-object v4, v8

    move v5, v9

    move v6, v14

    move-object v7, v10

    move-object/from16 v8, p2

    move v9, v15

    move v10, v13

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v2

    if-eqz v2, :cond_6

    new-instance v3, LV1/d;

    const/4 v4, 0x2

    invoke-direct {v3, v12, v4, v0, v1}, LV1/d;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    iput-object v3, v2, LJ/s0;->d:LD2/e;

    :cond_6
    return-void
.end method

.method public static h0(II)LK2/d;
    .locals 2

    const/high16 v0, -0x80000000

    if-gt p1, v0, :cond_0

    sget-object p0, LK2/d;->g:LK2/d;

    sget-object p0, LK2/d;->g:LK2/d;

    return-object p0

    :cond_0
    new-instance v0, LK2/d;

    const/4 v1, 0x1

    sub-int/2addr p1, v1

    invoke-direct {v0, p0, p1, v1}, LK2/b;-><init>(III)V

    return-object v0
.end method

.method public static final i(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V
    .locals 76

    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v7, p3

    move/from16 v6, p4

    const/16 v13, 0x30

    const/4 v5, 0x1

    const/4 v4, 0x0

    const/16 v3, 0x8

    const-string v0, "state"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x674c9207

    invoke-virtual {v7, v0}, LJ/p;->X(I)LJ/p;

    const/4 v2, 0x6

    and-int/lit8 v0, v6, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v6, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v7, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v7, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v6

    goto :goto_2

    :cond_2
    move v0, v6

    :goto_2
    and-int/lit8 v17, v6, 0x30

    if-nez v17, :cond_5

    and-int/lit8 v17, v6, 0x40

    if-nez v17, :cond_3

    invoke-virtual {v7, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    goto :goto_3

    :cond_3
    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    :goto_3
    if-eqz v17, :cond_4

    const/16 v17, 0x20

    goto :goto_4

    :cond_4
    const/16 v17, 0x10

    :goto_4
    or-int v0, v0, v17

    :cond_5
    and-int/lit16 v2, v6, 0x180

    if-nez v2, :cond_7

    invoke-virtual {v7, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x100

    goto :goto_5

    :cond_6
    const/16 v2, 0x80

    :goto_5
    or-int/2addr v0, v2

    :cond_7
    move v2, v0

    and-int/lit16 v0, v2, 0x93

    const/16 v3, 0x92

    if-ne v0, v3, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-object v4, v8

    goto/16 :goto_55

    :cond_9
    :goto_6
    invoke-static {}, LW1/c;->c()LJ/Y0;

    move-result-object v0

    invoke-virtual {v7, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LW1/a;

    invoke-static {}, LW1/c;->d()LJ/Y0;

    move-result-object v0

    invoke-virtual {v7, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/b;

    sget-object v21, LV1/C0;->a:LJ/Y0;

    const v11, 0x381f46a9

    invoke-virtual {v7, v11}, LJ/p;->V(I)V

    sget-object v11, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v7, v11}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/content/res/Configuration;

    iget v11, v11, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v12, 0x2d0

    if-ge v11, v12, :cond_a

    move/from16 v36, v5

    goto :goto_7

    :cond_a
    move/from16 v36, v4

    :goto_7
    invoke-virtual {v7, v4}, LJ/p;->q(Z)V

    xor-int/lit8 v37, v36, 0x1

    invoke-virtual/range {p0 .. p0}, LV1/j4;->c()Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object v11

    invoke-virtual {v11}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v11

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v12

    const v5, 0x77e13e0f

    invoke-virtual {v7, v5}, LJ/p;->V(I)V

    invoke-virtual {v7, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v7, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v5, v11

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    sget-object v12, LJ/l;->a:LJ/W;

    const/16 v13, 0xc

    if-nez v5, :cond_b

    if-ne v11, v12, :cond_e

    :cond_b
    invoke-virtual/range {p0 .. p0}, LV1/j4;->c()Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object v5

    invoke-virtual {v5}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v5

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_8
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v25

    if-eqz v25, :cond_d

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v25

    move-object/from16 v14, v25

    check-cast v14, Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Track;

    if-eqz v4, :cond_c

    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_c
    const/4 v4, 0x0

    goto :goto_8

    :cond_d
    invoke-static {v11, v13}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v11

    invoke-virtual {v7, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    check-cast v11, Ljava/util/List;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual/range {p0 .. p0}, LV1/j4;->b()LV1/R0;

    move-result-object v14

    iget-object v4, v14, LV1/R0;->b:Ljava/util/List;

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v5

    const v15, 0x77e155d8

    invoke-virtual {v7, v15}, LJ/p;->V(I)V

    invoke-virtual {v7, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v7, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    iget-object v15, v14, LV1/R0;->b:Ljava/util/List;

    if-nez v4, :cond_f

    if-ne v5, v12, :cond_12

    :cond_f
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v28

    if-eqz v28, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v28

    move-object/from16 v1, v28

    check-cast v1, Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v13

    invoke-interface {v13, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    if-eqz v1, :cond_10

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_10
    const/16 v13, 0xc

    goto :goto_9

    :cond_11
    invoke-virtual {v7, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    move-object/from16 v38, v5

    check-cast v38, Ljava/util/List;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v1

    const v4, 0x77e1637c

    invoke-virtual {v7, v4}, LJ/p;->V(I)V

    iget-object v4, v14, LV1/R0;->c:Ljava/util/List;

    invoke-virtual {v7, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v7, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v1, v5

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_13

    if-ne v5, v12, :cond_16

    :cond_13
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_14
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_15

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v13

    invoke-interface {v13, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Track;

    if-eqz v4, :cond_14

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_15
    invoke-virtual {v7, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object v13, v5

    check-cast v13, Ljava/util/List;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-static {v11}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    if-eqz v1, :cond_17

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1a

    :cond_17
    invoke-static/range {v38 .. v38}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    if-eqz v1, :cond_18

    :goto_b
    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    goto :goto_c

    :cond_18
    invoke-static {v13}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    if-eqz v1, :cond_19

    goto :goto_b

    :cond_19
    const/4 v1, 0x0

    :cond_1a
    :goto_c
    if-eqz v1, :cond_1b

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    move-object/from16 v39, v1

    goto :goto_d

    :cond_1b
    const/16 v39, 0x0

    :goto_d
    if-eqz v39, :cond_1c

    invoke-virtual/range {p0 .. p0}, LV1/j4;->c()Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual/range {v39 .. v39}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1c

    const/16 v40, 0x1

    goto :goto_e

    :cond_1c
    const/16 v40, 0x0

    :goto_e
    const v1, 0x77e191d1

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    const/16 v4, 0xb

    if-ne v1, v12, :cond_24

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/util/Calendar;->get(I)I

    move-result v1

    const/4 v4, 0x5

    if-ltz v1, :cond_1d

    if-ge v1, v4, :cond_1d

    const/16 v31, 0x1

    goto :goto_f

    :cond_1d
    const/16 v31, 0x0

    :goto_f
    if-eqz v31, :cond_1e

    const-string v1, "Still up"

    goto :goto_13

    :cond_1e
    if-gt v4, v1, :cond_20

    const/16 v4, 0xc

    if-ge v1, v4, :cond_1f

    const/16 v28, 0x1

    goto :goto_11

    :cond_1f
    :goto_10
    const/16 v28, 0x0

    goto :goto_11

    :cond_20
    const/16 v4, 0xc

    goto :goto_10

    :goto_11
    if-eqz v28, :cond_21

    const-string v1, "Good morning"

    goto :goto_13

    :cond_21
    if-gt v4, v1, :cond_22

    const/16 v4, 0x11

    if-ge v1, v4, :cond_22

    const/4 v1, 0x1

    goto :goto_12

    :cond_22
    const/4 v1, 0x0

    :goto_12
    if-eqz v1, :cond_23

    const-string v1, "Good afternoon"

    goto :goto_13

    :cond_23
    const-string v1, "Good evening"

    :goto_13
    invoke-virtual {v7, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_24
    check-cast v1, Ljava/lang/String;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const v4, 0x77e1b1f0

    invoke-virtual {v7, v4}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v12, :cond_25

    new-instance v4, Ljava/text/SimpleDateFormat;

    const-string v5, "EEEE, MMMM d"

    move-object/from16 v32, v0

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-direct {v4, v5, v0}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    invoke-virtual {v4, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v7, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_14

    :cond_25
    move-object/from16 v32, v0

    :goto_14
    move-object/from16 v41, v4

    check-cast v41, Ljava/lang/String;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    sget-object v5, LV/n;->a:LV/n;

    invoke-static {v5}, Landroidx/compose/foundation/layout/a;->g(LV/q;)LV/q;

    move-result-object v0

    invoke-static/range {p3 .. p3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v4

    invoke-static {v0, v4}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v0

    invoke-static {v0, v10}, Landroidx/compose/foundation/layout/a;->m(LV/q;Lt/Z;)LV/q;

    move-result-object v0

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v4

    if-eqz v4, :cond_26

    const/16 v4, 0x10

    int-to-float v4, v4

    move/from16 v27, v2

    move v2, v4

    goto :goto_15

    :cond_26
    move/from16 v27, v2

    const/16 v4, 0x20

    int-to-float v2, v4

    :goto_15
    const/16 v4, 0x16

    int-to-float v4, v4

    invoke-static {v0, v2, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v2, Lt/i;->c:Lt/c;

    move-object/from16 v34, v15

    sget-object v15, LV/b;->p:LV/g;

    move-object/from16 v33, v3

    move/from16 v35, v4

    const/4 v3, 0x0

    invoke-static {v2, v15, v7, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v6

    invoke-static {v7, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v42, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v42 .. v42}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v42

    if-eqz v42, :cond_27

    invoke-virtual {v7, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_16

    :cond_27
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_16
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v10

    invoke-static {v10, v7, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v4

    invoke-static {v4, v7, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v6

    if-nez v6, :cond_28

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v6, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_29

    :cond_28
    invoke-static {v3, v7, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_29
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v3

    invoke-static {v3, v7, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v5}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v0

    sget-object v6, LV/b;->o:LV/h;

    invoke-static {}, Lt/i;->a()Lt/d;

    move-result-object v3

    const/16 v10, 0x36

    invoke-static {v3, v6, v7, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v10

    invoke-static {v7, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    move-object/from16 v43, v5

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v5

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v44

    if-eqz v44, :cond_2a

    invoke-virtual {v7, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_17

    :cond_2a
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_17
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v5

    invoke-static {v5, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v3

    invoke-static {v3, v7, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v5

    if-nez v5, :cond_2b

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v5, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2c

    :cond_2b
    invoke-static {v4, v7, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2c
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v3

    invoke-static {v3, v7, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Lt/f0;->c(F)LV/q;

    move-result-object v0

    const/4 v4, 0x0

    invoke-static {v2, v15, v7, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v5

    invoke-static {v7, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v25

    if-eqz v25, :cond_2d

    invoke-virtual {v7, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_18

    :cond_2d
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_18
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v10

    invoke-static {v10, v7, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v2

    invoke-static {v2, v7, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v2

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v5

    if-nez v5, :cond_2e

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v5, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2f

    :cond_2e
    invoke-static {v3, v7, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2f
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v2

    invoke-static {v2, v7, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x6

    const/4 v10, 0x6

    move-object/from16 v25, v15

    move-object/from16 v15, v32

    move-object v0, v1

    move-object v1, v2

    move-object/from16 v18, v12

    move/from16 v44, v27

    const/4 v12, 0x6

    move-object v2, v3

    move-object/from16 v45, v33

    move-object/from16 v3, p3

    move/from16 v46, v35

    const/16 v17, 0x20

    const/16 v20, 0xc

    move v4, v5

    move-object/from16 v47, v43

    move v5, v10

    invoke-static/range {v0 .. v5}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    int-to-float v0, v12

    move-object/from16 v10, v47

    invoke-static {v10, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v7, v1}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v1, Lt/i;->a:Lt/g0;

    const/16 v2, 0x30

    invoke-static {v1, v6, v7, v2}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v2

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v3

    invoke-static {v7, v10}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v5

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v6

    if-eqz v6, :cond_30

    invoke-virtual {v7, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_19

    :cond_30
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_19
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v5

    invoke-static {v5, v7, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v1

    invoke-static {v1, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v1

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v3

    if-nez v3, :cond_31

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_32

    :cond_31
    invoke-static {v2, v7, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_32
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v1

    invoke-static {v1, v7, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v15, LW1/b;->f:LD0/J;

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    const/16 v3, 0x32

    const/16 v4, 0x26

    if-eqz v2, :cond_33

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v5

    :goto_1a
    move-wide/from16 v50, v5

    goto :goto_1b

    :cond_33
    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v5

    goto :goto_1a

    :goto_1b
    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    const/16 v5, 0x34

    const/16 v6, 0x28

    if-eqz v2, :cond_34

    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v23

    :goto_1c
    move-wide/from16 v57, v23

    goto :goto_1d

    :cond_34
    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v23

    goto :goto_1c

    :goto_1d
    const/16 v59, 0x0

    const/16 v60, 0x0

    const-wide/16 v48, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const-wide/16 v55, 0x0

    const v61, 0xfdfffd

    move-object/from16 v47, v1

    invoke-static/range {v47 .. v61}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    invoke-virtual/range {v45 .. v45}, LW1/a;->b()J

    move-result-wide v1

    move/from16 v47, v0

    move-object/from16 v43, v13

    move-object/from16 v62, v14

    const/16 v0, 0xe

    move-wide v13, v1

    const/16 v30, 0x0

    const/16 v33, 0x6

    const-string v1, "Sound, held"

    move-object v2, v11

    move-object v11, v1

    const/4 v1, 0x0

    move-object/from16 v63, v18

    move-object v12, v1

    const-wide/16 v20, 0x0

    move-object/from16 v48, v2

    move-object v2, v15

    move-object/from16 v64, v25

    move-object/from16 v49, v34

    const/4 v1, 0x4

    move-wide/from16 v15, v20

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v34, 0x0

    const v35, 0xfffa

    move-object/from16 v32, p3

    invoke-static/range {v11 .. v35}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v11

    if-eqz v11, :cond_35

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v3

    :goto_1e
    move-wide v14, v3

    goto :goto_1f

    :cond_35
    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v3

    goto :goto_1e

    :goto_1f
    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_36

    invoke-static {v6}, Lp3/l;->M(I)J

    move-result-wide v3

    :goto_20
    move-wide/from16 v21, v3

    goto :goto_21

    :cond_36
    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v3

    goto :goto_20

    :goto_21
    new-instance v3, LI0/s;

    const/4 v6, 0x1

    invoke-direct {v3, v6}, LI0/s;-><init>(I)V

    const/16 v23, 0x0

    const/16 v24, 0x0

    iget-object v11, v2, LW1/b;->f:LD0/J;

    const-wide/16 v12, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const v25, 0xfdfff5

    move-object/from16 v17, v3

    invoke-static/range {v11 .. v25}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    invoke-virtual/range {v45 .. v45}, LW1/a;->a()J

    move-result-wide v13

    const/16 v30, 0x0

    const/16 v33, 0x6

    const-string v11, " in glass."

    const/4 v12, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v34, 0x0

    const v35, 0xfffa

    move-object/from16 v32, p3

    invoke-static/range {v11 .. v35}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    const v3, -0x44a19e7d

    invoke-virtual {v7, v3}, LJ/p;->V(I)V

    sget-object v11, LV/b;->n:LV/h;

    if-nez v36, :cond_3e

    invoke-static {}, Lx/e;->b()Lx/d;

    move-result-object v3

    invoke-static {v10, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    invoke-virtual/range {v45 .. v45}, LW1/a;->f()Z

    move-result v4

    if-eqz v4, :cond_37

    sget v4, Lc0/u;->i:I

    invoke-static {}, Lc0/p;->w()J

    move-result-wide v4

    const v12, 0x3da3d70a    # 0.08f

    :goto_22
    invoke-static {v12, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v4

    goto :goto_23

    :cond_37
    sget v4, Lc0/u;->i:I

    invoke-static {}, Lc0/p;->w()J

    move-result-wide v4

    const v12, 0x3f1eb852    # 0.62f

    goto :goto_22

    :goto_23
    invoke-static {v4, v5, v3}, Landroidx/compose/foundation/a;->c(JLV/q;)LV/q;

    move-result-object v3

    int-to-float v4, v6

    invoke-virtual/range {v45 .. v45}, LW1/a;->e()J

    move-result-wide v12

    invoke-static {}, Lx/e;->b()Lx/d;

    move-result-object v5

    invoke-static {v3, v4, v12, v13, v5}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v3

    int-to-float v4, v0

    const/16 v15, 0x8

    int-to-float v5, v15

    invoke-static {v3, v4, v5}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    const/16 v5, 0x36

    invoke-static {v4, v11, v7, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v5

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v12

    invoke-static {v7, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v14

    if-eqz v14, :cond_38

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_24

    :cond_38
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_24
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v13

    invoke-static {v13, v7, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v4

    invoke-static {v4, v7, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v12

    if-nez v12, :cond_39

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_3a

    :cond_39
    invoke-static {v5, v7, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_3a
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v4

    invoke-static {v4, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v12, v8, LV1/j4;->L:Z

    if-eqz v12, :cond_3b

    const v3, 0x2af601e5

    invoke-virtual {v7, v3}, LJ/p;->V(I)V

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x3

    move-wide v0, v3

    move-object v4, v2

    move-object/from16 v3, v48

    move v2, v5

    move-object v5, v3

    move-object/from16 v3, p3

    move-object/from16 v36, v4

    move v4, v13

    move-object v13, v5

    move v5, v14

    invoke-static/range {v0 .. v5}, LV1/C0;->o(JFLJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v5, 0x0

    goto :goto_25

    :cond_3b
    move-object/from16 v36, v2

    move-object/from16 v13, v48

    const v0, 0x2af603f9

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    move/from16 v0, v47

    invoke-static {v10, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {}, Lx/e;->b()Lx/d;

    move-result-object v1

    invoke-static {v0, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    invoke-virtual/range {v45 .. v45}, LW1/a;->d()J

    move-result-wide v1

    invoke-static {v1, v2, v0}, Landroidx/compose/foundation/a;->c(JLV/q;)LV/q;

    move-result-object v0

    const/4 v5, 0x0

    invoke-static {v0, v7, v5}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    :goto_25
    if-eqz v12, :cond_3d

    invoke-virtual/range {p0 .. p0}, LV1/j4;->d()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->moodLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-boolean v1, v8, LV1/j4;->N:Z

    if-eqz v1, :cond_3c

    const-string v1, " \u00b7 adding more\u2026"

    goto :goto_26

    :cond_3c
    const-string v1, ""

    :goto_26
    const-string v2, "Radio \u00b7 "

    invoke-static {v2, v0, v1}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_27

    :cond_3d
    move-object/from16 v0, v41

    :goto_27
    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual/range {v36 .. v36}, LW1/b;->d()LD0/J;

    move-result-object v16

    const-wide/high16 v1, 0x4025000000000000L    # 10.5

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v19

    const-wide/high16 v1, 0x3fe0000000000000L    # 0.5

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff7d

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    invoke-virtual/range {v45 .. v45}, LW1/a;->c()J

    move-result-wide v1

    move-object v4, v13

    move-wide v13, v1

    const/16 v30, 0x0

    const/16 v33, 0x0

    const/4 v12, 0x0

    const-wide/16 v1, 0x0

    move/from16 v41, v15

    move-wide v15, v1

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v34, 0x0

    const v35, 0xfffa

    move-object v3, v11

    move-object v11, v0

    move-object/from16 v32, p3

    invoke-static/range {v11 .. v35}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    goto :goto_28

    :cond_3e
    move-object/from16 v36, v2

    move-object v3, v11

    move-object/from16 v4, v48

    const/4 v5, 0x0

    const/16 v41, 0x8

    :goto_28
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    move/from16 v0, v46

    invoke-static {v10, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    if-eqz v39, :cond_42

    const v0, -0x19f3dc66

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    if-eqz v38, :cond_40

    invoke-interface/range {v38 .. v38}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_40

    :cond_3f
    move v2, v5

    goto :goto_29

    :cond_40
    invoke-interface/range {v38 .. v38}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_41
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {v39 .. v39}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_41

    move v2, v6

    :goto_29
    sget v0, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v0, v0, 0x1000

    const/16 v15, 0x9

    shl-int/lit8 v1, v44, 0x9

    and-int/lit16 v11, v1, 0x1c00

    or-int/2addr v0, v11

    const v11, 0x8000

    or-int/2addr v0, v11

    const v11, 0xe000

    and-int/2addr v1, v11

    or-int v11, v0, v1

    move-object/from16 v0, v39

    move/from16 v1, v40

    move-object v14, v3

    move-object/from16 v3, p0

    move-object v13, v4

    move-object/from16 v4, p1

    move v12, v5

    move/from16 v5, v37

    move-object/from16 v6, p3

    move-object v15, v7

    move v7, v11

    invoke-static/range {v0 .. v7}, LE1/b;->f(Lcom/ar/music/app/data/Track;ZZLV1/j4;LV1/S2;ZLJ/p;I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    move-object v0, v13

    move-object v1, v14

    move-object v2, v15

    move-object/from16 v5, v36

    move-object/from16 v6, v45

    move-object/from16 v4, v62

    const/16 v7, 0x1a

    goto :goto_2a

    :cond_42
    move-object v14, v3

    move-object v13, v4

    move v12, v5

    move-object v15, v7

    const v0, -0x19f19175

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-static {v10}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v11

    const/16 v0, 0x22

    int-to-float v0, v0

    const/16 v7, 0x1a

    int-to-float v1, v7

    invoke-static {v1}, Landroidx/compose/foundation/layout/a;->a(F)Lt/Z;

    move-result-object v1

    new-instance v2, LV1/a1;

    move-object/from16 v5, v36

    move-object/from16 v6, v45

    move-object/from16 v4, v62

    invoke-direct {v2, v5, v6, v9, v4}, LV1/a1;-><init>(LW1/b;LW1/a;LV1/S2;LV1/R0;)V

    const v3, -0x10702c4

    invoke-static {v3, v2, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/4 v2, 0x0

    const/4 v3, 0x0

    const v18, 0x301b6

    const/16 v19, 0x18

    move v12, v0

    move-object v0, v13

    move-object v13, v1

    move-object v1, v14

    move v14, v2

    move-object v2, v15

    move v15, v3

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    :goto_2a
    const v3, -0x536a3060

    invoke-virtual {v2, v3}, LJ/p;->V(I)V

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    const/4 v15, 0x0

    if-nez v3, :cond_4d

    const/16 v14, 0x1c

    int-to-float v3, v14

    invoke-static {v10, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const v3, -0x536a1a63

    invoke-virtual {v2, v3}, LJ/p;->V(I)V

    and-int/lit8 v11, v44, 0x70

    const/16 v13, 0x20

    if-eq v11, v13, :cond_44

    and-int/lit8 v3, v44, 0x40

    if-eqz v3, :cond_43

    invoke-virtual {v2, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_43

    goto :goto_2b

    :cond_43
    const/4 v3, 0x0

    goto :goto_2c

    :cond_44
    :goto_2b
    const/4 v3, 0x1

    :goto_2c
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v3, :cond_45

    move-object/from16 v3, v63

    if-ne v12, v3, :cond_46

    goto :goto_2d

    :cond_45
    move-object/from16 v3, v63

    :goto_2d
    new-instance v12, LV1/f;

    const/16 v7, 0x17

    invoke-direct {v12, v9, v7}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v2, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_46
    move-object v7, v12

    check-cast v7, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v12, 0x0

    const-string v16, "Your library"

    const-string v17, "Pick up where you left off"

    const-string v18, "Recently played"

    const/16 v19, 0xc36

    const/16 v20, 0x4

    move-object v14, v0

    move-object/from16 v0, v17

    move-object/from16 v65, v1

    move-object/from16 v1, v18

    move-object v13, v2

    move-object v2, v12

    move-object v12, v3

    move-object/from16 v3, v16

    move-object/from16 v66, v4

    move-object v4, v7

    move-object v7, v5

    move-object/from16 v5, p3

    move-object/from16 v67, v6

    move/from16 v6, v19

    move-object/from16 v68, v7

    move/from16 v7, v20

    invoke-static/range {v0 .. v7}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    const/16 v7, 0xc

    int-to-float v0, v7

    invoke-static {v0}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    const/16 v6, 0xb

    invoke-static {v15, v0, v15, v6}, Landroidx/compose/foundation/layout/a;->c(FFFI)Lt/Z;

    move-result-object v0

    const v2, -0x536a0130

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    const/16 v5, 0xe

    and-int/lit8 v3, v44, 0xe

    const/4 v4, 0x4

    if-eq v3, v4, :cond_48

    and-int/lit8 v3, v44, 0x8

    if-eqz v3, :cond_47

    invoke-virtual {v13, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_47

    goto :goto_2e

    :cond_47
    const/4 v3, 0x0

    goto :goto_2f

    :cond_48
    :goto_2e
    const/4 v3, 0x1

    :goto_2f
    or-int/2addr v2, v3

    const/16 v3, 0x20

    if-eq v11, v3, :cond_4a

    and-int/lit8 v11, v44, 0x40

    if-eqz v11, :cond_49

    invoke-virtual {v13, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_49

    goto :goto_30

    :cond_49
    const/4 v11, 0x0

    goto :goto_31

    :cond_4a
    :goto_30
    const/4 v11, 0x1

    :goto_31
    or-int/2addr v2, v11

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v2, :cond_4c

    if-ne v11, v12, :cond_4b

    goto :goto_32

    :cond_4b
    const/4 v2, 0x0

    goto :goto_33

    :cond_4c
    :goto_32
    new-instance v11, LV1/X0;

    const/4 v2, 0x0

    invoke-direct {v11, v14, v8, v9, v2}, LV1/X0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    invoke-virtual {v13, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_33
    move-object/from16 v19, v11

    check-cast v19, LD2/c;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/4 v11, 0x0

    const/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x6180

    move-object v7, v12

    move-object/from16 v12, v16

    move v6, v3

    move-object v3, v13

    move-object v13, v0

    move-object v0, v14

    const/16 v2, 0x1c

    move/from16 v14, v20

    move-object v15, v1

    move-object/from16 v16, v21

    move-object/from16 v20, p3

    move/from16 v21, v22

    invoke-static/range {v11 .. v21}, Le1/f;->c(LV/q;Lu/w;Lt/Z;ZLt/e;LV/h;Lr/m;ZLD2/c;LJ/p;I)V

    goto :goto_34

    :cond_4d
    move-object/from16 v65, v1

    move-object v3, v2

    move-object/from16 v66, v4

    move-object/from16 v68, v5

    move-object/from16 v67, v6

    move-object/from16 v7, v63

    const/16 v2, 0x1c

    const/4 v4, 0x4

    const/16 v5, 0xe

    const/16 v6, 0x20

    :goto_34
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const v11, -0x5369d73d

    invoke-virtual {v3, v11}, LJ/p;->V(I)V

    const-string v14, "error"

    const-string v13, "loading"

    const/4 v11, 0x2

    if-lt v1, v11, :cond_55

    int-to-float v12, v2

    invoke-static {v10, v12}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v3, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p0 .. p0}, LV1/j4;->e()LV1/Q3;

    move-result-object v11

    invoke-static {v0}, LE1/b;->Y(Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v11, LV1/Q3;->a:Ljava/lang/String;

    invoke-static {v1, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4e

    const-string v1, "Finding songs\u2026"

    :goto_35
    move-object/from16 v16, v1

    goto :goto_36

    :cond_4e
    const-string v1, "Refresh"

    goto :goto_35

    :goto_36
    const v1, -0x5369b183

    invoke-virtual {v3, v1}, LJ/p;->V(I)V

    and-int/lit8 v1, v44, 0x70

    if-eq v1, v6, :cond_50

    and-int/lit8 v1, v44, 0x40

    if-eqz v1, :cond_4f

    invoke-virtual {v3, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4f

    goto :goto_37

    :cond_4f
    const/4 v1, 0x0

    goto :goto_38

    :cond_50
    :goto_37
    const/4 v1, 0x1

    :goto_38
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_51

    if-ne v2, v7, :cond_52

    :cond_51
    new-instance v2, LV1/f;

    const/16 v1, 0x19

    invoke-direct {v2, v9, v1}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v3, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_52
    move-object/from16 v17, v2

    check-cast v17, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const-string v1, "Similar to your listening"

    const/4 v2, 0x0

    const/16 v18, 0x30

    const/16 v19, 0x4

    move-object v15, v3

    move-object/from16 v3, v16

    move-object/from16 v4, v17

    move-object/from16 v5, p3

    move/from16 v6, v18

    move-object/from16 v69, v7

    move/from16 v7, v19

    invoke-static/range {v0 .. v7}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    iget-object v0, v11, LV1/Q3;->a:Ljava/lang/String;

    invoke-static {v0, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_53

    const v0, -0x5369a26a

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-static {v10}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v0

    new-instance v1, LV1/p;

    move-object/from16 v7, v67

    move-object/from16 v6, v68

    invoke-direct {v1, v11, v6, v7, v9}, LV1/p;-><init>(LV1/Q3;LW1/b;LW1/a;LV1/S2;)V

    const v2, -0x1b9c69cb

    invoke-static {v2, v1, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const v18, 0x30036

    const/16 v19, 0x1c

    move-object v11, v0

    move-object v5, v13

    move-object v13, v3

    move-object v4, v14

    move v14, v1

    move-object v3, v15

    const/16 v1, 0xa

    move v15, v2

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    move-object/from16 v70, v4

    move-object/from16 v71, v5

    move-object/from16 v45, v7

    :goto_39
    const/4 v5, 0x0

    :goto_3a
    move-object v7, v3

    goto/16 :goto_3b

    :cond_53
    move-object v5, v13

    move-object v4, v14

    move-object v3, v15

    move-object/from16 v7, v67

    move-object/from16 v6, v68

    const/16 v1, 0xa

    invoke-virtual {v11}, LV1/Q3;->a()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_54

    const v0, -0x5369631f

    invoke-virtual {v3, v0}, LJ/p;->V(I)V

    invoke-static {v10}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v0

    new-instance v2, LV1/d1;

    const/4 v15, 0x0

    invoke-direct {v2, v11, v6, v7, v15}, LV1/d1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v11, -0x5bf93dd4

    invoke-static {v11, v2, v3}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/4 v14, 0x0

    const/4 v2, 0x0

    const/4 v13, 0x0

    const v18, 0x30036

    const/16 v19, 0x1c

    move-object v11, v0

    move v0, v15

    move v15, v2

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    move-object/from16 v70, v4

    move-object/from16 v71, v5

    move-object/from16 v45, v7

    move v5, v0

    goto :goto_3a

    :cond_54
    const/4 v0, 0x0

    const v2, -0x53693419

    invoke-virtual {v3, v2}, LJ/p;->V(I)V

    invoke-static {v10}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v13

    int-to-float v2, v1

    invoke-static {v2, v2}, Landroidx/compose/foundation/layout/a;->b(FF)Lt/Z;

    move-result-object v14

    new-instance v15, LV1/j;

    const/16 v16, 0x2

    move v2, v0

    move-object v0, v15

    move-object v1, v11

    move v11, v2

    move-object/from16 v2, p0

    move-object/from16 v45, v7

    move-object v7, v3

    move-object/from16 v3, p1

    move-object/from16 v70, v4

    move/from16 v4, v37

    move-object/from16 v71, v5

    move/from16 v5, v16

    invoke-direct/range {v0 .. v5}, LV1/j;-><init>(Ljava/lang/Object;LV1/j4;LV1/S2;ZI)V

    const v0, 0x4e51228c    # 8.7717555E8f

    invoke-static {v0, v15, v7}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/4 v0, 0x0

    const/4 v15, 0x0

    const v18, 0x301b6

    const/16 v19, 0x18

    move v5, v11

    move-object v11, v13

    move-object v13, v14

    move v14, v0

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    goto :goto_3b

    :cond_55
    move-object/from16 v69, v7

    move-object/from16 v71, v13

    move-object/from16 v70, v14

    move-object/from16 v45, v67

    move-object/from16 v6, v68

    goto/16 :goto_39

    :goto_3b
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/16 v15, 0x1c

    int-to-float v14, v15

    invoke-static {v10, v14}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface/range {v49 .. v49}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_56

    const-string v0, "Play radio"

    move-object v3, v0

    goto :goto_3c

    :cond_56
    const/4 v3, 0x0

    :goto_3c
    const v0, -0x5368edcd

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    invoke-interface/range {v49 .. v49}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5b

    const v0, -0x5368e9ba

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    and-int/lit8 v0, v44, 0x70

    const/16 v13, 0x20

    if-eq v0, v13, :cond_58

    and-int/lit8 v0, v44, 0x40

    if-eqz v0, :cond_57

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_57

    goto :goto_3d

    :cond_57
    move v0, v5

    move-object/from16 v12, v66

    goto :goto_3e

    :cond_58
    :goto_3d
    move-object/from16 v12, v66

    const/4 v0, 0x1

    :goto_3e
    invoke-virtual {v7, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v11, v69

    if-nez v0, :cond_59

    if-ne v1, v11, :cond_5a

    :cond_59
    new-instance v1, LV1/Y0;

    invoke-direct {v1, v9, v12, v5}, LV1/Y0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v7, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5a
    check-cast v1, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    move-object v4, v1

    goto :goto_3f

    :cond_5b
    move-object/from16 v12, v66

    move-object/from16 v11, v69

    const/16 v13, 0x20

    const/4 v4, 0x0

    :goto_3f
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const-string v1, "Latest songs"

    const/4 v2, 0x0

    const-string v0, "Fresh this week"

    const/16 v16, 0x36

    const/16 v17, 0x4

    move-object/from16 v5, p3

    move-object/from16 v72, v6

    move/from16 v6, v16

    move-object v15, v7

    move-object/from16 v8, v45

    move/from16 v7, v17

    invoke-static/range {v0 .. v7}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-interface/range {v38 .. v38}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    iget-object v7, v12, LV1/R0;->a:Ljava/lang/String;

    if-nez v0, :cond_5c

    const v0, -0x5368dac7

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    invoke-static {v10}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v6

    const/16 v0, 0xa

    int-to-float v0, v0

    invoke-static {v0, v0}, Landroidx/compose/foundation/layout/a;->b(FF)Lt/Z;

    move-result-object v16

    new-instance v5, LV1/j;

    const/16 v17, 0x1

    move-object v0, v5

    move-object/from16 v1, v38

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move/from16 v4, v37

    move-object v13, v5

    move/from16 v5, v17

    invoke-direct/range {v0 .. v5}, LV1/j;-><init>(Ljava/lang/Object;LV1/j4;LV1/S2;ZI)V

    const v0, 0x4b31bd68    # 1.164836E7f

    invoke-static {v0, v13, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const v18, 0x301b6

    const/16 v19, 0x18

    move-object v5, v11

    move-object v11, v6

    move-object v3, v12

    move v12, v14

    const/16 v6, 0x20

    move-object/from16 v13, v16

    move v4, v14

    move v14, v1

    move-object v1, v15

    move v15, v2

    move-object/from16 v16, v0

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    move-object/from16 v2, v71

    move-object/from16 v0, v72

    goto/16 :goto_40

    :cond_5c
    move-object v5, v11

    move-object v3, v12

    move v6, v13

    move v4, v14

    move-object v1, v15

    move-object/from16 v2, v71

    invoke-static {v7, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5d

    const v0, -0x5368b6b2

    invoke-virtual {v1, v0}, LJ/p;->V(I)V

    invoke-static {v10}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v11

    new-instance v0, LV1/i;

    move-object/from16 v15, v72

    const/4 v14, 0x1

    invoke-direct {v0, v15, v8, v14}, LV1/i;-><init>(LW1/b;LW1/a;I)V

    const v12, 0x3ef5e3df

    invoke-static {v12, v0, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/4 v0, 0x0

    const/16 v17, 0x0

    const/4 v13, 0x0

    const v18, 0x30036

    const/16 v19, 0x1c

    move v12, v4

    move v14, v0

    move-object v0, v15

    move/from16 v15, v17

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    goto :goto_40

    :cond_5d
    move-object/from16 v11, v70

    move-object/from16 v0, v72

    invoke-static {v7, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_5e

    const v11, -0x53689eac

    invoke-virtual {v1, v11}, LJ/p;->V(I)V

    invoke-static {v10}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v11

    new-instance v12, LV1/a1;

    invoke-direct {v12, v3, v0, v8, v9}, LV1/a1;-><init>(LV1/R0;LW1/b;LW1/a;LV1/S2;)V

    const v13, 0x493cb860    # 772998.0f

    invoke-static {v13, v12, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/4 v13, 0x0

    const v18, 0x30036

    const/16 v19, 0x1c

    move v12, v4

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    goto :goto_40

    :cond_5e
    const v11, -0x19a4a3dc

    invoke-virtual {v1, v11}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    :goto_40
    const v11, -0x536858db

    invoke-virtual {v1, v11}, LJ/p;->V(I)V

    invoke-interface/range {v43 .. v43}, Ljava/util/Collection;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_6b

    invoke-static {v10, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v11

    invoke-static {v1, v11}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v3}, LV1/R0;->a()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_5f

    const-string v3, "Charts"

    :cond_5f
    new-instance v11, Ljava/lang/StringBuilder;

    const-string v12, "Most searched \u00b7 "

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const v11, -0x536836bd

    invoke-virtual {v1, v11}, LJ/p;->V(I)V

    and-int/lit8 v11, v44, 0x70

    if-eq v11, v6, :cond_61

    and-int/lit8 v12, v44, 0x40

    if-eqz v12, :cond_60

    invoke-virtual {v1, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_60

    goto :goto_41

    :cond_60
    move-object/from16 v15, v43

    const/4 v12, 0x0

    goto :goto_42

    :cond_61
    :goto_41
    move-object/from16 v15, v43

    const/4 v12, 0x1

    :goto_42
    invoke-virtual {v1, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v12, v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v12, :cond_62

    if-ne v13, v5, :cond_63

    :cond_62
    new-instance v13, LV1/U;

    const/16 v12, 0x9

    invoke-direct {v13, v9, v15, v12}, LV1/U;-><init>(LV1/S2;Ljava/util/List;I)V

    invoke-virtual {v1, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_63
    move-object v12, v13

    check-cast v12, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v13, 0x0

    const-string v14, "Play radio"

    const-string v16, "Most searched songs"

    const/16 v17, 0xc30

    const/16 v18, 0x4

    move-object/from16 v36, v0

    move-object v0, v3

    move-object v3, v1

    move-object/from16 v1, v16

    move-object/from16 v73, v2

    move-object v2, v13

    move-object v13, v3

    move-object v3, v14

    move v14, v4

    move-object v4, v12

    move-object v12, v5

    move-object/from16 v5, p3

    move/from16 v16, v14

    move v14, v6

    move/from16 v6, v17

    move-object/from16 v74, v7

    move/from16 v7, v18

    invoke-static/range {v0 .. v7}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    const/16 v0, 0xe

    int-to-float v1, v0

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    const/16 v2, 0xc

    int-to-float v2, v2

    const/16 v3, 0xb

    const/4 v4, 0x0

    invoke-static {v4, v2, v4, v3}, Landroidx/compose/foundation/layout/a;->c(FFFI)Lt/Z;

    move-result-object v2

    const v3, -0x53681f41

    invoke-virtual {v13, v3}, LJ/p;->V(I)V

    invoke-virtual {v13, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v4, v44, 0xe

    const/4 v5, 0x4

    if-eq v4, v5, :cond_66

    and-int/lit8 v4, v44, 0x8

    if-eqz v4, :cond_64

    move-object/from16 v4, p0

    move-object v6, v8

    invoke-virtual {v13, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_65

    goto :goto_43

    :cond_64
    move-object/from16 v4, p0

    move-object v6, v8

    :cond_65
    const/4 v7, 0x0

    goto :goto_44

    :cond_66
    move-object/from16 v4, p0

    move-object v6, v8

    :goto_43
    const/4 v7, 0x1

    :goto_44
    or-int/2addr v3, v7

    if-eq v11, v14, :cond_68

    and-int/lit8 v7, v44, 0x40

    if-eqz v7, :cond_67

    invoke-virtual {v13, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_67

    goto :goto_45

    :cond_67
    const/4 v7, 0x0

    goto :goto_46

    :cond_68
    :goto_45
    const/4 v7, 0x1

    :goto_46
    or-int/2addr v3, v7

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v3, :cond_6a

    if-ne v7, v12, :cond_69

    goto :goto_47

    :cond_69
    const/4 v3, 0x1

    goto :goto_48

    :cond_6a
    :goto_47
    new-instance v7, LV1/X0;

    const/4 v3, 0x1

    invoke-direct {v7, v15, v4, v9, v3}, LV1/X0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    invoke-virtual {v13, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_48
    move-object/from16 v19, v7

    check-cast v19, LD2/c;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x6180

    move-object v3, v12

    move-object v12, v7

    move-object v7, v13

    move-object v13, v2

    move v2, v14

    move/from16 v75, v16

    move v14, v8

    move-object v8, v15

    move-object v15, v1

    move-object/from16 v16, v20

    move-object/from16 v20, p3

    invoke-static/range {v11 .. v21}, Le1/f;->c(LV/q;Lu/w;Lt/Z;ZLt/e;LV/h;Lr/m;ZLD2/c;LJ/p;I)V

    goto :goto_49

    :cond_6b
    move-object/from16 v36, v0

    move-object/from16 v73, v2

    move/from16 v75, v4

    move-object v3, v5

    move v2, v6

    move-object/from16 v74, v7

    move-object v6, v8

    move-object/from16 v8, v43

    const/16 v0, 0xe

    const/4 v5, 0x4

    move-object/from16 v4, p0

    move-object v7, v1

    :goto_49
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const v1, -0x5367d610

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    move-object/from16 v1, v73

    move-object/from16 v11, v74

    invoke-static {v11, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6d

    invoke-interface/range {v38 .. v38}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_6c

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6d

    :cond_6c
    int-to-float v1, v0

    invoke-static {v10, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v7, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v36 .. v36}, LW1/b;->b()LD0/J;

    move-result-object v31

    invoke-virtual {v6}, LW1/a;->d()J

    move-result-wide v13

    const/16 v30, 0x0

    const/16 v33, 0x6

    const-string v11, "Updating fresh picks\u2026"

    const/4 v12, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v34, 0x0

    const v35, 0xfffa

    move-object/from16 v32, p3

    invoke-static/range {v11 .. v35}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_6d
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/16 v1, 0x24

    int-to-float v1, v1

    invoke-static {v10, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v7, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v10}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v11

    int-to-float v13, v0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/4 v12, 0x0

    const/16 v16, 0xd

    invoke-static/range {v11 .. v16}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v0

    invoke-static {}, Lt/i;->a()Lt/d;

    move-result-object v1

    move-object/from16 v11, v65

    const/16 v8, 0x36

    invoke-static {v1, v11, v7, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v8

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v11

    invoke-static {v7, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v12, Lu0/k;->c:Lu0/j;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v13

    if-eqz v13, :cond_6e

    invoke-virtual {v7, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_4a

    :cond_6e
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_4a
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v12

    invoke-static {v12, v7, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v1

    invoke-static {v1, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v1

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v11

    if-nez v11, :cond_6f

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_70

    :cond_6f
    invoke-static {v8, v7, v8, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_70
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v1

    invoke-static {v1, v7, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lt/i;->c:Lt/c;

    move-object/from16 v1, v64

    const/4 v8, 0x0

    invoke-static {v0, v1, v7, v8}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v0

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v1

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v11

    invoke-static {v7, v10}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v12

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v14

    if-eqz v14, :cond_71

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_4b

    :cond_71
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_4b
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v13

    invoke-static {v13, v7, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v0

    invoke-static {v0, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v11

    if-nez v11, :cond_72

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v11, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_73

    :cond_72
    invoke-static {v1, v7, v1, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_73
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v0

    invoke-static {v0, v7, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {v36 .. v36}, LW1/b;->d()LD0/J;

    move-result-object v13

    const/4 v0, 0x3

    invoke-static {v0}, Lp3/l;->M(I)J

    move-result-wide v21

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v23, 0x0

    const v27, 0xffff7f

    invoke-static/range {v13 .. v27}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    invoke-virtual {v6}, LW1/a;->c()J

    move-result-wide v13

    sget-object v1, LI0/y;->e:LI0/y;

    invoke-static {}, Lm0/d;->U()LI0/y;

    move-result-object v18

    const v33, 0x30006

    const-string v11, "AR MUSIC"

    const/4 v12, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v34, 0x0

    const v35, 0xffda

    move-object/from16 v32, p3

    invoke-static/range {v11 .. v35}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    int-to-float v0, v0

    invoke-static {v10, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v36 .. v36}, LW1/b;->b()LD0/J;

    move-result-object v31

    invoke-virtual {v6}, LW1/a;->d()J

    move-result-wide v13

    const/16 v33, 0x6

    const-string v11, "Sound in glass \u00b7 Native Android edition"

    const/16 v18, 0x0

    const v35, 0xfffa

    invoke-static/range {v11 .. v35}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    int-to-float v0, v5

    invoke-static {v0}, Lt/i;->h(F)Lt/f;

    move-result-object v0

    sget-object v1, LV/b;->m:LV/h;

    const/4 v5, 0x6

    invoke-static {v0, v1, v7, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v0

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v1

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v5

    invoke-static {v7, v10}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v11

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v13

    if-eqz v13, :cond_74

    invoke-virtual {v7, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_4c

    :cond_74
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_4c
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v12

    invoke-static {v12, v7, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v0

    invoke-static {v0, v7, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v5

    if-nez v5, :cond_75

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v5, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_76

    :cond_75
    invoke-static {v1, v7, v1, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_76
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v0

    invoke-static {v0, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v0, 0x2af9dd9b

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    and-int/lit8 v0, v44, 0x70

    if-eq v0, v2, :cond_78

    and-int/lit8 v1, v44, 0x40

    if-eqz v1, :cond_77

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_77

    goto :goto_4d

    :cond_77
    move v5, v8

    goto :goto_4e

    :cond_78
    :goto_4d
    const/4 v5, 0x1

    :goto_4e
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v5, :cond_79

    if-ne v1, v3, :cond_7a

    :cond_79
    new-instance v1, LV1/f;

    const/16 v5, 0x1a

    invoke-direct {v1, v9, v5}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7a
    move-object v12, v1

    check-cast v12, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual {v6}, LW1/a;->c()J

    move-result-wide v13

    invoke-static {v13, v14}, Lc0/u;->a(J)Lc0/u;

    move-result-object v15

    const/4 v14, 0x0

    const/16 v16, 0x0

    const-string v11, "Library"

    const/4 v13, 0x0

    const/16 v18, 0x6

    const/16 v19, 0x2c

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const v1, 0x2af9e7d8

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    if-eq v0, v2, :cond_7c

    and-int/lit8 v1, v44, 0x40

    if-eqz v1, :cond_7b

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7b

    goto :goto_4f

    :cond_7b
    move v5, v8

    goto :goto_50

    :cond_7c
    :goto_4f
    const/4 v5, 0x1

    :goto_50
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v5, :cond_7d

    if-ne v1, v3, :cond_7e

    :cond_7d
    new-instance v1, LV1/f;

    const/16 v5, 0x1b

    invoke-direct {v1, v9, v5}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7e
    move-object v12, v1

    check-cast v12, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual {v6}, LW1/a;->c()J

    move-result-wide v13

    invoke-static {v13, v14}, Lc0/u;->a(J)Lc0/u;

    move-result-object v15

    const/4 v14, 0x0

    const/16 v16, 0x0

    const-string v11, "Home"

    const/4 v13, 0x0

    const/16 v18, 0x6

    const/16 v19, 0x2c

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const v1, 0x2af9f238

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    if-eq v0, v2, :cond_80

    and-int/lit8 v1, v44, 0x40

    if-eqz v1, :cond_7f

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7f

    goto :goto_51

    :cond_7f
    move v5, v8

    goto :goto_52

    :cond_80
    :goto_51
    const/4 v5, 0x1

    :goto_52
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v5, :cond_81

    if-ne v1, v3, :cond_82

    :cond_81
    new-instance v1, LV1/f;

    const/16 v5, 0x1c

    invoke-direct {v1, v9, v5}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_82
    move-object v12, v1

    check-cast v12, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual {v6}, LW1/a;->c()J

    move-result-wide v5

    invoke-static {v5, v6}, Lc0/u;->a(J)Lc0/u;

    move-result-object v15

    const/4 v14, 0x0

    const/16 v16, 0x0

    const-string v11, "Settings"

    const/4 v13, 0x0

    const/16 v18, 0x6

    const/16 v19, 0x2c

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    const v1, -0x536743e9    # -4.340982E-12f

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    if-eq v0, v2, :cond_84

    and-int/lit8 v0, v44, 0x40

    if-eqz v0, :cond_83

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_83

    goto :goto_53

    :cond_83
    move v5, v8

    goto :goto_54

    :cond_84
    :goto_53
    const/4 v5, 0x1

    :goto_54
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v5, :cond_85

    if-ne v0, v3, :cond_86

    :cond_85
    new-instance v0, LV1/f;

    const/16 v1, 0x18

    invoke-direct {v0, v9, v1}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_86
    check-cast v0, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v1, 0x0

    invoke-static {v0, v1, v7, v8}, LV1/C0;->d(LD2/a;LV/q;LJ/p;I)V

    move/from16 v0, v75

    invoke-static {v10, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    :goto_55
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_87

    new-instance v7, LV1/s;

    const/4 v5, 0x3

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/s;-><init>(LV1/j4;LV1/S2;Lt/Z;II)V

    invoke-virtual {v6, v7}, LJ/s0;->f(LD2/e;)V

    :cond_87
    return-void
.end method

.method public static final j(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V
    .locals 61

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v13, p2

    move-object/from16 v12, p3

    move/from16 v11, p4

    const-string v0, "state"

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v14}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x2cf86eb9

    invoke-virtual {v12, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v11, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v11, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v12, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v12, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v11

    goto :goto_2

    :cond_2
    move v0, v11

    :goto_2
    and-int/lit8 v1, v11, 0x30

    const/16 v10, 0x20

    if-nez v1, :cond_5

    and-int/lit8 v1, v11, 0x40

    if-nez v1, :cond_3

    invoke-virtual {v12, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_3

    :cond_3
    invoke-virtual {v12, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_3
    if-eqz v1, :cond_4

    move v1, v10

    goto :goto_4

    :cond_4
    const/16 v1, 0x10

    :goto_4
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v11, 0x180

    if-nez v1, :cond_7

    invoke-virtual {v12, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x100

    goto :goto_5

    :cond_6
    const/16 v1, 0x80

    :goto_5
    or-int/2addr v0, v1

    :cond_7
    move v9, v0

    and-int/lit16 v0, v9, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-object v8, v12

    move-object v3, v14

    goto/16 :goto_39

    :cond_9
    :goto_6
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LW1/b;

    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v12, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/res/Configuration;

    iget v1, v1, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v3, 0x410

    const/4 v5, 0x0

    if-lt v1, v3, :cond_a

    const/16 v16, 0x1

    goto :goto_7

    :cond_a
    move/from16 v16, v5

    :goto_7
    new-instance v1, Lg/a;

    const/4 v3, 0x0

    invoke-direct {v1, v3}, Lg/a;-><init>(I)V

    const v3, 0x762c7b39

    invoke-virtual {v12, v3}, LJ/p;->V(I)V

    invoke-virtual {v12, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    and-int/lit8 v4, v9, 0x70

    if-eq v4, v10, :cond_c

    and-int/lit8 v17, v9, 0x40

    if-eqz v17, :cond_b

    invoke-virtual {v12, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_b

    goto :goto_8

    :cond_b
    move/from16 v17, v5

    goto :goto_9

    :cond_c
    :goto_8
    const/16 v17, 0x1

    :goto_9
    or-int v3, v3, v17

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v18, v8

    sget-object v8, LJ/l;->a:LJ/W;

    if-nez v3, :cond_d

    if-ne v2, v8, :cond_e

    :cond_d
    new-instance v2, LV1/J3;

    const/4 v3, 0x0

    invoke-direct {v2, v14, v0, v3}, LV1/J3;-><init>(LV1/S2;Landroid/content/Context;I)V

    invoke-virtual {v12, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    check-cast v2, LD2/c;

    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    invoke-static {v1, v2, v12, v5}, Lp3/d;->N(Ld1/S;LD2/c;LJ/p;I)Ld/i;

    move-result-object v19

    new-instance v1, Lg/a;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lg/a;-><init>(I)V

    const v2, 0x762cba5b

    invoke-virtual {v12, v2}, LJ/p;->V(I)V

    invoke-virtual {v12, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eq v4, v10, :cond_10

    and-int/lit8 v3, v9, 0x40

    if-eqz v3, :cond_f

    invoke-virtual {v12, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_f

    goto :goto_a

    :cond_f
    move v3, v5

    goto :goto_b

    :cond_10
    :goto_a
    const/4 v3, 0x1

    :goto_b
    or-int/2addr v2, v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_11

    if-ne v3, v8, :cond_12

    :cond_11
    new-instance v3, LV1/J3;

    const/4 v2, 0x1

    invoke-direct {v3, v14, v0, v2}, LV1/J3;-><init>(LV1/S2;Landroid/content/Context;I)V

    invoke-virtual {v12, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    check-cast v3, LD2/c;

    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    invoke-static {v1, v3, v12, v5}, Lp3/d;->N(Ld1/S;LD2/c;LJ/p;I)Ld/i;

    move-result-object v20

    invoke-static/range {p0 .. p0}, LG2/a;->u(LV1/j4;)Lcom/ar/music/app/data/UserProfile;

    move-result-object v21

    if-eqz v21, :cond_13

    invoke-virtual/range {v21 .. v21}, Lcom/ar/music/app/data/UserProfile;->getThemeKey()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_14

    :cond_13
    const-string v0, "ember"

    :cond_14
    invoke-static {v0}, Lcom/ar/music/app/data/ProfileKt;->profileTheme(Ljava/lang/String;)Lcom/ar/music/app/data/ProfileTheme;

    move-result-object v22

    const/4 v3, 0x0

    if-eqz v21, :cond_15

    invoke-virtual/range {v21 .. v21}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v0

    goto :goto_c

    :cond_15
    move-object v0, v3

    :goto_c
    const v1, 0x762cf018

    invoke-virtual {v12, v1}, LJ/p;->V(I)V

    invoke-virtual {v12, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_16

    if-ne v1, v8, :cond_17

    :cond_16
    sget-object v0, LJ/W;->i:LJ/W;

    invoke-static {v3, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v1

    invoke-virtual {v12, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    move-object/from16 v23, v1

    check-cast v23, LJ/c0;

    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    iget-object v0, v15, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v1

    const v0, 0x762d06d4

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    invoke-virtual {v12, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v12, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v24

    or-int v0, v0, v24

    iget-object v3, v15, LV1/j4;->e:Ljava/util/Map;

    invoke-virtual {v12, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v25

    or-int v0, v0, v25

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_18

    if-ne v10, v8, :cond_1b

    :cond_18
    invoke-static {v2, v1}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lr2/l;->E(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_19
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v26

    if-eqz v26, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v26

    move-object/from16 v6, v26

    check-cast v6, Ljava/lang/String;

    invoke-interface {v3, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/Track;

    if-eqz v6, :cond_19

    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_1a
    invoke-virtual {v12, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    check-cast v10, Ljava/util/List;

    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    const v0, 0x762d1bea

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    invoke-virtual {v12, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    const-wide/16 v28, 0x0

    if-nez v0, :cond_1c

    if-ne v6, v8, :cond_1e

    :cond_1c
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-wide/from16 v30, v28

    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/Track;

    invoke-virtual {v6}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v6

    int-to-long v5, v6

    add-long v30, v30, v5

    const/4 v5, 0x0

    goto :goto_e

    :cond_1d
    invoke-static/range {v30 .. v31}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v12, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->longValue()J

    move-result-wide v30

    const/4 v5, 0x0

    invoke-virtual {v12, v5}, LJ/p;->q(Z)V

    const v0, 0x762d288b

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    invoke-virtual {v12, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_20

    if-ne v5, v8, :cond_1f

    goto :goto_f

    :cond_1f
    move-object/from16 v33, v2

    move/from16 v34, v4

    goto/16 :goto_14

    :cond_20
    :goto_f
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_10
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_22

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v32, v6

    check-cast v32, Lcom/ar/music/app/data/Track;

    move-object/from16 v33, v2

    invoke-virtual/range {v32 .. v32}, Lcom/ar/music/app/data/Track;->getArtistId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v32

    if-nez v32, :cond_21

    move/from16 v34, v4

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v32, v4

    goto :goto_11

    :cond_21
    move/from16 v34, v4

    :goto_11
    move-object/from16 v2, v32

    check-cast v2, Ljava/util/List;

    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, v33

    move/from16 v4, v34

    goto :goto_10

    :cond_22
    move-object/from16 v33, v2

    move/from16 v34, v4

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_24

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    invoke-static {v4}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/Track;

    invoke-virtual {v6}, Lcom/ar/music/app/data/Track;->getPrimaryArtist()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move-wide/from16 v35, v28

    :goto_13
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v32

    if-eqz v32, :cond_23

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v32

    check-cast v32, Lcom/ar/music/app/data/Track;

    move-object/from16 v37, v0

    invoke-virtual/range {v32 .. v32}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v0

    int-to-long v14, v0

    add-long v35, v35, v14

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v0, v37

    goto :goto_13

    :cond_23
    move-object/from16 v37, v0

    invoke-static/range {v35 .. v36}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v4, Lq2/o;

    invoke-direct {v4, v5, v6, v0}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v0, v37

    goto :goto_12

    :cond_24
    new-instance v0, LV1/h1;

    const/4 v4, 0x7

    invoke-direct {v0, v4}, LV1/h1;-><init>(I)V

    invoke-static {v2, v0}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    const/4 v2, 0x5

    invoke-static {v0, v2}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v5

    invoke-virtual {v12, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_14
    move-object v15, v5

    check-cast v15, Ljava/util/List;

    const/4 v2, 0x0

    invoke-virtual {v12, v2}, LJ/p;->q(Z)V

    invoke-static {v15}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/o;

    const-wide/16 v4, 0x1

    if-eqz v0, :cond_26

    iget-object v0, v0, Lq2/o;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v35

    cmp-long v0, v35, v4

    if-gez v0, :cond_25

    goto :goto_15

    :cond_25
    move-wide/from16 v4, v35

    :cond_26
    :goto_15
    move-wide/from16 v35, v4

    const v0, 0x762d5614

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    invoke-virtual {v12, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    const/4 v14, 0x6

    if-nez v0, :cond_27

    if-ne v2, v8, :cond_2b

    :cond_27
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_16
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_29

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Track;

    invoke-static {v4}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    if-eqz v5, :cond_28

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :goto_17
    const/4 v6, 0x1

    goto :goto_18

    :cond_28
    const/4 v5, 0x0

    goto :goto_17

    :goto_18
    add-int/2addr v5, v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_29
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    const-string v2, "<get-entries>(...)"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, LV1/h1;

    const/16 v4, 0x8

    invoke-direct {v2, v4}, LV1/h1;-><init>(I)V

    invoke-static {v0, v2}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v14}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v0, v4}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_19
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    new-instance v6, Lq2/i;

    invoke-direct {v6, v5, v4}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_19

    :cond_2a
    invoke-virtual {v12, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2b
    move-object/from16 v32, v2

    check-cast v32, Ljava/util/List;

    const/4 v2, 0x0

    invoke-virtual {v12, v2}, LJ/p;->q(Z)V

    invoke-static/range {v32 .. v32}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq2/i;

    if-eqz v0, :cond_2d

    iget-object v0, v0, Lq2/i;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_2d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v6

    const/4 v5, 0x1

    if-ge v6, v5, :cond_2c

    move v6, v5

    :cond_2c
    move/from16 v27, v6

    goto :goto_1a

    :cond_2d
    const/4 v5, 0x1

    move/from16 v27, v5

    :goto_1a
    const v0, 0x762d8798    # 8.798999E32f

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    invoke-virtual {v12, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v12, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    const/16 v6, 0x8

    if-nez v0, :cond_2e

    if-ne v2, v8, :cond_31

    :cond_2e
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2f
    :goto_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_30

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Track;

    if-eqz v4, :cond_2f

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1b

    :cond_30
    invoke-static {v0, v6}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v12, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_31
    move-object/from16 v37, v2

    check-cast v37, Ljava/util/List;

    const/4 v2, 0x0

    invoke-virtual {v12, v2}, LJ/p;->q(Z)V

    if-eqz v21, :cond_33

    invoke-virtual/range {v21 .. v21}, Lcom/ar/music/app/data/UserProfile;->isPrivate()Z

    move-result v0

    if-nez v0, :cond_32

    goto :goto_1c

    :cond_32
    const/16 v38, 0x0

    goto :goto_1d

    :cond_33
    :goto_1c
    move/from16 v38, v5

    :goto_1d
    if-eqz v38, :cond_35

    if-eqz v21, :cond_34

    invoke-virtual/range {v21 .. v21}, Lcom/ar/music/app/data/UserProfile;->getShowListeningHistory()Z

    move-result v0

    goto :goto_1e

    :cond_34
    move v0, v5

    :goto_1e
    if-eqz v0, :cond_35

    move/from16 v39, v5

    goto :goto_1f

    :cond_35
    const/16 v39, 0x0

    :goto_1f
    if-eqz v38, :cond_37

    if-eqz v21, :cond_36

    invoke-virtual/range {v21 .. v21}, Lcom/ar/music/app/data/UserProfile;->getShowRecentlyPlayed()Z

    move-result v0

    goto :goto_20

    :cond_36
    move v0, v5

    :goto_20
    if-eqz v0, :cond_37

    move/from16 v40, v5

    goto :goto_21

    :cond_37
    const/16 v40, 0x0

    :goto_21
    if-eqz v21, :cond_38

    invoke-virtual/range {v21 .. v21}, Lcom/ar/music/app/data/UserProfile;->getCreatedAt()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_22

    :cond_38
    const/4 v0, 0x0

    :goto_22
    const v2, 0x762db7ee

    invoke-virtual {v12, v2}, LJ/p;->V(I)V

    invoke-virtual {v12, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_39

    if-ne v2, v8, :cond_3d

    :cond_39
    if-eqz v21, :cond_3a

    invoke-virtual/range {v21 .. v21}, Lcom/ar/music/app/data/UserProfile;->getCreatedAt()J

    move-result-wide v2

    goto :goto_23

    :cond_3a
    move-wide/from16 v2, v28

    :goto_23
    cmp-long v0, v2, v28

    if-lez v0, :cond_3c

    :try_start_0
    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v4, "MMMM yyyy"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v5

    invoke-direct {v0, v4, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v4, Ljava/util/Date;

    invoke-direct {v4, v2, v3}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v0, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_24

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_24
    instance-of v2, v0, Lq2/k;

    if-eqz v2, :cond_3b

    const/4 v0, 0x0

    :cond_3b
    check-cast v0, Ljava/lang/String;

    move-object v2, v0

    goto :goto_25

    :cond_3c
    const/4 v2, 0x0

    :goto_25
    invoke-virtual {v12, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3d
    move-object v0, v2

    check-cast v0, Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v12, v2}, LJ/p;->q(Z)V

    sget-object v5, LV/n;->a:LV/n;

    invoke-static/range {p3 .. p3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v2

    sget-object v3, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v3, v2}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v2

    invoke-static {v2, v13}, Landroidx/compose/foundation/layout/a;->m(LV/q;Lt/Z;)LV/q;

    move-result-object v2

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_3e

    const/16 v3, 0x10

    int-to-float v3, v3

    goto :goto_26

    :cond_3e
    const/16 v4, 0x20

    int-to-float v3, v4

    :goto_26
    const/16 v4, 0x16

    int-to-float v4, v4

    invoke-static {v2, v3, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    sget-object v3, Lt/i;->c:Lt/c;

    move-object/from16 v17, v10

    sget-object v10, LV/b;->p:LV/g;

    const/4 v6, 0x0

    invoke-static {v3, v10, v12, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v14

    iget v6, v12, LJ/p;->P:I

    move-object/from16 v42, v1

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v12, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v43, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v43 .. v43}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v43, v10

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    move-object/from16 v44, v3

    iget-boolean v3, v12, LJ/p;->O:Z

    if-eqz v3, :cond_3f

    invoke-virtual {v12, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_27

    :cond_3f
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_27
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, v12, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v14, Lu0/j;->e:Lu0/h;

    invoke-static {v14, v12, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    move-object/from16 v45, v3

    iget-boolean v3, v12, LJ/p;->O:Z

    if-nez v3, :cond_40

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move/from16 v46, v4

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_41

    goto :goto_28

    :cond_40
    move/from16 v46, v4

    :goto_28
    invoke-static {v6, v12, v6, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_41
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v12, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-nez v21, :cond_42

    const-string v2, "Profile"

    goto :goto_29

    :cond_42
    invoke-virtual/range {v21 .. v21}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v2

    const-string v3, "@"

    invoke-static {v3, v2}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :goto_29
    new-instance v3, LV1/w1;

    const/4 v4, 0x1

    move-object/from16 v47, v10

    move-object/from16 v10, p1

    invoke-direct {v3, v10, v4}, LV1/w1;-><init>(LV1/S2;I)V

    const v4, -0x29468cfa

    invoke-static {v4, v3, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v48

    const-string v3, "glass."

    const/4 v4, 0x0

    const-string v49, "Your listening "

    const/16 v50, 0x61b0

    const/16 v51, 0x8

    move-object/from16 v52, v1

    move-object v1, v2

    move-object/from16 v2, v49

    move-object/from16 v53, v44

    move-object/from16 v54, v45

    move/from16 v55, v34

    move/from16 v25, v46

    const/16 v24, 0x20

    move-object v10, v5

    const/16 v28, 0x1

    move-object/from16 v5, v48

    move-object/from16 v56, v6

    move-object/from16 v6, p3

    move-object/from16 v28, v7

    move/from16 v7, v50

    move-object/from16 v57, v8

    move-object/from16 v29, v18

    move/from16 v8, v51

    invoke-static/range {v1 .. v8}, LV1/C0;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;LD2/e;LJ/p;II)V

    const/16 v1, 0xe

    int-to-float v8, v1

    invoke-static {v10, v8}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v12, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const v1, 0xa7d7be

    invoke-virtual {v12, v1}, LJ/p;->V(I)V

    move-object/from16 v7, p0

    iget-object v1, v7, LV1/j4;->h:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const/high16 v6, 0x3f800000    # 1.0f

    if-nez v1, :cond_43

    invoke-static {v10, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v18

    const/16 v1, 0x8

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v34

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v41

    new-instance v5, LV1/O0;

    move-object v1, v5

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, v21

    move-object v7, v5

    move-object/from16 v5, v29

    move-object/from16 v6, v28

    invoke-direct/range {v1 .. v6}, LV1/O0;-><init>(LV1/j4;LV1/S2;Lcom/ar/music/app/data/UserProfile;LW1/a;LW1/b;)V

    const v1, 0x23086c03

    invoke-static {v1, v7, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v4, 0x0

    const v44, 0x1801b6

    const/16 v45, 0x38

    move-object/from16 v1, v18

    move-object/from16 v2, v34

    move-object/from16 v3, v41

    move/from16 v58, v8

    move-object/from16 v8, p3

    move/from16 v18, v9

    move/from16 v9, v44

    move-object/from16 v34, v14

    move-object/from16 v24, v15

    move-object/from16 v59, v43

    move-object/from16 v60, v47

    move-object/from16 v14, p1

    move-object v15, v10

    move/from16 v10, v45

    invoke-static/range {v1 .. v10}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    move/from16 v1, v58

    invoke-static {v15, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v12, v1}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_2a
    const/4 v10, 0x0

    goto :goto_2b

    :cond_43
    move/from16 v18, v9

    move-object/from16 v34, v14

    move-object/from16 v24, v15

    move-object/from16 v59, v43

    move-object/from16 v60, v47

    move-object/from16 v14, p1

    move-object v15, v10

    goto :goto_2a

    :goto_2b
    invoke-virtual {v12, v10}, LJ/p;->q(Z)V

    const/16 v1, 0x1a

    const/16 v2, 0x12

    const/16 v9, 0x22

    if-nez v21, :cond_45

    const v0, 0x146e85c4

    invoke-virtual {v12, v0}, LJ/p;->V(I)V

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    int-to-float v4, v9

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v5

    if-eqz v5, :cond_44

    int-to-float v1, v2

    goto :goto_2c

    :cond_44
    int-to-float v1, v1

    :goto_2c
    new-instance v5, Lt/Z;

    invoke-direct {v5, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    new-instance v1, LV1/d1;

    const/4 v2, 0x3

    move-object/from16 v7, v28

    move-object/from16 v8, v29

    invoke-direct {v1, v7, v8, v14, v2}, LV1/d1;-><init>(LW1/b;LW1/a;Ljava/lang/Object;I)V

    const v2, -0x5309e240

    invoke-static {v2, v1, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v6

    const/16 v21, 0x0

    const/16 v22, 0x0

    const v23, 0x30036

    const/16 v28, 0x18

    move-object v1, v3

    move v2, v4

    move-object v3, v5

    move/from16 v4, v21

    move/from16 v5, v22

    move-object/from16 v29, v7

    move-object/from16 v7, p3

    move-object/from16 v41, v8

    move/from16 v8, v23

    move/from16 v9, v28

    invoke-static/range {v1 .. v9}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v12, v10}, LJ/p;->q(Z)V

    move-object v14, v12

    move-object/from16 v21, v15

    move-object/from16 v0, v34

    move v15, v10

    goto/16 :goto_2e

    :cond_45
    move-object/from16 v41, v29

    const/high16 v9, 0x3f800000    # 1.0f

    move-object/from16 v29, v28

    const v3, 0x148c57e1

    invoke-virtual {v12, v3}, LJ/p;->V(I)V

    invoke-static {v15, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v28

    const/16 v8, 0x22

    int-to-float v7, v8

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_46

    int-to-float v1, v2

    goto :goto_2d

    :cond_46
    int-to-float v1, v1

    :goto_2d
    new-instance v6, Lt/Z;

    invoke-direct {v6, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    new-instance v5, LV1/L3;

    move-object v1, v5

    move-object/from16 v2, v22

    move-object/from16 v3, v21

    move/from16 v4, v38

    move-object/from16 v21, v15

    move-object v15, v5

    move-object/from16 v5, v33

    move-object/from16 v22, v6

    move-object/from16 v6, p1

    move/from16 v33, v7

    move-object/from16 v7, p0

    move-object/from16 v8, v42

    move-wide/from16 v9, v30

    move-object/from16 v11, v29

    move-object/from16 v12, v41

    move-object v13, v0

    move-object/from16 v0, v34

    move-object/from16 v14, v23

    invoke-direct/range {v1 .. v14}, LV1/L3;-><init>(Lcom/ar/music/app/data/ProfileTheme;Lcom/ar/music/app/data/UserProfile;ZLjava/util/List;LV1/S2;LV1/j4;Ljava/util/List;JLW1/b;LW1/a;Ljava/lang/String;LJ/c0;)V

    const v1, -0x364288a9

    move-object/from16 v14, p3

    invoke-static {v1, v15, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v6

    const/4 v4, 0x0

    const/4 v5, 0x0

    const v8, 0x30036

    const/16 v9, 0x18

    move-object/from16 v1, v28

    move/from16 v2, v33

    move-object/from16 v3, v22

    move-object/from16 v7, p3

    invoke-static/range {v1 .. v9}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v15, 0x0

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    :goto_2e
    const/16 v1, 0x18

    int-to-float v1, v1

    move-object/from16 v13, v21

    invoke-static {v13, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v14, v1}, Lt/b;->b(LJ/p;LV/q;)V

    new-instance v12, LV1/O3;

    move-object v1, v12

    move/from16 v2, v39

    move/from16 v3, v38

    move/from16 v4, v40

    move-object/from16 v5, p1

    move-object/from16 v6, v37

    move-object/from16 v7, v24

    move-object/from16 v8, v29

    move-object/from16 v9, v41

    move-wide/from16 v10, v35

    move-object v15, v12

    move-object/from16 v12, v32

    move-object/from16 v34, v0

    move-object v0, v13

    move-object/from16 v13, v17

    move/from16 v14, v27

    invoke-direct/range {v1 .. v14}, LV1/O3;-><init>(ZZZLV1/S2;Ljava/util/List;Ljava/util/List;LW1/b;LW1/a;JLjava/util/List;Ljava/util/List;I)V

    const v1, 0x76c9b4b0

    move-object/from16 v8, p3

    invoke-static {v1, v15, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v9

    new-instance v10, LV1/P3;

    move-object v1, v10

    move-object/from16 v2, p1

    move-object/from16 v3, p0

    move-object/from16 v4, v41

    move-object/from16 v5, v29

    move-object/from16 v6, v19

    move-object/from16 v7, v20

    invoke-direct/range {v1 .. v7}, LV1/P3;-><init>(LV1/S2;LV1/j4;LW1/a;LW1/b;Ld/i;Ld/i;)V

    const v1, -0x6037f62e

    invoke-static {v1, v10, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    if-eqz v16, :cond_50

    const v2, 0x15fa1898

    invoke-virtual {v8, v2}, LJ/p;->V(I)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    invoke-static/range {v25 .. v25}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    sget-object v5, LV/b;->m:LV/h;

    const/4 v6, 0x6

    invoke-static {v4, v5, v8, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v8, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v8, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v10, v8, LJ/p;->O:Z

    if-eqz v10, :cond_47

    move-object/from16 v10, v60

    invoke-virtual {v8, v10}, LJ/p;->m(LD2/a;)V

    :goto_2f
    move-object/from16 v11, v54

    goto :goto_30

    :cond_47
    move-object/from16 v10, v60

    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    goto :goto_2f

    :goto_30
    invoke-static {v11, v8, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v4, v34

    invoke-static {v4, v8, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v7, v8, LJ/p;->O:Z

    if-nez v7, :cond_48

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v7, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_49

    :cond_48
    move-object/from16 v7, v52

    goto :goto_32

    :cond_49
    move-object/from16 v7, v52

    :goto_31
    move-object/from16 v5, v56

    goto :goto_33

    :goto_32
    invoke-static {v5, v8, v5, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_31

    :goto_33
    invoke-static {v5, v8, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v3, 0x3fd33333    # 1.65f

    invoke-static {v3}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    move-object/from16 v13, v53

    move-object/from16 v14, v59

    const/4 v12, 0x0

    invoke-static {v13, v14, v8, v12}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v15

    iget v12, v8, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v2

    invoke-static {v8, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v6, v8, LJ/p;->O:Z

    if-eqz v6, :cond_4a

    invoke-virtual {v8, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_34

    :cond_4a
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_34
    invoke-static {v11, v8, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v8, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v8, LJ/p;->O:Z

    if-nez v2, :cond_4b

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4c

    :cond_4b
    invoke-static {v12, v8, v12, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4c
    invoke-static {v5, v8, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v2, 0x6

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v9, v8, v3}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x1

    invoke-virtual {v8, v2}, LJ/p;->q(Z)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v3}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/4 v6, 0x0

    invoke-static {v13, v14, v8, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v9

    iget v6, v8, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v8, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v13, v8, LJ/p;->O:Z

    if-eqz v13, :cond_4d

    invoke-virtual {v8, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_35

    :cond_4d
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_35
    invoke-static {v11, v8, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v8, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v8, LJ/p;->O:Z

    if-nez v4, :cond_4e

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v4, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_4f

    :cond_4e
    invoke-static {v6, v8, v6, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4f
    invoke-static {v5, v8, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v3, 0x6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v8, v3}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v8, v2}, LJ/p;->q(Z)V

    invoke-virtual {v8, v2}, LJ/p;->q(Z)V

    const/4 v1, 0x0

    invoke-virtual {v8, v1}, LJ/p;->q(Z)V

    goto :goto_36

    :cond_50
    const/4 v2, 0x1

    const v3, 0x15fda947

    invoke-virtual {v8, v3}, LJ/p;->V(I)V

    const/4 v3, 0x6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v9, v8, v4}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    int-to-float v4, v3

    invoke-static {v0, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v8, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v8, v3}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x0

    invoke-virtual {v8, v1}, LJ/p;->q(Z)V

    :goto_36
    const v1, 0xb5a9f9

    invoke-virtual {v8, v1}, LJ/p;->V(I)V

    move/from16 v3, v55

    const/16 v1, 0x20

    if-eq v3, v1, :cond_52

    and-int/lit8 v1, v18, 0x40

    move-object/from16 v3, p1

    if-eqz v1, :cond_51

    invoke-virtual {v8, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_51

    goto :goto_37

    :cond_51
    const/4 v6, 0x0

    goto :goto_38

    :cond_52
    move-object/from16 v3, p1

    :goto_37
    move v6, v2

    :goto_38
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v6, :cond_53

    move-object/from16 v4, v57

    if-ne v1, v4, :cond_54

    :cond_53
    new-instance v1, LV1/h3;

    const/16 v4, 0xb

    invoke-direct {v1, v3, v4}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v8, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_54
    check-cast v1, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v8, v4}, LJ/p;->q(Z)V

    const/4 v5, 0x0

    invoke-static {v1, v5, v8, v4}, LV1/C0;->d(LD2/a;LV/q;LJ/p;I)V

    const/16 v1, 0x22

    int-to-float v1, v1

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v8, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v8, v2}, LJ/p;->q(Z)V

    :goto_39
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_55

    new-instance v7, LV1/s;

    const/4 v6, 0x5

    move-object v1, v7

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move/from16 v5, p4

    invoke-direct/range {v1 .. v6}, LV1/s;-><init>(LV1/j4;LV1/S2;Lt/Z;II)V

    iput-object v7, v0, LJ/s0;->d:LD2/e;

    :cond_55
    return-void
.end method

.method public static final k(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;LJ/p;I)V
    .locals 23

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    move-object/from16 v15, p3

    move/from16 v14, p4

    const v0, -0xf26ba1

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v14, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v15, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v14

    goto :goto_2

    :cond_2
    move v0, v14

    :goto_2
    and-int/lit8 v2, v14, 0x30

    if-nez v2, :cond_5

    and-int/lit8 v2, v14, 0x40

    if-nez v2, :cond_3

    invoke-virtual {v15, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_3

    :cond_3
    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_3
    if-eqz v2, :cond_4

    const/16 v2, 0x20

    goto :goto_4

    :cond_4
    const/16 v2, 0x10

    :goto_4
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v14, 0x180

    const/16 v3, 0x100

    if-nez v2, :cond_8

    and-int/lit16 v2, v14, 0x200

    if-nez v2, :cond_6

    invoke-virtual {v15, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_5

    :cond_6
    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_5
    if-eqz v2, :cond_7

    move v2, v3

    goto :goto_6

    :cond_7
    const/16 v2, 0x80

    :goto_6
    or-int/2addr v0, v2

    :cond_8
    and-int/lit16 v2, v0, 0x93

    const/16 v4, 0x92

    if-ne v2, v4, :cond_a

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_7

    :cond_9
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_f

    :cond_a
    :goto_7
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/b;

    iget-object v5, v8, LV1/j4;->E:Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    const v6, -0x6f4f766c

    invoke-virtual {v15, v6}, LJ/p;->V(I)V

    if-eqz v5, :cond_b

    iget-object v6, v9, LV1/S2;->p:LT2/A;

    invoke-static {v6, v15}, LJ/d;->x(LT2/O;LJ/p;)LJ/c0;

    move-result-object v6

    invoke-interface {v6}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LV1/X2;

    iget-wide v10, v6, LV1/X2;->a:D

    const-wide/high16 v12, 0x3ff0000000000000L    # 1.0

    move-object/from16 v16, v2

    iget-wide v1, v8, LV1/j4;->G:D

    invoke-static {v12, v13, v1, v2}, Ljava/lang/Math;->max(DD)D

    move-result-wide v1

    div-double v17, v10, v1

    const-wide/16 v19, 0x0

    const-wide/high16 v21, 0x3ff0000000000000L    # 1.0

    invoke-static/range {v17 .. v22}, LE1/b;->A(DDD)D

    move-result-wide v1

    double-to-float v1, v1

    :goto_8
    move v10, v1

    goto :goto_9

    :cond_b
    move-object/from16 v16, v2

    const/4 v1, 0x0

    goto :goto_8

    :goto_9
    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    sget-object v2, LV/n;->a:LV/n;

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v11

    if-eqz v11, :cond_c

    const/16 v11, 0x104

    :goto_a
    int-to-float v11, v11

    goto :goto_b

    :cond_c
    const/16 v11, 0x12c

    goto :goto_a

    :goto_b
    invoke-static {v2, v11}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v17

    const v2, -0x6f4f5505

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-virtual {v15, v5}, LJ/p;->h(Z)Z

    move-result v2

    and-int/lit16 v11, v0, 0x380

    const/4 v12, 0x1

    if-eq v11, v3, :cond_e

    and-int/lit16 v3, v0, 0x200

    if-eqz v3, :cond_d

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    goto :goto_c

    :cond_d
    move v3, v1

    goto :goto_d

    :cond_e
    :goto_c
    move v3, v12

    :goto_d
    or-int/2addr v2, v3

    and-int/lit8 v3, v0, 0xe

    const/4 v6, 0x4

    if-eq v3, v6, :cond_10

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_f

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    goto :goto_e

    :cond_f
    move v12, v1

    :cond_10
    :goto_e
    or-int v0, v2, v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_11

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v2, v0, :cond_12

    :cond_11
    new-instance v2, LV1/U0;

    const/4 v0, 0x0

    invoke-direct {v2, v5, v9, v7, v0}, LV1/U0;-><init>(ZLV1/S2;Ljava/lang/Object;I)V

    invoke-virtual {v15, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    move-object/from16 v21, v2

    check-cast v21, LD2/a;

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v18, 0x0

    const/16 v22, 0x7

    invoke-static/range {v17 .. v22}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v11

    const/16 v0, 0x18

    int-to-float v12, v0

    const/16 v0, 0xa

    int-to-float v0, v0

    new-instance v13, Lt/Z;

    invoke-direct {v13, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/4 v0, 0x6

    int-to-float v6, v0

    new-instance v3, LV1/g1;

    move-object v0, v3

    move-object/from16 v1, v16

    move-object/from16 v2, p0

    move-object v7, v3

    move-object/from16 v3, p2

    move/from16 v16, v6

    move v6, v10

    invoke-direct/range {v0 .. v6}, LV1/g1;-><init>(LW1/a;Lcom/ar/music/app/data/Track;LV1/S2;LW1/b;ZF)V

    const v0, 0x7cc36bee

    invoke-static {v0, v7, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/16 v18, 0x10

    const/4 v1, 0x0

    const v17, 0x30db0

    move-object v10, v11

    move v11, v12

    move-object v12, v13

    move/from16 v13, v16

    move v14, v1

    move-object v15, v0

    move-object/from16 v16, p3

    invoke-static/range {v10 .. v18}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_f
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_13

    new-instance v7, LV1/V0;

    const/4 v5, 0x0

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/V0;-><init>(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_13
    return-void
.end method

.method public static final l(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;LJ/p;I)V
    .locals 30

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v15, p2

    move-object/from16 v14, p8

    move/from16 v13, p9

    const-string v2, "trackIds"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "state"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "vm"

    invoke-static {v2, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, 0x5d2fc240

    invoke-virtual {v14, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v13, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v14, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v13

    goto :goto_1

    :cond_1
    move v2, v13

    :goto_1
    and-int/lit8 v3, v13, 0x30

    if-nez v3, :cond_4

    and-int/lit8 v3, v13, 0x40

    if-nez v3, :cond_2

    invoke-virtual {v14, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_2

    :cond_2
    invoke-virtual {v14, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    :goto_2
    if-eqz v3, :cond_3

    const/16 v3, 0x20

    goto :goto_3

    :cond_3
    const/16 v3, 0x10

    :goto_3
    or-int/2addr v2, v3

    :cond_4
    and-int/lit16 v3, v13, 0x180

    if-nez v3, :cond_7

    and-int/lit16 v3, v13, 0x200

    if-nez v3, :cond_5

    invoke-virtual {v14, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_4

    :cond_5
    invoke-virtual {v14, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    :goto_4
    if-eqz v3, :cond_6

    const/16 v3, 0x100

    goto :goto_5

    :cond_6
    const/16 v3, 0x80

    :goto_5
    or-int/2addr v2, v3

    :cond_7
    and-int/lit16 v3, v13, 0xc00

    move-object/from16 v12, p3

    if-nez v3, :cond_9

    invoke-virtual {v14, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x800

    goto :goto_6

    :cond_8
    const/16 v3, 0x400

    :goto_6
    or-int/2addr v2, v3

    :cond_9
    and-int/lit16 v3, v13, 0x6000

    move/from16 v11, p4

    if-nez v3, :cond_b

    invoke-virtual {v14, v11}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_a

    const/16 v3, 0x4000

    goto :goto_7

    :cond_a
    const/16 v3, 0x2000

    :goto_7
    or-int/2addr v2, v3

    :cond_b
    const/high16 v3, 0x30000

    and-int/2addr v3, v13

    move/from16 v10, p5

    if-nez v3, :cond_d

    invoke-virtual {v14, v10}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_c

    const/high16 v3, 0x20000

    goto :goto_8

    :cond_c
    const/high16 v3, 0x10000

    :goto_8
    or-int/2addr v2, v3

    :cond_d
    const/high16 v3, 0xd80000

    or-int v17, v2, v3

    const v2, 0x492493

    and-int v2, v17, v2

    const v3, 0x492492

    if-ne v2, v3, :cond_f

    invoke-virtual/range {p8 .. p8}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_e

    goto :goto_9

    :cond_e
    invoke-virtual/range {p8 .. p8}, LJ/p;->Q()V

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object v0, v14

    goto/16 :goto_13

    :cond_f
    :goto_9
    invoke-virtual/range {p8 .. p8}, LJ/p;->S()V

    and-int/lit8 v2, v13, 0x1

    sget-object v9, LV/n;->a:LV/n;

    const/16 v18, 0x0

    if-eqz v2, :cond_11

    invoke-virtual/range {p8 .. p8}, LJ/p;->A()Z

    move-result v2

    if-eqz v2, :cond_10

    goto :goto_a

    :cond_10
    invoke-virtual/range {p8 .. p8}, LJ/p;->Q()V

    move-object/from16 v27, p6

    move-object/from16 v8, p7

    goto :goto_b

    :cond_11
    :goto_a
    move-object v8, v9

    move-object/from16 v27, v18

    :goto_b
    invoke-virtual/range {p8 .. p8}, LJ/p;->r()V

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p0 .. p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_12
    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_13

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v4, v0, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/Track;

    if-eqz v3, :cond_12

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_13
    invoke-static/range {p8 .. p8}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-eqz v2, :cond_14

    const/16 v2, 0x32

    goto :goto_d

    :cond_14
    const/16 v2, 0x64

    :goto_d
    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    const/4 v6, 0x0

    invoke-static {v3, v4, v14, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v14, LJ/p;->P:I

    invoke-virtual/range {p8 .. p8}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v14, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p8 .. p8}, LJ/p;->Z()V

    iget-boolean v1, v14, LJ/p;->O:Z

    if-eqz v1, :cond_15

    invoke-virtual {v14, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_15
    invoke-virtual/range {p8 .. p8}, LJ/p;->i0()V

    :goto_e
    sget-object v0, Lu0/j;->f:Lu0/h;

    invoke-static {v0, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, v14, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v1, v14, LJ/p;->O:Z

    if-nez v1, :cond_16

    invoke-virtual/range {p8 .. p8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    :cond_16
    invoke-static {v4, v14, v4, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_17
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v14, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v0, 0x3392ce7e

    invoke-virtual {v14, v0}, LJ/p;->V(I)V

    invoke-static {v7, v2}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v3, 0x0

    :goto_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_19

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v19, v3, 0x1

    if-ltz v3, :cond_18

    move-object v2, v1

    check-cast v2, Lcom/ar/music/app/data/Track;

    sget v1, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v1, v1, 0x200

    shl-int/lit8 v4, v17, 0x3

    and-int/lit16 v5, v4, 0x380

    or-int/2addr v1, v5

    or-int/lit16 v1, v1, 0x1000

    and-int/lit16 v5, v4, 0x1c00

    or-int/2addr v1, v5

    const v5, 0xe000

    and-int/2addr v4, v5

    or-int/2addr v1, v4

    shl-int/lit8 v4, v17, 0x6

    const/high16 v5, 0x380000

    and-int/2addr v5, v4

    or-int/2addr v1, v5

    const/high16 v5, 0x1c00000

    and-int/2addr v4, v5

    or-int/2addr v1, v4

    shl-int/lit8 v4, v17, 0x9

    const/high16 v5, 0x70000000

    and-int/2addr v4, v5

    or-int/2addr v1, v4

    const/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x520

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move-object/from16 v24, v7

    move-object/from16 v7, v21

    move-object/from16 v28, v8

    move/from16 v8, p4

    move-object/from16 v29, v9

    move/from16 v9, p5

    move-object/from16 v10, v16

    move-object/from16 v11, v27

    move-object/from16 v12, v20

    move-object/from16 v13, p8

    move v14, v1

    move/from16 v15, v22

    move/from16 v16, v23

    invoke-static/range {v2 .. v16}, LV1/C0;->u(Lcom/ar/music/app/data/Track;ILV1/j4;LV1/S2;Ljava/util/List;LV/q;ZZLjava/lang/Integer;Ljava/lang/String;LD2/a;LJ/p;III)V

    move-object/from16 v15, p2

    move-object/from16 v12, p3

    move/from16 v11, p4

    move/from16 v10, p5

    move-object/from16 v14, p8

    move/from16 v13, p9

    move/from16 v3, v19

    move-object/from16 v7, v24

    move-object/from16 v8, v28

    move-object/from16 v9, v29

    goto :goto_f

    :cond_18
    invoke-static {}, Lr2/m;->x()V

    throw v18

    :cond_19
    move-object/from16 v24, v7

    move-object/from16 v28, v8

    move-object/from16 v29, v9

    move-object v0, v14

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    const v2, 0x3392f892

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    const/4 v4, 0x1

    if-eqz v2, :cond_1d

    const/high16 v2, 0x3f800000    # 1.0f

    move-object/from16 v3, v29

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0x14

    int-to-float v3, v3

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->h:LV/i;

    invoke-static {v3, v1}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v5, v0, LJ/p;->P:I

    invoke-virtual/range {p8 .. p8}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p8 .. p8}, LJ/p;->Z()V

    iget-boolean v8, v0, LJ/p;->O:Z

    if-eqz v8, :cond_1a

    invoke-virtual {v0, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_1a
    invoke-virtual/range {p8 .. p8}, LJ/p;->i0()V

    :goto_10
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v0, LJ/p;->O:Z

    if-nez v6, :cond_1b

    invoke-virtual/range {p8 .. p8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1c

    :cond_1b
    invoke-static {v5, v0, v5, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1c
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/b;

    iget-object v5, v2, LW1/b;->j:LD0/J;

    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    iget-wide v14, v2, LW1/a;->c:J

    const/16 v21, 0x0

    const/16 v24, 0x6

    const-string v2, "Nothing here yet."

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-wide/from16 v22, v14

    move-object/from16 v14, v16

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move v1, v4

    move-object/from16 v29, v5

    move-wide/from16 v4, v22

    move-object/from16 v22, v29

    move-object/from16 v23, p8

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_11
    const/4 v2, 0x0

    goto :goto_12

    :cond_1d
    move v1, v4

    goto :goto_11

    :goto_12
    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move-object/from16 v7, v27

    move-object/from16 v8, v28

    :goto_13
    invoke-virtual/range {p8 .. p8}, LJ/p;->u()LJ/s0;

    move-result-object v10

    if-eqz v10, :cond_1e

    new-instance v11, LV1/T0;

    move-object v0, v11

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, LV1/T0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;I)V

    iput-object v11, v10, LJ/s0;->d:LD2/e;

    :cond_1e
    return-void
.end method

.method public static final m(FF)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final n(LC/S;LC/k;)LC/q;
    .locals 4

    invoke-virtual {p0}, LC/S;->c()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    new-instance v3, LC/q;

    iget-object p0, p0, LC/S;->d:Ljava/lang/Object;

    check-cast p0, LC/o;

    invoke-static {p0, v0, v1, p1}, LE1/b;->r(LC/o;ZZLC/k;)LC/p;

    move-result-object v1

    invoke-static {p0, v0, v2, p1}, LE1/b;->r(LC/o;ZZLC/k;)LC/p;

    move-result-object p0

    invoke-direct {v3, v1, p0, v0}, LC/q;-><init>(LC/p;LC/p;Z)V

    return-object v3
.end method

.method public static final o(Ly/b0;Lb0/d;Lb0/d;I)J
    .locals 2

    invoke-static {p0, p1, p3}, LE1/b;->Q(Ly/b0;Lb0/d;I)J

    move-result-wide v0

    invoke-static {v0, v1}, LD0/I;->b(J)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-wide p0, LD0/I;->b:J

    goto :goto_0

    :cond_0
    invoke-static {p0, p2, p3}, LE1/b;->Q(Ly/b0;Lb0/d;I)J

    move-result-wide p0

    invoke-static {p0, p1}, LD0/I;->b(J)Z

    move-result p2

    if-eqz p2, :cond_1

    sget-wide p0, LD0/I;->b:J

    goto :goto_0

    :cond_1
    const/16 p2, 0x20

    shr-long p2, v0, p2

    long-to-int p2, p2

    invoke-static {p2, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    const-wide v0, 0xffffffffL

    and-long/2addr p0, v0

    long-to-int p0, p0

    invoke-static {p0, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    invoke-static {p2, p0}, Lm0/d;->p(II)J

    move-result-wide p0

    :goto_0
    return-wide p0
.end method

.method public static final p(LD0/G;I)Z
    .locals 4

    invoke-virtual {p0, p1}, LD0/G;->e(I)I

    move-result v0

    invoke-virtual {p0, v0}, LD0/G;->h(I)I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq p1, v1, :cond_1

    invoke-virtual {p0, v0, v2}, LD0/G;->d(IZ)I

    move-result v0

    if-ne p1, v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p1}, LD0/G;->a(I)LO0/f;

    move-result-object v0

    sub-int/2addr p1, v3

    invoke-virtual {p0, p1}, LD0/G;->a(I)LO0/f;

    move-result-object p0

    if-eq v0, p0, :cond_2

    :goto_0
    move v2, v3

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {p0, p1}, LD0/G;->i(I)LO0/f;

    move-result-object v0

    invoke-virtual {p0, p1}, LD0/G;->a(I)LO0/f;

    move-result-object p0

    if-eq v0, p0, :cond_2

    goto :goto_0

    :cond_2
    :goto_2
    return v2
.end method

.method public static final q(LC/S;LC/o;LC/p;)LC/p;
    .locals 13

    iget-boolean v0, p0, LC/S;->b:Z

    iget v1, p1, LC/o;->c:I

    iget v2, p1, LC/o;->b:I

    if-eqz v0, :cond_0

    move v9, v2

    goto :goto_0

    :cond_0
    move v9, v1

    :goto_0
    sget-object v10, Lq2/g;->e:Lq2/g;

    new-instance v3, LC/u;

    invoke-direct {v3, p1, v9}, LC/u;-><init>(LC/o;I)V

    invoke-static {v10, v3}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    move-result-object v11

    if-eqz v0, :cond_1

    move v6, v1

    goto :goto_1

    :cond_1
    move v6, v2

    :goto_1
    new-instance v12, LC/t;

    move-object v3, v12

    move-object v4, p1

    move v5, v9

    move-object v7, p0

    move-object v8, v11

    invoke-direct/range {v3 .. v8}, LC/t;-><init>(LC/o;IILC/S;Lq2/f;)V

    invoke-static {v10, v12}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    move-result-object p0

    iget-wide v3, p2, LC/p;->c:J

    const-wide/16 v5, 0x1

    cmp-long v3, v5, v3

    if-eqz v3, :cond_2

    invoke-interface {p0}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object p0

    move-object p2, p0

    check-cast p2, LC/p;

    goto/16 :goto_7

    :cond_2
    iget v3, p1, LC/o;->d:I

    if-ne v9, v3, :cond_3

    goto :goto_7

    :cond_3
    iget-object v4, p1, LC/o;->e:Ljava/lang/Object;

    check-cast v4, LD0/G;

    invoke-virtual {v4, v3}, LD0/G;->e(I)I

    move-result v5

    invoke-interface {v11}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    if-eq v6, v5, :cond_4

    invoke-interface {p0}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object p0

    move-object p2, p0

    check-cast p2, LC/p;

    goto :goto_7

    :cond_4
    iget p2, p2, LC/p;->b:I

    invoke-virtual {v4, p2}, LD0/G;->k(I)J

    move-result-wide v4

    const/4 v6, -0x1

    if-ne v3, v6, :cond_5

    goto :goto_4

    :cond_5
    if-ne v9, v3, :cond_6

    goto :goto_6

    :cond_6
    if-ge v2, v1, :cond_7

    goto :goto_2

    :cond_7
    if-le v2, v1, :cond_8

    const/4 v1, 0x1

    goto :goto_3

    :cond_8
    :goto_2
    const/4 v1, 0x0

    :goto_3
    xor-int/2addr v0, v1

    if-eqz v0, :cond_9

    if-ge v9, v3, :cond_c

    goto :goto_4

    :cond_9
    if-le v9, v3, :cond_c

    :goto_4
    sget v0, LD0/I;->c:I

    const/16 v0, 0x20

    shr-long v0, v4, v0

    long-to-int v0, v0

    if-eq p2, v0, :cond_b

    const-wide v0, 0xffffffffL

    and-long/2addr v0, v4

    long-to-int v0, v0

    if-ne p2, v0, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {p1, v9}, LC/o;->a(I)LC/p;

    move-result-object p2

    goto :goto_7

    :cond_b
    :goto_5
    invoke-interface {p0}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object p0

    move-object p2, p0

    check-cast p2, LC/p;

    goto :goto_7

    :cond_c
    :goto_6
    invoke-virtual {p1, v9}, LC/o;->a(I)LC/p;

    move-result-object p2

    :goto_7
    return-object p2
.end method

.method public static final r(LC/o;ZZLC/k;)LC/p;
    .locals 2

    if-eqz p2, :cond_0

    iget v0, p0, LC/o;->b:I

    goto :goto_0

    :cond_0
    iget v0, p0, LC/o;->c:I

    :goto_0
    invoke-interface {p3, p0, v0}, LC/k;->a(LC/o;I)J

    move-result-wide v0

    xor-int/2addr p1, p2

    if-eqz p1, :cond_1

    sget p1, LD0/I;->c:I

    const/16 p1, 0x20

    shr-long p1, v0, p1

    :goto_1
    long-to-int p1, p1

    goto :goto_2

    :cond_1
    sget p1, LD0/I;->c:I

    const-wide p1, 0xffffffffL

    and-long/2addr p1, v0

    goto :goto_1

    :goto_2
    invoke-virtual {p0, p1}, LC/o;->a(I)LC/p;

    move-result-object p0

    return-object p0
.end method

.method public static s(Ljava/lang/StringBuilder;Ljava/lang/Object;LD2/c;)V
    .locals 0

    if-eqz p2, :cond_0

    invoke-interface {p2, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/CharSequence;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    goto :goto_1

    :cond_0
    if-nez p1, :cond_1

    const/4 p2, 0x1

    goto :goto_0

    :cond_1
    instance-of p2, p1, Ljava/lang/CharSequence;

    :goto_0
    if-eqz p2, :cond_2

    check-cast p1, Ljava/lang/CharSequence;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    goto :goto_1

    :cond_2
    instance-of p2, p1, Ljava/lang/Character;

    if-eqz p2, :cond_3

    check-cast p1, Ljava/lang/Character;

    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    move-result p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    goto :goto_1

    :cond_3
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    :goto_1
    return-void
.end method

.method public static final t(Ljava/lang/String;)J
    .locals 3

    :try_start_0
    invoke-static {p0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p0

    invoke-static {p0}, Lc0/p;->c(I)J

    move-result-wide v0

    new-instance p0, Lc0/u;

    invoke-direct {p0, v0, v1}, Lc0/u;-><init>(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p0

    :goto_0
    sget-wide v0, Lc0/u;->c:J

    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    instance-of v0, p0, Lq2/k;

    if-eqz v0, :cond_0

    move-object p0, v2

    :cond_0
    check-cast p0, Lc0/u;

    iget-wide v0, p0, Lc0/u;->a:J

    return-wide v0
.end method

.method public static varargs u([I)Ljava/util/List;
    .locals 3

    array-length v0, p0

    if-nez v0, :cond_0

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance v0, Lc2/b;

    array-length v1, p0

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1, p0}, Lc2/b;-><init>(II[I)V

    return-object v0
.end method

.method public static final v(LC/p;LC/o;I)LC/p;
    .locals 2

    iget-object p1, p1, LC/o;->e:Ljava/lang/Object;

    check-cast p1, LD0/G;

    invoke-virtual {p1, p2}, LD0/G;->a(I)LO0/f;

    move-result-object p1

    iget-wide v0, p0, LC/p;->c:J

    new-instance p0, LC/p;

    invoke-direct {p0, p1, p2, v0, v1}, LC/p;-><init>(LO0/f;IJ)V

    return-object p0
.end method

.method public static w(II)I
    .locals 5

    int-to-long v0, p0

    int-to-long v2, p1

    add-long/2addr v0, v2

    long-to-int v2, v0

    int-to-long v3, v2

    cmp-long v0, v0, v3

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return v2

    :cond_1
    new-instance v0, Ljava/lang/ArithmeticException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "overflow: checkedAdd("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ", "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static x(J)I
    .locals 3

    long-to-int v0, p0

    int-to-long v1, v0

    cmp-long v1, v1, p0

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "Out of range: %s"

    invoke-static {v1, v2, p0, p1}, Landroid/support/v4/media/session/b;->w(ZLjava/lang/String;J)V

    return v0
.end method

.method public static y(FF)F
    .locals 1

    cmpg-float v0, p0, p1

    if-gez v0, :cond_0

    move p0, p1

    :cond_0
    return p0
.end method

.method public static z(FF)F
    .locals 1

    cmpl-float v0, p0, p1

    if-lez v0, :cond_0

    move p0, p1

    :cond_0
    return p0
.end method
