.class public final LV1/d1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LV1/h4;LV1/S2;LW1/b;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/d1;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/d1;->f:Ljava/lang/Object;

    iput-object p2, p0, LV1/d1;->g:Ljava/lang/Object;

    iput-object p3, p0, LV1/d1;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LW1/a;LV1/W3;LW1/b;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, LV1/d1;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/d1;->g:Ljava/lang/Object;

    iput-object p2, p0, LV1/d1;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/d1;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LW1/b;LW1/a;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p4, p0, LV1/d1;->d:I

    iput-object p1, p0, LV1/d1;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/d1;->g:Ljava/lang/Object;

    iput-object p3, p0, LV1/d1;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 4
    iput p4, p0, LV1/d1;->d:I

    iput-object p1, p0, LV1/d1;->f:Ljava/lang/Object;

    iput-object p2, p0, LV1/d1;->e:Ljava/lang/Object;

    iput-object p3, p0, LV1/d1;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 72

    move-object/from16 v0, p0

    const/16 v3, 0x36

    const/4 v4, 0x3

    sget-object v5, LJ/l;->a:LJ/W;

    const/16 v6, 0xa

    sget-object v7, LV/n;->a:LV/n;

    const-string v8, "$this$GlassPanel"

    const/4 v9, 0x1

    const/4 v10, 0x0

    sget-object v11, Lq2/y;->a:Lq2/y;

    iget-object v12, v0, LV1/d1;->e:Ljava/lang/Object;

    iget-object v13, v0, LV1/d1;->f:Ljava/lang/Object;

    iget-object v14, v0, LV1/d1;->g:Ljava/lang/Object;

    const/16 v15, 0x10

    const/16 v1, 0x11

    iget v2, v0, LV1/d1;->d:I

    packed-switch v2, :pswitch_data_0

    move-object/from16 v2, p1

    check-cast v2, Lt/r;

    move-object/from16 v4, p2

    check-cast v4, LJ/p;

    move-object/from16 v5, p3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    invoke-static {v8, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/2addr v1, v5

    if-ne v1, v15, :cond_1

    invoke-virtual {v4}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, LJ/p;->Q()V

    goto/16 :goto_2

    :cond_1
    :goto_0
    sget-object v1, LV/b;->n:LV/h;

    int-to-float v2, v6

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    invoke-static {v2, v1, v4, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v2, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v4, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v7, v4, LJ/p;->O:Z

    if-eqz v7, :cond_2

    invoke-virtual {v4, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_1
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v4, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v4, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v4, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v2, v4, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v4, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    check-cast v14, LW1/a;

    const/16 v18, 0x0

    const/16 v20, 0x0

    iget-wide v1, v14, LW1/a;->h:J

    const/16 v21, 0x2

    move-wide/from16 v16, v1

    move-object/from16 v19, v4

    invoke-static/range {v16 .. v21}, LV1/C0;->o(JFLJ/p;II)V

    check-cast v13, LV1/W3;

    iget-object v1, v13, LV1/W3;->a:Ljava/lang/String;

    invoke-static {v1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Searching AR Stream for \u201c"

    const-string v3, "\u201d\u2026"

    invoke-static {v2, v1, v3}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    check-cast v12, LW1/b;

    const/16 v39, 0x0

    const v40, 0xfffa

    const/16 v17, 0x0

    iget-wide v1, v14, LW1/a;->c:J

    move-wide/from16 v18, v1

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

    const/16 v35, 0x0

    iget-object v1, v12, LW1/b;->j:LD0/J;

    move-object/from16 v36, v1

    const/16 v38, 0x0

    move-object/from16 v37, v4

    invoke-static/range {v16 .. v40}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v4, v9}, LJ/p;->q(Z)V

    :goto_2
    return-object v11

    :pswitch_0
    move-object/from16 v2, p1

    check-cast v2, Lt/P;

    move-object/from16 v3, p2

    check-cast v3, LJ/p;

    move-object/from16 v6, p3

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    const-string v7, "$this$FlowRow"

    invoke-static {v7, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v2, v6, 0x11

    if-ne v2, v15, :cond_6

    invoke-virtual {v3}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v3}, LJ/p;->Q()V

    goto/16 :goto_6

    :cond_6
    :goto_3
    const v2, -0x78171a1f

    invoke-virtual {v3, v2}, LJ/p;->V(I)V

    check-cast v13, LV1/S2;

    invoke-virtual {v3, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    check-cast v12, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {v3, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v2, v6

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v2, :cond_7

    if-ne v6, v5, :cond_8

    :cond_7
    new-instance v6, LV1/K3;

    invoke-direct {v6, v13, v12, v9}, LV1/K3;-><init>(LV1/S2;Lcom/ar/music/app/data/UserProfile;I)V

    invoke-virtual {v3, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    move-object/from16 v17, v6

    check-cast v17, LD2/a;

    invoke-virtual {v3, v10}, LJ/p;->q(Z)V

    sget-object v2, La/a;->e:Li0/f;

    if-eqz v2, :cond_9

    :goto_4
    move-object/from16 v19, v2

    goto/16 :goto_5

    :cond_9
    new-instance v2, Li0/e;

    const/16 v26, 0x0

    const/16 v27, 0x0

    const-string v19, "Rounded.Edit"

    const/high16 v20, 0x41c00000    # 24.0f

    const/high16 v21, 0x41c00000    # 24.0f

    const/high16 v22, 0x41c00000    # 24.0f

    const/high16 v23, 0x41c00000    # 24.0f

    const-wide/16 v24, 0x0

    const/16 v28, 0x60

    move-object/from16 v18, v2

    invoke-direct/range {v18 .. v28}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v6, Li0/G;->a:I

    new-instance v6, Lc0/S;

    sget-wide v7, Lc0/u;->b:J

    invoke-direct {v6, v7, v8}, Lc0/S;-><init>(J)V

    new-instance v7, LE2/z;

    invoke-direct {v7, v4, v10}, LE2/z;-><init>(IZ)V

    const/high16 v4, 0x40400000    # 3.0f

    const v8, 0x418bae14    # 17.46f

    invoke-virtual {v7, v4, v8}, LE2/z;->m(FF)V

    const v4, 0x40428f5c    # 3.04f

    invoke-virtual {v7, v4}, LE2/z;->r(F)V

    const v21, 0x3e6147ae    # 0.22f

    const/high16 v22, 0x3f000000    # 0.5f

    const/16 v19, 0x0

    const v20, 0x3e8f5c29    # 0.28f

    const/high16 v23, 0x3f000000    # 0.5f

    const/high16 v24, 0x3f000000    # 0.5f

    move-object/from16 v18, v7

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v4}, LE2/z;->j(F)V

    const v21, 0x3e851eb8    # 0.26f

    const v22, -0x42b33333    # -0.05f

    const v19, 0x3e051eb8    # 0.13f

    const/16 v20, 0x0

    const v23, 0x3eb33333    # 0.35f

    const v24, -0x41e66666    # -0.15f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v4, 0x418e7ae1    # 17.81f

    const v8, 0x411f0a3d    # 9.94f

    invoke-virtual {v7, v4, v8}, LE2/z;->k(FF)V

    const/high16 v4, -0x3f900000    # -3.75f

    invoke-virtual {v7, v4, v4}, LE2/z;->l(FF)V

    const v4, 0x4049999a    # 3.15f

    const v8, 0x4188cccd    # 17.1f

    invoke-virtual {v7, v4, v8}, LE2/z;->k(FF)V

    const v21, -0x41e66666    # -0.15f

    const v22, 0x3e6147ae    # 0.22f

    const v19, -0x42333333    # -0.1f

    const v20, 0x3dcccccd    # 0.1f

    const v23, -0x41e66666    # -0.15f

    const v24, 0x3eb851ec    # 0.36f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    const v4, 0x41a5ae14    # 20.71f

    const v8, 0x40e147ae    # 7.04f

    invoke-virtual {v7, v4, v8}, LE2/z;->m(FF)V

    const v21, 0x3ec7ae14    # 0.39f

    const v22, -0x407d70a4    # -1.02f

    const v19, 0x3ec7ae14    # 0.39f

    const v20, -0x413851ec    # -0.39f

    const/16 v23, 0x0

    const v24, -0x404b851f    # -1.41f

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v4, -0x3fea3d71    # -2.34f

    invoke-virtual {v7, v4, v4}, LE2/z;->l(FF)V

    const v21, -0x407d70a4    # -1.02f

    const v22, -0x413851ec    # -0.39f

    const v19, -0x413851ec    # -0.39f

    const v23, -0x404b851f    # -1.41f

    const/16 v24, 0x0

    invoke-virtual/range {v18 .. v24}, LE2/z;->h(FFFFFF)V

    const v4, -0x4015c28f    # -1.83f

    const v8, 0x3fea3d71    # 1.83f

    invoke-virtual {v7, v4, v8}, LE2/z;->l(FF)V

    const/high16 v9, 0x40700000    # 3.75f

    invoke-virtual {v7, v9, v9}, LE2/z;->l(FF)V

    invoke-virtual {v7, v8, v4}, LE2/z;->l(FF)V

    invoke-virtual {v7}, LE2/z;->f()V

    iget-object v4, v7, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v4, v6}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v2}, Li0/e;->b()Li0/f;

    move-result-object v2

    sput-object v2, La/a;->e:Li0/f;

    goto/16 :goto_4

    :goto_5
    const v27, 0x30030006

    const/16 v28, 0x1d4

    const-string v16, "Edit profile"

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1

    move-object/from16 v26, v3

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v2, -0x7817068a

    invoke-virtual {v3, v2}, LJ/p;->V(I)V

    invoke-virtual {v3, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_a

    if-ne v4, v5, :cond_b

    :cond_a
    new-instance v4, LV1/h3;

    const/16 v2, 0x12

    invoke-direct {v4, v13, v2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v3, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    move-object/from16 v17, v4

    check-cast v17, LD2/a;

    invoke-virtual {v3, v10}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/d;->C()Li0/f;

    move-result-object v19

    const v27, 0x30000006

    const/16 v28, 0x1f4

    const-string v16, "About the Creator"

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1

    move-object/from16 v26, v3

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v2, -0x7816f6ea

    invoke-virtual {v3, v2}, LJ/p;->V(I)V

    invoke-virtual {v3, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_c

    if-ne v4, v5, :cond_d

    :cond_c
    new-instance v4, LV1/h3;

    const/16 v2, 0x13

    invoke-direct {v4, v13, v2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v3, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object/from16 v17, v4

    check-cast v17, LD2/a;

    invoke-virtual {v3, v10}, LJ/p;->q(Z)V

    invoke-static {}, Lm0/d;->R()Li0/f;

    move-result-object v19

    const v27, 0x30000006

    const/16 v28, 0x1f4

    const-string v16, "Help & Guide"

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1

    move-object/from16 v26, v3

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v2, -0x7816e687

    invoke-virtual {v3, v2}, LJ/p;->V(I)V

    check-cast v14, LJ/c0;

    invoke-virtual {v3, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_e

    if-ne v4, v5, :cond_f

    :cond_e
    new-instance v4, LV1/m;

    invoke-direct {v4, v14, v15}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v3, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    move-object/from16 v17, v4

    check-cast v17, LD2/a;

    invoke-virtual {v3, v10}, LJ/p;->q(Z)V

    const v27, 0x30000006

    const/16 v28, 0x1fc

    const-string v16, "Delete profile"

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1

    move-object/from16 v26, v3

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const v2, -0x7816da28

    invoke-virtual {v3, v2}, LJ/p;->V(I)V

    invoke-virtual {v3, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_10

    if-ne v4, v5, :cond_11

    :cond_10
    new-instance v4, LV1/m;

    invoke-direct {v4, v14, v1}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v3, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object/from16 v17, v4

    check-cast v17, LD2/a;

    invoke-virtual {v3, v10}, LJ/p;->q(Z)V

    const v27, 0x30000006

    const/16 v28, 0x1fc

    const-string v16, "Reset details"

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1

    move-object/from16 v26, v3

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :goto_6
    return-object v11

    :pswitch_1
    move-object/from16 v2, p1

    check-cast v2, Lt/r;

    move-object/from16 v3, p2

    check-cast v3, LJ/p;

    move-object/from16 v18, p3

    check-cast v18, Ljava/lang/Number;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Number;->intValue()I

    move-result v18

    invoke-static {v8, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v18, 0x11

    if-ne v1, v15, :cond_13

    invoke-virtual {v3}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_12

    goto :goto_7

    :cond_12
    invoke-virtual {v3}, LJ/p;->Q()V

    move-object/from16 v44, v11

    goto/16 :goto_11

    :cond_13
    :goto_7
    sget-object v1, Lt/i;->c:Lt/c;

    sget-object v2, LV/b;->p:LV/g;

    invoke-static {v1, v2, v3, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    iget v6, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v3, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v15

    sget-object v18, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v9, v3, LJ/p;->O:Z

    if-eqz v9, :cond_14

    invoke-virtual {v3, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_8

    :cond_14
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_8
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v3, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v3, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v0, v3, LJ/p;->O:Z

    if-nez v0, :cond_15

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v44, v11

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v0, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    goto :goto_9

    :cond_15
    move-object/from16 v44, v11

    :goto_9
    invoke-static {v6, v3, v6, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v3, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, LV/b;->n:LV/h;

    sget-object v11, Lt/i;->a:Lt/g0;

    const/16 v15, 0x30

    invoke-static {v11, v6, v3, v15}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v11, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v15

    move-object/from16 v45, v5

    invoke-static {v3, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v3}, LJ/p;->Z()V

    move-object/from16 v46, v13

    iget-boolean v13, v3, LJ/p;->O:Z

    if-eqz v13, :cond_17

    invoke-virtual {v3, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_17
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_a
    invoke-static {v9, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v8, v3, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v3, LJ/p;->O:Z

    if-nez v6, :cond_18

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v6, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_19

    :cond_18
    invoke-static {v11, v3, v11, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_19
    invoke-static {v0, v3, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v3}, LV1/C0;->w(LJ/p;)Z

    move-result v5

    if-eqz v5, :cond_1a

    const/16 v5, 0x46

    :goto_b
    int-to-float v5, v5

    goto :goto_c

    :cond_1a
    const/16 v5, 0x56

    goto :goto_b

    :goto_c
    invoke-static {v7, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    sget-object v6, Lx/e;->a:Lx/d;

    invoke-static {v5, v6}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    check-cast v14, LW1/a;

    move-object v13, v12

    iget-wide v11, v14, LW1/a;->j:J

    sget-object v15, Lc0/p;->a:LI0/E;

    invoke-static {v5, v11, v12, v15}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    const/4 v11, 0x1

    int-to-float v12, v11

    move-object/from16 p1, v1

    move-object/from16 p2, v2

    iget-wide v1, v14, LW1/a;->f:J

    invoke-static {v5, v12, v1, v2, v6}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->h:LV/i;

    const/4 v5, 0x0

    invoke-static {v2, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v2

    iget v5, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v3, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v11, v3, LJ/p;->O:Z

    if-eqz v11, :cond_1b

    invoke-virtual {v3, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_1b
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_d
    invoke-static {v9, v3, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v8, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v3, LJ/p;->O:Z

    if-nez v2, :cond_1c

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1d

    :cond_1c
    invoke-static {v5, v3, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1d
    invoke-static {v0, v3, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LE1/b;->P()Li0/f;

    move-result-object v18

    const/16 v1, 0x22

    int-to-float v1, v1

    invoke-static {v7, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v20

    iget-wide v1, v14, LW1/a;->h:J

    const/16 v24, 0x1b0

    const/16 v19, 0x0

    move-wide/from16 v21, v1

    move-object/from16 v23, v3

    invoke-static/range {v18 .. v24}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v1, 0x1

    invoke-virtual {v3, v1}, LJ/p;->q(Z)V

    const/16 v1, 0x10

    int-to-float v1, v1

    invoke-static {v7, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v3, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    move-object/from16 v2, p1

    move-object/from16 v5, p2

    const/4 v6, 0x0

    invoke-static {v2, v5, v3, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v5, v3, LJ/p;->P:I

    invoke-virtual {v3}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v3, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v3}, LJ/p;->Z()V

    iget-boolean v11, v3, LJ/p;->O:Z

    if-eqz v11, :cond_1e

    invoke-virtual {v3, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_1e
    invoke-virtual {v3}, LJ/p;->i0()V

    :goto_e
    invoke-static {v9, v3, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v8, v3, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v3, LJ/p;->O:Z

    if-nez v2, :cond_1f

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_20

    :cond_1f
    invoke-static {v5, v3, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_20
    invoke-static {v0, v3, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v22, 0x6

    const/16 v23, 0x6

    const-string v18, "Local profile"

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v21, v3

    invoke-static/range {v18 .. v23}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v0, 0x2

    int-to-float v0, v0

    invoke-static {v7, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v3, v0}, Lt/b;->b(LJ/p;LV/q;)V

    move-object v12, v13

    check-cast v12, LW1/b;

    iget-object v0, v12, LW1/b;->h:LD0/J;

    invoke-static {v3}, LV1/C0;->w(LJ/p;)Z

    move-result v1

    if-eqz v1, :cond_21

    const/16 v1, 0x19

    :goto_f
    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v1

    move-wide/from16 v20, v1

    goto :goto_10

    :cond_21
    const/16 v1, 0x1e

    goto :goto_f

    :goto_10
    const/16 v30, 0x0

    const v31, 0xfffffd

    const-wide/16 v18, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    move-object/from16 v17, v0

    invoke-static/range {v17 .. v31}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v38

    const/16 v41, 0x0

    const v42, 0xfffa

    const-string v18, "Create your profile"

    const/16 v19, 0x0

    iget-wide v0, v14, LW1/a;->b:J

    move-wide/from16 v20, v0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v40, 0x6

    move-object/from16 v39, v3

    invoke-static/range {v18 .. v42}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x3

    int-to-float v0, v0

    invoke-static {v7, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v3, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v41, 0x0

    const v42, 0xfffa

    const-string v18, "A name, a unique-on-this-device username, a bio and a theme. Everything stays on this device \u2014 no account or sign-in is needed."

    const/16 v19, 0x0

    iget-wide v0, v14, LW1/a;->c:J

    move-wide/from16 v20, v0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    iget-object v0, v12, LW1/b;->k:LD0/J;

    move-object/from16 v38, v0

    const/16 v40, 0x6

    move-object/from16 v39, v3

    invoke-static/range {v18 .. v42}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/16 v0, 0xa

    int-to-float v0, v0

    invoke-static {v7, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v3, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const v0, -0x114c3f46

    invoke-virtual {v3, v0}, LJ/p;->V(I)V

    move-object/from16 v13, v46

    check-cast v13, LV1/S2;

    invoke-virtual {v3, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_22

    move-object/from16 v0, v45

    if-ne v1, v0, :cond_23

    :cond_22
    new-instance v1, LV1/h3;

    const/16 v0, 0xe

    invoke-direct {v1, v13, v0}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v3, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_23
    move-object/from16 v19, v1

    check-cast v19, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->D()Li0/f;

    move-result-object v21

    const v29, 0x30006

    const/16 v30, 0x3d4

    const-string v18, "Create profile"

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x1

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-object/from16 v28, v3

    invoke-static/range {v18 .. v30}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const/4 v0, 0x1

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    const/16 v0, 0xe

    int-to-float v0, v0

    invoke-static {v7, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v3, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Lcom/ar/music/app/data/ProfileKt;->consentLine()Ljava/lang/String;

    move-result-object v18

    const-wide/high16 v0, 0x4027000000000000L    # 11.5

    invoke-static {v0, v1}, Lp3/l;->L(D)J

    move-result-wide v22

    const/16 v32, 0x0

    const v33, 0xfffffd

    iget-object v0, v12, LW1/b;->k:LD0/J;

    const-wide/16 v20, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    move-object/from16 v19, v0

    invoke-static/range {v19 .. v33}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v38

    const/16 v41, 0x0

    const v42, 0xfffa

    const/16 v19, 0x0

    iget-wide v0, v14, LW1/a;->d:J

    move-wide/from16 v20, v0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v40, 0x0

    move-object/from16 v39, v3

    invoke-static/range {v18 .. v42}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    invoke-virtual {v3, v0}, LJ/p;->q(Z)V

    :goto_11
    return-object v44

    :pswitch_2
    move-object/from16 v44, v11

    move-object/from16 v46, v13

    move-object v13, v12

    move-object/from16 v0, p1

    check-cast v0, Lt/r;

    move-object/from16 v2, p2

    check-cast v2, LJ/p;

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-static {v8, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v0, v3, 0x11

    const/16 v1, 0x10

    if-ne v0, v1, :cond_25

    invoke-virtual {v2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_24

    goto :goto_12

    :cond_24
    invoke-virtual {v2}, LJ/p;->Q()V

    goto/16 :goto_17

    :cond_25
    :goto_12
    const/4 v0, 0x4

    int-to-float v0, v0

    invoke-static {v0}, Lt/i;->h(F)Lt/f;

    move-result-object v0

    sget-object v1, LV/b;->p:LV/g;

    const/4 v3, 0x6

    invoke-static {v0, v1, v2, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v0

    iget v1, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v2, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v6, v2, LJ/p;->O:Z

    if-eqz v6, :cond_26

    invoke-virtual {v2, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_13

    :cond_26
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_13
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v2, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, v2, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v2, LJ/p;->O:Z

    if-nez v3, :cond_27

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_28

    :cond_27
    invoke-static {v1, v2, v1, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_28
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object v12, v13

    check-cast v12, LW1/b;

    iget-object v15, v12, LW1/b;->e:LD0/J;

    const/16 v0, 0xa

    invoke-static {v0}, Lp3/l;->M(I)J

    move-result-wide v18

    const/16 v28, 0x0

    const v29, 0xfffffd

    const-wide/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    const/16 v27, 0x0

    invoke-static/range {v15 .. v29}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v67

    check-cast v14, LW1/a;

    const/16 v70, 0x0

    const v71, 0xfffa

    const-string v47, "Now playing"

    const/16 v48, 0x0

    iget-wide v0, v14, LW1/a;->d:J

    move-wide/from16 v49, v0

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x0

    const/16 v65, 0x0

    const/16 v66, 0x0

    const/16 v69, 0x6

    move-object/from16 v68, v2

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v13, v46

    check-cast v13, LV1/j4;

    iget-object v0, v13, LV1/j4;->e:Ljava/util/Map;

    iget-object v1, v13, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/Track;

    if-eqz v0, :cond_2a

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_29

    goto :goto_15

    :cond_29
    :goto_14
    move-object/from16 v47, v0

    goto :goto_16

    :cond_2a
    :goto_15
    const-string v0, "Nothing playing"

    goto :goto_14

    :goto_16
    const/16 v70, 0x0

    const v71, 0xfffa

    const/16 v48, 0x0

    iget-wide v0, v14, LW1/a;->b:J

    move-wide/from16 v49, v0

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x0

    const/16 v65, 0x0

    const/16 v66, 0x0

    iget-object v0, v12, LW1/b;->i:LD0/J;

    move-object/from16 v67, v0

    const/16 v69, 0x0

    move-object/from16 v68, v2

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v0, 0x5e04951

    invoke-virtual {v2, v0}, LJ/p;->V(I)V

    iget-boolean v0, v13, LV1/j4;->L:Z

    if-eqz v0, :cond_2b

    iget-object v0, v13, LV1/j4;->M:Ljava/lang/String;

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->moodLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Mood radio \u00b7 "

    invoke-static {v1, v0}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v47

    const/16 v70, 0x0

    const v71, 0xfffa

    const/16 v48, 0x0

    iget-wide v0, v14, LW1/a;->h:J

    move-wide/from16 v49, v0

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x0

    const/16 v65, 0x0

    const/16 v66, 0x0

    iget-object v0, v12, LW1/b;->k:LD0/J;

    move-object/from16 v67, v0

    const/16 v69, 0x0

    move-object/from16 v68, v2

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_2b
    const/4 v0, 0x0

    invoke-virtual {v2, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x1

    invoke-virtual {v2, v0}, LJ/p;->q(Z)V

    :goto_17
    return-object v44

    :pswitch_3
    move-object v0, v5

    move-object/from16 v44, v11

    move-object/from16 v46, v13

    move-object v13, v12

    move-object/from16 v2, p1

    check-cast v2, Ln/j;

    move-object/from16 v4, p2

    check-cast v4, LJ/p;

    move-object/from16 v5, p3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    const-string v5, "$this$AnimatedVisibility"

    invoke-static {v5, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v2, v46

    check-cast v2, LV1/h4;

    if-eqz v2, :cond_41

    sget-object v5, LW1/c;->c:LJ/Y0;

    invoke-virtual {v4, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LW1/a;

    iget-boolean v5, v5, LW1/a;->a:Z

    if-eqz v5, :cond_2c

    const-wide v5, 0xff2c2c31L

    :goto_18
    invoke-static {v5, v6}, Lc0/p;->d(J)J

    move-result-wide v5

    goto :goto_19

    :cond_2c
    const-wide v5, 0xff1e1d1bL

    goto :goto_18

    :goto_19
    iget-object v8, v2, LV1/h4;->c:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    move-result v9

    const-string v10, "success"

    const-string v15, "error"

    const-string v1, "warning"

    const v11, 0x5c4d208

    const v12, -0x6f4abffd

    if-eq v9, v12, :cond_33

    if-eq v9, v11, :cond_30

    const v11, 0x4305af9c

    if-eq v9, v11, :cond_2d

    :goto_1a
    move-object/from16 v36, v2

    move-object/from16 v27, v13

    goto/16 :goto_1c

    :cond_2d
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_2e

    goto :goto_1a

    :cond_2e
    sget-object v9, LG2/a;->j:Li0/f;

    if-eqz v9, :cond_2f

    move-object/from16 v36, v2

    move-object/from16 v27, v13

    goto/16 :goto_1b

    :cond_2f
    new-instance v9, Li0/e;

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-string v28, "Rounded.WarningAmber"

    const/high16 v29, 0x41c00000    # 24.0f

    const/high16 v30, 0x41c00000    # 24.0f

    const/high16 v31, 0x41c00000    # 24.0f

    const/high16 v32, 0x41c00000    # 24.0f

    const-wide/16 v33, 0x0

    const/16 v37, 0x60

    move-object/from16 v27, v9

    invoke-direct/range {v27 .. v37}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v11, Li0/G;->a:I

    new-instance v11, Lc0/S;

    move-object/from16 v27, v13

    sget-wide v12, Lc0/u;->b:J

    invoke-direct {v11, v12, v13}, Lc0/S;-><init>(J)V

    new-instance v12, LE2/z;

    const/4 v3, 0x3

    const/4 v13, 0x0

    invoke-direct {v12, v3, v13}, LE2/z;-><init>(IZ)V

    const v3, 0x40bfae14    # 5.99f

    const/high16 v13, 0x41400000    # 12.0f

    invoke-virtual {v12, v13, v3}, LE2/z;->m(FF)V

    const v3, 0x419c3d71    # 19.53f

    const/high16 v13, 0x41980000    # 19.0f

    invoke-virtual {v12, v3, v13}, LE2/z;->k(FF)V

    const v3, 0x408f0a3d    # 4.47f

    invoke-virtual {v12, v3, v13}, LE2/z;->k(FF)V

    const/high16 v3, 0x41400000    # 12.0f

    const v13, 0x40bfae14    # 5.99f

    invoke-virtual {v12, v3, v13}, LE2/z;->k(FF)V

    const v3, 0x402f5c29    # 2.74f

    const/high16 v13, 0x41900000    # 18.0f

    invoke-virtual {v12, v3, v13}, LE2/z;->m(FF)V

    const v32, 0x3e428f5c    # 0.19f

    const/high16 v33, 0x40400000    # 3.0f

    const v30, -0x40bae148    # -0.77f

    const v31, 0x3faa3d71    # 1.33f

    const v34, 0x3fdd70a4    # 1.73f

    const/high16 v35, 0x40400000    # 3.0f

    move-object/from16 v29, v12

    invoke-virtual/range {v29 .. v35}, LE2/z;->h(FFFFFF)V

    const v3, 0x4170f5c3    # 15.06f

    invoke-virtual {v12, v3}, LE2/z;->j(F)V

    const/high16 v32, 0x40200000    # 2.5f

    const v33, -0x402a3d71    # -1.67f

    const v30, 0x3fc51eb8    # 1.54f

    const/16 v31, 0x0

    const/high16 v35, -0x3fc00000    # -3.0f

    invoke-virtual/range {v29 .. v35}, LE2/z;->h(FFFFFF)V

    const v3, 0x415bae14    # 13.73f

    const v13, 0x409fae14    # 4.99f

    invoke-virtual {v12, v3, v13}, LE2/z;->k(FF)V

    const v32, -0x3fd3d70a    # -2.69f

    const v33, -0x4055c28f    # -1.33f

    const v30, -0x40bae148    # -0.77f

    const v31, -0x4055c28f    # -1.33f

    const v34, -0x3fa28f5c    # -3.46f

    const/16 v35, 0x0

    invoke-virtual/range {v29 .. v35}, LE2/z;->h(FFFFFF)V

    const v3, 0x402f5c29    # 2.74f

    const/high16 v13, 0x41900000    # 18.0f

    invoke-virtual {v12, v3, v13}, LE2/z;->k(FF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v3, 0x41300000    # 11.0f

    invoke-virtual {v12, v3, v3}, LE2/z;->m(FF)V

    const/high16 v3, 0x40000000    # 2.0f

    invoke-virtual {v12, v3}, LE2/z;->r(F)V

    const v32, 0x3ee66666    # 0.45f

    const/high16 v33, 0x3f800000    # 1.0f

    const/16 v30, 0x0

    const v31, 0x3f0ccccd    # 0.55f

    const/high16 v34, 0x3f800000    # 1.0f

    const/high16 v35, 0x3f800000    # 1.0f

    invoke-virtual/range {v29 .. v35}, LE2/z;->h(FFFFFF)V

    move-object/from16 v36, v2

    const/high16 v2, 0x3f800000    # 1.0f

    const/high16 v3, -0x40800000    # -1.0f

    const v13, -0x4119999a    # -0.45f

    invoke-virtual {v12, v2, v13, v2, v3}, LE2/z;->o(FFFF)V

    const/high16 v2, -0x40000000    # -2.0f

    invoke-virtual {v12, v2}, LE2/z;->r(F)V

    const v32, -0x4119999a    # -0.45f

    const/high16 v33, -0x40800000    # -1.0f

    const v31, -0x40f33333    # -0.55f

    const/high16 v34, -0x40800000    # -1.0f

    const/high16 v35, -0x40800000    # -1.0f

    invoke-virtual/range {v29 .. v35}, LE2/z;->h(FFFFFF)V

    const v2, 0x3ee66666    # 0.45f

    const/high16 v3, -0x40800000    # -1.0f

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-virtual {v12, v3, v2, v3, v13}, LE2/z;->o(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v2, 0x41800000    # 16.0f

    const/high16 v3, 0x41300000    # 11.0f

    invoke-virtual {v12, v3, v2}, LE2/z;->m(FF)V

    const/high16 v2, 0x40000000    # 2.0f

    invoke-virtual {v12, v2}, LE2/z;->j(F)V

    invoke-virtual {v12, v2}, LE2/z;->r(F)V

    const/high16 v2, -0x40000000    # -2.0f

    invoke-virtual {v12, v2}, LE2/z;->j(F)V

    invoke-virtual {v12}, LE2/z;->f()V

    iget-object v2, v12, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v9, v2, v11}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v9}, Li0/e;->b()Li0/f;

    move-result-object v9

    sput-object v9, LG2/a;->j:Li0/f;

    :goto_1b
    move-object v2, v9

    goto/16 :goto_1d

    :cond_30
    move-object/from16 v36, v2

    move-object/from16 v27, v13

    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_31

    goto/16 :goto_1c

    :cond_31
    sget-object v2, Lm0/d;->b:Li0/f;

    if-eqz v2, :cond_32

    goto/16 :goto_1d

    :cond_32
    new-instance v2, Li0/e;

    const/16 v53, 0x0

    const/16 v54, 0x0

    const-string v46, "Rounded.ErrorOutline"

    const/high16 v47, 0x41c00000    # 24.0f

    const/high16 v48, 0x41c00000    # 24.0f

    const/high16 v49, 0x41c00000    # 24.0f

    const/high16 v50, 0x41c00000    # 24.0f

    const-wide/16 v51, 0x0

    const/16 v55, 0x60

    move-object/from16 v45, v2

    invoke-direct/range {v45 .. v55}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v3, Li0/G;->a:I

    new-instance v3, Lc0/S;

    sget-wide v11, Lc0/u;->b:J

    invoke-direct {v3, v11, v12}, Lc0/S;-><init>(J)V

    const/high16 v9, 0x40e00000    # 7.0f

    const/high16 v11, 0x41400000    # 12.0f

    invoke-static {v11, v9}, LB/j;->d(FF)LE2/z;

    move-result-object v9

    const/high16 v40, 0x3f800000    # 1.0f

    const v41, 0x3ee66666    # 0.45f

    const v38, 0x3f0ccccd    # 0.55f

    const/16 v39, 0x0

    const/high16 v42, 0x3f800000    # 1.0f

    const/high16 v43, 0x3f800000    # 1.0f

    move-object/from16 v37, v9

    invoke-virtual/range {v37 .. v43}, LE2/z;->h(FFFFFF)V

    const/high16 v11, 0x40800000    # 4.0f

    invoke-virtual {v9, v11}, LE2/z;->r(F)V

    const v40, -0x4119999a    # -0.45f

    const/high16 v41, 0x3f800000    # 1.0f

    const/16 v38, 0x0

    const v39, 0x3f0ccccd    # 0.55f

    const/high16 v42, -0x40800000    # -1.0f

    invoke-virtual/range {v37 .. v43}, LE2/z;->h(FFFFFF)V

    const/high16 v11, -0x40800000    # -1.0f

    const v12, -0x4119999a    # -0.45f

    invoke-virtual {v9, v11, v12, v11, v11}, LE2/z;->o(FFFF)V

    const/high16 v11, 0x41000000    # 8.0f

    const/high16 v12, 0x41300000    # 11.0f

    invoke-virtual {v9, v12, v11}, LE2/z;->k(FF)V

    const v40, 0x3ee66666    # 0.45f

    const/high16 v41, -0x40800000    # -1.0f

    const v39, -0x40f33333    # -0.55f

    const/high16 v42, 0x3f800000    # 1.0f

    const/high16 v43, -0x40800000    # -1.0f

    invoke-virtual/range {v37 .. v43}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    const v12, 0x413fd70a    # 11.99f

    const/high16 v13, 0x40000000    # 2.0f

    invoke-virtual {v9, v12, v13}, LE2/z;->m(FF)V

    const/high16 v40, 0x40000000    # 2.0f

    const v41, 0x40cf5c29    # 6.48f

    const v38, 0x40cf0a3d    # 6.47f

    const/high16 v39, 0x40000000    # 2.0f

    const/high16 v42, 0x40000000    # 2.0f

    const/high16 v43, 0x41400000    # 12.0f

    invoke-virtual/range {v37 .. v43}, LE2/z;->g(FFFFFF)V

    const v13, 0x411fd70a    # 9.99f

    const/high16 v11, 0x41200000    # 10.0f

    const v12, 0x408f0a3d    # 4.47f

    invoke-virtual {v9, v12, v11, v13, v11}, LE2/z;->o(FFFF)V

    const/high16 v40, 0x41b00000    # 22.0f

    const v41, 0x418c28f6    # 17.52f

    const v38, 0x418c28f6    # 17.52f

    const/high16 v39, 0x41b00000    # 22.0f

    const/high16 v42, 0x41b00000    # 22.0f

    invoke-virtual/range {v37 .. v43}, LE2/z;->g(FFFFFF)V

    const v11, 0x418c28f6    # 17.52f

    const/high16 v12, 0x40000000    # 2.0f

    const v13, 0x413fd70a    # 11.99f

    invoke-virtual {v9, v11, v12, v13, v12}, LE2/z;->n(FFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    const/high16 v11, 0x41a00000    # 20.0f

    const/high16 v12, 0x41400000    # 12.0f

    invoke-virtual {v9, v12, v11}, LE2/z;->m(FF)V

    const/high16 v32, -0x3f000000    # -8.0f

    const v33, -0x3f9ae148    # -3.58f

    const v30, -0x3f728f5c    # -4.42f

    const/16 v31, 0x0

    const/high16 v34, -0x3f000000    # -8.0f

    const/high16 v35, -0x3f000000    # -8.0f

    move-object/from16 v29, v9

    invoke-virtual/range {v29 .. v35}, LE2/z;->h(FFFFFF)V

    const v11, 0x40651eb8    # 3.58f

    const/high16 v12, -0x3f000000    # -8.0f

    const/high16 v13, 0x41000000    # 8.0f

    invoke-virtual {v9, v11, v12, v13, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v9, v13, v11, v13, v13}, LE2/z;->o(FFFF)V

    const v11, -0x3f9ae148    # -3.58f

    invoke-virtual {v9, v11, v13, v12, v13}, LE2/z;->o(FFFF)V

    invoke-virtual {v9}, LE2/z;->f()V

    const/high16 v11, 0x41500000    # 13.0f

    const/high16 v12, 0x41880000    # 17.0f

    invoke-virtual {v9, v11, v12}, LE2/z;->m(FF)V

    const/high16 v11, -0x40000000    # -2.0f

    invoke-virtual {v9, v11}, LE2/z;->j(F)V

    invoke-virtual {v9, v11}, LE2/z;->r(F)V

    const/high16 v11, 0x40000000    # 2.0f

    invoke-virtual {v9, v11}, LE2/z;->j(F)V

    invoke-virtual {v9, v11}, LE2/z;->r(F)V

    invoke-virtual {v9}, LE2/z;->f()V

    iget-object v9, v9, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v9, v3}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v2}, Li0/e;->b()Li0/f;

    move-result-object v2

    sput-object v2, Lm0/d;->b:Li0/f;

    goto/16 :goto_1d

    :cond_33
    move-object/from16 v36, v2

    move-object/from16 v27, v13

    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_34

    :goto_1c
    invoke-static {}, Lp3/d;->C()Li0/f;

    move-result-object v2

    goto/16 :goto_1d

    :cond_34
    sget-object v2, La/a;->d:Li0/f;

    if-eqz v2, :cond_35

    goto/16 :goto_1d

    :cond_35
    new-instance v2, Li0/e;

    const/16 v53, 0x0

    const/16 v54, 0x0

    const-string v46, "Rounded.CheckCircle"

    const/high16 v47, 0x41c00000    # 24.0f

    const/high16 v48, 0x41c00000    # 24.0f

    const/high16 v49, 0x41c00000    # 24.0f

    const/high16 v50, 0x41c00000    # 24.0f

    const-wide/16 v51, 0x0

    const/16 v55, 0x60

    move-object/from16 v45, v2

    invoke-direct/range {v45 .. v55}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v3, Li0/G;->a:I

    new-instance v3, Lc0/S;

    sget-wide v11, Lc0/u;->b:J

    invoke-direct {v3, v11, v12}, Lc0/S;-><init>(J)V

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v11, 0x41400000    # 12.0f

    invoke-static {v11, v9}, LB/j;->d(FF)LE2/z;

    move-result-object v12

    const/high16 v40, 0x40000000    # 2.0f

    const v41, 0x40cf5c29    # 6.48f

    const v38, 0x40cf5c29    # 6.48f

    const/high16 v39, 0x40000000    # 2.0f

    const/high16 v42, 0x40000000    # 2.0f

    const/high16 v43, 0x41400000    # 12.0f

    move-object/from16 v37, v12

    invoke-virtual/range {v37 .. v43}, LE2/z;->g(FFFFFF)V

    const v9, 0x408f5c29    # 4.48f

    const/high16 v11, 0x41200000    # 10.0f

    invoke-virtual {v12, v9, v11, v11, v11}, LE2/z;->o(FFFF)V

    const v9, -0x3f70a3d7    # -4.48f

    const/high16 v13, -0x3ee00000    # -10.0f

    invoke-virtual {v12, v11, v9, v11, v13}, LE2/z;->o(FFFF)V

    const v9, 0x418c28f6    # 17.52f

    const/high16 v11, 0x40000000    # 2.0f

    const/high16 v13, 0x41400000    # 12.0f

    invoke-virtual {v12, v9, v11, v13, v11}, LE2/z;->n(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const v9, 0x4114a3d7    # 9.29f

    const v11, 0x418251ec    # 16.29f

    invoke-virtual {v12, v9, v11}, LE2/z;->m(FF)V

    const v9, 0x40b66666    # 5.7f

    const v11, 0x414b3333    # 12.7f

    invoke-virtual {v12, v9, v11}, LE2/z;->k(FF)V

    const v31, -0x413851ec    # -0.39f

    const v32, -0x407d70a4    # -1.02f

    const v29, -0x413851ec    # -0.39f

    const v30, -0x413851ec    # -0.39f

    const/16 v33, 0x0

    const v34, -0x404b851f    # -1.41f

    move-object/from16 v28, v12

    invoke-virtual/range {v28 .. v34}, LE2/z;->h(FFFFFF)V

    const v31, 0x3f828f5c    # 1.02f

    const v32, -0x413851ec    # -0.39f

    const v29, 0x3ec7ae14    # 0.39f

    const v33, 0x3fb47ae1    # 1.41f

    const/16 v34, 0x0

    invoke-virtual/range {v28 .. v34}, LE2/z;->h(FFFFFF)V

    const v9, 0x4162b852    # 14.17f

    const/high16 v11, 0x41200000    # 10.0f

    invoke-virtual {v12, v11, v9}, LE2/z;->k(FF)V

    const v9, 0x40dc28f6    # 6.88f

    const v11, -0x3f23d70a    # -6.88f

    invoke-virtual {v12, v9, v11}, LE2/z;->l(FF)V

    invoke-virtual/range {v28 .. v34}, LE2/z;->h(FFFFFF)V

    const v31, 0x3ec7ae14    # 0.39f

    const v32, 0x3f828f5c    # 1.02f

    const v30, 0x3ec7ae14    # 0.39f

    const/16 v33, 0x0

    const v34, 0x3fb47ae1    # 1.41f

    invoke-virtual/range {v28 .. v34}, LE2/z;->h(FFFFFF)V

    const v9, -0x3f0d1eb8    # -7.59f

    const v11, 0x40f2e148    # 7.59f

    invoke-virtual {v12, v9, v11}, LE2/z;->l(FF)V

    const v31, -0x407d70a4    # -1.02f

    const v32, 0x3ec7ae14    # 0.39f

    const v29, -0x413d70a4    # -0.38f

    const v33, -0x404b851f    # -1.41f

    const/16 v34, 0x0

    invoke-virtual/range {v28 .. v34}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    iget-object v9, v12, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v9, v3}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v2}, Li0/e;->b()Li0/f;

    move-result-object v2

    sput-object v2, La/a;->d:Li0/f;

    :goto_1d
    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    move-result v3

    const v9, -0x6f4abffd

    if-eq v3, v9, :cond_3a

    const v9, 0x5c4d208

    if-eq v3, v9, :cond_38

    const v9, 0x4305af9c

    if-eq v3, v9, :cond_36

    goto :goto_1f

    :cond_36
    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_37

    goto :goto_1f

    :cond_37
    const-wide v8, 0xffe6b15eL

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    :goto_1e
    move-wide/from16 v21, v8

    goto :goto_20

    :cond_38
    invoke-virtual {v8, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    goto :goto_1f

    :cond_39
    const-wide v8, 0xffff8f7aL

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    goto :goto_1e

    :cond_3a
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3b

    :goto_1f
    const-wide v8, 0xffff9569L

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    goto :goto_1e

    :cond_3b
    const-wide v8, 0xff7fd3a3L

    invoke-static {v8, v9}, Lc0/p;->d(J)J

    move-result-wide v8

    goto :goto_1e

    :goto_20
    const/16 v1, 0x1cc

    int-to-float v1, v1

    invoke-static {v7, v1}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v1

    sget-object v3, Lx/e;->a:Lx/d;

    invoke-static {v1, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v1

    const v8, 0x3f75c28f    # 0.96f

    invoke-static {v8, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    sget-object v8, Lc0/p;->a:LI0/E;

    invoke-static {v1, v5, v6, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v1

    const/4 v5, 0x1

    int-to-float v6, v5

    sget-wide v8, Lc0/u;->d:J

    const v5, 0x3e0f5c29    # 0.14f

    invoke-static {v5, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v8

    invoke-static {v1, v6, v8, v9, v3}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v28

    const v1, 0x4b29346e    # 1.1089006E7f

    invoke-virtual {v4, v1}, LJ/p;->V(I)V

    check-cast v14, LV1/S2;

    invoke-virtual {v4, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_3c

    if-ne v3, v0, :cond_3d

    :cond_3c
    new-instance v3, LV1/c1;

    const/16 v0, 0x16

    invoke-direct {v3, v14, v0}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v4, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3d
    move-object/from16 v32, v3

    check-cast v32, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v4, v0}, LJ/p;->q(Z)V

    const/16 v29, 0x0

    const/16 v33, 0x7

    const/16 v30, 0x0

    const/16 v31, 0x0

    invoke-static/range {v28 .. v33}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v0

    const/16 v1, 0x10

    int-to-float v1, v1

    const/16 v3, 0xb

    int-to-float v3, v3

    invoke-static {v0, v1, v3}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v1, LV/b;->n:LV/h;

    const/16 v3, 0x9

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    const/16 v5, 0x36

    invoke-static {v3, v1, v4, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v3, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v4, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v8, v4, LJ/p;->O:Z

    if-eqz v8, :cond_3e

    invoke-virtual {v4, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_21

    :cond_3e
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_21
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v4, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v4, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v4, LJ/p;->O:Z

    if-nez v5, :cond_3f

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_40

    :cond_3f
    invoke-static {v3, v4, v3, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_40
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v4, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v0, 0x11

    int-to-float v0, v0

    invoke-static {v7, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v20

    const/16 v19, 0x0

    const/16 v24, 0x1b0

    move-object/from16 v18, v2

    move-object/from16 v23, v4

    invoke-static/range {v18 .. v24}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    move-object/from16 v12, v27

    check-cast v12, LW1/b;

    iget-object v13, v12, LW1/b;->k:LD0/J;

    sget-object v18, LI0/y;->i:LI0/y;

    const/16 v26, 0x0

    const v27, 0xfffffb

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    invoke-static/range {v13 .. v27}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v67

    const-wide v0, 0xfff5f3efL

    invoke-static {v0, v1}, Lc0/p;->d(J)J

    move-result-wide v49

    const/16 v70, 0xc30

    const v71, 0xd7fa

    move-object/from16 v13, v36

    iget-object v0, v13, LV1/h4;->b:Ljava/lang/String;

    move-object/from16 v47, v0

    const/16 v48, 0x0

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x2

    const/16 v63, 0x0

    const/16 v64, 0x2

    const/16 v65, 0x0

    const/16 v66, 0x0

    const/16 v69, 0x180

    move-object/from16 v68, v4

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    invoke-virtual {v4, v0}, LJ/p;->q(Z)V

    :cond_41
    return-object v44

    :pswitch_4
    move-object/from16 v44, v11

    move-object/from16 v27, v12

    move-object/from16 v46, v13

    move-object/from16 v0, p1

    check-cast v0, Lt/r;

    move-object/from16 v68, p2

    check-cast v68, LJ/p;

    move-object/from16 v1, p3

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-static {v8, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0x11

    and-int/2addr v0, v1

    const/16 v1, 0x10

    if-ne v0, v1, :cond_43

    invoke-virtual/range {v68 .. v68}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_42

    goto :goto_22

    :cond_42
    invoke-virtual/range {v68 .. v68}, LJ/p;->Q()V

    goto :goto_25

    :cond_43
    :goto_22
    move-object/from16 v13, v46

    check-cast v13, LV1/Q3;

    iget-object v0, v13, LV1/Q3;->a:Ljava/lang/String;

    const-string v1, "loading"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_44

    const-string v0, "Finding songs in your recent moods and from artists you have been playing\u2026"

    :goto_23
    move-object/from16 v47, v0

    goto :goto_24

    :cond_44
    const-string v0, "Play a few more songs to tune this shelf."

    goto :goto_23

    :goto_24
    move-object/from16 v12, v27

    check-cast v12, LW1/b;

    iget-object v0, v12, LW1/b;->j:LD0/J;

    check-cast v14, LW1/a;

    iget-wide v1, v14, LW1/a;->c:J

    const/16 v66, 0x0

    const/16 v69, 0x0

    const/16 v48, 0x0

    const-wide/16 v51, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const-wide/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const/16 v64, 0x0

    const/16 v65, 0x0

    const/16 v70, 0x0

    const v71, 0xfffa

    move-wide/from16 v49, v1

    move-object/from16 v67, v0

    invoke-static/range {v47 .. v71}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_25
    return-object v44

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
