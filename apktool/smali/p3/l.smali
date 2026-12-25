.class public abstract Lp3/l;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Lc0/g; = null

.field public static b:Lc0/c; = null

.field public static c:Le0/b; = null

.field public static d:J = 0x0L

.field public static e:Ljava/lang/reflect/Method; = null

.field public static f:Li0/f; = null

.field public static g:Li0/f; = null

.field public static h:Li0/f; = null

.field public static i:Li0/f; = null

.field public static j:Li0/f; = null

.field public static k:Li0/f; = null

.field public static l:Li0/f; = null

.field public static m:Li0/f; = null

.field public static n:Li0/f; = null

.field public static final o:I = 0x10301


# direct methods
.method public static final A(IJ)I
    .locals 1

    invoke-static {p1, p2}, LP0/a;->j(J)I

    move-result v0

    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result p1

    invoke-static {p0, v0, p1}, LE1/b;->C(III)I

    move-result p0

    return p0
.end method

.method public static final B(IIII)J
    .locals 8

    const v0, 0x7fffffff

    if-ne p3, v0, :cond_0

    move v1, p2

    goto :goto_0

    :cond_0
    move v1, p3

    :goto_0
    invoke-static {v1}, Lp3/l;->r(I)I

    move-result v2

    if-ne p1, v0, :cond_1

    move v0, p0

    goto :goto_1

    :cond_1
    move v0, p1

    :goto_1
    invoke-static {v0}, Lp3/l;->r(I)I

    move-result v3

    add-int/2addr v2, v3

    const/16 v4, 0x1f

    if-gt v2, v4, :cond_6

    const/4 v0, 0x1

    add-int/2addr p1, v0

    shr-int/lit8 v1, p1, 0x1f

    not-int v1, v1

    and-int/2addr p1, v1

    add-int/2addr p3, v0

    shr-int/lit8 v1, p3, 0x1f

    not-int v1, v1

    and-int/2addr p3, v1

    const/16 v1, 0xd

    const/4 v2, 0x3

    const/4 v4, 0x0

    const/4 v5, 0x2

    if-eq v3, v1, :cond_5

    const/16 v1, 0x12

    if-eq v3, v1, :cond_4

    const/16 v1, 0xf

    if-eq v3, v1, :cond_3

    const/16 v1, 0x10

    if-eq v3, v1, :cond_2

    goto :goto_2

    :cond_2
    move v4, v5

    goto :goto_2

    :cond_3
    move v4, v0

    goto :goto_2

    :cond_4
    move v4, v2

    :cond_5
    :goto_2
    and-int/lit8 v1, v4, 0x1

    shl-int/2addr v1, v0

    and-int/lit8 v3, v4, 0x2

    shr-int/lit8 v0, v3, 0x1

    mul-int/2addr v0, v2

    add-int/2addr v0, v1

    add-int/lit8 v1, v0, 0xf

    add-int/lit8 v0, v0, 0x2e

    int-to-long v2, v4

    int-to-long v6, p0

    shl-long v4, v6, v5

    or-long/2addr v2, v4

    int-to-long p0, p1

    const/16 v4, 0x21

    shl-long/2addr p0, v4

    or-long/2addr p0, v2

    int-to-long v2, p2

    shl-long v1, v2, v1

    or-long/2addr p0, v1

    int-to-long p2, p3

    shl-long/2addr p2, v0

    or-long/2addr p0, p2

    return-wide p0

    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Can\'t represent a width of "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " and height of "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " in Constraints"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final C(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable()."

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final D()Li0/f;
    .locals 16

    sget-object v0, Lp3/l;->f:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Add"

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

    const/high16 v3, 0x41900000    # 18.0f

    const/high16 v4, 0x41500000    # 13.0f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const/high16 v3, -0x3f600000    # -5.0f

    invoke-virtual {v2, v3}, LE2/z;->j(F)V

    const/high16 v11, 0x40a00000    # 5.0f

    invoke-virtual {v2, v11}, LE2/z;->r(F)V

    const v7, -0x4119999a    # -0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const v6, 0x3f0ccccd    # 0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v12, -0x40800000    # -1.0f

    const v13, -0x4119999a    # -0.45f

    invoke-virtual {v2, v12, v13, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v3}, LE2/z;->r(F)V

    const/high16 v3, 0x40c00000    # 6.0f

    invoke-virtual {v2, v3}, LE2/z;->i(F)V

    const/high16 v7, -0x40800000    # -1.0f

    const v8, -0x4119999a    # -0.45f

    const v5, -0x40f33333    # -0.55f

    const/4 v6, 0x0

    const/high16 v10, -0x40800000    # -1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v14, 0x3ee66666    # 0.45f

    const/high16 v15, 0x3f800000    # 1.0f

    invoke-virtual {v2, v14, v12, v15, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v11}, LE2/z;->j(F)V

    invoke-virtual {v2, v3}, LE2/z;->q(F)V

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, -0x40800000    # -1.0f

    const/4 v5, 0x0

    const v6, -0x40f33333    # -0.55f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v15, v14, v15, v15}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v11}, LE2/z;->r(F)V

    invoke-virtual {v2, v11}, LE2/z;->j(F)V

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, 0x3ee66666    # 0.45f

    const v5, 0x3f0ccccd    # 0.55f

    const/4 v6, 0x0

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v13, v15, v12, v15}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/l;->f:Li0/f;

    return-object v0
.end method

.method public static final E()Li0/f;
    .locals 12

    sget-object v0, Lp3/l;->h:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Favorite"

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

    const v2, 0x4155999a    # 13.35f

    const v3, 0x41a10a3d    # 20.13f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v2

    const v7, -0x4008f5c3    # -1.93f

    const v8, 0x3f30a3d7    # 0.69f

    const v5, -0x40bd70a4    # -0.76f

    const v6, 0x3f30a3d7    # 0.69f

    const v9, -0x3fd3d70a    # -2.69f

    const v10, -0x43dc28f6    # -0.01f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, -0x421eb852    # -0.11f

    const v11, -0x42333333    # -0.1f

    invoke-virtual {v2, v3, v11}, LE2/z;->l(FF)V

    const v7, 0x3fef5c29    # 1.87f

    const v8, 0x41428f5c    # 12.16f

    const v5, 0x40a9999a    # 5.3f

    const v6, 0x417451ec    # 15.27f

    const/high16 v9, 0x40000000    # 2.0f

    const v10, 0x41047ae1    # 8.28f

    invoke-virtual/range {v4 .. v10}, LE2/z;->g(FFFFFF)V

    const v7, 0x3f6e147b    # 0.93f

    const v8, -0x3faae148    # -3.33f

    const v5, 0x3d75c28f    # 0.06f

    const v6, -0x40266666    # -1.7f

    const v9, 0x4015c28f    # 2.34f

    const v10, -0x3f76b852    # -4.29f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x40bccccd    # 5.9f

    const v8, -0x408a3d71    # -0.96f

    const v5, 0x4028f5c3    # 2.64f

    const v6, -0x4019999a    # -1.8f

    const v9, 0x40f51eb8    # 7.66f

    const v10, 0x3f8ccccd    # 1.1f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x40a0a3d7    # 5.02f

    const v8, -0x3fc5c28f    # -2.91f

    const v5, 0x3fe147ae    # 1.76f

    const v6, -0x3ffc28f6    # -2.06f

    const v10, -0x40733333    # -1.1f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x4011eb85    # 2.28f

    const v8, 0x4025c28f    # 2.59f

    const v5, 0x3fb47ae1    # 1.41f

    const v6, 0x3f75c28f    # 0.96f

    const v9, 0x4015c28f    # 2.34f

    const v10, 0x408947ae    # 4.29f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x3faccccd    # -3.3f

    const v8, 0x40dfae14    # 6.99f

    const v5, 0x3e0f5c29    # 0.14f

    const v6, 0x407851ec    # 3.88f

    const v9, -0x3ef73333    # -8.55f

    const v10, 0x413c28f6    # 11.76f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, 0x3db851ec    # 0.09f

    invoke-virtual {v2, v11, v3}, LE2/z;->l(FF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/l;->h:Li0/f;

    return-object v0
.end method

.method public static final F()Li0/f;
    .locals 12

    sget-object v0, Lp3/l;->i:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.KeyboardArrowDown"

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

    const v3, 0x4101eb85    # 8.12f

    const v4, 0x4114a3d7    # 9.29f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const/high16 v3, 0x41400000    # 12.0f

    const v4, 0x4152b852    # 13.17f

    invoke-virtual {v2, v3, v4}, LE2/z;->k(FF)V

    const v3, 0x407851ec    # 3.88f

    const v4, -0x3f87ae14    # -3.88f

    invoke-virtual {v2, v3, v4}, LE2/z;->l(FF)V

    const v7, 0x3f828f5c    # 1.02f

    const v8, -0x413851ec    # -0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v6, -0x413851ec    # -0.39f

    const v9, 0x3fb47ae1    # 1.41f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3ec7ae14    # 0.39f

    const v8, 0x3f828f5c    # 1.02f

    const v6, 0x3ec7ae14    # 0.39f

    const/4 v9, 0x0

    const v10, 0x3fb47ae1    # 1.41f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, -0x3f6d1eb8    # -4.59f

    const v4, 0x4092e148    # 4.59f

    invoke-virtual {v2, v3, v4}, LE2/z;->l(FF)V

    const v7, -0x407d70a4    # -1.02f

    const v8, 0x3ec7ae14    # 0.39f

    const v5, -0x413851ec    # -0.39f

    const v9, -0x404b851f    # -1.41f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, 0x40d66666    # 6.7f

    const v4, 0x412b3333    # 10.7f

    invoke-virtual {v2, v3, v4}, LE2/z;->k(FF)V

    const v7, -0x413851ec    # -0.39f

    const v8, -0x407d70a4    # -1.02f

    const v6, -0x413851ec    # -0.39f

    const/4 v9, 0x0

    const v10, -0x404b851f    # -1.41f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3f83d70a    # 1.03f

    const v8, -0x413851ec    # -0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v6, -0x413d70a4    # -0.38f

    const v9, 0x3fb5c28f    # 1.42f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/l;->i:Li0/f;

    return-object v0
.end method

.method public static final G()Li0/f;
    .locals 18

    const v0, -0x4119999a    # -0.45f

    const/high16 v1, -0x40800000    # -1.0f

    const/high16 v2, 0x3f800000    # 1.0f

    const/high16 v3, 0x40c00000    # 6.0f

    const/high16 v4, 0x41300000    # 11.0f

    const/high16 v5, 0x40a00000    # 5.0f

    sget-object v6, Lp3/l;->j:Li0/f;

    if-eqz v6, :cond_0

    return-object v6

    :cond_0
    new-instance v6, Li0/e;

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-string v8, "Rounded.MicNone"

    const/high16 v9, 0x41c00000    # 24.0f

    const/high16 v10, 0x41c00000    # 24.0f

    const/high16 v11, 0x41c00000    # 24.0f

    const/high16 v12, 0x41c00000    # 24.0f

    const-wide/16 v13, 0x0

    const/16 v17, 0x60

    move-object v7, v6

    invoke-direct/range {v7 .. v17}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v7, Li0/G;->a:I

    new-instance v7, Lc0/S;

    sget-wide v8, Lc0/u;->b:J

    invoke-direct {v7, v8, v9}, Lc0/S;-><init>(J)V

    const/high16 v8, 0x41400000    # 12.0f

    const/high16 v9, 0x41600000    # 14.0f

    invoke-static {v8, v9}, LB/j;->d(FF)LE2/z;

    move-result-object v8

    const/high16 v13, 0x40400000    # 3.0f

    const v14, -0x40547ae1    # -1.34f

    const/high16 v15, 0x40400000    # 3.0f

    const/high16 v16, -0x3fc00000    # -3.0f

    const v11, 0x3fd47ae1    # 1.66f

    const/4 v12, 0x0

    move-object v10, v8

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const/high16 v9, 0x41700000    # 15.0f

    invoke-virtual {v8, v9, v5}, LE2/z;->k(FF)V

    const v13, -0x40547ae1    # -1.34f

    const/high16 v14, -0x3fc00000    # -3.0f

    const/high16 v15, -0x3fc00000    # -3.0f

    const/4 v11, 0x0

    const v12, -0x402b851f    # -1.66f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v9, 0x4055c28f    # 3.34f

    const/high16 v10, 0x41100000    # 9.0f

    invoke-virtual {v8, v10, v9, v10, v5}, LE2/z;->n(FFFF)V

    invoke-virtual {v8, v3}, LE2/z;->r(F)V

    const v13, 0x3fab851f    # 1.34f

    const/high16 v14, 0x40400000    # 3.0f

    const/high16 v15, 0x40400000    # 3.0f

    const/high16 v16, 0x40400000    # 3.0f

    const v12, 0x3fd47ae1    # 1.66f

    move-object v10, v8

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8}, LE2/z;->f()V

    invoke-virtual {v8, v4, v5}, LE2/z;->m(FF)V

    const v13, 0x3ee66666    # 0.45f

    const/high16 v14, -0x40800000    # -1.0f

    const/high16 v15, 0x3f800000    # 1.0f

    const/high16 v16, -0x40800000    # -1.0f

    const v12, -0x40f33333    # -0.55f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v9, 0x3ee66666    # 0.45f

    invoke-virtual {v8, v2, v9, v2, v2}, LE2/z;->o(FFFF)V

    invoke-virtual {v8, v3}, LE2/z;->r(F)V

    const v13, -0x4119999a    # -0.45f

    const/high16 v14, 0x3f800000    # 1.0f

    const/high16 v15, -0x40800000    # -1.0f

    const/high16 v16, 0x3f800000    # 1.0f

    const v12, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8, v1, v0, v1, v1}, LE2/z;->o(FFFF)V

    invoke-virtual {v8, v4, v5}, LE2/z;->k(FF)V

    invoke-virtual {v8}, LE2/z;->f()V

    const v3, 0x418f47ae    # 17.91f

    invoke-virtual {v8, v3, v4}, LE2/z;->m(FF)V

    const v13, -0x4099999a    # -0.9f

    const v14, 0x3eb851ec    # 0.36f

    const v15, -0x40851eb8    # -0.98f

    const v16, 0x3f59999a    # 0.85f

    const v11, -0x41051eb8    # -0.49f

    const/4 v12, 0x0

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v13, 0x4167851f    # 14.47f

    const/high16 v14, 0x41800000    # 16.0f

    const/high16 v15, 0x41400000    # 12.0f

    const/high16 v16, 0x41800000    # 16.0f

    const v11, 0x418428f6    # 16.52f

    const v12, 0x41633333    # 14.2f

    invoke-virtual/range {v10 .. v16}, LE2/z;->g(FFFFFF)V

    const v3, -0x3f6f5c29    # -4.52f

    const v5, -0x4019999a    # -1.8f

    const v9, -0x3f623d71    # -4.93f

    const v10, -0x3f7b3333    # -4.15f

    invoke-virtual {v8, v3, v5, v9, v10}, LE2/z;->o(FFFF)V

    const v13, -0x41051eb8    # -0.49f

    const v14, -0x40a66666    # -0.85f

    const v15, -0x40851eb8    # -0.98f

    const v16, -0x40a66666    # -0.85f

    const v11, -0x425c28f6    # -0.08f

    const v12, -0x41051eb8    # -0.49f

    move-object v10, v8

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v13, -0x40747ae1    # -1.09f

    const v14, 0x3f0a3d71    # 0.54f

    const/high16 v15, -0x40800000    # -1.0f

    const v16, 0x3f91eb85    # 1.14f

    const v11, -0x40e3d70a    # -0.61f

    const/4 v12, 0x0

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v13, 0x4038f5c3    # 2.89f

    const v14, 0x40ab3333    # 5.35f

    const v15, 0x40bd1eb8    # 5.91f

    const v16, 0x40b8f5c3    # 5.78f

    const v11, 0x3efae148    # 0.49f

    const/high16 v12, 0x40400000    # 3.0f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x41a00000    # 20.0f

    invoke-virtual {v8, v4, v3}, LE2/z;->k(FF)V

    const v13, 0x3ee66666    # 0.45f

    const/high16 v14, 0x3f800000    # 1.0f

    const/high16 v15, 0x3f800000    # 1.0f

    const/high16 v16, 0x3f800000    # 1.0f

    const/4 v11, 0x0

    const v12, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8, v2, v0, v2, v1}, LE2/z;->o(FFFF)V

    const v0, -0x3ffae148    # -2.08f

    invoke-virtual {v8, v0}, LE2/z;->r(F)V

    const v13, 0x40ad70a4    # 5.42f

    const v14, -0x3fce147b    # -2.78f

    const v15, 0x40bd1eb8    # 5.91f

    const v16, -0x3f470a3d    # -5.78f

    const v11, 0x404147ae    # 3.02f

    const v12, -0x4123d70a    # -0.43f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v13, -0x413851ec    # -0.39f

    const v14, -0x406e147b    # -1.14f

    const/high16 v15, -0x40800000    # -1.0f

    const v16, -0x406e147b    # -1.14f

    const v11, 0x3dcccccd    # 0.1f

    const v12, -0x40e66666    # -0.6f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8}, LE2/z;->f()V

    iget-object v0, v8, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v6, v0, v7}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v6}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/l;->j:Li0/f;

    return-object v0
.end method

.method public static H(Ljava/lang/Object;)I
    .locals 6

    const-string v0, "Unable to get icon resource"

    const-string v1, "IconCompat"

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_0

    invoke-static {p0}, LV0/a;->e(Ljava/lang/Object;)I

    move-result p0

    return p0

    :cond_0
    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "getResId"

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, p0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    goto :goto_1

    :catch_2
    move-exception p0

    goto :goto_2

    :goto_0
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return v2

    :goto_1
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return v2

    :goto_2
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return v2
.end method

