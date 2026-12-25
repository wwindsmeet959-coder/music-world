.class public abstract LV1/V3;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;

.field public static final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    const-string v6, "Diljit Dosanjh"

    const-string v7, "A. R. Rahman"

    const-string v0, "Arijit Singh"

    const-string v1, "Coldplay"

    const-string v2, "Taylor Swift"

    const-string v3, "Prateek Kuhad"

    const-string v4, "Shreya Ghoshal"

    const-string v5, "Ed Sheeran"

    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LV1/V3;->a:Ljava/util/List;

    new-instance v0, Lq2/i;

    const-string v1, "all"

    const-string v2, "All"

    invoke-direct {v0, v1, v2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/i;

    const-string v2, "songs"

    const-string v3, "Songs"

    invoke-direct {v1, v2, v3}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lq2/i;

    const-string v3, "albums"

    const-string v4, "Albums"

    invoke-direct {v2, v3, v4}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/i;

    const-string v4, "artists"

    const-string v5, "Artists"

    invoke-direct {v3, v4, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lq2/i;

    const-string v5, "playlists"

    const-string v6, "Playlists"

    invoke-direct {v4, v5, v6}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1, v2, v3, v4}, [Lq2/i;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LV1/V3;->b:Ljava/util/List;

    return-void
.end method

.method public static final a(Lcom/ar/music/app/data/MoodDef;LV/q;LD2/a;LJ/p;I)V
    .locals 32

    move-object/from16 v2, p1

    move-object/from16 v0, p3

    move/from16 v1, p4

    const v3, 0x2d842cc0

    invoke-virtual {v0, v3}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v3, v1, 0x6

    move-object/from16 v5, p0

    if-nez v3, :cond_1

    invoke-virtual {v0, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v1

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    and-int/lit8 v4, v1, 0x30

    const/16 v6, 0x10

    if-nez v4, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    move v4, v6

    :goto_2
    or-int/2addr v3, v4

    :cond_3
    and-int/lit16 v4, v1, 0x180

    move-object/from16 v15, p2

    if-nez v4, :cond_5

    invoke-virtual {v0, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v3, v4

    :cond_5
    and-int/lit16 v3, v3, 0x93

    const/16 v4, 0x92

    if-ne v3, v4, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_9

    :cond_7
    :goto_4
    sget-object v3, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/b;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/MoodDef;->getId()Ljava/lang/String;

    move-result-object v4

    const v7, -0x6fd7cbbc

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    invoke-virtual {v0, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_8

    sget-object v4, LJ/l;->a:LJ/W;

    if-ne v7, v4, :cond_12

    :cond_8
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/MoodDef;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v7

    sparse-switch v7, :sswitch_data_0

    goto/16 :goto_6

    :sswitch_0
    const-string v7, "intense"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_9

    goto/16 :goto_6

    :cond_9
    const-wide v7, 0xffa23b3bL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xff3a1414L

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    :goto_5
    move-object v7, v4

    goto/16 :goto_7

    :sswitch_1
    const-string v7, "workout"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a

    goto/16 :goto_6

    :cond_a
    const-wide v7, 0xff54606eL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xff1e242bL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto :goto_5

    :sswitch_2
    const-string v7, "party"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_b

    goto/16 :goto_6

    :cond_b
    const-wide v7, 0xfff08a3cL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xffb33a2bL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto :goto_5

    :sswitch_3
    const-string v7, "happy"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_c

    goto/16 :goto_6

    :cond_c
    const-wide v7, 0xfff2c14eL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xffe0803aL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto/16 :goto_5

    :sswitch_4
    const-string v7, "focus"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_d

    goto/16 :goto_6

    :cond_d
    const-wide v7, 0xff6b7fa3L

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xff2f3e5cL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto/16 :goto_5

    :sswitch_5
    const-string v7, "chill"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_e

    goto/16 :goto_6

    :cond_e
    const-wide v7, 0xff5a9e9aL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xff23555cL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto/16 :goto_5

    :sswitch_6
    const-string v7, "sad"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_f

    goto :goto_6

    :cond_f
    const-wide v7, 0xff3d5a80L

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xff243b53L

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto/16 :goto_5

    :sswitch_7
    const-string v7, "romantic"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_10

    goto :goto_6

    :cond_10
    const-wide v7, 0xffd98a8aL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xff8c3b4aL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto/16 :goto_5

    :sswitch_8
    const-string v7, "devotional"

    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_11

    :goto_6
    const-wide v7, 0xff9a8fa8L

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xff4b3e5eL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto/16 :goto_5

    :cond_11
    const-wide v7, 0xffe0a94fL

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v4, Lc0/u;

    invoke-direct {v4, v7, v8}, Lc0/u;-><init>(J)V

    const-wide v7, 0xff8a4a22L

    invoke-static {v7, v8}, Lc0/p;->d(J)J

    move-result-wide v7

    new-instance v9, Lc0/u;

    invoke-direct {v9, v7, v8}, Lc0/u;-><init>(J)V

    filled-new-array {v4, v9}, [Lc0/u;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    goto/16 :goto_5

    :goto_7
    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    move-object/from16 v17, v7

    check-cast v17, Ljava/util/List;

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    const/16 v4, 0x70

    int-to-float v4, v4

    invoke-static {v2, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    const/16 v7, 0x18

    int-to-float v7, v7

    invoke-static {v7}, Lx/e;->a(F)Lx/d;

    move-result-object v7

    invoke-static {v4, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v4

    new-instance v7, Lc0/C;

    const-wide/16 v19, 0x0

    const/16 v23, 0x0

    const/16 v18, 0x0

    const-wide v21, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 v16, v7

    invoke-direct/range {v16 .. v23}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static {v4, v7}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v7

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v8, 0x0

    const/4 v12, 0x7

    move-object/from16 v11, p2

    invoke-static/range {v7 .. v12}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v4

    int-to-float v6, v6

    invoke-static {v4, v6}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v4

    sget-object v6, Lt/i;->d:Lt/c;

    sget-object v7, LV/b;->p:LV/g;

    const/4 v8, 0x6

    invoke-static {v6, v7, v0, v8}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v7, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v10, v0, LJ/p;->O:Z

    if-eqz v10, :cond_13

    invoke-virtual {v0, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_8

    :cond_13
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_8
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v0, LJ/p;->O:Z

    if-nez v8, :cond_14

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_15

    :cond_14
    invoke-static {v7, v0, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/MoodDef;->getLabel()Ljava/lang/String;

    move-result-object v6

    iget-object v4, v3, LW1/b;->i:LD0/J;

    const/16 v7, 0x13

    invoke-static {v7}, Lp3/l;->M(I)J

    move-result-wide v19

    sget-object v21, LI0/y;->k:LI0/y;

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xfffff9

    move-object/from16 v16, v4

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    sget-wide v12, Lc0/u;->d:J

    const/16 v22, 0x0

    const/16 v25, 0x180

    const/4 v4, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v28, v12

    move-wide/from16 v12, v16

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object/from16 v15, v16

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v26, 0x0

    const v27, 0xfffa

    move-object/from16 v31, v3

    move-object v3, v6

    move-wide/from16 v5, v28

    move-object/from16 v24, p3

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    sget-object v3, LV/n;->a:LV/n;

    const/4 v4, 0x3

    int-to-float v4, v4

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v0, v3}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/MoodDef;->getBlurb()Ljava/lang/String;

    move-result-object v3

    const-wide/high16 v4, 0x4027000000000000L    # 11.5

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v9

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v4, v31

    iget-object v6, v4, LW1/b;->k:LD0/J;

    const-wide/16 v7, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const-wide/16 v16, 0x0

    const v20, 0xfffffd

    invoke-static/range {v6 .. v20}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const v4, 0x3f51eb85    # 0.82f

    move-wide/from16 v5, v28

    invoke-static {v4, v5, v6}, Lc0/u;->c(FJ)J

    move-result-wide v5

    const/16 v22, 0x0

    const/16 v25, 0x180

    const/4 v4, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x2

    const/16 v19, 0x0

    const/16 v20, 0x2

    const/16 v21, 0x0

    const/16 v26, 0xc30

    const v27, 0xd7fa

    move-object/from16 v24, p3

    invoke-static/range {v3 .. v27}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v3, 0x1

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    :goto_9
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_16

    new-instance v7, LV1/R3;

    const/4 v5, 0x0

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/R3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_16
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x76c3ba47 -> :sswitch_8
        -0xe5b6e8f -> :sswitch_7
        0x1bbd6 -> :sswitch_6
        0x5a3f524 -> :sswitch_5
        0x5d154d8 -> :sswitch_4
        0x5e756e0 -> :sswitch_3
        0x6581ae6 -> :sswitch_2
        0x5ae8429d -> :sswitch_1
        0x74b59d2a -> :sswitch_0
    .end sparse-switch
.end method

.method public static final b(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V
    .locals 98

    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v5, p3

    move/from16 v4, p4

    const/16 v15, 0x30

    const/16 v14, 0x8

    const-string v9, "state"

    invoke-static {v9, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v9, "vm"

    invoke-static {v9, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v9, 0x7e87e67

    invoke-virtual {v5, v9}, LJ/p;->X(I)LJ/p;

    const/4 v13, 0x6

    and-int/lit8 v9, v4, 0x6

    const/4 v11, 0x2

    if-nez v9, :cond_2

    and-int/lit8 v9, v4, 0x8

    if-nez v9, :cond_0

    invoke-virtual {v5, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v9

    goto :goto_0

    :cond_0
    invoke-virtual {v5, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    :goto_0
    if-eqz v9, :cond_1

    const/4 v9, 0x4

    goto :goto_1

    :cond_1
    move v9, v11

    :goto_1
    or-int/2addr v9, v4

    goto :goto_2

    :cond_2
    move v9, v4

    :goto_2
    and-int/lit8 v10, v4, 0x30

    if-nez v10, :cond_5

    and-int/lit8 v10, v4, 0x40

    if-nez v10, :cond_3

    invoke-virtual {v5, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    goto :goto_3

    :cond_3
    invoke-virtual {v5, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    :goto_3
    if-eqz v10, :cond_4

    const/16 v10, 0x20

    goto :goto_4

    :cond_4
    const/16 v10, 0x10

    :goto_4
    or-int/2addr v9, v10

    :cond_5
    and-int/lit16 v10, v4, 0x180

    if-nez v10, :cond_7

    invoke-virtual {v5, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_6

    const/16 v10, 0x100

    goto :goto_5

    :cond_6
    const/16 v10, 0x80

    :goto_5
    or-int/2addr v9, v10

    :cond_7
    move v10, v9

    and-int/lit16 v9, v10, 0x93

    const/16 v3, 0x92

    if-ne v9, v3, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-object v1, v5

    move-object v2, v6

    goto/16 :goto_54

    :cond_9
    :goto_6
    invoke-static {}, LW1/c;->c()LJ/Y0;

    move-result-object v3

    invoke-virtual {v5, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/a;

    invoke-static {}, LW1/c;->d()LJ/Y0;

    move-result-object v9

    invoke-virtual {v5, v9}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LW1/b;

    invoke-static {}, Lv0/f0;->c()LJ/Y0;

    move-result-object v12

    invoke-virtual {v5, v12}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, La0/h;

    const v13, -0x2829ed09

    invoke-virtual {v5, v13}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v19, v12

    sget-object v12, LJ/l;->a:LJ/W;

    iget-object v0, v6, LV1/j4;->S:LV1/W3;

    if-ne v13, v12, :cond_a

    invoke-virtual {v0}, LV1/W3;->b()Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, LJ/d;->O(Ljava/lang/Object;)LJ/j0;

    move-result-object v13

    invoke-virtual {v5, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v13, LJ/c0;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const v14, -0x2829e4d6

    invoke-virtual {v5, v14}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    const-string v2, "all"

    if-ne v14, v12, :cond_b

    invoke-static {v2}, LJ/d;->O(Ljava/lang/Object;)LJ/j0;

    move-result-object v14

    invoke-virtual {v5, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v14, LJ/c0;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-interface {v13}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Ljava/lang/String;

    invoke-static/range {v21 .. v21}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v15

    if-lt v15, v11, :cond_c

    invoke-virtual {v0}, LV1/W3;->b()Ljava/lang/String;

    move-result-object v15

    invoke-static {v15}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v15

    invoke-static {v15, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_c

    invoke-virtual {v0}, LV1/W3;->c()Ljava/lang/String;

    move-result-object v15

    const-string v11, "idle"

    invoke-static {v15, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_c

    const/16 v37, 0x1

    goto :goto_7

    :cond_c
    const/16 v37, 0x0

    :goto_7
    invoke-interface {v13}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    const v15, -0x2829c808

    invoke-virtual {v5, v15}, LJ/p;->V(I)V

    invoke-virtual {v5, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v15

    and-int/lit8 v4, v10, 0x70

    move-object/from16 v23, v9

    const/16 v9, 0x20

    if-eq v4, v9, :cond_e

    and-int/lit8 v9, v10, 0x40

    if-eqz v9, :cond_d

    invoke-virtual {v5, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_d

    goto :goto_8

    :cond_d
    const/4 v9, 0x0

    goto :goto_9

    :cond_e
    :goto_8
    const/4 v9, 0x1

    :goto_9
    or-int/2addr v9, v15

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    move/from16 v38, v4

    const/4 v4, 0x0

    if-nez v9, :cond_f

    if-ne v15, v12, :cond_10

    :cond_f
    new-instance v15, LV1/S3;

    invoke-direct {v15, v1, v7, v13, v4}, LV1/S3;-><init>(Ljava/lang/String;LV1/S2;LJ/c0;Lu2/d;)V

    invoke-virtual {v5, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    check-cast v15, LD2/e;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-static {v15, v5, v11}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/W3;->c:Ljava/util/List;

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v9

    const v11, -0x28299b5d

    invoke-virtual {v5, v11}, LJ/p;->V(I)V

    invoke-virtual {v5, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v5, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v9

    or-int/2addr v1, v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v1, :cond_11

    if-ne v9, v12, :cond_14

    :cond_11
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, v0, LV1/W3;->c:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_12
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_13

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, LV1/j4;->f()Ljava/util/Map;

    move-result-object v15

    invoke-interface {v15, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/ar/music/app/data/Track;

    if-eqz v11, :cond_12

    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_13
    invoke-virtual {v5, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object v1, v9

    check-cast v1, Ljava/util/List;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const v9, -0x28298d63

    invoke-virtual {v5, v9}, LJ/p;->V(I)V

    invoke-virtual {v5, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v9, :cond_15

    if-ne v11, v12, :cond_16

    :cond_15
    invoke-static {v1}, Lcom/ar/music/app/data/ModelsKt;->albumsFromTracks(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v11

    invoke-virtual {v5, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object v15, v11

    check-cast v15, Ljava/util/List;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const v9, -0x282983e2

    invoke-virtual {v5, v9}, LJ/p;->V(I)V

    invoke-virtual {v5, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v9, :cond_17

    if-ne v11, v12, :cond_18

    :cond_17
    invoke-static {v1}, Lcom/ar/music/app/data/ModelsKt;->artistsFromTracks(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v11

    invoke-virtual {v5, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_18
    check-cast v11, Ljava/util/List;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual {v0}, LV1/W3;->b()Ljava/lang/String;

    move-result-object v9

    const v4, -0x2829792c

    invoke-virtual {v5, v4}, LJ/p;->V(I)V

    invoke-virtual {v5, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    iget-object v9, v6, LV1/j4;->f:Ljava/util/List;

    invoke-virtual {v5, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v24

    or-int v4, v4, v24

    move/from16 v24, v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v4, :cond_1a

    if-ne v10, v12, :cond_19

    goto :goto_b

    :cond_19
    move-object/from16 v39, v0

    move-object/from16 v27, v12

    goto/16 :goto_12

    :cond_1a
    :goto_b
    invoke-virtual {v0}, LV1/W3;->b()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_1b

    const/4 v10, 0x1

    goto :goto_c

    :cond_1b
    const/4 v10, 0x0

    :goto_c
    if-eqz v10, :cond_1c

    sget-object v4, Lr2/t;->d:Lr2/t;

    move-object/from16 v39, v0

    move-object v10, v4

    :goto_d
    move-object/from16 v27, v12

    goto :goto_11

    :cond_1c
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_e
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v25

    if-eqz v25, :cond_20

    move-object/from16 v39, v0

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v25, v0

    check-cast v25, Lcom/ar/music/app/data/UserPlaylist;

    move-object/from16 v26, v9

    invoke-virtual/range {v25 .. v25}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v9

    move-object/from16 v27, v12

    const/4 v12, 0x1

    invoke-static {v9, v4, v12}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-nez v9, :cond_1e

    invoke-virtual/range {v25 .. v25}, Lcom/ar/music/app/data/UserPlaylist;->getDescription()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v4, v12}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v9

    if-eqz v9, :cond_1d

    goto :goto_f

    :cond_1d
    const/4 v9, 0x0

    goto :goto_10

    :cond_1e
    :goto_f
    const/4 v9, 0x1

    :goto_10
    if-eqz v9, :cond_1f

    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1f
    move-object/from16 v9, v26

    move-object/from16 v12, v27

    move-object/from16 v0, v39

    goto :goto_e

    :cond_20
    move-object/from16 v39, v0

    goto :goto_d

    :goto_11
    invoke-virtual {v5, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_12
    move-object v4, v10

    check-cast v4, Ljava/util/List;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {v15}, Ljava/util/List;->size()I

    move-result v9

    add-int/2addr v9, v0

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v0

    add-int/2addr v0, v9

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v9

    add-int/2addr v9, v0

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v2, v0}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v0

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const-string v12, "songs"

    invoke-static {v12, v9}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v9

    invoke-interface {v15}, Ljava/util/List;->size()I

    move-result v10

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    move-object/from16 v25, v15

    const-string v15, "albums"

    invoke-static {v15, v10}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v10

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v26

    move-object/from16 v40, v1

    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v26, v15

    const-string v15, "artists"

    invoke-static {v15, v1}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v1

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v28

    move-object/from16 v41, v2

    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    move-object/from16 v28, v15

    const-string v15, "playlists"

    invoke-static {v15, v2}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v2

    filled-new-array {v0, v9, v10, v1, v2}, [Lq2/i;

    move-result-object v0

    invoke-static {v0}, Lr2/x;->o([Lq2/i;)Ljava/util/Map;

    move-result-object v2

    sget-object v1, LV/n;->a:LV/n;

    invoke-static {v1}, Landroidx/compose/foundation/layout/a;->g(LV/q;)LV/q;

    move-result-object v0

    invoke-static/range {p3 .. p3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v9

    invoke-static {v0, v9}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v0

    invoke-static {v0, v8}, Landroidx/compose/foundation/layout/a;->m(LV/q;Lt/Z;)LV/q;

    move-result-object v0

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v9

    if-eqz v9, :cond_21

    const/16 v9, 0x10

    int-to-float v10, v9

    move v9, v10

    goto :goto_13

    :cond_21
    const/16 v10, 0x20

    int-to-float v9, v10

    :goto_13
    const/16 v10, 0x16

    int-to-float v10, v10

    invoke-static {v0, v9, v10}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v9, Lt/i;->c:Lt/c;

    move-object/from16 v29, v15

    sget-object v15, LV/b;->p:LV/g;

    move-object/from16 v42, v2

    move-object/from16 v43, v4

    const/4 v2, 0x0

    invoke-static {v9, v15, v5, v2}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v2

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v8

    invoke-static {v5, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v30, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v30 .. v30}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v30, v9

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v31

    if-eqz v31, :cond_22

    invoke-virtual {v5, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_14

    :cond_22
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_14
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v9

    invoke-static {v9, v5, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v4

    invoke-static {v4, v5, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v8

    if-nez v8, :cond_23

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_24

    :cond_23
    invoke-static {v2, v5, v2, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_24
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v2

    invoke-static {v2, v5, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v0, 0x0

    const/4 v2, 0x0

    const-string v9, "Search AR Stream"

    const-string v4, "Find your next"

    const-string v8, "favourite."

    const/16 v31, 0x1b6

    const/16 v32, 0x18

    move-object/from16 v44, v23

    move-object/from16 v45, v30

    move/from16 v47, v10

    move/from16 v46, v24

    const/16 v21, 0x20

    move-object v10, v4

    move-object/from16 v48, v11

    const/4 v4, 0x2

    move-object v11, v8

    move-object/from16 v50, v12

    move-object/from16 v8, v19

    move-object/from16 v4, v27

    move-object v12, v0

    move-object/from16 v51, v13

    const/4 v0, 0x6

    move-object v13, v2

    move-object v2, v14

    move-object/from16 v14, p3

    move-object/from16 v56, v15

    move-object/from16 v54, v25

    move-object/from16 v55, v26

    move-object/from16 v52, v28

    move-object/from16 v53, v29

    const/16 v0, 0x30

    move/from16 v15, v31

    move/from16 v16, v32

    invoke-static/range {v9 .. v16}, LV1/C0;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;LD2/e;LJ/p;II)V

    const/16 v9, 0x12

    int-to-float v15, v9

    invoke-static {v1, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v5, v9}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v47 .. v47}, Lx/e;->a(F)Lx/d;

    move-result-object v9

    invoke-static {v1}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v10

    invoke-static {v10, v9}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v10

    invoke-virtual {v3}, LW1/a;->f()Z

    move-result v11

    if-eqz v11, :cond_25

    sget v11, Lc0/u;->i:I

    invoke-static {}, Lc0/p;->w()J

    move-result-wide v11

    const v13, 0x3da3d70a    # 0.08f

    :goto_15
    invoke-static {v13, v11, v12}, Lc0/u;->c(FJ)J

    move-result-wide v11

    goto :goto_16

    :cond_25
    sget v11, Lc0/u;->i:I

    invoke-static {}, Lc0/p;->w()J

    move-result-wide v11

    const v13, 0x3f47ae14    # 0.78f

    goto :goto_15

    :goto_16
    invoke-static {v11, v12, v10}, Landroidx/compose/foundation/a;->c(JLV/q;)LV/q;

    move-result-object v10

    const/4 v14, 0x1

    int-to-float v11, v14

    if-eqz v37, :cond_26

    invoke-virtual {v3}, LW1/a;->a()J

    move-result-wide v12

    const/high16 v14, 0x3f000000    # 0.5f

    invoke-static {v14, v12, v13}, Lc0/u;->c(FJ)J

    move-result-wide v12

    goto :goto_17

    :cond_26
    iget-wide v12, v3, LW1/a;->g:J

    :goto_17
    invoke-static {v10, v11, v12, v13, v9}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v9

    const/16 v10, 0xf

    int-to-float v10, v10

    invoke-static {v9, v15, v10}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v9

    sget-object v14, LV/b;->n:LV/h;

    sget-object v10, Lt/i;->a:Lt/g0;

    invoke-static {v10, v14, v5, v0}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v0

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v11

    invoke-static {v5, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v13

    if-eqz v13, :cond_27

    invoke-virtual {v5, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_18

    :cond_27
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_18
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v12

    invoke-static {v12, v5, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v0

    invoke-static {v0, v5, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v11

    if-nez v11, :cond_28

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_29

    :cond_28
    invoke-static {v10, v5, v10, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_29
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v0

    invoke-static {v0, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Landroid/support/v4/media/session/b;->Q()Li0/f;

    move-result-object v9

    invoke-virtual {v3}, LW1/a;->a()J

    move-result-wide v12

    const/16 v0, 0x15

    int-to-float v0, v0

    invoke-static {v1, v0}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v11

    const/16 v0, 0x1b0

    const/4 v10, 0x0

    move-object/from16 v57, v14

    const/16 v36, 0x1

    move-object/from16 v14, p3

    move v6, v15

    move v15, v0

    invoke-static/range {v9 .. v15}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/16 v0, 0xc

    int-to-float v15, v0

    invoke-static {v1, v15}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v5, v9}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v58, 0x3f800000    # 1.0f

    invoke-static/range {v58 .. v58}, Lt/f0;->c(F)LV/q;

    move-result-object v9

    sget-object v13, LV/b;->d:LV/i;

    const/4 v14, 0x0

    invoke-static {v13, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v11

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v12

    invoke-static {v5, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v16

    if-eqz v16, :cond_2a

    invoke-virtual {v5, v0}, LJ/p;->m(LD2/a;)V

    goto :goto_19

    :cond_2a
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_19
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v0

    invoke-static {v0, v5, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v0

    invoke-static {v0, v5, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v0

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v10

    if-nez v10, :cond_2b

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v10, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2c

    :cond_2b
    invoke-static {v11, v5, v11, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2c
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v0

    invoke-static {v0, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v0, -0x72bd2ac1

    invoke-virtual {v5, v0}, LJ/p;->V(I)V

    invoke-interface/range {v51 .. v51}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_2d

    move/from16 v12, v36

    goto :goto_1a

    :cond_2d
    move v12, v14

    :goto_1a
    if-eqz v12, :cond_2e

    invoke-virtual/range {v44 .. v44}, LW1/b;->a()LD0/J;

    move-result-object v16

    const/16 v0, 0x10

    invoke-static {v0}, Lp3/l;->M(I)J

    move-result-wide v19

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xfffffd

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v29

    invoke-virtual {v3}, LW1/a;->d()J

    move-result-wide v11

    const/16 v31, 0x6

    const-string v9, "Search songs, artists, albums\u2026"

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object v0, v13

    move/from16 v59, v14

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move/from16 v60, v15

    move-object/from16 v15, v16

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffa

    move-object/from16 v30, p3

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    goto :goto_1b

    :cond_2e
    move-object v0, v13

    move/from16 v59, v14

    move/from16 v60, v15

    :goto_1b
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-interface/range {v51 .. v51}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v3}, LW1/a;->b()J

    move-result-wide v11

    const/16 v10, 0x10

    invoke-static {v10}, Lp3/l;->M(I)J

    move-result-wide v13

    invoke-virtual/range {v44 .. v44}, LW1/b;->e()LI0/l;

    move-result-object v17

    sget-object v10, LI0/y;->e:LI0/y;

    invoke-static {}, Lm0/d;->Q()LI0/y;

    move-result-object v15

    new-instance v25, LD0/J;

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v16, 0x0

    const-wide/16 v18, 0x0

    const v23, 0xffffd8

    move-object/from16 v10, v25

    invoke-direct/range {v10 .. v23}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    new-instance v15, Lc0/S;

    invoke-virtual {v3}, LW1/a;->a()J

    move-result-wide v10

    invoke-direct {v15, v10, v11}, Lc0/S;-><init>(J)V

    new-instance v14, Ly/a0;

    const/16 v10, 0x77

    const/4 v11, 0x3

    invoke-direct {v14, v11, v10}, Ly/a0;-><init>(II)V

    const v10, -0x72bccb8a

    invoke-virtual {v5, v10}, LJ/p;->V(I)V

    move/from16 v13, v38

    const/16 v11, 0x20

    if-eq v13, v11, :cond_30

    and-int/lit8 v10, v46, 0x40

    if-eqz v10, :cond_2f

    invoke-virtual {v5, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2f

    goto :goto_1c

    :cond_2f
    move/from16 v12, v59

    goto :goto_1d

    :cond_30
    :goto_1c
    move/from16 v12, v36

    :goto_1d
    invoke-virtual {v5, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v10, v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v10, :cond_32

    if-ne v12, v4, :cond_31

    goto :goto_1e

    :cond_31
    move-object/from16 v10, v51

    goto :goto_1f

    :cond_32
    :goto_1e
    new-instance v12, LV1/D3;

    move-object/from16 v10, v51

    invoke-direct {v12, v10, v7, v8}, LV1/D3;-><init>(LJ/c0;LV1/S2;La0/h;)V

    invoke-virtual {v5, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_1f
    check-cast v12, LD2/c;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    move/from16 v38, v13

    new-instance v13, Ly/Z;

    const/16 v11, 0x2f

    move/from16 v51, v6

    const/4 v6, 0x0

    invoke-direct {v13, v6, v12, v11}, Ly/Z;-><init>(LD2/c;LD2/c;I)V

    invoke-static {v1}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v11

    const v12, -0x72bd0a97

    invoke-virtual {v5, v12}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v4, :cond_33

    new-instance v12, LV1/a3;

    const/4 v6, 0x2

    invoke-direct {v12, v10, v2, v6}, LV1/a3;-><init>(LJ/c0;LJ/c0;I)V

    invoke-virtual {v5, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_20

    :cond_33
    const/4 v6, 0x2

    :goto_20
    check-cast v12, LD2/c;

    move-object/from16 v49, v10

    move-object v10, v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/16 v24, 0x0

    const v26, 0x61801b0

    const/4 v12, 0x0

    const/16 v16, 0x0

    move-object/from16 v23, v13

    move/from16 v6, v38

    move/from16 v13, v16

    const/16 v17, 0x1

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0xbe18

    move-object/from16 v16, v14

    move-object/from16 v14, v25

    move-object/from16 v25, v15

    move-object/from16 v15, v16

    move-object/from16 v16, v23

    move-object/from16 v23, v25

    move-object/from16 v25, p3

    invoke-static/range {v9 .. v28}, Ly/k;->a(Ljava/lang/String;LD2/c;LV/q;ZZLD0/J;Ly/a0;Ly/Z;ZIILC/r;LD2/c;Ls/i;Lc0/p;LD2/f;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    const v9, 0x49224c92    # 664777.1f

    invoke-virtual {v5, v9}, LJ/p;->V(I)V

    invoke-interface/range {v49 .. v49}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_34

    move/from16 v12, v36

    goto :goto_21

    :cond_34
    move/from16 v12, v59

    :goto_21
    if-eqz v12, :cond_39

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v9

    const/16 v15, 0x20

    int-to-float v14, v15

    const/16 v10, 0x10

    int-to-float v13, v10

    invoke-virtual {v3}, LW1/a;->d()J

    move-result-wide v10

    const v12, 0x49225c38    # 665027.5f

    invoke-virtual {v5, v12}, LJ/p;->V(I)V

    if-eq v6, v15, :cond_36

    and-int/lit8 v12, v46, 0x40

    if-eqz v12, :cond_35

    invoke-virtual {v5, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_35

    goto :goto_22

    :cond_35
    move/from16 v12, v59

    goto :goto_23

    :cond_36
    :goto_22
    move/from16 v12, v36

    :goto_23
    invoke-virtual {v5, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v16

    or-int v12, v12, v16

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v12, :cond_38

    if-ne v15, v4, :cond_37

    goto :goto_24

    :cond_37
    move-object/from16 v61, v0

    move-object/from16 v62, v1

    move-object/from16 v34, v2

    move-object/from16 v65, v3

    move/from16 v66, v6

    move/from16 v16, v14

    move-object/from16 v63, v41

    move-object/from16 v64, v42

    const/16 v22, 0xc

    move-object v6, v4

    move-object v14, v5

    goto :goto_25

    :cond_38
    :goto_24
    new-instance v15, LV1/o0;

    const/4 v12, 0x4

    move-object/from16 v61, v0

    const/16 v22, 0xc

    move-object v0, v15

    move-object/from16 v62, v1

    move-object/from16 v1, p1

    move-object/from16 v34, v2

    move-object/from16 v63, v41

    move-object/from16 v64, v42

    move-object v2, v8

    move-object/from16 v65, v3

    move-object/from16 v3, v49

    move/from16 v66, v6

    move-object v6, v4

    move-object/from16 v4, v34

    move/from16 v16, v14

    move-object v14, v5

    move v5, v12

    invoke-direct/range {v0 .. v5}, LV1/o0;-><init>(LV1/S2;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v14, v15}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_25
    move-object v0, v15

    check-cast v0, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-static {v10, v11}, Lc0/u;->a(J)Lc0/u;

    move-result-object v17

    const/4 v1, 0x0

    const/16 v18, 0x0

    const/4 v11, 0x0

    const-string v12, "Clear search"

    const/4 v2, 0x0

    const v20, 0x30d80c00

    const/16 v21, 0x34

    move-object v10, v0

    move v0, v13

    move v13, v2

    move-object v5, v14

    move/from16 v2, v16

    move v14, v1

    const/16 v4, 0x20

    move v15, v2

    move/from16 v16, v0

    move-object/from16 v19, p3

    invoke-static/range {v9 .. v21}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    goto :goto_26

    :cond_39
    move-object/from16 v61, v0

    move-object/from16 v62, v1

    move-object/from16 v34, v2

    move-object/from16 v65, v3

    move/from16 v66, v6

    move-object/from16 v63, v41

    move-object/from16 v64, v42

    const/16 v22, 0xc

    move-object v6, v4

    const/16 v4, 0x20

    :goto_26
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v3, 0x6

    int-to-float v0, v3

    move-object/from16 v2, v62

    invoke-static {v2, v0}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v5, v0}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v0, 0xa

    int-to-float v1, v0

    invoke-static {v1}, Lx/e;->a(F)Lx/d;

    move-result-object v0

    invoke-static {v2, v0}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v0

    move-object/from16 v15, v65

    iget-wide v9, v15, LW1/a;->j:J

    invoke-static {v9, v10, v0}, Landroidx/compose/foundation/a;->c(JLV/q;)LV/q;

    move-result-object v16

    const v0, 0x4922aab7

    invoke-virtual {v5, v0}, LJ/p;->V(I)V

    move/from16 v0, v66

    if-eq v0, v4, :cond_3b

    and-int/lit8 v9, v46, 0x40

    if-eqz v9, :cond_3a

    invoke-virtual {v5, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_3a

    goto :goto_27

    :cond_3a
    const/4 v9, 0x0

    goto :goto_28

    :cond_3b
    :goto_27
    const/4 v9, 0x1

    :goto_28
    invoke-virtual {v5, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v9, v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_3d

    if-ne v10, v6, :cond_3c

    goto :goto_29

    :cond_3c
    move-object/from16 v13, v49

    goto :goto_2a

    :cond_3d
    :goto_29
    new-instance v10, LV1/P0;

    move-object/from16 v13, v49

    invoke-direct {v10, v13, v7, v8}, LV1/P0;-><init>(LJ/c0;LV1/S2;La0/h;)V

    invoke-virtual {v5, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_2a
    move-object/from16 v20, v10

    check-cast v20, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v17, 0x0

    const/16 v21, 0x7

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v9

    const/4 v14, 0x7

    int-to-float v10, v14

    move/from16 v11, v60

    invoke-static {v9, v11, v10}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v9

    move-object/from16 v10, v61

    const/4 v11, 0x0

    invoke-static {v10, v11}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v3

    invoke-static {v5, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v16

    if-eqz v16, :cond_3e

    invoke-virtual {v5, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_2b

    :cond_3e
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_2b
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v4

    invoke-static {v4, v5, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v4

    invoke-static {v4, v5, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v4

    if-nez v4, :cond_3f

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v4, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_40

    :cond_3f
    invoke-static {v12, v5, v12, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_40
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v3

    invoke-static {v3, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {v22 .. v22}, Lp3/l;->M(I)J

    move-result-wide v70

    const/16 v79, 0x0

    const/16 v80, 0x0

    move-object/from16 v4, v44

    iget-object v3, v4, LW1/b;->l:LD0/J;

    const-wide/16 v68, 0x0

    const/16 v72, 0x0

    const/16 v73, 0x0

    const/16 v74, 0x0

    const-wide/16 v75, 0x0

    const-wide/16 v77, 0x0

    const v81, 0xfffffd

    move-object/from16 v67, v3

    invoke-static/range {v67 .. v81}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v29

    invoke-virtual {v15}, LW1/a;->a()J

    move-result-wide v9

    move v3, v11

    move-wide v11, v9

    const/16 v28, 0x0

    const/16 v31, 0x6

    const-string v9, "Search"

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v49, v13

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v65, v15

    move-object/from16 v15, v16

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffa

    move-object/from16 v30, p3

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    move/from16 v9, v47

    invoke-static {v2, v9}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v5, v9}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v15, 0x1c

    const/16 v9, 0x36

    if-nez v37, :cond_5c

    const v10, 0x3f57726c

    invoke-virtual {v5, v10}, LJ/p;->V(I)V

    invoke-static {v2}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v10

    invoke-static {}, Lt/i;->a()Lt/d;

    move-result-object v11

    move-object/from16 v12, v57

    invoke-static {v11, v12, v5, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v9

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v11

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v12

    invoke-static {v5, v10}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v14

    if-eqz v14, :cond_41

    invoke-virtual {v5, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_2c

    :cond_41
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_2c
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v13

    invoke-static {v13, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v9

    invoke-static {v9, v5, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v12

    if-nez v12, :cond_42

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_43

    :cond_42
    invoke-static {v11, v5, v11, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_43
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v9

    invoke-static {v9, v5, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v13, v45

    move-object/from16 v14, v56

    invoke-static {v13, v14, v5, v3}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v9

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v11

    invoke-static {v5, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v12

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v16

    if-eqz v16, :cond_44

    invoke-virtual {v5, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_2d

    :cond_44
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_2d
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v13

    invoke-static {v13, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v9

    invoke-static {v9, v5, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v11

    if-nez v11, :cond_45

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v11, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_46

    :cond_45
    invoke-static {v10, v5, v10, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_46
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v9

    invoke-static {v9, v5, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v11, "Pick up where you left off"

    const/4 v12, 0x6

    const/4 v13, 0x6

    move/from16 v82, v0

    move-object v0, v11

    move v11, v1

    move-object v1, v9

    move-object v9, v2

    move-object v2, v10

    const/4 v10, 0x6

    move-object/from16 v3, p3

    move-object/from16 v44, v4

    move v4, v12

    move-object v12, v5

    move v5, v13

    invoke-static/range {v0 .. v5}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v0, 0x4

    int-to-float v0, v0

    invoke-static {v9, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v12, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v44 .. v44}, LW1/b;->c()LD0/J;

    move-result-object v29

    invoke-virtual/range {v65 .. v65}, LW1/a;->b()J

    move-result-wide v0

    move v4, v11

    move-object v5, v12

    move-wide v11, v0

    const/16 v28, 0x0

    const/16 v31, 0x6

    const-string v0, "Recent searches"

    move-object v3, v9

    move-object v9, v0

    const/4 v0, 0x0

    move v2, v10

    move-object v10, v0

    const-wide/16 v0, 0x0

    move-object/from16 v83, v14

    move-wide v13, v0

    const/4 v0, 0x0

    move v1, v15

    move-object v15, v0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffa

    move-object/from16 v30, p3

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    const v0, 0x492308a8    # 667786.5f

    invoke-virtual {v5, v0}, LJ/p;->V(I)V

    invoke-virtual/range {p0 .. p0}, LV1/j4;->c()Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentSearches()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4b

    const v0, 0x49231102    # 667920.1f

    invoke-virtual {v5, v0}, LJ/p;->V(I)V

    move/from16 v15, v82

    const/16 v0, 0x20

    if-eq v15, v0, :cond_48

    and-int/lit8 v9, v46, 0x40

    if-eqz v9, :cond_47

    invoke-virtual {v5, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_47

    goto :goto_2e

    :cond_47
    const/4 v9, 0x0

    goto :goto_2f

    :cond_48
    :goto_2e
    const/4 v9, 0x1

    :goto_2f
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_49

    if-ne v10, v6, :cond_4a

    :cond_49
    new-instance v10, LV1/h3;

    const/16 v9, 0x18

    invoke-direct {v10, v7, v9}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v5, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4a
    check-cast v10, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-string v9, "Clear all"

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x6

    const/16 v17, 0x3c

    move/from16 v84, v15

    move-object/from16 v15, p3

    invoke-static/range {v9 .. v17}, LV1/C0;->t(Ljava/lang/String;LD2/a;LV/q;Li0/f;Lc0/u;ZLJ/p;II)V

    goto :goto_30

    :cond_4b
    move/from16 v84, v82

    const/16 v0, 0x20

    :goto_30
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v5, v9}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p0 .. p0}, LV1/j4;->c()Lcom/ar/music/app/data/LibrarySnapshot;

    move-result-object v9

    invoke-virtual {v9}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentSearches()Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_4c

    const v9, 0x3f609442

    invoke-virtual {v5, v9}, LJ/p;->V(I)V

    invoke-virtual/range {v44 .. v44}, LW1/b;->b()LD0/J;

    move-result-object v29

    invoke-virtual/range {v65 .. v65}, LW1/a;->d()J

    move-result-wide v11

    const/16 v28, 0x0

    const/16 v31, 0x6

    const-string v9, "Nothing yet \u2014 try a song, an artist, or a mood."

    const/4 v10, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffa

    move-object/from16 v30, p3

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    move-object/from16 v85, v3

    move/from16 v35, v4

    const/16 v2, 0x8

    move v4, v0

    move v3, v1

    move-object v1, v5

    :goto_31
    const/16 v0, 0x1a

    goto :goto_32

    :cond_4c
    const v9, 0x3f629e0d

    invoke-virtual {v5, v9}, LJ/p;->V(I)V

    const/16 v15, 0x8

    int-to-float v9, v15

    invoke-static {v9}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    invoke-static {v9}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    new-instance v9, LV1/p;

    const/4 v12, 0x7

    move v14, v0

    move-object v0, v9

    move v13, v1

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v85, v3

    move-object v3, v8

    move/from16 v35, v4

    move-object/from16 v4, v49

    move-object v14, v5

    move v5, v12

    invoke-direct/range {v0 .. v5}, LV1/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v0, 0x490d5a0d

    invoke-static {v0, v9, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const v17, 0x1801b0

    const/16 v18, 0x39

    move v3, v13

    move v13, v1

    move-object v1, v14

    const/16 v4, 0x20

    move-object v14, v2

    move v2, v15

    move-object v15, v0

    move-object/from16 v16, p3

    invoke-static/range {v9 .. v18}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    goto :goto_31

    :goto_32
    int-to-float v5, v0

    move-object/from16 v15, v85

    invoke-static {v15, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v1, v9}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v9, "What people are looking for"

    const-string v10, "Trending searches"

    const/4 v11, 0x0

    const/16 v16, 0x36

    const/16 v17, 0x1c

    move-object/from16 v14, p3

    move-object v0, v15

    move/from16 v15, v16

    move/from16 v16, v17

    invoke-static/range {v9 .. v16}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    int-to-float v2, v2

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    new-instance v2, LV1/U3;

    move-object/from16 v15, v49

    const/4 v14, 0x1

    invoke-direct {v2, v7, v8, v15, v14}, LV1/U3;-><init>(LV1/S2;La0/h;LJ/c0;I)V

    const v9, 0x5b8b4631

    invoke-static {v9, v2, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const v17, 0x1801b0

    const/16 v18, 0x39

    move v3, v14

    move-object/from16 v14, v16

    move-object v3, v15

    move-object v15, v2

    move-object/from16 v16, p3

    invoke-static/range {v9 .. v18}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    invoke-static {v0, v5}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v1, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v9, "Browse by mood and genre"

    const-string v10, "Categories"

    const/4 v11, 0x0

    const/16 v15, 0x36

    const/16 v16, 0x1c

    move-object/from16 v14, p3

    invoke-static/range {v9 .. v16}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-static {}, Lcom/ar/music/app/data/ModelsKt;->getMOOD_DEFS()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_4d
    :goto_33
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_4e

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lcom/ar/music/app/data/MoodDef;

    invoke-virtual {v10}, Lcom/ar/music/app/data/MoodDef;->getId()Ljava/lang/String;

    move-result-object v10

    const-string v11, "normal"

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_4d

    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_33

    :cond_4e
    invoke-static/range {v35 .. v35}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    move-object/from16 v14, v83

    const/4 v15, 0x6

    invoke-static {v2, v14, v1, v15}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v10

    invoke-static {v1, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v11

    sget-object v12, Lu0/k;->c:Lu0/j;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v12

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v13

    if-eqz v13, :cond_4f

    invoke-virtual {v1, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_34

    :cond_4f
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_34
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v12

    invoke-static {v12, v1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v2

    invoke-static {v2, v1, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v2

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v10

    if-nez v10, :cond_50

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v10, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_51

    :cond_50
    invoke-static {v9, v1, v9, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_51
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v2

    invoke-static {v2, v1, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v2, 0x4923bd68    # 670678.5f

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    const/4 v2, 0x2

    invoke-static {v2, v5}, Lr2/l;->C(ILjava/util/List;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_35
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-static {v0}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v9

    invoke-static/range {v35 .. v35}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    sget-object v11, LV/b;->m:LV/h;

    invoke-static {v10, v11, v1, v15}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v10

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v11

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v12

    invoke-static {v1, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v13, Lu0/k;->c:Lu0/j;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v14

    if-eqz v14, :cond_52

    invoke-virtual {v1, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_36

    :cond_52
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_36
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v13

    invoke-static {v13, v1, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v10

    invoke-static {v10, v1, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v12

    if-nez v12, :cond_53

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_54

    :cond_53
    invoke-static {v11, v1, v11, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_54
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v10

    invoke-static {v10, v1, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v9, 0x24353abf

    invoke-virtual {v1, v9}, LJ/p;->V(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_37
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_59

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/MoodDef;

    invoke-static/range {v58 .. v58}, Lt/f0;->c(F)LV/q;

    move-result-object v11

    const v12, 0x7f0af18a

    invoke-virtual {v1, v12}, LJ/p;->V(I)V

    invoke-virtual {v1, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    move/from16 v13, v84

    if-eq v13, v4, :cond_56

    and-int/lit8 v14, v46, 0x40

    if-eqz v14, :cond_55

    invoke-virtual {v1, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_55

    goto :goto_38

    :cond_55
    const/4 v14, 0x0

    goto :goto_39

    :cond_56
    :goto_38
    const/4 v14, 0x1

    :goto_39
    or-int/2addr v12, v14

    invoke-virtual {v1, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v12, v14

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v12, :cond_57

    if-ne v14, v6, :cond_58

    :cond_57
    new-instance v14, LV1/o0;

    invoke-direct {v14, v10, v7, v8, v3}, LV1/o0;-><init>(Lcom/ar/music/app/data/MoodDef;LV1/S2;La0/h;LJ/c0;)V

    invoke-virtual {v1, v14}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_58
    check-cast v14, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v12, 0x0

    invoke-static {v10, v11, v14, v1, v12}, LV1/V3;->a(Lcom/ar/music/app/data/MoodDef;LV/q;LD2/a;LJ/p;I)V

    move/from16 v84, v13

    goto :goto_37

    :cond_59
    move/from16 v13, v84

    const/4 v12, 0x0

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const v9, 0x24356053

    invoke-virtual {v1, v9}, LJ/p;->V(I)V

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    const/4 v9, 0x1

    if-ne v5, v9, :cond_5a

    invoke-static/range {v58 .. v58}, Lt/f0;->c(F)LV/q;

    move-result-object v5

    invoke-static {v1, v5}, Lt/b;->b(LJ/p;LV/q;)V

    :cond_5a
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    move/from16 v84, v13

    goto/16 :goto_35

    :cond_5b
    move/from16 v13, v84

    const/4 v12, 0x0

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    const/16 v2, 0x1c

    int-to-float v3, v2

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v1, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v8, 0x1

    move-object/from16 v2, p0

    move v5, v13

    goto/16 :goto_52

    :cond_5c
    move/from16 v35, v1

    move v10, v3

    move-object/from16 v44, v4

    move-object v1, v5

    move-object/from16 v13, v45

    move-object/from16 v3, v49

    move-object/from16 v14, v56

    move-object/from16 v12, v57

    const/16 v4, 0x20

    const/4 v15, 0x6

    move v5, v0

    move-object v0, v2

    const/16 v2, 0x8

    const v11, 0x3f7f83ca

    invoke-virtual {v1, v11}, LJ/p;->V(I)V

    invoke-interface/range {v40 .. v40}, Ljava/util/List;->size()I

    move-result v11

    int-to-float v4, v2

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    invoke-static {v10, v12, v1, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v9

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v10

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v12

    invoke-static {v1, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v15

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v2

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v16

    if-eqz v16, :cond_5d

    invoke-virtual {v1, v2}, LJ/p;->m(LD2/a;)V

    goto :goto_3a

    :cond_5d
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_3a
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v2

    invoke-static {v2, v1, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v2

    invoke-static {v2, v1, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v2

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v9

    if-nez v9, :cond_5e

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v9, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_5f

    :cond_5e
    invoke-static {v10, v1, v10, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_5f
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v2

    invoke-static {v2, v1, v15}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v2, 0x1

    if-ne v11, v2, :cond_60

    const-string v2, "result"

    goto :goto_3b

    :cond_60
    const-string v2, "results"

    :goto_3b
    invoke-virtual/range {v39 .. v39}, LV1/W3;->b()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v15, " "

    invoke-virtual {v10, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " for \u201c"

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\u201d"

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {v44 .. v44}, LW1/b;->a()LD0/J;

    move-result-object v19

    invoke-static {}, Lm0/d;->Q()LI0/y;

    move-result-object v24

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v20, 0x0

    const-wide/16 v22, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const-wide/16 v29, 0x0

    const v33, 0xfffffb

    invoke-static/range {v19 .. v33}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v29

    invoke-virtual/range {v65 .. v65}, LW1/a;->b()J

    move-result-wide v11

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v86, v13

    move-object/from16 v87, v14

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v88, v15

    move-object/from16 v15, v16

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffa

    move-object/from16 v30, p3

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v39 .. v39}, LV1/W3;->c()Ljava/lang/String;

    move-result-object v9

    const-string v15, "loading"

    invoke-static {v9, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    const-string v13, "ready"

    if-eqz v9, :cond_61

    const v9, -0x249be90c

    invoke-virtual {v1, v9}, LJ/p;->V(I)V

    invoke-virtual/range {v44 .. v44}, LW1/b;->b()LD0/J;

    move-result-object v29

    invoke-virtual/range {v65 .. v65}, LW1/a;->d()J

    move-result-wide v11

    const/16 v28, 0x0

    const/16 v31, 0x6

    const-string v9, "\u00b7 Searching AR Stream\u2026"

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v89, v13

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v90, v15

    move-object/from16 v15, v16

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffa

    move-object/from16 v30, p3

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    move-object/from16 v91, v65

    move-object/from16 v92, v89

    goto :goto_3c

    :cond_61
    move-object/from16 v89, v13

    move-object/from16 v90, v15

    invoke-virtual/range {v39 .. v39}, LV1/W3;->c()Ljava/lang/String;

    move-result-object v9

    move-object/from16 v15, v89

    invoke-static {v9, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_62

    const v9, -0x2499c87d

    invoke-virtual {v1, v9}, LJ/p;->V(I)V

    invoke-interface/range {v40 .. v40}, Ljava/util/List;->size()I

    move-result v9

    const-string v10, "\u00b7 "

    const-string v11, " songs on AR Stream"

    invoke-static {v10, v11, v9}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {v44 .. v44}, LW1/b;->b()LD0/J;

    move-result-object v29

    const/16 v28, 0x0

    const/16 v31, 0x0

    const/4 v10, 0x0

    move-object/from16 v13, v65

    iget-wide v11, v13, LW1/a;->k:J

    const-wide/16 v16, 0x0

    move-object/from16 v91, v13

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move-object/from16 v92, v15

    move-object/from16 v15, v16

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v32, 0x0

    const v33, 0xfffa

    move-object/from16 v30, p3

    invoke-static/range {v9 .. v33}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    goto :goto_3c

    :cond_62
    move-object/from16 v92, v15

    move-object/from16 v91, v65

    const v9, -0x24980244

    invoke-virtual {v1, v9}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    :goto_3c
    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    const/16 v9, 0xe

    int-to-float v15, v9

    invoke-static {v0, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v1, v9}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    new-instance v9, LV1/p;

    move-object/from16 v19, v8

    move-object/from16 v12, v34

    move-object/from16 v13, v44

    move-object/from16 v8, v64

    move-object/from16 v14, v91

    invoke-direct {v9, v14, v12, v13, v8}, LV1/p;-><init>(LW1/a;LJ/c0;LW1/b;Ljava/util/Map;)V

    const v12, 0x7bce1e48

    invoke-static {v12, v9, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const v20, 0x1801b0

    const/16 v21, 0x39

    move-object/from16 v22, v34

    move-object/from16 v93, v13

    move/from16 v13, v17

    move-object/from16 v94, v14

    move-object/from16 v14, v18

    move/from16 v95, v15

    move-object/from16 v15, v16

    move-object/from16 v16, p3

    move/from16 v17, v20

    move/from16 v18, v21

    invoke-static/range {v9 .. v18}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    move/from16 v9, v51

    invoke-static {v0, v9}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v1, v9}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v39 .. v39}, LV1/W3;->c()Ljava/lang/String;

    move-result-object v9

    const-string v10, "error"

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_68

    const v2, 0x441df26a

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-virtual/range {v39 .. v39}, LV1/W3;->a()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_63

    const-string v2, "Check your connection and try again."

    :cond_63
    move-object v10, v2

    const v2, 0x441e0e9b

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    const/16 v2, 0x20

    if-eq v5, v2, :cond_65

    and-int/lit8 v2, v46, 0x40

    if-eqz v2, :cond_64

    invoke-virtual {v1, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_64

    goto :goto_3d

    :cond_64
    const/4 v2, 0x0

    goto :goto_3e

    :cond_65
    :goto_3d
    const/4 v2, 0x1

    :goto_3e
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_66

    if-ne v3, v6, :cond_67

    :cond_66
    new-instance v3, LV1/h3;

    const/16 v2, 0x19

    invoke-direct {v3, v7, v2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_67
    move-object v13, v3

    check-cast v13, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-static {}, Landroid/support/v4/media/session/b;->Q()Li0/f;

    move-result-object v14

    const/4 v11, 0x0

    const-string v12, "Try again"

    const-string v9, "AR Stream could not be reached"

    const/16 v16, 0xc06

    const/16 v17, 0x4

    move-object/from16 v15, p3

    invoke-static/range {v9 .. v17}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    :goto_3f
    const/16 v3, 0x1c

    const/4 v8, 0x1

    move-object/from16 v2, p0

    goto/16 :goto_51

    :cond_68
    invoke-virtual/range {v39 .. v39}, LV1/W3;->c()Ljava/lang/String;

    move-result-object v9

    move-object/from16 v10, v90

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_69

    invoke-interface/range {v40 .. v40}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_69

    const v2, 0x441e23cf

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    invoke-static {v0}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v9

    new-instance v2, LV1/d1;

    move-object/from16 v10, v39

    move-object/from16 v4, v93

    move-object/from16 v3, v94

    invoke-direct {v2, v3, v10, v4}, LV1/d1;-><init>(LW1/a;LV1/W3;LW1/b;)V

    const v3, 0x5504981b

    invoke-static {v3, v2, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v14

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const v16, 0x30006

    const/16 v17, 0x1e

    move-object/from16 v15, p3

    invoke-static/range {v9 .. v17}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    goto :goto_3f

    :cond_69
    move-object/from16 v10, v39

    invoke-virtual {v10}, LV1/W3;->c()Ljava/lang/String;

    move-result-object v9

    move-object/from16 v11, v92

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    move-object/from16 v15, v63

    if-eqz v9, :cond_6a

    invoke-interface {v8, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    if-nez v8, :cond_6b

    :cond_6a
    const/4 v2, 0x0

    goto/16 :goto_43

    :cond_6b
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    if-nez v8, :cond_6a

    const v8, 0x441e5ad2

    invoke-virtual {v1, v8}, LJ/p;->V(I)V

    move-object/from16 v8, v86

    move-object/from16 v9, v87

    const/4 v15, 0x0

    invoke-static {v8, v9, v1, v15}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    invoke-static/range {p3 .. p3}, LJ/d;->H(LJ/p;)I

    move-result v9

    invoke-virtual/range {p3 .. p3}, LJ/p;->y()LJ/n0;

    move-result-object v11

    invoke-static {v1, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v12

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v13

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v14

    if-eqz v14, :cond_6c

    invoke-virtual {v1, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_40

    :cond_6c
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_40
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v13

    invoke-static {v13, v1, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v8

    invoke-static {v8, v1, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v8

    invoke-virtual/range {p3 .. p3}, LJ/p;->B()Z

    move-result v11

    if-nez v11, :cond_6d

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v11, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_6e

    :cond_6d
    invoke-static {v9, v1, v9, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_6e
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v8

    invoke-static {v8, v1, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v10}, LV1/W3;->b()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v10, "No matches for \u201c"

    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const v2, 0x4925bbe3

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    const/16 v2, 0x20

    if-eq v5, v2, :cond_70

    and-int/lit8 v2, v46, 0x40

    if-eqz v2, :cond_6f

    invoke-virtual {v1, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6f

    goto :goto_41

    :cond_6f
    move v2, v15

    goto :goto_42

    :cond_70
    :goto_41
    const/4 v2, 0x1

    :goto_42
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v2, :cond_71

    if-ne v8, v6, :cond_72

    :cond_71
    new-instance v8, LV1/B;

    const/4 v2, 0x4

    invoke-direct {v8, v7, v3, v2}, LV1/B;-><init>(LV1/S2;LJ/c0;I)V

    invoke-virtual {v1, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_72
    move-object v13, v8

    check-cast v13, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-static {}, Landroid/support/v4/media/session/b;->Q()Li0/f;

    move-result-object v14

    const/4 v11, 0x0

    const-string v12, "Clear search"

    const-string v10, "Try a broader term, or explore one of these instead."

    const/16 v16, 0xc30

    const/16 v17, 0x4

    move v2, v15

    move-object/from16 v15, p3

    invoke-static/range {v9 .. v17}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    move/from16 v8, v95

    invoke-static {v0, v8}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v8

    invoke-static {v1, v8}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    new-instance v4, LV1/U3;

    move-object/from16 v12, v19

    invoke-direct {v4, v7, v12, v3, v2}, LV1/U3;-><init>(LV1/S2;La0/h;LJ/c0;I)V

    const v3, 0x611fb792

    invoke-static {v3, v4, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v15

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const v17, 0x1801b0

    const/16 v18, 0x39

    move-object/from16 v16, p3

    invoke-static/range {v9 .. v18}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    goto/16 :goto_3f

    :goto_43
    invoke-virtual {v10}, LV1/W3;->c()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7f

    const v3, 0x3fba541a

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    const v3, 0x441ec3d0

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    invoke-static/range {v22 .. v22}, LV1/V3;->d(LJ/c0;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/16 v4, 0x14

    if-nez v3, :cond_74

    invoke-static/range {v22 .. v22}, LV1/V3;->d(LJ/c0;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v8, v50

    invoke-static {v3, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_73

    goto :goto_44

    :cond_73
    move-object/from16 v2, p0

    move-object v8, v15

    move/from16 v3, v35

    goto :goto_47

    :cond_74
    :goto_44
    invoke-interface/range {v40 .. v40}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_73

    invoke-interface/range {v40 .. v40}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_75

    const-string v3, "No songs"

    :goto_45
    move-object v9, v3

    goto :goto_46

    :cond_75
    invoke-interface/range {v40 .. v40}, Ljava/util/List;->size()I

    move-result v3

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " songs"

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_45

    :goto_46
    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v10, "Songs"

    const/4 v11, 0x0

    const/16 v3, 0x30

    const/16 v16, 0x1c

    move-object/from16 v14, p3

    move-object v8, v15

    move v15, v3

    invoke-static/range {v9 .. v16}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-static {v0}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v9

    const/16 v3, 0x1c

    int-to-float v10, v3

    move/from16 v3, v35

    invoke-static {v3, v3}, Landroidx/compose/foundation/layout/a;->b(FF)Lt/Z;

    move-result-object v11

    new-instance v12, LV1/K0;

    const/4 v13, 0x5

    move-object/from16 v15, p0

    move-object/from16 v14, v40

    invoke-direct {v12, v14, v15, v7, v13}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v13, -0x22d1ddde

    invoke-static {v13, v12, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v14

    const/4 v12, 0x0

    const/4 v13, 0x0

    const v16, 0x301b6

    const/16 v17, 0x18

    move-object v2, v15

    move-object/from16 v15, p3

    invoke-static/range {v9 .. v17}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    int-to-float v9, v4

    invoke-static {v0, v9}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v1, v9}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_47
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const v9, 0x441f0fd6

    invoke-virtual {v1, v9}, LJ/p;->V(I)V

    invoke-static/range {v22 .. v22}, LV1/V3;->d(LJ/c0;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_77

    invoke-static/range {v22 .. v22}, LV1/V3;->d(LJ/c0;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v10, v52

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_76

    goto :goto_48

    :cond_76
    move-object/from16 v96, v88

    goto :goto_4a

    :cond_77
    move-object/from16 v10, v52

    :goto_48
    invoke-interface/range {v48 .. v48}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_76

    invoke-interface/range {v48 .. v48}, Ljava/util/List;->size()I

    move-result v9

    invoke-interface/range {v48 .. v48}, Ljava/util/List;->size()I

    move-result v11

    const/4 v12, 0x1

    if-ne v11, v12, :cond_78

    const-string v15, "artist"

    goto :goto_49

    :cond_78
    move-object v15, v10

    :goto_49
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v14, v88

    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v10, "Artists"

    const/4 v11, 0x0

    const/16 v15, 0x30

    const/16 v16, 0x1c

    move-object/from16 v96, v14

    move-object/from16 v14, p3

    invoke-static/range {v9 .. v16}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    new-instance v9, LV1/K0;

    move-object/from16 v13, v48

    const/4 v12, 0x6

    invoke-direct {v9, v13, v2, v7, v12}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v12, 0x17769eb7

    invoke-static {v12, v9, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v15

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const v17, 0x1801b0

    const/16 v18, 0x39

    move-object/from16 v16, p3

    invoke-static/range {v9 .. v18}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    int-to-float v9, v4

    invoke-static {v0, v9}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v1, v9}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_4a
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const v9, 0x441f6448

    invoke-virtual {v1, v9}, LJ/p;->V(I)V

    invoke-static/range {v22 .. v22}, LV1/V3;->d(LJ/c0;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7a

    invoke-static/range {v22 .. v22}, LV1/V3;->d(LJ/c0;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v10, v55

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_79

    goto :goto_4b

    :cond_79
    move-object/from16 v97, v96

    goto :goto_4d

    :cond_7a
    :goto_4b
    invoke-interface/range {v54 .. v54}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_79

    invoke-interface/range {v54 .. v54}, Ljava/util/List;->size()I

    move-result v9

    invoke-interface/range {v54 .. v54}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, 0x1

    if-ne v10, v11, :cond_7b

    const-string v10, "release"

    goto :goto_4c

    :cond_7b
    const-string v10, "releases"

    :goto_4c
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v15, v96

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v10, "Albums & EPs"

    const/4 v11, 0x0

    const/16 v16, 0x30

    const/16 v17, 0x1c

    move-object/from16 v14, p3

    move-object/from16 v97, v15

    move/from16 v15, v16

    move/from16 v16, v17

    invoke-static/range {v9 .. v16}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    new-instance v9, LV1/K0;

    move-object/from16 v12, v54

    const/4 v13, 0x7

    invoke-direct {v9, v12, v2, v7, v13}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v12, -0x2320ab2a

    invoke-static {v12, v9, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v15

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const v17, 0x1801b0

    const/16 v18, 0x39

    move-object/from16 v16, p3

    invoke-static/range {v9 .. v18}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    int-to-float v4, v4

    invoke-static {v0, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v1, v4}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_4d
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    invoke-static/range {v22 .. v22}, LV1/V3;->d(LJ/c0;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7d

    invoke-static/range {v22 .. v22}, LV1/V3;->d(LJ/c0;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v8, v53

    invoke-static {v4, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7c

    goto :goto_4e

    :cond_7c
    const/4 v8, 0x1

    goto :goto_4f

    :cond_7d
    move-object/from16 v8, v53

    :goto_4e
    invoke-interface/range {v43 .. v43}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_7c

    invoke-interface/range {v43 .. v43}, Ljava/util/List;->size()I

    move-result v4

    invoke-interface/range {v43 .. v43}, Ljava/util/List;->size()I

    move-result v9

    const/4 v15, 0x1

    if-ne v9, v15, :cond_7e

    const-string v8, "playlist"

    :cond_7e
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v4, v97

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v10, "Playlists"

    const/4 v11, 0x0

    const/16 v4, 0x30

    const/16 v16, 0x1c

    move-object/from16 v14, p3

    move v8, v15

    move v15, v4

    invoke-static/range {v9 .. v16}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    new-instance v3, LV1/K0;

    move-object/from16 v4, v43

    const/16 v9, 0x8

    invoke-direct {v3, v4, v2, v7, v9}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v4, -0x5db7f50b

    invoke-static {v4, v3, v1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v15

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const v17, 0x1801b0

    const/16 v18, 0x39

    move-object/from16 v16, p3

    invoke-static/range {v9 .. v18}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    :goto_4f
    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    :goto_50
    const/16 v3, 0x1c

    goto :goto_51

    :cond_7f
    const/4 v8, 0x1

    move-object/from16 v2, p0

    const v3, 0x3fe0903b

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    goto :goto_50

    :goto_51
    int-to-float v4, v3

    invoke-static {v0, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v1, v3}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    :goto_52
    const v3, 0x44201020

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    const/16 v3, 0x20

    if-eq v5, v3, :cond_81

    and-int/lit8 v3, v46, 0x40

    if-eqz v3, :cond_80

    invoke-virtual {v1, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_80

    goto :goto_53

    :cond_80
    const/4 v8, 0x0

    :cond_81
    :goto_53
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v8, :cond_82

    if-ne v3, v6, :cond_83

    :cond_82
    new-instance v3, LV1/h3;

    const/16 v4, 0x1a

    invoke-direct {v3, v7, v4}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_83
    check-cast v3, LD2/a;

    invoke-virtual/range {p3 .. p3}, LJ/p;->t()V

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static {v3, v4, v1, v5}, LV1/C0;->d(LD2/a;LV/q;LJ/p;I)V

    const/16 v3, 0x1c

    int-to-float v3, v3

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v1, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p3 .. p3}, LJ/p;->s()V

    :goto_54
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_84

    new-instance v8, LV1/s;

    const/4 v5, 0x6

    move-object v0, v8

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/s;-><init>(LV1/j4;LV1/S2;Lt/Z;II)V

    invoke-virtual {v6, v8}, LJ/s0;->f(LD2/e;)V

    :cond_84
    return-void
.end method

.method public static final c(LV1/S2;La0/h;LJ/c0;Ljava/lang/String;)V
    .locals 2

    invoke-static {p3}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-interface {p2, p3}, LJ/c0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p2

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, LG1/C;

    const/4 v1, 0x1

    invoke-direct {v0, p2, v1}, LG1/C;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p0, v0}, LV1/S2;->k0(LD2/c;)V

    :goto_0
    invoke-virtual {p0, p3}, LV1/S2;->R(Ljava/lang/String;)V

    check-cast p1, Landroidx/compose/ui/focus/b;

    const/16 p0, 0x8

    const/4 p2, 0x0

    const/4 p3, 0x1

    invoke-virtual {p1, p2, p0, p3}, Landroidx/compose/ui/focus/b;->a(ZIZ)Z

    return-void
.end method

.method public static final d(LJ/c0;)Ljava/lang/String;
    .locals 0

    invoke-interface {p0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method

.method public static final e(Li0/f;Ljava/lang/String;LD2/a;LJ/p;I)V
    .locals 40

    move-object/from16 v15, p3

    move/from16 v13, p4

    const v0, -0x2a0b5341

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v13, 0x6

    move-object/from16 v14, p0

    if-nez v0, :cond_1

    invoke-virtual {v15, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v13

    goto :goto_1

    :cond_1
    move v0, v13

    :goto_1
    and-int/lit8 v1, v13, 0x30

    move-object/from16 v12, p1

    if-nez v1, :cond_3

    invoke-virtual {v15, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v13, 0x180

    move-object/from16 v11, p2

    if-nez v1, :cond_5

    invoke-virtual {v15, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    move v8, v0

    and-int/lit16 v0, v8, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    move-object v0, v15

    goto/16 :goto_8

    :cond_7
    :goto_4
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, LW1/b;

    sget-object v0, LV/n;->a:LV/n;

    sget-object v1, Lx/e;->a:Lx/d;

    invoke-static {v0, v1}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    iget-boolean v3, v9, LW1/a;->a:Z

    if-eqz v3, :cond_8

    sget-wide v3, Lc0/u;->d:J

    const v5, 0x3d8f5c29    # 0.07f

    :goto_5
    invoke-static {v5, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    goto :goto_6

    :cond_8
    sget-wide v3, Lc0/u;->d:J

    const v5, 0x3f1eb852    # 0.62f

    goto :goto_5

    :goto_6
    sget-object v5, Lc0/p;->a:LI0/E;

    invoke-static {v2, v3, v4, v5}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    const/4 v7, 0x1

    int-to-float v3, v7

    iget-wide v4, v9, LW1/a;->f:J

    invoke-static {v2, v3, v4, v5, v1}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x7

    move-object/from16 v6, p2

    move v7, v1

    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v1

    const/16 v2, 0xd

    int-to-float v2, v2

    const/16 v3, 0x8

    int-to-float v3, v3

    invoke-static {v1, v2, v3}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->n:LV/h;

    const/4 v3, 0x7

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    const/16 v4, 0x36

    invoke-static {v3, v2, v15, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_9

    invoke-virtual {v15, v5}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_9
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_7
    sget-object v5, Lu0/j;->f:Lu0/h;

    invoke-static {v5, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->g:Lu0/h;

    iget-boolean v4, v15, LJ/p;->O:Z

    if-nez v4, :cond_a

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_b

    :cond_a
    invoke-static {v3, v15, v3, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_b
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v7, 0xe

    int-to-float v1, v7

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v2

    and-int/lit8 v0, v8, 0xe

    or-int/lit16 v6, v0, 0x1b0

    const/4 v1, 0x0

    iget-wide v3, v9, LW1/a;->h:J

    move-object/from16 v0, p0

    move-object/from16 v5, p3

    invoke-static/range {v0 .. v6}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    iget-object v0, v10, LW1/b;->k:LD0/J;

    sget-object v30, LI0/y;->i:LI0/y;

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v26, 0x0

    const-wide/16 v28, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

    const-wide/16 v35, 0x0

    const v39, 0xfffffb

    move-object/from16 v25, v0

    invoke-static/range {v25 .. v39}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    shr-int/lit8 v0, v8, 0x3

    and-int/lit8 v22, v0, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/4 v1, 0x0

    iget-wide v2, v9, LW1/a;->b:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v0, 0x0

    move-object v11, v0

    move-object v12, v0

    const-wide/16 v16, 0x0

    move-wide/from16 v13, v16

    const/4 v0, 0x0

    move v15, v0

    const/16 v16, 0x0

    const/16 v17, 0x1

    const/16 v23, 0xc00

    const v24, 0xdffa

    move-object/from16 v0, p1

    move-object/from16 v21, p3

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, p3

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_8
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_c

    new-instance v7, LV1/R3;

    const/4 v5, 0x1

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/R3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method
