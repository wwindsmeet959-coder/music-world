.class public final Ls0/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/H;


# instance fields
.field public final a:Lt/N;


# direct methods
.method public constructor <init>(Lt/N;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls0/K;->a:Lt/N;

    return-void
.end method


# virtual methods
.method public final a(Ls0/o;Ljava/util/List;I)I
    .locals 10

    invoke-static {p1}, Lu0/f;->l(Ls0/o;)Ljava/util/ArrayList;

    move-result-object p2

    iget-object v0, p0, Ls0/K;->a:Lt/N;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    invoke-static {v1, p2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-static {v1}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls0/G;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    const/4 v3, 0x2

    invoke-static {v3, p2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_1

    invoke-static {v3}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls0/G;

    :cond_1
    const/4 v3, 0x0

    const/16 v4, 0xd

    invoke-static {p3, v3, v4}, Lp3/l;->e(III)J

    move-result-wide v3

    iget-object v5, v0, Lt/N;->h:Lt/K;

    invoke-virtual {v5, v1, v2, v3, v4}, Lt/K;->b(Ls0/G;Ls0/G;J)V

    invoke-static {p2}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_2

    sget-object p2, Lr2/t;->d:Lr2/t;

    :cond_2
    move-object v1, p2

    iget p2, v0, Lt/N;->c:F

    invoke-interface {p1, p2}, LP0/b;->S(F)I

    move-result v5

    iget p2, v0, Lt/N;->e:F

    invoke-interface {p1, p2}, LP0/b;->S(F)I

    move-result v6

    iget-object v2, v0, Lt/N;->k:LE2/m;

    iget-object v3, v0, Lt/N;->j:LE2/m;

    iget v7, v0, Lt/N;->f:I

    iget v8, v0, Lt/N;->g:I

    iget-object v9, v0, Lt/N;->h:Lt/K;

    move v4, p3

    invoke-static/range {v1 .. v9}, Lt/I;->b(Ljava/util/List;LD2/f;LD2/f;IIIIILt/K;)J

    move-result-wide p1

    const/16 p3, 0x20

    shr-long/2addr p1, p3

    long-to-int p1, p1

    return p1
.end method

.method public final b(Ls0/o;Ljava/util/List;I)I
    .locals 23

    move-object/from16 v0, p1

    move/from16 v1, p3

    invoke-static/range {p1 .. p1}, Lu0/f;->l(Ls0/o;)Ljava/util/ArrayList;

    move-result-object v2

    move-object/from16 v3, p0

    iget-object v4, v3, Ls0/K;->a:Lt/N;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x1

    invoke-static {v5, v2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    const/4 v7, 0x0

    if-eqz v6, :cond_0

    invoke-static {v6}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ls0/G;

    goto :goto_0

    :cond_0
    move-object v6, v7

    :goto_0
    const/4 v8, 0x2

    invoke-static {v8, v2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    if-eqz v9, :cond_1

    invoke-static {v9}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ls0/G;

    :cond_1
    const/4 v9, 0x7

    const/4 v10, 0x0

    invoke-static {v10, v1, v9}, Lp3/l;->e(III)J

    move-result-wide v11

    iget-object v9, v4, Lt/N;->h:Lt/K;

    invoke-virtual {v9, v6, v7, v11, v12}, Lt/K;->b(Ls0/G;Ls0/G;J)V

    invoke-static {v2}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-nez v2, :cond_2

    sget-object v2, Lr2/t;->d:Lr2/t;

    :cond_2
    iget v6, v4, Lt/N;->c:F

    invoke-interface {v0, v6}, LP0/b;->S(F)I

    move-result v6

    iget v7, v4, Lt/N;->e:F

    invoke-interface {v0, v7}, LP0/b;->S(F)I

    move-result v0

    iget-object v7, v4, Lt/N;->k:LE2/m;

    iget-object v9, v4, Lt/N;->j:LE2/m;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_3

    goto/16 :goto_f

    :cond_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v11

    new-array v15, v11, [I

    move v12, v10

    :goto_1
    if-ge v12, v11, :cond_4

    aput v10, v15, v12

    add-int/lit8 v12, v12, 0x1

    goto :goto_1

    :cond_4
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v12

    new-array v14, v12, [I

    move v13, v10

    :goto_2
    if-ge v13, v12, :cond_5

    aput v10, v14, v13

    add-int/lit8 v13, v13, 0x1

    goto :goto_2

    :cond_5
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v13

    move v8, v10

    :goto_3
    if-ge v8, v13, :cond_6

    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v10, v16

    check-cast v10, Ls0/G;

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v7, v10, v5, v3}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    aput v3, v15, v8

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v9, v10, v5, v3}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    aput v3, v14, v8

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v3, p0

    const/4 v5, 0x1

    const/4 v10, 0x0

    goto :goto_3

    :cond_6
    iget v3, v4, Lt/N;->g:I

    iget v5, v4, Lt/N;->f:I

    const v7, 0x7fffffff

    if-eq v3, v7, :cond_7

    if-eq v5, v7, :cond_7

    mul-int v7, v5, v3

    :cond_7
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    iget-object v4, v4, Lt/N;->h:Lt/K;

    if-ge v7, v8, :cond_8

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_8
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    if-lt v7, v8, :cond_9

    iget v8, v4, Lt/K;->a:I

    :cond_9
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    move-result v7

    const/4 v8, 0x0

    const/4 v9, 0x0

    :goto_4
    if-ge v8, v11, :cond_a

    aget v10, v15, v8

    add-int/2addr v9, v10

    add-int/lit8 v8, v8, 0x1

    goto :goto_4

    :cond_a
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v8

    const/4 v10, 0x1

    sub-int/2addr v8, v10

    mul-int/2addr v8, v6

    add-int/2addr v8, v9

    if-eqz v12, :cond_1f

    const/4 v9, 0x0

    aget v13, v14, v9

    new-instance v9, LK2/d;

    sub-int/2addr v12, v10

    invoke-direct {v9, v10, v12, v10}, LK2/b;-><init>(III)V

    iget v12, v9, LK2/b;->f:I

    iget v9, v9, LK2/b;->e:I

    if-lez v12, :cond_c

    if-gt v10, v9, :cond_b

    goto :goto_5

    :cond_b
    const/4 v10, 0x0

    goto :goto_5

    :cond_c
    if-lt v10, v9, :cond_b

    const/4 v10, 0x1

    :goto_5
    if-eqz v10, :cond_d

    const/16 v18, 0x1

    goto :goto_6

    :cond_d
    move/from16 v18, v9

    :goto_6
    move/from16 p1, v8

    :cond_e
    :goto_7
    move/from16 v8, v18

    if-eqz v10, :cond_11

    if-ne v8, v9, :cond_10

    if-eqz v10, :cond_f

    move/from16 v18, v8

    const/4 v10, 0x0

    goto :goto_8

    :cond_f
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_10
    add-int v18, v8, v12

    :goto_8
    aget v8, v14, v8

    if-ge v13, v8, :cond_e

    move v13, v8

    goto :goto_7

    :cond_11
    if-eqz v11, :cond_1e

    const/4 v10, 0x0

    aget v8, v15, v10

    new-instance v9, LK2/d;

    const/4 v12, 0x1

    sub-int/2addr v11, v12

    invoke-direct {v9, v12, v11, v12}, LK2/b;-><init>(III)V

    iget v11, v9, LK2/b;->f:I

    iget v9, v9, LK2/b;->e:I

    if-lez v11, :cond_13

    if-gt v12, v9, :cond_12

    :goto_9
    move/from16 v16, v12

    goto :goto_a

    :cond_12
    move/from16 v16, v10

    goto :goto_a

    :cond_13
    if-lt v12, v9, :cond_12

    goto :goto_9

    :goto_a
    if-eqz v16, :cond_14

    goto :goto_b

    :cond_14
    move v12, v9

    :goto_b
    if-eqz v16, :cond_18

    if-ne v12, v9, :cond_16

    if-eqz v16, :cond_15

    move/from16 v16, v10

    move/from16 v17, v12

    goto :goto_c

    :cond_15
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_16
    add-int v17, v12, v11

    :goto_c
    aget v12, v15, v12

    if-ge v8, v12, :cond_17

    move v8, v12

    :cond_17
    move/from16 v12, v17

    goto :goto_b

    :cond_18
    move/from16 v9, p1

    move v10, v9

    :goto_d
    if-gt v8, v9, :cond_1d

    if-ne v13, v1, :cond_19

    goto :goto_f

    :cond_19
    add-int v10, v8, v9

    const/16 v20, 0x2

    div-int/lit8 v10, v10, 0x2

    new-instance v12, Lt/G;

    const/4 v11, 0x0

    invoke-direct {v12, v15, v11}, Lt/G;-><init>([II)V

    new-instance v13, Lt/G;

    const/4 v11, 0x1

    invoke-direct {v13, v14, v11}, Lt/G;-><init>([II)V

    move-object v11, v2

    move-object/from16 v21, v14

    move v14, v10

    move-object/from16 v22, v15

    move v15, v6

    move/from16 v16, v0

    move/from16 v17, v5

    move/from16 v18, v3

    move-object/from16 v19, v4

    invoke-static/range {v11 .. v19}, Lt/I;->b(Ljava/util/List;LD2/f;LD2/f;IIIIILt/K;)J

    move-result-wide v11

    const/16 v13, 0x20

    shr-long v13, v11, v13

    long-to-int v13, v13

    const-wide v14, 0xffffffffL

    and-long/2addr v11, v14

    long-to-int v11, v11

    if-gt v13, v1, :cond_1c

    if-ge v11, v7, :cond_1a

    goto :goto_e

    :cond_1a
    if-ge v13, v1, :cond_1d

    add-int/lit8 v9, v10, -0x1

    :cond_1b
    move-object/from16 v14, v21

    move-object/from16 v15, v22

    goto :goto_d

    :cond_1c
    :goto_e
    add-int/lit8 v8, v10, 0x1

    if-le v8, v9, :cond_1b

    move v10, v8

    :cond_1d
    :goto_f
    return v10

    :cond_1e
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_1f
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 54

    move-object/from16 v13, p1

    move-wide/from16 v0, p3

    const/4 v14, 0x0

    const/4 v15, 0x1

    invoke-static/range {p1 .. p1}, Lu0/f;->l(Ls0/o;)Ljava/util/ArrayList;

    move-result-object v2

    move-object/from16 v12, p0

    iget-object v11, v12, Ls0/K;->a:Lt/N;

    iget v3, v11, Lt/N;->g:I

    sget-object v10, Lr2/u;->d:Lr2/u;

    if-eqz v3, :cond_0

    iget v3, v11, Lt/N;->f:I

    if-eqz v3, :cond_0

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static/range {p3 .. p4}, LP0/a;->g(J)I

    move-result v3

    iget-object v4, v11, Lt/N;->h:Lt/K;

    if-nez v3, :cond_1

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_0
    move-object v5, v10

    move-object v3, v13

    move v4, v14

    goto/16 :goto_1a

    :cond_1
    invoke-static {v2}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_2

    sget-object v0, Lt/l;->i:Lt/l;

    invoke-interface {v13, v14, v14, v10, v0}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v0

    goto/16 :goto_1b

    :cond_2
    invoke-static {v15, v2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    if-eqz v5, :cond_3

    invoke-static {v5}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ls0/G;

    goto :goto_0

    :cond_3
    const/4 v5, 0x0

    :goto_0
    const/4 v7, 0x2

    invoke-static {v7, v2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_4

    invoke-static {v2}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls0/G;

    goto :goto_1

    :cond_4
    const/4 v2, 0x0

    :goto_1
    invoke-interface {v3}, Ljava/util/List;->size()I

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v15, v0, v1}, Lt/b;->d(IJ)J

    move-result-wide v7

    const/16 v9, 0xa

    invoke-static {v9, v7, v8}, Lt/b;->e(IJ)J

    move-result-wide v7

    invoke-static {v7, v8}, Lt/b;->j(J)J

    move-result-wide v7

    if-eqz v5, :cond_5

    new-instance v9, Lt/J;

    invoke-direct {v9, v4, v11, v14}, Lt/J;-><init>(Lt/K;Lt/N;I)V

    invoke-static {v5, v11, v7, v8, v9}, Lt/I;->c(Ls0/G;Lt/N;JLD2/c;)J

    iput-object v5, v4, Lt/K;->c:Ls0/G;

    :cond_5
    if-eqz v2, :cond_6

    new-instance v5, Lt/J;

    invoke-direct {v5, v4, v11, v15}, Lt/J;-><init>(Lt/K;Lt/N;I)V

    invoke-static {v2, v11, v7, v8, v5}, Lt/I;->c(Ls0/G;Lt/N;JLD2/c;)J

    iput-object v2, v4, Lt/K;->e:Ls0/G;

    :cond_6
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-static {v15, v0, v1}, Lt/b;->d(IJ)J

    move-result-wide v24

    new-instance v9, LL/d;

    const/16 v0, 0x10

    new-array v0, v0, [Ls0/I;

    invoke-direct {v9, v0}, LL/d;-><init>([Ljava/lang/Object;)V

    invoke-static/range {v24 .. v25}, LP0/a;->h(J)I

    move-result v0

    invoke-static/range {v24 .. v25}, LP0/a;->j(J)I

    move-result v1

    invoke-static/range {v24 .. v25}, LP0/a;->g(J)I

    move-result v3

    sget-object v4, Ll/k;->a:Ll/s;

    new-instance v4, Ll/s;

    invoke-direct {v4}, Ll/s;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    iget v5, v11, Lt/N;->c:F

    invoke-interface {v13, v5}, LP0/b;->E(F)F

    move-result v5

    float-to-double v6, v5

    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-float v5, v5

    float-to-int v7, v5

    iget v5, v11, Lt/N;->e:F

    invoke-interface {v13, v5}, LP0/b;->E(F)F

    move-result v5

    float-to-double v5, v5

    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-float v5, v5

    float-to-int v5, v5

    invoke-static {v14, v0, v14, v3}, Lp3/l;->d(IIII)J

    move-result-wide v12

    const/16 v6, 0xe

    invoke-static {v6, v12, v13}, Lt/b;->e(IJ)J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Lt/b;->j(J)J

    move-result-wide v14

    new-instance v6, LE2/w;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-nez v16, :cond_7

    move/from16 p3, v1

    const/4 v1, 0x0

    goto :goto_3

    :cond_7
    :try_start_0
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ls0/G;
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    const/16 v16, 0x0

    :goto_2
    move/from16 p3, v1

    move-object/from16 v1, v16

    :goto_3
    if-eqz v1, :cond_8

    move-object/from16 p4, v9

    new-instance v9, Lo0/l;

    move-object/from16 v27, v10

    const/4 v10, 0x4

    invoke-direct {v9, v6, v10}, Lo0/l;-><init>(LE2/w;I)V

    invoke-static {v1, v11, v14, v15, v9}, Lt/I;->c(Ls0/G;Lt/N;JLD2/c;)J

    move-result-wide v9

    move-object/from16 v28, v1

    new-instance v1, Ll/i;

    invoke-direct {v1, v9, v10}, Ll/i;-><init>(J)V

    goto :goto_4

    :cond_8
    move-object/from16 v28, v1

    move-object/from16 p4, v9

    move-object/from16 v27, v10

    const/4 v1, 0x0

    :goto_4
    const/16 v9, 0x20

    move-wide/from16 v40, v12

    if-eqz v1, :cond_9

    iget-wide v12, v1, Ll/i;->a:J

    shr-long/2addr v12, v9

    long-to-int v10, v12

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    goto :goto_5

    :cond_9
    const/4 v10, 0x0

    :goto_5
    const-wide v12, 0xffffffffL

    move-object/from16 v43, v10

    if-eqz v1, :cond_a

    iget-wide v9, v1, Ll/i;->a:J

    and-long/2addr v9, v12

    long-to-int v9, v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    goto :goto_6

    :cond_a
    const/4 v9, 0x0

    :goto_6
    new-instance v10, Ll/r;

    invoke-direct {v10}, Ll/r;-><init>()V

    new-instance v12, Ll/r;

    invoke-direct {v12}, Ll/r;-><init>()V

    new-instance v13, Lt/E;

    move-object/from16 v44, v9

    iget v9, v11, Lt/N;->f:I

    move-object/from16 v45, v10

    iget-object v10, v11, Lt/N;->h:Lt/K;

    move-object/from16 v46, v12

    iget v12, v11, Lt/N;->g:I

    move-object/from16 v16, v13

    move/from16 v17, v9

    move-object/from16 v18, v10

    move-wide/from16 v19, v24

    move/from16 v21, v12

    move/from16 v22, v7

    move/from16 v23, v5

    invoke-direct/range {v16 .. v23}, Lt/E;-><init>(ILt/K;JIII)V

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v30

    invoke-static {v0, v3}, Ll/i;->a(II)J

    move-result-wide v32

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    move-object/from16 v29, v13

    move-object/from16 v34, v1

    invoke-virtual/range {v29 .. v39}, Lt/E;->b(ZIJLl/i;IIIZZ)Lo0/c;

    move-result-object v9

    iget-boolean v12, v9, Lo0/c;->b:Z

    if-eqz v12, :cond_c

    if-eqz v1, :cond_b

    const/16 v18, 0x1

    goto :goto_7

    :cond_b
    const/16 v18, 0x0

    :goto_7
    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v19, -0x1

    move-object/from16 v16, v13

    move-object/from16 v17, v9

    move/from16 v21, v0

    invoke-virtual/range {v16 .. v22}, Lt/E;->a(Lo0/c;ZIIII)Lt/D;

    move-result-object v1

    goto :goto_8

    :cond_c
    const/4 v1, 0x0

    :goto_8
    move/from16 v12, p3

    move/from16 v19, v0

    move/from16 v48, v19

    move-object/from16 p3, v1

    move v0, v3

    move/from16 v23, v5

    move-object/from16 v1, v28

    const/4 v5, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v47, 0x0

    move/from16 v28, v0

    const/4 v3, 0x0

    :goto_9
    iget-boolean v9, v9, Lo0/c;->b:Z

    if-nez v9, :cond_15

    if-eqz v1, :cond_15

    invoke-static/range {v43 .. v43}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual/range {v43 .. v43}, Ljava/lang/Integer;->intValue()I

    move-result v9

    invoke-static/range {v44 .. v44}, LE2/l;->b(Ljava/lang/Object;)V

    move/from16 v20, v12

    invoke-virtual/range {v44 .. v44}, Ljava/lang/Integer;->intValue()I

    move-result v12

    move-object/from16 v43, v13

    add-int v13, v16, v9

    invoke-static {v5, v12}, Ljava/lang/Math;->max(II)I

    move-result v5

    sub-int v9, v19, v9

    move/from16 v16, v13

    const/4 v12, 0x1

    add-int/lit8 v13, v3, 0x1

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v1, v6, LE2/w;->d:Ljava/lang/Object;

    invoke-virtual {v4, v3, v1}, Ll/s;->i(ILjava/lang/Object;)V

    sub-int v22, v13, v17

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_d

    :catch_1
    const/4 v1, 0x0

    :goto_a
    const/4 v3, 0x0

    goto :goto_b

    :cond_d
    :try_start_1
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls0/G;
    :try_end_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_a

    :goto_b
    iput-object v3, v6, LE2/w;->d:Ljava/lang/Object;

    if-eqz v1, :cond_e

    new-instance v12, Lo0/l;

    const/4 v3, 0x3

    invoke-direct {v12, v6, v3}, Lo0/l;-><init>(LE2/w;I)V

    move-object/from16 v44, v4

    invoke-static {v1, v11, v14, v15, v12}, Lt/I;->c(Ls0/G;Lt/N;JLD2/c;)J

    move-result-wide v3

    new-instance v12, Ll/i;

    invoke-direct {v12, v3, v4}, Ll/i;-><init>(J)V

    goto :goto_c

    :cond_e
    move-object/from16 v44, v4

    const/4 v12, 0x0

    :goto_c
    if-eqz v12, :cond_f

    iget-wide v3, v12, Ll/i;->a:J

    const/16 v42, 0x20

    shr-long v3, v3, v42

    long-to-int v3, v3

    add-int/2addr v3, v7

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_d

    :cond_f
    const/16 v42, 0x20

    const/4 v3, 0x0

    :goto_d
    move-wide/from16 v49, v14

    if-eqz v12, :cond_10

    iget-wide v14, v12, Ll/i;->a:J

    const-wide v29, 0xffffffffL

    and-long v14, v14, v29

    long-to-int v4, v14

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_e

    :cond_10
    const/4 v4, 0x0

    :goto_e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v30

    invoke-static {v9, v0}, Ll/i;->a(II)J

    move-result-wide v32

    if-nez v12, :cond_11

    move/from16 v19, v0

    const/16 v34, 0x0

    goto :goto_f

    :cond_11
    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v14

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v15

    invoke-static {v14, v15}, Ll/i;->a(II)J

    move-result-wide v14

    move/from16 v19, v0

    new-instance v0, Ll/i;

    invoke-direct {v0, v14, v15}, Ll/i;-><init>(J)V

    move-object/from16 v34, v0

    :goto_f
    const/16 v38, 0x0

    const/16 v39, 0x0

    move-object/from16 v29, v43

    move/from16 v31, v22

    move/from16 v35, v47

    move/from16 v36, v18

    move/from16 v37, v5

    invoke-virtual/range {v29 .. v39}, Lt/E;->b(ZIJLl/i;IIIZZ)Lo0/c;

    move-result-object v0

    iget-boolean v14, v0, Lo0/c;->a:Z

    move/from16 v15, v16

    if-eqz v14, :cond_14

    move/from16 v14, v20

    invoke-static {v14, v15}, Ljava/lang/Math;->max(II)I

    move-result v14

    move/from16 v15, v48

    invoke-static {v14, v15}, Ljava/lang/Math;->min(II)I

    move-result v14

    add-int v29, v18, v5

    if-eqz v12, :cond_12

    const/16 v18, 0x1

    goto :goto_10

    :cond_12
    const/16 v18, 0x0

    :goto_10
    move-object/from16 v16, v43

    move-object/from16 v17, v0

    move/from16 v19, v47

    move/from16 v20, v29

    move/from16 v21, v9

    invoke-virtual/range {v16 .. v22}, Lt/E;->a(Lo0/c;ZIIII)Lt/D;

    move-result-object v9

    move-object/from16 v12, v46

    invoke-virtual {v12, v5}, Ll/r;->a(I)V

    sub-int v5, v28, v29

    sub-int v5, v5, v23

    move-object/from16 v16, v0

    move-object/from16 v0, v45

    invoke-virtual {v0, v13}, Ll/r;->a(I)V

    if-eqz v3, :cond_13

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    sub-int/2addr v3, v7

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :goto_11
    const/16 v20, 0x1

    goto :goto_12

    :cond_13
    const/4 v3, 0x0

    goto :goto_11

    :goto_12
    add-int/lit8 v47, v47, 0x1

    add-int v29, v29, v23

    move-object/from16 v22, v3

    move/from16 v19, v5

    move/from16 v17, v13

    move v3, v15

    move/from16 v21, v3

    move/from16 v18, v29

    const/4 v5, 0x0

    const/4 v15, 0x0

    goto :goto_13

    :cond_14
    move/from16 v14, v20

    move-object/from16 v12, v46

    move/from16 v21, v48

    const/16 v20, 0x1

    move-object/from16 v16, v0

    move-object/from16 v0, v45

    move-object/from16 v22, v3

    move v3, v9

    move-object/from16 v9, p3

    :goto_13
    move-object/from16 v45, v0

    move-object/from16 p3, v9

    move-object/from16 v46, v12

    move v12, v14

    move-object/from16 v9, v16

    move/from16 v0, v19

    move/from16 v48, v21

    move/from16 v19, v3

    move v3, v13

    move/from16 v16, v15

    move-object/from16 v13, v43

    move-wide/from16 v14, v49

    move-object/from16 v43, v22

    move-object/from16 v53, v44

    move-object/from16 v44, v4

    move-object/from16 v4, v53

    goto/16 :goto_9

    :cond_15
    move-object/from16 v44, v4

    move v14, v12

    move-object/from16 v0, v45

    move-object/from16 v12, v46

    const/16 v20, 0x1

    if-eqz p3, :cond_19

    move-object/from16 v1, p3

    iget-object v2, v1, Lt/D;->a:Ls0/G;

    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    iget-object v3, v1, Lt/D;->b:Ls0/Q;

    move-object/from16 v4, v44

    invoke-virtual {v4, v2, v3}, Ll/s;->i(ILjava/lang/Object;)V

    iget v2, v0, Ll/r;->b:I

    add-int/lit8 v2, v2, -0x1

    iget-boolean v3, v1, Lt/D;->d:Z

    const-string v5, "IntList is empty."

    iget-wide v9, v1, Lt/D;->c:J

    if-eqz v3, :cond_17

    invoke-virtual {v12, v2}, Ll/r;->c(I)I

    move-result v1

    const-wide v15, 0xffffffffL

    and-long/2addr v9, v15

    long-to-int v3, v9

    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-virtual {v12, v2, v1}, Ll/r;->e(II)V

    iget v1, v0, Ll/r;->b:I

    if-eqz v1, :cond_16

    iget-object v3, v0, Ll/r;->a:[I

    const/4 v5, 0x1

    sub-int/2addr v1, v5

    aget v1, v3, v1

    add-int/2addr v1, v5

    invoke-virtual {v0, v2, v1}, Ll/r;->e(II)V

    goto :goto_14

    :cond_16
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, v5}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_17
    const-wide v1, 0xffffffffL

    and-long/2addr v1, v9

    long-to-int v1, v1

    invoke-virtual {v12, v1}, Ll/r;->a(I)V

    iget v1, v0, Ll/r;->b:I

    if-eqz v1, :cond_18

    iget-object v2, v0, Ll/r;->a:[I

    const/4 v3, 0x1

    sub-int/2addr v1, v3

    aget v1, v2, v1

    add-int/2addr v1, v3

    invoke-virtual {v0, v1}, Ll/r;->a(I)V

    goto :goto_14

    :cond_18
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, v5}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_19
    move-object/from16 v4, v44

    :goto_14
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v13, v1, [Ls0/Q;

    const/4 v2, 0x0

    :goto_15
    if-ge v2, v1, :cond_1a

    invoke-virtual {v4, v2}, Ll/s;->f(I)Ljava/lang/Object;

    move-result-object v3

    aput-object v3, v13, v2

    const/4 v3, 0x1

    add-int/2addr v2, v3

    goto :goto_15

    :cond_1a
    const/4 v3, 0x1

    iget v1, v0, Ll/r;->b:I

    new-array v15, v1, [I

    const/4 v2, 0x0

    :goto_16
    if-ge v2, v1, :cond_1b

    const/16 v26, 0x0

    aput v26, v15, v2

    add-int/2addr v2, v3

    goto :goto_16

    :cond_1b
    const/16 v26, 0x0

    iget v1, v0, Ll/r;->b:I

    new-array v10, v1, [I

    move/from16 v2, v26

    :goto_17
    if-ge v2, v1, :cond_1c

    aput v26, v10, v2

    add-int/2addr v2, v3

    const/16 v26, 0x0

    goto :goto_17

    :cond_1c
    iget-object v9, v0, Ll/r;->a:[I

    iget v6, v0, Ll/r;->b:I

    move v5, v14

    const/4 v4, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    :goto_18
    if-ge v4, v6, :cond_1d

    aget v17, v9, v4

    invoke-virtual {v12, v4}, Ll/r;->c(I)I

    move-result v18

    invoke-static/range {v40 .. v41}, LP0/a;->i(J)I

    move-result v2

    invoke-static/range {v40 .. v41}, LP0/a;->h(J)I

    move-result v3

    move-object v0, v11

    move v1, v5

    move/from16 v19, v4

    move/from16 v4, v18

    move/from16 v51, v5

    move v5, v7

    move/from16 v18, v6

    move-object/from16 v6, p1

    move/from16 v20, v7

    move-object v7, v8

    move-object/from16 v21, v8

    move-object v8, v13

    move-object/from16 v23, v9

    move-object/from16 v22, v13

    move-object/from16 v13, p4

    move v9, v14

    move-object v14, v10

    move/from16 v10, v17

    move-object/from16 v52, v11

    move-object v11, v15

    move-object/from16 v30, v12

    move-wide/from16 v28, v40

    move/from16 v12, v19

    invoke-static/range {v0 .. v12}, Lt/b;->i(Lt/b0;IIIIILs0/J;Ljava/util/List;[Ls0/Q;II[II)Ls0/I;

    move-result-object v0

    invoke-interface {v0}, Ls0/I;->k()I

    move-result v1

    invoke-interface {v0}, Ls0/I;->d()I

    move-result v2

    aput v2, v14, v19

    add-int v16, v16, v2

    move/from16 v2, v51

    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    move-result v5

    invoke-virtual {v13, v0}, LL/d;->c(Ljava/lang/Object;)V

    const/4 v0, 0x1

    add-int/lit8 v4, v19, 0x1

    move-object/from16 p4, v13

    move-object v10, v14

    move/from16 v14, v17

    move/from16 v6, v18

    move/from16 v7, v20

    move-object/from16 v8, v21

    move-object/from16 v13, v22

    move-object/from16 v9, v23

    move-wide/from16 v40, v28

    move-object/from16 v12, v30

    move-object/from16 v11, v52

    goto :goto_18

    :cond_1d
    move-object/from16 v13, p4

    move v2, v5

    move-object v14, v10

    move-object/from16 v52, v11

    invoke-virtual {v13}, LL/d;->l()Z

    move-result v0

    if-eqz v0, :cond_1e

    move-object/from16 v0, v52

    const/4 v2, 0x0

    const/16 v16, 0x0

    goto :goto_19

    :cond_1e
    move-object/from16 v0, v52

    :goto_19
    iget-object v0, v0, Lt/N;->b:Lt/g;

    invoke-interface {v0}, Lt/g;->a()F

    move-result v1

    move-object/from16 v3, p1

    invoke-interface {v3, v1}, LP0/b;->S(F)I

    move-result v1

    iget v4, v13, LL/d;->f:I

    const/4 v5, 0x1

    sub-int/2addr v4, v5

    mul-int/2addr v4, v1

    add-int v4, v4, v16

    invoke-static/range {v24 .. v25}, LP0/a;->i(J)I

    move-result v1

    invoke-static/range {v24 .. v25}, LP0/a;->g(J)I

    move-result v5

    invoke-static {v4, v1, v5}, LE1/b;->C(III)I

    move-result v1

    invoke-interface {v0, v1, v3, v14, v15}, Lt/g;->c(ILs0/J;[I[I)V

    invoke-static/range {v24 .. v25}, LP0/a;->j(J)I

    move-result v0

    invoke-static/range {v24 .. v25}, LP0/a;->h(J)I

    move-result v4

    invoke-static {v2, v0, v4}, LE1/b;->C(III)I

    move-result v0

    new-instance v2, Lt/H;

    const/4 v4, 0x0

    invoke-direct {v2, v4, v13}, Lt/H;-><init>(ILL/d;)V

    move-object/from16 v5, v27

    invoke-interface {v3, v0, v1, v5, v2}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v0

    goto :goto_1b

    :goto_1a
    sget-object v0, Lt/l;->h:Lt/l;

    invoke-interface {v3, v4, v4, v5, v0}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v0

    :goto_1b
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Ls0/K;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Ls0/K;

    iget-object v1, p0, Ls0/K;->a:Lt/N;

    iget-object p1, p1, Ls0/K;->a:Lt/N;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final f(Ls0/o;Ljava/util/List;I)I
    .locals 12

    invoke-static {p1}, Lu0/f;->l(Ls0/o;)Ljava/util/ArrayList;

    move-result-object p2

    iget-object v0, p0, Ls0/K;->a:Lt/N;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    invoke-static {v1, p2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-static {v1}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls0/G;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    const/4 v3, 0x2

    invoke-static {v3, p2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_1

    invoke-static {v3}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls0/G;

    :cond_1
    const/4 v3, 0x7

    const/4 v4, 0x0

    invoke-static {v4, p3, v3}, Lp3/l;->e(III)J

    move-result-wide v5

    iget-object v3, v0, Lt/N;->h:Lt/K;

    invoke-virtual {v3, v1, v2, v5, v6}, Lt/K;->b(Ls0/G;Ls0/G;J)V

    invoke-static {p2}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_2

    sget-object p2, Lr2/t;->d:Lr2/t;

    :cond_2
    iget v1, v0, Lt/N;->c:F

    invoke-interface {p1, v1}, LP0/b;->S(F)I

    move-result p1

    iget-object v1, v0, Lt/N;->i:LE2/m;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    move v3, v4

    move v5, v3

    move v6, v5

    move v7, v6

    :goto_1
    if-ge v3, v2, :cond_5

    invoke-interface {p2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ls0/G;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v1, v8, v9, v10}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    add-int/2addr v8, p1

    add-int/lit8 v9, v3, 0x1

    sub-int v10, v9, v6

    iget v11, v0, Lt/N;->f:I

    if-eq v10, v11, :cond_4

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v10

    if-ne v9, v10, :cond_3

    goto :goto_2

    :cond_3
    add-int/2addr v7, v8

    goto :goto_3

    :cond_4
    :goto_2
    add-int/2addr v7, v8

    sub-int/2addr v7, p1

    invoke-static {v5, v7}, Ljava/lang/Math;->max(II)I

    move-result v5

    move v6, v3

    move v7, v4

    :goto_3
    move v3, v9

    goto :goto_1

    :cond_5
    return v5
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Ls0/K;->a:Lt/N;

    invoke-virtual {v0}, Lt/N;->hashCode()I

    move-result v0

    return v0
.end method

.method public final j(Ls0/o;Ljava/util/List;I)I
    .locals 10

    invoke-static {p1}, Lu0/f;->l(Ls0/o;)Ljava/util/ArrayList;

    move-result-object p2

    iget-object v0, p0, Ls0/K;->a:Lt/N;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    invoke-static {v1, p2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-static {v1}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls0/G;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    const/4 v3, 0x2

    invoke-static {v3, p2}, Lr2/l;->J(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_1

    invoke-static {v3}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls0/G;

    :cond_1
    const/4 v3, 0x0

    const/16 v4, 0xd

    invoke-static {p3, v3, v4}, Lp3/l;->e(III)J

    move-result-wide v3

    iget-object v5, v0, Lt/N;->h:Lt/K;

    invoke-virtual {v5, v1, v2, v3, v4}, Lt/K;->b(Ls0/G;Ls0/G;J)V

    invoke-static {p2}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    if-nez p2, :cond_2

    sget-object p2, Lr2/t;->d:Lr2/t;

    :cond_2
    move-object v1, p2

    iget p2, v0, Lt/N;->c:F

    invoke-interface {p1, p2}, LP0/b;->S(F)I

    move-result v5

    iget p2, v0, Lt/N;->e:F

    invoke-interface {p1, p2}, LP0/b;->S(F)I

    move-result v6

    iget-object v2, v0, Lt/N;->k:LE2/m;

    iget-object v3, v0, Lt/N;->j:LE2/m;

    iget v7, v0, Lt/N;->f:I

    iget v8, v0, Lt/N;->g:I

    iget-object v9, v0, Lt/N;->h:Lt/K;

    move v4, p3

    invoke-static/range {v1 .. v9}, Lt/I;->b(Ljava/util/List;LD2/f;LD2/f;IIIIILt/K;)J

    move-result-wide p1

    const/16 p3, 0x20

    shr-long/2addr p1, p3

    long-to-int p1, p1

    return p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "MultiContentMeasurePolicyImpl(measurePolicy="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ls0/K;->a:Lt/N;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