.method public static I(Ljava/lang/Object;)Ljava/lang/String;
    .locals 5

    const-string v0, "Unable to get icon package"

    const-string v1, "IconCompat"

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_0

    invoke-static {p0}, LV0/a;->f(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "getResPackage"

    invoke-virtual {v3, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    goto :goto_1

    :catch_2
    move-exception p0

    goto :goto_2

    :goto_0
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v2

    :goto_1
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v2

    :goto_2
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v2
.end method

.method public static J(D)J
    .locals 3

    invoke-static {p0, p1}, Lp3/l;->S(D)Z

    move-result v0

    const-string v1, "not a normal value"

    invoke-static {v1, v0}, Landroid/support/v4/media/session/b;->v(Ljava/lang/String;Z)V

    invoke-static {p0, p1}, Ljava/lang/Math;->getExponent(D)I

    move-result v0

    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    move-result-wide p0

    const-wide v1, 0xfffffffffffffL

    and-long/2addr p0, v1

    const/16 v1, -0x3ff

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    shl-long/2addr p0, v0

    goto :goto_0

    :cond_0
    const-wide/high16 v0, 0x10000000000000L

    or-long/2addr p0, v0

    :goto_0
    return-wide p0
.end method

.method public static final K()Li0/f;
    .locals 13

    sget-object v0, Lp3/l;->m:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.SkipNext"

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

    const v3, 0x40f28f5c    # 7.58f

    const v4, 0x41871eb8    # 16.89f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const v4, 0x40b8a3d7    # 5.77f

    const v5, -0x3f7dc28f    # -4.07f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v7, 0x3f0f5c29    # 0.56f

    const v8, -0x406147ae    # -1.24f

    const v5, 0x3f0f5c29    # 0.56f

    const v6, -0x41333333    # -0.4f

    const/4 v9, 0x0

    const v10, -0x402f5c29    # -1.63f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x40e3851f    # 7.11f

    invoke-virtual {v2, v3, v4}, LE2/z;->k(FF)V

    const/high16 v7, 0x40c00000    # 6.0f

    const v8, 0x40e3d70a    # 7.12f

    const v5, 0x40dd1eb8    # 6.91f

    const v6, 0x40d4cccd    # 6.65f

    const/high16 v9, 0x40c00000    # 6.0f

    const v10, 0x40fdc28f    # 7.93f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->g(FFFFFF)V

    const v3, 0x41023d71    # 8.14f

    invoke-virtual {v2, v3}, LE2/z;->r(F)V

    const v7, 0x3f68f5c3    # 0.91f

    const v8, 0x3fa3d70a    # 1.28f

    const/4 v5, 0x0

    const v6, 0x3f4f5c29    # 0.81f

    const v9, 0x3fca3d71    # 1.58f

    const v10, 0x3f51eb85    # 0.82f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const/high16 v3, 0x41800000    # 16.0f

    const/high16 v11, 0x40e00000    # 7.0f

    invoke-virtual {v2, v3, v11}, LE2/z;->m(FF)V

    const/high16 v3, 0x41200000    # 10.0f

    invoke-virtual {v2, v3}, LE2/z;->r(F)V

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    const v6, 0x3f0ccccd    # 0.55f

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x3f800000    # 1.0f

    const v4, -0x4119999a    # -0.45f

    const/high16 v12, -0x40800000    # -1.0f

    invoke-virtual {v2, v3, v4, v3, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v11}, LE2/z;->q(F)V

    const v7, -0x4119999a    # -0.45f

    const/high16 v8, -0x40800000    # -1.0f

    const v6, -0x40f33333    # -0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, -0x40800000    # -1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x3ee66666    # 0.45f

    invoke-virtual {v2, v12, v4, v12, v3}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/l;->m:Li0/f;

    return-object v0
.end method

.method public static final L(D)J
    .locals 2

    const-wide v0, 0x100000000L

    double-to-float p0, p0

    invoke-static {p0, v0, v1}, Lp3/l;->W(FJ)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final M(I)J
    .locals 2

    const-wide v0, 0x100000000L

    int-to-float p0, p0

    invoke-static {p0, v0, v1}, Lp3/l;->W(FJ)J

    move-result-wide v0

    return-wide v0
.end method

.method public static N(Ljava/lang/Object;)I
    .locals 6

    const-string v0, "Unable to get icon type "

    const-string v1, "IconCompat"

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_0

    invoke-static {p0}, LV0/a;->k(Ljava/lang/Object;)I

    move-result p0

    return p0

    :cond_0
    const/4 v2, -0x1

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "getType"

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, p0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result p0
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    move-exception v3

    goto :goto_0

    :catch_1
    move-exception v3

    goto :goto_1

    :catch_2
    move-exception v3

    goto :goto_2

    :goto_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return v2

    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return v2

    :goto_2
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v1, p0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return v2
.end method

.method public static O(Ljava/lang/Object;)Landroid/net/Uri;
    .locals 5

    const-string v0, "Unable to get icon uri"

    const-string v1, "IconCompat"

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_0

    invoke-static {p0}, LV0/a;->l(Ljava/lang/Object;)Landroid/net/Uri;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    const-string v4, "getUri"

    invoke-virtual {v3, v4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    invoke-virtual {v3, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/Uri;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    goto :goto_1

    :catch_2
    move-exception p0

    goto :goto_2

    :goto_0
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v2

    :goto_1
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v2

    :goto_2
    invoke-static {v1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v2
.end method

.method public static final P()Li0/f;
    .locals 16

    const/high16 v0, 0x40800000    # 4.0f

    const/high16 v1, 0x41100000    # 9.0f

    const v2, 0x406851ec    # 3.63f

    const/high16 v3, 0x41400000    # 12.0f

    sget-object v4, Lp3/l;->n:Li0/f;

    if-eqz v4, :cond_0

    return-object v4

    :cond_0
    new-instance v4, Li0/e;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-string v6, "Rounded.VolumeOff"

    const/high16 v7, 0x41c00000    # 24.0f

    const/high16 v8, 0x41c00000    # 24.0f

    const/high16 v9, 0x41c00000    # 24.0f

    const/high16 v10, 0x41c00000    # 24.0f

    const-wide/16 v11, 0x0

    const/16 v15, 0x60

    move-object v5, v4

    invoke-direct/range {v5 .. v15}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v5, Li0/G;->a:I

    new-instance v5, Lc0/S;

    sget-wide v6, Lc0/u;->b:J

    invoke-direct {v5, v6, v7}, Lc0/S;-><init>(J)V

    invoke-static {v2, v2}, LB/j;->d(FF)LE2/z;

    move-result-object v6

    const v11, -0x413851ec    # -0.39f

    const v12, 0x3f828f5c    # 1.02f

    const/4 v13, 0x0

    const v14, 0x3fb47ae1    # 1.41f

    const v9, -0x413851ec    # -0.39f

    const v10, 0x3ec7ae14    # 0.39f

    move-object v8, v6

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v7, 0x40e947ae    # 7.29f

    const v8, 0x410b3333    # 8.7f

    invoke-virtual {v6, v7, v8}, LE2/z;->k(FF)V

    const/high16 v7, 0x40e00000    # 7.0f

    invoke-virtual {v6, v7, v1}, LE2/z;->k(FF)V

    invoke-virtual {v6, v0, v1}, LE2/z;->k(FF)V

    const/high16 v11, -0x40800000    # -1.0f

    const v12, 0x3ee66666    # 0.45f

    const/high16 v13, -0x40800000    # -1.0f

    const/high16 v14, 0x3f800000    # 1.0f

    const v9, -0x40f33333    # -0.55f

    const/4 v10, 0x0

    move-object v8, v6

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v6, v0}, LE2/z;->r(F)V

    const v11, 0x3ee66666    # 0.45f

    const/high16 v12, 0x3f800000    # 1.0f

    const/high16 v13, 0x3f800000    # 1.0f

    const/4 v9, 0x0

    const v10, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const/high16 v0, 0x40400000    # 3.0f

    invoke-virtual {v6, v0}, LE2/z;->j(F)V

    const v0, 0x40528f5c    # 3.29f

    invoke-virtual {v6, v0, v0}, LE2/z;->l(FF)V

    const v11, 0x3fdae148    # 1.71f

    const v12, 0x3e3851ec    # 0.18f

    const v13, 0x3fdae148    # 1.71f

    const v14, -0x40ca3d71    # -0.71f

    const v9, 0x3f2147ae    # 0.63f

    const v10, 0x3f2147ae    # 0.63f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v0, -0x3f7a8f5c    # -4.17f

    invoke-virtual {v6, v0}, LE2/z;->r(F)V

    const v0, 0x4085c28f    # 4.18f

    invoke-virtual {v6, v0, v0}, LE2/z;->l(FF)V

    const v11, -0x407d70a4    # -1.02f

    const v12, 0x3f2e147b    # 0.68f

    const v13, -0x40333333    # -1.6f

    const v14, 0x3f68f5c3    # 0.91f

    const v9, -0x41051eb8    # -0.49f

    const v10, 0x3ebd70a4    # 0.37f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, -0x40eb851f    # -0.58f

    const v12, 0x3f07ae14    # 0.53f

    const v13, -0x40eb851f    # -0.58f

    const v14, 0x3f6b851f    # 0.92f

    const v9, -0x4147ae14    # -0.36f

    const v10, 0x3e19999a    # 0.15f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x3f3ae148    # 0.73f

    const v12, 0x3f970a3d    # 1.18f

    const v13, 0x3fb1eb85    # 1.39f

    const v14, 0x3f68f5c3    # 0.91f

    const/4 v9, 0x0

    const v10, 0x3f3851ec    # 0.72f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x3fc66666    # 1.55f

    const v12, -0x40bae148    # -0.77f

    const v13, 0x400e147b    # 2.22f

    const v14, -0x405851ec    # -1.31f

    const v9, 0x3f4ccccd    # 0.8f

    const v10, -0x41570a3d    # -0.33f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v0, 0x3fab851f    # 1.34f

    invoke-virtual {v6, v0, v0}, LE2/z;->l(FF)V

    const v11, 0x3f828f5c    # 1.02f

    const v12, 0x3ec7ae14    # 0.39f

    const v13, 0x3fb47ae1    # 1.41f

    const/4 v14, 0x0

    const v9, 0x3ec7ae14    # 0.39f

    const v10, 0x3ec7ae14    # 0.39f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, 0x3ec7ae14    # 0.39f

    const v12, -0x407d70a4    # -1.02f

    const/4 v13, 0x0

    const v14, -0x404b851f    # -1.41f

    const v10, -0x413851ec    # -0.39f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v0, 0x40a1999a    # 5.05f

    invoke-virtual {v6, v0, v2}, LE2/z;->k(FF)V

    const v11, -0x407d70a4    # -1.02f

    const v12, -0x413851ec    # -0.39f

    const v13, -0x404a3d71    # -1.42f

    const/4 v14, 0x0

    const v9, -0x413851ec    # -0.39f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v6}, LE2/z;->f()V

    const/high16 v0, 0x41980000    # 19.0f

    invoke-virtual {v6, v0, v3}, LE2/z;->m(FF)V

    const v11, -0x41e66666    # -0.15f

    const v12, 0x3fce147b    # 1.61f

    const v13, -0x412e147b    # -0.41f

    const v14, 0x4015c28f    # 2.34f

    const/4 v9, 0x0

    const v10, 0x3f51eb85    # 0.82f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v0, 0x3fc3d70a    # 1.53f

    invoke-virtual {v6, v0, v0}, LE2/z;->l(FF)V

    const v11, 0x3f6147ae    # 0.88f

    const v12, -0x3fe147ae    # -2.48f

    const v13, 0x3f6147ae    # 0.88f

    const v14, -0x3f8851ec    # -3.87f

    const v9, 0x3f0f5c29    # 0.56f

    const v10, -0x406a3d71    # -1.17f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, -0x3fe66666    # -2.4f

    const v12, -0x3f1c7ae1    # -7.11f

    const v13, -0x3f470a3d    # -5.78f

    const v14, -0x3ef9999a    # -8.4f

    const/4 v9, 0x0

    const v10, -0x3f8ae148    # -3.83f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v11, -0x4063d70a    # -1.22f

    const v12, 0x3e6b851f    # 0.23f

    const v13, -0x4063d70a    # -1.22f

    const v14, 0x3f5c28f6    # 0.86f

    const v9, -0x40e8f5c3    # -0.59f

    const v10, -0x41947ae1    # -0.23f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v0, 0x3e428f5c    # 0.19f

    invoke-virtual {v6, v0}, LE2/z;->r(F)V

    const/high16 v11, 0x3e800000    # 0.25f

    const v12, 0x3f35c28f    # 0.71f

    const v13, 0x3f1c28f6    # 0.61f

    const v14, 0x3f59999a    # 0.85f

    const/4 v9, 0x0

    const v10, 0x3ec28f5c    # 0.38f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const/high16 v11, 0x41980000    # 19.0f

    const v12, 0x4110f5c3    # 9.06f

    const/high16 v13, 0x41980000    # 19.0f

    const/high16 v14, 0x41400000    # 12.0f

    const v9, 0x418970a4    # 17.18f

    const v10, 0x40d147ae    # 6.54f

    invoke-virtual/range {v8 .. v14}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v6}, LE2/z;->f()V

    const v0, 0x4124a3d7    # 10.29f

    const v1, 0x40b6b852    # 5.71f

    invoke-virtual {v6, v0, v1}, LE2/z;->m(FF)V

    const v0, -0x41d1eb85    # -0.17f

    const v1, 0x3e2e147b    # 0.17f

    invoke-virtual {v6, v0, v1}, LE2/z;->l(FF)V

    const v0, 0x40f851ec    # 7.76f

    invoke-virtual {v6, v3, v0}, LE2/z;->k(FF)V

    const v0, 0x40cd1eb8    # 6.41f

    invoke-virtual {v6, v3, v0}, LE2/z;->k(FF)V

    const v11, -0x4075c28f    # -1.08f

    const v12, -0x4055c28f    # -1.33f

    const v13, -0x40251eb8    # -1.71f

    const v14, -0x40cccccd    # -0.7f

    const/4 v9, 0x0

    const v10, -0x409c28f6    # -0.89f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v6}, LE2/z;->f()V

    const/high16 v0, 0x41840000    # 16.5f

    invoke-virtual {v6, v0, v3}, LE2/z;->m(FF)V

    const v11, -0x407d70a4    # -1.02f

    const v12, -0x3fad70a4    # -3.29f

    const/high16 v13, -0x3fe00000    # -2.5f

    const v14, -0x3f7f0a3d    # -4.03f

    const v10, -0x401d70a4    # -1.77f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    const v0, 0x3fe51eb8    # 1.79f

    invoke-virtual {v6, v0}, LE2/z;->r(F)V

    const v0, 0x401eb852    # 2.48f

    invoke-virtual {v6, v0, v0}, LE2/z;->l(FF)V

    const v11, 0x3ca3d70a    # 0.02f

    const v12, -0x41dc28f6    # -0.16f

    const v13, 0x3ca3d70a    # 0.02f

    const v14, -0x418a3d71    # -0.24f

    const v9, 0x3c23d70a    # 0.01f

    const v10, -0x425c28f6    # -0.08f

    invoke-virtual/range {v8 .. v14}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v6}, LE2/z;->f()V

    iget-object v0, v6, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v4, v0, v5}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v4}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/l;->n:Li0/f;

    return-object v0
.end method

.method public static final Q(LD0/g;)Z
    .locals 6

    iget-object v0, p0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    iget-object p0, p0, LD0/g;->d:Ljava/util/List;

    if-eqz p0, :cond_1

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v2

    move v3, v1

    :goto_0
    if-ge v3, v2, :cond_1

    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD0/e;

    iget-object v5, v4, LD0/e;->a:Ljava/lang/Object;

    instance-of v5, v5, LD0/l;

    if-eqz v5, :cond_0

    iget v5, v4, LD0/e;->b:I

    iget v4, v4, LD0/e;->c:I

    invoke-static {v1, v0, v5, v4}, LD0/h;->c(IIII)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v1, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return v1
.end method

