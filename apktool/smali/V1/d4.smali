.class public final LV1/d4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Z

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/Settings;LV1/S2;LW1/a;ZLW1/b;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/d4;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/d4;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/d4;->f:LV1/S2;

    iput-object p3, p0, LV1/d4;->g:Ljava/lang/Object;

    iput-boolean p4, p0, LV1/d4;->h:Z

    iput-object p5, p0, LV1/d4;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/ar/music/app/data/Settings;LW1/a;LV1/S2;ZLW1/b;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/d4;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/d4;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/d4;->g:Ljava/lang/Object;

    iput-object p3, p0, LV1/d4;->f:LV1/S2;

    iput-boolean p4, p0, LV1/d4;->h:Z

    iput-object p5, p0, LV1/d4;->i:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;LV1/S2;ZLcom/ar/music/app/data/Artist;Lcom/ar/music/app/data/Track;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LV1/d4;->d:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/d4;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/d4;->f:LV1/S2;

    iput-boolean p3, p0, LV1/d4;->h:Z

    iput-object p4, p0, LV1/d4;->g:Ljava/lang/Object;

    iput-object p5, p0, LV1/d4;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 54

    move-object/from16 v0, p0

    const/4 v1, 0x4

    const/16 v2, 0xa

    iget-boolean v5, v0, LV1/d4;->h:Z

    sget-object v6, Lq2/y;->a:Lq2/y;

    iget-object v7, v0, LV1/d4;->i:Ljava/lang/Object;

    iget-object v8, v0, LV1/d4;->g:Ljava/lang/Object;

    const/4 v9, 0x0

    sget-object v10, LJ/l;->a:LJ/W;

    iget-object v11, v0, LV1/d4;->f:LV1/S2;

    const/4 v12, 0x1

    iget-object v13, v0, LV1/d4;->e:Ljava/lang/Object;

    const/4 v14, 0x2

    iget v15, v0, LV1/d4;->d:I

    packed-switch v15, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    if-ne v2, v14, :cond_1

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_5

    :cond_1
    :goto_0
    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v19

    check-cast v13, Ljava/util/List;

    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    xor-int/lit8 v23, v2, 0x1

    const v2, 0x1314d969

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v2, v15

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v2, :cond_2

    if-ne v15, v10, :cond_3

    :cond_2
    new-instance v15, LV1/U;

    const/4 v2, 0x5

    invoke-direct {v15, v13, v11, v2}, LV1/U;-><init>(Ljava/util/List;LV1/S2;I)V

    invoke-virtual {v1, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    move-object/from16 v17, v15

    check-cast v17, LD2/a;

    invoke-virtual {v1, v9}, LJ/p;->q(Z)V

    const v27, 0x6030006

    const/16 v28, 0x254

    const-string v16, "Play"

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    move-object/from16 v26, v1

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    invoke-static {}, Lp3/d;->H()Li0/f;

    move-result-object v19

    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    xor-int/lit8 v23, v2, 0x1

    const v2, 0x1314f185

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1, v13}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v2, v15

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v2, :cond_4

    if-ne v15, v10, :cond_5

    :cond_4
    new-instance v15, LV1/U;

    const/4 v2, 0x6

    invoke-direct {v15, v11, v13, v2}, LV1/U;-><init>(LV1/S2;Ljava/util/List;I)V

    invoke-virtual {v1, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    move-object/from16 v17, v15

    check-cast v17, LD2/a;

    invoke-virtual {v1, v9}, LJ/p;->q(Z)V

    const v27, 0x6000006

    const/16 v28, 0x274

    const-string v16, "Shuffle"

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    move-object/from16 v26, v1

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    if-eqz v5, :cond_6

    const-string v2, "Following"

    :goto_1
    move-object/from16 v16, v2

    goto :goto_2

    :cond_6
    const-string v2, "Follow"

    goto :goto_1

    :goto_2
    const v2, 0x13150d2f

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    check-cast v8, Lcom/ar/music/app/data/Artist;

    invoke-virtual {v1, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v2, v13

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v2, :cond_7

    if-ne v13, v10, :cond_8

    :cond_7
    new-instance v13, LV1/W;

    invoke-direct {v13, v11, v8, v12}, LV1/W;-><init>(LV1/S2;Lcom/ar/music/app/data/Artist;I)V

    invoke-virtual {v1, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    move-object/from16 v17, v13

    check-cast v17, LD2/a;

    invoke-virtual {v1, v9}, LJ/p;->q(Z)V

    const/high16 v15, 0x40000000    # 2.0f

    const/high16 v9, 0x40800000    # 4.0f

    const v14, 0x3fe51eb8    # 1.79f

    const/high16 v3, 0x40c00000    # 6.0f

    const/high16 v2, 0x41000000    # 8.0f

    const/high16 v4, 0x41600000    # 14.0f

    if-eqz v5, :cond_a

    sget-object v5, LG2/a;->g:Li0/f;

    if-eqz v5, :cond_9

    goto/16 :goto_3

    :cond_9
    new-instance v5, Li0/e;

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-string v32, "Rounded.PersonRemove"

    const/high16 v33, 0x41c00000    # 24.0f

    const/high16 v34, 0x41c00000    # 24.0f

    const/high16 v35, 0x41c00000    # 24.0f

    const/high16 v36, 0x41c00000    # 24.0f

    const-wide/16 v37, 0x0

    const/16 v41, 0x60

    move-object/from16 v31, v5

    invoke-direct/range {v31 .. v41}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v18, Li0/G;->a:I

    new-instance v8, Lc0/S;

    sget-wide v12, Lc0/u;->b:J

    invoke-direct {v8, v12, v13}, Lc0/S;-><init>(J)V

    invoke-static {v4, v2}, LB/j;->d(FF)LE2/z;

    move-result-object v12

    const v25, -0x401ae148    # -1.79f

    const/high16 v26, -0x3f800000    # -4.0f

    const/16 v23, 0x0

    const v24, -0x3ff28f5c    # -2.21f

    const/high16 v27, -0x3f800000    # -4.0f

    const/high16 v28, -0x3f800000    # -4.0f

    move-object/from16 v22, v12

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const v13, 0x40b947ae    # 5.79f

    invoke-virtual {v12, v3, v13, v3, v2}, LE2/z;->n(FFFF)V

    invoke-virtual {v12, v14, v9, v9, v9}, LE2/z;->o(FFFF)V

    const v3, 0x41235c29    # 10.21f

    invoke-virtual {v12, v4, v3, v4, v2}, LE2/z;->n(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v2, 0x41900000    # 18.0f

    invoke-virtual {v12, v15, v2}, LE2/z;->m(FF)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {v12, v3}, LE2/z;->r(F)V

    const v25, 0x3ee66666    # 0.45f

    const/high16 v26, 0x3f800000    # 1.0f

    const v24, 0x3f0ccccd    # 0.55f

    const/high16 v27, 0x3f800000    # 1.0f

    const/high16 v28, 0x3f800000    # 1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v4}, LE2/z;->j(F)V

    const/high16 v25, 0x3f800000    # 1.0f

    const v26, -0x4119999a    # -0.45f

    const v23, 0x3f0ccccd    # 0.55f

    const/16 v24, 0x0

    const/high16 v28, -0x40800000    # -1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/high16 v3, -0x40800000    # -1.0f

    invoke-virtual {v12, v3}, LE2/z;->r(F)V

    const v25, -0x3f5570a4    # -5.33f

    const/high16 v26, -0x3f800000    # -4.0f

    const/16 v23, 0x0

    const v24, -0x3fd5c28f    # -2.66f

    const/high16 v27, -0x3f000000    # -8.0f

    const/high16 v28, -0x3f800000    # -4.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const v3, 0x417570a4    # 15.34f

    invoke-virtual {v12, v15, v3, v15, v2}, LE2/z;->n(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v3, 0x41200000    # 10.0f

    invoke-virtual {v12, v2, v3}, LE2/z;->m(FF)V

    invoke-virtual {v12, v9}, LE2/z;->j(F)V

    const/high16 v25, 0x3f800000    # 1.0f

    const v26, 0x3ee66666    # 0.45f

    const v23, 0x3f0ccccd    # 0.55f

    const/16 v24, 0x0

    const/high16 v27, 0x3f800000    # 1.0f

    const/high16 v28, 0x3f800000    # 1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/4 v2, 0x0

    invoke-virtual {v12, v2}, LE2/z;->r(F)V

    const v25, -0x4119999a    # -0.45f

    const/high16 v26, 0x3f800000    # 1.0f

    const/16 v23, 0x0

    const v24, 0x3f0ccccd    # 0.55f

    const/high16 v27, -0x40800000    # -1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/high16 v2, -0x3f800000    # -4.0f

    invoke-virtual {v12, v2}, LE2/z;->j(F)V

    const/high16 v25, -0x40800000    # -1.0f

    const v26, -0x4119999a    # -0.45f

    const v23, -0x40f33333    # -0.55f

    const/16 v24, 0x0

    const/high16 v28, -0x40800000    # -1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/4 v3, 0x0

    invoke-virtual {v12, v3}, LE2/z;->r(F)V

    const v25, 0x418b999a    # 17.45f

    const/high16 v26, 0x41200000    # 10.0f

    const/high16 v23, 0x41880000    # 17.0f

    const v24, 0x41273333    # 10.45f

    const/high16 v27, 0x41900000    # 18.0f

    const/high16 v28, 0x41200000    # 10.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    iget-object v2, v12, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v5, v2, v8}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v5}, Li0/e;->b()Li0/f;

    move-result-object v5

    sput-object v5, LG2/a;->g:Li0/f;

    :goto_3
    move-object/from16 v19, v5

    goto/16 :goto_4

    :cond_a
    sget-object v5, Lp3/l;->k:Li0/f;

    if-eqz v5, :cond_b

    goto :goto_3

    :cond_b
    new-instance v5, Li0/e;

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-string v32, "Rounded.PersonAdd"

    const/high16 v33, 0x41c00000    # 24.0f

    const/high16 v34, 0x41c00000    # 24.0f

    const/high16 v35, 0x41c00000    # 24.0f

    const/high16 v36, 0x41c00000    # 24.0f

    const-wide/16 v37, 0x0

    const/16 v41, 0x60

    move-object/from16 v31, v5

    invoke-direct/range {v31 .. v41}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v8, Li0/G;->a:I

    new-instance v8, Lc0/S;

    sget-wide v12, Lc0/u;->b:J

    invoke-direct {v8, v12, v13}, Lc0/S;-><init>(J)V

    const/high16 v12, 0x41700000    # 15.0f

    const/high16 v13, 0x41400000    # 12.0f

    invoke-static {v12, v13}, LB/j;->d(FF)LE2/z;

    move-result-object v13

    const/high16 v25, 0x40800000    # 4.0f

    const v26, -0x401ae148    # -1.79f

    const v23, 0x400d70a4    # 2.21f

    const/16 v24, 0x0

    const/high16 v27, 0x40800000    # 4.0f

    const/high16 v28, -0x3f800000    # -4.0f

    move-object/from16 v22, v13

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const v4, -0x401ae148    # -1.79f

    const/high16 v12, -0x3f800000    # -4.0f

    invoke-virtual {v13, v4, v12, v12, v12}, LE2/z;->o(FFFF)V

    invoke-virtual {v13, v12, v14, v12, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v13, v14, v9, v9, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    const/high16 v4, 0x41200000    # 10.0f

    invoke-virtual {v13, v3, v4}, LE2/z;->m(FF)V

    invoke-virtual {v13, v3, v2}, LE2/z;->k(FF)V

    const v25, -0x4119999a    # -0.45f

    const/high16 v26, -0x40800000    # -1.0f

    const/16 v23, 0x0

    const v24, -0x40f33333    # -0.55f

    const/high16 v27, -0x40800000    # -1.0f

    const/high16 v28, -0x40800000    # -1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const v2, 0x3ee66666    # 0.45f

    const/high16 v4, -0x40800000    # -1.0f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v13, v4, v2, v4, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v13, v15}, LE2/z;->r(F)V

    const/high16 v4, 0x41200000    # 10.0f

    invoke-virtual {v13, v15, v4}, LE2/z;->k(FF)V

    const/high16 v25, -0x40800000    # -1.0f

    const v26, 0x3ee66666    # 0.45f

    const v23, -0x40f33333    # -0.55f

    const/16 v24, 0x0

    const/high16 v28, 0x3f800000    # 1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-virtual {v13, v2, v4, v4, v4}, LE2/z;->o(FFFF)V

    invoke-virtual {v13, v15}, LE2/z;->j(F)V

    invoke-virtual {v13, v15}, LE2/z;->r(F)V

    const v25, 0x3ee66666    # 0.45f

    const/high16 v26, 0x3f800000    # 1.0f

    const/16 v23, 0x0

    const v24, 0x3f0ccccd    # 0.55f

    const/high16 v27, 0x3f800000    # 1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const v2, -0x4119999a    # -0.45f

    const/high16 v4, -0x40800000    # -1.0f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v13, v9, v2, v9, v4}, LE2/z;->o(FFFF)V

    const/high16 v4, -0x40000000    # -2.0f

    invoke-virtual {v13, v4}, LE2/z;->r(F)V

    invoke-virtual {v13, v15}, LE2/z;->j(F)V

    const/high16 v25, 0x3f800000    # 1.0f

    const v26, -0x4119999a    # -0.45f

    const v23, 0x3f0ccccd    # 0.55f

    const/16 v24, 0x0

    const/high16 v28, -0x40800000    # -1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/high16 v4, -0x40800000    # -1.0f

    invoke-virtual {v13, v2, v4, v4, v4}, LE2/z;->o(FFFF)V

    const/high16 v2, 0x41200000    # 10.0f

    invoke-virtual {v13, v3, v2}, LE2/z;->k(FF)V

    invoke-virtual {v13}, LE2/z;->f()V

    const/high16 v2, 0x41600000    # 14.0f

    const/high16 v3, 0x41700000    # 15.0f

    invoke-virtual {v13, v3, v2}, LE2/z;->m(FF)V

    const/high16 v25, -0x3f000000    # -8.0f

    const v26, 0x3fab851f    # 1.34f

    const v23, -0x3fd51eb8    # -2.67f

    const/high16 v27, -0x3f000000    # -8.0f

    const/high16 v28, 0x40800000    # 4.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-virtual {v13, v2}, LE2/z;->r(F)V

    const v25, 0x3ee66666    # 0.45f

    const/high16 v26, 0x3f800000    # 1.0f

    const/16 v23, 0x0

    const v24, 0x3f0ccccd    # 0.55f

    const/high16 v27, 0x3f800000    # 1.0f

    const/high16 v28, 0x3f800000    # 1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/high16 v2, 0x41600000    # 14.0f

    invoke-virtual {v13, v2}, LE2/z;->j(F)V

    const/high16 v25, 0x3f800000    # 1.0f

    const v26, -0x4119999a    # -0.45f

    const v23, 0x3f0ccccd    # 0.55f

    const/16 v24, 0x0

    const/high16 v28, -0x40800000    # -1.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    const/high16 v2, -0x40800000    # -1.0f

    invoke-virtual {v13, v2}, LE2/z;->r(F)V

    const v25, -0x3f5570a4    # -5.33f

    const/high16 v26, -0x3f800000    # -4.0f

    const/16 v23, 0x0

    const v24, -0x3fd5c28f    # -2.66f

    const/high16 v27, -0x3f000000    # -8.0f

    const/high16 v28, -0x3f800000    # -4.0f

    invoke-virtual/range {v22 .. v28}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v13}, LE2/z;->f()V

    iget-object v2, v13, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v5, v2, v8}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v5}, Li0/e;->b()Li0/f;

    move-result-object v5

    sput-object v5, Lp3/l;->k:Li0/f;

    goto/16 :goto_3

    :goto_4
    const/high16 v27, 0x6000000

    const/16 v28, 0x2b4

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    iget-boolean v2, v0, LV1/d4;->h:Z

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    move/from16 v22, v2

    move-object/from16 v26, v1

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    check-cast v7, Lcom/ar/music/app/data/Track;

    if-eqz v7, :cond_e

    const v2, 0x131531e8

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_c

    if-ne v3, v10, :cond_d

    :cond_c
    new-instance v3, LV1/P;

    const/4 v2, 0x2

    invoke-direct {v3, v11, v7, v2}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object/from16 v17, v3

    check-cast v17, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const v27, 0x6000006

    const/16 v28, 0x2fc

    const-string v16, "Mood radio"

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    move-object/from16 v26, v1

    invoke-static/range {v16 .. v28}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :cond_e
    :goto_5
    return-object v6

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v3, p2

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    and-int/lit8 v3, v3, 0x3

    const/4 v4, 0x2

    if-ne v3, v4, :cond_10

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_f

    goto :goto_6

    :cond_f
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_9

    :cond_10
    :goto_6
    new-instance v3, LV1/b4;

    move-object v4, v13

    check-cast v4, Lcom/ar/music/app/data/Settings;

    const/16 v5, 0x9

    invoke-direct {v3, v4, v11, v5}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v5, 0x5c13ccbc

    invoke-static {v5, v3, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v3

    const-string v5, "Visualizer"

    const-string v9, "Live waveform bars in the full player, captured from the active audio session when microphone permission is granted."

    const/16 v12, 0x1b6

    invoke-static {v5, v9, v3, v1, v12}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    new-instance v3, LV1/b4;

    invoke-direct {v3, v4, v11, v2}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v2, -0x437d411b

    invoke-static {v2, v3, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const-string v3, "Gapless playback"

    const-string v5, "Keep the queue running without gaps between tracks."

    invoke-static {v3, v5, v2, v1, v12}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getCrossfade()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x41400000    # 12.0f

    div-float v31, v2, v3

    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getCrossfade()I

    move-result v2

    if-nez v2, :cond_11

    const-string v2, "Off"

    :goto_7
    move-object/from16 v32, v2

    goto :goto_8

    :cond_11
    invoke-virtual {v4}, Lcom/ar/music/app/data/Settings;->getCrossfade()I

    move-result v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " s"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_7

    :goto_8
    const v2, 0x4ef3f33d

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual {v1, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_12

    if-ne v3, v10, :cond_13

    :cond_12
    new-instance v3, LV1/A;

    const/16 v2, 0x13

    invoke-direct {v3, v11, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    move-object/from16 v34, v3

    check-cast v34, LD2/c;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const-string v30, "Blend the tail of one track into the next (applied by the transport when the queue advances)."

    const/16 v33, 0x0

    const-string v29, "Crossfade"

    const/16 v36, 0x36

    const/16 v37, 0x10

    move-object/from16 v35, v1

    invoke-static/range {v29 .. v37}, LV1/g4;->h(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;LK2/a;LD2/c;LJ/p;II)V

    new-instance v2, LV1/b4;

    const/16 v3, 0xb

    invoke-direct {v2, v4, v11, v3}, LV1/b4;-><init>(Lcom/ar/music/app/data/Settings;LV1/S2;I)V

    const v3, 0x6111284

    invoke-static {v3, v2, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const-string v3, "Playback speed"

    const-string v4, "Applies immediately to supported audio streams."

    invoke-static {v3, v4, v2, v1, v12}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    new-instance v2, LV1/d4;

    move-object/from16 v16, v8

    check-cast v16, LW1/a;

    iget-boolean v3, v0, LV1/d4;->h:Z

    move-object/from16 v19, v7

    check-cast v19, LW1/b;

    move-object v15, v13

    check-cast v15, Lcom/ar/music/app/data/Settings;

    iget-object v4, v0, LV1/d4;->f:LV1/S2;

    move-object v14, v2

    move-object/from16 v17, v4

    move/from16 v18, v3

    invoke-direct/range {v14 .. v19}, LV1/d4;-><init>(Lcom/ar/music/app/data/Settings;LW1/a;LV1/S2;ZLW1/b;)V

    const v3, 0x4f9f6623

    invoke-static {v3, v2, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const-string v3, "Volume"

    const-string v4, "Master output level of the audio engine."

    invoke-static {v3, v4, v2, v1, v12}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    :goto_9
    return-object v6

    :pswitch_1
    const/4 v3, 0x0

    move-object/from16 v4, p1

    check-cast v4, LJ/p;

    move-object/from16 v9, p2

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    and-int/lit8 v9, v9, 0x3

    const/4 v14, 0x2

    if-ne v9, v14, :cond_15

    invoke-virtual {v4}, LJ/p;->C()Z

    move-result v9

    if-nez v9, :cond_14

    goto :goto_a

    :cond_14
    invoke-virtual {v4}, LJ/p;->Q()V

    goto/16 :goto_14

    :cond_15
    :goto_a
    sget-object v9, LV/b;->n:LV/h;

    int-to-float v14, v1

    invoke-static {v14}, Lt/i;->h(F)Lt/f;

    move-result-object v14

    sget-object v15, LV/n;->a:LV/n;

    const/16 v3, 0x36

    invoke-static {v14, v9, v4, v3}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v9, v4, LJ/p;->P:I

    invoke-virtual {v4}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v4, v15}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v12

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lu0/j;->b:Lu0/i;

    invoke-virtual {v4}, LJ/p;->Z()V

    iget-boolean v1, v4, LJ/p;->O:Z

    if-eqz v1, :cond_16

    invoke-virtual {v4, v2}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_16
    invoke-virtual {v4}, LJ/p;->i0()V

    :goto_b
    sget-object v1, Lu0/j;->f:Lu0/h;

    invoke-static {v1, v4, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v4, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->g:Lu0/h;

    iget-boolean v2, v4, LJ/p;->O:Z

    if-nez v2, :cond_17

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_18

    :cond_17
    invoke-static {v9, v4, v9, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_18
    sget-object v1, Lu0/j;->d:Lu0/h;

    invoke-static {v1, v4, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object v1, v13

    check-cast v1, Lcom/ar/music/app/data/Settings;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v2

    if-eqz v2, :cond_19

    invoke-static {}, Lp3/l;->P()Li0/f;

    move-result-object v2

    :goto_c
    move-object v13, v2

    goto :goto_d

    :cond_19
    invoke-static {}, LE1/b;->T()Li0/f;

    move-result-object v2

    goto :goto_c

    :goto_d
    const/16 v2, 0x22

    int-to-float v2, v2

    const/16 v3, 0x11

    int-to-float v3, v3

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v9

    check-cast v8, LW1/a;

    move-object/from16 p1, v15

    if-eqz v9, :cond_1a

    iget-wide v14, v8, LW1/a;->h:J

    goto :goto_e

    :cond_1a
    iget-wide v14, v8, LW1/a;->c:J

    :goto_e
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v9

    if-eqz v9, :cond_1b

    const-string v9, "Unmute"

    goto :goto_f

    :cond_1b
    const-string v9, "Mute"

    :goto_f
    const v12, 0x1f48af65

    invoke-virtual {v4, v12}, LJ/p;->V(I)V

    invoke-virtual {v4, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v12, :cond_1c

    if-ne v0, v10, :cond_1d

    :cond_1c
    new-instance v0, LV1/a4;

    const/4 v12, 0x4

    invoke-direct {v0, v11, v12}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v4, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    check-cast v0, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v4, v12}, LJ/p;->q(Z)V

    new-instance v12, Lc0/u;

    invoke-direct {v12, v14, v15}, Lc0/u;-><init>(J)V

    const/high16 v24, 0x30d80000

    const/16 v25, 0x34

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v22, 0x0

    move-object v14, v0

    move-object/from16 v0, p1

    move-object/from16 v16, v9

    move/from16 v19, v2

    move/from16 v20, v3

    move-object/from16 v21, v12

    move-object/from16 v23, v4

    invoke-static/range {v13 .. v25}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v2

    if-eqz v2, :cond_1e

    const/4 v13, 0x0

    goto :goto_10

    :cond_1e
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getVolume()F

    move-result v2

    move v13, v2

    :goto_10
    const v2, 0x1f48f866

    invoke-virtual {v4, v2}, LJ/p;->V(I)V

    invoke-virtual {v4, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1f

    if-ne v3, v10, :cond_20

    :cond_1f
    new-instance v3, LV1/A;

    const/16 v2, 0x17

    invoke-direct {v3, v11, v2}, LV1/A;-><init>(LV1/S2;I)V

    invoke-virtual {v4, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_20
    move-object v14, v3

    check-cast v14, LD2/c;

    const/4 v2, 0x0

    invoke-virtual {v4, v2}, LJ/p;->q(Z)V

    if-eqz v5, :cond_21

    const/16 v2, 0x78

    :goto_11
    int-to-float v2, v2

    goto :goto_12

    :cond_21
    const/16 v2, 0xaa

    goto :goto_11

    :goto_12
    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v15

    const/16 v20, 0x0

    const/16 v21, 0x38

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v19, v4

    invoke-static/range {v13 .. v21}, LV1/C0;->m(FLD2/c;LV/q;LK2/a;ZFLJ/p;II)V

    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v2

    if-eqz v2, :cond_22

    const/4 v1, 0x0

    goto :goto_13

    :cond_22
    invoke-virtual {v1}, Lcom/ar/music/app/data/Settings;->getVolume()F

    move-result v1

    :goto_13
    const/16 v2, 0x64

    int-to-float v2, v2

    mul-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "%"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    check-cast v7, LW1/b;

    iget-object v1, v7, LW1/b;->e:LD0/J;

    const/16 v2, 0xa

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v42

    const-wide v2, 0x3fd999999999999aL    # 0.4

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v47

    const/16 v52, 0x0

    const v53, 0xffff7d

    const-wide/16 v40, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const-wide/16 v49, 0x0

    const/16 v51, 0x0

    move-object/from16 v39, v1

    invoke-static/range {v39 .. v53}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v33

    const/16 v1, 0x24

    int-to-float v1, v1

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v14

    const/16 v36, 0x0

    const v37, 0xfff8

    iget-wide v0, v8, LW1/a;->c:J

    move-wide v15, v0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v35, 0x30

    move-object/from16 v34, v4

    invoke-static/range {v13 .. v37}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v0, 0x1

    invoke-virtual {v4, v0}, LJ/p;->q(Z)V

    :goto_14
    return-object v6

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
