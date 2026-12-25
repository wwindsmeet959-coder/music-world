.class public abstract LG2/a;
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

.field public static j:Li0/f;

.field public static final synthetic k:I


# direct methods
.method public static final A(Lu0/D;)Lu0/m0;
    .locals 7

    iget-object p0, p0, Lu0/D;->y:LJ/t;

    iget-object p0, p0, LJ/t;->f:Ljava/lang/Object;

    check-cast p0, LV/p;

    iget v0, p0, LV/p;->g:I

    and-int/lit8 v0, v0, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    :goto_0
    if-eqz p0, :cond_8

    iget v0, p0, LV/p;->f:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_7

    move-object v0, p0

    move-object v2, v1

    :goto_1
    if-eqz v0, :cond_7

    instance-of v3, v0, Lu0/m0;

    if-eqz v3, :cond_0

    move-object v3, v0

    check-cast v3, Lu0/m0;

    invoke-interface {v3}, Lu0/m0;->j0()Z

    move-result v3

    if-eqz v3, :cond_6

    move-object v1, v0

    goto :goto_4

    :cond_0
    iget v3, v0, LV/p;->f:I

    and-int/lit8 v3, v3, 0x8

    if-eqz v3, :cond_6

    instance-of v3, v0, Lu0/n;

    if-eqz v3, :cond_6

    move-object v3, v0

    check-cast v3, Lu0/n;

    iget-object v3, v3, Lu0/n;->r:LV/p;

    const/4 v4, 0x0

    :goto_2
    const/4 v5, 0x1

    if-eqz v3, :cond_5

    iget v6, v3, LV/p;->f:I

    and-int/lit8 v6, v6, 0x8

    if-eqz v6, :cond_4

    add-int/lit8 v4, v4, 0x1

    if-ne v4, v5, :cond_1

    move-object v0, v3

    goto :goto_3

    :cond_1
    if-nez v2, :cond_2

    new-instance v2, LL/d;

    const/16 v5, 0x10

    new-array v5, v5, [LV/p;

    invoke-direct {v2, v5}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz v0, :cond_3

    invoke-virtual {v2, v0}, LL/d;->c(Ljava/lang/Object;)V

    move-object v0, v1

    :cond_3
    invoke-virtual {v2, v3}, LL/d;->c(Ljava/lang/Object;)V

    :cond_4
    :goto_3
    iget-object v3, v3, LV/p;->i:LV/p;

    goto :goto_2

    :cond_5
    if-ne v4, v5, :cond_6

    goto :goto_1

    :cond_6
    invoke-static {v2}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v0

    goto :goto_1

    :cond_7
    iget v0, p0, LV/p;->g:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_8

    iget-object p0, p0, LV/p;->i:LV/p;

    goto :goto_0

    :cond_8
    :goto_4
    check-cast v1, Lu0/m0;

    return-object v1
.end method

.method public static final B(LJ0/w;)LD0/g;
    .locals 3

    iget-object v0, p0, LJ0/w;->a:LD0/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-wide v1, p0, LJ0/w;->b:J

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result p0

    invoke-static {v1, v2}, LD0/I;->d(J)I

    move-result v1

    invoke-virtual {v0, p0, v1}, LD0/g;->c(II)LD0/g;

    move-result-object p0

    return-object p0
.end method

.method public static final C(LJ0/w;I)LD0/g;
    .locals 4

    iget-object v0, p0, LJ0/w;->a:LD0/g;

    iget-wide v1, p0, LJ0/w;->b:J

    invoke-static {v1, v2}, LD0/I;->d(J)I

    move-result v3

    invoke-static {v1, v2}, LD0/I;->d(J)I

    move-result v1

    add-int/2addr v1, p1

    iget-object p0, p0, LJ0/w;->a:LD0/g;

    iget-object p0, p0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    invoke-static {v1, p0}, Ljava/lang/Math;->min(II)I

    move-result p0

    invoke-virtual {v0, v3, p0}, LD0/g;->c(II)LD0/g;

    move-result-object p0

    return-object p0
.end method

.method public static final D(LJ0/w;I)LD0/g;
    .locals 3

    iget-object v0, p0, LJ0/w;->a:LD0/g;

    iget-wide v1, p0, LJ0/w;->b:J

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result p0

    sub-int/2addr p0, p1

    const/4 p1, 0x0

    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result p1

    invoke-virtual {v0, p0, p1}, LD0/g;->c(II)LD0/g;

    move-result-object p0

    return-object p0
.end method

.method public static E(J)I
    .locals 2

    const/16 v0, 0x20

    ushr-long v0, p0, v0

    xor-long/2addr p0, v0

    long-to-int p0, p0

    return p0
.end method

.method public static final F(Lo0/i;)Z
    .locals 5

    iget-object p0, p0, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lo0/s;

    iget v3, v3, Lo0/s;->i:I

    const/4 v4, 0x2

    invoke-static {v3, v4}, Lo0/q;->e(II)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x1

    :goto_1
    return v1
.end method

.method public static G(D)I
    .locals 2

    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_2

    const-wide v0, 0x41dfffffffc00000L    # 2.147483647E9

    cmpl-double v0, p0, v0

    if-lez v0, :cond_0

    const p0, 0x7fffffff

    goto :goto_0

    :cond_0
    const-wide/high16 v0, -0x3e20000000000000L    # -2.147483648E9

    cmpg-double v0, p0, v0

    if-gez v0, :cond_1

    const/high16 p0, -0x80000000

    goto :goto_0

    :cond_1
    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    move-result-wide p0

    long-to-int p0, p0

    :goto_0
    return p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Cannot round NaN value."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static H(F)I
    .locals 1

    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot round NaN value."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static I(D)J
    .locals 1

    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    move-result-wide p0

    return-wide p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Cannot round NaN value."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static J(JJ)J
    .locals 9

    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v0

    not-long v1, p0

    invoke-static {v1, v2}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v1

    add-int/2addr v1, v0

    invoke-static {p2, p3}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v0

    add-int/2addr v0, v1

    not-long v1, p2

    invoke-static {v1, v2}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result v1

    add-int/2addr v1, v0

    const/16 v0, 0x41

    if-le v1, v0, :cond_0

    mul-long/2addr p0, p2

    return-wide p0

    :cond_0
    xor-long v2, p0, p2

    const/16 v0, 0x3f

    ushr-long/2addr v2, v0

    const-wide v4, 0x7fffffffffffffffL

    add-long/2addr v2, v4

    const/16 v0, 0x40

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ge v1, v0, :cond_1

    move v0, v5

    goto :goto_0

    :cond_1
    move v0, v4

    :goto_0
    const-wide/16 v6, 0x0

    cmp-long v1, p0, v6

    if-gez v1, :cond_2

    move v6, v5

    goto :goto_1

    :cond_2
    move v6, v4

    :goto_1
    const-wide/high16 v7, -0x8000000000000000L

    cmp-long v7, p2, v7

    if-nez v7, :cond_3

    move v4, v5

    :cond_3
    and-int/2addr v4, v6

    or-int/2addr v0, v4

    if-eqz v0, :cond_4

    return-wide v2

    :cond_4
    mul-long v4, p0, p2

    if-eqz v1, :cond_6

    div-long p0, v4, p0

    cmp-long p0, p0, p2

    if-nez p0, :cond_5

    goto :goto_2

    :cond_5
    return-wide v2

    :cond_6
    :goto_2
    return-wide v4
.end method

.method public static final K(F)F
    .locals 2

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p0, v0, v1}, LE1/b;->B(FFF)F

    move-result p0

    mul-float v0, p0, p0

    const/high16 v1, 0x40000000    # 2.0f

    mul-float/2addr p0, v1

    const/high16 v1, 0x40400000    # 3.0f

    sub-float/2addr v1, p0

    mul-float/2addr v1, v0

    return v1
.end method

.method public static final L()V
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Size is unspecified"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final M(Ljava/util/ArrayList;)Ljava/util/List;
    .locals 2

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    goto :goto_0

    :cond_1
    sget-object p0, Lr2/t;->d:Lr2/t;

    :goto_0
    return-object p0
.end method

