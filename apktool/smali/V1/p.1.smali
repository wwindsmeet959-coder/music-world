.class public final LV1/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LV1/Q3;LW1/b;LW1/a;LV1/S2;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LV1/p;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/p;->g:Ljava/lang/Object;

    iput-object p2, p0, LV1/p;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/p;->e:Ljava/lang/Object;

    iput-object p4, p0, LV1/p;->h:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LW1/a;LJ/c0;LW1/b;Ljava/util/Map;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, LV1/p;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/p;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/p;->g:Ljava/lang/Object;

    iput-object p3, p0, LV1/p;->f:Ljava/lang/Object;

    iput-object p4, p0, LV1/p;->h:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LW1/a;LW1/b;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, LV1/p;->d:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/p;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/p;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/p;->h:Ljava/lang/Object;

    iput-object p4, p0, LV1/p;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;LW1/a;Ljava/lang/Object;LW1/b;I)V
    .locals 0

    .line 4
    iput p5, p0, LV1/p;->d:I

    iput-object p1, p0, LV1/p;->g:Ljava/lang/Object;

    iput-object p2, p0, LV1/p;->e:Ljava/lang/Object;

    iput-object p3, p0, LV1/p;->h:Ljava/lang/Object;

    iput-object p4, p0, LV1/p;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 5
    iput p5, p0, LV1/p;->d:I

    iput-object p1, p0, LV1/p;->g:Ljava/lang/Object;

    iput-object p2, p0, LV1/p;->h:Ljava/lang/Object;

    iput-object p3, p0, LV1/p;->e:Ljava/lang/Object;

    iput-object p4, p0, LV1/p;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final d(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_4

    :cond_1
    :goto_0
    sget-object v1, LV/b;->n:LV/h;

    const/16 v2, 0xc

    int-to-float v2, v2

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    sget-object v14, LV/n;->a:LV/n;

    const/16 v3, 0x36

    invoke-static {v2, v1, v15, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v2, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v15, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_2

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v2, v15, v2, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v12, Lu0/j;->d:Lu0/h;

    invoke-static {v12, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v2, 0x26

    int-to-float v2, v2

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    sget-object v3, Lx/e;->a:Lx/d;

    invoke-static {v2, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    iget-object v3, v0, LV1/p;->e:Ljava/lang/Object;

    move-object v13, v3

    check-cast v13, LW1/a;

    iget-wide v3, v13, LW1/a;->j:J

    sget-object v5, Lc0/p;->a:LI0/E;

    invoke-static {v2, v3, v4, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->h:LV/i;

    const/4 v8, 0x0

    invoke-static {v3, v8}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_5

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v10, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    :cond_6
    invoke-static {v4, v15, v4, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v12, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LE1/b;->P()Li0/f;

    move-result-object v2

    const/16 v3, 0x12

    int-to-float v3, v3

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    iget-wide v5, v13, LW1/a;->h:J

    const/16 v16, 0x1b0

    const/4 v3, 0x0

    move-object v7, v15

    move-object/from16 p1, v14

    move v14, v8

    move/from16 v8, v16

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v8, 0x1

    invoke-virtual {v15, v8}, LJ/p;->q(Z)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v4, LV/b;->p:LV/g;

    invoke-static {v3, v4, v15, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_8

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_3
    invoke-static {v10, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    :cond_9
    invoke-static {v4, v15, v4, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v12, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/p;->f:Ljava/lang/Object;

    check-cast v1, LW1/b;

    iget-object v2, v1, LW1/b;->j:LD0/J;

    sget-object v21, LI0/y;->j:LI0/y;

    const/16 v29, 0x0

    const v30, 0xfffffb

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v2, v0, LV1/p;->h:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v13, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/4 v9, 0x0

    move v14, v8

    move-object v8, v9

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v31, v13

    move-object/from16 v13, v16

    move-object/from16 v32, p1

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x3

    int-to-float v2, v2

    move-object/from16 v3, v32

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v15, p1

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v2, v0, LV1/p;->g:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v4, v31

    iget-wide v4, v4, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-object v1, v1, LW1/b;->k:LD0/J;

    move-object/from16 v22, v1

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v1, p1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_4
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method

.method private final e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    const v1, 0x40328f5c    # 2.79f

    const/high16 v2, 0x41400000    # 12.0f

    move-object/from16 v3, p1

    check-cast v3, Lt/P;

    move-object/from16 v4, p2

    check-cast v4, LJ/p;

    move-object/from16 v5, p3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    const-string v6, "$this$FlowRow"

    invoke-static {v6, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v3, v5, 0x11

    const/16 v5, 0x10

    if-ne v3, v5, :cond_1

    invoke-virtual {v4}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, LJ/p;->Q()V

    goto/16 :goto_4

    :cond_1
    :goto_0
    iget-object v3, v0, LV1/p;->g:Ljava/lang/Object;

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v3}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentSearches()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    sget-object v6, La/a;->f:Li0/f;

    if-eqz v6, :cond_2

    :goto_2
    move-object v12, v6

    goto/16 :goto_3

    :cond_2
    new-instance v6, Li0/e;

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-string v8, "Rounded.History"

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

    const v8, 0x415428f6    # 13.26f

    const/high16 v9, 0x40400000    # 3.0f

    invoke-static {v8, v9}, LB/j;->d(FF)LE2/z;

    move-result-object v8

    const/high16 v15, 0x40800000    # 4.0f

    const/high16 v16, 0x41400000    # 12.0f

    const v11, 0x4102b852    # 8.17f

    const v12, 0x40370a3d    # 2.86f

    const/high16 v13, 0x40800000    # 4.0f

    const v14, 0x40de6666    # 6.95f

    move-object v10, v8

    invoke-virtual/range {v10 .. v16}, LE2/z;->g(FFFFFF)V

    const v9, 0x400d70a4    # 2.21f

    invoke-virtual {v8, v9, v2}, LE2/z;->k(FF)V

    const v15, -0x414ccccd    # -0.35f

    const v16, 0x3f59999a    # 0.85f

    const v11, -0x4119999a    # -0.45f

    const/4 v12, 0x0

    const v13, -0x40d47ae1    # -0.67f

    const v14, 0x3f0a3d71    # 0.54f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v9, 0x40333333    # 2.8f

    invoke-virtual {v8, v1, v9}, LE2/z;->l(FF)V

    const v15, 0x3f35c28f    # 0.71f

    const/16 v16, 0x0

    const v11, 0x3e4ccccd    # 0.2f

    const v12, 0x3e4ccccd    # 0.2f

    const v13, 0x3f028f5c    # 0.51f

    const v14, 0x3e4ccccd    # 0.2f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v9, -0x3fcccccd    # -2.8f

    invoke-virtual {v8, v1, v9}, LE2/z;->l(FF)V

    const v15, -0x4147ae14    # -0.36f

    const v16, -0x40a66666    # -0.85f

    const v11, 0x3e9eb852    # 0.31f

    const v12, -0x416147ae    # -0.31f

    const v13, 0x3db851ec    # 0.09f

    const v14, -0x40a66666    # -0.85f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const/high16 v9, 0x40c00000    # 6.0f

    invoke-virtual {v8, v9, v2}, LE2/z;->k(FF)V

    const v15, 0x40e33333    # 7.1f

    const/high16 v16, -0x3f200000    # -7.0f

    const/4 v11, 0x0

    const v12, -0x3f866666    # -3.9f

    const v13, 0x404b851f    # 3.18f

    const v14, -0x3f1e6666    # -7.05f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v15, 0x40dccccd    # 6.9f

    const v16, 0x40dccccd    # 6.9f

    const v11, 0x406e147b    # 3.72f

    const v12, 0x3d4ccccd    # 0.05f

    const v13, 0x40db3333    # 6.85f

    const v14, 0x404b851f    # 3.18f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const/high16 v15, -0x3f200000    # -7.0f

    const v16, 0x40e33333    # 7.1f

    const v11, 0x3d4ccccd    # 0.05f

    const v12, 0x407a3d71    # 3.91f

    const v13, -0x3fb9999a    # -3.1f

    const v14, 0x40e33333    # 7.1f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v15, -0x3f770a3d    # -4.28f

    const v16, -0x40428f5c    # -1.48f

    const v11, -0x4031eb85    # -1.61f

    const/4 v12, 0x0

    const v14, -0x40f33333    # -0.55f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v15, -0x40570a3d    # -1.32f

    const v16, 0x3da3d70a    # 0.08f

    const v11, -0x41333333    # -0.4f

    const v12, -0x416147ae    # -0.31f

    const v13, -0x408a3d71    # -0.96f

    const v14, -0x4170a3d7    # -0.28f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v15, 0x3da3d70a    # 0.08f

    const v16, 0x3fbeb852    # 1.49f

    const v11, -0x4128f5c3    # -0.42f

    const v12, 0x3ed70a3d    # 0.42f

    const v13, -0x413851ec    # -0.39f

    const v14, 0x3f90a3d7    # 1.13f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const/high16 v15, 0x41500000    # 13.0f

    const/high16 v16, 0x41a80000    # 21.0f

    const/high16 v11, 0x41100000    # 9.0f

    const v12, 0x41a251ec    # 20.29f

    const v13, 0x412e8f5c    # 10.91f

    const/high16 v14, 0x41a80000    # 21.0f

    invoke-virtual/range {v10 .. v16}, LE2/z;->g(FFFFFF)V

    const/high16 v15, 0x41100000    # 9.0f

    const v16, -0x3eebd70a    # -9.26f

    const v11, 0x40a1999a    # 5.05f

    const/4 v12, 0x0

    const v13, 0x41123d71    # 9.14f

    const v14, -0x3f7a8f5c    # -4.17f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v15, -0x3ef428f6    # -8.74f

    const v16, -0x3ef428f6    # -8.74f

    const v11, -0x41fae148    # -0.13f

    const v12, -0x3f69eb85    # -4.69f

    const v13, -0x3f7e6666    # -4.05f

    const v14, -0x3ef63d71    # -8.61f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8}, LE2/z;->f()V

    const/high16 v9, 0x414c0000    # 12.75f

    const/high16 v10, 0x41000000    # 8.0f

    invoke-virtual {v8, v9, v10}, LE2/z;->m(FF)V

    const/high16 v15, -0x40c00000    # -0.75f

    const/high16 v16, 0x3f400000    # 0.75f

    const v11, -0x412e147b    # -0.41f

    const/4 v12, 0x0

    const/high16 v13, -0x40c00000    # -0.75f

    const v14, 0x3eae147b    # 0.34f

    move-object v10, v8

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v9, 0x406b851f    # 3.68f

    invoke-virtual {v8, v9}, LE2/z;->r(F)V

    const v15, 0x3efae148    # 0.49f

    const v16, 0x3f5c28f6    # 0.86f

    const/4 v11, 0x0

    const v12, 0x3eb33333    # 0.35f

    const v13, 0x3e428f5c    # 0.19f

    const v14, 0x3f2e147b    # 0.68f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v9, 0x4047ae14    # 3.12f

    const v10, 0x3feccccd    # 1.85f

    invoke-virtual {v8, v9, v10}, LE2/z;->l(FF)V

    const v15, 0x3f83d70a    # 1.03f

    const v16, -0x417ae148    # -0.26f

    const v11, 0x3eb851ec    # 0.36f

    const v12, 0x3e570a3d    # 0.21f

    const v13, 0x3f51eb85    # 0.82f

    const v14, 0x3db851ec    # 0.09f

    move-object v10, v8

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v15, -0x417ae148    # -0.26f

    const v16, -0x407c28f6    # -1.03f

    const v11, 0x3e570a3d    # 0.21f

    const v12, -0x4147ae14    # -0.36f

    const v13, 0x3db851ec    # 0.09f

    const v14, -0x40ae147b    # -0.82f

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    const v9, -0x3fc7ae14    # -2.88f

    const v10, -0x40251eb8    # -1.71f

    invoke-virtual {v8, v9, v10}, LE2/z;->l(FF)V

    const v9, -0x3fa66666    # -3.4f

    invoke-virtual {v8, v9}, LE2/z;->r(F)V

    const/high16 v15, -0x40c00000    # -0.75f

    const v16, -0x40c28f5c    # -0.74f

    const/4 v11, 0x0

    const v12, -0x41333333    # -0.4f

    const v13, -0x4151eb85    # -0.34f

    const v14, -0x40c28f5c    # -0.74f

    move-object v10, v8

    invoke-virtual/range {v10 .. v16}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v8}, LE2/z;->f()V

    iget-object v8, v8, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v6, v8, v7}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v6}, Li0/e;->b()Li0/f;

    move-result-object v6

    sput-object v6, La/a;->f:Li0/f;

    goto/16 :goto_2

    :goto_3
    const v6, -0x72bbafa9

    invoke-virtual {v4, v6}, LJ/p;->V(I)V

    iget-object v6, v0, LV1/p;->h:Ljava/lang/Object;

    move-object v8, v6

    check-cast v8, LV1/S2;

    invoke-virtual {v4, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    iget-object v7, v0, LV1/p;->e:Ljava/lang/Object;

    move-object v9, v7

    check-cast v9, La0/h;

    invoke-virtual {v4, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    invoke-virtual {v4, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_3

    sget-object v6, LJ/l;->a:LJ/W;

    if-ne v7, v6, :cond_4

    :cond_3
    new-instance v13, LV1/T3;

    iget-object v6, v0, LV1/p;->f:Ljava/lang/Object;

    move-object v10, v6

    check-cast v10, LJ/c0;

    const/4 v11, 0x1

    move-object v6, v13

    move-object v7, v5

    invoke-direct/range {v6 .. v11}, LV1/T3;-><init>(Ljava/lang/String;LV1/S2;La0/h;LJ/c0;I)V

    invoke-virtual {v4, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v7, v13

    :cond_4
    check-cast v7, LD2/a;

    const/4 v6, 0x0

    invoke-virtual {v4, v6}, LJ/p;->q(Z)V

    invoke-static {v12, v5, v7, v4, v6}, LV1/V3;->e(Li0/f;Ljava/lang/String;LD2/a;LJ/p;I)V

    goto/16 :goto_1

    :cond_5
    :goto_4
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 66

    move-object/from16 v0, p0

    iget v1, v0, LV1/p;->d:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Lt/P;

    move-object/from16 v4, p2

    check-cast v4, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$FlowRow"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1

    invoke-virtual {v4}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, LJ/p;->Q()V

    goto/16 :goto_b

    :cond_1
    :goto_0
    sget-object v1, LV1/V3;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq2/i;

    iget-object v3, v2, Lq2/i;->d:Ljava/lang/Object;

    move-object v5, v3

    check-cast v5, Ljava/lang/String;

    iget-object v2, v2, Lq2/i;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, v0, LV1/p;->g:Ljava/lang/Object;

    check-cast v3, LJ/c0;

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-static {v6, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v27

    sget-object v6, LV/n;->a:LV/n;

    sget-object v7, Lx/e;->a:Lx/d;

    invoke-static {v6, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v6

    iget-object v8, v0, LV1/p;->e:Ljava/lang/Object;

    move-object v15, v8

    check-cast v15, LW1/a;

    iget-boolean v14, v15, LW1/a;->a:Z

    if-eqz v27, :cond_2

    iget-wide v8, v15, LW1/a;->b:J

    goto :goto_3

    :cond_2
    if-eqz v14, :cond_3

    sget-wide v8, Lc0/u;->d:J

    const v10, 0x3d8f5c29    # 0.07f

    :goto_2
    invoke-static {v10, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v8

    goto :goto_3

    :cond_3
    sget-wide v8, Lc0/u;->d:J

    const v10, 0x3f19999a    # 0.6f

    goto :goto_2

    :goto_3
    sget-object v10, Lc0/p;->a:LI0/E;

    invoke-static {v6, v8, v9, v10}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v6

    const/4 v13, 0x1

    int-to-float v8, v13

    if-eqz v27, :cond_4

    sget-wide v9, Lc0/u;->g:J

    goto :goto_4

    :cond_4
    iget-wide v9, v15, LW1/a;->f:J

    :goto_4
    invoke-static {v6, v8, v9, v10, v7}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v16

    const v6, -0x72ba4c0b

    invoke-virtual {v4, v6}, LJ/p;->V(I)V

    invoke-virtual {v4, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_5

    sget-object v6, LJ/l;->a:LJ/W;

    if-ne v7, v6, :cond_6

    :cond_5
    new-instance v7, LV1/x3;

    const/4 v6, 0x2

    invoke-direct {v7, v5, v3, v6}, LV1/x3;-><init>(Ljava/lang/String;LJ/c0;I)V

    invoke-virtual {v4, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    move-object/from16 v20, v7

    check-cast v20, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v4, v3}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    const/16 v6, 0xe

    int-to-float v6, v6

    const/16 v7, 0x8

    int-to-float v7, v7

    invoke-static {v3, v6, v7}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    sget-object v6, LV/b;->n:LV/h;

    const/4 v7, 0x6

    int-to-float v7, v7

    invoke-static {v7}, Lt/i;->h(F)Lt/f;

    move-result-object v7

    const/16 v8, 0x36

    invoke-static {v7, v6, v4, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v4, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v10, v4, LJ/p;->O:Z

    if-eqz v10, :cond_7

    invoke-virtual {v4, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_7
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_5
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v4, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v4, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v4, LJ/p;->O:Z

    if-nez v8, :cond_8

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_9

    :cond_8
    invoke-static {v7, v4, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_9
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v4, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v3, v0, LV1/p;->f:Ljava/lang/Object;

    move-object v11, v3

    check-cast v11, LW1/b;

    const/16 v3, 0xc

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v31

    const/16 v41, 0x0

    const v42, 0xfffffd

    iget-object v3, v11, LW1/b;->l:LD0/J;

    const-wide/16 v29, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const-wide/16 v38, 0x0

    const/16 v40, 0x0

    move-object/from16 v28, v3

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const-wide v28, 0xff141416L

    if-eqz v27, :cond_b

    if-eqz v14, :cond_a

    invoke-static/range {v28 .. v29}, Lc0/p;->d(J)J

    move-result-wide v6

    :goto_6
    move-wide/from16 v30, v6

    goto :goto_7

    :cond_a
    sget-wide v6, Lc0/u;->d:J

    goto :goto_6

    :cond_b
    iget-wide v6, v15, LW1/a;->c:J

    goto :goto_6

    :goto_7
    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v43, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move/from16 v32, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v45, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v4

    move-object/from16 v46, v5

    move-wide/from16 v4, v30

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    iget-object v2, v0, LV1/p;->h:Ljava/lang/Object;

    move-object/from16 v3, v46

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-wide/high16 v3, 0x4023000000000000L    # 9.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v8

    const-wide v3, 0x3fd999999999999aL    # 0.4

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v13

    const/16 v18, 0x0

    const v19, 0xffff7d

    move-object/from16 v3, v43

    iget-object v5, v3, LW1/b;->e:LD0/J;

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    invoke-static/range {v5 .. v19}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    if-eqz v27, :cond_d

    if-eqz v32, :cond_c

    invoke-static/range {v28 .. v29}, Lc0/p;->d(J)J

    move-result-wide v3

    const v5, 0x3f266666    # 0.65f

    :goto_8
    invoke-static {v5, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    :goto_9
    move-wide v4, v3

    goto :goto_a

    :cond_c
    sget-wide v3, Lc0/u;->d:J

    const v5, 0x3f333333    # 0.7f

    goto :goto_8

    :cond_d
    move-object/from16 v8, v45

    iget-wide v3, v8, LW1/a;->d:J

    goto :goto_9

    :goto_a
    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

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

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    move-object v4, v2

    goto/16 :goto_1

    :cond_e
    :goto_b
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    invoke-direct/range {p0 .. p3}, LV1/p;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :pswitch_1
    invoke-direct/range {p0 .. p3}, LV1/p;->d(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v14, p2

    check-cast v14, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_10

    invoke-virtual {v14}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_f

    goto :goto_c

    :cond_f
    invoke-virtual {v14}, LJ/p;->Q()V

    goto/16 :goto_e

    :cond_10
    :goto_c
    const/16 v1, 0xc

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    sget-object v2, LV/n;->a:LV/n;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v4, 0x6

    invoke-static {v1, v3, v14, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v3, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v14, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v6, v14, LJ/p;->O:Z

    if-eqz v6, :cond_11

    invoke-virtual {v14, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_11
    invoke-virtual {v14}, LJ/p;->i0()V

    :goto_d
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v14, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v14, LJ/p;->O:Z

    if-nez v4, :cond_12

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_13

    :cond_12
    invoke-static {v3, v14, v3, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_13
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v14, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/p;->g:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    const v2, -0x39c43a9b

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    invoke-virtual {v14, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v15, LJ/l;->a:LJ/W;

    if-nez v2, :cond_14

    if-ne v4, v15, :cond_15

    :cond_14
    new-instance v4, LV1/l;

    const/4 v2, 0x4

    invoke-direct {v4, v1, v2}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v14, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_15
    check-cast v4, LD2/c;

    const/4 v1, 0x0

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    const v12, 0x180c06

    const/16 v13, 0x1b0

    const-string v2, "Display name"

    const-string v5, "How your name appears on this device"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x28

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v11, v14

    invoke-static/range {v2 .. v13}, Lp3/l;->m(Ljava/lang/String;Ljava/lang/String;LD2/c;Ljava/lang/String;LV/q;ZILjava/lang/String;Ljava/lang/String;LJ/p;II)V

    iget-object v2, v0, LV1/p;->h:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const v4, -0x39c4173e

    invoke-virtual {v14, v4}, LJ/p;->V(I)V

    invoke-virtual {v14, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_16

    if-ne v5, v15, :cond_17

    :cond_16
    new-instance v5, LV1/l;

    const/4 v4, 0x5

    invoke-direct {v5, v2, v4}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v14, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_17
    move-object v4, v5

    check-cast v4, LD2/c;

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    const v12, 0x6d80c06

    const/16 v13, 0x30

    const-string v2, "Username"

    const-string v5, "e.g. nishant.music (unique on this device)"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x14

    const-string v9, "@"

    const-string v10, "Unique only among profiles saved on this device \u2014 it is not a global account handle."

    move-object v11, v14

    invoke-static/range {v2 .. v13}, Lp3/l;->m(Ljava/lang/String;Ljava/lang/String;LD2/c;Ljava/lang/String;LV/q;ZILjava/lang/String;Ljava/lang/String;LJ/p;II)V

    iget-object v2, v0, LV1/p;->e:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const v4, -0x39c3e0f6

    invoke-virtual {v14, v4}, LJ/p;->V(I)V

    invoke-virtual {v14, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_18

    if-ne v5, v15, :cond_19

    :cond_18
    new-instance v5, LV1/l;

    const/4 v4, 0x6

    invoke-direct {v5, v2, v4}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v14, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_19
    move-object v4, v5

    check-cast v4, LD2/c;

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    const v12, 0x1b0c06

    const/16 v13, 0x190

    const-string v2, "Bio"

    const-string v5, "A short line about your taste in music (optional)"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xa0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v11, v14

    invoke-static/range {v2 .. v13}, Lp3/l;->m(Ljava/lang/String;Ljava/lang/String;LD2/c;Ljava/lang/String;LV/q;ZILjava/lang/String;Ljava/lang/String;LJ/p;II)V

    iget-object v2, v0, LV1/p;->f:Ljava/lang/Object;

    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const v4, -0x39c3c74c

    invoke-virtual {v14, v4}, LJ/p;->V(I)V

    invoke-virtual {v14, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_1a

    if-ne v5, v15, :cond_1b

    :cond_1a
    new-instance v5, LV1/l;

    const/4 v4, 0x7

    invoke-direct {v5, v2, v4}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v14, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    move-object v4, v5

    check-cast v4, LD2/c;

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    const v12, 0x180c06

    const/16 v13, 0x1b0

    const-string v2, "Location"

    const-string v5, "Optional \u2014 e.g. a city or region"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x28

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v11, v14

    invoke-static/range {v2 .. v13}, Lp3/l;->m(Ljava/lang/String;Ljava/lang/String;LD2/c;Ljava/lang/String;LV/q;ZILjava/lang/String;Ljava/lang/String;LJ/p;II)V

    const/4 v1, 0x1

    invoke-virtual {v14, v1}, LJ/p;->q(Z)V

    :goto_e
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, Lt/P;

    move-object/from16 v8, p2

    check-cast v8, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$FlowRow"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1d

    invoke-virtual {v8}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_f

    :cond_1c
    invoke-virtual {v8}, LJ/p;->Q()V

    goto :goto_11

    :cond_1d
    :goto_f
    iget-object v1, v0, LV1/p;->g:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_10
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    sget v3, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v7, v3, 0x240

    iget-object v3, v0, LV1/p;->e:Ljava/lang/Object;

    move-object v4, v3

    check-cast v4, LV1/S2;

    iget-object v3, v0, LV1/p;->f:Ljava/lang/Object;

    move-object v5, v3

    check-cast v5, Ljava/util/List;

    iget-object v3, v0, LV1/p;->h:Ljava/lang/Object;

    check-cast v3, LV1/j4;

    move-object v6, v8

    invoke-static/range {v2 .. v7}, LV1/B1;->f(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;Ljava/util/List;LJ/p;I)V

    goto :goto_10

    :cond_1e
    :goto_11
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_4
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v2, p2

    check-cast v2, LJ/p;

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    const-string v4, "$this$GlassPanel"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v3, 0x11

    const/16 v3, 0x10

    if-ne v1, v3, :cond_20

    invoke-virtual {v2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_1f

    goto :goto_12

    :cond_1f
    invoke-virtual {v2}, LJ/p;->Q()V

    goto/16 :goto_14

    :cond_20
    :goto_12
    sget-object v1, LV/n;->a:LV/n;

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    sget-object v4, LV/b;->n:LV/h;

    sget-object v5, Lt/i;->f:Lt/d;

    const/16 v6, 0x36

    invoke-static {v5, v4, v2, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v2, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v8, v2, LJ/p;->O:Z

    if-eqz v8, :cond_21

    invoke-virtual {v2, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_13

    :cond_21
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_13
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v2, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v2, LJ/p;->O:Z

    if-nez v6, :cond_22

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_23

    :cond_22
    invoke-static {v5, v2, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_23
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v2, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/p;->g:Ljava/lang/Object;

    check-cast v1, LV1/Q3;

    iget-object v1, v1, LV1/Q3;->c:Ljava/lang/String;

    if-nez v1, :cond_24

    const-string v1, "Could not load recommendations right now."

    :cond_24
    iget-object v4, v0, LV1/p;->f:Ljava/lang/Object;

    move-object v15, v4

    check-cast v15, LW1/b;

    iget-object v4, v0, LV1/p;->e:Ljava/lang/Object;

    check-cast v4, LW1/a;

    invoke-static {v3}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    iget-wide v4, v4, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object v6, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-object v6, v6, LW1/b;->j:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x0

    move-object v6, v2

    move-object v2, v1

    move-object/from16 v23, v6

    move-object v1, v6

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x2af7d15b

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    iget-object v2, v0, LV1/p;->h:Ljava/lang/Object;

    check-cast v2, LV1/S2;

    invoke-virtual {v1, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_25

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_26

    :cond_25
    new-instance v4, LV1/c1;

    const/4 v3, 0x1

    invoke-direct {v4, v2, v3}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_26
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const/4 v9, 0x6

    const/16 v10, 0x3c

    const-string v2, "Try again"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v8, v1

    invoke-static/range {v2 .. v10}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_14
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_5
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_28

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_27

    goto :goto_15

    :cond_27
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_1d

    :cond_28
    :goto_15
    sget-object v1, LV/b;->n:LV/h;

    sget-object v8, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->a:Lt/g0;

    const/16 v3, 0x30

    invoke-static {v2, v1, v15, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v1

    iget v2, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v15, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-eqz v5, :cond_29

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_16

    :cond_29
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_16
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_2a

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2b

    :cond_2a
    invoke-static {v2, v15, v2, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2b
    sget-object v12, Lu0/j;->d:Lu0/h;

    invoke-static {v12, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v2, v0, LV1/p;->g:Ljava/lang/Object;

    move-object v13, v2

    check-cast v13, Ljava/lang/Boolean;

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v7, 0x0

    iget-object v3, v0, LV1/p;->e:Ljava/lang/Object;

    move-object v6, v3

    check-cast v6, LW1/a;

    if-eqz v2, :cond_2c

    const v2, 0x5107cd24

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    iget-wide v2, v6, LW1/a;->k:J

    const/4 v4, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x2

    move-object v5, v15

    move-object/from16 v47, v6

    move/from16 v6, v16

    move v0, v7

    move/from16 v7, v17

    invoke-static/range {v2 .. v7}, LV1/C0;->o(JFLJ/p;II)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    move-object/from16 v4, v47

    goto :goto_18

    :cond_2c
    move-object/from16 v47, v6

    move v0, v7

    const v2, 0x5108a415

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    const/4 v2, 0x7

    int-to-float v2, v2

    invoke-static {v8, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    sget-object v3, Lx/e;->a:Lx/d;

    invoke-static {v2, v3}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v13, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2d

    move-object/from16 v4, v47

    iget-wide v5, v4, LW1/a;->l:J

    goto :goto_17

    :cond_2d
    move-object/from16 v4, v47

    iget-wide v5, v4, LW1/a;->d:J

    :goto_17
    sget-object v3, Lc0/p;->a:LI0/E;

    invoke-static {v2, v5, v6, v3}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    invoke-static {v2, v15, v0}, Lt/n;->a(LV/q;LJ/p;I)V

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    :goto_18
    const/16 v2, 0x9

    int-to-float v2, v2

    invoke-static {v8, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    sget-object v3, Lt/i;->c:Lt/c;

    sget-object v5, LV/b;->p:LV/g;

    invoke-static {v3, v5, v15, v0}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v0

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_2e

    invoke-virtual {v15, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_19

    :cond_2e
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_19
    invoke-static {v10, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-nez v0, :cond_2f

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_30

    :cond_2f
    invoke-static {v3, v15, v3, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_30
    invoke-static {v12, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    const-string v0, "Connected"

    :goto_1a
    move-object v2, v0

    move-object/from16 v0, p0

    goto :goto_1b

    :cond_31
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v13, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_32

    const-string v0, "Offline"

    goto :goto_1a

    :cond_32
    const-string v0, "Checking\u2026"

    goto :goto_1a

    :goto_1b
    iget-object v1, v0, LV1/p;->f:Ljava/lang/Object;

    check-cast v1, LW1/b;

    iget-object v3, v1, LW1/b;->k:LD0/J;

    sget-object v21, LI0/y;->j:LI0/y;

    const/16 v29, 0x0

    const v30, 0xfffffb

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-wide v11, v4, LW1/a;->b:J

    const/16 v25, 0xc00

    const v26, 0xdffa

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v27, v11

    move-wide/from16 v11, v16

    const/4 v5, 0x0

    move-object/from16 v48, v13

    move-object v13, v5

    move-object/from16 v49, v14

    move-object v14, v5

    move-object v5, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v50, v4

    move-object/from16 p1, v5

    move-wide/from16 v4, v27

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v3, v48

    move-object/from16 v2, v49

    invoke-static {v3, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_33

    const-string v2, "AR Stream \u00b7 Live"

    goto :goto_1c

    :cond_33
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_34

    const-string v2, "AR Stream \u00b7 Unavailable"

    goto :goto_1c

    :cond_34
    const-string v2, "AR Stream"

    :goto_1c
    const-wide/high16 v3, 0x4025000000000000L    # 10.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v8

    const/16 v18, 0x0

    const v19, 0xfffffd

    iget-object v5, v1, LW1/b;->k:LD0/J;

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    invoke-static/range {v5 .. v19}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v1, v50

    iget-wide v4, v1, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v12, 0x1

    move-object/from16 v13, p1

    invoke-virtual {v13, v12}, LJ/p;->q(Z)V

    iget-object v2, v0, LV1/p;->h:Ljava/lang/Object;

    check-cast v2, LV1/j4;

    iget-boolean v2, v2, LV1/j4;->F:Z

    const/4 v3, 0x2

    int-to-float v7, v3

    const/16 v3, 0xc

    int-to-float v8, v3

    const v10, 0x36c00

    const/4 v11, 0x2

    const/4 v3, 0x0

    iget-wide v4, v1, LW1/a;->h:J

    const/4 v6, 0x3

    move-object v9, v13

    invoke-static/range {v2 .. v11}, LV1/C0;->g(ZLV/q;JIFFLJ/p;II)V

    invoke-virtual {v13, v12}, LJ/p;->q(Z)V

    :goto_1d
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_6
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_36

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_35

    goto :goto_1e

    :cond_35
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_2a

    :cond_36
    :goto_1e
    sget-object v1, LV/n;->a:LV/n;

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-static {v1, v14}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->n:LV/h;

    sget-object v4, Lt/i;->a:Lt/g0;

    const/16 v5, 0x30

    invoke-static {v4, v3, v15, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_37

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_1f

    :cond_37
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1f
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_38

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_39

    :cond_38
    invoke-static {v4, v15, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_39
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, -0x2fd4486a

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    sget-object v2, LV1/T2;->j:Lx2/a;

    invoke-virtual {v2}, Lr2/d;->iterator()Ljava/util/Iterator;

    move-result-object v27

    :goto_20
    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v13, 0x1

    const/4 v3, 0x0

    if-eqz v2, :cond_46

    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/T2;

    iget-object v4, v0, LV1/p;->g:Ljava/lang/Object;

    check-cast v4, LV1/T2;

    if-ne v4, v2, :cond_3a

    move v9, v13

    goto :goto_21

    :cond_3a
    move v9, v3

    :goto_21
    invoke-static {v14}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    sget-object v5, Lx/e;->a:Lx/d;

    invoke-static {v4, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v4

    iget-object v5, v0, LV1/p;->e:Ljava/lang/Object;

    move-object v10, v5

    check-cast v10, LW1/a;

    if-eqz v9, :cond_3b

    iget-wide v5, v10, LW1/a;->b:J

    goto :goto_22

    :cond_3b
    sget-wide v5, Lc0/u;->g:J

    :goto_22
    sget-object v7, Lc0/p;->a:LI0/E;

    invoke-static {v4, v5, v6, v7}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v16

    const v4, -0x6580d76a

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    iget-object v4, v0, LV1/p;->h:Ljava/lang/Object;

    check-cast v4, LV1/S2;

    invoke-virtual {v15, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v15, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_3c

    sget-object v5, LJ/l;->a:LJ/W;

    if-ne v6, v5, :cond_3d

    :cond_3c
    new-instance v6, LV1/z;

    const/4 v5, 0x1

    invoke-direct {v6, v4, v2, v5}, LV1/z;-><init>(LV1/S2;LV1/T2;I)V

    invoke-virtual {v15, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3d
    move-object/from16 v20, v6

    check-cast v20, LD2/a;

    invoke-virtual {v15, v3}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v3

    const/4 v4, 0x7

    int-to-float v4, v4

    const/4 v5, 0x0

    invoke-static {v3, v5, v4, v13}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    sget-object v4, LV/b;->q:LV/g;

    const/4 v5, 0x2

    int-to-float v5, v5

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v5

    const/16 v6, 0x36

    invoke-static {v5, v4, v15, v6}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_3e

    invoke-virtual {v15, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_23

    :cond_3e
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_23
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v15, LJ/p;->O:Z

    if-nez v6, :cond_3f

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_40

    :cond_3f
    invoke-static {v5, v15, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_40
    sget-object v4, Lu0/j;->d:Lu0/h;

    invoke-static {v4, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2}, Landroid/support/v4/media/session/b;->V(LV1/T2;)Li0/f;

    move-result-object v3

    const-wide v11, 0xff141416L

    if-eqz v9, :cond_41

    iget-boolean v4, v10, LW1/a;->a:Z

    if-eqz v4, :cond_41

    invoke-static {v11, v12}, Lc0/p;->d(J)J

    move-result-wide v4

    :goto_24
    move-wide v5, v4

    goto :goto_25

    :cond_41
    if-eqz v9, :cond_42

    sget-wide v4, Lc0/u;->d:J

    goto :goto_24

    :cond_42
    iget-wide v4, v10, LW1/a;->c:J

    goto :goto_24

    :goto_25
    const/16 v4, 0x13

    int-to-float v4, v4

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    iget-object v8, v2, LV1/T2;->d:Ljava/lang/String;

    const/16 v16, 0x180

    move-object v2, v3

    move-object v3, v8

    move-object v7, v15

    move-object/from16 v22, v8

    move/from16 v8, v16

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    iget-object v2, v0, LV1/p;->f:Ljava/lang/Object;

    check-cast v2, LW1/b;

    iget-object v2, v2, LW1/b;->k:LD0/J;

    const/16 v3, 0xa

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v31

    if-eqz v9, :cond_43

    sget-object v3, LI0/y;->j:LI0/y;

    :goto_26
    move-object/from16 v33, v3

    goto :goto_27

    :cond_43
    sget-object v3, LI0/y;->i:LI0/y;

    goto :goto_26

    :goto_27
    const/16 v41, 0x0

    const v42, 0xfffff9

    const-wide/16 v29, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const-wide/16 v38, 0x0

    const/16 v40, 0x0

    move-object/from16 v28, v2

    invoke-static/range {v28 .. v42}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    if-eqz v9, :cond_44

    iget-boolean v2, v10, LW1/a;->a:Z

    if-eqz v2, :cond_44

    invoke-static {v11, v12}, Lc0/p;->d(J)J

    move-result-wide v2

    :goto_28
    move-wide v4, v2

    goto :goto_29

    :cond_44
    if-eqz v9, :cond_45

    sget-wide v2, Lc0/u;->d:J

    goto :goto_28

    :cond_45
    iget-wide v2, v10, LW1/a;->c:J

    goto :goto_28

    :goto_29
    const/16 v25, 0xc00

    const v26, 0xdffa

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v2, 0x0

    move-object v13, v2

    move/from16 v28, v14

    move-object v14, v2

    const-wide/16 v16, 0x0

    move-object v2, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v4, 0x1

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    move-object v15, v2

    move/from16 v14, v28

    goto/16 :goto_20

    :cond_46
    move v4, v13

    move-object v2, v15

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    :goto_2a
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_7
    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v1, 0x11

    and-int/2addr v2, v1

    const/16 v3, 0x10

    if-ne v2, v3, :cond_48

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_47

    goto :goto_2b

    :cond_47
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_33

    :cond_48
    :goto_2b
    sget-object v14, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v2, v3, v15, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_49

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2c

    :cond_49
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2c
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v15, LJ/p;->O:Z

    if-nez v8, :cond_4a

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_4b

    :cond_4a
    invoke-static {v3, v15, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4b
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, LV/b;->n:LV/h;

    const/16 v8, 0xa

    int-to-float v11, v8

    invoke-static {v11}, Lt/i;->h(F)Lt/f;

    move-result-object v8

    const/16 v9, 0x36

    invoke-static {v8, v5, v15, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v8, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v15, v14}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v12, v15, LJ/p;->O:Z

    if-eqz v12, :cond_4c

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2d

    :cond_4c
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2d
    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_4d

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v5, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4e

    :cond_4d
    invoke-static {v8, v15, v8, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4e
    invoke-static {v3, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v5, 0x22

    int-to-float v5, v5

    invoke-static {v14, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    sget-object v8, Lx/e;->a:Lx/d;

    invoke-static {v5, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    iget-object v8, v0, LV1/p;->e:Ljava/lang/Object;

    move-object v12, v8

    check-cast v12, LW1/a;

    iget-wide v8, v12, LW1/a;->j:J

    sget-object v10, Lc0/p;->a:LI0/E;

    invoke-static {v5, v8, v9, v10}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    sget-object v9, LV/b;->h:LV/i;

    invoke-static {v9, v13}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v8

    iget v13, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v15, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 p3, v9

    iget-boolean v9, v15, LJ/p;->O:Z

    if-eqz v9, :cond_4f

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2e

    :cond_4f
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2e
    invoke-static {v7, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_50

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_51

    :cond_50
    invoke-static {v13, v15, v13, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_51
    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/p;->g:Ljava/lang/Object;

    check-cast v1, LV1/Q0;

    iget-object v2, v1, LV1/Q0;->c:Li0/f;

    const/16 v3, 0x11

    int-to-float v3, v3

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    iget-wide v5, v12, LW1/a;->h:J

    const/16 v8, 0x1b0

    const/4 v3, 0x0

    move-object v7, v15

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v13, 0x1

    invoke-virtual {v15, v13}, LJ/p;->q(Z)V

    iget-object v2, v0, LV1/p;->f:Ljava/lang/Object;

    move-object v9, v2

    check-cast v9, LW1/b;

    iget-object v2, v9, LW1/b;->i:LD0/J;

    const/16 v3, 0x12

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffffd

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v8}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    iget-object v2, v1, LV1/Q0;->b:Ljava/lang/String;

    iget-wide v4, v12, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/16 v16, 0x0

    move-object/from16 v8, v16

    move-object/from16 v51, p3

    move-object/from16 v52, v9

    move-object/from16 v9, v16

    move-object/from16 v53, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move/from16 v54, v11

    move-object/from16 v55, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 v56, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    sget-object v2, LV1/q;->a:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v2

    const/4 v15, 0x1

    add-int/2addr v2, v15

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x2

    invoke-static {v3, v2}, LN2/o;->L0(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "GUIDE "

    const-string v4, "/08"

    invoke-static {v3, v2, v4}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-wide/high16 v3, 0x4021000000000000L    # 8.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v19

    const-wide v3, 0x3fe999999999999aL    # 0.8

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v29, 0x0

    const v30, 0xffff7d

    move-object/from16 v14, v52

    iget-object v3, v14, LW1/b;->e:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v13, v55

    iget-wide v4, v13, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v57, v13

    move-object/from16 v13, v16

    move-object/from16 v58, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v15, 0x1

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    move/from16 v13, v54

    move-object/from16 v14, v56

    invoke-static {v14, v13}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const v3, -0x1ae803b1

    invoke-virtual {v2, v3}, LJ/p;->V(I)V

    iget-object v3, v1, LV1/Q0;->d:Ljava/util/List;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v27

    const/4 v3, 0x0

    :goto_2f
    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/16 v28, 0x0

    const/16 v11, 0x14

    const/16 v29, 0xd

    if-eqz v4, :cond_54

    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v30, v3, 0x1

    if-ltz v3, :cond_53

    move-object/from16 v22, v4

    check-cast v22, Ljava/lang/String;

    const v4, -0x1ae7ff2d

    invoke-virtual {v2, v4}, LJ/p;->V(I)V

    if-lez v3, :cond_52

    const/16 v3, 0x8

    int-to-float v3, v3

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2, v3}, Lt/b;->b(LJ/p;LV/q;)V

    :cond_52
    const/4 v12, 0x0

    invoke-virtual {v2, v12}, LJ/p;->q(Z)V

    invoke-static/range {v29 .. v29}, Lp3/l;->M(I)J

    move-result-wide v34

    invoke-static {v11}, Lp3/l;->M(I)J

    move-result-wide v41

    const/16 v44, 0x0

    const v45, 0xfdfffd

    move-object/from16 v11, v58

    iget-object v3, v11, LW1/b;->k:LD0/J;

    const-wide/16 v32, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const/16 v43, 0x0

    move-object/from16 v31, v3

    invoke-static/range {v31 .. v45}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v10, v57

    iget-wide v4, v10, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v16, 0x0

    move-object/from16 v59, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v60, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move/from16 v61, v13

    move-object/from16 v13, v16

    move-object/from16 v62, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    move/from16 v3, v30

    move-object/from16 v57, v59

    move-object/from16 v58, v60

    move/from16 v13, v61

    move-object/from16 v14, v62

    const/4 v15, 0x1

    goto/16 :goto_2f

    :cond_53
    invoke-static {}, Lr2/m;->x()V

    throw v28

    :cond_54
    move/from16 v61, v13

    move-object/from16 v62, v14

    move-object/from16 v59, v57

    move-object/from16 v60, v58

    const/4 v15, 0x0

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    const v3, -0x1ae7e70b

    invoke-virtual {v2, v3}, LJ/p;->V(I)V

    iget-object v3, v1, LV1/Q0;->e:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_5c

    move/from16 v4, v61

    move-object/from16 v14, v62

    invoke-static {v14, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v2, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v27

    move v13, v15

    :goto_30
    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5c

    invoke-interface/range {v27 .. v27}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v30, v13, 0x1

    if-ltz v13, :cond_5b

    move-object/from16 v31, v3

    check-cast v31, Ljava/lang/String;

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v14, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    const/4 v4, 0x3

    int-to-float v4, v4

    const/4 v5, 0x0

    const/4 v12, 0x1

    invoke-static {v3, v5, v4, v12}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v3

    sget-object v4, LV/b;->m:LV/h;

    sget-object v5, Lt/i;->a:Lt/g0;

    const/16 v6, 0x30

    invoke-static {v5, v4, v2, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v2, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v8, v2, LJ/p;->O:Z

    if-eqz v8, :cond_55

    invoke-virtual {v2, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_31

    :cond_55
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_31
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v2, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v2, LJ/p;->O:Z

    if-nez v9, :cond_56

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_57

    :cond_56
    invoke-static {v5, v2, v5, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_57
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v2, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    int-to-float v3, v11

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    sget-object v9, Lx/e;->a:Lx/d;

    invoke-static {v3, v9}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    move-object/from16 v10, v59

    iget-wide v11, v10, LW1/a;->j:J

    move-object/from16 v9, v53

    invoke-static {v3, v11, v12, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    move-object/from16 v11, v51

    invoke-static {v11, v15}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v12

    iget v13, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v15

    invoke-static {v2, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v2}, LJ/p;->Z()V

    move-object/from16 v53, v9

    iget-boolean v9, v2, LJ/p;->O:Z

    if-eqz v9, :cond_58

    invoke-virtual {v2, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_32

    :cond_58
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_32
    invoke-static {v8, v2, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v2, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v2, LJ/p;->O:Z

    if-nez v4, :cond_59

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v4, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5a

    :cond_59
    invoke-static {v13, v2, v13, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_5a
    invoke-static {v5, v2, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {v30 .. v30}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v22

    const/16 v15, 0x9

    invoke-static {v15}, Lp3/l;->M(I)J

    move-result-wide v35

    const/16 v45, 0x0

    const v46, 0xfffffd

    move-object/from16 v13, v60

    iget-object v3, v13, LW1/b;->e:LD0/J;

    const-wide/16 v33, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const-wide/16 v42, 0x0

    const/16 v44, 0x0

    move-object/from16 v32, v3

    invoke-static/range {v32 .. v46}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v10, LW1/a;->h:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object/from16 v32, v53

    const/4 v12, 0x0

    move-object/from16 v63, v10

    move-object v10, v12

    const-wide/16 v16, 0x0

    move-object/from16 v33, v11

    const/16 v34, 0x14

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v64, v13

    const/high16 v35, 0x3f800000    # 1.0f

    move-object/from16 v13, v16

    move-object/from16 v65, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v15, 0x1

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    const/16 v3, 0x9

    int-to-float v3, v3

    move-object/from16 v14, v65

    invoke-static {v14, v3}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2, v3}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v29 .. v29}, Lp3/l;->M(I)J

    move-result-wide v39

    const/16 v3, 0x13

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v46

    const/16 v49, 0x0

    const v50, 0xfdfffd

    move-object/from16 v13, v64

    iget-object v3, v13, LW1/b;->k:LD0/J;

    const-wide/16 v37, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const-wide/16 v44, 0x0

    const/16 v48, 0x0

    move-object/from16 v36, v3

    invoke-static/range {v36 .. v50}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    invoke-static/range {v35 .. v35}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    move-object/from16 v11, v63

    iget-wide v4, v11, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v36, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v37, v13

    move-object/from16 v13, v16

    move-object/from16 v38, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v2

    move-object/from16 v2, v31

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    move/from16 v13, v30

    move-object/from16 v53, v32

    move-object/from16 v51, v33

    move/from16 v11, v34

    move-object/from16 v59, v36

    move-object/from16 v60, v37

    move-object/from16 v14, v38

    const/4 v15, 0x0

    goto/16 :goto_30

    :cond_5b
    invoke-static {}, Lr2/m;->x()V

    throw v28

    :cond_5c
    const/4 v3, 0x1

    move v4, v15

    invoke-virtual {v2, v4}, LJ/p;->q(Z)V

    iget-object v5, v0, LV1/p;->h:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_5d

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    iget-object v1, v1, LV1/Q0;->b:Ljava/lang/String;

    invoke-virtual {v1, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v6, "toLowerCase(...)"

    invoke-static {v6, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v1, v5, v4}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    :cond_5d
    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_33
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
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
