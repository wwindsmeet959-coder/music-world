.class public final Lr2/B;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:Ljava/lang/Object;

.field public f:Ljava/util/Iterator;

.field public g:I

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Ljava/util/Iterator;


# direct methods
.method public constructor <init>(IILjava/util/Iterator;Lu2/d;)V
    .locals 0

    iput p1, p0, Lr2/B;->j:I

    iput p2, p0, Lr2/B;->k:I

    iput-object p3, p0, Lr2/B;->l:Ljava/util/Iterator;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, Lr2/B;

    iget-object v1, p0, Lr2/B;->l:Ljava/util/Iterator;

    iget v2, p0, Lr2/B;->j:I

    iget v3, p0, Lr2/B;->k:I

    invoke-direct {v0, v2, v3, v1, p2}, Lr2/B;-><init>(IILjava/util/Iterator;Lu2/d;)V

    iput-object p1, v0, Lr2/B;->i:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LM2/k;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr2/B;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr2/B;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr2/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr2/B;->h:I

    const/4 v3, 0x1

    const/4 v4, 0x5

    const/4 v5, 0x4

    const/4 v6, 0x3

    const/4 v7, 0x2

    iget v8, v0, Lr2/B;->k:I

    iget v9, v0, Lr2/B;->j:I

    const/4 v10, 0x0

    if-eqz v2, :cond_5

    if-eq v2, v3, :cond_4

    if-eq v2, v7, :cond_0

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    :cond_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-object v2, v0, Lr2/B;->e:Ljava/lang/Object;

    check-cast v2, Lr2/z;

    iget-object v3, v0, Lr2/B;->i:Ljava/lang/Object;

    check-cast v3, LM2/k;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual {v2, v8}, Lr2/z;->g(I)V

    goto/16 :goto_4

    :cond_3
    iget-object v2, v0, Lr2/B;->f:Ljava/util/Iterator;

    iget-object v7, v0, Lr2/B;->e:Ljava/lang/Object;

    check-cast v7, Lr2/z;

    iget-object v11, v0, Lr2/B;->i:Ljava/lang/Object;

    check-cast v11, LM2/k;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-virtual {v7, v8}, Lr2/z;->g(I)V

    goto/16 :goto_2

    :cond_4
    iget v2, v0, Lr2/B;->g:I

    iget-object v4, v0, Lr2/B;->f:Ljava/util/Iterator;

    iget-object v5, v0, Lr2/B;->e:Ljava/lang/Object;

    check-cast v5, Ljava/util/ArrayList;

    iget-object v5, v0, Lr2/B;->i:Ljava/lang/Object;

    check-cast v5, LM2/k;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6, v9}, Ljava/util/ArrayList;-><init>(I)V

    move v12, v2

    goto :goto_1

    :cond_5
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v0, Lr2/B;->i:Ljava/lang/Object;

    check-cast v2, LM2/k;

    const/16 v11, 0x400

    if-le v9, v11, :cond_6

    goto :goto_0

    :cond_6
    move v11, v9

    :goto_0
    sub-int v12, v8, v9

    iget-object v13, v0, Lr2/B;->l:Ljava/util/Iterator;

    const/4 v14, 0x0

    if-ltz v12, :cond_a

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6, v11}, Ljava/util/ArrayList;-><init>(I)V

    move-object v5, v2

    move-object v4, v13

    move v2, v14

    :cond_7
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    if-lez v2, :cond_8

    add-int/lit8 v2, v2, -0x1

    goto :goto_1

    :cond_8
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-ne v8, v9, :cond_7

    iput-object v5, v0, Lr2/B;->i:Ljava/lang/Object;

    iput-object v6, v0, Lr2/B;->e:Ljava/lang/Object;

    iput-object v4, v0, Lr2/B;->f:Ljava/util/Iterator;

    iput v12, v0, Lr2/B;->g:I

    iput v3, v0, Lr2/B;->h:I

    invoke-virtual {v5, v6, v0}, LM2/k;->b(Ljava/lang/Object;Lw2/h;)V

    return-object v1

    :cond_9
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_12

    iput-object v10, v0, Lr2/B;->i:Ljava/lang/Object;

    iput-object v10, v0, Lr2/B;->e:Ljava/lang/Object;

    iput-object v10, v0, Lr2/B;->f:Ljava/util/Iterator;

    iput v7, v0, Lr2/B;->h:I

    invoke-virtual {v5, v6, v0}, LM2/k;->b(Ljava/lang/Object;Lw2/h;)V

    return-object v1

    :cond_a
    new-instance v7, Lr2/z;

    new-array v11, v11, [Ljava/lang/Object;

    invoke-direct {v7, v11, v14}, Lr2/z;-><init>([Ljava/lang/Object;I)V

    move-object v11, v2

    move-object v2, v13

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    invoke-virtual {v7}, Lr2/z;->a()I

    move-result v13

    iget v14, v7, Lr2/z;->e:I

    if-eq v13, v14, :cond_f

    iget v13, v7, Lr2/z;->f:I

    iget v15, v7, Lr2/z;->g:I

    add-int/2addr v13, v15

    rem-int/2addr v13, v14

    iget-object v4, v7, Lr2/z;->d:[Ljava/lang/Object;

    aput-object v12, v4, v13

    add-int/lit8 v15, v15, 0x1

    iput v15, v7, Lr2/z;->g:I

    invoke-virtual {v7}, Lr2/z;->a()I

    move-result v12

    if-ne v12, v14, :cond_d

    iget v12, v7, Lr2/z;->g:I

    if-ge v12, v9, :cond_e

    shr-int/lit8 v12, v14, 0x1

    add-int/2addr v14, v12

    add-int/2addr v14, v3

    if-le v14, v9, :cond_b

    move v14, v9

    :cond_b
    iget v12, v7, Lr2/z;->f:I

    if-nez v12, :cond_c

    invoke-static {v4, v14}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v4

    const-string v12, "copyOf(...)"

    invoke-static {v12, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_3

    :cond_c
    new-array v4, v14, [Ljava/lang/Object;

    invoke-virtual {v7, v4}, Lr2/z;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v4

    :goto_3
    new-instance v12, Lr2/z;

    iget v7, v7, Lr2/z;->g:I

    invoke-direct {v12, v4, v7}, Lr2/z;-><init>([Ljava/lang/Object;I)V

    move-object v7, v12

    :cond_d
    const/4 v4, 0x5

    goto :goto_2

    :cond_e
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v11, v0, Lr2/B;->i:Ljava/lang/Object;

    iput-object v7, v0, Lr2/B;->e:Ljava/lang/Object;

    iput-object v2, v0, Lr2/B;->f:Ljava/util/Iterator;

    iput v6, v0, Lr2/B;->h:I

    invoke-virtual {v11, v3, v0}, LM2/k;->b(Ljava/lang/Object;Lw2/h;)V

    return-object v1

    :cond_f
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "ring buffer is full"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_10
    move-object v2, v7

    move-object v3, v11

    :goto_4
    iget v4, v2, Lr2/z;->g:I

    if-le v4, v8, :cond_11

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v3, v0, Lr2/B;->i:Ljava/lang/Object;

    iput-object v2, v0, Lr2/B;->e:Ljava/lang/Object;

    iput-object v10, v0, Lr2/B;->f:Ljava/util/Iterator;

    iput v5, v0, Lr2/B;->h:I

    invoke-virtual {v3, v4, v0}, LM2/k;->b(Ljava/lang/Object;Lw2/h;)V

    return-object v1

    :cond_11
    invoke-virtual {v2}, Lr2/a;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_12

    iput-object v10, v0, Lr2/B;->i:Ljava/lang/Object;

    iput-object v10, v0, Lr2/B;->e:Ljava/lang/Object;

    iput-object v10, v0, Lr2/B;->f:Ljava/util/Iterator;

    const/4 v4, 0x5

    iput v4, v0, Lr2/B;->h:I

    invoke-virtual {v3, v2, v0}, LM2/k;->b(Ljava/lang/Object;Lw2/h;)V

    return-object v1

    :cond_12
    :goto_5
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
