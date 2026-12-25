.class public final LJ/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/d0;

.field public static final b:LJ/d0;

.field public static final c:LJ/d0;

.field public static final d:LJ/d0;

.field public static final e:LJ/d0;

.field public static final f:LE0/o;

.field public static final g:Ljava/lang/Object;

.field public static final h:LJ/J;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LJ/d0;

    const-string v1, "provider"

    invoke-direct {v0, v1}, LJ/d0;-><init>(Ljava/lang/String;)V

    sput-object v0, LJ/d;->a:LJ/d0;

    new-instance v0, LJ/d0;

    invoke-direct {v0, v1}, LJ/d0;-><init>(Ljava/lang/String;)V

    sput-object v0, LJ/d;->b:LJ/d0;

    new-instance v0, LJ/d0;

    const-string v1, "compositionLocalMap"

    invoke-direct {v0, v1}, LJ/d0;-><init>(Ljava/lang/String;)V

    sput-object v0, LJ/d;->c:LJ/d0;

    new-instance v0, LJ/d0;

    const-string v1, "providers"

    invoke-direct {v0, v1}, LJ/d0;-><init>(Ljava/lang/String;)V

    sput-object v0, LJ/d;->d:LJ/d0;

    new-instance v0, LJ/d0;

    const-string v1, "reference"

    invoke-direct {v0, v1}, LJ/d0;-><init>(Ljava/lang/String;)V

    sput-object v0, LJ/d;->e:LJ/d0;

    new-instance v0, LE0/o;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LE0/o;-><init>(I)V

    sput-object v0, LJ/d;->f:LE0/o;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LJ/d;->g:Ljava/lang/Object;

    new-instance v0, LJ/J;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LJ/d;->h:LJ/J;

    return-void
.end method