.method public static R()Z
    .locals 5

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    invoke-static {}, LC1/a;->a()Z

    move-result v0

    return v0

    :cond_0
    const-class v0, Landroid/os/Trace;

    :try_start_0
    sget-object v1, Lp3/l;->e:Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    const-string v1, "TRACE_TAG_APP"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->getLong(Ljava/lang/Object;)J

    move-result-wide v3

    sput-wide v3, Lp3/l;->d:J

    const-string v1, "isTagEnabled"

    sget-object v3, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    filled-new-array {v3}, [Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    sput-object v0, Lp3/l;->e:Ljava/lang/reflect/Method;

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v0, Lp3/l;->e:Ljava/lang/reflect/Method;

    sget-wide v3, Lp3/l;->d:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    instance-of v1, v0, Ljava/lang/reflect/InvocationTargetException;

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v1, v0, Ljava/lang/RuntimeException;

    if-eqz v1, :cond_2

    check-cast v0, Ljava/lang/RuntimeException;

    throw v0

    :cond_2
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_3
    const-string v1, "Unable to call isTagEnabled via reflection"

    const-string v2, "Trace"

    invoke-static {v2, v1, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 v0, 0x0

    :goto_2
    return v0
.end method

.method public static S(D)Z
    .locals 0

    invoke-static {p0, p1}, Ljava/lang/Math;->getExponent(D)I

    move-result p0

    const/16 p1, 0x3ff

    if-gt p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final T(JJ)Z
    .locals 4

    invoke-static {p0, p1}, LP0/a;->j(J)I

    move-result v0

    invoke-static {p0, p1}, LP0/a;->h(J)I

    move-result v1

    const/16 v2, 0x20

    shr-long v2, p2, v2

    long-to-int v2, v2

    if-gt v0, v2, :cond_0

    if-gt v2, v1, :cond_0

    invoke-static {p0, p1}, LP0/a;->i(J)I

    move-result v0

    invoke-static {p0, p1}, LP0/a;->g(J)I

    move-result p0

    const-wide v1, 0xffffffffL

    and-long p1, p2, v1

    long-to-int p1, p1

    if-gt v0, p1, :cond_0

    if-gt p1, p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final U(J)Z
    .locals 2

    sget-object v0, LP0/m;->b:[LP0/n;

    const-wide v0, 0xff00000000L

    and-long/2addr p0, v0

    const-wide/16 v0, 0x0

    cmp-long p0, p0, v0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final V(IJI)J
    .locals 4

    invoke-static {p1, p2}, LP0/a;->j(J)I

    move-result v0

    add-int/2addr v0, p0

    const/4 v1, 0x0

    if-gez v0, :cond_0

    move v0, v1

    :cond_0
    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result v2

    const v3, 0x7fffffff

    if-ne v2, v3, :cond_1

    goto :goto_0

    :cond_1
    add-int/2addr v2, p0

    if-gez v2, :cond_2

    move v2, v1

    :cond_2
    :goto_0
    invoke-static {p1, p2}, LP0/a;->i(J)I

    move-result p0

    add-int/2addr p0, p3

    if-gez p0, :cond_3

    move p0, v1

    :cond_3
    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result p1

    if-ne p1, v3, :cond_4

    goto :goto_2

    :cond_4
    add-int/2addr p1, p3

    if-gez p1, :cond_5

    goto :goto_1

    :cond_5
    move v1, p1

    :goto_1
    move p1, v1

    :goto_2
    invoke-static {v0, v2, p0, p1}, Lp3/l;->d(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final W(FJ)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result p0

    int-to-long v0, p0

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    or-long p0, p1, v0

    sget-object p2, LP0/m;->b:[LP0/n;

    return-wide p0
.end method

.method public static final Z([Ljava/lang/Object;LA/A;LD2/a;LJ/p;II)Ljava/lang/Object;
    .locals 9

    and-int/lit8 p4, p5, 0x2

    if-eqz p4, :cond_0

    sget-object p1, LS/o;->a:LA/A;

    :cond_0
    iget p4, p3, LJ/p;->P:I

    const/16 p5, 0x24

    invoke-static {p5}, Lp3/d;->q(I)V

    invoke-static {p4, p5}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    move-result-object p4

    const-string p5, "toString(this, checkRadix(radix))"

    invoke-static {p5, p4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p5, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>"

    invoke-static {p5, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object p5, LS/m;->a:LJ/Y0;

    invoke-virtual {p3, p5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, LS/k;

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v6, LJ/l;->a:LJ/W;

    const/4 v7, 0x0

    if-ne v0, v6, :cond_3

    if-eqz p5, :cond_1

    invoke-interface {p5, p4}, LS/k;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p1, LA/A;->f:Ljava/lang/Object;

    check-cast v1, LD2/c;

    invoke-interface {v1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v7

    :goto_0
    if-nez v0, :cond_2

    invoke-interface {p2}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0

    :cond_2
    move-object v4, v0

    new-instance v8, LS/b;

    move-object v0, v8

    move-object v1, p1

    move-object v2, p5

    move-object v3, p4

    move-object v5, p0

    invoke-direct/range {v0 .. v5}, LS/b;-><init>(LS/n;LS/k;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    invoke-virtual {p3, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    move-object v1, v0

    check-cast v1, LS/b;

    iget-object v0, v1, LS/b;->h:[Ljava/lang/Object;

    invoke-static {p0, v0}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v7, v1, LS/b;->g:Ljava/lang/Object;

    :cond_4
    if-nez v7, :cond_5

    invoke-interface {p2}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v7

    :cond_5
    invoke-virtual {p3, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {p3, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p2, v0

    invoke-virtual {p3, p5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p2, v0

    invoke-virtual {p3, p4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p2, v0

    invoke-virtual {p3, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p2, v0

    invoke-virtual {p3, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr p2, v0

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_6

    if-ne v0, v6, :cond_7

    :cond_6
    new-instance p2, LS/a;

    move-object v0, p2

    move-object v2, p1

    move-object v3, p5

    move-object v4, p4

    move-object v5, v7

    move-object v6, p0

    invoke-direct/range {v0 .. v6}, LS/a;-><init>(LS/b;LS/n;LS/k;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    invoke-virtual {p3, p2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    check-cast v0, LD2/a;

    invoke-static {v0, p3}, LJ/d;->j(LD2/a;LJ/p;)V

    return-object v7
.end method

.method public static final a(Lcom/ar/music/app/data/Album;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V
    .locals 25

    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move-object/from16 v15, p6

    move/from16 v14, p7

    const v0, -0x44b11058

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    const/4 v1, 0x4

    if-nez v0, :cond_2

    and-int/lit8 v0, v14, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v15, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v15, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    move v0, v1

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

    if-nez v2, :cond_4

    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0x20

    goto :goto_3

    :cond_3
    const/16 v2, 0x10

    :goto_3
    or-int/2addr v0, v2

    :cond_4
    and-int/lit16 v2, v14, 0x180

    move-wide/from16 v12, p2

    if-nez v2, :cond_6

    invoke-virtual {v15, v12, v13}, LJ/p;->f(J)Z

    move-result v2

    if-eqz v2, :cond_5

    const/16 v2, 0x100

    goto :goto_4

    :cond_5
    const/16 v2, 0x80

    :goto_4
    or-int/2addr v0, v2

    :cond_6
    and-int/lit16 v2, v14, 0xc00

    if-nez v2, :cond_9

    and-int/lit16 v2, v14, 0x1000

    if-nez v2, :cond_7

    invoke-virtual {v15, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_5

    :cond_7
    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_5
    if-eqz v2, :cond_8

    const/16 v2, 0x800

    goto :goto_6

    :cond_8
    const/16 v2, 0x400

    :goto_6
    or-int/2addr v0, v2

    :cond_9
    and-int/lit16 v2, v14, 0x6000

    const/16 v11, 0x4000

    const v20, 0x8000

    if-nez v2, :cond_c

    and-int v2, v14, v20

    if-nez v2, :cond_a

    invoke-virtual {v15, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_7

    :cond_a
    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_7
    if-eqz v2, :cond_b

    move v2, v11

    goto :goto_8

    :cond_b
    const/16 v2, 0x2000

    :goto_8
    or-int/2addr v0, v2

    :cond_c
    move v10, v0

    and-int/lit16 v0, v10, 0x2493

    const/16 v2, 0x2492

    if-ne v0, v2, :cond_e

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_d

    goto :goto_9

    :cond_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object v0, v15

    goto/16 :goto_13

    :cond_e
    :goto_9
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LW1/b;

    iget-object v0, v8, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getSavedAlbumIds()Ljava/util/List;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v7, :cond_f

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_f

    const/4 v2, 0x0

    goto :goto_b

    :cond_f
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    :cond_10
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_12

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/Track;

    iget-object v5, v8, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v5}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v5

    invoke-virtual {v3}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v5, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_10

    add-int/lit8 v2, v2, 0x1

    if-ltz v2, :cond_11

    goto :goto_a

    :cond_11
    new-instance v0, Ljava/lang/ArithmeticException;

    const-string v1, "Count overflow has happened."

    invoke-direct {v0, v1}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_12
    :goto_b
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_13

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v0

    if-ne v2, v0, :cond_13

    const/4 v3, 0x1

    goto :goto_c

    :cond_13
    const/4 v3, 0x0

    :goto_c
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getTrackIds()Ljava/util/List;

    move-result-object v2

    new-instance v0, LT1/p;

    const/4 v5, 0x1

    invoke-direct {v0, v5, v6}, LT1/p;-><init>(ILjava/lang/Object;)V

    const v5, -0x17cdd7e0

    invoke-static {v5, v0, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v18

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getTitle()Ljava/lang/String;

    move-result-object v19

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getArtistName()Ljava/lang/String;

    move-result-object v21

    const v0, -0x5569de89

    invoke-virtual {v15, v0}, LJ/p;->V(I)V

    const v0, 0xe000

    and-int v5, v10, v0

    if-eq v5, v11, :cond_15

    and-int v0, v10, v20

    if-eqz v0, :cond_14

    invoke-virtual {v15, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    goto :goto_d

    :cond_14
    const/4 v0, 0x0

    goto :goto_e

    :cond_15
    :goto_d
    const/4 v0, 0x1

    :goto_e
    and-int/lit8 v11, v10, 0xe

    if-eq v11, v1, :cond_17

    and-int/lit8 v1, v10, 0x8

    if-eqz v1, :cond_16

    invoke-virtual {v15, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto :goto_f

    :cond_16
    const/4 v1, 0x0

    goto :goto_10

    :cond_17
    :goto_f
    const/4 v1, 0x1

    :goto_10
    or-int/2addr v0, v1

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v11, LJ/l;->a:LJ/W;

    if-nez v0, :cond_18

    if-ne v1, v11, :cond_19

    :cond_18
    new-instance v1, LV1/O;

    const/4 v0, 0x1

    invoke-direct {v1, v9, v6, v0}, LV1/O;-><init>(LV1/S2;Lcom/ar/music/app/data/Album;I)V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_19
    move-object/from16 v22, v1

    check-cast v22, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v1

    move/from16 v23, v5

    const/4 v5, 0x1

    if-ne v1, v5, :cond_1a

    const-string v1, "song"

    goto :goto_11

    :cond_1a
    const-string v1, "songs"

    :goto_11
    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v17

    invoke-static/range {v17 .. v17}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \u00b7 "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \u00b7 AR Stream"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    new-instance v5, LV1/J0;

    move-object v0, v5

    const/16 v16, 0x0

    move-object v1, v2

    move-object v7, v2

    move-object/from16 v2, p5

    move/from16 v16, v10

    move/from16 v24, v23

    const/16 v23, 0x1

    move-object v10, v5

    move-object/from16 v5, p0

    invoke-direct/range {v0 .. v5}, LV1/J0;-><init>(Ljava/util/List;LV1/S2;ZZLcom/ar/music/app/data/Album;)V

    const v0, -0x31fd50d9

    invoke-static {v0, v10, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v17

    const-string v0, "Album \u00b7 Album"

    const-string v1, "Every song on this release, streamed live through AR Stream. Save the album to keep it in your library."

    const v2, 0xd80036

    move/from16 v3, v16

    move-object/from16 v10, v18

    move-object v5, v11

    const/16 v4, 0x4000

    move-object v11, v0

    move-object/from16 v12, v19

    move-object/from16 v13, v21

    move-object/from16 v14, v22

    move-object v0, v15

    move-object v15, v6

    move-object/from16 v16, v1

    move-object/from16 v18, p6

    move/from16 v19, v2

    invoke-static/range {v10 .. v19}, Lp3/l;->h(LR/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object v1, LV/n;->a:LV/n;

    const/16 v2, 0x16

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v0, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1b

    const v2, -0x57bcaad1

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v10

    const/16 v1, 0x1e

    int-to-float v11, v1

    const/16 v1, 0xa

    int-to-float v1, v1

    new-instance v12, Lt/Z;

    invoke-direct {v12, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    new-instance v1, LV1/K0;

    const/4 v2, 0x0

    invoke-direct {v1, v7, v8, v9, v2}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v2, -0x6a376d2c

    invoke-static {v2, v1, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v15

    const/4 v13, 0x0

    const/4 v14, 0x0

    const v17, 0x301b6

    const/16 v18, 0x18

    move-object/from16 v16, p6

    invoke-static/range {v10 .. v18}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    goto :goto_13

    :cond_1b
    const/4 v1, 0x0

    const v2, -0x57b91604

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    const v2, -0x5568fd84

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    move/from16 v2, v24

    if-eq v2, v4, :cond_1d

    and-int v2, v3, v20

    if-eqz v2, :cond_1c

    invoke-virtual {v0, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1c

    goto :goto_12

    :cond_1c
    move/from16 v23, v1

    :cond_1d
    :goto_12
    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v23, :cond_1e

    if-ne v2, v5, :cond_1f

    :cond_1e
    new-instance v2, LV1/f;

    const/16 v3, 0x15

    invoke-direct {v2, v9, v3}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1f
    move-object v14, v2

    check-cast v14, LD2/a;

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    const-string v13, "Search"

    const/4 v15, 0x0

    const-string v10, "No songs found for this album"

    const-string v11, "Search for it again to reload the songs from AR Stream."

    const/4 v12, 0x0

    const/16 v17, 0xc36

    const/16 v18, 0x24

    move-object/from16 v16, p6

    invoke-static/range {v10 .. v18}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_13
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v10

    if-eqz v10, :cond_20

    new-instance v11, LV1/G0;

    const/4 v12, 0x0

    move-object v0, v11

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    move v8, v12

    invoke-direct/range {v0 .. v8}, LV1/G0;-><init>(Ljava/lang/Object;Ljava/util/List;JLV1/j4;LV1/S2;II)V

    iput-object v11, v10, LJ/s0;->d:LD2/e;

    :cond_20
    return-void
.end method

.method public static a0(I)Ljava/lang/String;
    .locals 8

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LineBreak(strategy="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    and-int/lit16 v1, p0, 0xff

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lm0/d;->I(II)Z

    move-result v3

    const/4 v4, 0x3

    const-string v5, "Invalid"

    const/4 v6, 0x0

    const/4 v7, 0x2

    if-eqz v3, :cond_0

    const-string v1, "Strategy.Simple"

    goto :goto_0

    :cond_0
    invoke-static {v1, v7}, Lm0/d;->I(II)Z

    move-result v3

    if-eqz v3, :cond_1

    const-string v1, "Strategy.HighQuality"

    goto :goto_0

    :cond_1
    invoke-static {v1, v4}, Lm0/d;->I(II)Z

    move-result v3

    if-eqz v3, :cond_2

    const-string v1, "Strategy.Balanced"

    goto :goto_0

    :cond_2
    invoke-static {v1, v6}, Lm0/d;->I(II)Z

    move-result v1

    if-eqz v1, :cond_3

    const-string v1, "Strategy.Unspecified"

    goto :goto_0

    :cond_3
    move-object v1, v5

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", strictness="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    shr-int/lit8 v1, p0, 0x8

    and-int/lit16 v1, v1, 0xff

    invoke-static {v1, v2}, Lp3/d;->w(II)Z

    move-result v3

    if-eqz v3, :cond_4

    const-string v1, "Strictness.None"

    goto :goto_1

    :cond_4
    invoke-static {v1, v7}, Lp3/d;->w(II)Z

    move-result v3

    if-eqz v3, :cond_5

    const-string v1, "Strictness.Loose"

    goto :goto_1

    :cond_5
    invoke-static {v1, v4}, Lp3/d;->w(II)Z

    move-result v3

    if-eqz v3, :cond_6

    const-string v1, "Strictness.Normal"

    goto :goto_1

    :cond_6
    const/4 v3, 0x4

    invoke-static {v1, v3}, Lp3/d;->w(II)Z

    move-result v3

    if-eqz v3, :cond_7

    const-string v1, "Strictness.Strict"

    goto :goto_1

    :cond_7
    invoke-static {v1, v6}, Lp3/d;->w(II)Z

    move-result v1

    if-eqz v1, :cond_8

    const-string v1, "Strictness.Unspecified"

    goto :goto_1

    :cond_8
    move-object v1, v5

    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", wordBreak="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    shr-int/lit8 p0, p0, 0x10

    and-int/lit16 p0, p0, 0xff

    if-ne p0, v2, :cond_9

    const-string v5, "WordBreak.None"

    goto :goto_2

    :cond_9
    if-ne p0, v7, :cond_a

    const-string v5, "WordBreak.Phrase"

    goto :goto_2

    :cond_a
    if-nez p0, :cond_b

    const-string v5, "WordBreak.Unspecified"

    :cond_b
    :goto_2
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Lcom/ar/music/app/data/Artist;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V
    .locals 24

    move-object/from16 v6, p0

    move-object/from16 v7, p4

    move-object/from16 v8, p5

    move-object/from16 v15, p6

    move/from16 v14, p7

    const v0, -0x3c0bbf88

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v14, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v15, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v15, v6}, LJ/p;->i(Ljava/lang/Object;)Z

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
    and-int/lit8 v1, v14, 0x30

    move-object/from16 v13, p1

    if-nez v1, :cond_4

    invoke-virtual {v15, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x20

    goto :goto_3

    :cond_3
    const/16 v1, 0x10

    :goto_3
    or-int/2addr v0, v1

    :cond_4
    and-int/lit16 v1, v14, 0x180

    move-wide/from16 v11, p2

    if-nez v1, :cond_6

    invoke-virtual {v15, v11, v12}, LJ/p;->f(J)Z

    move-result v1

    if-eqz v1, :cond_5

    const/16 v1, 0x100

    goto :goto_4

    :cond_5
    const/16 v1, 0x80

    :goto_4
    or-int/2addr v0, v1

    :cond_6
    and-int/lit16 v1, v14, 0xc00

    if-nez v1, :cond_9

    and-int/lit16 v1, v14, 0x1000

    if-nez v1, :cond_7

    invoke-virtual {v15, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_5

    :cond_7
    invoke-virtual {v15, v7}, LJ/p;->i(Ljava/lang/Object;)Z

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
    and-int/lit16 v1, v14, 0x6000

    const v19, 0x8000

    if-nez v1, :cond_c

    and-int v1, v14, v19

    if-nez v1, :cond_a

    invoke-virtual {v15, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_7

    :cond_a
    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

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
    move v9, v0

    and-int/lit16 v0, v9, 0x2493

    const/16 v1, 0x2492

    if-ne v0, v1, :cond_e

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_d

    goto :goto_9

    :cond_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object v0, v15

    goto/16 :goto_d

    :cond_e
    :goto_9
    iget-object v0, v7, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getFollowedArtistIds()Ljava/util/List;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getTrackIds()Ljava/util/List;

    move-result-object v5

    invoke-static/range {p1 .. p1}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v16, v0

    check-cast v16, Lcom/ar/music/app/data/Track;

    new-instance v0, LT1/p;

    const/4 v1, 0x2

    invoke-direct {v0, v1, v6}, LT1/p;-><init>(ILjava/lang/Object;)V

    const v1, 0x44eb3af0

    invoke-static {v1, v0, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v17

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v4, 0x1

    const-string v2, "songs"

    const-string v18, "song"

    if-ne v1, v4, :cond_f

    move-object/from16 v1, v18

    goto :goto_a

    :cond_f
    move-object v1, v2

    :goto_a
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v4, "Artist \u00b7 "

    invoke-direct {v10, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getName()Ljava/lang/String;

    move-result-object v21

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v6, 0x1

    if-ne v4, v6, :cond_10

    move-object/from16 v2, v18

    :cond_10
    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-static {v4}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v4

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \u00b7 "

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \u00b7 Featured on AR Stream"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Songs from "

    const-string v2, " found in your listening. Play them in order, or let your saved music and mood radio lead the way."

    invoke-static {v1, v0, v2}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    new-instance v4, LV1/d4;

    move-object v0, v4

    move-object v1, v5

    move-object/from16 v2, p5

    move/from16 v22, v9

    const/16 v20, 0x1

    move-object v9, v4

    move-object/from16 v4, p0

    move-object/from16 v23, v5

    move-object/from16 v5, v16

    invoke-direct/range {v0 .. v5}, LV1/d4;-><init>(Ljava/util/List;LV1/S2;ZLcom/ar/music/app/data/Artist;Lcom/ar/music/app/data/Track;)V

    const v0, -0x749e3c9

    invoke-static {v0, v9, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/4 v0, 0x0

    const/4 v1, 0x0

    const v2, 0xc06c06

    move/from16 v3, v22

    move-object/from16 v9, v17

    const/16 v4, 0x4000

    move-object/from16 v11, v21

    move-object v12, v0

    move-object v13, v1

    move-object v14, v6

    move-object v0, v15

    move-object/from16 v15, v18

    move-object/from16 v17, p6

    move/from16 v18, v2

    invoke-static/range {v9 .. v18}, Lp3/l;->h(LR/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    sget-object v1, LV/n;->a:LV/n;

    const/16 v2, 0x16

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v0, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    const/4 v5, 0x0

    if-nez v2, :cond_11

    const v2, -0x2af3c9b

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v9

    const/16 v1, 0x1e

    int-to-float v10, v1

    const/16 v1, 0xa

    int-to-float v1, v1

    new-instance v11, Lt/Z;

    invoke-direct {v11, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    new-instance v1, LV1/K0;

    const/4 v2, 0x1

    move-object/from16 v3, v23

    invoke-direct {v1, v3, v7, v8, v2}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v2, -0x196e375c

    invoke-static {v2, v1, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v14

    const/4 v12, 0x0

    const/4 v13, 0x0

    const v16, 0x301b6

    const/16 v17, 0x18

    move-object/from16 v15, p6

    invoke-static/range {v9 .. v17}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    goto :goto_d

    :cond_11
    const v1, -0x2ab80d0

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    const v1, -0x85807c4

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    const v1, 0xe000

    and-int/2addr v1, v3

    if-eq v1, v4, :cond_13

    and-int v1, v3, v19

    if-eqz v1, :cond_12

    invoke-virtual {v0, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    goto :goto_b

    :cond_12
    move v4, v5

    goto :goto_c

    :cond_13
    :goto_b
    move/from16 v4, v20

    :goto_c
    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v4, :cond_14

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v1, v2, :cond_15

    :cond_14
    new-instance v1, LV1/f;

    const/16 v2, 0xf

    invoke-direct {v1, v8, v2}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    move-object v13, v1

    check-cast v13, LD2/a;

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    const-string v12, "Search"

    const/4 v14, 0x0

    const-string v9, "No songs found for this artist"

    const-string v10, "Search for this artist again to reload their songs from AR Stream."

    const/4 v11, 0x0

    const/16 v16, 0xc36

    const/16 v17, 0x24

    move-object/from16 v15, p6

    invoke-static/range {v9 .. v17}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    :goto_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_16

    new-instance v10, LV1/G0;

    const/4 v11, 0x1

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    move v8, v11

    invoke-direct/range {v0 .. v8}, LV1/G0;-><init>(Ljava/lang/Object;Ljava/util/List;JLV1/j4;LV1/S2;II)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_16
    return-void
.end method

.method public static final b0(JJ)J
    .locals 4

    invoke-static {p0, p1}, LD0/I;->e(J)I

    move-result v0

    invoke-static {p0, p1}, LD0/I;->d(J)I

    move-result v1

    invoke-static {p2, p3}, LD0/I;->e(J)I

    move-result v2

    invoke-static {p0, p1}, LD0/I;->d(J)I

    move-result v3

    if-ge v2, v3, :cond_3

    invoke-static {p0, p1}, LD0/I;->e(J)I

    move-result v2

    invoke-static {p2, p3}, LD0/I;->d(J)I

    move-result v3

    if-ge v2, v3, :cond_3

    invoke-static {p2, p3}, LD0/I;->e(J)I

    move-result v2

    invoke-static {p0, p1}, LD0/I;->e(J)I

    move-result v3

    if-gt v2, v3, :cond_0

    invoke-static {p0, p1}, LD0/I;->d(J)I

    move-result v2

    invoke-static {p2, p3}, LD0/I;->d(J)I

    move-result v3

    if-gt v2, v3, :cond_0

    invoke-static {p2, p3}, LD0/I;->e(J)I

    move-result v0

    move v1, v0

    goto :goto_1

    :cond_0
    invoke-static {p0, p1}, LD0/I;->e(J)I

    move-result v2

    invoke-static {p2, p3}, LD0/I;->e(J)I

    move-result v3

    if-gt v2, v3, :cond_1

    invoke-static {p2, p3}, LD0/I;->d(J)I

    move-result v2

    invoke-static {p0, p1}, LD0/I;->d(J)I

    move-result p0

    if-gt v2, p0, :cond_1

    invoke-static {p2, p3}, LD0/I;->c(J)I

    move-result p0

    :goto_0
    sub-int/2addr v1, p0

    goto :goto_1

    :cond_1
    invoke-static {p2, p3}, LD0/I;->e(J)I

    move-result p0

    invoke-static {p2, p3}, LD0/I;->d(J)I

    move-result p1

    if-ge v0, p1, :cond_2

    if-gt p0, v0, :cond_2

    invoke-static {p2, p3}, LD0/I;->e(J)I

    move-result v0

    invoke-static {p2, p3}, LD0/I;->c(J)I

    move-result p0

    goto :goto_0

    :cond_2
    invoke-static {p2, p3}, LD0/I;->e(J)I

    move-result v1

    goto :goto_1

    :cond_3
    invoke-static {p2, p3}, LD0/I;->e(J)I

    move-result p0

    if-le v1, p0, :cond_4

    invoke-static {p2, p3}, LD0/I;->c(J)I

    move-result p0

    sub-int/2addr v0, p0

    invoke-static {p2, p3}, LD0/I;->c(J)I

    move-result p0

    goto :goto_0

    :cond_4
    :goto_1
    invoke-static {v0, v1}, Lm0/d;->p(II)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final c(ZLD2/a;LJ/p;II)V
    .locals 7

    const v0, -0x158b58d6

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    const/4 v0, 0x1

    and-int/lit8 v1, p4, 0x1

    if-eqz v1, :cond_0

    or-int/lit8 v2, p3, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v2, p3, 0x6

    if-nez v2, :cond_2

    invoke-virtual {p2, p0}, LJ/p;->h(Z)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, p3

    goto :goto_1

    :cond_2
    move v2, p3

    :goto_1
    and-int/lit8 v3, p3, 0x30

    if-nez v3, :cond_4

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    const/16 v3, 0x20

    goto :goto_2

    :cond_3
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_4
    and-int/lit8 v2, v2, 0x13

    const/16 v3, 0x12

    if-ne v2, v3, :cond_6

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p2}, LJ/p;->Q()V

    goto/16 :goto_6

    :cond_6
    :goto_3
    if-eqz v1, :cond_7

    move p0, v0

    :cond_7
    invoke-static {p1, p2}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v0

    const v1, -0x39e2b8c9

    invoke-virtual {p2, v1}, LJ/p;->W(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v1, v2, :cond_8

    new-instance v1, Ld/e;

    invoke-direct {v1, p0, v0}, Ld/e;-><init>(ZLJ/c0;)V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    check-cast v1, Ld/e;

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    const v3, -0x39e2b7b9

    invoke-virtual {p2, v3}, LJ/p;->W(I)V

    invoke-virtual {p2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {p2, p0}, LJ/p;->h(Z)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_9

    if-ne v4, v2, :cond_a

    :cond_9
    new-instance v4, Ld/c;

    invoke-direct {v4, v1, p0}, Ld/c;-><init>(Ld/e;Z)V

    invoke-virtual {p2, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v4, LD2/a;

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    invoke-static {v4, p2}, LJ/d;->j(LD2/a;LJ/p;)V

    sget-object v3, Ld/h;->a:LJ/z;

    const v3, -0x7b43639d

    invoke-virtual {p2, v3}, LJ/p;->W(I)V

    sget-object v3, Ld/h;->a:LJ/z;

    invoke-virtual {p2, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/A;

    const v4, 0x64249efd

    invoke-virtual {p2, v4}, LJ/p;->W(I)V

    if-nez v3, :cond_b

    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LJ/Y0;

    invoke-virtual {p2, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    const-string v4, "<this>"

    invoke-static {v4, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v4, Lc/B;->g:Lc/B;

    invoke-static {v3, v4}, LM2/l;->f0(Ljava/lang/Object;LD2/c;)LM2/j;

    move-result-object v3

    sget-object v4, Lc/B;->h:Lc/B;

    invoke-static {v3, v4}, LM2/l;->g0(LM2/j;LD2/c;)LM2/g;

    move-result-object v3

    invoke-static {v3}, LM2/l;->e0(LM2/g;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/A;

    :cond_b
    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    if-nez v3, :cond_e

    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {p2, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/Context;

    :goto_4
    instance-of v4, v3, Landroid/content/ContextWrapper;

    if-eqz v4, :cond_d

    instance-of v4, v3, Lc/A;

    if-eqz v4, :cond_c

    goto :goto_5

    :cond_c
    check-cast v3, Landroid/content/ContextWrapper;

    invoke-virtual {v3}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v3

    goto :goto_4

    :cond_d
    const/4 v3, 0x0

    :goto_5
    check-cast v3, Lc/A;

    :cond_e
    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    if-eqz v3, :cond_12

    check-cast v3, Lc/l;

    iget-object v3, v3, Lc/l;->u:Lq2/n;

    invoke-virtual {v3}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/z;

    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalLifecycleOwner()LJ/p0;

    move-result-object v4

    invoke-virtual {p2, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/lifecycle/t;

    const v5, -0x39e2b650

    invoke-virtual {p2, v5}, LJ/p;->W(I)V

    invoke-virtual {p2, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {p2, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {p2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_f

    if-ne v6, v2, :cond_10

    :cond_f
    new-instance v6, LS/h;

    const/4 v2, 0x3

    invoke-direct {v6, v3, v4, v1, v2}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p2, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    check-cast v6, LD2/c;

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    invoke-static {v4, v3, v6, p2}, LJ/d;->d(Ljava/lang/Object;Ljava/lang/Object;LD2/c;LJ/p;)V

    :goto_6
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_11

    new-instance v0, Ld/d;

    invoke-direct {v0, p0, p1, p3, p4}, Ld/d;-><init>(ZLD2/a;II)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_11
    return-void

    :cond_12
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final d(IIII)J
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-lt p1, p0, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    const/16 v3, 0x29

    const/4 v4, 0x0

    if-eqz v2, :cond_5

    if-lt p3, p2, :cond_1

    move v2, v1

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    if-eqz v2, :cond_4

    if-ltz p0, :cond_2

    if-ltz p2, :cond_2

    move v0, v1

    :cond_2
    if-eqz v0, :cond_3

    invoke-static {p0, p1, p2, p3}, Lp3/l;->B(IIII)J

    move-result-wide p0

    return-wide p0

    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "minWidth("

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ") and minHeight("

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, ") must be >= 0"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, La/a;->B0(Ljava/lang/String;)V

    throw v4

    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "maxHeight("

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ") must be >= than minHeight("

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, La/a;->B0(Ljava/lang/String;)V

    throw v4

    :cond_5
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "maxWidth("

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ") must be >= than minWidth("

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, La/a;->B0(Ljava/lang/String;)V

    throw v4
.end method

.method public static synthetic e(III)J
    .locals 2

    and-int/lit8 v0, p2, 0x2

    const v1, 0x7fffffff

    if-eqz v0, :cond_0

    move p0, v1

    :cond_0
    and-int/lit8 p2, p2, 0x8

    if-eqz p2, :cond_1

    move p1, v1

    :cond_1
    const/4 p2, 0x0

    invoke-static {p2, p0, p2, p1}, Lp3/l;->d(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final f(FF)J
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

    sget v0, Lb0/a;->b:I

    return-wide p0
.end method

.method public static final g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LV/q;LJ/p;I)V
    .locals 32

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v0, p7

    move/from16 v4, p8

    const v1, 0x8567170

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v4, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v4

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v2, v4

    :goto_1
    and-int/lit8 v3, v4, 0x30

    if-nez v3, :cond_3

    move-object/from16 v3, p1

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x20

    goto :goto_2

    :cond_2
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v2, v8

    goto :goto_3

    :cond_3
    move-object/from16 v3, p1

    :goto_3
    and-int/lit16 v8, v4, 0x180

    move-object/from16 v15, p2

    if-nez v8, :cond_5

    invoke-virtual {v0, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x100

    goto :goto_4

    :cond_4
    const/16 v8, 0x80

    :goto_4
    or-int/2addr v2, v8

    :cond_5
    and-int/lit16 v8, v4, 0xc00

    move-object/from16 v14, p3

    if-nez v8, :cond_7

    invoke-virtual {v0, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    const/16 v8, 0x800

    goto :goto_5

    :cond_6
    const/16 v8, 0x400

    :goto_5
    or-int/2addr v2, v8

    :cond_7
    and-int/lit16 v8, v4, 0x6000

    if-nez v8, :cond_9

    invoke-virtual {v0, v5}, LJ/p;->h(Z)Z

    move-result v8

    if-eqz v8, :cond_8

    const/16 v8, 0x4000

    goto :goto_6

    :cond_8
    const/16 v8, 0x2000

    :goto_6
    or-int/2addr v2, v8

    :cond_9
    const/high16 v8, 0x30000

    and-int/2addr v8, v4

    if-nez v8, :cond_b

    invoke-virtual {v0, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_a

    const/high16 v8, 0x20000

    goto :goto_7

    :cond_a
    const/high16 v8, 0x10000

    :goto_7
    or-int/2addr v2, v8

    :cond_b
    const/high16 v8, 0x180000

    or-int/2addr v2, v8

    const v8, 0x92493

    and-int/2addr v8, v2

    const v9, 0x92492

    if-ne v8, v9, :cond_d

    invoke-virtual/range {p7 .. p7}, LJ/p;->C()Z

    move-result v8

    if-nez v8, :cond_c

    goto :goto_8

    :cond_c
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    move-object/from16 v7, p6

    goto/16 :goto_12

    :cond_d
    :goto_8
    sget-object v13, LV/n;->a:LV/n;

    sget-object v8, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v8}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LW1/a;

    invoke-static/range {p1 .. p1}, Lcom/ar/music/app/data/ModelsKt;->paletteFor(Ljava/lang/String;)Lcom/ar/music/app/data/Palette;

    move-result-object v8

    invoke-static/range {p7 .. p7}, LV1/C0;->w(LJ/p;)Z

    move-result v9

    const/16 v10, 0xc8

    if-eqz v9, :cond_e

    int-to-float v9, v10

    goto :goto_9

    :cond_e
    const/16 v9, 0x104

    int-to-float v9, v9

    :goto_9
    invoke-static {v13, v9}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v9

    sget-object v12, LV/b;->d:LV/i;

    const/4 v11, 0x0

    invoke-static {v12, v11}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v7

    iget v11, v0, LJ/p;->P:I

    invoke-virtual/range {p7 .. p7}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v18, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p7 .. p7}, LJ/p;->Z()V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-eqz v3, :cond_f

    invoke-virtual {v0, v1}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_f
    invoke-virtual/range {p7 .. p7}, LJ/p;->i0()V

    :goto_a
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v0, LJ/p;->O:Z

    if-nez v4, :cond_10

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v18, v7

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v4, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_11

    goto :goto_b

    :cond_10
    move-object/from16 v18, v7

    :goto_b
    invoke-static {v11, v0, v11, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_11
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    if-eqz v5, :cond_12

    const/16 v7, 0xc8

    :goto_c
    int-to-float v7, v7

    move/from16 v16, v7

    goto :goto_d

    :cond_12
    const/16 v7, 0x20

    goto :goto_c

    :goto_d
    and-int/lit8 v7, v2, 0xe

    or-int/lit16 v7, v7, 0x180

    shl-int/lit8 v9, v2, 0x3

    and-int/lit16 v9, v9, 0x1c00

    or-int/2addr v7, v9

    const/high16 v9, 0x70000

    shl-int/lit8 v2, v2, 0x6

    and-int/2addr v2, v9

    or-int/2addr v2, v7

    sget-object v9, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    move-object/from16 v5, v18

    move-object/from16 v7, p0

    move-object v15, v10

    move-object/from16 v10, p2

    move-object v6, v11

    move/from16 v11, v16

    move-object/from16 v16, v4

    move-object v4, v12

    move-object/from16 v12, p3

    move-object/from16 v17, v15

    move-object v15, v13

    move-object/from16 v13, p7

    move v14, v2

    invoke-static/range {v7 .. v14}, Lm0/d;->a(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;FLjava/lang/String;LJ/p;I)V

    invoke-virtual {v6, v15, v4}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v2

    const/16 v6, 0xc

    int-to-float v6, v6

    invoke-static {v2, v6}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v2

    sget-object v6, Lx/e;->a:Lx/d;

    invoke-static {v2, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    sget-wide v6, Lc0/u;->b:J

    const v8, 0x3ee66666    # 0.45f

    invoke-static {v8, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v6

    sget-object v8, Lc0/p;->a:LI0/E;

    invoke-static {v2, v6, v7, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    const/16 v6, 0xa

    int-to-float v6, v6

    const/4 v7, 0x5

    int-to-float v7, v7

    invoke-static {v2, v6, v7}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    const/4 v6, 0x0

    invoke-static {v4, v6}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v4

    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p7 .. p7}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual/range {p7 .. p7}, LJ/p;->Z()V

    iget-boolean v8, v0, LJ/p;->O:Z

    if-eqz v8, :cond_13

    invoke-virtual {v0, v1}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_13
    invoke-virtual/range {p7 .. p7}, LJ/p;->i0()V

    :goto_e
    invoke-static {v3, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v5, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-nez v1, :cond_14

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_15

    :cond_14
    move-object/from16 v1, v17

    goto :goto_10

    :cond_15
    :goto_f
    move-object/from16 v1, v16

    goto :goto_11

    :goto_10
    invoke-static {v6, v0, v6, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_f

    :goto_11
    invoke-static {v1, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    move-object/from16 v6, p5

    invoke-virtual {v6, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    const-string v1, "toUpperCase(...)"

    invoke-static {v1, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/b;

    iget-object v1, v1, LW1/b;->e:LD0/J;

    const/16 v2, 0x9

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v19

    const-wide v2, 0x3ff6666666666666L    # 1.4

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff7d

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v27

    sget-wide v9, Lc0/u;->d:J

    sget-object v14, LI0/y;->j:LI0/y;

    const/16 v26, 0x0

    const v29, 0x30180

    const/4 v8, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v1, 0x0

    move-object v2, v15

    move-object v15, v1

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v30, 0x0

    const v31, 0xffda

    move-object/from16 v28, p7

    invoke-static/range {v7 .. v31}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move-object v7, v2

    :goto_12
    invoke-virtual/range {p7 .. p7}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_16

    new-instance v10, LV1/I0;

    move-object v0, v10

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/I0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LV/q;I)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_16
    return-void
.end method

.method public static final h(LR/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V
    .locals 25

    move-object/from16 v9, p8

    move/from16 v10, p9

    const/4 v0, 0x1

    const v1, 0x139dcced

    invoke-virtual {v9, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v10, 0x6

    move-object/from16 v8, p0

    if-nez v1, :cond_1

    invoke-virtual {v9, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v10

    goto :goto_1

    :cond_1
    move v1, v10

    :goto_1
    and-int/lit8 v2, v10, 0x30

    move-object/from16 v7, p1

    if-nez v2, :cond_3

    invoke-virtual {v9, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v10, 0x180

    move-object/from16 v6, p2

    if-nez v2, :cond_5

    invoke-virtual {v9, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    and-int/lit16 v2, v10, 0xc00

    move-object/from16 v5, p3

    if-nez v2, :cond_7

    invoke-virtual {v9, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v1, v2

    :cond_7
    and-int/lit16 v2, v10, 0x6000

    move-object/from16 v4, p4

    if-nez v2, :cond_9

    invoke-virtual {v9, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_5

    :cond_8
    const/16 v2, 0x2000

    :goto_5
    or-int/2addr v1, v2

    :cond_9
    const/high16 v2, 0x30000

    and-int/2addr v2, v10

    move-object/from16 v3, p5

    if-nez v2, :cond_b

    invoke-virtual {v9, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    const/high16 v2, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v2, 0x10000

    :goto_6
    or-int/2addr v1, v2

    :cond_b
    const/high16 v2, 0x180000

    and-int/2addr v2, v10

    if-nez v2, :cond_d

    move-object/from16 v2, p6

    invoke-virtual {v9, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_c

    const/high16 v11, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v11, 0x80000

    :goto_7
    or-int/2addr v1, v11

    goto :goto_8

    :cond_d
    move-object/from16 v2, p6

    :goto_8
    const/high16 v11, 0xc00000

    and-int/2addr v11, v10

    move-object/from16 v15, p7

    if-nez v11, :cond_f

    invoke-virtual {v9, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_e

    const/high16 v11, 0x800000

    goto :goto_9

    :cond_e
    const/high16 v11, 0x400000

    :goto_9
    or-int/2addr v1, v11

    :cond_f
    const v11, 0x492493

    and-int/2addr v1, v11

    const v11, 0x492492

    if-ne v1, v11, :cond_11

    invoke-virtual/range {p8 .. p8}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_10

    goto :goto_a

    :cond_10
    invoke-virtual/range {p8 .. p8}, LJ/p;->Q()V

    goto/16 :goto_e

    :cond_11
    :goto_a
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v9, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    sget-object v11, LW1/c;->d:LJ/Y0;

    invoke-virtual {v9, v11}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v11

    move-object v14, v11

    check-cast v14, LW1/b;

    sget-object v11, LV1/C0;->a:LJ/Y0;

    const v11, 0x381f46a9

    invoke-virtual {v9, v11}, LJ/p;->V(I)V

    sget-object v11, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v9, v11}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/content/res/Configuration;

    iget v11, v11, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v12, 0x2d0

    const/4 v13, 0x0

    if-ge v11, v12, :cond_12

    move v11, v0

    goto :goto_b

    :cond_12
    move v11, v13

    :goto_b
    invoke-virtual {v9, v13}, LJ/p;->q(Z)V

    xor-int/lit8 v12, v11, 0x1

    sget-object v0, LV/n;->a:LV/n;

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v0, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/16 v13, 0x22

    int-to-float v13, v13

    if-nez v11, :cond_13

    const/16 v11, 0x1c

    :goto_c
    int-to-float v11, v11

    goto :goto_d

    :cond_13
    const/16 v11, 0x12

    goto :goto_c

    :goto_d
    new-instance v2, Lt/Z;

    invoke-direct {v2, v11, v11, v11, v11}, Lt/Z;-><init>(FFFF)V

    new-instance v11, LV1/M0;

    move-object/from16 v23, v11

    move/from16 v24, v13

    move-object/from16 v13, p1

    move-object v15, v1

    move-object/from16 v16, p2

    move-object/from16 v17, p3

    move-object/from16 v18, p4

    move-object/from16 v19, p5

    move-object/from16 v20, p6

    move-object/from16 v21, p7

    move-object/from16 v22, p0

    invoke-direct/range {v11 .. v22}, LV1/M0;-><init>(ZLjava/lang/String;LW1/b;LW1/a;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;LR/a;)V

    const v1, -0x334bd002    # -9.447013E7f

    invoke-static {v1, v11, v9}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v11

    const/4 v12, 0x0

    const/4 v13, 0x0

    const v14, 0x30036

    const/16 v15, 0x18

    move/from16 v1, v24

    move v3, v12

    move v4, v13

    move-object v5, v11

    move-object/from16 v6, p8

    move v7, v14

    move v8, v15

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_e
    invoke-virtual/range {p8 .. p8}, LJ/p;->u()LJ/s0;

    move-result-object v11

    if-eqz v11, :cond_14

    new-instance v12, LV1/H0;

    move-object v0, v12

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, LV1/H0;-><init>(LR/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;I)V

    iput-object v12, v11, LJ/s0;->d:LD2/e;

    :cond_14
    return-void
.end method

.method public static final i(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V
    .locals 30

    move-object/from16 v8, p0

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v7, p3

    move/from16 v6, p4

    const-string v0, "state"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x9dd7d07

    invoke-virtual {v7, v0}, LJ/p;->X(I)LJ/p;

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
    and-int/lit8 v1, v6, 0x30

    if-nez v1, :cond_5

    and-int/lit8 v1, v6, 0x40

    if-nez v1, :cond_3

    invoke-virtual {v7, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_3

    :cond_3
    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_3
    if-eqz v1, :cond_4

    const/16 v1, 0x20

    goto :goto_4

    :cond_4
    const/16 v1, 0x10

    :goto_4
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v6, 0x180

    if-nez v1, :cond_7

    invoke-virtual {v7, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x100

    goto :goto_5

    :cond_6
    const/16 v1, 0x80

    :goto_5
    or-int/2addr v0, v1

    :cond_7
    move v4, v0

    and-int/lit16 v0, v4, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-object v3, v7

    goto/16 :goto_20

    :cond_9
    :goto_6
    iget-object v0, v8, LV1/j4;->n:LV1/F0;

    if-nez v0, :cond_b

    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_a

    new-instance v11, LV1/s;

    const/4 v5, 0x1

    move-object v0, v11

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/s;-><init>(LV1/j4;LV1/S2;Lt/Z;II)V

    iput-object v11, v7, LJ/s0;->d:LD2/e;

    :cond_a
    return-void

    :cond_b
    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v7, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/b;

    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v7, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LW1/a;

    const v3, 0x55a09f38

    invoke-virtual {v7, v3}, LJ/p;->V(I)V

    iget-object v3, v8, LV1/j4;->e:Ljava/util/Map;

    invoke-virtual {v7, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v7, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v11, v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    sget-object v15, LJ/l;->a:LJ/W;

    if-nez v11, :cond_c

    if-ne v12, v15, :cond_d

    :cond_c
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v11

    invoke-static {v11}, Lcom/ar/music/app/data/ModelsKt;->albumsFromTracks(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v12

    invoke-virtual {v7, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v12, Ljava/util/List;

    const/4 v14, 0x0

    invoke-virtual {v7, v14}, LJ/p;->q(Z)V

    const v11, 0x55a0aa79

    invoke-virtual {v7, v11}, LJ/p;->V(I)V

    invoke-virtual {v7, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v7, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v11, v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v11, :cond_e

    if-ne v13, v15, :cond_f

    :cond_e
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v11

    invoke-static {v11}, Lcom/ar/music/app/data/ModelsKt;->artistsFromTracks(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v13

    invoke-virtual {v7, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    check-cast v13, Ljava/util/List;

    invoke-virtual {v7, v14}, LJ/p;->q(Z)V

    iget-object v11, v0, LV1/F0;->a:Ljava/lang/String;

    const-string v5, "album"

    invoke-virtual {v11, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    iget-object v0, v0, LV1/F0;->b:Ljava/lang/String;

    if-eqz v5, :cond_12

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_10
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_11

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object/from16 v16, v12

    check-cast v16, Lcom/ar/music/app/data/Album;

    invoke-virtual/range {v16 .. v16}, Lcom/ar/music/app/data/Album;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    goto :goto_7

    :cond_11
    const/4 v12, 0x0

    :goto_7
    check-cast v12, Lcom/ar/music/app/data/Album;

    move-object v2, v12

    goto :goto_8

    :cond_12
    const/4 v2, 0x0

    :goto_8
    const-string v5, "artist"

    invoke-virtual {v11, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_15

    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_13
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_14

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, Lcom/ar/music/app/data/Artist;

    invoke-virtual {v13}, Lcom/ar/music/app/data/Artist;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_13

    goto :goto_9

    :cond_14
    const/4 v12, 0x0

    :goto_9
    check-cast v12, Lcom/ar/music/app/data/Artist;

    move-object v5, v12

    goto :goto_a

    :cond_15
    const/4 v5, 0x0

    :goto_a
    const-string v12, "userPlaylist"

    invoke-virtual {v11, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_18

    iget-object v11, v8, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_16
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_17

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v13}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_16

    goto :goto_b

    :cond_17
    const/4 v12, 0x0

    :goto_b
    check-cast v12, Lcom/ar/music/app/data/UserPlaylist;

    move-object v0, v12

    goto :goto_c

    :cond_18
    const/4 v0, 0x0

    :goto_c
    if-eqz v2, :cond_19

    invoke-virtual {v2}, Lcom/ar/music/app/data/Album;->getTrackIds()Ljava/util/List;

    move-result-object v11

    goto :goto_d

    :cond_19
    if-eqz v5, :cond_1a

    invoke-virtual {v5}, Lcom/ar/music/app/data/Artist;->getTrackIds()Ljava/util/List;

    move-result-object v11

    goto :goto_d

    :cond_1a
    if-eqz v0, :cond_1b

    invoke-virtual {v0}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v11

    goto :goto_d

    :cond_1b
    sget-object v11, Lr2/t;->d:Lr2/t;

    :goto_d
    const v12, 0x55a0f97e

    invoke-virtual {v7, v12}, LJ/p;->V(I)V

    invoke-virtual {v7, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v7, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v12, v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v12, :cond_1c

    if-ne v13, v15, :cond_1f

    :cond_1c
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_1d
    :goto_e
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_1e

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-interface {v3, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/ar/music/app/data/Track;

    if-eqz v12, :cond_1d

    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_1e
    invoke-virtual {v7, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1f
    move-object v3, v13

    check-cast v3, Ljava/util/List;

    invoke-virtual {v7, v14}, LJ/p;->q(Z)V

    const v11, 0x55a1058e

    invoke-virtual {v7, v11}, LJ/p;->V(I)V

    invoke-virtual {v7, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_21

    if-ne v12, v15, :cond_20

    goto :goto_f

    :cond_20
    move-object/from16 v24, v5

    goto :goto_11

    :cond_21
    :goto_f
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    const-wide/16 v12, 0x0

    :goto_10
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_22

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lcom/ar/music/app/data/Track;

    invoke-virtual/range {v16 .. v16}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v14

    move-object/from16 v24, v5

    int-to-long v5, v14

    add-long/2addr v12, v5

    move/from16 v6, p4

    move-object/from16 v5, v24

    const/4 v14, 0x0

    goto :goto_10

    :cond_22
    move-object/from16 v24, v5

    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    invoke-virtual {v7, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_11
    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    const/4 v11, 0x0

    invoke-virtual {v7, v11}, LJ/p;->q(Z)V

    sget-object v14, LV/n;->a:LV/n;

    invoke-static/range {p3 .. p3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v11

    sget-object v12, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v12, v11}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v11

    invoke-static {v11, v10}, Landroidx/compose/foundation/layout/a;->m(LV/q;Lt/Z;)LV/q;

    move-result-object v11

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v12

    if-eqz v12, :cond_23

    const/16 v12, 0x10

    :goto_12
    int-to-float v13, v12

    goto :goto_13

    :cond_23
    const/16 v12, 0x20

    goto :goto_12

    :goto_13
    const/16 v12, 0x12

    int-to-float v12, v12

    invoke-static {v11, v13, v12}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v11

    sget-object v13, Lt/i;->c:Lt/c;

    sget-object v8, LV/b;->p:LV/g;

    const/4 v10, 0x0

    invoke-static {v13, v8, v7, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    iget v10, v7, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v7, v11}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v11

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v16, v12

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    move-object/from16 v25, v0

    iget-boolean v0, v7, LJ/p;->O:Z

    if-eqz v0, :cond_24

    invoke-virtual {v7, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_14

    :cond_24
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_14
    sget-object v0, Lu0/j;->f:Lu0/h;

    invoke-static {v0, v7, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v7, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v13, Lu0/j;->g:Lu0/h;

    move-wide/from16 v26, v5

    iget-boolean v5, v7, LJ/p;->O:Z

    if-nez v5, :cond_25

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_26

    :cond_25
    invoke-static {v10, v7, v10, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_26
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, LV/b;->n:LV/h;

    const/16 v10, 0x8

    int-to-float v10, v10

    invoke-static {v10}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    const/16 v11, 0x36

    invoke-static {v10, v6, v7, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v10, v7, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v11

    move-object/from16 v28, v3

    invoke-static {v7, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    move-object/from16 v18, v14

    iget-boolean v14, v7, LJ/p;->O:Z

    if-eqz v14, :cond_27

    invoke-virtual {v7, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_15

    :cond_27
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_15
    invoke-static {v0, v7, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v8, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v7, LJ/p;->O:Z

    if-nez v0, :cond_28

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v0, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_29

    :cond_28
    invoke-static {v10, v7, v10, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_29
    invoke-static {v5, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LG2/a;->w()Li0/f;

    move-result-object v11

    const/16 v0, 0x26

    int-to-float v0, v0

    const v3, -0x384c635d

    invoke-virtual {v7, v3}, LJ/p;->V(I)V

    and-int/lit8 v8, v4, 0x70

    const/16 v3, 0x20

    if-eq v8, v3, :cond_2b

    and-int/lit8 v3, v4, 0x40

    if-eqz v3, :cond_2a

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2a

    goto :goto_16

    :cond_2a
    const/4 v3, 0x0

    goto :goto_17

    :cond_2b
    :goto_16
    const/4 v3, 0x1

    :goto_17
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_2c

    if-ne v5, v15, :cond_2d

    :cond_2c
    new-instance v5, LV1/f;

    const/16 v3, 0x10

    invoke-direct {v5, v9, v3}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2d
    move-object v12, v5

    check-cast v12, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v7, v3}, LJ/p;->q(Z)V

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v13, 0x0

    const-string v14, "Back"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const v22, 0xd80c00

    const/16 v23, 0x334

    move/from16 v21, v16

    move-object/from16 v29, v18

    move-object v10, v15

    move v15, v5

    move/from16 v16, v6

    move/from16 v17, v0

    move/from16 v18, v21

    move-object/from16 v21, p3

    invoke-static/range {v11 .. v23}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const v0, -0x384c555d

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    const/16 v5, 0x20

    if-eq v8, v5, :cond_2f

    and-int/lit8 v0, v4, 0x40

    if-eqz v0, :cond_2e

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2e

    goto :goto_18

    :cond_2e
    move v14, v3

    goto :goto_19

    :cond_2f
    :goto_18
    const/4 v14, 0x1

    :goto_19
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v14, :cond_30

    if-ne v0, v10, :cond_31

    :cond_30
    new-instance v0, LV1/f;

    const/16 v6, 0x11

    invoke-direct {v0, v9, v6}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_31
    move-object v12, v0

    check-cast v12, LD2/a;

    invoke-virtual {v7, v3}, LJ/p;->q(Z)V

    iget-wide v0, v1, LW1/a;->c:J

    new-instance v15, Lc0/u;

    invoke-direct {v15, v0, v1}, Lc0/u;-><init>(J)V

    const/4 v14, 0x0

    const/16 v16, 0x0

    const-string v11, "Back"

    const/4 v13, 0x0

    const/16 v18, 0x6

    const/16 v19, 0x2c

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v7, v0}, LJ/p;->q(Z)V

    const/16 v0, 0x10

    int-to-float v0, v0

    move-object/from16 v15, v29

    invoke-static {v15, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v7, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const v0, 0xe000

    const v1, 0x8000

    if-eqz v2, :cond_32

    const v6, 0x48b6713f

    invoke-virtual {v7, v6}, LJ/p;->V(I)V

    sget v6, Lcom/ar/music/app/data/Album;->$stable:I

    or-int/lit16 v6, v6, 0x1000

    shl-int/lit8 v11, v4, 0x9

    and-int/lit16 v12, v11, 0x1c00

    or-int/2addr v6, v12

    or-int/2addr v1, v6

    and-int/2addr v0, v11

    or-int v11, v1, v0

    move-object v0, v2

    move-object/from16 v1, v28

    move v14, v3

    const/4 v13, 0x0

    move-wide/from16 v2, v26

    move/from16 v20, v4

    move-object/from16 v4, p0

    move v12, v5

    move-object/from16 v5, p1

    move-object/from16 v6, p3

    move-object v13, v7

    move v7, v11

    invoke-static/range {v0 .. v7}, Lp3/l;->a(Lcom/ar/music/app/data/Album;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V

    invoke-virtual {v13, v14}, LJ/p;->q(Z)V

    :goto_1a
    move v4, v12

    move-object v3, v13

    move v1, v14

    move-object v2, v15

    const/4 v5, 0x0

    goto/16 :goto_1d

    :cond_32
    move v14, v3

    move/from16 v20, v4

    move v12, v5

    move-object v13, v7

    if-eqz v24, :cond_33

    const v2, 0x48b67b01

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    sget v2, Lcom/ar/music/app/data/Artist;->$stable:I

    or-int/lit16 v2, v2, 0x1000

    shl-int/lit8 v3, v20, 0x9

    and-int/lit16 v4, v3, 0x1c00

    or-int/2addr v2, v4

    or-int/2addr v1, v2

    and-int/2addr v0, v3

    or-int v7, v1, v0

    move-object/from16 v0, v24

    move-object/from16 v1, v28

    move-wide/from16 v2, v26

    move-object/from16 v4, p0

    move-object/from16 v5, p1

    move-object/from16 v6, p3

    invoke-static/range {v0 .. v7}, Lp3/l;->b(Lcom/ar/music/app/data/Artist;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V

    invoke-virtual {v13, v14}, LJ/p;->q(Z)V

    goto :goto_1a

    :cond_33
    if-eqz v25, :cond_34

    const v2, 0x48b68545

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    sget v2, Lcom/ar/music/app/data/UserPlaylist;->$stable:I

    or-int/lit16 v2, v2, 0x1000

    shl-int/lit8 v3, v20, 0x9

    and-int/lit16 v4, v3, 0x1c00

    or-int/2addr v2, v4

    or-int/2addr v1, v2

    and-int/2addr v0, v3

    or-int v7, v1, v0

    move-object/from16 v0, v25

    move-object/from16 v1, v28

    move-wide/from16 v2, v26

    move-object/from16 v4, p0

    move-object/from16 v5, p1

    move-object/from16 v6, p3

    invoke-static/range {v0 .. v7}, Lp3/l;->j(Lcom/ar/music/app/data/UserPlaylist;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V

    invoke-virtual {v13, v14}, LJ/p;->q(Z)V

    goto :goto_1a

    :cond_34
    const v0, 0x48b68fae

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    const v0, 0x48b6ad1e

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    if-eq v8, v12, :cond_36

    and-int/lit8 v0, v20, 0x40

    if-eqz v0, :cond_35

    invoke-virtual {v13, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_35

    goto :goto_1b

    :cond_35
    move v0, v14

    goto :goto_1c

    :cond_36
    :goto_1b
    const/4 v0, 0x1

    :goto_1c
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_37

    if-ne v1, v10, :cond_38

    :cond_37
    new-instance v1, LV1/f;

    const/16 v0, 0x12

    invoke-direct {v1, v9, v0}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v13, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_38
    move-object v0, v1

    check-cast v0, LD2/a;

    invoke-virtual {v13, v14}, LJ/p;->q(Z)V

    invoke-static {}, LE1/b;->H()Li0/f;

    move-result-object v16

    const/4 v1, 0x0

    const-string v2, "Back to Home"

    const-string v11, "This page has moved"

    const-string v3, "We couldn\'t find what you were looking for. It may have been removed or never existed."

    const/16 v18, 0xc36

    const/16 v19, 0x4

    move v4, v12

    move-object v12, v3

    move-object v3, v13

    const/4 v5, 0x0

    move-object v13, v1

    move v1, v14

    move-object v14, v2

    move-object v2, v15

    move-object v15, v0

    move-object/from16 v17, p3

    invoke-static/range {v11 .. v19}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    :goto_1d
    const v0, 0x48b6c029

    invoke-virtual {v3, v0}, LJ/p;->V(I)V

    if-eq v8, v4, :cond_3a

    and-int/lit8 v0, v20, 0x40

    if-eqz v0, :cond_39

    invoke-virtual {v3, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_39

    goto :goto_1e

    :cond_39
    move v14, v1

    goto :goto_1f

    :cond_3a
    :goto_1e
    const/4 v14, 0x1

    :goto_1f
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v14, :cond_3b

    if-ne v0, v10, :cond_3c

    :cond_3b
    new-instance v0, LV1/f;

    const/16 v4, 0x13

    invoke-direct {v0, v9, v4}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v3, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3c
    check-cast v0, LD2/a;

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    invoke-static {v0, v5, v3, v1}, LV1/C0;->d(LD2/a;LV/q;LJ/p;I)V

    const/16 v0, 0x24

    int-to-float v0, v0

    invoke-static {v2, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v3, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v0, 0x1

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    :goto_20
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_3d

    new-instance v7, LV1/s;

    const/4 v5, 0x2

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/s;-><init>(LV1/j4;LV1/S2;Lt/Z;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_3d
    return-void
.end method

.method public static final j(Lcom/ar/music/app/data/UserPlaylist;Ljava/util/List;JLV1/j4;LV1/S2;LJ/p;I)V
    .locals 27

    move-object/from16 v7, p0

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move-object/from16 v6, p6

    move/from16 v5, p7

    const v0, -0x5451b73d

    invoke-virtual {v6, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v5, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v5, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v6, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v6, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v5

    goto :goto_2

    :cond_2
    move v0, v5

    :goto_2
    and-int/lit8 v1, v5, 0x30

    move-object/from16 v4, p1

    if-nez v1, :cond_4

    invoke-virtual {v6, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x20

    goto :goto_3

    :cond_3
    const/16 v1, 0x10

    :goto_3
    or-int/2addr v0, v1

    :cond_4
    and-int/lit16 v1, v5, 0x180

    move-wide/from16 v14, p2

    if-nez v1, :cond_6

    invoke-virtual {v6, v14, v15}, LJ/p;->f(J)Z

    move-result v1

    if-eqz v1, :cond_5

    const/16 v1, 0x100

    goto :goto_4

    :cond_5
    const/16 v1, 0x80

    :goto_4
    or-int/2addr v0, v1

    :cond_6
    and-int/lit16 v1, v5, 0xc00

    if-nez v1, :cond_9

    and-int/lit16 v1, v5, 0x1000

    if-nez v1, :cond_7

    invoke-virtual {v6, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_5

    :cond_7
    invoke-virtual {v6, v8}, LJ/p;->i(Ljava/lang/Object;)Z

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
    and-int/lit16 v1, v5, 0x6000

    const v20, 0x8000

    if-nez v1, :cond_c

    and-int v1, v5, v20

    if-nez v1, :cond_a

    invoke-virtual {v6, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_7

    :cond_a
    invoke-virtual {v6, v9}, LJ/p;->i(Ljava/lang/Object;)Z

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
    move v1, v0

    and-int/lit16 v0, v1, 0x2493

    const/16 v10, 0x2492

    if-ne v0, v10, :cond_e

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_d

    goto :goto_9

    :cond_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move-object v7, v6

    goto/16 :goto_f

    :cond_e
    :goto_9
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v6, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v21, v0

    check-cast v21, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v6, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v22, v0

    check-cast v22, LW1/b;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v0

    const v10, 0x344916a6

    invoke-virtual {v6, v10}, LJ/p;->V(I)V

    invoke-virtual {v6, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    sget-object v13, LJ/l;->a:LJ/W;

    if-nez v0, :cond_f

    if-ne v10, v13, :cond_10

    :cond_f
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v10, LJ/W;->i:LJ/W;

    invoke-static {v0, v10}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v10

    invoke-virtual {v6, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object v0, v10

    check-cast v0, LJ/c0;

    const/4 v12, 0x0

    invoke-virtual {v6, v12}, LJ/p;->q(Z)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v11

    new-instance v10, LT1/p;

    const/4 v3, 0x3

    invoke-direct {v10, v3, v7}, LT1/p;-><init>(ILjava/lang/Object;)V

    const v3, 0x2b1f4b3b

    invoke-static {v3, v10, v6}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v10

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getDescription()Ljava/lang/String;

    move-result-object v16

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v17

    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    move-result v12

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v17

    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    move-result v2

    const/4 v14, 0x1

    if-ne v2, v14, :cond_11

    const-string v2, "track"

    goto :goto_a

    :cond_11
    const-string v2, "tracks"

    :goto_a
    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v15

    invoke-static {v15}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v15

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v12, " "

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " \u00b7 "

    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " \u00b7 On this device"

    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    new-instance v2, LV1/N0;

    invoke-direct {v2, v11, v9, v0}, LV1/N0;-><init>(Ljava/util/List;LV1/S2;LJ/c0;)V

    const v12, -0x468c0a7e

    invoke-static {v12, v2, v6}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const/4 v14, 0x0

    const/16 v19, 0x0

    const-string v12, "Playlist \u00b7 Made by you"

    const v23, 0xd86036

    move-object/from16 v24, v11

    move-object v11, v12

    move-object v12, v3

    move-object v3, v13

    move-object/from16 v13, v16

    const/16 v25, 0x1

    move-object/from16 v16, v19

    move-object/from16 v17, v2

    move-object/from16 v18, p6

    move/from16 v19, v23

    invoke-static/range {v10 .. v19}, Lp3/l;->h(LR/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    const v2, 0x3449b170

    invoke-virtual {v6, v2}, LJ/p;->V(I)V

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/high16 v15, 0x3f800000    # 1.0f

    sget-object v14, LV/n;->a:LV/n;

    const/16 v13, 0x16

    if-eqz v2, :cond_12

    const/16 v2, 0xc

    int-to-float v2, v2

    invoke-static {v14, v2, v6, v14, v15}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v10

    int-to-float v11, v13

    const/16 v12, 0x10

    int-to-float v12, v12

    new-instance v13, Lt/Z;

    invoke-direct {v13, v12, v2, v12, v2}, Lt/Z;-><init>(FFFF)V

    new-instance v12, LV1/O0;

    move-object/from16 v17, v0

    move-object v0, v12

    move/from16 v19, v1

    move-object/from16 v1, p0

    move-object/from16 v2, v22

    move-object/from16 v26, v3

    move-object/from16 v3, v21

    move-object/from16 v4, p5

    move-object/from16 v5, v17

    invoke-direct/range {v0 .. v5}, LV1/O0;-><init>(Lcom/ar/music/app/data/UserPlaylist;LW1/b;LW1/a;LV1/S2;LJ/c0;)V

    const v0, -0x47f91b11

    invoke-static {v0, v12, v6}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const v17, 0x301b6

    const/16 v18, 0x18

    move-object v12, v13

    const/16 v3, 0x16

    move v13, v1

    move-object v1, v14

    move v14, v2

    move v2, v15

    move-object v15, v0

    move-object/from16 v16, p6

    invoke-static/range {v10 .. v18}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_b
    const/4 v15, 0x0

    goto :goto_c

    :cond_12
    move/from16 v19, v1

    move-object/from16 v26, v3

    move v3, v13

    move-object v1, v14

    move v2, v15

    goto :goto_b

    :goto_c
    invoke-virtual {v6, v15}, LJ/p;->q(Z)V

    int-to-float v0, v3

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v6, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_13

    const v0, 0x54f87f24

    invoke-virtual {v6, v0}, LJ/p;->V(I)V

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v10

    const/16 v0, 0x1e

    int-to-float v11, v0

    const/16 v0, 0xa

    int-to-float v0, v0

    new-instance v12, Lt/Z;

    invoke-direct {v12, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    new-instance v13, LV1/O0;

    const/4 v14, 0x1

    move-object v0, v13

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, v24

    move-object/from16 v5, p0

    move-object v7, v6

    move v6, v14

    invoke-direct/range {v0 .. v6}, LV1/O0;-><init>(Ljava/lang/Object;Ljava/lang/Object;LV1/S2;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v0, 0xc2c25a6

    invoke-static {v0, v13, v7}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const v17, 0x301b6

    const/16 v18, 0x18

    move v1, v15

    move-object v15, v0

    move-object/from16 v16, p6

    invoke-static/range {v10 .. v18}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v7, v1}, LJ/p;->q(Z)V

    goto :goto_f

    :cond_13
    move-object v7, v6

    move v1, v15

    const v0, 0x55032d70

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    const v0, 0x344a8927

    invoke-virtual {v7, v0}, LJ/p;->V(I)V

    const v0, 0xe000

    and-int v0, v19, v0

    const/16 v2, 0x4000

    if-eq v0, v2, :cond_15

    and-int v0, v19, v20

    if-eqz v0, :cond_14

    invoke-virtual {v7, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    goto :goto_d

    :cond_14
    move v12, v1

    goto :goto_e

    :cond_15
    :goto_d
    move/from16 v12, v25

    :goto_e
    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v12, :cond_16

    move-object/from16 v2, v26

    if-ne v0, v2, :cond_17

    :cond_16
    new-instance v0, LV1/f;

    const/16 v2, 0x14

    invoke-direct {v0, v9, v2}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    move-object v14, v0

    check-cast v14, LD2/a;

    invoke-virtual {v7, v1}, LJ/p;->q(Z)V

    invoke-static {}, Landroid/support/v4/media/session/b;->P()Li0/f;

    move-result-object v15

    const/4 v12, 0x0

    const-string v13, "Find music"

    const-string v10, "This playlist is empty"

    const-string v11, "Find a song you like, open its menu and choose Add to playlist to drop it in here."

    const/16 v17, 0xc36

    const/16 v18, 0x4

    move-object/from16 v16, p6

    invoke-static/range {v10 .. v18}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    invoke-virtual {v7, v1}, LJ/p;->q(Z)V

    :goto_f
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v10

    if-eqz v10, :cond_18

    new-instance v11, LV1/G0;

    const/4 v12, 0x2

    move-object v0, v11

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-wide/from16 v3, p2

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    move v8, v12

    invoke-direct/range {v0 .. v8}, LV1/G0;-><init>(Ljava/lang/Object;Ljava/util/List;JLV1/j4;LV1/S2;II)V

    iput-object v11, v10, LJ/s0;->d:LD2/e;

    :cond_18
    return-void
.end method

.method public static final k(Ljava/lang/String;Ljava/lang/String;ZZLD2/c;LJ/p;II)V
    .locals 53

    move/from16 v3, p2

    move-object/from16 v5, p4

    move-object/from16 v0, p5

    move/from16 v4, p6

    sget-object v1, LV/n;->a:LV/n;

    const v2, 0x597f1245

    invoke-virtual {v0, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v4, 0x6

    if-nez v2, :cond_1

    move-object/from16 v2, p0

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v6, 0x4

    goto :goto_0

    :cond_0
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v4

    goto :goto_1

    :cond_1
    move-object/from16 v2, p0

    move v6, v4

    :goto_1
    and-int/lit8 v7, v4, 0x30

    move-object/from16 v8, p1

    if-nez v7, :cond_3

    invoke-virtual {v0, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x20

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v6, v7

    :cond_3
    and-int/lit16 v7, v4, 0x180

    const/16 v9, 0x100

    if-nez v7, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->h(Z)Z

    move-result v7

    if-eqz v7, :cond_4

    move v7, v9

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v6, v7

    :cond_5
    and-int/lit8 v7, p7, 0x8

    if-eqz v7, :cond_7

    or-int/lit16 v6, v6, 0xc00

    :cond_6
    move/from16 v10, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v10, v4, 0xc00

    if-nez v10, :cond_6

    move/from16 v10, p3

    invoke-virtual {v0, v10}, LJ/p;->h(Z)Z

    move-result v11

    if-eqz v11, :cond_8

    const/16 v11, 0x800

    goto :goto_4

    :cond_8
    const/16 v11, 0x400

    :goto_4
    or-int/2addr v6, v11

    :goto_5
    and-int/lit16 v11, v4, 0x6000

    const/16 v15, 0x4000

    if-nez v11, :cond_a

    invoke-virtual {v0, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    move v11, v15

    goto :goto_6

    :cond_9
    const/16 v11, 0x2000

    :goto_6
    or-int/2addr v6, v11

    :cond_a
    and-int/lit16 v11, v6, 0x2493

    const/16 v12, 0x2492

    if-ne v11, v12, :cond_c

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v11

    if-nez v11, :cond_b

    goto :goto_7

    :cond_b
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move v6, v3

    move v4, v10

    goto/16 :goto_11

    :cond_c
    :goto_7
    const/4 v14, 0x1

    if-eqz v7, :cond_d

    move/from16 v31, v14

    goto :goto_8

    :cond_d
    move/from16 v31, v10

    :goto_8
    sget-object v7, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    move-object v13, v7

    check-cast v13, LW1/a;

    sget-object v7, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    move-object v12, v7

    check-cast v12, LW1/b;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v10

    const/4 v11, 0x6

    int-to-float v7, v11

    const/4 v11, 0x0

    invoke-static {v10, v11, v7, v14}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v16

    const v7, -0x7cd66ad8

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    const v7, 0xe000

    and-int v10, v6, v7

    const/4 v11, 0x0

    if-ne v10, v15, :cond_e

    move v7, v14

    goto :goto_9

    :cond_e
    move v7, v11

    :goto_9
    and-int/lit16 v14, v6, 0x380

    if-ne v14, v9, :cond_f

    const/4 v9, 0x1

    goto :goto_a

    :cond_f
    move v9, v11

    :goto_a
    or-int/2addr v7, v9

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    sget-object v14, LJ/l;->a:LJ/W;

    if-nez v7, :cond_10

    if-ne v9, v14, :cond_11

    :cond_10
    new-instance v9, LV1/i0;

    const/4 v7, 0x1

    invoke-direct {v9, v5, v3, v7}, LV1/i0;-><init>(LD2/c;ZI)V

    invoke-virtual {v0, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object/from16 v20, v9

    check-cast v20, LD2/a;

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x6

    move/from16 v17, v31

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v7

    sget-object v9, LV/b;->n:LV/h;

    sget-object v15, Lt/i;->a:Lt/g0;

    const/16 v11, 0x30

    invoke-static {v15, v9, v0, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v9

    iget v11, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v0, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v18, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v18, v14

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v2, v0, LJ/p;->O:Z

    if-eqz v2, :cond_12

    invoke-virtual {v0, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_12
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_b
    sget-object v2, Lu0/j;->f:Lu0/h;

    invoke-static {v2, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v0, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v15, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v0, LJ/p;->O:Z

    if-nez v4, :cond_13

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v4, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_14

    :cond_13
    invoke-static {v11, v0, v11, v15}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v7}, Lt/f0;->c(F)LV/q;

    move-result-object v24

    const/16 v7, 0xc

    int-to-float v7, v7

    const/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v25, 0x0

    const/16 v29, 0xb

    move/from16 v27, v7

    invoke-static/range {v24 .. v29}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v7

    sget-object v8, Lt/i;->c:Lt/c;

    sget-object v11, LV/b;->p:LV/g;

    move/from16 p3, v10

    const/4 v10, 0x0

    invoke-static {v8, v11, v0, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    iget v11, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-eqz v3, :cond_15

    invoke-virtual {v0, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_15
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_c
    invoke-static {v2, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_16

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v3, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_17

    :cond_16
    invoke-static {v11, v0, v11, v15}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_17
    invoke-static {v4, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v3, v12, LW1/b;->k:LD0/J;

    sget-object v37, LI0/y;->i:LI0/y;

    const/16 v44, 0x0

    const/16 v45, 0x0

    const-wide/16 v33, 0x0

    const-wide/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    const v46, 0xfffffb

    move-object/from16 v32, v3

    invoke-static/range {v32 .. v46}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v26

    if-eqz v31, :cond_18

    iget-wide v7, v13, LW1/a;->b:J

    :goto_d
    move-wide/from16 v32, v7

    goto :goto_e

    :cond_18
    iget-wide v7, v13, LW1/a;->d:J

    goto :goto_d

    :goto_e
    and-int/lit8 v28, v6, 0xe

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/4 v7, 0x0

    const-wide/16 v10, 0x0

    move/from16 v8, p3

    const/4 v3, 0x0

    const/16 v17, 0x0

    move-object v3, v12

    move-object/from16 v12, v17

    move-object/from16 v47, v13

    move-object/from16 v13, v17

    move-object/from16 v49, v14

    move-object/from16 v48, v18

    move-object/from16 v14, v17

    const-wide/16 v17, 0x0

    move-object/from16 v50, v15

    move-wide/from16 v15, v17

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v29, 0x0

    const v30, 0xfffa

    move/from16 v35, v6

    move-object/from16 v6, p0

    move/from16 v51, v8

    move-object/from16 v52, v9

    move-wide/from16 v8, v32

    move-object/from16 v27, p5

    invoke-static/range {v6 .. v30}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const-wide/high16 v6, 0x4027000000000000L    # 11.5

    invoke-static {v6, v7}, Lp3/l;->L(D)J

    move-result-wide v11

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-object v8, v3, LW1/b;->k:LD0/J;

    const-wide/16 v9, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const-wide/16 v18, 0x0

    const v22, 0xfffffd

    invoke-static/range {v8 .. v22}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v26

    move-object/from16 v7, v47

    iget-wide v8, v7, LW1/a;->d:J

    shr-int/lit8 v3, v35, 0x3

    and-int/lit8 v28, v3, 0xe

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/4 v7, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v29, 0x0

    const v30, 0xfffa

    move-object/from16 v6, p1

    move-object/from16 v27, p5

    invoke-static/range {v6 .. v30}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    sget-object v6, LV/b;->d:LV/i;

    const/4 v7, 0x0

    invoke-static {v6, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v6

    iget v7, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v9, v0, LJ/p;->O:Z

    if-eqz v9, :cond_19

    move-object/from16 v9, v49

    invoke-virtual {v0, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_19
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_f
    invoke-static {v2, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v52

    invoke-static {v2, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v0, LJ/p;->O:Z

    if-nez v2, :cond_1a

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1b

    :cond_1a
    move-object/from16 v2, v50

    invoke-static {v7, v0, v7, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1b
    invoke-static {v4, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, -0x17882960

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    move/from16 v2, v51

    const/16 v1, 0x4000

    if-ne v2, v1, :cond_1c

    move v14, v3

    goto :goto_10

    :cond_1c
    const/4 v14, 0x0

    :goto_10
    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v14, :cond_1d

    move-object/from16 v2, v48

    if-ne v1, v2, :cond_1e

    :cond_1d
    new-instance v1, LI1/b;

    const/16 v2, 0x8

    invoke-direct {v1, v2, v5}, LI1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v0, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v1, LD2/c;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    const/4 v2, 0x6

    shr-int/lit8 v2, v35, 0x6

    and-int/lit8 v2, v2, 0xe

    const/4 v4, 0x0

    move/from16 v6, p2

    invoke-static {v6, v1, v4, v0, v2}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    move/from16 v4, v31

    :goto_11
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_1f

    new-instance v9, LV1/f3;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v5, p4

    move/from16 v6, p6

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LV1/f3;-><init>(Ljava/lang/String;Ljava/lang/String;ZZLD2/c;II)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_1f
    return-void
.end method

.method public static final l(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 57

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v13, p2

    move/from16 v12, p3

    const-string v0, "state"

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v14}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0xe5933fe

    invoke-virtual {v13, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v12, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v13, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v12

    goto :goto_1

    :cond_1
    move v0, v12

    :goto_1
    and-int/lit8 v1, v12, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v0, v0, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v9, v13

    goto/16 :goto_1a

    :cond_5
    :goto_3
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v13, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v13, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LW1/b;

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v8

    const v0, 0x7b9f55f6

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    iget-boolean v0, v15, LV1/j4;->u:Z

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    iget-object v2, v15, LV1/j4;->v:Ljava/lang/String;

    invoke-virtual {v13, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v1, v3

    iget-object v3, v15, LV1/j4;->h:Ljava/util/List;

    invoke-virtual {v13, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v9, LJ/l;->a:LJ/W;

    const/4 v10, 0x0

    if-nez v1, :cond_6

    if-ne v4, v9, :cond_a

    :cond_6
    if-eqz v2, :cond_9

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v4}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    goto :goto_4

    :cond_8
    move-object v3, v10

    :goto_4
    check-cast v3, Lcom/ar/music/app/data/UserProfile;

    move-object v4, v3

    goto :goto_5

    :cond_9
    move-object v4, v10

    :goto_5
    invoke-virtual {v13, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    move-object v11, v4

    check-cast v11, Lcom/ar/music/app/data/UserProfile;

    const/4 v5, 0x0

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9f6dbe

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LJ/W;->i:LJ/W;

    const-string v4, ""

    if-nez v1, :cond_b

    if-ne v2, v9, :cond_e

    :cond_b
    if-eqz v11, :cond_c

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_d

    :cond_c
    move-object v1, v4

    :cond_d
    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    move-object/from16 v16, v2

    check-cast v16, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9f7a5b

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_f

    if-ne v2, v9, :cond_12

    :cond_f
    if-eqz v11, :cond_10

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_11

    :cond_10
    move-object v1, v4

    :cond_11
    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    move-object/from16 v17, v2

    check-cast v17, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9f85f6

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_13

    if-ne v2, v9, :cond_16

    :cond_13
    if-eqz v11, :cond_14

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getBio()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_15

    :cond_14
    move-object v1, v4

    :cond_15
    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object/from16 v18, v2

    check-cast v18, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9f919b

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_17

    if-ne v2, v9, :cond_1a

    :cond_17
    if-eqz v11, :cond_18

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getLocation()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_19

    :cond_18
    move-object v1, v4

    :cond_19
    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    move-object/from16 v19, v2

    check-cast v19, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9f9dac

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v20, Lr2/t;->d:Lr2/t;

    if-nez v1, :cond_1b

    if-ne v2, v9, :cond_1e

    :cond_1b
    if-eqz v11, :cond_1c

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getGenres()Ljava/util/List;

    move-result-object v1

    if-nez v1, :cond_1d

    :cond_1c
    move-object/from16 v1, v20

    :cond_1d
    invoke-static {v1}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1e
    move-object/from16 v21, v2

    check-cast v21, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9fabeb

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_1f

    if-ne v2, v9, :cond_22

    :cond_1f
    if-eqz v11, :cond_20

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getFavoriteArtists()Ljava/util/List;

    move-result-object v1

    if-nez v1, :cond_21

    :cond_20
    move-object/from16 v1, v20

    :cond_21
    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_22
    move-object/from16 v20, v2

    check-cast v20, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9fba66

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_23

    if-ne v2, v9, :cond_24

    :cond_23
    invoke-static {v4, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_24
    move-object/from16 v22, v2

    check-cast v22, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9fc420

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_25

    if-ne v2, v9, :cond_28

    :cond_25
    if-eqz v11, :cond_26

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getThemeKey()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_27

    :cond_26
    const-string v1, "ember"

    :cond_27
    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_28
    move-object/from16 v23, v2

    check-cast v23, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9fd191

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_29

    if-ne v2, v9, :cond_2a

    :cond_29
    invoke-static {v10, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2a
    move-object v4, v2

    check-cast v4, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9fdd09

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2b

    if-ne v2, v9, :cond_2c

    :cond_2b
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {v13, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2c
    check-cast v2, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9fe73f

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_2d

    if-ne v10, v9, :cond_2f

    :cond_2d
    if-eqz v11, :cond_2e

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->isPrivate()Z

    move-result v1

    goto :goto_6

    :cond_2e
    move v1, v5

    :goto_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v10

    invoke-virtual {v13, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2f
    move-object/from16 v25, v10

    check-cast v25, LJ/c0;

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v1, 0x7b9ff469

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_30

    if-ne v10, v9, :cond_32

    :cond_30
    if-eqz v11, :cond_31

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getShowListeningHistory()Z

    move-result v1

    goto :goto_7

    :cond_31
    const/4 v1, 0x1

    :goto_7
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v10

    invoke-virtual {v13, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_32
    move-object/from16 v27, v10

    check-cast v27, LJ/c0;

    const/4 v1, 0x0

    invoke-virtual {v13, v1}, LJ/p;->q(Z)V

    const v1, 0x7ba002a7

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_33

    if-ne v10, v9, :cond_35

    :cond_33
    if-eqz v11, :cond_34

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getShowRecentlyPlayed()Z

    move-result v1

    goto :goto_8

    :cond_34
    const/4 v1, 0x1

    :goto_8
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v10

    invoke-virtual {v13, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_35
    move-object/from16 v28, v10

    check-cast v28, LJ/c0;

    const/4 v1, 0x0

    invoke-virtual {v13, v1}, LJ/p;->q(Z)V

    const v1, 0x7ba010c7

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_36

    if-ne v10, v9, :cond_38

    :cond_36
    if-eqz v11, :cond_37

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getShowProfilePicture()Z

    move-result v1

    goto :goto_9

    :cond_37
    const/4 v1, 0x1

    :goto_9
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v1, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v10

    invoke-virtual {v13, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_38
    move-object/from16 v29, v10

    check-cast v29, LJ/c0;

    const/4 v1, 0x0

    invoke-virtual {v13, v1}, LJ/p;->q(Z)V

    const v1, 0x7ba01e11

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v1, :cond_39

    if-ne v10, v9, :cond_3a

    :cond_39
    const/4 v10, 0x0

    goto :goto_a

    :cond_3a
    move-object v1, v10

    const/4 v10, 0x0

    goto :goto_b

    :goto_a
    invoke-static {v10, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v1

    invoke-virtual {v13, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_b
    check-cast v1, LJ/c0;

    const/4 v5, 0x0

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v5, 0x7ba028c9

    invoke-virtual {v13, v5}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v5

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v5, :cond_3b

    if-ne v10, v9, :cond_3c

    :cond_3b
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v5, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v10

    invoke-virtual {v13, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3c
    move-object/from16 v31, v10

    check-cast v31, LJ/c0;

    const/4 v5, 0x0

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    const v5, 0x7ba03269

    invoke-virtual {v13, v5}, LJ/p;->V(I)V

    invoke-virtual {v13, v0}, LJ/p;->h(Z)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_3d

    if-ne v5, v9, :cond_3e

    :cond_3d
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v3}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v5

    invoke-virtual {v13, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3e
    move-object v10, v5

    check-cast v10, LJ/c0;

    const/4 v5, 0x0

    invoke-virtual {v13, v5}, LJ/p;->q(Z)V

    new-instance v3, Lg/a;

    const/4 v0, 0x2

    invoke-direct {v3, v0}, Lg/a;-><init>(I)V

    const v0, 0x7ba046f7

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v13, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v26

    or-int v0, v0, v26

    invoke-virtual {v13, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v26

    or-int v0, v0, v26

    invoke-virtual {v13, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v26

    or-int v0, v0, v26

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v0, :cond_40

    if-ne v5, v9, :cond_3f

    goto :goto_c

    :cond_3f
    move-object/from16 v33, v1

    move-object/from16 v34, v2

    move-object/from16 v35, v3

    move-object v12, v4

    goto :goto_d

    :cond_40
    :goto_c
    new-instance v5, LV1/C3;

    const/16 v32, 0x0

    move-object v0, v5

    move-object/from16 v33, v1

    move-object/from16 v1, p1

    move-object/from16 v34, v2

    move-object v2, v4

    move-object/from16 v35, v3

    move-object/from16 v3, v34

    move-object v12, v4

    move-object/from16 v4, v33

    move-object v15, v5

    move/from16 v5, v32

    invoke-direct/range {v0 .. v5}, LV1/C3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v13, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v5, v15

    :goto_d
    check-cast v5, LD2/c;

    const/4 v0, 0x0

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    move-object/from16 v1, v35

    invoke-static {v1, v5, v13, v0}, Lp3/d;->N(Ld1/S;LD2/c;LJ/p;I)Ld/i;

    move-result-object v15

    const v0, 0x7ba0768f

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    invoke-virtual {v13, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v13, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_41

    if-ne v1, v9, :cond_42

    :cond_41
    new-instance v1, LV1/k3;

    const/4 v0, 0x1

    invoke-direct {v1, v14, v10, v12, v0}, LV1/k3;-><init>(LV1/S2;LJ/c0;LJ/c0;I)V

    invoke-virtual {v13, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_42
    move-object v2, v1

    check-cast v2, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    const v0, 0x7ba08483

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    invoke-virtual {v13, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_43

    if-ne v1, v9, :cond_44

    :cond_43
    new-instance v1, LV1/a;

    const/4 v0, 0x4

    invoke-direct {v1, v2, v0}, LV1/a;-><init>(LD2/a;I)V

    invoke-virtual {v13, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_44
    check-cast v1, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    const/4 v5, 0x1

    invoke-static {v0, v1, v13, v0, v5}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0, v13}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v0

    invoke-interface {v10}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v13}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v1

    sget-object v3, Lq2/y;->a:Lq2/y;

    const v4, 0x7ba0b9f5

    invoke-virtual {v13, v4}, LJ/p;->V(I)V

    invoke-virtual {v13, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v13, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v24

    or-int v4, v4, v24

    invoke-virtual {v13, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v24

    or-int v4, v4, v24

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_45

    if-ne v5, v9, :cond_46

    :cond_45
    new-instance v5, LV1/D3;

    invoke-direct {v5, v1, v0, v14}, LV1/D3;-><init>(LJ/c0;LJ/c0;LV1/S2;)V

    invoke-virtual {v13, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_46
    check-cast v5, LD2/c;

    const/4 v0, 0x0

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    invoke-static {v3, v5, v13}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    if-eqz v11, :cond_48

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_47

    goto :goto_f

    :cond_47
    :goto_e
    move-object/from16 v37, v0

    goto :goto_10

    :cond_48
    :goto_f
    const-string v0, "preview"

    goto :goto_e

    :goto_10
    invoke-interface/range {v17 .. v17}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lcom/ar/music/app/data/ProfileKt;->normalizeUsername(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_49

    const-string v0, "yourname"

    :cond_49
    move-object/from16 v38, v0

    invoke-interface/range {v16 .. v16}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_4a

    const-string v0, "Your name"

    :cond_4a
    move-object/from16 v39, v0

    invoke-interface/range {v18 .. v18}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v40

    invoke-interface/range {v19 .. v19}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v41

    invoke-interface/range {v34 .. v34}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4c

    :cond_4b
    const/16 v42, 0x0

    goto :goto_11

    :cond_4c
    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_4d

    if-eqz v11, :cond_4b

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getAvatarFile()Ljava/lang/String;

    move-result-object v0

    :cond_4d
    move-object/from16 v42, v0

    :goto_11
    invoke-interface/range {v23 .. v23}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v43, v0

    check-cast v43, Ljava/lang/String;

    invoke-interface/range {v21 .. v21}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lr2/l;->Y(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v44

    invoke-interface/range {v20 .. v20}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v45, v0

    check-cast v45, Ljava/util/List;

    invoke-interface/range {v25 .. v25}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v46

    invoke-interface/range {v27 .. v27}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v47

    invoke-interface/range {v28 .. v28}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v48

    invoke-interface/range {v29 .. v29}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v49

    if-eqz v11, :cond_4e

    invoke-virtual {v11}, Lcom/ar/music/app/data/UserProfile;->getCreatedAt()J

    move-result-wide v0

    :goto_12
    move-wide/from16 v50, v0

    goto :goto_13

    :cond_4e
    const-wide/16 v0, 0x0

    goto :goto_12

    :goto_13
    new-instance v24, Lcom/ar/music/app/data/UserProfile;

    move-object/from16 v36, v24

    const/16 v54, 0x4000

    const/16 v55, 0x0

    const-wide/16 v52, 0x0

    invoke-direct/range {v36 .. v55}, Lcom/ar/music/app/data/UserProfile;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZZJJILE2/g;)V

    invoke-interface/range {v23 .. v23}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lcom/ar/music/app/data/ProfileKt;->profileTheme(Ljava/lang/String;)Lcom/ar/music/app/data/ProfileTheme;

    move-result-object v30

    sget-object v0, LV/n;->a:LV/n;

    iget-wide v3, v6, LW1/a;->u:J

    sget-object v1, Lc0/p;->a:LI0/E;

    sget-object v5, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v5, v3, v4, v1}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v36

    const v1, 0x7ba23d75

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v9, :cond_4f

    new-instance v1, Ls/i;

    invoke-direct {v1}, Ls/i;-><init>()V

    invoke-virtual {v13, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4f
    move-object/from16 v37, v1

    check-cast v37, Ls/i;

    const/4 v1, 0x0

    invoke-virtual {v13, v1}, LJ/p;->q(Z)V

    const v1, 0x7ba244e3

    invoke-virtual {v13, v1}, LJ/p;->V(I)V

    invoke-virtual {v13, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_50

    if-ne v3, v9, :cond_51

    :cond_50
    new-instance v3, LV1/a;

    const/4 v1, 0x5

    invoke-direct {v3, v2, v1}, LV1/a;-><init>(LD2/a;I)V

    invoke-virtual {v13, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_51
    move-object/from16 v40, v3

    check-cast v40, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v13, v1}, LJ/p;->q(Z)V

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v41, 0x1c

    invoke-static/range {v36 .. v41}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v1

    invoke-static {v1}, Lt/b;->h(LV/q;)LV/q;

    move-result-object v1

    sget-object v3, LV/b;->h:LV/i;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v13, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v13, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v32, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v32 .. v32}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v32, v10

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v14, v13, LJ/p;->O:Z

    if-eqz v14, :cond_52

    invoke-virtual {v13, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_14

    :cond_52
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_14
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v13, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v13, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v13, LJ/p;->O:Z

    if-nez v5, :cond_53

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v5, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_54

    :cond_53
    invoke-static {v4, v13, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_54
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v13, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v1, 0x18

    if-eqz v8, :cond_55

    const/16 v3, 0x8

    int-to-float v3, v3

    goto :goto_15

    :cond_55
    int-to-float v3, v1

    :goto_15
    if-eqz v8, :cond_56

    const/16 v4, 0xa

    :goto_16
    int-to-float v4, v4

    goto :goto_17

    :cond_56
    const/16 v4, 0x1a

    goto :goto_16

    :goto_17
    invoke-static {v0, v3, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/16 v3, 0x334

    int-to-float v3, v3

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v0

    const v3, 0x3f75c28f    # 0.96f

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v36

    const v0, 0x79c205f4

    invoke-virtual {v13, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_57

    new-instance v0, Ls/i;

    invoke-direct {v0}, Ls/i;-><init>()V

    invoke-virtual {v13, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_57
    move-object/from16 v37, v0

    check-cast v37, Ls/i;

    const v0, 0x79c20d50

    const/4 v3, 0x0

    invoke-static {v13, v3, v0}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_58

    new-instance v0, LF1/e;

    const/4 v3, 0x5

    invoke-direct {v0, v3}, LF1/e;-><init>(I)V

    invoke-virtual {v13, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_58
    move-object/from16 v40, v0

    check-cast v40, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v41, 0x1c

    invoke-static/range {v36 .. v41}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v35

    if-eqz v8, :cond_59

    const/16 v0, 0x1c

    :goto_18
    int-to-float v0, v0

    move/from16 v36, v0

    const/4 v0, 0x0

    goto :goto_19

    :cond_59
    const/16 v0, 0x24

    goto :goto_18

    :goto_19
    int-to-float v0, v0

    new-instance v14, Lt/Z;

    invoke-direct {v14, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    int-to-float v10, v1

    new-instance v9, LV1/I3;

    move-object v0, v9

    move v1, v8

    move-object v3, v11

    move-object v4, v7

    const/4 v11, 0x1

    move-object v5, v6

    move-object/from16 v6, v30

    move-object/from16 v7, v24

    move-object/from16 v8, p1

    move-object/from16 v56, v9

    move-object v9, v15

    move-object/from16 v30, v32

    move/from16 v32, v10

    move-object v10, v12

    move v15, v11

    move-object/from16 v11, v34

    move-object/from16 v12, v16

    move-object/from16 v13, v17

    move-object/from16 v34, v14

    move-object/from16 v14, v18

    move-object/from16 v15, v19

    move-object/from16 v16, v23

    move-object/from16 v17, v21

    move-object/from16 v18, v33

    move-object/from16 v19, v20

    move-object/from16 v20, v22

    move-object/from16 v21, v25

    move-object/from16 v22, v27

    move-object/from16 v23, v28

    move-object/from16 v24, v29

    move-object/from16 v25, v31

    move-object/from16 v26, p0

    move-object/from16 v27, v30

    invoke-direct/range {v0 .. v27}, LV1/I3;-><init>(ZLD2/a;Lcom/ar/music/app/data/UserProfile;LW1/b;LW1/a;Lcom/ar/music/app/data/ProfileTheme;Lcom/ar/music/app/data/UserProfile;LV1/S2;Ld/i;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LV1/j4;LJ/c0;)V

    const v0, 0x5ca38ed5

    move-object/from16 v9, p2

    move-object/from16 v1, v56

    invoke-static {v0, v1, v9}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v8, 0x10

    const/4 v4, 0x0

    const v7, 0x30d80

    move-object/from16 v0, v35

    move/from16 v1, v36

    move-object/from16 v2, v34

    move/from16 v3, v32

    move-object/from16 v6, p2

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v9, v0}, LJ/p;->q(Z)V

    :goto_1a
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_5a

    new-instance v1, LV1/g;

    const/16 v2, 0x14

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v5, p3

    invoke-direct {v1, v3, v4, v5, v2}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_5a
    return-void
.end method

.method public static final m(Ljava/lang/String;Ljava/lang/String;LD2/c;Ljava/lang/String;LV/q;ZILjava/lang/String;Ljava/lang/String;LJ/p;II)V
    .locals 47

    move-object/from16 v14, p1

    move-object/from16 v9, p2

    move/from16 v8, p6

    move-object/from16 v5, p9

    move/from16 v2, p10

    move/from16 v1, p11

    const-string v0, "value"

    invoke-static {v0, v14}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "onValueChange"

    invoke-static {v0, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x6d84e98e

    invoke-virtual {v5, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v2, 0x6

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v5, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v2

    goto :goto_1

    :cond_1
    move-object/from16 v0, p0

    move v4, v2

    :goto_1
    and-int/lit8 v6, v2, 0x30

    if-nez v6, :cond_3

    invoke-virtual {v5, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v4, v6

    :cond_3
    and-int/lit16 v6, v2, 0x180

    if-nez v6, :cond_5

    invoke-virtual {v5, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const/16 v6, 0x100

    goto :goto_3

    :cond_4
    const/16 v6, 0x80

    :goto_3
    or-int/2addr v4, v6

    :cond_5
    and-int/lit16 v6, v2, 0xc00

    move-object/from16 v11, p3

    if-nez v6, :cond_7

    invoke-virtual {v5, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x800

    goto :goto_4

    :cond_6
    const/16 v6, 0x400

    :goto_4
    or-int/2addr v4, v6

    :cond_7
    or-int/lit16 v6, v4, 0x6000

    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_9

    const v6, 0x36000

    or-int/2addr v6, v4

    :cond_8
    move/from16 v4, p5

    goto :goto_6

    :cond_9
    const/high16 v4, 0x30000

    and-int/2addr v4, v2

    if-nez v4, :cond_8

    move/from16 v4, p5

    invoke-virtual {v5, v4}, LJ/p;->h(Z)Z

    move-result v10

    if-eqz v10, :cond_a

    const/high16 v10, 0x20000

    goto :goto_5

    :cond_a
    const/high16 v10, 0x10000

    :goto_5
    or-int/2addr v6, v10

    :goto_6
    const/high16 v10, 0x180000

    and-int/2addr v10, v2

    if-nez v10, :cond_c

    invoke-virtual {v5, v8}, LJ/p;->e(I)Z

    move-result v10

    if-eqz v10, :cond_b

    const/high16 v10, 0x100000

    goto :goto_7

    :cond_b
    const/high16 v10, 0x80000

    :goto_7
    or-int/2addr v6, v10

    :cond_c
    and-int/lit16 v10, v1, 0x80

    const/high16 v13, 0xc00000

    if-eqz v10, :cond_e

    or-int/2addr v6, v13

    :cond_d
    move-object/from16 v13, p7

    goto :goto_9

    :cond_e
    and-int/2addr v13, v2

    if-nez v13, :cond_d

    move-object/from16 v13, p7

    invoke-virtual {v5, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_f

    const/high16 v15, 0x800000

    goto :goto_8

    :cond_f
    const/high16 v15, 0x400000

    :goto_8
    or-int/2addr v6, v15

    :goto_9
    and-int/lit16 v15, v1, 0x100

    const/high16 v16, 0x6000000

    if-eqz v15, :cond_11

    or-int v6, v6, v16

    move-object/from16 v12, p8

    :cond_10
    :goto_a
    move/from16 v40, v6

    goto :goto_c

    :cond_11
    and-int v16, v2, v16

    move-object/from16 v12, p8

    if-nez v16, :cond_10

    invoke-virtual {v5, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_12

    const/high16 v16, 0x4000000

    goto :goto_b

    :cond_12
    const/high16 v16, 0x2000000

    :goto_b
    or-int v6, v6, v16

    goto :goto_a

    :goto_c
    const v6, 0x2492493

    and-int v6, v40, v6

    const v3, 0x2492492

    if-ne v6, v3, :cond_14

    invoke-virtual/range {p9 .. p9}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_13

    goto :goto_d

    :cond_13
    invoke-virtual/range {p9 .. p9}, LJ/p;->Q()V

    move v6, v4

    move-object v0, v5

    move-object v9, v12

    move-object v8, v13

    move-object/from16 v5, p4

    goto/16 :goto_1f

    :cond_14
    :goto_d
    sget-object v6, LV/n;->a:LV/n;

    if-eqz v7, :cond_15

    const/16 v41, 0x1

    goto :goto_e

    :cond_15
    move/from16 v41, v4

    :goto_e
    const/4 v4, 0x0

    if-eqz v10, :cond_16

    move-object/from16 v42, v4

    goto :goto_f

    :cond_16
    move-object/from16 v42, v13

    :goto_f
    if-eqz v15, :cond_17

    move-object/from16 v43, v4

    goto :goto_10

    :cond_17
    move-object/from16 v43, v12

    :goto_10
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v5, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v12, v4

    check-cast v12, LW1/a;

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v5, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, LW1/b;

    sget-object v4, Lt/i;->c:Lt/c;

    sget-object v7, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v4, v7, v5, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    iget v7, v5, LJ/p;->P:I

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v5, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v13

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    iget-boolean v0, v5, LJ/p;->O:Z

    if-eqz v0, :cond_18

    invoke-virtual {v5, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_11

    :cond_18
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_11
    sget-object v0, Lu0/j;->f:Lu0/h;

    invoke-static {v0, v5, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v5, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v15, Lu0/j;->g:Lu0/h;

    iget-boolean v1, v5, LJ/p;->O:Z

    if-nez v1, :cond_19

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    :cond_19
    invoke-static {v7, v5, v7, v15}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1a
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v5, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v6, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v7

    sget-object v13, LV/b;->n:LV/h;

    sget-object v2, Lt/i;->f:Lt/d;

    const/16 v9, 0x36

    invoke-static {v2, v13, v5, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v9, v5, LJ/p;->P:I

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v5, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    move-object/from16 p7, v13

    iget-boolean v13, v5, LJ/p;->O:Z

    if-eqz v13, :cond_1b

    invoke-virtual {v5, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_12

    :cond_1b
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_12
    invoke-static {v0, v5, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v5, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v5, LJ/p;->O:Z

    if-nez v2, :cond_1c

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v2, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1d

    :cond_1c
    invoke-static {v9, v5, v9, v15}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1d
    invoke-static {v1, v5, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v2, v10, LW1/b;->e:LD0/J;

    const/16 v7, 0xa

    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v19

    const-wide v16, 0x3fe6666666666666L    # 0.7

    invoke-static/range {v16 .. v17}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff7d

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v35

    iget-wide v7, v12, LW1/a;->c:J

    and-int/lit8 v37, v40, 0xe

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v16, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v38, 0x0

    const v39, 0xfffa

    move-object v2, v15

    move-object/from16 v15, p0

    move-wide/from16 v17, v7

    move-object/from16 v36, p9

    invoke-static/range {v15 .. v39}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, "/"

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v9, p6

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v15

    const/16 v7, 0x9

    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v19

    const/16 v28, 0x0

    const/16 v29, 0x0

    iget-object v7, v10, LW1/b;->e:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xfffffd

    move-object/from16 v16, v7

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v35

    const/16 v34, 0x0

    const/16 v37, 0x0

    const/16 v16, 0x0

    iget-wide v7, v12, LW1/a;->d:J

    move-wide/from16 v17, v7

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v38, 0x0

    const v39, 0xfffa

    move-object/from16 v36, p9

    invoke-static/range {v15 .. v39}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v7, 0x1

    invoke-virtual {v5, v7}, LJ/p;->q(Z)V

    const/4 v7, 0x5

    int-to-float v7, v7

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v6, v7, v5, v6, v8}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v7

    const/16 v8, 0xe

    int-to-float v11, v8

    invoke-static {v11}, Lx/e;->a(F)Lx/d;

    move-result-object v13

    invoke-static {v7, v13}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    iget-boolean v13, v12, LW1/a;->a:Z

    if-eqz v13, :cond_1e

    sget-wide v8, Lc0/u;->d:J

    const v13, 0x3d75c28f    # 0.06f

    :goto_13
    invoke-static {v13, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v8

    goto :goto_14

    :cond_1e
    sget-wide v8, Lc0/u;->d:J

    const v13, 0x3f1eb852    # 0.62f

    goto :goto_13

    :goto_14
    sget-object v13, Lc0/p;->a:LI0/E;

    invoke-static {v7, v8, v9, v13}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v7

    const/4 v8, 0x1

    int-to-float v9, v8

    invoke-static {v11}, Lx/e;->a(F)Lx/d;

    move-result-object v11

    iget-wide v13, v12, LW1/a;->f:J

    invoke-static {v7, v9, v13, v14, v11}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v7

    const/16 v9, 0xc

    int-to-float v9, v9

    const/16 v14, 0xb

    if-eqz v41, :cond_1f

    int-to-float v11, v14

    goto :goto_15

    :cond_1f
    const/16 v11, 0xa

    int-to-float v11, v11

    :goto_15
    invoke-static {v7, v9, v11}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v7

    if-eqz v41, :cond_20

    move-object/from16 v13, p7

    goto :goto_16

    :cond_20
    sget-object v13, LV/b;->m:LV/h;

    :goto_16
    sget-object v9, Lt/i;->a:Lt/g0;

    const/4 v11, 0x0

    invoke-static {v9, v13, v5, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v9

    iget v11, v5, LJ/p;->P:I

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v5, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    iget-boolean v15, v5, LJ/p;->O:Z

    if-eqz v15, :cond_21

    invoke-virtual {v5, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_17

    :cond_21
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_17
    invoke-static {v0, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v5, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v9, v5, LJ/p;->O:Z

    if-nez v9, :cond_22

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v9, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_23

    :cond_22
    invoke-static {v11, v5, v11, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_23
    invoke-static {v1, v5, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v7, -0x2e33bf94

    invoke-virtual {v5, v7}, LJ/p;->V(I)V

    if-eqz v42, :cond_24

    sget-object v20, LI0/y;->j:LI0/y;

    const/16 v27, 0x0

    const/16 v28, 0x0

    iget-object v15, v10, LW1/b;->j:LD0/J;

    const-wide/16 v16, 0x0

    const-wide/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    const v29, 0xfffffb

    invoke-static/range {v15 .. v29}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v35

    shr-int/lit8 v7, v40, 0x15

    const/16 v9, 0xe

    and-int/lit8 v37, v7, 0xe

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v16, 0x0

    iget-wide v8, v12, LW1/a;->h:J

    move-wide/from16 v17, v8

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v38, 0x0

    const v39, 0xfffa

    move-object/from16 v15, v42

    move-object/from16 v36, p9

    invoke-static/range {v15 .. v39}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v7, 0x2

    int-to-float v8, v7

    invoke-static {v6, v8}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v8

    invoke-static {v5, v8}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_18
    const/4 v8, 0x0

    goto :goto_19

    :cond_24
    const/4 v7, 0x2

    goto :goto_18

    :goto_19
    invoke-virtual {v5, v8}, LJ/p;->q(Z)V

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-static {v9}, Lt/f0;->c(F)LV/q;

    move-result-object v11

    sget-object v9, LV/b;->d:LV/i;

    invoke-static {v9, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v9

    iget v8, v5, LJ/p;->P:I

    invoke-virtual/range {p9 .. p9}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v5, v11}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v11

    invoke-virtual/range {p9 .. p9}, LJ/p;->Z()V

    iget-boolean v15, v5, LJ/p;->O:Z

    if-eqz v15, :cond_25

    invoke-virtual {v5, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_1a

    :cond_25
    invoke-virtual/range {p9 .. p9}, LJ/p;->i0()V

    :goto_1a
    invoke-static {v0, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v5, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v5, LJ/p;->O:Z

    if-nez v0, :cond_26

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v0, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_27

    :cond_26
    invoke-static {v8, v5, v8, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_27
    invoke-static {v1, v5, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v0, -0x503210bb

    invoke-virtual {v5, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_29

    const-wide/high16 v0, 0x402b000000000000L    # 13.5

    invoke-static {v0, v1}, Lp3/l;->L(D)J

    move-result-wide v18

    const/16 v27, 0x0

    const/16 v28, 0x0

    iget-object v15, v10, LW1/b;->k:LD0/J;

    const-wide/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    const v29, 0xfffffd

    invoke-static/range {v15 .. v29}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v35

    if-eqz v41, :cond_28

    const/16 v32, 0x1

    goto :goto_1b

    :cond_28
    move/from16 v32, v7

    :goto_1b
    shr-int/lit8 v0, v40, 0x9

    const/16 v1, 0xe

    and-int/lit8 v37, v0, 0xe

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v16, 0x0

    iget-wide v0, v12, LW1/a;->d:J

    move-wide/from16 v17, v0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x2

    const/16 v31, 0x0

    const/16 v38, 0x30

    const v39, 0xd7fa

    move-object/from16 v15, p3

    move-object/from16 v36, p9

    invoke-static/range {v15 .. v39}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_29
    const/4 v0, 0x0

    invoke-virtual {v5, v0}, LJ/p;->q(Z)V

    if-eqz v41, :cond_2a

    const/4 v9, 0x1

    goto :goto_1c

    :cond_2a
    const/4 v9, 0x4

    :goto_1c
    new-instance v8, LD0/J;

    const/16 v29, 0xe

    invoke-static/range {v29 .. v29}, Lp3/l;->M(I)J

    move-result-wide v18

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    iget-wide v1, v12, LW1/a;->b:J

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const v28, 0xfffffc

    move-object v15, v8

    move-wide/from16 v16, v1

    invoke-direct/range {v15 .. v28}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    new-instance v2, Lc0/S;

    iget-wide v3, v12, LW1/a;->h:J

    invoke-direct {v2, v3, v4}, Lc0/S;-><init>(J)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v6, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v16

    shr-int/lit8 v1, v40, 0x3

    and-int/lit8 v3, v1, 0xe

    or-int/lit16 v3, v3, 0x180

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v1, v3

    shl-int/lit8 v3, v40, 0x9

    const/high16 v4, 0xe000000

    and-int/2addr v3, v4

    or-int v17, v1, v3

    const/4 v13, 0x0

    move v1, v0

    const/4 v15, 0x0

    const/4 v3, 0x0

    const/4 v0, 0x1

    const/4 v4, 0x0

    const/4 v7, 0x0

    move-object v11, v6

    move-object v6, v7

    const/16 v18, 0x0

    move-object/from16 v44, v10

    move/from16 v10, v18

    const/16 v18, 0x0

    move-object/from16 v45, v11

    move-object/from16 v11, v18

    move-object/from16 v46, v12

    move-object/from16 v12, v18

    const/16 v18, 0x0

    const v19, 0xbcd8

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v20, v2

    move-object/from16 v2, v16

    move-object v5, v8

    move/from16 v21, v29

    move/from16 v8, v41

    move/from16 v22, v14

    move-object/from16 v14, v20

    move-object/from16 v16, p9

    invoke-static/range {v0 .. v19}, Ly/k;->a(Ljava/lang/String;LD2/c;LV/q;ZZLD0/J;Ly/a0;Ly/Z;ZIILC/r;LD2/c;Ls/i;Lc0/p;LD2/f;LJ/p;III)V

    move-object/from16 v0, p9

    const/4 v15, 0x1

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    const v1, 0x18c0d9fa

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    if-eqz v43, :cond_2b

    const/4 v1, 0x4

    int-to-float v1, v1

    move-object/from16 v13, v45

    invoke-static {v13, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v0, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v22 .. v22}, Lp3/l;->M(I)J

    move-result-wide v26

    const/16 v35, 0x0

    const/16 v36, 0x0

    move-object/from16 v4, v44

    iget-object v1, v4, LW1/b;->k:LD0/J;

    const-wide/16 v24, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const-wide/16 v33, 0x0

    const v37, 0xfffffd

    move-object/from16 v23, v1

    invoke-static/range {v23 .. v37}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    shr-int/lit8 v1, v40, 0x18

    and-int/lit8 v22, v1, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    move-object/from16 v4, v46

    iget-wide v2, v4, LW1/a;->d:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v25, v13

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0xfffa

    move-object/from16 v0, v43

    move-object/from16 v21, p9

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_1d
    move-object/from16 v0, p9

    const/4 v1, 0x0

    goto :goto_1e

    :cond_2b
    move-object/from16 v25, v45

    goto :goto_1d

    :goto_1e
    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move-object/from16 v5, v25

    move/from16 v6, v41

    move-object/from16 v8, v42

    move-object/from16 v9, v43

    :goto_1f
    invoke-virtual/range {p9 .. p9}, LJ/p;->u()LJ/s0;

    move-result-object v12

    if-eqz v12, :cond_2c

    new-instance v13, LV1/E3;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v7, p6

    move/from16 v10, p10

    move/from16 v11, p11

    invoke-direct/range {v0 .. v11}, LV1/E3;-><init>(Ljava/lang/String;Ljava/lang/String;LD2/c;Ljava/lang/String;LV/q;ZILjava/lang/String;Ljava/lang/String;II)V

    iput-object v13, v12, LJ/s0;->d:LD2/e;

    :cond_2c
    return-void
.end method

.method public static final n(Ljava/lang/String;)Z
    .locals 4

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v1, v2, :cond_2

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x80

    invoke-static {v2, v3}, LE2/l;->f(II)I

    move-result v3

    if-gez v3, :cond_1

    invoke-static {v2}, Ljava/lang/Character;->isLetter(C)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    const/4 v0, 0x1

    :cond_2
    return v0
.end method

.method public static final o(I)I
    .locals 3

    const/16 v0, 0x1fff

    if-ge p0, v0, :cond_0

    const p0, 0x3fffe

    goto :goto_0

    :cond_0
    const/16 v0, 0x7fff

    if-ge p0, v0, :cond_1

    const p0, 0xfffe

    goto :goto_0

    :cond_1
    const v0, 0xffff

    if-ge p0, v0, :cond_2

    const/16 p0, 0x7ffe

    goto :goto_0

    :cond_2
    const v0, 0x3ffff

    if-ge p0, v0, :cond_3

    const/16 p0, 0x1ffe

    :goto_0
    return p0

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t represent a size of "

    const-string v2, " in Constraints"

    invoke-static {v1, v2, p0}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final p(LV/q;F)LV/q;
    .locals 7

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v0, p1, v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v3, 0x0

    const v6, 0x1effb

    move-object v1, p0

    move v2, p1

    invoke-static/range {v1 .. v6}, Landroidx/compose/ui/graphics/a;->b(LV/q;FFLc0/P;ZI)LV/q;

    move-result-object p0

    :goto_0
    return-object p0
.end method

.method public static q(Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x7f

    if-gt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    :goto_0
    invoke-static {p0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    return-void
.end method

.method public static final r(I)I
    .locals 1

    const/16 v0, 0x1fff

    if-ge p0, v0, :cond_0

    const/16 p0, 0xd

    goto :goto_0

    :cond_0
    const/16 v0, 0x7fff

    if-ge p0, v0, :cond_1

    const/16 p0, 0xf

    goto :goto_0

    :cond_1
    const v0, 0xffff

    if-ge p0, v0, :cond_2

    const/16 p0, 0x10

    goto :goto_0

    :cond_2
    const v0, 0x3ffff

    if-ge p0, v0, :cond_3

    const/16 p0, 0x12

    goto :goto_0

    :cond_3
    const/16 p0, 0xff

    :goto_0
    return p0
.end method

.method public static final v(J)V
    .locals 0

    invoke-static {p0, p1}, Lp3/l;->U(J)Z

    move-result p0

    if-nez p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Cannot perform operation for Unspecified type."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static w(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final x(JJ)J
    .locals 3

    const/16 v0, 0x20

    shr-long v0, p2, v0

    long-to-int v0, v0

    invoke-static {p0, p1}, LP0/a;->j(J)I

    move-result v1

    invoke-static {p0, p1}, LP0/a;->h(J)I

    move-result v2

    invoke-static {v0, v1, v2}, LE1/b;->C(III)I

    move-result v0

    const-wide v1, 0xffffffffL

    and-long/2addr p2, v1

    long-to-int p2, p2

    invoke-static {p0, p1}, LP0/a;->i(J)I

    move-result p3

    invoke-static {p0, p1}, LP0/a;->g(J)I

    move-result p0

    invoke-static {p2, p3, p0}, LE1/b;->C(III)I

    move-result p0

    invoke-static {v0, p0}, Lp3/d;->f(II)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final y(JJ)J
    .locals 5

    invoke-static {p2, p3}, LP0/a;->j(J)I

    move-result v0

    invoke-static {p0, p1}, LP0/a;->j(J)I

    move-result v1

    invoke-static {p0, p1}, LP0/a;->h(J)I

    move-result v2

    invoke-static {v0, v1, v2}, LE1/b;->C(III)I

    move-result v0

    invoke-static {p2, p3}, LP0/a;->h(J)I

    move-result v1

    invoke-static {p0, p1}, LP0/a;->j(J)I

    move-result v2

    invoke-static {p0, p1}, LP0/a;->h(J)I

    move-result v3

    invoke-static {v1, v2, v3}, LE1/b;->C(III)I

    move-result v1

    invoke-static {p2, p3}, LP0/a;->i(J)I

    move-result v2

    invoke-static {p0, p1}, LP0/a;->i(J)I

    move-result v3

    invoke-static {p0, p1}, LP0/a;->g(J)I

    move-result v4

    invoke-static {v2, v3, v4}, LE1/b;->C(III)I

    move-result v2

    invoke-static {p2, p3}, LP0/a;->g(J)I

    move-result p2

    invoke-static {p0, p1}, LP0/a;->i(J)I

    move-result p3

    invoke-static {p0, p1}, LP0/a;->g(J)I

    move-result p0

    invoke-static {p2, p3, p0}, LE1/b;->C(III)I

    move-result p0

    invoke-static {v0, v1, v2, p0}, Lp3/l;->d(IIII)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final z(IJ)I
    .locals 1

    invoke-static {p1, p2}, LP0/a;->i(J)I

    move-result v0

    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result p1

    invoke-static {p0, v0, p1}, LE1/b;->C(III)I

    move-result p0

    return p0
.end method


# virtual methods
.method public abstract X(LT0/f;LT0/f;)V
.end method

.method public abstract Y(LT0/f;Ljava/lang/Thread;)V
.end method

.method public abstract s(LT0/g;LT0/c;LT0/c;)Z
.end method

.method public abstract t(LT0/g;Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public abstract u(LT0/g;LT0/f;LT0/f;)Z
.end method
