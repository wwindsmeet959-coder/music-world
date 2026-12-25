.class public final LV1/J0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Lcom/ar/music/app/data/Album;


# direct methods
.method public constructor <init>(Ljava/util/List;LV1/S2;ZZLcom/ar/music/app/data/Album;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/J0;->d:Ljava/util/List;

    iput-object p2, p0, LV1/J0;->e:LV1/S2;

    iput-boolean p3, p0, LV1/J0;->f:Z

    iput-boolean p4, p0, LV1/J0;->g:Z

    iput-object p5, p0, LV1/J0;->h:Lcom/ar/music/app/data/Album;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    check-cast v14, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-virtual {v14}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v14}, LJ/p;->Q()V

    goto/16 :goto_5

    :cond_1
    :goto_0
    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v4

    iget-object v15, v0, LV1/J0;->d:Ljava/util/List;

    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/lit8 v8, v1, 0x1

    const v1, 0x2725acc9

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    invoke-virtual {v14, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    iget-object v13, v0, LV1/J0;->e:LV1/S2;

    invoke-virtual {v14, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v12, LJ/l;->a:LJ/W;

    if-nez v1, :cond_2

    if-ne v2, v12, :cond_3

    :cond_2
    new-instance v2, LV1/U;

    const/4 v1, 0x3

    invoke-direct {v2, v15, v13, v1}, LV1/U;-><init>(Ljava/util/List;LV1/S2;I)V

    invoke-virtual {v14, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v2, LD2/a;

    const/4 v11, 0x0

    invoke-virtual {v14, v11}, LJ/p;->q(Z)V

    const v16, 0x6030006

    const/16 v17, 0x254

    const-string v1, "Play"

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v9, 0x1

    const/4 v10, 0x0

    move-object v11, v14

    move-object/from16 v18, v12

    move/from16 v12, v16

    move-object v0, v13

    move/from16 v13, v17

    invoke-static/range {v1 .. v13}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    invoke-static {}, Lp3/d;->H()Li0/f;

    move-result-object v4

    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/lit8 v8, v1, 0x1

    const v1, 0x2725c4e5

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    invoke-virtual {v14, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v14, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v13, v18

    if-nez v1, :cond_4

    if-ne v2, v13, :cond_5

    :cond_4
    new-instance v2, LV1/U;

    const/4 v1, 0x4

    invoke-direct {v2, v0, v15, v1}, LV1/U;-><init>(LV1/S2;Ljava/util/List;I)V

    invoke-virtual {v14, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    check-cast v2, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v14, v12}, LJ/p;->q(Z)V

    const v16, 0x6000006

    const/16 v17, 0x274

    const-string v1, "Shuffle"

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x1

    const/4 v10, 0x0

    move-object v11, v14

    move/from16 v12, v16

    move-object/from16 v16, v0

    move-object v0, v13

    move/from16 v13, v17

    invoke-static/range {v1 .. v13}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    move-object/from16 v13, p0

    move-object/from16 v12, v16

    iget-boolean v1, v13, LV1/J0;->f:Z

    if-eqz v1, :cond_6

    const-string v2, "Liked"

    goto :goto_1

    :cond_6
    const-string v2, "Like all"

    :goto_1
    if-eqz v1, :cond_7

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v3

    :goto_2
    move-object v4, v3

    goto :goto_3

    :cond_7
    invoke-static {}, Lp3/d;->B()Li0/f;

    move-result-object v3

    goto :goto_2

    :goto_3
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    xor-int/lit8 v8, v3, 0x1

    const v3, 0x2725e047

    invoke-virtual {v14, v3}, LJ/p;->V(I)V

    invoke-virtual {v14, v1}, LJ/p;->h(Z)Z

    move-result v3

    invoke-virtual {v14, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v14, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_8

    if-ne v5, v0, :cond_9

    :cond_8
    new-instance v5, LV1/U0;

    const/4 v3, 0x4

    invoke-direct {v5, v1, v12, v15, v3}, LV1/U0;-><init>(ZLV1/S2;Ljava/lang/Object;I)V

    invoke-virtual {v14, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    move-object v3, v5

    check-cast v3, LD2/a;

    const/4 v15, 0x0

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    const/high16 v16, 0x6000000

    const/16 v17, 0x234

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-boolean v9, v13, LV1/J0;->f:Z

    const/4 v10, 0x1

    const/4 v11, 0x0

    move-object v1, v2

    move-object v2, v3

    move-object v3, v5

    move-object v5, v6

    move v6, v7

    move v7, v9

    move v9, v10

    move v10, v11

    move-object v11, v14

    move-object v15, v12

    move/from16 v12, v16

    move-object/from16 v18, v0

    move-object v0, v13

    move/from16 v13, v17

    invoke-static/range {v1 .. v13}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    iget-boolean v1, v0, LV1/J0;->g:Z

    if-eqz v1, :cond_a

    const-string v1, "Saved"

    goto :goto_4

    :cond_a
    const-string v1, "Save album"

    :goto_4
    invoke-static {}, Landroid/support/v4/media/session/b;->P()Li0/f;

    move-result-object v5

    const v2, 0x272611cb

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    invoke-virtual {v14, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, v0, LV1/J0;->h:Lcom/ar/music/app/data/Album;

    invoke-virtual {v14, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_b

    move-object/from16 v2, v18

    if-ne v4, v2, :cond_c

    :cond_b
    new-instance v4, LV1/O;

    const/4 v2, 0x2

    invoke-direct {v4, v15, v3, v2}, LV1/O;-><init>(LV1/S2;Lcom/ar/music/app/data/Album;I)V

    invoke-virtual {v14, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object v2, v4

    check-cast v2, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v14, v3}, LJ/p;->q(Z)V

    const/high16 v12, 0x6000000

    const/16 v13, 0x2ac

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    iget-boolean v7, v0, LV1/J0;->g:Z

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/4 v10, 0x0

    move-object v11, v14

    invoke-static/range {v1 .. v13}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :goto_5
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