.method public static final A(I)I
    .locals 2

    const/4 v0, 0x1

    const/4 v1, 0x2

    packed-switch p0, :pswitch_data_0

    const/4 v0, 0x3

    goto :goto_0

    :pswitch_0
    move v0, v1

    goto :goto_0

    :pswitch_1
    const/4 v0, 0x0

    :goto_0
    :pswitch_2
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_0
        :pswitch_2
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static final B(LJ/p;)LV2/c;
    .locals 3

    sget-object v0, Lu2/j;->d:Lu2/j;

    sget-object v1, LQ2/t;->e:LQ2/t;

    iget-object p0, p0, LJ/p;->b:LJ/r;

    invoke-virtual {p0}, LJ/r;->h()Lu2/i;

    move-result-object p0

    invoke-interface {p0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    check-cast v1, LQ2/X;

    new-instance v2, LQ2/Z;

    invoke-direct {v2, v1}, LQ2/Z;-><init>(LQ2/X;)V

    invoke-interface {p0, v2}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    invoke-interface {p0, v0}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p0

    invoke-static {p0}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object p0

    return-object p0
.end method

.method public static final C()J
    .locals 2

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    move-result-wide v0

    return-wide v0
.end method

.method public static final D(LJ/H0;LJ/t;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LJ/H0;->t:I

    iget v3, v0, LJ/H0;->u:I

    :goto_0
    if-ge v2, v3, :cond_8

    invoke-virtual {v0, v2}, LJ/H0;->w(I)Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, LJ/j;

    const/4 v6, -0x1

    if-eqz v5, :cond_0

    invoke-virtual/range {p0 .. p0}, LJ/H0;->o()I

    move-result v5

    iget-object v7, v0, LJ/H0;->b:[I

    invoke-virtual {v0, v2}, LJ/H0;->p(I)I

    move-result v8

    invoke-virtual {v0, v7, v8}, LJ/H0;->E([II)I

    move-result v7

    sub-int/2addr v5, v7

    check-cast v4, LJ/j;

    invoke-virtual {v1, v5, v6, v6, v4}, LJ/t;->h(IIILjava/lang/Object;)V

    :cond_0
    invoke-virtual {v0, v2}, LJ/H0;->p(I)I

    move-result v4

    iget-object v5, v0, LJ/H0;->b:[I

    invoke-virtual {v0, v5, v4}, LJ/H0;->E([II)I

    move-result v4

    iget-object v5, v0, LJ/H0;->b:[I

    add-int/lit8 v7, v2, 0x1

    invoke-virtual {v0, v7}, LJ/H0;->p(I)I

    move-result v8

    invoke-virtual {v0, v5, v8}, LJ/H0;->f([II)I

    move-result v5

    move v8, v4

    :goto_1
    if-ge v8, v5, :cond_7

    sub-int v9, v8, v4

    iget-object v10, v0, LJ/H0;->c:[Ljava/lang/Object;

    invoke-virtual {v0, v8}, LJ/H0;->g(I)I

    move-result v11

    aget-object v10, v10, v11

    instance-of v11, v10, LJ/B0;

    const-string v13, "Slot table is out of sync"

    sget-object v14, LJ/l;->a:LJ/W;

    if-eqz v11, :cond_4

    move-object v11, v10

    check-cast v11, LJ/B0;

    iget-object v15, v11, LJ/B0;->a:LJ/A0;

    instance-of v6, v15, LJ/m;

    if-nez v6, :cond_3

    invoke-virtual {v0, v2, v9}, LJ/H0;->F(II)I

    move-result v6

    invoke-virtual {v0, v6}, LJ/H0;->g(I)I

    move-result v6

    iget-object v12, v0, LJ/H0;->c:[Ljava/lang/Object;

    move/from16 v16, v3

    aget-object v3, v12, v6

    aput-object v14, v12, v6

    if-ne v10, v3, :cond_2

    invoke-virtual/range {p0 .. p0}, LJ/H0;->o()I

    move-result v3

    sub-int/2addr v3, v9

    iget-object v6, v11, LJ/B0;->b:LJ/c;

    if-eqz v6, :cond_1

    invoke-virtual {v6}, LJ/c;->a()Z

    move-result v9

    if-eqz v9, :cond_1

    invoke-virtual {v0, v6}, LJ/H0;->c(LJ/c;)I

    move-result v6

    invoke-virtual/range {p0 .. p0}, LJ/H0;->o()I

    move-result v9

    iget-object v10, v0, LJ/H0;->b:[I

    invoke-virtual {v0, v6}, LJ/H0;->q(I)I

    move-result v11

    add-int/2addr v11, v6

    invoke-virtual {v0, v11}, LJ/H0;->p(I)I

    move-result v11

    invoke-virtual {v0, v10, v11}, LJ/H0;->f([II)I

    move-result v10

    sub-int/2addr v9, v10

    goto :goto_2

    :cond_1
    const/4 v6, -0x1

    const/4 v9, -0x1

    :goto_2
    invoke-virtual {v1, v3, v6, v9, v15}, LJ/t;->h(IIILjava/lang/Object;)V

    goto :goto_3

    :cond_2
    invoke-static {v13}, LJ/d;->y(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_3
    move/from16 v16, v3

    goto :goto_3

    :cond_4
    move/from16 v16, v3

    instance-of v3, v10, LJ/s0;

    if-eqz v3, :cond_6

    invoke-virtual {v0, v2, v9}, LJ/H0;->F(II)I

    move-result v3

    invoke-virtual {v0, v3}, LJ/H0;->g(I)I

    move-result v3

    iget-object v6, v0, LJ/H0;->c:[Ljava/lang/Object;

    aget-object v9, v6, v3

    aput-object v14, v6, v3

    if-ne v10, v9, :cond_5

    check-cast v10, LJ/s0;

    invoke-virtual {v10}, LJ/s0;->d()V

    goto :goto_3

    :cond_5
    invoke-static {v13}, LJ/d;->y(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_6
    :goto_3
    add-int/lit8 v8, v8, 0x1

    move/from16 v3, v16

    const/4 v6, -0x1

    goto/16 :goto_1

    :cond_7
    move v2, v7

    goto/16 :goto_0

    :cond_8
    return-void
.end method

.method public static final E()LL/d;
    .locals 3

    sget-object v0, LJ/N0;->b:LI0/h;

    invoke-virtual {v0}, LI0/h;->i()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LL/d;

    if-nez v1, :cond_0

    new-instance v1, LL/d;

    const/4 v2, 0x0

    new-array v2, v2, [LJ/o;

    invoke-direct {v1, v2}, LL/d;-><init>([Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LI0/h;->u(Ljava/lang/Object;)V

    :cond_0
    return-object v1
.end method

.method public static final F(LD2/a;)LJ/G;
    .locals 2

    sget-object v0, LJ/N0;->a:LI0/h;

    new-instance v0, LJ/G;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LJ/G;-><init>(LD2/a;LJ/W;)V

    return-object v0
.end method

.method public static final G(ILjava/util/ArrayList;)I
    .locals 4

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    :goto_0
    if-gt v1, v0, :cond_2

    add-int v2, v1, v0

    ushr-int/lit8 v2, v2, 0x1

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LJ/P;

    iget v3, v3, LJ/P;->b:I

    invoke-static {v3, p0}, LE2/l;->f(II)I

    move-result v3

    if-gez v3, :cond_0

    add-int/lit8 v1, v2, 0x1

    goto :goto_0

    :cond_0
    if-lez v3, :cond_1

    add-int/lit8 v0, v2, -0x1

    goto :goto_0

    :cond_1
    return v2

    :cond_2
    add-int/lit8 v1, v1, 0x1

    neg-int p0, v1

    return p0
.end method

.method public static final H(LJ/p;)I
    .locals 0

    iget p0, p0, LJ/p;->P:I

    return p0
.end method

.method public static final I(Lu2/i;)LJ/X;
    .locals 1

    sget-object v0, LJ/W;->e:LJ/W;

    invoke-interface {p0, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p0

    check-cast p0, LJ/X;

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext."

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final J(LJ/p;LD2/e;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x2

    invoke-static {v0, p1}, LE2/A;->d(ILjava/lang/Object;)V

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, p0, v0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static K(LJ/H0;ILJ/H0;ZZZ)Ljava/util/List;
    .locals 21

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    invoke-virtual/range {p0 .. p1}, LJ/H0;->q(I)I

    move-result v3

    add-int v4, v1, v3

    iget-object v5, v0, LJ/H0;->b:[I

    invoke-virtual/range {p0 .. p1}, LJ/H0;->p(I)I

    move-result v6

    invoke-virtual {v0, v5, v6}, LJ/H0;->f([II)I

    move-result v5

    iget-object v6, v0, LJ/H0;->b:[I

    invoke-virtual {v0, v4}, LJ/H0;->p(I)I

    move-result v7

    invoke-virtual {v0, v6, v7}, LJ/H0;->f([II)I

    move-result v6

    sub-int v7, v6, v5

    const/4 v8, 0x1

    if-ltz v1, :cond_0

    iget-object v10, v0, LJ/H0;->b:[I

    invoke-virtual/range {p0 .. p1}, LJ/H0;->p(I)I

    move-result v11

    mul-int/lit8 v11, v11, 0x5

    add-int/2addr v11, v8

    aget v10, v10, v11

    const/high16 v11, 0xc000000

    and-int/2addr v10, v11

    if-eqz v10, :cond_0

    move v10, v8

    goto :goto_0

    :cond_0
    const/4 v10, 0x0

    :goto_0
    invoke-virtual {v2, v3}, LJ/H0;->r(I)V

    iget v11, v2, LJ/H0;->t:I

    invoke-virtual {v2, v7, v11}, LJ/H0;->s(II)V

    iget v11, v0, LJ/H0;->g:I

    if-ge v11, v4, :cond_1

    invoke-virtual {v0, v4}, LJ/H0;->u(I)V

    :cond_1
    iget v11, v0, LJ/H0;->k:I

    if-ge v11, v6, :cond_2

    invoke-virtual {v0, v6, v4}, LJ/H0;->v(II)V

    :cond_2
    iget-object v11, v2, LJ/H0;->b:[I

    iget v12, v2, LJ/H0;->t:I

    iget-object v13, v0, LJ/H0;->b:[I

    mul-int/lit8 v14, v12, 0x5

    mul-int/lit8 v15, v1, 0x5

    mul-int/lit8 v9, v4, 0x5

    invoke-static {v14, v15, v9, v13, v11}, Lr2/k;->x(III[I[I)V

    iget-object v9, v2, LJ/H0;->c:[Ljava/lang/Object;

    iget v13, v2, LJ/H0;->i:I

    iget-object v15, v0, LJ/H0;->c:[Ljava/lang/Object;

    invoke-static {v13, v5, v6, v15, v9}, Lr2/k;->y(III[Ljava/lang/Object;[Ljava/lang/Object;)V

    iget v6, v2, LJ/H0;->v:I

    add-int/lit8 v14, v14, 0x2

    aput v6, v11, v14

    sub-int v14, v12, v1

    add-int v15, v12, v3

    invoke-virtual {v2, v11, v12}, LJ/H0;->f([II)I

    move-result v16

    sub-int v16, v13, v16

    iget v8, v2, LJ/H0;->m:I

    move/from16 v17, v8

    iget v8, v2, LJ/H0;->l:I

    array-length v9, v9

    move/from16 v18, v10

    move/from16 v10, v17

    move/from16 v17, v13

    move v13, v12

    :goto_1
    if-ge v13, v15, :cond_6

    if-eq v13, v12, :cond_3

    mul-int/lit8 v19, v13, 0x5

    add-int/lit8 v19, v19, 0x2

    aget v20, v11, v19

    add-int v20, v20, v14

    aput v20, v11, v19

    :cond_3
    invoke-virtual {v2, v11, v13}, LJ/H0;->f([II)I

    move-result v19

    move/from16 v20, v15

    add-int v15, v19, v16

    if-ge v10, v13, :cond_4

    move/from16 v19, v12

    const/4 v12, 0x0

    goto :goto_2

    :cond_4
    move/from16 v19, v12

    iget v12, v2, LJ/H0;->k:I

    :goto_2
    invoke-static {v15, v12, v8, v9}, LJ/H0;->h(IIII)I

    move-result v12

    mul-int/lit8 v15, v13, 0x5

    add-int/lit8 v15, v15, 0x4

    aput v12, v11, v15

    if-ne v13, v10, :cond_5

    add-int/lit8 v10, v10, 0x1

    :cond_5
    add-int/lit8 v13, v13, 0x1

    move/from16 v12, v19

    move/from16 v15, v20

    goto :goto_1

    :cond_6
    move/from16 v19, v12

    move/from16 v20, v15

    iput v10, v2, LJ/H0;->m:I

    iget-object v8, v0, LJ/H0;->d:Ljava/util/ArrayList;

    invoke-virtual/range {p0 .. p0}, LJ/H0;->n()I

    move-result v9

    invoke-static {v8, v1, v9}, LJ/d;->q(Ljava/util/ArrayList;II)I

    move-result v8

    iget-object v9, v0, LJ/H0;->d:Ljava/util/ArrayList;

    invoke-virtual/range {p0 .. p0}, LJ/H0;->n()I

    move-result v10

    invoke-static {v9, v4, v10}, LJ/d;->q(Ljava/util/ArrayList;II)I

    move-result v4

    if-ge v8, v4, :cond_8

    iget-object v9, v0, LJ/H0;->d:Ljava/util/ArrayList;

    new-instance v10, Ljava/util/ArrayList;

    sub-int v12, v4, v8

    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    move v12, v8

    :goto_3
    if-ge v12, v4, :cond_7

    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LJ/c;

    iget v15, v13, LJ/c;->a:I

    add-int/2addr v15, v14

    iput v15, v13, LJ/c;->a:I

    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v12, v12, 0x1

    goto :goto_3

    :cond_7
    iget-object v12, v2, LJ/H0;->d:Ljava/util/ArrayList;

    iget v13, v2, LJ/H0;->t:I

    invoke-virtual/range {p2 .. p2}, LJ/H0;->n()I

    move-result v14

    invoke-static {v12, v13, v14}, LJ/d;->q(Ljava/util/ArrayList;II)I

    move-result v12

    iget-object v13, v2, LJ/H0;->d:Ljava/util/ArrayList;

    invoke-virtual {v13, v12, v10}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    invoke-virtual {v9, v8, v4}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->clear()V

    goto :goto_4

    :cond_8
    sget-object v10, Lr2/t;->d:Lr2/t;

    :goto_4
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_9

    iget-object v4, v0, LJ/H0;->e:Ljava/util/HashMap;

    iget-object v8, v2, LJ/H0;->e:Ljava/util/HashMap;

    if-eqz v4, :cond_9

    if-eqz v8, :cond_9

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v8

    const/4 v9, 0x0

    :goto_5
    if-ge v9, v8, :cond_9

    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LJ/c;

    invoke-virtual {v4, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LJ/N;

    add-int/lit8 v9, v9, 0x1

    goto :goto_5

    :cond_9
    iget v4, v2, LJ/H0;->v:I

    invoke-virtual {v2, v6}, LJ/H0;->G(I)LJ/N;

    iget-object v4, v0, LJ/H0;->b:[I

    invoke-virtual {v0, v4, v1}, LJ/H0;->x([II)I

    move-result v4

    if-nez p5, :cond_a

    const/4 v3, 0x1

    const/4 v9, 0x0

    goto :goto_7

    :cond_a
    if-eqz p3, :cond_e

    if-ltz v4, :cond_b

    const/4 v9, 0x1

    goto :goto_6

    :cond_b
    const/4 v9, 0x0

    :goto_6
    if-eqz v9, :cond_c

    invoke-virtual/range {p0 .. p0}, LJ/H0;->H()V

    iget v3, v0, LJ/H0;->t:I

    sub-int/2addr v4, v3

    invoke-virtual {v0, v4}, LJ/H0;->a(I)V

    invoke-virtual/range {p0 .. p0}, LJ/H0;->H()V

    :cond_c
    iget v3, v0, LJ/H0;->t:I

    sub-int/2addr v1, v3

    invoke-virtual {v0, v1}, LJ/H0;->a(I)V

    invoke-virtual/range {p0 .. p0}, LJ/H0;->A()Z

    move-result v1

    if-eqz v9, :cond_d

    invoke-virtual/range {p0 .. p0}, LJ/H0;->D()V

    invoke-virtual/range {p0 .. p0}, LJ/H0;->i()V

    invoke-virtual/range {p0 .. p0}, LJ/H0;->D()V

    invoke-virtual/range {p0 .. p0}, LJ/H0;->i()V

    :cond_d
    move v9, v1

    const/4 v3, 0x1

    goto :goto_7

    :cond_e
    invoke-virtual {v0, v1, v3}, LJ/H0;->B(II)Z

    move-result v9

    const/4 v3, 0x1

    sub-int/2addr v1, v3

    invoke-virtual {v0, v5, v7, v1}, LJ/H0;->C(III)V

    :goto_7
    if-nez v9, :cond_12

    iget v0, v2, LJ/H0;->o:I

    move/from16 v1, v19

    invoke-static {v11, v1}, LJ/d;->p([II)Z

    move-result v4

    if-eqz v4, :cond_f

    move v8, v3

    goto :goto_8

    :cond_f
    invoke-static {v11, v1}, LJ/d;->r([II)I

    move-result v8

    :goto_8
    add-int/2addr v0, v8

    iput v0, v2, LJ/H0;->o:I

    if-eqz p4, :cond_10

    move/from16 v12, v20

    iput v12, v2, LJ/H0;->t:I

    add-int v13, v17, v7

    iput v13, v2, LJ/H0;->i:I

    :cond_10
    if-eqz v18, :cond_11

    invoke-virtual {v2, v6}, LJ/H0;->L(I)V

    :cond_11
    return-object v10

    :cond_12
    const-string v0, "Unexpectedly removed anchors"

    invoke-static {v0}, LJ/d;->y(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public static final L(F)LJ/f0;
    .locals 1

    sget v0, LJ/b;->b:I

    new-instance v0, LJ/f0;

    invoke-direct {v0, p0}, LJ/f0;-><init>(F)V

    return-object v0
.end method

.method public static final M(I)LJ/g0;
    .locals 1

    sget v0, LJ/b;->b:I

    new-instance v0, LJ/g0;

    invoke-direct {v0, p0}, LJ/g0;-><init>(I)V

    return-object v0
.end method

.method public static final N(Ljava/lang/Object;LJ/M0;)LJ/j0;
    .locals 1

    sget v0, LJ/b;->b:I

    new-instance v0, LJ/j0;

    invoke-direct {v0, p0, p1}, LJ/j0;-><init>(Ljava/lang/Object;LJ/M0;)V

    return-object v0
.end method

.method public static synthetic O(Ljava/lang/Object;)LJ/j0;
    .locals 1

    sget-object v0, LJ/W;->i:LJ/W;

    invoke-static {p0, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p0

    return-object p0
.end method

.method public static final P(LJ/n0;LJ/p0;)Ljava/lang/Object;
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p0, LR/d;

    invoke-virtual {p0, p1}, LR/d;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, LJ/p0;->b()LJ/a1;

    move-result-object v0

    :cond_0
    check-cast v0, LJ/a1;

    invoke-interface {v0, p0}, LJ/a1;->a(LJ/n0;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final Q(LJ/p;)LJ/n;
    .locals 8

    sget-object v0, LJ/d;->e:LJ/d0;

    const/16 v1, 0xce

    invoke-virtual {p0, v1, v0}, LJ/p;->T(ILJ/d0;)V

    iget-boolean v0, p0, LJ/p;->O:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LJ/p;->H:LJ/H0;

    iget v1, v0, LJ/H0;->v:I

    invoke-virtual {v0, v1}, LJ/H0;->p(I)I

    move-result v2

    iget-object v3, v0, LJ/H0;->b:[I

    mul-int/lit8 v4, v2, 0x5

    add-int/lit8 v4, v4, 0x1

    aget v5, v3, v4

    const/high16 v6, 0x8000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    goto :goto_0

    :cond_0
    or-int/2addr v5, v6

    aput v5, v3, v4

    invoke-static {v3, v2}, LJ/d;->k([II)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, v0, LJ/H0;->b:[I

    invoke-virtual {v0, v2, v1}, LJ/H0;->x([II)I

    move-result v1

    invoke-virtual {v0, v1}, LJ/H0;->L(I)V

    :cond_1
    :goto_0
    invoke-virtual {p0}, LJ/p;->E()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LJ/m;

    if-eqz v1, :cond_2

    check-cast v0, LJ/m;

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_3

    new-instance v0, LJ/m;

    new-instance v7, LJ/n;

    iget v3, p0, LJ/p;->P:I

    iget-boolean v4, p0, LJ/p;->p:Z

    iget-boolean v5, p0, LJ/p;->B:Z

    iget-object v1, p0, LJ/p;->g:LJ/u;

    iget-object v6, v1, LJ/u;->s:LJ/x;

    move-object v1, v7

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LJ/n;-><init>(LJ/p;IZZLJ/x;)V

    invoke-direct {v0, v7}, LJ/m;-><init>(LJ/n;)V

    invoke-virtual {p0, v0}, LJ/p;->g0(Ljava/lang/Object;)V

    :cond_3
    invoke-virtual {p0}, LJ/p;->n()LJ/n0;

    move-result-object v1

    iget-object v0, v0, LJ/m;->d:LJ/n;

    iget-object v2, v0, LJ/n;->f:LJ/j0;

    invoke-virtual {v2, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, LJ/p;->q(Z)V

    return-object v0
.end method

.method public static final R(Ljava/lang/Object;LJ/p;)LJ/c0;
    .locals 2

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LJ/l;->a:LJ/W;

    if-ne v0, v1, :cond_0

    sget-object v0, LJ/W;->i:LJ/W;

    invoke-static {p0, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    invoke-virtual {p1, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_0
    check-cast v0, LJ/c0;

    invoke-interface {v0, p0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final S(LJ/H0;LJ/t;)V
    .locals 9

    iget v0, p0, LJ/H0;->t:I

    invoke-virtual {p0, v0}, LJ/H0;->p(I)I

    move-result v0

    iget-object v1, p0, LJ/H0;->b:[I

    invoke-virtual {p0, v1, v0}, LJ/H0;->f([II)I

    move-result v0

    iget-object v1, p0, LJ/H0;->b:[I

    iget v2, p0, LJ/H0;->t:I

    invoke-virtual {p0, v2}, LJ/H0;->q(I)I

    move-result v3

    add-int/2addr v3, v2

    invoke-virtual {p0, v3}, LJ/H0;->p(I)I

    move-result v2

    invoke-virtual {p0, v1, v2}, LJ/H0;->f([II)I

    move-result v1

    :goto_0
    if-ge v0, v1, :cond_5

    iget-object v2, p0, LJ/H0;->c:[Ljava/lang/Object;

    invoke-virtual {p0, v0}, LJ/H0;->g(I)I

    move-result v3

    aget-object v2, v2, v3

    instance-of v3, v2, LJ/j;

    const/4 v4, -0x1

    if-eqz v3, :cond_1

    invoke-virtual {p0}, LJ/H0;->o()I

    move-result v3

    sub-int/2addr v3, v0

    move-object v5, v2

    check-cast v5, LJ/j;

    iget-object v6, p1, LJ/t;->g:Ljava/lang/Object;

    check-cast v6, Ll/D;

    if-nez v6, :cond_0

    sget v6, Ll/H;->a:I

    new-instance v6, Ll/D;

    invoke-direct {v6}, Ll/D;-><init>()V

    iput-object v6, p1, LJ/t;->g:Ljava/lang/Object;

    :cond_0
    invoke-virtual {v6, v5}, Ll/D;->d(Ljava/lang/Object;)I

    move-result v7

    iget-object v6, v6, Ll/D;->b:[Ljava/lang/Object;

    aput-object v5, v6, v7

    invoke-virtual {p1, v3, v4, v4, v5}, LJ/t;->h(IIILjava/lang/Object;)V

    :cond_1
    instance-of v3, v2, LJ/B0;

    if-eqz v3, :cond_3

    invoke-virtual {p0}, LJ/H0;->o()I

    move-result v3

    sub-int/2addr v3, v0

    move-object v5, v2

    check-cast v5, LJ/B0;

    iget-object v6, v5, LJ/B0;->b:LJ/c;

    if-eqz v6, :cond_2

    invoke-virtual {v6}, LJ/c;->a()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-virtual {p0, v6}, LJ/H0;->c(LJ/c;)I

    move-result v4

    invoke-virtual {p0}, LJ/H0;->o()I

    move-result v6

    iget-object v7, p0, LJ/H0;->b:[I

    invoke-virtual {p0, v4}, LJ/H0;->q(I)I

    move-result v8

    add-int/2addr v8, v4

    invoke-virtual {p0, v8}, LJ/H0;->p(I)I

    move-result v8

    invoke-virtual {p0, v7, v8}, LJ/H0;->f([II)I

    move-result v7

    sub-int/2addr v6, v7

    goto :goto_1

    :cond_2
    move v6, v4

    :goto_1
    iget-object v5, v5, LJ/B0;->a:LJ/A0;

    invoke-virtual {p1, v3, v4, v6, v5}, LJ/t;->h(IIILjava/lang/Object;)V

    :cond_3
    instance-of v3, v2, LJ/s0;

    if-eqz v3, :cond_4

    check-cast v2, LJ/s0;

    invoke-virtual {v2}, LJ/s0;->d()V

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_5
    invoke-virtual {p0}, LJ/H0;->A()Z

    return-void
.end method

.method public static final T(Z)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    const-string p0, "Check failed"

    invoke-static {p0}, LJ/d;->y(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static final U(Ljava/util/ArrayList;II)I
    .locals 4

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v1, 0x0

    :goto_0
    if-gt v1, v0, :cond_3

    add-int v2, v1, v0

    ushr-int/lit8 v2, v2, 0x1

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LJ/c;

    iget v3, v3, LJ/c;->a:I

    if-gez v3, :cond_0

    add-int/2addr v3, p2

    :cond_0
    invoke-static {v3, p1}, LE2/l;->f(II)I

    move-result v3

    if-gez v3, :cond_1

    add-int/lit8 v1, v2, 0x1

    goto :goto_0

    :cond_1
    if-lez v3, :cond_2

    add-int/lit8 v0, v2, -0x1

    goto :goto_0

    :cond_2
    return v2

    :cond_3
    add-int/lit8 v1, v1, 0x1

    neg-int p0, v1

    return p0
.end method

.method public static final V(LD2/e;LJ/p;Ljava/lang/Object;)V
    .locals 1

    iget-boolean v0, p1, LJ/p;->O:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p1, p2}, LJ/p;->f0(Ljava/lang/Object;)V

    invoke-virtual {p1, p2, p0}, LJ/p;->b(Ljava/lang/Object;LD2/e;)V

    :cond_1
    return-void
.end method

.method public static final W(LD2/a;)LA/G;
    .locals 2

    new-instance v0, LJ/V0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LJ/V0;-><init>(LD2/a;Lu2/d;)V

    new-instance p0, LA/G;

    invoke-direct {p0, v0}, LA/G;-><init>(LD2/e;)V

    return-object p0
.end method

.method public static final X(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final Y(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final Z(I)I
    .locals 3

    const v0, 0x12492492

    and-int/2addr v0, p0

    const v1, 0x24924924

    and-int/2addr v1, p0

    const v2, -0x36db6db7

    and-int/2addr p0, v2

    shr-int/lit8 v2, v1, 0x1

    or-int/2addr v2, v0

    or-int/2addr p0, v2

    shl-int/lit8 v0, v0, 0x1

    and-int/2addr v0, v1

    or-int/2addr p0, v0

    return p0
.end method

.method public static final a(LJ/q0;LR/a;LJ/p;I)V
    .locals 10

    const v0, -0x50862cb8

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    invoke-virtual {p2}, LJ/p;->n()LJ/n0;

    move-result-object v0

    sget-object v1, LJ/d;->b:LJ/d0;

    const/16 v2, 0xc9

    invoke-virtual {p2, v2, v1}, LJ/p;->T(ILJ/d0;)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LJ/l;->a:LJ/W;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    move-object v1, v3

    goto :goto_0

    :cond_0
    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>"

    invoke-static {v2, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, LJ/a1;

    :goto_0
    iget-object v2, p0, LJ/q0;->a:LJ/p0;

    invoke-virtual {v2, p0, v1}, LJ/p0;->c(LJ/q0;LJ/a1;)LJ/a1;

    move-result-object v4

    invoke-virtual {v4, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p2, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    iget-boolean v5, p2, LJ/p;->O:Z

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v5, :cond_6

    iget-boolean v1, p0, LJ/q0;->f:Z

    if-nez v1, :cond_2

    move-object v1, v0

    check-cast v1, LR/d;

    invoke-virtual {v1, v2}, LR/d;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    :cond_2
    check-cast v0, LR/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    iget-object v5, v0, LO/c;->d:LO/m;

    invoke-virtual {v5, v1, v7, v2, v4}, LO/m;->u(IILjava/lang/Object;Ljava/lang/Object;)LN1/h;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_1

    :cond_3
    new-instance v2, LR/d;

    iget-object v4, v1, LN1/h;->f:Ljava/lang/Object;

    check-cast v4, LO/m;

    iget v0, v0, LO/c;->e:I

    iget v1, v1, LN1/h;->e:I

    add-int/2addr v0, v1

    invoke-direct {v2, v4, v0}, LO/c;-><init>(LO/m;I)V

    move-object v0, v2

    :cond_4
    :goto_1
    iput-boolean v6, p2, LJ/p;->I:Z

    :cond_5
    move v1, v7

    goto :goto_4

    :cond_6
    iget-object v5, p2, LJ/p;->F:LJ/E0;

    iget v8, v5, LJ/E0;->g:I

    iget-object v9, v5, LJ/E0;->b:[I

    invoke-virtual {v5, v9, v8}, LJ/E0;->b([II)Ljava/lang/Object;

    move-result-object v5

    const-string v8, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"

    invoke-static {v8, v5}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v5, LJ/n0;

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v8

    if-eqz v8, :cond_7

    if-nez v1, :cond_8

    :cond_7
    iget-boolean v1, p0, LJ/q0;->f:Z

    if-nez v1, :cond_9

    move-object v1, v0

    check-cast v1, LR/d;

    invoke-virtual {v1, v2}, LR/d;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_2

    :cond_8
    move-object v0, v5

    goto :goto_3

    :cond_9
    :goto_2
    check-cast v0, LR/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    iget-object v8, v0, LO/c;->d:LO/m;

    invoke-virtual {v8, v1, v7, v2, v4}, LO/m;->u(IILjava/lang/Object;Ljava/lang/Object;)LN1/h;

    move-result-object v1

    if-nez v1, :cond_a

    goto :goto_3

    :cond_a
    new-instance v2, LR/d;

    iget-object v4, v1, LN1/h;->f:Ljava/lang/Object;

    check-cast v4, LO/m;

    iget v0, v0, LO/c;->e:I

    iget v1, v1, LN1/h;->e:I

    add-int/2addr v0, v1

    invoke-direct {v2, v4, v0}, LO/c;-><init>(LO/m;I)V

    move-object v0, v2

    :goto_3
    iget-boolean v1, p2, LJ/p;->x:Z

    if-nez v1, :cond_b

    if-eq v5, v0, :cond_5

    :cond_b
    move v1, v6

    :goto_4
    if-eqz v1, :cond_c

    iget-boolean v2, p2, LJ/p;->O:Z

    if-nez v2, :cond_c

    invoke-virtual {p2, v0}, LJ/p;->J(LJ/n0;)V

    :cond_c
    iget-boolean v2, p2, LJ/p;->v:Z

    iget-object v4, p2, LJ/p;->w:LJ/O;

    invoke-virtual {v4, v2}, LJ/O;->b(I)V

    iput-boolean v1, p2, LJ/p;->v:Z

    iput-object v0, p2, LJ/p;->J:LJ/n0;

    sget-object v1, LJ/d;->c:LJ/d0;

    const/16 v2, 0xca

    invoke-virtual {p2, v2, v7, v1, v0}, LJ/p;->R(IILjava/lang/Object;Ljava/lang/Object;)V

    shr-int/lit8 v0, p3, 0x3

    and-int/lit8 v0, v0, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    invoke-virtual {v4}, LJ/O;->a()I

    move-result v0

    if-eqz v0, :cond_d

    goto :goto_5

    :cond_d
    move v6, v7

    :goto_5
    iput-boolean v6, p2, LJ/p;->v:Z

    iput-object v3, p2, LJ/p;->J:LJ/n0;

    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_e

    new-instance v0, LC/Q;

    const/4 v1, 0x3

    invoke-direct {v0, p3, v1, p0, p1}, LC/Q;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static final a0([LJ/q0;LJ/n0;LJ/n0;)LR/d;
    .locals 6

    sget-object v0, LR/d;->g:LR/d;

    new-instance v1, LR/c;

    invoke-direct {v1, v0}, LR/c;-><init>(LR/d;)V

    array-length v0, p0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    aget-object v3, p0, v2

    iget-object v4, v3, LJ/q0;->a:LJ/p0;

    iget-boolean v5, v3, LJ/q0;->f:Z

    if-nez v5, :cond_0

    move-object v5, p1

    check-cast v5, LR/d;

    invoke-virtual {v5, v4}, LR/d;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    :cond_0
    move-object v5, p2

    check-cast v5, LR/d;

    invoke-virtual {v5, v4}, LR/d;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LJ/a1;

    invoke-virtual {v4, v3, v5}, LJ/p0;->c(LJ/q0;LJ/a1;)LJ/a1;

    move-result-object v3

    invoke-virtual {v1, v4, v3}, LR/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {v1}, LR/c;->a()LR/d;

    move-result-object p0

    return-object p0
.end method

.method public static final b([LJ/q0;LR/a;LJ/p;I)V
    .locals 7

    const v0, -0x52e5dee3

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    invoke-virtual {p2}, LJ/p;->n()LJ/n0;

    move-result-object v0

    sget-object v1, LJ/d;->b:LJ/d0;

    const/16 v2, 0xc9

    invoke-virtual {p2, v2, v1}, LJ/p;->T(ILJ/d0;)V

    iget-boolean v1, p2, LJ/p;->O:Z

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    sget-object v1, LR/d;->g:LR/d;

    invoke-static {p0, v0, v1}, LJ/d;->a0([LJ/q0;LJ/n0;LJ/n0;)LR/d;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LJ/p;->e0(LJ/n0;LR/d;)LR/d;

    move-result-object v0

    iput-boolean v2, p2, LJ/p;->I:Z

    :cond_0
    :goto_0
    move v1, v3

    goto :goto_2

    :cond_1
    iget-object v1, p2, LJ/p;->F:LJ/E0;

    iget v4, v1, LJ/E0;->g:I

    invoke-virtual {v1, v4, v3}, LJ/E0;->g(II)Ljava/lang/Object;

    move-result-object v1

    const-string v4, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"

    invoke-static {v4, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, LJ/n0;

    iget-object v5, p2, LJ/p;->F:LJ/E0;

    iget v6, v5, LJ/E0;->g:I

    invoke-virtual {v5, v6, v2}, LJ/E0;->g(II)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v5, LJ/n0;

    invoke-static {p0, v0, v5}, LJ/d;->a0([LJ/q0;LJ/n0;LJ/n0;)LR/d;

    move-result-object v4

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v6

    if-eqz v6, :cond_3

    iget-boolean v6, p2, LJ/p;->x:Z

    if-nez v6, :cond_3

    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_1

    :cond_2
    iget v0, p2, LJ/p;->k:I

    iget-object v4, p2, LJ/p;->F:LJ/E0;

    invoke-virtual {v4}, LJ/E0;->l()I

    move-result v4

    add-int/2addr v4, v0

    iput v4, p2, LJ/p;->k:I

    move-object v0, v1

    goto :goto_0

    :cond_3
    :goto_1
    invoke-virtual {p2, v0, v4}, LJ/p;->e0(LJ/n0;LR/d;)LR/d;

    move-result-object v0

    iget-boolean v4, p2, LJ/p;->x:Z

    if-nez v4, :cond_4

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    :cond_4
    move v1, v2

    :goto_2
    if-eqz v1, :cond_5

    iget-boolean v4, p2, LJ/p;->O:Z

    if-nez v4, :cond_5

    invoke-virtual {p2, v0}, LJ/p;->J(LJ/n0;)V

    :cond_5
    iget-boolean v4, p2, LJ/p;->v:Z

    iget-object v5, p2, LJ/p;->w:LJ/O;

    invoke-virtual {v5, v4}, LJ/O;->b(I)V

    iput-boolean v1, p2, LJ/p;->v:Z

    iput-object v0, p2, LJ/p;->J:LJ/n0;

    sget-object v1, LJ/d;->c:LJ/d0;

    const/16 v4, 0xca

    invoke-virtual {p2, v4, v3, v1, v0}, LJ/p;->R(IILjava/lang/Object;Ljava/lang/Object;)V

    shr-int/lit8 v0, p3, 0x3

    and-int/lit8 v0, v0, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v3}, LJ/p;->q(Z)V

    invoke-virtual {p2, v3}, LJ/p;->q(Z)V

    invoke-virtual {v5}, LJ/O;->a()I

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_3

    :cond_6
    move v2, v3

    :goto_3
    iput-boolean v2, p2, LJ/p;->v:Z

    const/4 v0, 0x0

    iput-object v0, p2, LJ/p;->J:LJ/n0;

    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_7

    new-instance v0, LC/Q;

    const/4 v1, 0x2

    invoke-direct {v0, p3, v1, p0, p1}, LC/Q;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_7
    return-void
.end method

.method public static final c(Ljava/lang/Object;LD2/c;LJ/p;)V
    .locals 1

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p0, :cond_0

    sget-object p0, LJ/l;->a:LJ/W;

    if-ne v0, p0, :cond_1

    :cond_0
    new-instance v0, LJ/H;

    invoke-direct {v0, p1}, LJ/H;-><init>(LD2/c;)V

    invoke-virtual {p2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v0, LJ/H;

    return-void
.end method

.method public static final d(Ljava/lang/Object;Ljava/lang/Object;LD2/c;LJ/p;)V
    .locals 0

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p3, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_0

    sget-object p0, LJ/l;->a:LJ/W;

    if-ne p1, p0, :cond_1

    :cond_0
    new-instance p1, LJ/H;

    invoke-direct {p1, p2}, LJ/H;-><init>(LD2/c;)V

    invoke-virtual {p3, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, LJ/H;

    return-void
.end method

.method public static final e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/c;LJ/p;)V
    .locals 0

    invoke-virtual {p4, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p4, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p4, p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_0

    sget-object p0, LJ/l;->a:LJ/W;

    if-ne p1, p0, :cond_1

    :cond_0
    new-instance p1, LJ/H;

    invoke-direct {p1, p3}, LJ/H;-><init>(LD2/c;)V

    invoke-virtual {p4, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, LJ/H;

    return-void
.end method

.method public static final f([Ljava/lang/Object;LD2/c;LJ/p;)V
    .locals 4

    array-length v0, p0

    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    array-length v0, p0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v3, p0, v1

    invoke-virtual {p2, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p0

    if-nez v2, :cond_1

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne p0, v0, :cond_2

    :cond_1
    new-instance p0, LJ/H;

    invoke-direct {p0, p1}, LJ/H;-><init>(LD2/c;)V

    invoke-virtual {p2, p0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2
    return-void
.end method

.method public static final g(LD2/e;LJ/p;Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p1, LJ/p;->b:LJ/r;

    invoke-virtual {v0}, LJ/r;->h()Lu2/i;

    move-result-object v0

    invoke-virtual {p1, p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez p2, :cond_0

    sget-object p2, LJ/l;->a:LJ/W;

    if-ne v1, p2, :cond_1

    :cond_0
    new-instance v1, LJ/T;

    invoke-direct {v1, v0, p0}, LJ/T;-><init>(Lu2/i;LD2/e;)V

    invoke-virtual {p1, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v1, LJ/T;

    return-void
.end method

.method public static final h(Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V
    .locals 1

    iget-object v0, p3, LJ/p;->b:LJ/r;

    invoke-virtual {v0}, LJ/r;->h()Lu2/i;

    move-result-object v0

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p3, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_0

    sget-object p0, LJ/l;->a:LJ/W;

    if-ne p1, p0, :cond_1

    :cond_0
    new-instance p1, LJ/T;

    invoke-direct {p1, v0, p2}, LJ/T;-><init>(Lu2/i;LD2/e;)V

    invoke-virtual {p3, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, LJ/T;

    return-void
.end method

.method public static final i(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V
    .locals 1

    iget-object v0, p4, LJ/p;->b:LJ/r;

    invoke-virtual {v0}, LJ/r;->h()Lu2/i;

    move-result-object v0

    invoke-virtual {p4, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p4, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p4, p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_0

    sget-object p0, LJ/l;->a:LJ/W;

    if-ne p1, p0, :cond_1

    :cond_0
    new-instance p1, LJ/T;

    invoke-direct {p1, v0, p3}, LJ/T;-><init>(Lu2/i;LD2/e;)V

    invoke-virtual {p4, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, LJ/T;

    return-void
.end method

.method public static final j(LD2/a;LJ/p;)V
    .locals 11

    iget-object p1, p1, LJ/p;->L:LK/b;

    iget-object p1, p1, LK/b;->b:LK/a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LK/v;->c:LK/v;

    iget-object p1, p1, LK/a;->p:LK/D;

    invoke-virtual {p1, v0}, LK/D;->j0(LK/C;)V

    const/4 v1, 0x0

    invoke-static {p1, v1, p0}, Lp3/d;->Q(LK/D;ILjava/lang/Object;)V

    iget p0, p1, LK/D;->v:I

    iget v2, v0, LK/C;->a:I

    invoke-static {p1, v2}, LK/D;->c0(LK/D;I)I

    move-result v3

    iget v4, v0, LK/C;->b:I

    if-ne p0, v3, :cond_0

    iget p0, p1, LK/D;->w:I

    invoke-static {p1, v4}, LK/D;->c0(LK/D;I)I

    move-result v3

    if-ne p0, v3, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    move v3, v1

    move v5, v3

    :goto_0
    const/4 v6, 0x1

    const-string v7, ", "

    if-ge v3, v2, :cond_3

    shl-int/2addr v6, v3

    iget v8, p1, LK/D;->v:I

    and-int/2addr v6, v8

    if-eqz v6, :cond_2

    if-lez v5, :cond_1

    invoke-virtual {p0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    invoke-virtual {v0, v3}, LK/C;->b(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v5, v5, 0x1

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v2, "StringBuilder().apply(builderAction).toString()"

    invoke-static {p0, v2}, LB/j;->o(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move v8, v1

    :goto_1
    if-ge v1, v4, :cond_6

    shl-int v9, v6, v1

    iget v10, p1, LK/D;->w:I

    and-int/2addr v9, v10

    if-eqz v9, :cond_5

    if-lez v5, :cond_4

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4
    invoke-virtual {v0, v1}, LK/v;->c(I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v8, v8, 0x1

    :cond_5
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_6
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Error while pushing "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ". Not all arguments were provided. Missing "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " int arguments ("

    const-string v2, ") and "

    invoke-static {v1, v5, v0, p0, v2}, LB/j;->x(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, " object arguments ("

    const-string v0, ")."

    invoke-static {v1, v8, p0, p1, v0}, LB/j;->z(Ljava/lang/StringBuilder;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static final k([II)Z
    .locals 1

    mul-int/lit8 p1, p1, 0x5

    const/4 v0, 0x1

    add-int/2addr p1, v0

    aget p0, p0, p1

    const/high16 p1, 0x4000000

    and-int/2addr p0, p1

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public static final l([II)I
    .locals 0

    mul-int/lit8 p1, p1, 0x5

    add-int/lit8 p1, p1, 0x4

    aget p0, p0, p1

    return p0
.end method

.method public static final m([II)I
    .locals 0

    mul-int/lit8 p1, p1, 0x5

    add-int/lit8 p1, p1, 0x3

    aget p0, p0, p1

    return p0
.end method

.method public static final n([II)Z
    .locals 1

    mul-int/lit8 p1, p1, 0x5

    const/4 v0, 0x1

    add-int/2addr p1, v0

    aget p0, p0, p1

    const/high16 p1, 0x10000000

    and-int/2addr p0, p1

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public static final o([II)Z
    .locals 1

    mul-int/lit8 p1, p1, 0x5

    const/4 v0, 0x1

    add-int/2addr p1, v0

    aget p0, p0, p1

    const/high16 p1, 0x20000000

    and-int/2addr p0, p1

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public static final p([II)Z
    .locals 1

    mul-int/lit8 p1, p1, 0x5

    const/4 v0, 0x1

    add-int/2addr p1, v0

    aget p0, p0, p1

    const/high16 p1, 0x40000000    # 2.0f

    and-int/2addr p0, p1

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public static final q(Ljava/util/ArrayList;II)I
    .locals 0

    invoke-static {p0, p1, p2}, LJ/d;->U(Ljava/util/ArrayList;II)I

    move-result p0

    if-ltz p0, :cond_0

    goto :goto_0

    :cond_0
    add-int/lit8 p0, p0, 0x1

    neg-int p0, p0

    :goto_0
    return p0
.end method

.method public static final r([II)I
    .locals 0

    mul-int/lit8 p1, p1, 0x5

    add-int/lit8 p1, p1, 0x1

    aget p0, p0, p1

    const p1, 0x3ffffff

    and-int/2addr p0, p1

    return p0
.end method

.method public static final s([II)I
    .locals 0

    mul-int/lit8 p1, p1, 0x5

    add-int/lit8 p1, p1, 0x2

    aget p0, p0, p1

    return p0
.end method

.method public static final t(Ljava/util/ArrayList;II)V
    .locals 1

    invoke-static {p1, p0}, LJ/d;->G(ILjava/util/ArrayList;)I

    move-result p1

    if-gez p1, :cond_0

    add-int/lit8 p1, p1, 0x1

    neg-int p1, p1

    :cond_0
    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge p1, v0, :cond_1

    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ/P;

    iget v0, v0, LJ/P;->b:I

    if-ge v0, p2, :cond_1

    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final u([II)I
    .locals 1

    mul-int/lit8 p1, p1, 0x5

    add-int/lit8 v0, p1, 0x4

    aget v0, p0, v0

    add-int/lit8 p1, p1, 0x1

    aget p0, p0, p1

    shr-int/lit8 p0, p0, 0x1c

    invoke-static {p0}, LJ/d;->A(I)I

    move-result p0

    add-int/2addr p0, v0

    return p0
.end method

.method public static final v(II[I)V
    .locals 1

    if-ltz p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, LJ/d;->T(Z)V

    mul-int/lit8 p0, p0, 0x5

    add-int/lit8 p0, p0, 0x3

    aput p1, p2, p0

    return-void
.end method

.method public static final w(II[I)V
    .locals 2

    const/4 v0, 0x1

    if-ltz p1, :cond_0

    const v1, 0x3ffffff

    if-ge p1, v1, :cond_0

    move v1, v0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, LJ/d;->T(Z)V

    mul-int/lit8 p0, p0, 0x5

    add-int/2addr p0, v0

    aget v0, p2, p0

    const/high16 v1, -0x4000000

    and-int/2addr v0, v1

    or-int/2addr p1, v0

    aput p1, p2, p0

    return-void
.end method

.method public static final x(LT2/O;LJ/p;)LJ/c0;
    .locals 7

    sget-object v0, Lu2/j;->d:Lu2/j;

    invoke-interface {p0}, LT2/O;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p1, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LJ/l;->a:LJ/W;

    const/4 v5, 0x0

    if-nez v2, :cond_0

    if-ne v3, v4, :cond_1

    :cond_0
    new-instance v3, LJ/T0;

    invoke-direct {v3, v0, p0, v5}, LJ/T0;-><init>(Lu2/i;LT2/O;Lu2/d;)V

    invoke-virtual {p1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, LD2/e;

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_2

    sget-object v2, LJ/W;->i:LJ/W;

    invoke-static {v1, v2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    invoke-virtual {p1, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2
    check-cast v2, LJ/c0;

    invoke-virtual {p1, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v1, :cond_3

    if-ne v6, v4, :cond_4

    :cond_3
    new-instance v6, LJ/P0;

    invoke-direct {v6, v3, v2, v5}, LJ/P0;-><init>(LD2/e;LJ/c0;Lu2/d;)V

    invoke-virtual {p1, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    check-cast v6, LD2/e;

    invoke-static {p0, v0, v6, p1}, LJ/d;->h(Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V

    return-object v2
.end method

.method public static final y(Ljava/lang/String;)V
    .locals 3

    new-instance v0, LJ/k;

    const-string v1, "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("

    const-string v2, "). Please report to Google or use https://goo.gle/compose-feedback"

    invoke-static {v1, p0, v2}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, LJ/k;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final z(Ljava/lang/String;)V
    .locals 3

    new-instance v0, LJ/k;

    const-string v1, "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("

    const-string v2, "). Please report to Google or use https://goo.gle/compose-feedback"

    invoke-static {v1, p0, v2}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, LJ/k;-><init>(Ljava/lang/String;)V

    throw v0
.end method