.method public static final N(Ljava/util/Map;)Ljava/util/Map;
    .locals 2

    invoke-interface {p0}, Ljava/util/Map;->size()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0, p0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0}, Lr2/l;->G(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map$Entry;

    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p0

    invoke-static {v0, p0}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object p0

    goto :goto_0

    :cond_1
    sget-object p0, Lr2/u;->d:Lr2/u;

    :goto_0
    return-object p0
.end method

.method public static final O(Ljava/lang/String;)Lq2/r;
    .locals 9

    const/16 v0, 0xa

    invoke-static {v0}, Lp3/d;->q(I)V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return-object v2

    :cond_0
    const/4 v3, 0x0

    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x30

    invoke-static {v4, v5}, LE2/l;->f(II)I

    move-result v5

    if-gez v5, :cond_2

    const/4 v5, 0x1

    if-eq v1, v5, :cond_1

    const/16 v6, 0x2b

    if-eq v4, v6, :cond_3

    :cond_1
    return-object v2

    :cond_2
    move v5, v3

    :cond_3
    const v4, 0x71c71c7

    move v6, v4

    :goto_0
    if-ge v5, v1, :cond_8

    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    move-result v7

    invoke-static {v7, v0}, Ljava/lang/Character;->digit(II)I

    move-result v7

    if-gez v7, :cond_4

    return-object v2

    :cond_4
    invoke-static {v3, v6}, Ljava/lang/Integer;->compareUnsigned(II)I

    move-result v8

    if-lez v8, :cond_6

    if-ne v6, v4, :cond_5

    const/4 v6, -0x1

    invoke-static {v6, v0}, Ljava/lang/Integer;->divideUnsigned(II)I

    move-result v6

    invoke-static {v3, v6}, Ljava/lang/Integer;->compareUnsigned(II)I

    move-result v8

    if-lez v8, :cond_6

    :cond_5
    return-object v2

    :cond_6
    mul-int/lit8 v3, v3, 0xa

    add-int/2addr v7, v3

    invoke-static {v7, v3}, Ljava/lang/Integer;->compareUnsigned(II)I

    move-result v3

    if-gez v3, :cond_7

    return-object v2

    :cond_7
    add-int/lit8 v5, v5, 0x1

    move v3, v7

    goto :goto_0

    :cond_8
    new-instance p0, Lq2/r;

    invoke-direct {p0, v3}, Lq2/r;-><init>(I)V

    return-object p0
.end method

.method public static final P(Ljava/lang/String;)Lq2/t;
    .locals 17

    move-object/from16 v0, p0

    const-string v1, "<this>"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v1, 0xa

    invoke-static {v1}, Lp3/d;->q(I)V

    invoke-virtual/range {p0 .. p0}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    const/4 v4, 0x0

    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x30

    invoke-static {v5, v6}, LE2/l;->f(II)I

    move-result v6

    if-gez v6, :cond_1

    const/4 v4, 0x1

    if-eq v2, v4, :cond_6

    const/16 v6, 0x2b

    if-eq v5, v6, :cond_1

    goto :goto_1

    :cond_1
    int-to-long v5, v1

    const-wide v7, 0x71c71c71c71c71cL

    const-wide/16 v9, 0x0

    move-wide v11, v7

    :goto_0
    if-ge v4, v2, :cond_5

    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    move-result v13

    invoke-static {v13, v1}, Ljava/lang/Character;->digit(II)I

    move-result v13

    if-gez v13, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {v9, v10, v11, v12}, Ljava/lang/Long;->compareUnsigned(JJ)I

    move-result v14

    if-lez v14, :cond_3

    cmp-long v11, v11, v7

    if-nez v11, :cond_6

    const-wide/16 v11, -0x1

    invoke-static {v11, v12, v5, v6}, Ljava/lang/Long;->divideUnsigned(JJ)J

    move-result-wide v11

    invoke-static {v9, v10, v11, v12}, Ljava/lang/Long;->compareUnsigned(JJ)I

    move-result v14

    if-lez v14, :cond_3

    goto :goto_1

    :cond_3
    mul-long/2addr v9, v5

    int-to-long v13, v13

    const-wide v15, 0xffffffffL

    and-long/2addr v13, v15

    add-long/2addr v13, v9

    invoke-static {v13, v14, v9, v10}, Ljava/lang/Long;->compareUnsigned(JJ)I

    move-result v9

    if-gez v9, :cond_4

    goto :goto_1

    :cond_4
    add-int/lit8 v4, v4, 0x1

    move-wide v9, v13

    goto :goto_0

    :cond_5
    new-instance v3, Lq2/t;

    invoke-direct {v3, v9, v10}, Lq2/t;-><init>(J)V

    :cond_6
    :goto_1
    return-object v3
.end method

.method public static final a(FF)J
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

.method public static final b(ZZFILD2/a;LJ/p;I)V
    .locals 49

    move/from16 v9, p0

    move/from16 v10, p2

    move-object/from16 v11, p4

    move-object/from16 v14, p5

    move/from16 v15, p6

    const-string v0, "onDone"

    invoke-static {v0, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x11608cd9

    invoke-virtual {v14, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v15, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v14, v9}, LJ/p;->h(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v15

    goto :goto_1

    :cond_1
    move v0, v15

    :goto_1
    and-int/lit8 v1, v15, 0x30

    move/from16 v8, p1

    if-nez v1, :cond_3

    invoke-virtual {v14, v8}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v15, 0x180

    if-nez v1, :cond_5

    invoke-virtual {v14, v10}, LJ/p;->d(F)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v15, 0xc00

    const/16 v3, 0x800

    move/from16 v7, p3

    if-nez v1, :cond_7

    invoke-virtual {v14, v7}, LJ/p;->e(I)Z

    move-result v1

    if-eqz v1, :cond_6

    move v1, v3

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v15, 0x6000

    const/16 v4, 0x4000

    if-nez v1, :cond_9

    invoke-virtual {v14, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    move v1, v4

    goto :goto_5

    :cond_8
    const/16 v1, 0x2000

    :goto_5
    or-int/2addr v0, v1

    :cond_9
    and-int/lit16 v1, v0, 0x2493

    const/16 v5, 0x2492

    if-ne v1, v5, :cond_b

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move-object v4, v14

    goto/16 :goto_20

    :cond_b
    :goto_6
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v14, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Landroid/content/Context;

    const v1, 0x4b278b7c    # 1.098022E7f

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    and-int/lit16 v1, v0, 0x1c00

    const/4 v5, 0x0

    const/4 v12, 0x1

    if-ne v1, v3, :cond_c

    move/from16 v17, v12

    goto :goto_7

    :cond_c
    move/from16 v17, v5

    :goto_7
    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v8, LJ/l;->a:LJ/W;

    if-nez v17, :cond_d

    if-ne v2, v8, :cond_e

    :cond_d
    const/4 v2, 0x0

    invoke-static {v2}, LJ/d;->L(F)LJ/f0;

    move-result-object v2

    invoke-virtual {v14, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    check-cast v2, LJ/f0;

    invoke-virtual {v14, v5}, LJ/p;->q(Z)V

    const v13, 0x4b27935a    # 1.0982234E7f

    invoke-virtual {v14, v13}, LJ/p;->V(I)V

    if-ne v1, v3, :cond_f

    move v1, v12

    goto :goto_8

    :cond_f
    move v1, v5

    :goto_8
    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_10

    if-ne v3, v8, :cond_11

    :cond_10
    new-array v3, v12, [Z

    aput-boolean v5, v3, v5

    invoke-virtual {v14, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    check-cast v3, [Z

    invoke-virtual {v14, v5}, LJ/p;->q(Z)V

    const/high16 v1, 0x3fc00000    # 1.5f

    const/high16 v13, 0x40800000    # 4.0f

    invoke-static {v10, v1, v13}, LE1/b;->B(FFF)F

    move-result v1

    const v13, 0x40d33333    # 6.6f

    div-float/2addr v13, v1

    const v12, 0x4b27b3d1    # 1.0990545E7f

    invoke-virtual {v14, v12}, LJ/p;->V(I)V

    invoke-virtual {v14, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    const v20, 0xe000

    and-int v5, v0, v20

    if-ne v5, v4, :cond_12

    const/4 v4, 0x1

    goto :goto_9

    :cond_12
    const/4 v4, 0x0

    :goto_9
    or-int/2addr v4, v12

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_13

    if-ne v5, v8, :cond_14

    :cond_13
    new-instance v5, LV1/Y0;

    const/4 v4, 0x1

    invoke-direct {v5, v3, v11, v4}, LV1/Y0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v14, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object v12, v5

    check-cast v12, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v14, v4}, LJ/p;->q(Z)V

    sget-object v4, LU1/m;->a:LJ/Y0;

    invoke-virtual {v14, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LU1/n;

    if-nez v9, :cond_15

    iget-object v5, v4, LU1/n;->b:LU1/o;

    sget-object v7, LU1/o;->g:LU1/o;

    if-eq v5, v7, :cond_15

    const/4 v5, 0x1

    goto :goto_a

    :cond_15
    const/4 v5, 0x0

    :goto_a
    iget v4, v4, LU1/n;->c:I

    const/4 v7, 0x0

    invoke-static {v4, v7, v14, v5}, LG2/a;->d(IILJ/p;Z)V

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const v5, 0x4b27dfa1    # 1.1001761E7f

    invoke-virtual {v14, v5}, LJ/p;->V(I)V

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v8, :cond_16

    new-instance v5, LG1/c;

    const/4 v7, 0x6

    invoke-direct {v5, v7}, LG1/c;-><init>(I)V

    invoke-virtual {v14, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    check-cast v5, LD2/c;

    const/4 v7, 0x0

    invoke-virtual {v14, v7}, LJ/p;->q(Z)V

    invoke-static {v4, v5, v14}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static/range {p0 .. p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const v7, 0x4b27eef3    # 1.1005683E7f

    invoke-virtual {v14, v7}, LJ/p;->V(I)V

    invoke-virtual {v14, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v14, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v20

    or-int v7, v7, v20

    and-int/lit8 v10, v0, 0xe

    move-object/from16 v20, v1

    const/4 v1, 0x4

    if-ne v10, v1, :cond_17

    const/4 v1, 0x1

    goto :goto_b

    :cond_17
    const/4 v1, 0x0

    :goto_b
    or-int/2addr v1, v7

    invoke-virtual {v14, v13}, LJ/p;->d(F)Z

    move-result v7

    or-int/2addr v1, v7

    and-int/lit8 v0, v0, 0x70

    const/16 v7, 0x20

    if-ne v0, v7, :cond_18

    const/4 v0, 0x1

    goto :goto_c

    :cond_18
    const/4 v0, 0x0

    :goto_c
    or-int/2addr v0, v1

    invoke-virtual {v14, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v14, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1a

    if-ne v1, v8, :cond_19

    goto :goto_d

    :cond_19
    move-object/from16 v38, v2

    move-object/from16 v39, v4

    move-object/from16 v40, v5

    move-object v11, v8

    move-object/from16 v37, v20

    goto :goto_e

    :cond_1a
    :goto_d
    new-instance v7, LV1/n1;

    const/16 v18, 0x0

    move-object v0, v7

    move-object/from16 v37, v20

    move-object v1, v2

    move-object/from16 v38, v2

    move-object v2, v3

    move/from16 v3, p0

    move-object/from16 v39, v4

    move v4, v13

    move-object/from16 v40, v5

    const/4 v13, 0x0

    move/from16 v5, p1

    move-object v13, v7

    move-object v7, v12

    move-object v11, v8

    move-object/from16 v8, v18

    invoke-direct/range {v0 .. v8}, LV1/n1;-><init>(LJ/f0;[ZZFZLandroid/content/Context;LD2/a;Lu2/d;)V

    invoke-virtual {v14, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v13

    :goto_e
    check-cast v1, LD2/e;

    const/4 v0, 0x0

    invoke-virtual {v14, v0}, LJ/p;->q(Z)V

    move-object/from16 v3, v37

    move-object/from16 v2, v39

    move-object/from16 v0, v40

    invoke-static {v0, v2, v3, v1, v14}, LJ/d;->i(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V

    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:LJ/z;

    invoke-virtual {v14, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/res/Configuration;

    iget v0, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    int-to-float v0, v0

    const/16 v1, 0x1f4

    int-to-float v1, v1

    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-gez v0, :cond_1b

    const/16 v0, 0x10e

    :goto_f
    int-to-float v0, v0

    goto :goto_10

    :cond_1b
    const/16 v0, 0x140

    goto :goto_f

    :goto_10
    sget-object v13, LV/n;->a:LV/n;

    sget-wide v1, Lc0/u;->b:J

    sget-object v8, Lc0/p;->a:LI0/E;

    sget-object v7, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v7, v1, v2, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->d:LV/i;

    const/4 v3, 0x0

    invoke-static {v2, v3}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v3, v14, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v14, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v5, v14, LJ/p;->O:Z

    if-eqz v5, :cond_1c

    invoke-virtual {v14, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_11

    :cond_1c
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_11
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v14, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v14, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    move-object/from16 v18, v8

    iget-boolean v8, v14, LJ/p;->O:Z

    if-nez v8, :cond_1d

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v20, v12

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v8, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_1e

    goto :goto_12

    :cond_1d
    move-object/from16 v20, v12

    :goto_12
    invoke-static {v3, v14, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1e
    sget-object v12, Lu0/j;->d:Lu0/h;

    invoke-static {v12, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    sget-object v1, Lq2/y;->a:Lq2/y;

    const v3, -0xf1674e2

    invoke-virtual {v14, v3}, LJ/p;->V(I)V

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v11, :cond_1f

    new-instance v3, LV1/p1;

    move-object/from16 v22, v8

    const/4 v8, 0x0

    const/4 v15, 0x2

    invoke-direct {v3, v15, v8}, Lw2/i;-><init>(ILu2/d;)V

    invoke-virtual {v14, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_13

    :cond_1f
    move-object/from16 v22, v8

    :goto_13
    check-cast v3, LD2/e;

    const/4 v8, 0x0

    invoke-virtual {v14, v8}, LJ/p;->q(Z)V

    invoke-static {v7, v1, v3}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v1

    const v3, -0xf164b46

    invoke-virtual {v14, v3}, LJ/p;->V(I)V

    const/4 v3, 0x4

    move-object/from16 v15, v38

    if-ne v10, v3, :cond_20

    const/4 v3, 0x1

    goto :goto_14

    :cond_20
    const/4 v3, 0x0

    :goto_14
    invoke-virtual {v14, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v3, v8

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v3, :cond_21

    if-ne v8, v11, :cond_22

    :cond_21
    new-instance v8, LV1/j1;

    const/4 v3, 0x0

    invoke-direct {v8, v9, v15, v3}, LV1/j1;-><init>(ZLJ/f0;I)V

    invoke-virtual {v14, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_22
    check-cast v8, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v14, v3}, LJ/p;->q(Z)V

    invoke-static {v1, v8}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v1

    sget-object v8, LV/b;->h:LV/i;

    move-object/from16 v16, v7

    invoke-static {v8, v3}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v7

    iget v3, v14, LJ/p;->P:I

    move/from16 v23, v10

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v14, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    move-object/from16 v24, v8

    iget-boolean v8, v14, LJ/p;->O:Z

    if-eqz v8, :cond_23

    invoke-virtual {v14, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_15

    :cond_23
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_15
    invoke-static {v5, v14, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v14, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v7, v14, LJ/p;->O:Z

    if-nez v7, :cond_24

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_25

    :cond_24
    invoke-static {v3, v14, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_25
    invoke-static {v12, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, 0x502b18b1

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    if-nez v9, :cond_28

    const v1, 0x502b2005

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    invoke-virtual {v14, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_26

    if-ne v3, v11, :cond_27

    :cond_26
    new-instance v3, LG1/j;

    const/4 v1, 0x2

    invoke-direct {v3, v1, v15}, LG1/j;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v14, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_27
    check-cast v3, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    invoke-static {v3, v14, v1}, LG2/a;->c(LD2/a;LJ/p;I)V

    goto :goto_16

    :cond_28
    const/4 v1, 0x0

    :goto_16
    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    invoke-static {v13, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v0

    move-object/from16 v8, v24

    invoke-static {v8, v1}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v1, v14, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v14, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v10, v14, LJ/p;->O:Z

    if-eqz v10, :cond_29

    invoke-virtual {v14, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_17

    :cond_29
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_17
    invoke-static {v5, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v14, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v14, LJ/p;->O:Z

    if-nez v3, :cond_2a

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v3, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2b

    :cond_2a
    invoke-static {v1, v14, v1, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2b
    invoke-static {v12, v14, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {p5 .. p5}, Lf/b;->l(LJ/p;)Lh0/b;

    move-result-object v0

    sget-object v7, Ls0/i;->b:Ls0/L;

    const v1, -0x691d73ee

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    invoke-virtual {v14, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    move/from16 v10, v23

    const/4 v3, 0x4

    if-ne v10, v3, :cond_2c

    const/4 v3, 0x1

    goto :goto_18

    :cond_2c
    const/4 v3, 0x0

    :goto_18
    or-int/2addr v1, v3

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_2d

    if-ne v3, v11, :cond_2e

    :cond_2d
    new-instance v3, LV1/j1;

    invoke-direct {v3, v15, v9}, LV1/j1;-><init>(LJ/f0;Z)V

    invoke-virtual {v14, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2e
    check-cast v3, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    move-object/from16 v1, v16

    invoke-static {v1, v3}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v3

    const/16 v16, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x6030

    move-object/from16 v27, v1

    move-object/from16 v1, v24

    move-object/from16 v41, v2

    move-object v2, v3

    move-object/from16 v3, v25

    move-object/from16 v42, v4

    move-object v4, v7

    move-object v7, v5

    move/from16 v5, v16

    move-object/from16 v43, v6

    move-object/from16 v6, v23

    move-object/from16 v45, v7

    move-object/from16 v44, v27

    move-object/from16 v7, p5

    move-object/from16 v47, v8

    move-object/from16 v16, v12

    move-object/from16 v46, v18

    move-object/from16 v12, v22

    move/from16 v8, v26

    invoke-static/range {v0 .. v8}, Lf/b;->a(Lh0/b;Ljava/lang/String;LV/q;LV/d;Ls0/j;FLc0/l;LJ/p;I)V

    const v0, -0x691d47be

    invoke-virtual {v14, v0}, LJ/p;->V(I)V

    const/4 v0, 0x6

    if-nez v9, :cond_31

    const v1, -0x691d3ef9

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    invoke-virtual {v14, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2f

    if-ne v2, v11, :cond_30

    :cond_2f
    new-instance v2, LI1/b;

    const/4 v1, 0x5

    invoke-direct {v2, v1, v15}, LI1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v14, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_30
    check-cast v2, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    move-object/from16 v3, v44

    invoke-static {v3, v2, v14, v0}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    goto :goto_19

    :cond_31
    const/4 v1, 0x0

    :goto_19
    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    const/4 v1, 0x1

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    sget-object v2, LV/b;->k:LV/i;

    invoke-virtual {v12, v13, v2}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v2

    new-instance v3, Lt/M;

    const/4 v4, 0x3

    const/4 v5, 0x4

    invoke-direct {v3, v4, v5}, Lt/M;-><init>(II)V

    invoke-static {v2, v3}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v22

    const/16 v2, 0x60

    int-to-float v2, v2

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v23, 0x0

    const/16 v27, 0x7

    move/from16 v26, v2

    invoke-static/range {v22 .. v27}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v2

    const v3, 0x502c2c74

    invoke-virtual {v14, v3}, LJ/p;->V(I)V

    const/4 v3, 0x4

    if-ne v10, v3, :cond_32

    move v5, v1

    goto :goto_1a

    :cond_32
    const/4 v5, 0x0

    :goto_1a
    invoke-virtual {v14, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v5

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_33

    if-ne v5, v11, :cond_34

    :cond_33
    new-instance v5, LV1/j1;

    const/4 v3, 0x2

    invoke-direct {v5, v9, v15, v3}, LV1/j1;-><init>(ZLJ/f0;I)V

    invoke-virtual {v14, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_34
    check-cast v5, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v14, v3}, LJ/p;->q(Z)V

    invoke-static {v2, v5}, Landroidx/compose/ui/graphics/a;->a(LV/q;LD2/c;)LV/q;

    move-result-object v2

    sget-object v5, LV/b;->q:LV/g;

    sget-object v6, Lt/i;->c:Lt/c;

    const/16 v7, 0x30

    invoke-static {v6, v5, v14, v7}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v6, v14, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v14, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v8, v14, LJ/p;->O:Z

    if-eqz v8, :cond_35

    move-object/from16 v8, v43

    invoke-virtual {v14, v8}, LJ/p;->m(LD2/a;)V

    :goto_1b
    move-object/from16 v10, v45

    goto :goto_1c

    :cond_35
    move-object/from16 v8, v43

    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    goto :goto_1b

    :goto_1c
    invoke-static {v10, v14, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v5, v41

    invoke-static {v5, v14, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v7, v14, LJ/p;->O:Z

    if-nez v7, :cond_36

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v7, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_37

    :cond_36
    move-object/from16 v7, v42

    goto :goto_1d

    :cond_37
    move-object/from16 v6, v16

    move-object/from16 v7, v42

    goto :goto_1e

    :goto_1d
    invoke-static {v6, v14, v6, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v6, v16

    :goto_1e
    invoke-static {v6, v14, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const-wide v37, 0xffe8e8ecL

    invoke-static/range {v37 .. v38}, Lc0/p;->d(J)J

    move-result-wide v15

    const/16 v2, 0x18

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v21

    sget-object v19, LI0/y;->j:LI0/y;

    const/16 v2, 0x9

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v39

    new-instance v11, LO0/g;

    invoke-direct {v11, v4}, LO0/g;-><init>(I)V

    const/16 v32, 0x0

    const v34, 0xc30d86

    const-string v17, "AR MUSIC"

    move-object v3, v6

    move-object/from16 v48, v12

    move-object/from16 v6, v20

    move-object/from16 v12, v17

    const/16 v17, 0x0

    move-object v1, v13

    move-object/from16 v13, v17

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x0

    const v36, 0x1fd52

    move-object v4, v14

    move-wide v14, v15

    move-wide/from16 v16, v21

    move-wide/from16 v21, v39

    move-object/from16 v24, v11

    move-object/from16 v33, p5

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    int-to-float v0, v0

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v4, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const-wide v11, 0xff8b8d96L

    invoke-static {v11, v12}, Lc0/p;->d(J)J

    move-result-wide v14

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v16

    sget-object v0, LI0/y;->i:LI0/y;

    const-wide v11, 0x3ff999999999999aL    # 1.6

    invoke-static {v11, v12}, Lp3/l;->L(D)J

    move-result-wide v21

    new-instance v2, LO0/g;

    const/4 v11, 0x3

    invoke-direct {v2, v11}, LO0/g;-><init>(I)V

    const/16 v32, 0x0

    const v34, 0xc30d86

    const-string v12, "AMOLED \u00b7 LIQUID GLASS"

    const/4 v13, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x0

    const v36, 0x1fd52

    move-object/from16 v19, v0

    move-object/from16 v24, v2

    move-object/from16 v33, p5

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x1

    invoke-virtual {v4, v2}, LJ/p;->q(Z)V

    invoke-virtual {v4, v2}, LJ/p;->q(Z)V

    sget-object v2, LV/b;->f:LV/i;

    move-object/from16 v11, v48

    invoke-virtual {v11, v1, v2}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v1

    new-instance v2, Lt/M;

    const/4 v11, 0x5

    const/4 v12, 0x3

    invoke-direct {v2, v12, v11}, Lt/M;-><init>(II)V

    invoke-static {v1, v2}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v13

    const/16 v1, 0xe

    int-to-float v1, v1

    const/4 v14, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x9

    move v15, v1

    move/from16 v16, v1

    invoke-static/range {v13 .. v18}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v1

    sget-object v2, Lx/e;->a:Lx/d;

    invoke-static {v1, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    sget-wide v11, Lc0/u;->d:J

    const v13, 0x3dcccccd    # 0.1f

    invoke-static {v13, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v13

    move-object/from16 v15, v46

    invoke-static {v1, v13, v14, v15}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    const/4 v13, 0x1

    int-to-float v14, v13

    const v13, 0x3e75c28f    # 0.24f

    invoke-static {v13, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v11

    invoke-static {v1, v14, v11, v12, v2}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v22

    new-instance v1, LB0/f;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LB0/f;-><init>(I)V

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v27, 0x3

    move-object/from16 v25, v1

    move-object/from16 v26, v6

    invoke-static/range {v22 .. v27}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v1

    const/16 v6, 0x12

    int-to-float v6, v6

    const/16 v11, 0xa

    int-to-float v11, v11

    invoke-static {v1, v6, v11}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    move-object/from16 v6, v47

    invoke-static {v6, v2}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v6, v4, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v4, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v12, v4, LJ/p;->O:Z

    if-eqz v12, :cond_38

    invoke-virtual {v4, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_1f

    :cond_38
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_1f
    invoke-static {v10, v4, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v5, v4, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v4, LJ/p;->O:Z

    if-nez v2, :cond_39

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3a

    :cond_39
    invoke-static {v6, v4, v6, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_3a
    invoke-static {v3, v4, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {v37 .. v38}, Lc0/p;->d(J)J

    move-result-wide v14

    const/16 v1, 0xd

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v16

    const-wide/high16 v1, 0x3fe0000000000000L    # 0.5

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v21

    const/16 v32, 0x0

    const v34, 0xc30d86

    const-string v12, "Skip"

    const/4 v13, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x0

    const v36, 0x1ff52

    move-object/from16 v19, v0

    move-object/from16 v33, p5

    invoke-static/range {v12 .. v36}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    invoke-virtual {v4, v0}, LJ/p;->q(Z)V

    invoke-virtual {v4, v0}, LJ/p;->q(Z)V

    :goto_20
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_3b

    new-instance v8, LV1/k1;

    move-object v0, v8

    move/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, LV1/k1;-><init>(ZZFILD2/a;I)V

    iput-object v8, v7, LJ/s0;->d:LD2/e;

    :cond_3b
    return-void
.end method

.method public static final c(LD2/a;LJ/p;I)V
    .locals 4

    const v0, -0x2bb04389

    invoke-virtual {p1, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p2, 0x6

    const/4 v1, 0x2

    const/4 v2, 0x4

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p2

    goto :goto_1

    :cond_1
    move v0, p2

    :goto_1
    and-int/lit8 v3, v0, 0x3

    if-ne v3, v1, :cond_3

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_4

    :cond_3
    :goto_2
    const v1, 0x2f14e463

    invoke-virtual {p1, v1}, LJ/p;->V(I)V

    and-int/lit8 v0, v0, 0xe

    const/4 v1, 0x0

    if-ne v0, v2, :cond_4

    const/4 v0, 0x1

    goto :goto_3

    :cond_4
    move v0, v1

    :goto_3
    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_5

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v2, v0, :cond_6

    :cond_5
    new-instance v2, LI1/b;

    const/4 v0, 0x4

    invoke-direct {v2, v0, p0}, LI1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    check-cast v2, LD2/c;

    invoke-virtual {p1, v1}, LJ/p;->q(Z)V

    sget-object v0, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    const/4 v1, 0x6

    invoke-static {v0, v2, p1, v1}, Le1/f;->a(LV/q;LD2/c;LJ/p;I)V

    :goto_4
    invoke-virtual {p1}, LJ/p;->u()LJ/s0;

    move-result-object p1

    if-eqz p1, :cond_7

    new-instance v0, LV1/b;

    const/4 v1, 0x2

    invoke-direct {v0, p2, v1, p0}, LV1/b;-><init>(IILD2/a;)V

    iput-object v0, p1, LJ/s0;->d:LD2/e;

    :cond_7
    return-void
.end method

.method public static final d(IILJ/p;Z)V
    .locals 10

    const v0, -0x57539f81

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p1, 0x6

    const/4 v1, 0x4

    if-nez v0, :cond_1

    invoke-virtual {p2, p3}, LJ/p;->h(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p1

    goto :goto_1

    :cond_1
    move v0, p1

    :goto_1
    and-int/lit8 v2, p1, 0x30

    const/16 v3, 0x20

    if-nez v2, :cond_3

    invoke-virtual {p2, p0}, LJ/p;->e(I)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v3

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit8 v2, v0, 0x13

    const/16 v4, 0x12

    if-ne v2, v4, :cond_5

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_6

    :cond_5
    :goto_3
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {p2, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    invoke-static {v2, p2}, LW1/c;->b(Landroid/content/Context;LJ/p;)Landroid/app/Activity;

    move-result-object v4

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const v7, -0x56c49522

    invoke-virtual {p2, v7}, LJ/p;->V(I)V

    and-int/lit8 v7, v0, 0xe

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-ne v7, v1, :cond_6

    move v1, v9

    goto :goto_4

    :cond_6
    move v1, v8

    :goto_4
    invoke-virtual {p2, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v1, v7

    invoke-virtual {p2, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v1, v7

    and-int/lit8 v0, v0, 0x70

    if-ne v0, v3, :cond_7

    goto :goto_5

    :cond_7
    move v9, v8

    :goto_5
    or-int v0, v1, v9

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_8

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v1, v0, :cond_9

    :cond_8
    new-instance v1, LV1/l1;

    invoke-direct {v1, p3, v4, v2, p0}, LV1/l1;-><init>(ZLandroid/app/Activity;Landroid/content/Context;I)V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    check-cast v1, LD2/c;

    invoke-virtual {p2, v8}, LJ/p;->q(Z)V

    invoke-static {v5, v4, v6, v1, p2}, LJ/d;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/c;LJ/p;)V

    :goto_6
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_a

    new-instance v0, LV1/m1;

    invoke-direct {v0, p3, p0, p1}, LV1/m1;-><init>(ZII)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_a
    return-void
.end method

.method public static final e(Lu0/D;Z)LB0/n;
    .locals 8

    iget-object v0, p0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->f:Ljava/lang/Object;

    check-cast v0, LV/p;

    iget v1, v0, LV/p;->g:I

    and-int/lit8 v1, v1, 0x8

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    :goto_0
    if-eqz v0, :cond_8

    iget v1, v0, LV/p;->f:I

    and-int/lit8 v1, v1, 0x8

    if-eqz v1, :cond_7

    move-object v1, v0

    move-object v3, v2

    :goto_1
    if-eqz v1, :cond_7

    instance-of v4, v1, Lu0/m0;

    if-eqz v4, :cond_0

    move-object v2, v1

    goto :goto_4

    :cond_0
    iget v4, v1, LV/p;->f:I

    and-int/lit8 v4, v4, 0x8

    if-eqz v4, :cond_6

    instance-of v4, v1, Lu0/n;

    if-eqz v4, :cond_6

    move-object v4, v1

    check-cast v4, Lu0/n;

    iget-object v4, v4, Lu0/n;->r:LV/p;

    const/4 v5, 0x0

    :goto_2
    const/4 v6, 0x1

    if-eqz v4, :cond_5

    iget v7, v4, LV/p;->f:I

    and-int/lit8 v7, v7, 0x8

    if-eqz v7, :cond_4

    add-int/lit8 v5, v5, 0x1

    if-ne v5, v6, :cond_1

    move-object v1, v4

    goto :goto_3

    :cond_1
    if-nez v3, :cond_2

    new-instance v3, LL/d;

    const/16 v6, 0x10

    new-array v6, v6, [LV/p;

    invoke-direct {v3, v6}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {v3, v1}, LL/d;->c(Ljava/lang/Object;)V

    move-object v1, v2

    :cond_3
    invoke-virtual {v3, v4}, LL/d;->c(Ljava/lang/Object;)V

    :cond_4
    :goto_3
    iget-object v4, v4, LV/p;->i:LV/p;

    goto :goto_2

    :cond_5
    if-ne v5, v6, :cond_6

    goto :goto_1

    :cond_6
    invoke-static {v3}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v1

    goto :goto_1

    :cond_7
    iget v1, v0, LV/p;->g:I

    and-int/lit8 v1, v1, 0x8

    if-eqz v1, :cond_8

    iget-object v0, v0, LV/p;->i:LV/p;

    goto :goto_0

    :cond_8
    :goto_4
    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v2, Lu0/m0;

    check-cast v2, LV/p;

    iget-object v0, v2, LV/p;->d:LV/p;

    invoke-virtual {p0}, Lu0/D;->o()LB0/i;

    move-result-object v1

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    new-instance v2, LB0/n;

    invoke-direct {v2, v0, p1, p0, v1}, LB0/n;-><init>(LV/p;ZLu0/D;LB0/i;)V

    return-object v2
.end method

.method public static final f(Lo0/A;Lw2/a;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p1, LC/v;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LC/v;

    iget v1, v0, LC/v;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LC/v;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, LC/v;

    invoke-direct {v0, p1}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p1, v0, LC/v;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LC/v;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LC/v;->d:Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :goto_1
    sget-object p1, Lo0/j;->e:Lo0/j;

    iput-object p0, v0, LC/v;->d:Lo0/A;

    iput v3, v0, LC/v;->f:I

    invoke-virtual {p0, p1, v0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_4

    :cond_3
    :goto_2
    check-cast p1, Lo0/i;

    iget-object v2, p1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_3
    if-ge v5, v4, :cond_5

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lo0/s;

    invoke-static {v6}, Lo0/q;->a(Lo0/s;)Z

    move-result v6

    if-nez v6, :cond_4

    goto :goto_1

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_5
    move-object v1, p1

    :goto_4
    return-object v1
.end method

.method public static final g(ILjava/lang/String;)V
    .locals 2

    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x2d

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Expected \'-\' (hyphen) at index 8, but was "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/String;->charAt(I)C

    move-result p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final h(ILjava/util/List;)V
    .locals 3

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-ltz p0, :cond_0

    if-ge p0, p1, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Index "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " is out of bounds. The list has "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " elements."

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final i(Ljava/util/List;II)V
    .locals 2

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    if-gt p1, p2, :cond_2

    if-ltz p1, :cond_1

    if-gt p2, p0, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "toIndex ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ") is more than than the list size ("

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p0, 0x29

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    const-string p2, "fromIndex ("

    const-string v0, ") is less than 0."

    invoke-static {p2, v0, p1}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Indices are out of order. fromIndex ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ") is greater than toIndex ("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ")."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final j(J[BII)V
    .locals 4

    mul-int/lit8 v0, p4, 0x2

    add-int/2addr v0, p3

    const/4 p3, 0x0

    :goto_0
    if-ge p3, p4, :cond_0

    const-wide/16 v1, 0xff

    and-long/2addr v1, p0

    long-to-int v1, v1

    sget-object v2, LN2/d;->a:[I

    aget v1, v2, v1

    add-int/lit8 v2, v0, -0x1

    int-to-byte v3, v1

    aput-byte v3, p2, v2

    add-int/lit8 v0, v0, -0x2

    const/16 v2, 0x8

    shr-int/2addr v1, v2

    int-to-byte v1, v1

    aput-byte v1, p2, v0

    shr-long/2addr p0, v2

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final k(Lo0/A;LA/G;LC/l;Lo0/i;Lw2/a;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    instance-of v4, v3, LC/w;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, LC/w;

    iget v5, v4, LC/w;->g:I

    const/high16 v6, -0x80000000

    and-int v8, v5, v6

    if-eqz v8, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, LC/w;->g:I

    :goto_0
    move-object v8, v4

    goto :goto_1

    :cond_0
    new-instance v4, LC/w;

    invoke-direct {v4, v3}, Lw2/c;-><init>(Lu2/d;)V

    goto :goto_0

    :goto_1
    iget-object v3, v8, LC/w;->f:Ljava/lang/Object;

    sget-object v9, Lv2/a;->d:Lv2/a;

    iget v4, v8, LC/w;->g:I

    const/4 v5, 0x1

    const/4 v10, 0x2

    const/4 v11, 0x0

    if-eqz v4, :cond_5

    if-eq v4, v5, :cond_2

    if-ne v4, v10, :cond_1

    iget-object v0, v8, LC/w;->e:LA/G;

    iget-object v1, v8, LC/w;->d:Lo0/A;

    invoke-static {v3}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v7, v0

    move-object v0, v1

    goto/16 :goto_7

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v8, LC/w;->e:LA/G;

    iget-object v1, v8, LC/w;->d:Lo0/A;

    invoke-static {v3}, Lq2/a;->e(Ljava/lang/Object;)V

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_4

    iget-object v1, v1, Lo0/A;->h:Lo0/C;

    iget-object v1, v1, Lo0/C;->v:Lo0/i;

    iget-object v1, v1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    :goto_2
    if-ge v11, v2, :cond_4

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lo0/s;

    invoke-static {v3}, Lo0/q;->b(Lo0/s;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v3}, Lo0/s;->a()V

    :cond_3
    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto/16 :goto_9

    :cond_5
    invoke-static {v3}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v3, v1, LC/l;->g:Ljava/lang/Object;

    check-cast v3, Lo0/s;

    iget-object v4, v2, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lo0/s;

    if-eqz v3, :cond_6

    iget-wide v12, v4, Lo0/s;->b:J

    iget-wide v14, v3, Lo0/s;->b:J

    sub-long/2addr v12, v14

    iget-object v6, v1, LC/l;->f:Ljava/lang/Object;

    check-cast v6, Lv0/N0;

    invoke-interface {v6}, Lv0/N0;->b()J

    move-result-wide v14

    cmp-long v12, v12, v14

    if-gez v12, :cond_6

    iget v12, v3, Lo0/s;->i:I

    invoke-static {v6, v12}, Lr/F;->g(Lv0/N0;I)F

    move-result v6

    iget-wide v12, v3, Lo0/s;->c:J

    iget-wide v14, v4, Lo0/s;->c:J

    invoke-static {v12, v13, v14, v15}, Lb0/c;->g(JJ)J

    move-result-wide v12

    invoke-static {v12, v13}, Lb0/c;->c(J)F

    move-result v3

    cmpg-float v3, v3, v6

    if-gez v3, :cond_6

    iget v3, v1, LC/l;->e:I

    add-int/2addr v3, v5

    iput v3, v1, LC/l;->e:I

    goto :goto_3

    :cond_6
    iput v5, v1, LC/l;->e:I

    :goto_3
    iput-object v4, v1, LC/l;->g:Ljava/lang/Object;

    iget-object v2, v2, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v2, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Lo0/s;

    iget v1, v1, LC/l;->e:I

    if-eq v1, v5, :cond_8

    if-eq v1, v10, :cond_7

    sget-object v1, LC/s;->f:LC/r;

    :goto_4
    move-object v13, v1

    goto :goto_5

    :cond_7
    sget-object v1, LC/s;->e:LC/r;

    goto :goto_4

    :cond_8
    sget-object v1, LC/s;->d:LC/r;

    goto :goto_4

    :goto_5
    iget-wide v1, v12, Lo0/s;->c:J

    iget-object v3, v7, LA/G;->e:Ljava/lang/Object;

    check-cast v3, LC/X;

    invoke-virtual {v3}, LC/X;->h()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_c

    invoke-virtual {v3}, LC/X;->j()LJ0/w;

    move-result-object v4

    iget-object v4, v4, LJ0/w;->a:LD0/g;

    iget-object v4, v4, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_9

    goto :goto_6

    :cond_9
    iget-object v4, v3, LC/X;->d:Ly/b0;

    if-eqz v4, :cond_c

    invoke-virtual {v4}, Ly/b0;->d()Ly/D0;

    move-result-object v4

    if-nez v4, :cond_a

    goto :goto_6

    :cond_a
    iget-object v4, v3, LC/X;->i:La0/p;

    if-eqz v4, :cond_b

    invoke-virtual {v4}, La0/p;->b()V

    :cond_b
    iput-wide v1, v3, LC/X;->l:J

    const/4 v1, -0x1

    iput v1, v3, LC/X;->q:I

    const/4 v14, 0x1

    invoke-virtual {v3, v14}, LC/X;->f(Z)V

    invoke-virtual {v3}, LC/X;->j()LJ0/w;

    move-result-object v2

    iget-wide v3, v3, LC/X;->l:J

    const/4 v5, 0x1

    move-object/from16 v1, p1

    move-object v6, v13

    invoke-virtual/range {v1 .. v6}, LA/G;->C(LJ0/w;JZLC/r;)V

    move v5, v14

    :cond_c
    :goto_6
    if-eqz v5, :cond_10

    new-instance v1, LA/w;

    const/4 v2, 0x1

    invoke-direct {v1, v7, v13, v2}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v0, v8, LC/w;->d:Lo0/A;

    iput-object v7, v8, LC/w;->e:LA/G;

    iput v10, v8, LC/w;->g:I

    iget-wide v2, v12, Lo0/s;->a:J

    invoke-static {v0, v2, v3, v1, v8}, Lr/F;->d(Lo0/A;JLD2/c;Lw2/c;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_d

    goto :goto_a

    :cond_d
    :goto_7
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_f

    iget-object v0, v0, Lo0/A;->h:Lo0/C;

    iget-object v0, v0, Lo0/C;->v:Lo0/i;

    iget-object v0, v0, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    :goto_8
    if-ge v11, v1, :cond_f

    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo0/s;

    invoke-static {v2}, Lo0/q;->b(Lo0/s;)Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-virtual {v2}, Lo0/s;->a()V

    :cond_e
    add-int/lit8 v11, v11, 0x1

    goto :goto_8

    :cond_f
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_10
    :goto_9
    sget-object v9, Lq2/y;->a:Lq2/y;

    :goto_a
    return-object v9
.end method

.method public static final l(Lo0/A;Ly/m0;Lo0/i;Lw2/a;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, LC/z;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LC/z;

    iget v1, v0, LC/z;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LC/z;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LC/z;

    invoke-direct {v0, p3}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p3, v0, LC/z;->g:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LC/z;->h:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x2

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v5, :cond_1

    iget-object p1, v0, LC/z;->e:Ly/m0;

    iget-object p0, v0, LC/z;->d:Lo0/A;

    :try_start_0
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception p0

    goto/16 :goto_7

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LC/z;->f:Lo0/s;

    iget-object p1, v0, LC/z;->e:Ly/m0;

    iget-object p2, v0, LC/z;->d:Lo0/A;

    :try_start_1
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    move-object v10, p2

    move-object p2, p0

    move-object p0, v10

    goto :goto_1

    :cond_3
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_2
    iget-object p2, p2, Lo0/i;->a:Ljava/lang/Object;

    invoke-static {p2}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lo0/s;

    iget-wide v6, p2, Lo0/s;->a:J

    iput-object p0, v0, LC/z;->d:Lo0/A;

    iput-object p1, v0, LC/z;->e:Ly/m0;

    iput-object p2, v0, LC/z;->f:Lo0/s;

    iput v4, v0, LC/z;->h:I

    invoke-static {p0, v6, v7, v0}, Lr/F;->c(Lo0/A;JLw2/c;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    goto/16 :goto_6

    :cond_4
    :goto_1
    check-cast p3, Lo0/s;

    if-eqz p3, :cond_a

    iget-wide v6, p3, Lo0/s;->c:J

    invoke-virtual {p0}, Lo0/A;->j()Lv0/N0;

    move-result-object v2

    iget v8, p2, Lo0/s;->i:I

    invoke-static {v2, v8}, Lr/F;->g(Lv0/N0;I)F

    move-result v2

    iget-wide v8, p2, Lo0/s;->c:J

    invoke-static {v8, v9, v6, v7}, Lb0/c;->g(JJ)J

    move-result-wide v8

    invoke-static {v8, v9}, Lb0/c;->c(J)F

    move-result p2

    cmpg-float p2, p2, v2

    if-gez p2, :cond_5

    goto :goto_2

    :cond_5
    move v4, v3

    :goto_2
    if-eqz v4, :cond_a

    invoke-interface {p1, v6, v7}, Ly/m0;->c(J)V

    iget-wide p2, p3, Lo0/s;->a:J

    new-instance v2, LC/A;

    const/4 v4, 0x0

    invoke-direct {v2, p1, v4}, LC/A;-><init>(Ly/m0;I)V

    iput-object p0, v0, LC/z;->d:Lo0/A;

    iput-object p1, v0, LC/z;->e:Ly/m0;

    const/4 v4, 0x0

    iput-object v4, v0, LC/z;->f:Lo0/s;

    iput v5, v0, LC/z;->h:I

    invoke-static {p0, p2, p3, v2, v0}, Lr/F;->d(Lo0/A;JLD2/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_6

    goto :goto_6

    :cond_6
    :goto_3
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_9

    iget-object p0, p0, Lo0/A;->h:Lo0/C;

    iget-object p0, p0, Lo0/C;->v:Lo0/i;

    iget-object p0, p0, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p2

    :goto_4
    if-ge v3, p2, :cond_8

    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lo0/s;

    invoke-static {p3}, Lo0/q;->b(Lo0/s;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p3}, Lo0/s;->a()V

    :cond_7
    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_8
    invoke-interface {p1}, Ly/m0;->a()V

    goto :goto_5

    :cond_9
    invoke-interface {p1}, Ly/m0;->onCancel()V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    :cond_a
    :goto_5
    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_6
    return-object v1

    :goto_7
    invoke-interface {p1}, Ly/m0;->onCancel()V

    throw p0
.end method

.method public static m(JJ)J
    .locals 9

    add-long v0, p0, p2

    xor-long v2, p0, p2

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    const/4 v3, 0x0

    const/4 v6, 0x1

    if-gez v2, :cond_0

    move v2, v6

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    xor-long v7, p0, v0

    cmp-long v4, v7, v4

    if-ltz v4, :cond_1

    move v3, v6

    :cond_1
    or-int/2addr v2, v3

    if-eqz v2, :cond_2

    return-wide v0

    :cond_2
    new-instance v0, Ljava/lang/ArithmeticException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "overflow: checkedAdd("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p0, ", "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ")"

    invoke-static {p2, p3, p0, v1}, LB/j;->h(JLjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final n(LV/q;Lc0/P;)LV/q;
    .locals 6

    const/4 v2, 0x0

    const/4 v4, 0x1

    const/4 v1, 0x0

    const v5, 0x1e7ff

    move-object v0, p0

    move-object v3, p1

    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/a;->b(LV/q;FFLc0/P;ZI)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static final o(LV/q;)LV/q;
    .locals 6

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    const v5, 0x1efff

    move-object v0, p0

    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/a;->b(LV/q;FFLc0/P;ZI)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static final p(Lb0/d;FF)Z
    .locals 2

    iget v0, p0, Lb0/d;->a:F

    iget v1, p0, Lb0/d;->c:F

    cmpg-float v1, p1, v1

    if-gtz v1, :cond_0

    cmpg-float p1, v0, p1

    if-gtz p1, :cond_0

    iget p1, p0, Lb0/d;->d:F

    cmpg-float p1, p2, p1

    if-gtz p1, :cond_0

    iget p0, p0, Lb0/d;->b:F

    cmpg-float p0, p0, p2

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static q(JJLjava/math/RoundingMode;)J
    .locals 8

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    div-long v0, p0, p2

    mul-long v2, p2, v0

    sub-long v2, p0, v2

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-nez v6, :cond_0

    return-wide v0

    :cond_0
    xor-long/2addr p0, p2

    const/16 v7, 0x3f

    shr-long/2addr p0, v7

    long-to-int p0, p0

    or-int/lit8 p0, p0, 0x1

    sget-object p1, Lb2/d;->a:[I

    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    aget p1, p1, v7

    packed-switch p1, :pswitch_data_0

    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    throw p0

    :pswitch_0
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    move-result-wide v2

    invoke-static {p2, p3}, Ljava/lang/Math;->abs(J)J

    move-result-wide p1

    sub-long/2addr p1, v2

    sub-long/2addr v2, p1

    cmp-long p1, v2, v4

    if-nez p1, :cond_1

    sget-object p1, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    if-eq p4, p1, :cond_2

    sget-object p1, Ljava/math/RoundingMode;->HALF_EVEN:Ljava/math/RoundingMode;

    if-ne p4, p1, :cond_3

    const-wide/16 p1, 0x1

    and-long/2addr p1, v0

    cmp-long p1, p1, v4

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_1
    if-lez p1, :cond_3

    goto :goto_0

    :pswitch_1
    if-lez p0, :cond_3

    goto :goto_0

    :pswitch_2
    if-gez p0, :cond_3

    :cond_2
    :goto_0
    :pswitch_3
    int-to-long p0, p0

    add-long/2addr v0, p0

    goto :goto_1

    :pswitch_4
    if-nez v6, :cond_4

    :cond_3
    :goto_1
    :pswitch_5
    return-wide v0

    :cond_4
    new-instance p0, Ljava/lang/ArithmeticException;

    const-string p1, "mode was UNNECESSARY, but rounding was necessary"

    invoke-direct {p0, p1}, Ljava/lang/ArithmeticException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_5
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final r(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static s(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    if-eqz p1, :cond_1

    return-object p1

    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "Both parameters are null"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static t(JJ)J
    .locals 4

    const-string v0, "a"

    invoke-static {v0, p0, p1}, La/a;->X(Ljava/lang/String;J)V

    const-string v0, "b"

    invoke-static {v0, p2, p3}, La/a;->X(Ljava/lang/String;J)V

    const-wide/16 v0, 0x0

    cmp-long v2, p0, v0

    if-nez v2, :cond_0

    return-wide p2

    :cond_0
    cmp-long v0, p2, v0

    if-nez v0, :cond_1

    return-wide p0

    :cond_1
    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v0

    shr-long/2addr p0, v0

    invoke-static {p2, p3}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v1

    shr-long/2addr p2, v1

    :goto_0
    cmp-long v2, p0, p2

    if-eqz v2, :cond_2

    sub-long/2addr p0, p2

    const/16 v2, 0x3f

    shr-long v2, p0, v2

    and-long/2addr v2, p0

    sub-long/2addr p0, v2

    sub-long/2addr p0, v2

    add-long/2addr p2, v2

    invoke-static {p0, p1}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v2

    shr-long/2addr p0, v2

    goto :goto_0

    :cond_2
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result p2

    shl-long/2addr p0, p2

    return-wide p0
.end method

.method public static final u(LV1/j4;)Lcom/ar/music/app/data/UserProfile;
    .locals 5

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/j4;->h:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v3}, Lcom/ar/music/app/data/UserProfile;->getId()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LV1/j4;->i:Ljava/lang/String;

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    check-cast v2, Lcom/ar/music/app/data/UserProfile;

    if-nez v2, :cond_2

    invoke-static {v0}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    move-object v2, p0

    check-cast v2, Lcom/ar/music/app/data/UserProfile;

    :cond_2
    return-object v2
.end method

.method public static final v(LI0/y;I)I
    .locals 2

    sget-object v0, LI0/y;->g:LI0/y;

    invoke-virtual {p0, v0}, LI0/y;->a(LI0/y;)I

    move-result p0

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ltz p0, :cond_0

    move p0, v1

    goto :goto_0

    :cond_0
    move p0, v0

    :goto_0
    invoke-static {p1, v1}, LI0/s;->a(II)Z

    move-result p1

    if-eqz p1, :cond_1

    if-eqz p0, :cond_1

    const/4 v0, 0x3

    goto :goto_1

    :cond_1
    if-eqz p0, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    if-eqz p1, :cond_3

    const/4 v0, 0x2

    :cond_3
    :goto_1
    return v0
.end method

.method public static final w()Li0/f;
    .locals 13

    sget-object v0, LG2/a;->a:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x1

    const-string v2, "AutoMirrored.Rounded.ArrowBack"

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

    const/high16 v3, 0x41980000    # 19.0f

    const/high16 v4, 0x41300000    # 11.0f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const v11, 0x40fa8f5c    # 7.83f

    invoke-virtual {v2, v11}, LE2/z;->i(F)V

    const v4, 0x409c28f6    # 4.88f

    const v5, -0x3f63d70a    # -4.88f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v7, 0x3ec7ae14    # 0.39f

    const v8, -0x407c28f6    # -1.03f

    const v5, 0x3ec7ae14    # 0.39f

    const v6, -0x413851ec    # -0.39f

    const/4 v9, 0x0

    const v10, -0x404a3d71    # -1.42f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x407d70a4    # -1.02f

    const v8, -0x413851ec    # -0.39f

    const v5, -0x413851ec    # -0.39f

    const v9, -0x404b851f    # -1.41f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, -0x3f2d1eb8    # -6.59f

    const v12, 0x40d2e148    # 6.59f

    invoke-virtual {v2, v4, v12}, LE2/z;->l(FF)V

    const v7, -0x413851ec    # -0.39f

    const v8, 0x3f828f5c    # 1.02f

    const v6, 0x3ec7ae14    # 0.39f

    const/4 v9, 0x0

    const v10, 0x3fb47ae1    # 1.41f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v12, v12}, LE2/z;->l(FF)V

    const v7, 0x3f828f5c    # 1.02f

    const v8, 0x3ec7ae14    # 0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v9, 0x3fb47ae1    # 1.41f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3ec7ae14    # 0.39f

    const v8, -0x407d70a4    # -1.02f

    const v6, -0x413851ec    # -0.39f

    const/4 v9, 0x0

    const v10, -0x404b851f    # -1.41f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x41500000    # 13.0f

    invoke-virtual {v2, v11, v4}, LE2/z;->k(FF)V

    invoke-virtual {v2, v3}, LE2/z;->i(F)V

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, -0x4119999a    # -0.45f

    const v5, 0x3f0ccccd    # 0.55f

    const/4 v6, 0x0

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, -0x40800000    # -1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, -0x4119999a    # -0.45f

    const/high16 v4, -0x40800000    # -1.0f

    invoke-virtual {v2, v3, v4, v4, v4}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LG2/a;->a:Li0/f;

    return-object v0
.end method

.method public static final x()Li0/f;
    .locals 25

    const/high16 v2, 0x41380000    # 11.5f

    const/high16 v3, 0x41000000    # 8.0f

    const/high16 v4, 0x41180000    # 9.5f

    const/high16 v5, 0x41b00000    # 22.0f

    const v6, 0x419451ec    # 18.54f

    const/high16 v7, 0x41800000    # 16.0f

    const/high16 v8, 0x3fe00000    # 1.75f

    const v9, -0x40b5c28f    # -0.79f

    const/high16 v10, -0x40200000    # -1.75f

    const v11, 0x3f4a3d71    # 0.79f

    const v12, 0x419bae14    # 19.46f

    sget-object v13, LG2/a;->b:Li0/f;

    if-eqz v13, :cond_0

    return-object v13

    :cond_0
    new-instance v13, Li0/e;

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-string v15, "Rounded.AutoAwesome"

    const/high16 v16, 0x41c00000    # 24.0f

    const/high16 v17, 0x41c00000    # 24.0f

    const/high16 v18, 0x41c00000    # 24.0f

    const/high16 v19, 0x41c00000    # 24.0f

    const-wide/16 v20, 0x0

    const/16 v24, 0x60

    move-object v14, v13

    invoke-direct/range {v14 .. v24}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v14, Li0/G;->a:I

    new-instance v14, Lc0/S;

    sget-wide v0, Lc0/u;->b:J

    invoke-direct {v14, v0, v1}, Lc0/S;-><init>(J)V

    new-instance v0, LE2/z;

    const/4 v1, 0x3

    const/4 v15, 0x0

    invoke-direct {v0, v1, v15}, LE2/z;-><init>(IZ)V

    invoke-virtual {v0, v12, v3}, LE2/z;->m(FF)V

    invoke-virtual {v0, v11, v10}, LE2/z;->l(FF)V

    const v1, 0x40aeb852    # 5.46f

    invoke-virtual {v0, v5, v1}, LE2/z;->k(FF)V

    const v20, 0x3ec7ae14    # 0.39f

    const v21, -0x40c51eb8    # -0.73f

    const/16 v22, 0x0

    const v23, -0x40970a3d    # -0.91f

    const v18, 0x3ec7ae14    # 0.39f

    const v19, -0x41c7ae14    # -0.18f

    move-object/from16 v17, v0

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v10, v9}, LE2/z;->l(FF)V

    const/high16 v1, 0x40000000    # 2.0f

    invoke-virtual {v0, v12, v1}, LE2/z;->k(FF)V

    const v20, -0x40c51eb8    # -0.73f

    const v21, -0x413851ec    # -0.39f

    const v22, -0x40970a3d    # -0.91f

    const/16 v23, 0x0

    const v18, -0x41c7ae14    # -0.18f

    const v19, -0x413851ec    # -0.39f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v9, v8}, LE2/z;->l(FF)V

    const v1, 0x409147ae    # 4.54f

    invoke-virtual {v0, v7, v1}, LE2/z;->k(FF)V

    const v20, -0x413851ec    # -0.39f

    const v21, 0x3f3ae148    # 0.73f

    const/16 v22, 0x0

    const v23, 0x3f68f5c3    # 0.91f

    const v18, -0x413851ec    # -0.39f

    const v19, 0x3e3851ec    # 0.18f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v8, v11}, LE2/z;->l(FF)V

    invoke-virtual {v0, v6, v3}, LE2/z;->k(FF)V

    const v20, 0x419a3d71    # 19.28f

    const v21, 0x41063d71    # 8.39f

    const v22, 0x419bae14    # 19.46f

    const/high16 v23, 0x41000000    # 8.0f

    const v18, 0x4195c28f    # 18.72f

    const v19, 0x41063d71    # 8.39f

    invoke-virtual/range {v17 .. v23}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v2, v4}, LE2/z;->m(FF)V

    const v1, 0x411e8f5c    # 9.91f

    const/high16 v3, 0x40c00000    # 6.0f

    invoke-virtual {v0, v1, v3}, LE2/z;->k(FF)V

    const v20, 0x41070a3d    # 8.44f

    const v21, 0x40a70a3d    # 5.22f

    const v22, 0x410170a4    # 8.09f

    const/high16 v23, 0x40c00000    # 6.0f

    const v18, 0x4118f5c3    # 9.56f

    const v19, 0x40a70a3d    # 5.22f

    invoke-virtual/range {v17 .. v23}, LE2/z;->g(FFFFFF)V

    const/high16 v1, 0x40d00000    # 6.5f

    invoke-virtual {v0, v1, v4}, LE2/z;->k(FF)V

    const/high16 v1, 0x40400000    # 3.0f

    const v3, 0x413170a4    # 11.09f

    invoke-virtual {v0, v1, v3}, LE2/z;->k(FF)V

    const v20, -0x40b851ec    # -0.78f

    const v21, 0x3fbc28f6    # 1.47f

    const/16 v22, 0x0

    const v23, 0x3fe8f5c3    # 1.82f

    const v18, -0x40b851ec    # -0.78f

    const v19, 0x3eb851ec    # 0.36f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    const/high16 v1, 0x40600000    # 3.5f

    const v3, 0x3fcb851f    # 1.59f

    invoke-virtual {v0, v1, v3}, LE2/z;->l(FF)V

    const v1, 0x410170a4    # 8.09f

    const/high16 v3, 0x41900000    # 18.0f

    invoke-virtual {v0, v1, v3}, LE2/z;->k(FF)V

    const v20, 0x3fbc28f6    # 1.47f

    const v21, 0x3f47ae14    # 0.78f

    const v22, 0x3fe8f5c3    # 1.82f

    const/16 v23, 0x0

    const v18, 0x3eb851ec    # 0.36f

    const v19, 0x3f47ae14    # 0.78f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    const/high16 v1, -0x3fa00000    # -3.5f

    const v3, 0x3fcb851f    # 1.59f

    invoke-virtual {v0, v3, v1}, LE2/z;->l(FF)V

    const v1, -0x40347ae1    # -1.59f

    const/high16 v3, 0x40600000    # 3.5f

    invoke-virtual {v0, v3, v1}, LE2/z;->l(FF)V

    const v20, 0x3f47ae14    # 0.78f

    const v21, -0x4043d70a    # -1.47f

    const/16 v22, 0x0

    const v23, -0x40170a3d    # -1.82f

    const v18, 0x3f47ae14    # 0.78f

    const v19, -0x4147ae14    # -0.36f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v2, v4}, LE2/z;->k(FF)V

    invoke-virtual {v0}, LE2/z;->f()V

    invoke-virtual {v0, v6, v7}, LE2/z;->m(FF)V

    invoke-virtual {v0, v9, v8}, LE2/z;->l(FF)V

    invoke-virtual {v0, v7, v6}, LE2/z;->k(FF)V

    const v20, -0x413851ec    # -0.39f

    const v21, 0x3f3ae148    # 0.73f

    const v23, 0x3f68f5c3    # 0.91f

    const v18, -0x413851ec    # -0.39f

    const v19, 0x3e3851ec    # 0.18f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v8, v11}, LE2/z;->l(FF)V

    invoke-virtual {v0, v6, v5}, LE2/z;->k(FF)V

    const v20, 0x3f3ae148    # 0.73f

    const v21, 0x3ec7ae14    # 0.39f

    const v22, 0x3f68f5c3    # 0.91f

    const/16 v23, 0x0

    const v18, 0x3e3851ec    # 0.18f

    const v19, 0x3ec7ae14    # 0.39f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v11, v10}, LE2/z;->l(FF)V

    invoke-virtual {v0, v5, v12}, LE2/z;->k(FF)V

    const v20, 0x3ec7ae14    # 0.39f

    const v21, -0x40c51eb8    # -0.73f

    const/16 v22, 0x0

    const v23, -0x40970a3d    # -0.91f

    const v18, 0x3ec7ae14    # 0.39f

    const v19, -0x41c7ae14    # -0.18f

    invoke-virtual/range {v17 .. v23}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v0, v10, v9}, LE2/z;->l(FF)V

    invoke-virtual {v0, v12, v7}, LE2/z;->k(FF)V

    const v20, 0x4195c28f    # 18.72f

    const v21, 0x4179c28f    # 15.61f

    const v22, 0x419451ec    # 18.54f

    const/high16 v23, 0x41800000    # 16.0f

    const v18, 0x419a3d71    # 19.28f

    const v19, 0x4179c28f    # 15.61f

    invoke-virtual/range {v17 .. v23}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v0}, LE2/z;->f()V

    iget-object v0, v0, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v13, v0, v14}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v13}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LG2/a;->b:Li0/f;

    return-object v0
.end method

.method public static final y()Li0/f;
    .locals 12

    sget-object v0, LG2/a;->c:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Download"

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

    const v3, 0x4184b852    # 16.59f

    const/high16 v4, 0x41100000    # 9.0f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const/high16 v3, 0x41700000    # 15.0f

    invoke-virtual {v2, v3}, LE2/z;->i(F)V

    const/high16 v3, 0x40800000    # 4.0f

    invoke-virtual {v2, v3}, LE2/z;->q(F)V

    const v7, -0x4119999a    # -0.45f

    const/high16 v8, -0x40800000    # -1.0f

    const/4 v5, 0x0

    const v6, -0x40f33333    # -0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, -0x40800000    # -1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, -0x3f800000    # -4.0f

    invoke-virtual {v2, v3}, LE2/z;->j(F)V

    const/high16 v7, -0x40800000    # -1.0f

    const v8, 0x3ee66666    # 0.45f

    const v5, -0x40f33333    # -0.55f

    const/4 v6, 0x0

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x40a00000    # 5.0f

    invoke-virtual {v2, v3}, LE2/z;->r(F)V

    const v4, 0x40ed1eb8    # 7.41f

    invoke-virtual {v2, v4}, LE2/z;->i(F)V

    const v7, -0x40547ae1    # -1.34f

    const v8, 0x3f8a3d71    # 1.08f

    const v5, -0x409c28f6    # -0.89f

    const v9, -0x40ca3d71    # -0.71f

    const v10, 0x3fdae148    # 1.71f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v11, 0x4092e148    # 4.59f

    invoke-virtual {v2, v11, v11}, LE2/z;->l(FF)V

    const v7, 0x3f828f5c    # 1.02f

    const v8, 0x3ec7ae14    # 0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v6, 0x3ec7ae14    # 0.39f

    const v9, 0x3fb47ae1    # 1.41f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, -0x3f6d1eb8    # -4.59f

    invoke-virtual {v2, v11, v4}, LE2/z;->l(FF)V

    const v7, 0x3e428f5c    # 0.19f

    const v8, -0x40251eb8    # -1.71f

    const v5, 0x3f2147ae    # 0.63f

    const v6, -0x40deb852    # -0.63f

    const v9, -0x40cccccd    # -0.7f

    const v10, -0x40251eb8    # -1.71f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const/high16 v4, 0x41980000    # 19.0f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const v6, 0x3f0ccccd    # 0.55f

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x41400000    # 12.0f

    invoke-virtual {v2, v3}, LE2/z;->j(F)V

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, -0x4119999a    # -0.45f

    const v5, 0x3f0ccccd    # 0.55f

    const/4 v6, 0x0

    const/high16 v10, -0x40800000    # -1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, -0x4119999a    # -0.45f

    const/high16 v4, -0x40800000    # -1.0f

    invoke-virtual {v2, v3, v4, v4, v4}, LE2/z;->o(FFFF)V

    const/high16 v3, 0x40c00000    # 6.0f

    invoke-virtual {v2, v3}, LE2/z;->i(F)V

    const/high16 v7, -0x40800000    # -1.0f

    const v8, 0x3ee66666    # 0.45f

    const v5, -0x40f33333    # -0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LG2/a;->c:Li0/f;

    return-object v0
.end method

.method public static final z()Li0/f;
    .locals 21

    const/high16 v0, 0x41500000    # 13.0f

    const v1, -0x4119999a    # -0.45f

    const/high16 v2, -0x40800000    # -1.0f

    const/high16 v3, 0x40c00000    # 6.0f

    const/high16 v4, 0x40e00000    # 7.0f

    const/high16 v5, 0x40800000    # 4.0f

    const/high16 v6, 0x41400000    # 12.0f

    const/high16 v7, 0x41a00000    # 20.0f

    const/high16 v8, 0x40000000    # 2.0f

    sget-object v9, LG2/a;->e:Li0/f;

    if-eqz v9, :cond_0

    return-object v9

    :cond_0
    new-instance v9, Li0/e;

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-string v11, "Rounded.LibraryMusic"

    const/high16 v12, 0x41c00000    # 24.0f

    const/high16 v13, 0x41c00000    # 24.0f

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const-wide/16 v16, 0x0

    const/16 v20, 0x60

    move-object v10, v9

    invoke-direct/range {v10 .. v20}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v10, Li0/G;->a:I

    new-instance v10, Lc0/S;

    sget-wide v11, Lc0/u;->b:J

    invoke-direct {v10, v11, v12}, Lc0/S;-><init>(J)V

    new-instance v11, LE2/z;

    const/4 v12, 0x3

    const/4 v13, 0x0

    invoke-direct {v11, v12, v13}, LE2/z;-><init>(IZ)V

    invoke-virtual {v11, v7, v8}, LE2/z;->m(FF)V

    const/high16 v12, 0x41000000    # 8.0f

    invoke-virtual {v11, v12, v8}, LE2/z;->k(FF)V

    const/high16 v16, -0x40000000    # -2.0f

    const v17, 0x3f666666    # 0.9f

    const/high16 v18, -0x40000000    # -2.0f

    const/high16 v19, 0x40000000    # 2.0f

    const v14, -0x40733333    # -1.1f

    const/4 v15, 0x0

    move-object v13, v11

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v6}, LE2/z;->r(F)V

    const v16, 0x3f666666    # 0.9f

    const/high16 v17, 0x40000000    # 2.0f

    const/high16 v18, 0x40000000    # 2.0f

    const/4 v14, 0x0

    const v15, 0x3f8ccccd    # 1.1f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v6}, LE2/z;->j(F)V

    const/high16 v16, 0x40000000    # 2.0f

    const v17, -0x4099999a    # -0.9f

    const/high16 v19, -0x40000000    # -2.0f

    const v14, 0x3f8ccccd    # 1.1f

    const/4 v15, 0x0

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const/high16 v6, 0x41b00000    # 22.0f

    invoke-virtual {v11, v6, v5}, LE2/z;->k(FF)V

    const v16, -0x4099999a    # -0.9f

    const/high16 v17, -0x40000000    # -2.0f

    const/high16 v18, -0x40000000    # -2.0f

    const/4 v14, 0x0

    const v15, -0x40733333    # -1.1f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v6, 0x41880000    # 17.0f

    invoke-virtual {v11, v6, v4}, LE2/z;->m(FF)V

    const/high16 v6, -0x40000000    # -2.0f

    invoke-virtual {v11, v6}, LE2/z;->j(F)V

    const v6, 0x40abd70a    # 5.37f

    invoke-virtual {v11, v6}, LE2/z;->r(F)V

    const v17, 0x401c28f6    # 2.44f

    const v18, -0x3ff5c28f    # -2.16f

    const v19, 0x40266666    # 2.6f

    const v15, 0x3fa28f5c    # 1.27f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v16, -0x3fb8f5c3    # -3.11f

    const/high16 v17, -0x40600000    # -1.25f

    const v18, -0x3fcccccd    # -2.8f

    const v19, -0x3fc33333    # -2.95f

    const v14, -0x4027ae14    # -1.69f

    const v15, 0x3e6b851f    # 0.23f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v16, 0x3f970a3d    # 1.18f

    const v17, -0x40066666    # -1.95f

    const v18, 0x40133333    # 2.3f

    const v19, -0x3ffeb852    # -2.02f

    const v14, 0x3e4ccccd    # 0.2f

    const v15, -0x40733333    # -1.1f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v16, 0x3f99999a    # 1.2f

    const v17, 0x3e23d70a    # 0.16f

    const v18, 0x3fd47ae1    # 1.66f

    const v19, 0x3f028f5c    # 0.51f

    const v14, 0x3f2147ae    # 0.63f

    const v15, -0x42dc28f6    # -0.04f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const/high16 v6, 0x41600000    # 14.0f

    invoke-virtual {v11, v6, v3}, LE2/z;->k(FF)V

    const v16, 0x3ee66666    # 0.45f

    const/high16 v17, -0x40800000    # -1.0f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const/4 v14, 0x0

    const v15, -0x40f33333    # -0.55f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v8}, LE2/z;->j(F)V

    const/high16 v16, 0x3f800000    # 1.0f

    const v17, 0x3ee66666    # 0.45f

    const/high16 v19, 0x3f800000    # 1.0f

    const v14, 0x3f0ccccd    # 0.55f

    const/4 v15, 0x0

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-virtual {v11, v1, v6, v2, v6}, LE2/z;->o(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v6, 0x40400000    # 3.0f

    invoke-virtual {v11, v6, v3}, LE2/z;->m(FF)V

    const/high16 v16, -0x40800000    # -1.0f

    const/high16 v18, -0x40800000    # -1.0f

    const v14, -0x40f33333    # -0.55f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v0}, LE2/z;->r(F)V

    const v16, 0x3f666666    # 0.9f

    const/high16 v17, 0x40000000    # 2.0f

    const/high16 v18, 0x40000000    # 2.0f

    const/high16 v19, 0x40000000    # 2.0f

    const/4 v14, 0x0

    const v15, 0x3f8ccccd    # 1.1f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v0}, LE2/z;->j(F)V

    const/high16 v16, 0x3f800000    # 1.0f

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const v14, 0x3f0ccccd    # 0.55f

    const/4 v15, 0x0

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v1, v2, v2, v2}, LE2/z;->o(FFFF)V

    const/high16 v0, 0x40a00000    # 5.0f

    invoke-virtual {v11, v0, v7}, LE2/z;->k(FF)V

    const/high16 v16, -0x40800000    # -1.0f

    const/high16 v18, -0x40800000    # -1.0f

    const v14, -0x40f33333    # -0.55f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11, v5, v4}, LE2/z;->k(FF)V

    const v16, -0x4119999a    # -0.45f

    const/high16 v17, -0x40800000    # -1.0f

    const/4 v14, 0x0

    const v15, -0x40f33333    # -0.55f

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    iget-object v0, v11, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v9, v0, v10}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v9}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, LG2/a;->e:Li0/f;

    return-object v0
.end method
