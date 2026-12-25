.class public final LV1/b4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/ar/music/app/data/Settings;

.field public final synthetic f:LV1/S2;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V
    .locals 0

    iput p3, p0, LV1/b4;->d:I

    iput-object p1, p0, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    iput-object p2, p0, LV1/b4;->f:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    iget v1, v0, LV1/b4;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v2, v0, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getEqualizerEnabled()Z

    move-result v2

    const v3, 0xf97b623

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/b4;->f:LV1/S2;

    invoke-virtual {v1, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_2

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_3

    :cond_2
    new-instance v5, LV1/A;

    const/16 v4, 0x18

    invoke-direct {v5, v3, v4}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v5, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LJ/p;->q(Z)V

    const/4 v4, 0x0

    invoke-static {v2, v5, v4, v1, v3}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    :goto_1
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_5

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v1}, LJ/p;->Q()V

    goto :goto_3

    :cond_5
    :goto_2
    iget-object v2, v0, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getPlaybackSpeed()F

    move-result v2

    const v3, 0xf96c397

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/b4;->f:LV1/S2;

    invoke-virtual {v1, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_6

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_7

    :cond_6
    new-instance v5, LV1/A;

    const/16 v4, 0x16

    invoke-direct {v5, v3, v4}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    check-cast v5, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LJ/p;->q(Z)V

    const/4 v3, 0x1

    const/16 v4, 0x30

    invoke-static {v2, v3, v5, v1, v4}, LV1/g4;->i(FZLD2/c;LJ/p;I)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_9

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_8

    goto :goto_4

    :cond_8
    invoke-virtual {v1}, LJ/p;->Q()V

    goto :goto_5

    :cond_9
    :goto_4
    iget-object v2, v0, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getGapless()Z

    move-result v2

    const v3, 0xf9680ba

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/b4;->f:LV1/S2;

    invoke-virtual {v1, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_a

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_b

    :cond_a
    new-instance v5, LV1/A;

    const/16 v4, 0x15

    invoke-direct {v5, v3, v4}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v5, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LJ/p;->q(Z)V

    const/4 v4, 0x0

    invoke-static {v2, v5, v4, v1, v3}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    :goto_5
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_d

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_c

    goto :goto_6

    :cond_c
    invoke-virtual {v1}, LJ/p;->Q()V

    goto :goto_7

    :cond_d
    :goto_6
    iget-object v2, v0, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getVisualizer()Z

    move-result v2

    const v3, 0xf9662bd

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    iget-object v3, v0, LV1/b4;->f:LV1/S2;

    invoke-virtual {v1, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_e

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_f

    :cond_e
    new-instance v5, LV1/A;

    const/16 v4, 0x14

    invoke-direct {v5, v3, v4}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    check-cast v5, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LJ/p;->q(Z)V

    const/4 v4, 0x0

    invoke-static {v2, v5, v4, v1, v3}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    :goto_7
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_11

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_10

    goto :goto_8

    :cond_10
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_b

    :cond_11
    :goto_8
    const/16 v2, 0x8

    int-to-float v2, v2

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    sget-object v3, LV/n;->a:LV/n;

    sget-object v4, LV/b;->p:LV/g;

    const/4 v5, 0x6

    invoke-static {v2, v4, v1, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v4, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v1, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v7, v1, LJ/p;->O:Z

    if-eqz v7, :cond_12

    invoke-virtual {v1, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_12
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_9
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v1, LJ/p;->O:Z

    if-nez v5, :cond_13

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14

    :cond_13
    invoke-static {v4, v1, v4, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0xf94fd5e

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    sget-object v2, LV1/g4;->a:Ljava/util/List;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_a
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_17

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq2/i;

    iget-object v4, v2, Lq2/i;->d:Ljava/lang/Object;

    check-cast v4, Lq2/o;

    iget-object v2, v2, Lq2/i;->e:Ljava/lang/Object;

    move-object v5, v2

    check-cast v5, Ljava/lang/String;

    iget-object v2, v4, Lq2/o;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v6, v4, Lq2/o;->e:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    iget-object v4, v4, Lq2/o;->f:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v7, v0, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v7}, Lcom/ar/music/app/data/Settings;->getLyricStyle()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    const v8, 0x1f46c1a2

    invoke-virtual {v1, v8}, LJ/p;->V(I)V

    iget-object v8, v0, LV1/b4;->f:LV1/S2;

    invoke-virtual {v1, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v9, v11

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v9, :cond_15

    sget-object v9, LJ/l;->a:LJ/W;

    if-ne v11, v9, :cond_16

    :cond_15
    new-instance v11, LV1/P1;

    const/4 v9, 0x3

    invoke-direct {v11, v8, v2, v9}, LV1/P1;-><init>(LV1/S2;Ljava/lang/String;I)V

    invoke-virtual {v1, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object v8, v11

    check-cast v8, LD2/a;

    invoke-virtual {v1, v3}, LJ/p;->q(Z)V

    const/4 v9, 0x0

    move-object v3, v6

    move v6, v7

    move-object v7, v8

    move-object v8, v1

    invoke-static/range {v2 .. v9}, LV1/g4;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLD2/a;LJ/p;I)V

    goto :goto_a

    :cond_17
    invoke-virtual {v1, v3}, LJ/p;->q(Z)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_b
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_4
    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_19

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_18

    goto :goto_c

    :cond_18
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_e

    :cond_19
    :goto_c
    iget-object v11, v0, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getGlassIntensity()F

    move-result v4

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getGlassIntensity()F

    move-result v2

    const/16 v3, 0x64

    int-to-float v12, v3

    mul-float/2addr v2, v12

    float-to-int v2, v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v13, "%"

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v2, 0x4eee56ba    # 1.9993306E9f

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    iget-object v14, v0, LV1/b4;->f:LV1/S2;

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v15, LJ/l;->a:LJ/W;

    if-nez v2, :cond_1a

    if-ne v3, v15, :cond_1b

    :cond_1a
    new-instance v3, LV1/A;

    const/16 v2, 0xc

    invoke-direct {v3, v14, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    move-object v7, v3

    check-cast v7, LD2/c;

    const/4 v10, 0x0

    invoke-virtual {v1, v10}, LJ/p;->q(Z)V

    const-string v3, "Master strength of the optical layer across every surface."

    const/4 v6, 0x0

    const-string v2, "Glass intensity"

    const/16 v9, 0x36

    const/16 v16, 0x10

    move-object v8, v1

    move v0, v10

    move/from16 v10, v16

    invoke-static/range {v2 .. v10}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getFrostIntensity()F

    move-result v4

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getFrostIntensity()F

    move-result v2

    mul-float/2addr v2, v12

    float-to-int v2, v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v2, 0x4eee71da    # 2.0002194E9f

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1c

    if-ne v3, v15, :cond_1d

    :cond_1c
    new-instance v3, LV1/A;

    const/16 v2, 0xd

    invoke-direct {v3, v14, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    move-object v7, v3

    check-cast v7, LD2/c;

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const-string v3, "Diffusion of the backdrop sampled through each pane."

    const/4 v6, 0x0

    const-string v2, "Frosting"

    const/16 v9, 0x36

    const/16 v10, 0x10

    move-object v8, v1

    invoke-static/range {v2 .. v10}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getRefractionIntensity()F

    move-result v4

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getRefractionIntensity()F

    move-result v2

    mul-float/2addr v2, v12

    float-to-int v2, v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v2, 0x4eee8e1f

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1e

    if-ne v3, v15, :cond_1f

    :cond_1e
    new-instance v3, LV1/A;

    const/16 v2, 0xe

    invoke-direct {v3, v14, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1f
    move-object v7, v3

    check-cast v7, LD2/c;

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const-string v3, "Lens-like bend and magnification at curved edges."

    const/4 v6, 0x0

    const-string v2, "Refraction"

    const/16 v9, 0x36

    const/16 v10, 0x10

    move-object v8, v1

    invoke-static/range {v2 .. v10}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getReflectionIntensity()F

    move-result v4

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getReflectionIntensity()F

    move-result v2

    mul-float/2addr v2, v12

    float-to-int v2, v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v2, 0x4eeeaadf

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_20

    if-ne v3, v15, :cond_21

    :cond_20
    new-instance v3, LV1/A;

    const/16 v2, 0xf

    invoke-direct {v3, v14, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_21
    move-object v7, v3

    check-cast v7, LD2/c;

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const-string v3, "Specular highlights, rim light and moving sheen."

    const/4 v6, 0x0

    const-string v2, "Reflection"

    const/16 v9, 0x36

    const/16 v10, 0x10

    move-object v8, v1

    invoke-static/range {v2 .. v10}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getThicknessIntensity()F

    move-result v4

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getThicknessIntensity()F

    move-result v2

    mul-float/2addr v2, v12

    float-to-int v2, v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v2, 0x4eeec91e

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_22

    if-ne v3, v15, :cond_23

    :cond_22
    new-instance v3, LV1/A;

    const/16 v2, 0x10

    invoke-direct {v3, v14, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_23
    move-object v7, v3

    check-cast v7, LD2/c;

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const-string v3, "Depth of the glass slab \u2014 bevel width, caustics and dispersion."

    const/4 v6, 0x0

    const-string v2, "Thickness"

    const/16 v9, 0x36

    const/16 v10, 0x10

    move-object v8, v1

    invoke-static/range {v2 .. v10}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getAnimationSpeed()F

    move-result v4

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getAnimationSpeed()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const/4 v10, 0x1

    invoke-static {v2, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    const-string v3, "%.2f\u00d7"

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    new-instance v6, LK2/a;

    const/high16 v2, 0x3f000000    # 0.5f

    const/high16 v3, 0x40000000    # 2.0f

    invoke-direct {v6, v2, v3}, LK2/a;-><init>(FF)V

    const v2, 0x4eeee5e3

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_24

    if-ne v3, v15, :cond_25

    :cond_24
    new-instance v3, LV1/A;

    const/16 v2, 0x11

    invoke-direct {v3, v14, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_25
    move-object v7, v3

    check-cast v7, LD2/c;

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const-string v2, "Animation speed"

    const-string v3, "Tempo of springs, transitions and artwork effects."

    const/16 v9, 0x36

    const/16 v16, 0x0

    move-object v8, v1

    move/from16 v10, v16

    invoke-static/range {v2 .. v10}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getPhysicsSensitivity()F

    move-result v4

    invoke-virtual {v11}, Lcom/ar/music/app/data/Settings;->getPhysicsSensitivity()F

    move-result v2

    mul-float/2addr v2, v12

    float-to-int v2, v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v2, 0x4eef03dc

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_26

    if-ne v3, v15, :cond_27

    :cond_26
    new-instance v3, LV1/A;

    const/16 v2, 0x12

    invoke-direct {v3, v14, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_27
    move-object v7, v3

    check-cast v7, LD2/c;

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const-string v3, "How strongly glass stretches toward your touch."

    const/4 v6, 0x0

    const-string v2, "Physics sensitivity"

    const/16 v9, 0x36

    const/16 v10, 0x10

    move-object v8, v1

    invoke-static/range {v2 .. v10}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    sget-object v2, LV/n;->a:LV/n;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v4

    const/4 v2, 0x4

    int-to-float v6, v2

    const/4 v5, 0x0

    const/16 v9, 0xd

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v4 .. v9}, Landroidx/compose/foundation/layout/a;->r(LV/q;FFFFI)LV/q;

    move-result-object v2

    sget-object v3, Lt/i;->b:Lt/g0;

    sget-object v4, LV/b;->m:LV/h;

    const/4 v5, 0x6

    invoke-static {v3, v4, v1, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v1, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v7, v1, LJ/p;->O:Z

    if-eqz v7, :cond_28

    invoke-virtual {v1, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_28
    invoke-virtual {v1}, LJ/p;->i0()V

    :goto_d
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v1, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v1, LJ/p;->O:Z

    if-nez v5, :cond_29

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2a

    :cond_29
    invoke-static {v4, v1, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2a
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0xf91d24e

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_2b

    if-ne v3, v15, :cond_2c

    :cond_2b
    new-instance v3, LV1/a4;

    const/4 v2, 0x3

    invoke-direct {v3, v14, v2}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2c
    check-cast v3, LD2/a;

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const v13, 0x30000006

    const/16 v14, 0x1fc

    const-string v2, "Reset glass"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x1

    move-object v12, v1

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_e
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2e

    invoke-virtual {v0}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_2d

    goto :goto_f

    :cond_2d
    invoke-virtual {v0}, LJ/p;->Q()V

    move-object/from16 v10, p0

    goto/16 :goto_10

    :cond_2e
    :goto_f
    new-instance v1, LV1/b4;

    move-object/from16 v10, p0

    iget-object v2, v10, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    iget-object v11, v10, LV1/b4;->f:LV1/S2;

    const/4 v3, 0x3

    invoke-direct {v1, v2, v11, v3}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v3, -0x4ff0bd09

    invoke-static {v3, v1, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const-string v3, "Enable launch animation"

    const-string v4, "Play the launch take on every fresh app start from the launcher."

    const/16 v12, 0x1b6

    invoke-static {v3, v4, v1, v0, v12}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    new-instance v1, LV1/b4;

    const/4 v3, 0x4

    invoke-direct {v1, v2, v11, v3}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v3, 0x107e3520

    invoke-static {v3, v1, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const-string v3, "Enable launch sound"

    const-string v4, "Play the soft glass-pop when the monogram settles. Requests transient audio focus and stays silent in silent/vibrate mode."

    invoke-static {v3, v4, v1, v0, v12}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    new-instance v1, LV1/b4;

    const/4 v3, 0x5

    invoke-direct {v1, v2, v11, v3}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v3, 0x5a0c88bf

    invoke-static {v3, v1, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const-string v3, "Reduce motion"

    const-string v4, "The launch shows a static monogram with a short fade instead of the full take; in-app liquid motion and transitions are simplified."

    invoke-static {v3, v4, v1, v0, v12}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getLaunchDuration()F

    move-result v3

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getLaunchDuration()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    const-string v2, "%.1f s"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, LK2/a;

    const/high16 v1, 0x3fc00000    # 1.5f

    const/high16 v2, 0x40800000    # 4.0f

    invoke-direct {v5, v1, v2}, LK2/a;-><init>(FF)V

    const v1, 0x4eedf7b0    # 1.9962163E9f

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual {v0, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2f

    sget-object v1, LJ/l;->a:LJ/W;

    if-ne v2, v1, :cond_30

    :cond_2f
    new-instance v2, LV1/A;

    const/16 v1, 0x8

    invoke-direct {v2, v11, v1}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_30
    move-object v6, v2

    check-cast v6, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    const-string v1, "Launch duration"

    const-string v2, "How long the choreography runs before Home appears. Skip is available throughout."

    const/16 v8, 0x36

    const/4 v9, 0x0

    move-object v7, v0

    invoke-static/range {v1 .. v9}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    new-instance v1, LV1/w1;

    const/4 v2, 0x2

    invoke-direct {v1, v11, v2}, LV1/w1;-><init>(LV1/S2;I)V

    const v2, -0x5c6523a2

    invoke-static {v2, v1, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const-string v2, "Preview launch animation"

    const-string v3, "Replay the launch exactly as configured on top of the app."

    invoke-static {v2, v3, v1, v0, v12}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    :goto_10
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    move-object v10, v0

    move-object/from16 v0, p1

    check-cast v0, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_32

    invoke-virtual {v0}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_31

    goto :goto_11

    :cond_31
    invoke-virtual {v0}, LJ/p;->Q()V

    goto :goto_12

    :cond_32
    :goto_11
    iget-object v1, v10, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v1

    const v2, 0xf907260

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    iget-object v2, v10, LV1/b4;->f:LV1/S2;

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_33

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_34

    :cond_33
    new-instance v4, LV1/A;

    const/16 v3, 0xb

    invoke-direct {v4, v2, v3}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_34
    check-cast v4, LD2/c;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    invoke-static {v1, v4, v3, v0, v2}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    :goto_12
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    move-object v10, v0

    move-object/from16 v0, p1

    check-cast v0, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_36

    invoke-virtual {v0}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_35

    goto :goto_13

    :cond_35
    invoke-virtual {v0}, LJ/p;->Q()V

    goto :goto_14

    :cond_36
    :goto_13
    iget-object v1, v10, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getLaunchSound()Z

    move-result v1

    const v2, 0xf9049de

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    iget-object v2, v10, LV1/b4;->f:LV1/S2;

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_37

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_38

    :cond_37
    new-instance v4, LV1/A;

    const/16 v3, 0xa

    invoke-direct {v4, v2, v3}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_38
    check-cast v4, LD2/c;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    invoke-static {v1, v4, v3, v0, v2}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    :goto_14
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_8
    move-object v10, v0

    move-object/from16 v0, p1

    check-cast v0, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_3a

    invoke-virtual {v0}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_39

    goto :goto_15

    :cond_39
    invoke-virtual {v0}, LJ/p;->Q()V

    goto :goto_16

    :cond_3a
    :goto_15
    iget-object v1, v10, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getLaunchAnimation()Z

    move-result v1

    const v2, 0xf902182

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    iget-object v2, v10, LV1/b4;->f:LV1/S2;

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_3b

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_3c

    :cond_3b
    new-instance v4, LV1/A;

    const/16 v3, 0x9

    invoke-direct {v4, v2, v3}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3c
    check-cast v4, LD2/c;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    invoke-static {v1, v4, v3, v0, v2}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    :goto_16
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_9
    move-object v10, v0

    move-object/from16 v0, p1

    check-cast v0, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_3e

    invoke-virtual {v0}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_3d

    goto :goto_17

    :cond_3d
    invoke-virtual {v0}, LJ/p;->Q()V

    goto :goto_18

    :cond_3e
    :goto_17
    new-instance v1, LV1/b4;

    iget-object v2, v10, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    iget-object v3, v10, LV1/b4;->f:LV1/S2;

    const/4 v4, 0x0

    invoke-direct {v1, v2, v3, v4}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v4, 0x45591300    # 3473.1875f

    invoke-static {v4, v1, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const-string v4, "Theme"

    const-string v5, "Follows your system automatically when set to System."

    const/16 v6, 0x1b6

    invoke-static {v4, v5, v1, v0, v6}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    new-instance v1, LV1/b4;

    const/4 v4, 0x1

    invoke-direct {v1, v2, v3, v4}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v2, 0x32007b69

    invoke-static {v2, v1, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const-string v2, "Reduce motion"

    const-string v3, "Disables liquid deformation, transitions and auto-playing motion for comfort."

    invoke-static {v2, v3, v1, v0, v6}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    :goto_18
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_a
    move-object v10, v0

    move-object/from16 v0, p1

    check-cast v0, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_40

    invoke-virtual {v0}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_3f

    goto :goto_19

    :cond_3f
    invoke-virtual {v0}, LJ/p;->Q()V

    goto :goto_1a

    :cond_40
    :goto_19
    iget-object v1, v10, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getReducedMotion()Z

    move-result v1

    const v2, 0xf8fd780

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    iget-object v2, v10, LV1/b4;->f:LV1/S2;

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_41

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_42

    :cond_41
    new-instance v4, LV1/A;

    const/4 v3, 0x7

    invoke-direct {v4, v2, v3}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_42
    check-cast v4, LD2/c;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    const/4 v3, 0x0

    invoke-static {v1, v4, v3, v0, v2}, LV1/C0;->n(ZLD2/c;LV/q;LJ/p;I)V

    :goto_1a
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_b
    move-object v10, v0

    move-object/from16 v0, p1

    check-cast v0, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_44

    invoke-virtual {v0}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_43

    goto :goto_1b

    :cond_43
    invoke-virtual {v0}, LJ/p;->Q()V

    goto :goto_1c

    :cond_44
    :goto_1b
    new-instance v1, Lq2/i;

    const-string v2, "light"

    const-string v3, "Light"

    invoke-direct {v1, v2, v3}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lq2/i;

    const-string v3, "dark"

    const-string v4, "Dark"

    invoke-direct {v2, v3, v4}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/i;

    const-string v4, "system"

    const-string v5, "System"

    invoke-direct {v3, v4, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2, v3}, [Lq2/i;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iget-object v2, v10, LV1/b4;->e:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getTheme()Ljava/lang/String;

    move-result-object v2

    const v3, 0xf8fb27a

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    iget-object v3, v10, LV1/b4;->f:LV1/S2;

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_45

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v5, v4, :cond_46

    :cond_45
    new-instance v5, LV1/A;

    const/4 v4, 0x6

    invoke-direct {v5, v3, v4}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_46
    check-cast v5, LD2/c;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    const/4 v3, 0x6

    invoke-static {v1, v2, v5, v0, v3}, LV1/g4;->d(Ljava/util/List;Ljava/lang/String;LD2/c;LJ/p;I)V

    :goto_1c
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
