.class public abstract LV1/B1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;

.field public static final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lq2/o;

    sget-object v1, LV1/C1;->d:LV1/C1;

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v2

    const-string v3, "Liked Songs"

    invoke-direct {v0, v1, v3, v2}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/o;

    sget-object v2, LV1/C1;->e:LV1/C1;

    invoke-static {}, LG2/a;->z()Li0/f;

    move-result-object v3

    const-string v4, "Playlists"

    invoke-direct {v1, v2, v4, v3}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lq2/o;

    sget-object v3, LV1/C1;->f:LV1/C1;

    invoke-static {}, LE1/b;->H()Li0/f;

    move-result-object v4

    const-string v5, "Albums"

    invoke-direct {v2, v3, v5, v4}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/o;

    sget-object v4, LV1/C1;->g:LV1/C1;

    invoke-static {}, Lp3/d;->D()Li0/f;

    move-result-object v5

    const-string v6, "Artists"

    invoke-direct {v3, v4, v6, v5}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Lq2/o;

    sget-object v5, LV1/C1;->h:LV1/C1;

    invoke-static {}, LG2/a;->y()Li0/f;

    move-result-object v6

    const-string v7, "Downloads"

    invoke-direct {v4, v5, v7, v6}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1, v2, v3, v4}, [Lq2/o;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LV1/B1;->a:Ljava/util/List;

    new-instance v0, Lq2/i;

    const-string v1, "recent"

    const-string v2, "Recently liked"

    invoke-direct {v0, v1, v2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/i;

    const-string v2, "title"

    const-string v3, "Title"

    invoke-direct {v1, v2, v3}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lq2/i;

    const-string v3, "artist"

    const-string v4, "Artist"

    invoke-direct {v2, v3, v4}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lq2/i;

    const-string v4, "duration"

    const-string v5, "Duration"

    invoke-direct {v3, v4, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1, v2, v3}, [Lq2/i;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LV1/B1;->b:Ljava/util/List;

    return-void
.end method

.method public static final a(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V
    .locals 15

    move v4, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    const v1, 0x3d5b687a

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v4, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p4

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v4

    goto :goto_1

    :cond_1
    move-object/from16 v1, p4

    move v3, v4

    :goto_1
    and-int/lit8 v5, v4, 0x30

    if-nez v5, :cond_4

    and-int/lit8 v5, v4, 0x40

    if-nez v5, :cond_2

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_2

    :cond_2
    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_2
    if-eqz v5, :cond_3

    const/16 v5, 0x20

    goto :goto_3

    :cond_3
    const/16 v5, 0x10

    :goto_3
    or-int/2addr v3, v5

    :cond_4
    and-int/lit16 v5, v4, 0x180

    if-nez v5, :cond_7

    and-int/lit16 v5, v4, 0x200

    if-nez v5, :cond_5

    invoke-virtual/range {p1 .. p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_4

    :cond_5
    invoke-virtual/range {p1 .. p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_4
    if-eqz v5, :cond_6

    const/16 v5, 0x100

    goto :goto_5

    :cond_6
    const/16 v5, 0x80

    :goto_5
    or-int/2addr v3, v5

    :cond_7
    and-int/lit16 v3, v3, 0x93

    const/16 v5, 0x92

    if-ne v3, v5, :cond_9

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    goto :goto_9

    :cond_9
    :goto_6
    invoke-static/range {p1 .. p1}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/16 v3, 0xa4

    :goto_7
    int-to-float v3, v3

    move v9, v3

    goto :goto_8

    :cond_a
    const/16 v3, 0xc4

    goto :goto_7

    :goto_8
    const/16 v3, 0xc

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    new-instance v12, LV1/t1;

    const/4 v10, 0x0

    move-object v5, v12

    move-object/from16 v6, p4

    move-object/from16 v7, p3

    move-object/from16 v8, p2

    invoke-direct/range {v5 .. v10}, LV1/t1;-><init>(Ljava/util/List;LV1/j4;LV1/S2;FI)V

    const v5, 0x39e9c51f

    invoke-static {v5, v12, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v12

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    const v13, 0x1801b0

    const/16 v14, 0x39

    move-object v6, v11

    move-object v7, v3

    move-object v11, v12

    move-object/from16 v12, p1

    invoke-static/range {v5 .. v14}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    :goto_9
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_b

    new-instance v7, LV1/s1;

    const/4 v5, 0x1

    move-object v0, v7

    move-object/from16 v1, p4

    move-object/from16 v2, p3

    move-object/from16 v3, p2

    move v4, p0

    invoke-direct/range {v0 .. v5}, LV1/s1;-><init>(Ljava/util/List;LV1/j4;LV1/S2;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_b
    return-void
.end method

.method public static final b(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V
    .locals 20

    move/from16 v4, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v1, p3

    move-object/from16 v3, p4

    const v5, -0x3444bbaa    # -2.4545452E7f

    invoke-virtual {v0, v5}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v5, v4, 0x6

    if-nez v5, :cond_2

    and-int/lit8 v5, v4, 0x8

    if-nez v5, :cond_0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_0
    if-eqz v5, :cond_1

    const/4 v5, 0x4

    goto :goto_1

    :cond_1
    const/4 v5, 0x2

    :goto_1
    or-int/2addr v5, v4

    goto :goto_2

    :cond_2
    move v5, v4

    :goto_2
    and-int/lit8 v6, v4, 0x30

    const/16 v13, 0x20

    if-nez v6, :cond_5

    and-int/lit8 v6, v4, 0x40

    if-nez v6, :cond_3

    invoke-virtual/range {p1 .. p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_3

    :cond_3
    invoke-virtual/range {p1 .. p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    :goto_3
    if-eqz v6, :cond_4

    move v6, v13

    goto :goto_4

    :cond_4
    const/16 v6, 0x10

    :goto_4
    or-int/2addr v5, v6

    :cond_5
    and-int/lit16 v6, v4, 0x180

    if-nez v6, :cond_7

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x100

    goto :goto_5

    :cond_6
    const/16 v6, 0x80

    :goto_5
    or-int/2addr v5, v6

    :cond_7
    move v14, v5

    and-int/lit16 v5, v14, 0x93

    const/16 v6, 0x92

    if-ne v5, v6, :cond_9

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    goto/16 :goto_c

    :cond_9
    :goto_6
    iget-object v5, v1, LV1/j4;->e:Ljava/util/Map;

    const v6, 0x521c161d

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    invoke-virtual {v0, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v15, LJ/l;->a:LJ/W;

    if-nez v5, :cond_a

    if-ne v6, v15, :cond_b

    :cond_a
    iget-object v5, v1, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v5}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-static {v5}, Lcom/ar/music/app/data/ModelsKt;->albumsFromTracks(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v6

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    move-object v12, v6

    check-cast v12, Ljava/util/List;

    const/4 v11, 0x0

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v5

    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v6

    const/4 v10, 0x1

    if-ne v6, v10, :cond_c

    const-string v6, "album"

    goto :goto_7

    :cond_c
    const-string v6, "albums"

    :goto_7
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " saved "

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v6, 0x521c343b

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    and-int/lit8 v9, v14, 0x70

    if-eq v9, v13, :cond_e

    and-int/lit8 v6, v14, 0x40

    if-eqz v6, :cond_d

    invoke-virtual/range {p1 .. p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_d

    goto :goto_8

    :cond_d
    move v6, v11

    goto :goto_9

    :cond_e
    :goto_8
    move v6, v10

    :goto_9
    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_f

    if-ne v7, v15, :cond_10

    :cond_f
    new-instance v7, LV1/c1;

    const/4 v6, 0x7

    invoke-direct {v7, v2, v6}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object/from16 v16, v7

    check-cast v16, LD2/a;

    invoke-virtual {v0, v11}, LJ/p;->q(Z)V

    const/4 v7, 0x0

    const-string v8, "Browse new releases"

    const-string v6, "Albums you keep"

    const/16 v17, 0xc30

    const/16 v18, 0x4

    move/from16 v19, v9

    move-object/from16 v9, v16

    move/from16 v16, v10

    move-object/from16 v10, p1

    move/from16 v11, v17

    move-object/from16 v17, v12

    move/from16 v12, v18

    invoke-static/range {v5 .. v12}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-interface/range {p4 .. p4}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_16

    const v5, -0xe9491f9

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    const v5, 0x521c57db

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    move/from16 v5, v19

    if-eq v5, v13, :cond_12

    and-int/lit8 v5, v14, 0x40

    if-eqz v5, :cond_11

    invoke-virtual/range {p1 .. p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_11

    goto :goto_a

    :cond_11
    const/4 v11, 0x0

    goto :goto_b

    :cond_12
    :goto_a
    move/from16 v11, v16

    :goto_b
    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v11, :cond_13

    if-ne v5, v15, :cond_14

    :cond_13
    new-instance v5, LV1/c1;

    const/16 v6, 0x8

    invoke-direct {v5, v2, v6}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object v9, v5

    check-cast v9, LD2/a;

    const/4 v15, 0x0

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    invoke-static {}, LE1/b;->H()Li0/f;

    move-result-object v10

    const/4 v7, 0x0

    const-string v8, "Find an album"

    const-string v5, "No saved albums yet"

    const-string v6, "Open any album and tap Save to keep it in your library for a quick return."

    const/16 v12, 0xc36

    const/4 v13, 0x4

    move-object/from16 v11, p1

    invoke-static/range {v5 .. v13}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    invoke-interface/range {v17 .. v17}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_15

    sget-object v5, LV/n;->a:LV/n;

    const/16 v6, 0x18

    int-to-float v6, v6

    invoke-static {v5, v6}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v0, v5}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v5, "From your recent listening"

    const-string v6, "Albums in your catalogue"

    const/4 v7, 0x0

    const/16 v11, 0x36

    const/16 v12, 0x1c

    move-object/from16 v10, p1

    invoke-static/range {v5 .. v12}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    const/16 v5, 0x8

    move-object/from16 v6, v17

    invoke-static {v6, v5}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v5

    shl-int/lit8 v6, v14, 0x3

    and-int/lit8 v7, v6, 0x70

    or-int/lit16 v7, v7, 0x240

    and-int/lit16 v6, v6, 0x380

    or-int/2addr v6, v7

    invoke-static {v6, v0, v2, v1, v5}, LV1/B1;->a(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    :cond_15
    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    goto :goto_c

    :cond_16
    const/4 v15, 0x0

    const v5, -0xe8c82e6

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    shr-int/lit8 v5, v14, 0x6

    and-int/lit8 v5, v5, 0xe

    or-int/lit8 v5, v5, 0x40

    shl-int/lit8 v6, v14, 0x3

    and-int/lit8 v7, v6, 0x70

    or-int/2addr v5, v7

    or-int/lit16 v5, v5, 0x200

    and-int/lit16 v6, v6, 0x380

    or-int/2addr v5, v6

    invoke-static {v5, v0, v2, v1, v3}, LV1/B1;->a(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    :goto_c
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_17

    new-instance v7, LV1/s1;

    const/4 v5, 0x3

    move-object v0, v7

    move-object/from16 v1, p3

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    move/from16 v4, p0

    invoke-direct/range {v0 .. v5}, LV1/s1;-><init>(LV1/j4;LV1/S2;Ljava/util/List;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_17
    return-void
.end method

.method public static final c(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V
    .locals 19

    move/from16 v4, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v1, p3

    move-object/from16 v3, p4

    const v5, 0x6ee4c64a

    invoke-virtual {v0, v5}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v5, v4, 0x6

    if-nez v5, :cond_2

    and-int/lit8 v5, v4, 0x8

    if-nez v5, :cond_0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_0
    if-eqz v5, :cond_1

    const/4 v5, 0x4

    goto :goto_1

    :cond_1
    const/4 v5, 0x2

    :goto_1
    or-int/2addr v5, v4

    goto :goto_2

    :cond_2
    move v5, v4

    :goto_2
    and-int/lit8 v6, v4, 0x30

    if-nez v6, :cond_5

    and-int/lit8 v6, v4, 0x40

    if-nez v6, :cond_3

    invoke-virtual/range {p1 .. p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_3

    :cond_3
    invoke-virtual/range {p1 .. p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    :goto_3
    if-eqz v6, :cond_4

    const/16 v6, 0x20

    goto :goto_4

    :cond_4
    const/16 v6, 0x10

    :goto_4
    or-int/2addr v5, v6

    :cond_5
    and-int/lit16 v6, v4, 0x180

    if-nez v6, :cond_7

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x100

    goto :goto_5

    :cond_6
    const/16 v6, 0x80

    :goto_5
    or-int/2addr v5, v6

    :cond_7
    and-int/lit16 v5, v5, 0x93

    const/16 v6, 0x92

    if-ne v5, v6, :cond_9

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v5

    if-nez v5, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    goto/16 :goto_8

    :cond_9
    :goto_6
    iget-object v5, v1, LV1/j4;->e:Ljava/util/Map;

    const v6, -0x7ffd0622

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    invoke-virtual {v0, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_a

    sget-object v5, LJ/l;->a:LJ/W;

    if-ne v6, v5, :cond_b

    :cond_a
    iget-object v5, v1, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v5}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-static {v5}, Lcom/ar/music/app/data/ModelsKt;->artistsFromTracks(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v6

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    move-object v15, v6

    check-cast v15, Ljava/util/List;

    const/4 v14, 0x0

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    invoke-interface/range {p4 .. p4}, Ljava/util/List;->size()I

    move-result v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " following"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v6, "Artists you follow"

    const/4 v7, 0x0

    const/16 v11, 0x30

    const/16 v12, 0x1c

    move-object/from16 v10, p1

    invoke-static/range {v5 .. v12}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-interface/range {p4 .. p4}, Ljava/util/List;->isEmpty()Z

    move-result v5

    sget-object v13, LV/n;->a:LV/n;

    const/16 v12, 0xa

    if-eqz v5, :cond_c

    const v5, -0x7fa0e257

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v13, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v5

    const/16 v6, 0x1a

    int-to-float v6, v6

    sget-object v10, LV1/E0;->a:LR/a;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v7, 0x0

    const v16, 0x30036

    const/16 v17, 0x1c

    move-object/from16 v11, p1

    move/from16 v12, v16

    move-object/from16 v18, v13

    move/from16 v13, v17

    invoke-static/range {v5 .. v13}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    goto :goto_7

    :cond_c
    move-object/from16 v18, v13

    const v5, -0x7f940dac

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    const/16 v13, 0xa

    int-to-float v5, v13

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v6

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v7

    new-instance v5, LV1/K0;

    const/4 v8, 0x2

    invoke-direct {v5, v3, v1, v2, v8}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v8, 0x4b608e21    # 1.4716449E7f

    invoke-static {v8, v5, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v11

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    const v16, 0x1801b0

    const/16 v17, 0x39

    move-object/from16 v12, p1

    move/from16 v13, v16

    move v3, v14

    move/from16 v14, v17

    invoke-static/range {v5 .. v14}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    invoke-virtual {v0, v3}, LJ/p;->q(Z)V

    :goto_7
    invoke-interface {v15}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_d

    const/16 v3, 0x18

    int-to-float v3, v3

    move-object/from16 v5, v18

    invoke-static {v5, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v0, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v5, "More to discover"

    const-string v6, "Artists in the catalog"

    const/4 v7, 0x0

    const/16 v11, 0x36

    const/16 v12, 0x1c

    move-object/from16 v10, p1

    invoke-static/range {v5 .. v12}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    const/16 v3, 0xa

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v6

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v7

    new-instance v3, LV1/K0;

    const/4 v5, 0x3

    invoke-direct {v3, v15, v1, v2, v5}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v5, -0x62f8984d

    invoke-static {v5, v3, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v11

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    const v13, 0x1801b0

    const/16 v14, 0x39

    move-object/from16 v12, p1

    invoke-static/range {v5 .. v14}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    :cond_d
    :goto_8
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_e

    new-instance v7, LV1/s1;

    const/4 v5, 0x0

    move-object v0, v7

    move-object/from16 v1, p3

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    move/from16 v4, p0

    invoke-direct/range {v0 .. v5}, LV1/s1;-><init>(LV1/j4;LV1/S2;Ljava/util/List;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static final d(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 29

    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v6, p2

    move/from16 v5, p3

    const v1, -0x613069e3

    invoke-virtual {v6, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v5, 0x6

    if-nez v1, :cond_2

    and-int/lit8 v1, v5, 0x8

    if-nez v1, :cond_0

    invoke-virtual {v6, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_0

    :cond_0
    invoke-virtual {v6, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_0
    if-eqz v1, :cond_1

    const/4 v1, 0x4

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    :goto_1
    or-int/2addr v1, v5

    goto :goto_2

    :cond_2
    move v1, v5

    :goto_2
    and-int/lit8 v2, v5, 0x30

    const/16 v4, 0x20

    if-nez v2, :cond_5

    and-int/lit8 v2, v5, 0x40

    if-nez v2, :cond_3

    invoke-virtual {v6, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_3

    :cond_3
    invoke-virtual {v6, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_3
    if-eqz v2, :cond_4

    move v2, v4

    goto :goto_4

    :cond_4
    const/16 v2, 0x10

    :goto_4
    or-int/2addr v1, v2

    :cond_5
    move/from16 v17, v1

    and-int/lit8 v1, v17, 0x13

    const/16 v2, 0x12

    if-ne v1, v2, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_6

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    :goto_5
    move-object/from16 v28, v6

    move v6, v5

    move-object/from16 v5, v28

    goto/16 :goto_d

    :cond_7
    :goto_6
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v6, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v18, v1

    check-cast v18, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v6, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v19, v1

    check-cast v19, LW1/b;

    iget-object v1, v0, LV1/j4;->g:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const-wide/16 v8, 0x0

    move-wide v11, v8

    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v3}, Lcom/ar/music/app/data/DownloadRecord;->getSizeBytes()J

    move-result-wide v8

    add-long/2addr v11, v8

    goto :goto_7

    :cond_8
    sget-object v3, LV/n;->a:LV/n;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v14

    const/16 v8, 0x1c

    int-to-float v15, v8

    const/16 v8, 0x14

    int-to-float v8, v8

    new-instance v13, Lt/Z;

    invoke-direct {v13, v8, v8, v8, v8}, Lt/Z;-><init>(FFFF)V

    new-instance v10, LV1/u1;

    move-object v8, v10

    move-object/from16 v9, v18

    move-object v2, v10

    move-object v10, v1

    move-object/from16 v16, v13

    move-object/from16 v13, v19

    invoke-direct/range {v8 .. v13}, LV1/u1;-><init>(LW1/a;Ljava/util/List;JLW1/b;)V

    const v8, 0x504910ae

    invoke-static {v8, v2, v6}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v13

    const/4 v11, 0x0

    const/4 v12, 0x0

    const v2, 0x301b6

    const/16 v21, 0x18

    move-object v8, v14

    move v9, v15

    move-object/from16 v10, v16

    move-object/from16 v14, p2

    move v15, v2

    move/from16 v16, v21

    invoke-static/range {v8 .. v16}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/16 v2, 0xe

    int-to-float v2, v2

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v6, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    sget-object v15, LJ/l;->a:LJ/W;

    const/4 v14, 0x1

    const/4 v13, 0x0

    if-eqz v2, :cond_d

    const v1, -0x674d8f04

    invoke-virtual {v6, v1}, LJ/p;->V(I)V

    const v1, -0x34e15ba4    # -1.0396764E7f

    invoke-virtual {v6, v1}, LJ/p;->V(I)V

    and-int/lit8 v1, v17, 0x70

    if-eq v1, v4, :cond_a

    and-int/lit8 v1, v17, 0x40

    if-eqz v1, :cond_9

    invoke-virtual {v6, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    goto :goto_8

    :cond_9
    move v14, v13

    :cond_a
    :goto_8
    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v14, :cond_b

    if-ne v1, v15, :cond_c

    :cond_b
    new-instance v1, LV1/c1;

    const/4 v2, 0x5

    invoke-direct {v1, v7, v2}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v6, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object v12, v1

    check-cast v12, LD2/a;

    invoke-virtual {v6, v13}, LJ/p;->q(Z)V

    invoke-static {}, LG2/a;->y()Li0/f;

    move-result-object v1

    const/4 v10, 0x0

    const-string v11, "Find music to download"

    const-string v8, "No downloads yet"

    const-string v9, "Open the menu on any song and choose Download high quality to keep it offline."

    const/16 v15, 0xc36

    const/16 v16, 0x4

    move v2, v13

    move-object v13, v1

    move-object/from16 v14, p2

    invoke-static/range {v8 .. v16}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    invoke-virtual {v6, v2}, LJ/p;->q(Z)V

    goto/16 :goto_5

    :cond_d
    move v2, v13

    const v8, -0x6747a539

    invoke-virtual {v6, v8}, LJ/p;->V(I)V

    const/16 v8, 0xa

    int-to-float v8, v8

    invoke-static {v8}, Lt/i;->h(F)Lt/f;

    move-result-object v8

    sget-object v9, LV/b;->p:LV/g;

    const/4 v10, 0x6

    invoke-static {v8, v9, v6, v10}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v8

    iget v9, v6, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v6, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v11

    sget-object v12, Lu0/k;->c:Lu0/j;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v13, v6, LJ/p;->O:Z

    if-eqz v13, :cond_e

    invoke-virtual {v6, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_9

    :cond_e
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_9
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v6, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->e:Lu0/h;

    invoke-static {v8, v6, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v6, LJ/p;->O:Z

    if-nez v10, :cond_f

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v10, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_10

    :cond_f
    invoke-static {v9, v6, v9, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_10
    sget-object v8, Lu0/j;->d:Lu0/h;

    invoke-static {v8, v6, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v8, 0x9c648ae

    invoke-virtual {v6, v8}, LJ/p;->V(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v21

    :goto_a
    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_15

    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v8}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v1

    iget-object v9, v0, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v9, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Lcom/ar/music/app/data/Track;

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v3, v10}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v22

    const v1, -0x5634af39

    invoke-virtual {v6, v1}, LJ/p;->V(I)V

    invoke-virtual {v6, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    and-int/lit8 v11, v17, 0x70

    if-eq v11, v4, :cond_12

    and-int/lit8 v11, v17, 0x40

    if-eqz v11, :cond_11

    invoke-virtual {v6, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_11

    goto :goto_b

    :cond_11
    move v13, v2

    goto :goto_c

    :cond_12
    :goto_b
    move v13, v14

    :goto_c
    or-int/2addr v1, v13

    invoke-virtual {v6, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v1, v11

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v1, :cond_13

    if-ne v11, v15, :cond_14

    :cond_13
    new-instance v11, LV1/P0;

    invoke-direct {v11, v9, v7, v8}, LV1/P0;-><init>(Lcom/ar/music/app/data/Track;LV1/S2;Lcom/ar/music/app/data/DownloadRecord;)V

    invoke-virtual {v6, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object/from16 v26, v11

    check-cast v26, LD2/a;

    invoke-virtual {v6, v2}, LJ/p;->q(Z)V

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v23, 0x0

    const/16 v27, 0x7

    invoke-static/range {v22 .. v27}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v11

    const/16 v1, 0x16

    int-to-float v12, v1

    const/16 v1, 0xc

    int-to-float v1, v1

    new-instance v13, Lt/Z;

    invoke-direct {v13, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    const/4 v1, 0x5

    int-to-float v1, v1

    new-instance v10, LV1/O0;

    move/from16 v16, v1

    move-object v1, v10

    const/high16 v20, 0x3f800000    # 1.0f

    move-object v2, v9

    move-object/from16 v22, v3

    move-object/from16 v3, v18

    move/from16 v23, v4

    move-object/from16 v4, p1

    move v9, v5

    move-object v5, v8

    move-object v8, v6

    move-object/from16 v6, v19

    invoke-direct/range {v1 .. v6}, LV1/O0;-><init>(Lcom/ar/music/app/data/Track;LW1/a;LV1/S2;Lcom/ar/music/app/data/DownloadRecord;LW1/b;)V

    const v1, 0x5f483c3e

    invoke-static {v1, v10, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v1

    const/16 v2, 0x10

    const/4 v3, 0x0

    const v4, 0x30db0

    move-object v5, v8

    move-object v8, v11

    move v6, v9

    move v9, v12

    move-object v10, v13

    move/from16 v11, v16

    move v12, v3

    move-object v13, v1

    move v1, v14

    move-object/from16 v14, p2

    move-object v3, v15

    move v15, v4

    move/from16 v16, v2

    invoke-static/range {v8 .. v16}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    move v14, v1

    move-object v15, v3

    move-object/from16 v3, v22

    move/from16 v4, v23

    const/4 v2, 0x0

    move/from16 v28, v6

    move-object v6, v5

    move/from16 v5, v28

    goto/16 :goto_a

    :cond_15
    move v1, v14

    move-object/from16 v28, v6

    move v6, v5

    move-object/from16 v5, v28

    invoke-virtual {v5, v2}, LJ/p;->q(Z)V

    invoke-virtual {v5, v1}, LJ/p;->q(Z)V

    invoke-virtual {v5, v2}, LJ/p;->q(Z)V

    :goto_d
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_16

    new-instance v2, LV1/g;

    const/4 v3, 0x6

    invoke-direct {v2, v0, v7, v6, v3}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v2, v1, LJ/s0;->d:LD2/e;

    :cond_16
    return-void
.end method

.method public static final e(LV1/j4;LV1/S2;Lt/Z;LJ/p;I)V
    .locals 63

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p3

    move/from16 v15, p4

    const-string v4, "state"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "vm"

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v4, -0x258cf1eb

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v15, 0x6

    if-nez v4, :cond_2

    and-int/lit8 v4, v15, 0x8

    if-nez v4, :cond_0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    :goto_0
    if-eqz v4, :cond_1

    const/4 v4, 0x4

    goto :goto_1

    :cond_1
    const/4 v4, 0x2

    :goto_1
    or-int/2addr v4, v15

    goto :goto_2

    :cond_2
    move v4, v15

    :goto_2
    and-int/lit8 v5, v15, 0x30

    if-nez v5, :cond_5

    and-int/lit8 v5, v15, 0x40

    if-nez v5, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_3

    :cond_3
    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_3
    if-eqz v5, :cond_4

    const/16 v5, 0x20

    goto :goto_4

    :cond_4
    const/16 v5, 0x10

    :goto_4
    or-int/2addr v4, v5

    :cond_5
    and-int/lit16 v5, v15, 0x180

    if-nez v5, :cond_7

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x100

    goto :goto_5

    :cond_6
    const/16 v5, 0x80

    :goto_5
    or-int/2addr v4, v5

    :cond_7
    move v11, v4

    and-int/lit16 v4, v11, 0x93

    const/16 v5, 0x92

    if-ne v4, v5, :cond_9

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_24

    :cond_9
    :goto_6
    sget-object v4, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v10, v4

    check-cast v10, LW1/a;

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    move-object v9, v4

    check-cast v9, LW1/b;

    iget-object v4, v1, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v4}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v5

    invoke-virtual {v4}, Lcom/ar/music/app/data/LibrarySnapshot;->getSavedAlbumIds()Ljava/util/List;

    move-result-object v7

    const v8, 0x58b1602

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    invoke-virtual {v0, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    iget-object v8, v1, LV1/j4;->e:Ljava/util/Map;

    invoke-virtual {v0, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v7, v7, v16

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    sget-object v15, LJ/l;->a:LJ/W;

    if-nez v7, :cond_a

    if-ne v13, v15, :cond_d

    :cond_a
    invoke-interface {v8}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v7

    invoke-static {v7}, Lcom/ar/music/app/data/ModelsKt;->albumsFromTracks(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v7

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_b
    :goto_7
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_c

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    move-object/from16 v18, v14

    check-cast v18, Lcom/ar/music/app/data/Album;

    invoke-virtual {v4}, Lcom/ar/music/app/data/LibrarySnapshot;->getSavedAlbumIds()Ljava/util/List;

    move-result-object v12

    invoke-virtual/range {v18 .. v18}, Lcom/ar/music/app/data/Album;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v12, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_b

    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_c
    invoke-virtual {v0, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v13, Ljava/util/List;

    const/4 v14, 0x0

    invoke-virtual {v0, v14}, LJ/p;->q(Z)V

    invoke-virtual {v4}, Lcom/ar/music/app/data/LibrarySnapshot;->getFollowedArtistIds()Ljava/util/List;

    move-result-object v6

    const v7, 0x58b2e6b

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    invoke-virtual {v0, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v0, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v6, v7

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v6, :cond_e

    if-ne v7, v15, :cond_11

    :cond_e
    invoke-interface {v8}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v6

    invoke-static {v6}, Lcom/ar/music/app/data/ModelsKt;->artistsFromTracks(Ljava/util/Collection;)Ljava/util/List;

    move-result-object v6

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_10

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v12, v8

    check-cast v12, Lcom/ar/music/app/data/Artist;

    invoke-virtual {v4}, Lcom/ar/music/app/data/LibrarySnapshot;->getFollowedArtistIds()Ljava/util/List;

    move-result-object v14

    invoke-virtual {v12}, Lcom/ar/music/app/data/Artist;->getId()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v14, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_f

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_f
    const/4 v14, 0x0

    goto :goto_8

    :cond_10
    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object v14, v7

    check-cast v14, Ljava/util/List;

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    sget-object v4, LV1/C1;->d:LV1/C1;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v6, Lq2/i;

    invoke-direct {v6, v4, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v4, LV1/C1;->e:LV1/C1;

    iget-object v5, v1, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v7, Lq2/i;

    invoke-direct {v7, v4, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v4, LV1/C1;->f:LV1/C1;

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v8, Lq2/i;

    invoke-direct {v8, v4, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v4, LV1/C1;->g:LV1/C1;

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v12, Lq2/i;

    invoke-direct {v12, v4, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v4, LV1/C1;->h:LV1/C1;

    iget-object v5, v1, LV1/j4;->g:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    move-object/from16 v21, v9

    new-instance v9, Lq2/i;

    invoke-direct {v9, v4, v5}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v6, v7, v8, v12, v9}, [Lq2/i;

    move-result-object v4

    invoke-static {v4}, Lr2/x;->o([Lq2/i;)Ljava/util/Map;

    move-result-object v12

    sget-object v9, LV/n;->a:LV/n;

    invoke-static/range {p3 .. p3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v4

    sget-object v5, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v5, v4}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v4

    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/a;->m(LV/q;Lt/Z;)LV/q;

    move-result-object v4

    invoke-static/range {p3 .. p3}, LV1/C0;->w(LJ/p;)Z

    move-result v5

    if-eqz v5, :cond_12

    const/16 v5, 0x10

    int-to-float v5, v5

    goto :goto_9

    :cond_12
    const/16 v5, 0x20

    int-to-float v6, v5

    move v5, v6

    :goto_9
    const/16 v6, 0x16

    int-to-float v6, v6

    invoke-static {v4, v5, v6}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v4

    sget-object v5, Lt/i;->c:Lt/c;

    sget-object v6, LV/b;->p:LV/g;

    const/4 v7, 0x0

    invoke-static {v5, v6, v0, v7}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-eqz v3, :cond_13

    invoke-virtual {v0, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_13
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_a
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->g:Lu0/h;

    move-object/from16 v20, v5

    iget-boolean v5, v0, LJ/p;->O:Z

    if-nez v5, :cond_14

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v22, v8

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v5, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_15

    goto :goto_b

    :cond_14
    move-object/from16 v22, v8

    :goto_b
    invoke-static {v6, v0, v6, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    sget-object v8, Lu0/j;->d:Lu0/h;

    invoke-static {v8, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v9, v4}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v23

    new-instance v4, LV1/w1;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v5}, LV1/w1;-><init>(LV1/S2;I)V

    const v5, -0x7bcbed9e

    invoke-static {v5, v4, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v24

    const-string v5, "Your "

    const-string v6, "library."

    const-string v4, "Everything you keep"

    const/16 v25, 0x6db6

    const/16 v26, 0x0

    move-object/from16 v29, v20

    move-object/from16 v30, v7

    move-object/from16 v7, v23

    move-object/from16 v32, v8

    move-object/from16 v31, v22

    move-object/from16 v8, v24

    move-object/from16 v20, v13

    move-object/from16 v13, v21

    move-object/from16 v21, v14

    move-object v14, v9

    move-object/from16 v9, p3

    move-object/from16 v22, v12

    move-object v12, v10

    move/from16 v10, v25

    move/from16 v33, v11

    move/from16 v11, v26

    invoke-static/range {v4 .. v11}, LV1/C0;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;LD2/e;LJ/p;II)V

    const/16 v4, 0x12

    int-to-float v4, v4

    invoke-static {v14, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v0, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {p3 .. p3}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v4

    invoke-static {v14, v4}, Ld1/d;->l(LV/q;Lp/C0;)LV/q;

    move-result-object v4

    const/4 v11, 0x2

    int-to-float v5, v11

    const/4 v6, 0x0

    const/4 v10, 0x1

    invoke-static {v4, v6, v5, v10}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v4

    const/16 v5, 0x8

    int-to-float v5, v5

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v5

    sget-object v6, LV/b;->m:LV/h;

    const/4 v7, 0x6

    invoke-static {v5, v6, v0, v7}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v8, v0, LJ/p;->O:Z

    if-eqz v8, :cond_16

    move-object/from16 v8, v31

    invoke-virtual {v0, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_c

    :cond_16
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_c
    invoke-static {v3, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v29

    invoke-static {v3, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_17

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_18

    :cond_17
    move-object/from16 v3, v30

    goto :goto_e

    :cond_18
    :goto_d
    move-object/from16 v3, v32

    goto :goto_f

    :goto_e
    invoke-static {v6, v0, v6, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_d

    :goto_f
    invoke-static {v3, v0, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v3, -0x22c22cee

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    sget-object v3, LV1/B1;->a:Ljava/util/List;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    iget-object v5, v1, LV1/j4;->m:LV1/C1;

    if-eqz v4, :cond_2d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lq2/o;

    iget-object v6, v4, Lq2/o;->d:Ljava/lang/Object;

    move-object v9, v6

    check-cast v9, LV1/C1;

    iget-object v6, v4, Lq2/o;->e:Ljava/lang/Object;

    move-object/from16 v24, v6

    check-cast v24, Ljava/lang/String;

    iget-object v4, v4, Lq2/o;->f:Ljava/lang/Object;

    check-cast v4, Li0/f;

    if-ne v5, v9, :cond_19

    move/from16 v29, v10

    goto :goto_11

    :cond_19
    const/16 v29, 0x0

    :goto_11
    sget-object v5, Lx/e;->a:Lx/d;

    invoke-static {v14, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v6

    if-eqz v29, :cond_1a

    iget-wide v7, v12, LW1/a;->b:J

    goto :goto_13

    :cond_1a
    iget-boolean v7, v12, LW1/a;->a:Z

    if-eqz v7, :cond_1b

    sget-wide v7, Lc0/u;->d:J

    const v11, 0x3d75c28f    # 0.06f

    :goto_12
    invoke-static {v11, v7, v8}, Lc0/u;->c(FJ)J

    move-result-wide v7

    goto :goto_13

    :cond_1b
    sget-wide v7, Lc0/u;->d:J

    const v11, 0x3f147ae1    # 0.58f

    goto :goto_12

    :goto_13
    sget-object v11, Lc0/p;->a:LI0/E;

    invoke-static {v6, v7, v8, v11}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v6

    int-to-float v7, v10

    if-eqz v29, :cond_1c

    sget-wide v25, Lc0/u;->g:J

    move-wide/from16 v10, v25

    goto :goto_14

    :cond_1c
    iget-wide v10, v12, LW1/a;->f:J

    :goto_14
    invoke-static {v6, v7, v10, v11, v5}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v34

    const v5, 0x12c7d749

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    and-int/lit8 v5, v33, 0x70

    const/16 v11, 0x20

    if-eq v5, v11, :cond_1e

    and-int/lit8 v5, v33, 0x40

    if-eqz v5, :cond_1d

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1d

    goto :goto_15

    :cond_1d
    const/4 v5, 0x0

    goto :goto_16

    :cond_1e
    :goto_15
    const/4 v5, 0x1

    :goto_16
    invoke-virtual {v0, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_1f

    if-ne v6, v15, :cond_20

    :cond_1f
    new-instance v6, LV1/Y0;

    const/4 v5, 0x2

    invoke-direct {v6, v2, v9, v5}, LV1/Y0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_20
    move-object/from16 v38, v6

    check-cast v38, LD2/a;

    const/4 v10, 0x0

    invoke-virtual {v0, v10}, LJ/p;->q(Z)V

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v35, 0x0

    const/16 v39, 0x7

    invoke-static/range {v34 .. v39}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v5

    const/16 v6, 0xe

    int-to-float v6, v6

    const/16 v7, 0x9

    int-to-float v7, v7

    invoke-static {v5, v6, v7}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v5

    sget-object v6, LV/b;->n:LV/h;

    const/4 v7, 0x7

    int-to-float v7, v7

    invoke-static {v7}, Lt/i;->h(F)Lt/f;

    move-result-object v7

    const/16 v8, 0x36

    invoke-static {v7, v6, v0, v8}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v6

    iget v7, v0, LJ/p;->P:I

    invoke-virtual/range {p3 .. p3}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v0, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v18, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p3 .. p3}, LJ/p;->Z()V

    iget-boolean v11, v0, LJ/p;->O:Z

    if-eqz v11, :cond_21

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_17

    :cond_21
    invoke-virtual/range {p3 .. p3}, LJ/p;->i0()V

    :goto_17
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v0, LJ/p;->O:Z

    if-nez v8, :cond_22

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_23

    :cond_22
    invoke-static {v7, v0, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_23
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const-wide v30, 0xff141416L

    if-eqz v29, :cond_25

    iget-boolean v5, v12, LW1/a;->a:Z

    if-eqz v5, :cond_24

    invoke-static/range {v30 .. v31}, Lc0/p;->d(J)J

    move-result-wide v5

    :goto_18
    move-wide v7, v5

    goto :goto_19

    :cond_24
    sget-wide v5, Lc0/u;->d:J

    goto :goto_18

    :cond_25
    iget-wide v5, v12, LW1/a;->c:J

    goto :goto_18

    :goto_19
    const/16 v5, 0xf

    int-to-float v5, v5

    invoke-static {v14, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v6

    const/16 v10, 0x1b0

    const/4 v5, 0x0

    move-object v11, v9

    move-object/from16 v9, p3

    const/16 v18, 0x0

    invoke-static/range {v4 .. v10}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    iget-object v4, v13, LW1/b;->l:LD0/J;

    const-wide/high16 v5, 0x4029000000000000L    # 12.5

    invoke-static {v5, v6}, Lp3/l;->L(D)J

    move-result-wide v43

    if-eqz v29, :cond_26

    sget-object v5, LI0/y;->j:LI0/y;

    :goto_1a
    move-object/from16 v45, v5

    goto :goto_1b

    :cond_26
    sget-object v5, LI0/y;->i:LI0/y;

    goto :goto_1a

    :goto_1b
    const/16 v52, 0x0

    const/16 v53, 0x0

    const-wide/16 v41, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const-wide/16 v48, 0x0

    const-wide/16 v50, 0x0

    const v54, 0xfffff9

    move-object/from16 v40, v4

    invoke-static/range {v40 .. v54}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v25

    if-eqz v29, :cond_28

    iget-boolean v4, v12, LW1/a;->a:Z

    if-eqz v4, :cond_27

    invoke-static/range {v30 .. v31}, Lc0/p;->d(J)J

    move-result-wide v4

    :goto_1c
    move-wide v6, v4

    goto :goto_1d

    :cond_27
    sget-wide v4, Lc0/u;->d:J

    goto :goto_1c

    :cond_28
    iget-wide v4, v12, LW1/a;->c:J

    goto :goto_1c

    :goto_1d
    const/16 v23, 0x0

    const/16 v26, 0x0

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x0

    move-object/from16 v55, v11

    const/16 v17, 0x2

    const/16 v19, 0x20

    move-object v11, v4

    move-object/from16 v56, v12

    move-object/from16 v57, v22

    move-object v12, v4

    const-wide/16 v27, 0x0

    move-object/from16 v58, v13

    move-object/from16 v61, v14

    move/from16 v4, v18

    move-object/from16 v59, v20

    move-object/from16 v60, v21

    move-wide/from16 v13, v27

    const/16 v16, 0x0

    move-object/from16 v62, v15

    move-object/from16 v15, v16

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0xfffa

    move-object/from16 v4, v24

    move-object/from16 v24, v25

    move-object/from16 v25, p3

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v4, v55

    move-object/from16 v6, v57

    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    if-eqz v4, :cond_29

    invoke-virtual {v4}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_2a

    :cond_29
    const-string v4, ""

    :cond_2a
    const-wide/high16 v7, 0x4023000000000000L    # 9.5

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v12

    const-wide v7, 0x3fc999999999999aL    # 0.2

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v17

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v7, v58

    iget-object v9, v7, LW1/b;->e:LD0/J;

    const-wide/16 v10, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const-wide/16 v19, 0x0

    const v23, 0xffff7d

    invoke-static/range {v9 .. v23}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    if-eqz v29, :cond_2c

    move-object/from16 v15, v56

    iget-boolean v5, v15, LW1/a;->a:Z

    if-eqz v5, :cond_2b

    invoke-static/range {v30 .. v31}, Lc0/p;->d(J)J

    move-result-wide v8

    const v5, 0x3f19999a    # 0.6f

    :goto_1e
    invoke-static {v5, v8, v9}, Lc0/u;->c(FJ)J

    move-result-wide v8

    :goto_1f
    move-wide/from16 v29, v8

    goto :goto_20

    :cond_2b
    sget-wide v8, Lc0/u;->d:J

    const v5, 0x3f266666    # 0.65f

    goto :goto_1e

    :cond_2c
    move-object/from16 v15, v56

    iget-wide v8, v15, LW1/a;->d:J

    goto :goto_1f

    :goto_20
    const/16 v23, 0x0

    const/16 v26, 0x0

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v31, v15

    move-object/from16 v15, v16

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const v28, 0xfffa

    move-object/from16 v34, v6

    move-object/from16 v32, v7

    move-wide/from16 v6, v29

    move-object/from16 v25, p3

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v4, 0x1

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    move v10, v4

    move-object/from16 v12, v31

    move-object/from16 v13, v32

    move-object/from16 v22, v34

    move-object/from16 v20, v59

    move-object/from16 v21, v60

    move-object/from16 v14, v61

    move-object/from16 v15, v62

    const/4 v11, 0x2

    goto/16 :goto_10

    :cond_2d
    move v4, v10

    move-object/from16 v61, v14

    move-object/from16 v62, v15

    move-object/from16 v59, v20

    move-object/from16 v60, v21

    const/4 v6, 0x0

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    const/16 v3, 0x14

    int-to-float v3, v3

    move-object/from16 v7, v61

    invoke-static {v7, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v0, v3}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eqz v3, :cond_32

    if-eq v3, v4, :cond_31

    const/4 v5, 0x2

    if-eq v3, v5, :cond_30

    const/4 v5, 0x3

    if-eq v3, v5, :cond_2f

    const/4 v5, 0x4

    if-ne v3, v5, :cond_2e

    const v3, -0xa18aff7

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    and-int/lit8 v3, v33, 0xe

    or-int/lit8 v3, v3, 0x48

    and-int/lit8 v5, v33, 0x70

    or-int/2addr v3, v5

    invoke-static {v1, v2, v0, v3}, LV1/B1;->d(LV1/j4;LV1/S2;LJ/p;I)V

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    goto :goto_21

    :cond_2e
    const v1, -0xa18d47f

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_2f
    const v3, -0xa18b86f

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    and-int/lit8 v3, v33, 0xe

    or-int/lit8 v3, v3, 0x48

    and-int/lit8 v5, v33, 0x70

    or-int/2addr v3, v5

    move-object/from16 v5, v60

    invoke-static {v3, v0, v2, v1, v5}, LV1/B1;->c(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    goto :goto_21

    :cond_30
    const v3, -0xa18c052

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    and-int/lit8 v3, v33, 0xe

    or-int/lit8 v3, v3, 0x48

    and-int/lit8 v5, v33, 0x70

    or-int/2addr v3, v5

    move-object/from16 v13, v59

    invoke-static {v3, v0, v2, v1, v13}, LV1/B1;->b(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    goto :goto_21

    :cond_31
    const v3, -0xa18c777

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    and-int/lit8 v3, v33, 0xe

    or-int/lit8 v3, v3, 0x48

    and-int/lit8 v5, v33, 0x70

    or-int/2addr v3, v5

    invoke-static {v1, v2, v0, v3}, LV1/B1;->i(LV1/j4;LV1/S2;LJ/p;I)V

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    goto :goto_21

    :cond_32
    const v3, -0xa18ce7b

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    and-int/lit8 v3, v33, 0xe

    or-int/lit8 v3, v3, 0x48

    and-int/lit8 v5, v33, 0x70

    or-int/2addr v3, v5

    invoke-static {v1, v2, v0, v3}, LV1/B1;->g(LV1/j4;LV1/S2;LJ/p;I)V

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    :goto_21
    const v3, -0xa18a715

    invoke-virtual {v0, v3}, LJ/p;->V(I)V

    and-int/lit8 v3, v33, 0x70

    const/16 v5, 0x20

    if-eq v3, v5, :cond_34

    and-int/lit8 v3, v33, 0x40

    if-eqz v3, :cond_33

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_33

    goto :goto_22

    :cond_33
    move v14, v6

    goto :goto_23

    :cond_34
    :goto_22
    move v14, v4

    :goto_23
    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v14, :cond_35

    move-object/from16 v8, v62

    if-ne v3, v8, :cond_36

    :cond_35
    new-instance v3, LV1/c1;

    const/4 v8, 0x6

    invoke-direct {v3, v2, v8}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v0, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_36
    check-cast v3, LD2/a;

    invoke-virtual {v0, v6}, LJ/p;->q(Z)V

    const/4 v8, 0x0

    invoke-static {v3, v8, v0, v6}, LV1/C0;->d(LD2/a;LV/q;LJ/p;I)V

    int-to-float v3, v5

    invoke-static {v7, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v0, v3}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    :goto_24
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_37

    new-instance v7, LV1/s;

    const/4 v5, 0x4

    move-object v0, v7

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p4

    invoke-direct/range {v0 .. v5}, LV1/s;-><init>(LV1/j4;LV1/S2;Lt/Z;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_37
    return-void
.end method

.method public static final f(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;Ljava/util/List;LJ/p;I)V
    .locals 26

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v0, p4

    move/from16 v15, p5

    const v5, -0x28018b79

    invoke-virtual {v0, v5}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v5, v15, 0x6

    if-nez v5, :cond_2

    and-int/lit8 v5, v15, 0x8

    if-nez v5, :cond_0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_0
    if-eqz v5, :cond_1

    const/4 v5, 0x4

    goto :goto_1

    :cond_1
    const/4 v5, 0x2

    :goto_1
    or-int/2addr v5, v15

    goto :goto_2

    :cond_2
    move v5, v15

    :goto_2
    and-int/lit8 v7, v15, 0x30

    if-nez v7, :cond_5

    and-int/lit8 v7, v15, 0x40

    if-nez v7, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    goto :goto_3

    :cond_3
    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    :goto_3
    if-eqz v7, :cond_4

    const/16 v7, 0x20

    goto :goto_4

    :cond_4
    const/16 v7, 0x10

    :goto_4
    or-int/2addr v5, v7

    :cond_5
    and-int/lit16 v7, v15, 0x180

    if-nez v7, :cond_8

    and-int/lit16 v7, v15, 0x200

    if-nez v7, :cond_6

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    goto :goto_5

    :cond_6
    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    :goto_5
    if-eqz v7, :cond_7

    const/16 v7, 0x100

    goto :goto_6

    :cond_7
    const/16 v7, 0x80

    :goto_6
    or-int/2addr v5, v7

    :cond_8
    and-int/lit16 v7, v15, 0xc00

    if-nez v7, :cond_a

    invoke-virtual {v0, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_9

    const/16 v7, 0x800

    goto :goto_7

    :cond_9
    const/16 v7, 0x400

    :goto_7
    or-int/2addr v5, v7

    :cond_a
    and-int/lit16 v7, v5, 0x493

    const/16 v9, 0x492

    if-ne v7, v9, :cond_c

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    goto/16 :goto_14

    :cond_c
    :goto_8
    iget-object v7, v2, LV1/j4;->E:Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v9

    invoke-static {v7, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_d

    iget-boolean v7, v2, LV1/j4;->F:Z

    if-eqz v7, :cond_d

    const/16 v16, 0x1

    goto :goto_9

    :cond_d
    const/16 v16, 0x0

    :goto_9
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v11

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtStyle()Ljava/lang/String;

    move-result-object v12

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getPaletteKey()Ljava/lang/String;

    move-result-object v13

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getArtworkUrl()Ljava/lang/String;

    move-result-object v14

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getMoodLabel()Ljava/lang/String;

    move-result-object v9

    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v9, v10}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v10

    const-string v9, "toUpperCase(...)"

    invoke-static {v9, v10}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v19

    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v19

    invoke-static/range {v19 .. v19}, Lcom/ar/music/app/data/ModelsKt;->formatDuration(Ljava/lang/Number;)Ljava/lang/String;

    move-result-object v6

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " \u00b7 "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v22

    invoke-static/range {p4 .. p4}, LV1/C0;->w(LJ/p;)Z

    move-result v6

    if-eqz v6, :cond_e

    const/16 v6, 0xa4

    :goto_a
    int-to-float v6, v6

    move/from16 v23, v6

    goto :goto_b

    :cond_e
    const/16 v6, 0xbe

    goto :goto_a

    :goto_b
    const v6, 0x7e7a0452

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    and-int/lit16 v6, v5, 0x380

    const/16 v8, 0x100

    if-eq v6, v8, :cond_10

    and-int/lit16 v8, v5, 0x200

    if-eqz v8, :cond_f

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_f

    goto :goto_c

    :cond_f
    const/4 v8, 0x0

    goto :goto_d

    :cond_10
    :goto_c
    const/4 v8, 0x1

    :goto_d
    and-int/lit8 v9, v5, 0xe

    const/4 v2, 0x4

    if-eq v9, v2, :cond_12

    and-int/lit8 v2, v5, 0x8

    if-eqz v2, :cond_11

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_11

    goto :goto_e

    :cond_11
    const/4 v2, 0x0

    goto :goto_f

    :cond_12
    :goto_e
    const/4 v2, 0x1

    :goto_f
    or-int/2addr v2, v8

    invoke-virtual {v0, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v2, v8

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v24, v10

    sget-object v10, LJ/l;->a:LJ/W;

    if-nez v2, :cond_13

    if-ne v8, v10, :cond_14

    :cond_13
    new-instance v8, LV1/r1;

    const/4 v2, 0x1

    invoke-direct {v8, v3, v1, v4, v2}, LV1/r1;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;Ljava/util/List;I)V

    invoke-virtual {v0, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object v2, v8

    check-cast v2, LD2/a;

    const/4 v8, 0x0

    invoke-virtual {v0, v8}, LJ/p;->q(Z)V

    const v8, 0x7e7a0b12

    invoke-virtual {v0, v8}, LJ/p;->V(I)V

    const/16 v8, 0x100

    if-eq v6, v8, :cond_16

    and-int/lit16 v6, v5, 0x200

    if-eqz v6, :cond_15

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_15

    goto :goto_10

    :cond_15
    const/4 v6, 0x4

    const/4 v8, 0x0

    goto :goto_11

    :cond_16
    :goto_10
    const/4 v6, 0x4

    const/4 v8, 0x1

    :goto_11
    if-eq v9, v6, :cond_18

    and-int/lit8 v5, v5, 0x8

    if-eqz v5, :cond_17

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_17

    goto :goto_12

    :cond_17
    const/4 v9, 0x0

    goto :goto_13

    :cond_18
    :goto_12
    const/4 v9, 0x1

    :goto_13
    or-int v5, v8, v9

    invoke-virtual {v0, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_19

    if-ne v6, v10, :cond_1a

    :cond_19
    new-instance v6, LV1/r1;

    const/4 v5, 0x2

    invoke-direct {v6, v3, v1, v4, v5}, LV1/r1;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;Ljava/util/List;I)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    move-object/from16 v25, v6

    check-cast v25, LD2/a;

    const/4 v5, 0x0

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/4 v9, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x1010

    move-object v5, v7

    move-object v6, v11

    move-object v7, v12

    move-object v8, v13

    move-object/from16 v11, v24

    move-object v10, v14

    move-object/from16 v12, v22

    move/from16 v13, v23

    move-object v14, v2

    move-object/from16 v15, v25

    move-object/from16 v18, p4

    invoke-static/range {v5 .. v21}, Lp3/d;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLD2/a;LD2/a;ZZLJ/p;III)V

    :goto_14
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_1b

    new-instance v8, LV1/L;

    const/4 v6, 0x2

    move-object v0, v8

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v6}, LV1/L;-><init>(Lcom/ar/music/app/data/Track;LV1/j4;LV1/S2;Ljava/lang/Object;II)V

    iput-object v8, v7, LJ/s0;->d:LD2/e;

    :cond_1b
    return-void
.end method

.method public static final g(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 67

    move-object/from16 v6, p0

    move-object/from16 v15, p1

    move-object/from16 v5, p2

    move/from16 v4, p3

    const/16 v0, 0x30

    const/16 v1, 0x8

    const/4 v11, 0x0

    const v7, -0x78aeb921

    invoke-virtual {v5, v7}, LJ/p;->X(I)LJ/p;

    const/4 v12, 0x6

    and-int/lit8 v7, v4, 0x6

    if-nez v7, :cond_2

    and-int/lit8 v7, v4, 0x8

    if-nez v7, :cond_0

    invoke-virtual {v5, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    goto :goto_0

    :cond_0
    invoke-virtual {v5, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    :goto_0
    if-eqz v7, :cond_1

    const/4 v7, 0x4

    goto :goto_1

    :cond_1
    const/4 v7, 0x2

    :goto_1
    or-int/2addr v7, v4

    goto :goto_2

    :cond_2
    move v7, v4

    :goto_2
    and-int/lit8 v8, v4, 0x30

    if-nez v8, :cond_5

    and-int/lit8 v8, v4, 0x40

    if-nez v8, :cond_3

    invoke-virtual {v5, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    goto :goto_3

    :cond_3
    invoke-virtual {v5, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    :goto_3
    if-eqz v8, :cond_4

    const/16 v8, 0x20

    goto :goto_4

    :cond_4
    const/16 v8, 0x10

    :goto_4
    or-int/2addr v7, v8

    :cond_5
    move/from16 v42, v7

    and-int/lit8 v7, v42, 0x13

    const/16 v8, 0x12

    if-ne v7, v8, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v8, v5

    move-object v3, v6

    goto/16 :goto_44

    :cond_7
    :goto_5
    sget-object v7, LW1/c;->c:LJ/Y0;

    invoke-virtual {v5, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LW1/a;

    sget-object v9, LW1/c;->d:LJ/Y0;

    invoke-virtual {v5, v9}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LW1/b;

    iget-object v12, v6, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v12}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v12

    const v14, -0x2d4df037

    invoke-virtual {v5, v14}, LJ/p;->V(I)V

    invoke-virtual {v5, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v14

    iget-object v0, v6, LV1/j4;->e:Ljava/util/Map;

    invoke-virtual {v5, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v19

    or-int v14, v14, v19

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v8, LJ/l;->a:LJ/W;

    if-nez v14, :cond_8

    if-ne v1, v8, :cond_b

    :cond_8
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :cond_9
    :goto_6
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_a

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v3, v20

    check-cast v3, Ljava/lang/String;

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/Track;

    if-eqz v3, :cond_9

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_a
    invoke-virtual {v5, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v1, Ljava/util/List;

    const v3, -0x2d4de465

    invoke-static {v5, v11, v3}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v3

    sget-object v14, LJ/W;->i:LJ/W;

    if-ne v3, v8, :cond_c

    const-string v3, ""

    invoke-static {v3, v14}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v3

    invoke-virtual {v5, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    check-cast v3, LJ/c0;

    const v13, -0x2d4dde5f

    invoke-static {v5, v11, v13}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v8, :cond_d

    const-string v13, "recent"

    invoke-static {v13, v14}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v13

    invoke-virtual {v5, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object/from16 v43, v13

    check-cast v43, LJ/c0;

    const v13, -0x2d4dd7a2

    invoke-static {v5, v11, v13}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v13

    if-ne v13, v8, :cond_e

    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v13, v14}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v13

    invoke-virtual {v5, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    check-cast v13, LJ/c0;

    const v10, -0x2d4dd0c2

    invoke-static {v5, v11, v10}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v8, :cond_f

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v10, v14}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v10

    invoke-virtual {v5, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    move-object v14, v10

    check-cast v14, LJ/c0;

    invoke-virtual {v5, v11}, LJ/p;->q(Z)V

    const v10, -0x2d4dc9e1

    invoke-virtual {v5, v10}, LJ/p;->V(I)V

    invoke-virtual {v5, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v10, :cond_11

    if-ne v2, v8, :cond_10

    goto :goto_7

    :cond_10
    move-object/from16 v26, v12

    goto :goto_9

    :cond_11
    :goto_7
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const-wide/16 v22, 0x0

    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_12

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/Track;

    invoke-virtual {v10}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v10

    move-object/from16 v26, v12

    int-to-long v11, v10

    add-long v22, v22, v11

    move-object/from16 v12, v26

    const/4 v11, 0x0

    goto :goto_8

    :cond_12
    move-object/from16 v26, v12

    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v5, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_9
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v11

    const/4 v2, 0x0

    invoke-virtual {v5, v2}, LJ/p;->q(Z)V

    invoke-interface/range {v43 .. v43}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    move-object/from16 v44, v0

    const v0, -0x2d4dbd52

    invoke-virtual {v5, v0}, LJ/p;->V(I)V

    invoke-virtual {v5, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v5, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v5, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_14

    if-ne v2, v8, :cond_13

    goto :goto_a

    :cond_13
    move-object/from16 v23, v7

    move-object/from16 v27, v8

    const/4 v4, 0x2

    const/4 v10, 0x3

    goto/16 :goto_14

    :cond_14
    :goto_a
    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_15

    const/4 v2, 0x1

    goto :goto_b

    :cond_15
    const/4 v2, 0x0

    :goto_b
    if-eqz v2, :cond_17

    move-object v2, v1

    :cond_16
    move-object/from16 v23, v7

    move-object/from16 v27, v8

    goto :goto_f

    :cond_17
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_c
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v22

    if-eqz v22, :cond_16

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v22, v4

    check-cast v22, Lcom/ar/music/app/data/Track;

    move-object/from16 v23, v7

    invoke-virtual/range {v22 .. v22}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v7

    move-object/from16 v27, v8

    const/4 v8, 0x1

    invoke-static {v7, v0, v8}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_19

    invoke-virtual/range {v22 .. v22}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v0, v8}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_19

    invoke-virtual/range {v22 .. v22}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v0, v8}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-eqz v7, :cond_18

    goto :goto_d

    :cond_18
    const/4 v7, 0x0

    goto :goto_e

    :cond_19
    :goto_d
    const/4 v7, 0x1

    :goto_e
    if-eqz v7, :cond_1a

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1a
    move/from16 v4, p3

    move-object/from16 v7, v23

    move-object/from16 v8, v27

    goto :goto_c

    :goto_f
    invoke-interface/range {v43 .. v43}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v4

    const v7, -0x76bbb26c

    if-eq v4, v7, :cond_1f

    const v7, -0x53fd20b9

    if-eq v4, v7, :cond_1d

    const v7, 0x6942258

    if-eq v4, v7, :cond_1c

    :cond_1b
    :goto_10
    const/4 v4, 0x2

    goto :goto_12

    :cond_1c
    const-string v4, "title"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1b

    new-instance v0, LV1/h1;

    const/4 v4, 0x1

    invoke-direct {v0, v4}, LV1/h1;-><init>(I)V

    invoke-static {v2, v0}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    move-object v2, v0

    const/4 v4, 0x2

    :goto_11
    const/4 v10, 0x3

    goto :goto_13

    :cond_1d
    const-string v4, "artist"

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1e

    goto :goto_10

    :cond_1e
    new-instance v0, LV1/h1;

    const/4 v4, 0x2

    invoke-direct {v0, v4}, LV1/h1;-><init>(I)V

    invoke-static {v2, v0}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    move-object v2, v0

    goto :goto_11

    :cond_1f
    const/4 v4, 0x2

    const-string v7, "duration"

    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_20

    :goto_12
    goto :goto_11

    :cond_20
    new-instance v0, LV1/h1;

    const/4 v10, 0x3

    invoke-direct {v0, v10}, LV1/h1;-><init>(I)V

    invoke-static {v2, v0}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    move-object v2, v0

    :goto_13
    invoke-virtual {v5, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_14
    check-cast v2, Ljava/util/List;

    const/4 v0, 0x0

    invoke-virtual {v5, v0}, LJ/p;->q(Z)V

    sget-object v8, LV/n;->a:LV/n;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v8, v7}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v20

    const/16 v0, 0x20

    int-to-float v4, v0

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v0

    if-eqz v0, :cond_21

    const/16 v0, 0x12

    :goto_15
    int-to-float v0, v0

    goto :goto_16

    :cond_21
    const/16 v0, 0x18

    goto :goto_15

    :goto_16
    new-instance v6, Lt/Z;

    invoke-direct {v6, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    new-instance v0, LV1/x1;

    move-object/from16 v46, v2

    move v2, v7

    move-object/from16 v45, v23

    move-object v7, v0

    move-object v15, v8

    move-object/from16 v47, v27

    move-object v8, v9

    move-object/from16 v49, v9

    move-object/from16 v9, v45

    move/from16 v16, v10

    move-object v10, v1

    move-object/from16 v51, v26

    const/4 v1, 0x0

    move-object/from16 v52, v13

    move-object/from16 v13, v51

    move-object/from16 v53, v14

    move-object/from16 v14, p1

    invoke-direct/range {v7 .. v14}, LV1/x1;-><init>(LW1/b;LW1/a;Ljava/util/List;JLjava/util/List;LV1/S2;)V

    const v7, 0x4788b1f0    # 69987.875f

    invoke-static {v7, v0, v5}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v21

    const/16 v19, 0x0

    const/4 v0, 0x0

    const v23, 0x30036

    const/16 v24, 0x18

    move-object/from16 v16, v20

    move/from16 v17, v4

    move-object/from16 v18, v6

    move/from16 v20, v0

    move-object/from16 v22, p2

    invoke-static/range {v16 .. v24}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/16 v0, 0xe

    int-to-float v0, v0

    invoke-static {v15, v0, v5, v15, v2}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v4

    sget-object v6, LV/b;->n:LV/h;

    const/16 v14, 0x8

    int-to-float v13, v14

    invoke-static {v13}, Lt/i;->h(F)Lt/f;

    move-result-object v7

    const/16 v12, 0x36

    invoke-static {v7, v6, v5, v12}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v7

    iget v8, v5, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v5, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v10, Lu0/k;->c:Lu0/j;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v11, v5, LJ/p;->O:Z

    if-eqz v11, :cond_22

    invoke-virtual {v5, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_17

    :cond_22
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_17
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v5, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v12, v5, LJ/p;->O:Z

    if-nez v12, :cond_23

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v12, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_24

    :cond_23
    invoke-static {v8, v5, v8, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_24
    sget-object v14, Lu0/j;->d:Lu0/h;

    invoke-static {v14, v5, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v4

    sget-object v12, Lx/e;->a:Lx/d;

    invoke-static {v4, v12}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v4

    move-object/from16 v8, v45

    iget-boolean v1, v8, LW1/a;->a:Z

    move/from16 v17, v13

    const v13, 0x3d75c28f    # 0.06f

    if-eqz v1, :cond_25

    move-object v1, v3

    sget-wide v2, Lc0/u;->d:J

    :goto_18
    invoke-static {v13, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v2

    goto :goto_19

    :cond_25
    move-object v1, v3

    sget-wide v2, Lc0/u;->d:J

    const v13, 0x3f19999a    # 0.6f

    goto :goto_18

    :goto_19
    sget-object v13, Lc0/p;->a:LI0/E;

    invoke-static {v4, v2, v3, v13}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    const/4 v3, 0x1

    int-to-float v4, v3

    move-object/from16 v19, v13

    move-object v3, v14

    iget-wide v13, v8, LW1/a;->f:J

    invoke-static {v2, v4, v13, v14, v12}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v2

    move-object/from16 v20, v12

    const/16 v12, 0xc

    int-to-float v12, v12

    move-wide/from16 v21, v13

    const/16 v13, 0x9

    int-to-float v14, v13

    invoke-static {v2, v12, v14}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    sget-object v13, Lt/i;->a:Lt/g0;

    move/from16 v23, v12

    const/16 v12, 0x30

    invoke-static {v13, v6, v5, v12}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v12

    iget v13, v5, LJ/p;->P:I

    move/from16 v54, v0

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v0

    invoke-static {v5, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    move-object/from16 v55, v6

    iget-boolean v6, v5, LJ/p;->O:Z

    if-eqz v6, :cond_26

    invoke-virtual {v5, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_1a

    :cond_26
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_1a
    invoke-static {v11, v5, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v5, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v5, LJ/p;->O:Z

    if-nez v0, :cond_27

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v0, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_28

    :cond_27
    invoke-static {v13, v5, v13, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_28
    invoke-static {v3, v5, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Landroid/support/v4/media/session/b;->Q()Li0/f;

    move-result-object v0

    const/16 v2, 0x10

    int-to-float v2, v2

    invoke-static {v15, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v6

    const/4 v12, 0x0

    move/from16 v48, v14

    iget-wide v13, v8, LW1/a;->d:J

    move/from16 v56, v4

    move-object v4, v7

    move-object v7, v0

    move-object v0, v8

    move-object v8, v12

    move-object v12, v9

    move-object v9, v6

    move-object v6, v10

    move-object/from16 v57, v11

    move-wide v10, v13

    move-object v13, v12

    move-object/from16 v14, v20

    move/from16 v58, v23

    move-object/from16 v12, p2

    move/from16 v60, v2

    move-object v2, v13

    move-object/from16 v59, v14

    move/from16 v14, v17

    move-object/from16 v61, v19

    move-wide/from16 v62, v21

    const/16 v13, 0x1b0

    invoke-static/range {v7 .. v13}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    invoke-static {v15, v14}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v7

    invoke-static {v5, v7}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v7}, Lt/f0;->c(F)LV/q;

    move-result-object v8

    sget-object v14, LV/b;->d:LV/i;

    const/4 v7, 0x0

    invoke-static {v14, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v9

    iget v7, v5, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v5, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v11, v5, LJ/p;->O:Z

    if-eqz v11, :cond_29

    invoke-virtual {v5, v6}, LJ/p;->m(LD2/a;)V

    :goto_1b
    move-object/from16 v13, v57

    goto :goto_1c

    :cond_29
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    goto :goto_1b

    :goto_1c
    invoke-static {v13, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v5, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v9, v5, LJ/p;->O:Z

    if-nez v9, :cond_2a

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v9, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_2b

    :cond_2a
    invoke-static {v7, v5, v7, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2b
    invoke-static {v3, v5, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v7, 0x388ea1ab

    invoke-virtual {v5, v7}, LJ/p;->V(I)V

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_2c

    const/4 v11, 0x1

    goto :goto_1d

    :cond_2c
    const/4 v11, 0x0

    :goto_1d
    move-object/from16 v12, v49

    if-eqz v11, :cond_2d

    iget-object v7, v12, LW1/b;->k:LD0/J;

    const/16 v35, 0x0

    const/16 v38, 0x6

    const-string v16, "Filter liked songs"

    const/16 v17, 0x0

    iget-wide v8, v0, LW1/a;->d:J

    move-wide/from16 v18, v8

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

    const/16 v39, 0x0

    const v40, 0xfffa

    move-object/from16 v36, v7

    move-object/from16 v37, p2

    invoke-static/range {v16 .. v40}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :cond_2d
    const/4 v7, 0x0

    invoke-virtual {v5, v7}, LJ/p;->q(Z)V

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v16, v7

    check-cast v16, Ljava/lang/String;

    new-instance v7, LD0/J;

    const/16 v8, 0xd

    invoke-static {v8}, Lp3/l;->M(I)J

    move-result-wide v20

    iget-object v8, v12, LW1/b;->b:LI0/o;

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    iget-wide v9, v0, LW1/a;->b:J

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v25, 0x0

    const v30, 0xffffdc

    move-object/from16 v17, v7

    move-wide/from16 v18, v9

    move-object/from16 v24, v8

    invoke-direct/range {v17 .. v30}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    new-instance v8, Lc0/S;

    iget-wide v9, v0, LW1/a;->h:J

    invoke-direct {v8, v9, v10}, Lc0/S;-><init>(J)V

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v15, v10}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v18

    const v9, 0x388eb8d1

    invoke-virtual {v5, v9}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v11, v47

    if-ne v9, v11, :cond_2e

    new-instance v9, LV1/l;

    move-object/from16 v57, v13

    const/4 v13, 0x2

    invoke-direct {v9, v1, v13}, LV1/l;-><init>(LJ/c0;I)V

    invoke-virtual {v5, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_1e

    :cond_2e
    move-object/from16 v57, v13

    const/4 v13, 0x2

    :goto_1e
    move-object/from16 v17, v9

    check-cast v17, LD2/c;

    const/4 v9, 0x0

    invoke-virtual {v5, v9}, LJ/p;->q(Z)V

    const/16 v31, 0x0

    const v33, 0x60001b0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v34, 0x0

    const v35, 0xbed8

    move-object/from16 v21, v7

    move-object/from16 v30, v8

    move-object/from16 v32, p2

    invoke-static/range {v16 .. v35}, Ly/k;->a(Ljava/lang/String;LD2/c;LV/q;ZZLD0/J;Ly/a0;Ly/Z;ZIILC/r;LD2/c;Ls/i;Lc0/p;LD2/f;LJ/p;III)V

    const/4 v7, 0x1

    invoke-virtual {v5, v7}, LJ/p;->q(Z)V

    const v7, -0x1d7189da

    invoke-virtual {v5, v7}, LJ/p;->V(I)V

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_2f

    const/4 v7, 0x1

    goto :goto_1f

    :cond_2f
    const/4 v7, 0x0

    :goto_1f
    if-eqz v7, :cond_31

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v7

    move/from16 v8, v60

    invoke-static {v15, v8}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v16

    const v8, -0x1d7178b7

    invoke-virtual {v5, v8}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v11, :cond_30

    new-instance v8, LV1/m;

    const/4 v9, 0x5

    invoke-direct {v8, v1, v9}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v5, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_20

    :cond_30
    const/4 v9, 0x5

    :goto_20
    move-object/from16 v20, v8

    check-cast v20, LD2/a;

    const/4 v8, 0x0

    invoke-virtual {v5, v8}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v17, 0x0

    const/16 v21, 0x7

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v16

    const/16 v17, 0x30

    const-string v8, "Clear filter"

    move-object/from16 v47, v11

    iget-wide v10, v0, LW1/a;->d:J

    move/from16 v41, v9

    move-object/from16 v9, v16

    move-object/from16 v64, v47

    const/high16 v47, 0x3f800000    # 1.0f

    move-object/from16 v49, v1

    move-object v1, v12

    move-object/from16 v12, p2

    move-object/from16 v50, v1

    move-object/from16 v1, v57

    move/from16 v13, v17

    invoke-static/range {v7 .. v13}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    :goto_21
    const/4 v7, 0x0

    goto :goto_22

    :cond_31
    move-object/from16 v49, v1

    move/from16 v47, v10

    move-object/from16 v64, v11

    move-object/from16 v50, v12

    move-object/from16 v1, v57

    const/16 v41, 0x5

    goto :goto_21

    :goto_22
    invoke-virtual {v5, v7}, LJ/p;->q(Z)V

    const/4 v8, 0x1

    invoke-virtual {v5, v8}, LJ/p;->q(Z)V

    invoke-static {v14, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v8

    iget v7, v5, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v5, v15}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v11, v5, LJ/p;->O:Z

    if-eqz v11, :cond_32

    invoke-virtual {v5, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_23

    :cond_32
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_23
    invoke-static {v1, v5, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v5, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v8, v5, LJ/p;->O:Z

    if-nez v8, :cond_33

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_34

    :cond_33
    invoke-static {v7, v5, v7, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_34
    invoke-static {v3, v5, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v7, v59

    invoke-static {v15, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v8

    iget-boolean v9, v0, LW1/a;->a:Z

    if-eqz v9, :cond_35

    sget-wide v9, Lc0/u;->d:J

    const v11, 0x3d75c28f    # 0.06f

    :goto_24
    invoke-static {v11, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v9

    move-object/from16 v11, v61

    goto :goto_25

    :cond_35
    sget-wide v9, Lc0/u;->d:J

    const v11, 0x3f19999a    # 0.6f

    goto :goto_24

    :goto_25
    invoke-static {v8, v9, v10, v11}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v8

    move/from16 v9, v56

    move-wide/from16 v10, v62

    invoke-static {v8, v9, v10, v11, v7}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v16

    const v7, -0x1d714e93

    invoke-virtual {v5, v7}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v14, v64

    if-ne v7, v14, :cond_36

    new-instance v7, LV1/m;

    move-object/from16 v12, v53

    const/4 v13, 0x6

    invoke-direct {v7, v12, v13}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v5, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_26

    :cond_36
    move-object/from16 v12, v53

    const/4 v13, 0x6

    :goto_26
    move-object/from16 v20, v7

    check-cast v20, LD2/a;

    const/4 v7, 0x0

    invoke-virtual {v5, v7}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v17, 0x0

    const/16 v21, 0x7

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v7

    move/from16 v9, v48

    move/from16 v8, v58

    invoke-static {v7, v8, v9}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v7

    int-to-float v8, v13

    invoke-static {v8}, Lt/i;->h(F)Lt/f;

    move-result-object v8

    move-object/from16 v9, v55

    const/16 v10, 0x36

    invoke-static {v8, v9, v5, v10}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v8

    iget v9, v5, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v5, v7}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v11, v5, LJ/p;->O:Z

    if-eqz v11, :cond_37

    invoke-virtual {v5, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_27

    :cond_37
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_27
    invoke-static {v1, v5, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v4, v5, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v5, LJ/p;->O:Z

    if-nez v1, :cond_38

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v1, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    :cond_38
    invoke-static {v9, v5, v9, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_39
    invoke-static {v3, v5, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, La/a;->l0()Li0/f;

    move-result-object v7

    const/16 v1, 0xf

    int-to-float v1, v1

    invoke-static {v15, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v9

    const/16 v1, 0x1b0

    const/4 v8, 0x0

    iget-wide v10, v0, LW1/a;->c:J

    move-object v2, v12

    move-object/from16 v12, p2

    move v6, v13

    move v13, v1

    invoke-static/range {v7 .. v13}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const v1, 0x388f481c

    invoke-virtual {v5, v1}, LJ/p;->V(I)V

    invoke-static/range {p2 .. p2}, LV1/C0;->w(LJ/p;)Z

    move-result v1

    if-nez v1, :cond_3e

    sget-object v1, LV1/B1;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lq2/i;

    iget-object v4, v4, Lq2/i;->d:Ljava/lang/Object;

    invoke-interface/range {v43 .. v43}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-static {v4, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3a

    goto :goto_28

    :cond_3b
    const/4 v3, 0x0

    :goto_28
    check-cast v3, Lq2/i;

    if-eqz v3, :cond_3d

    iget-object v1, v3, Lq2/i;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_3c

    goto :goto_2a

    :cond_3c
    :goto_29
    move-object/from16 v16, v1

    goto :goto_2b

    :cond_3d
    :goto_2a
    const-string v1, "Sort"

    goto :goto_29

    :goto_2b
    const/16 v35, 0x0

    const/16 v38, 0x0

    const/16 v17, 0x0

    iget-wide v3, v0, LW1/a;->c:J

    move-wide/from16 v18, v3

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

    const/16 v33, 0x1

    const/16 v34, 0x0

    move-object/from16 v9, v50

    iget-object v1, v9, LW1/b;->k:LD0/J;

    move-object/from16 v36, v1

    const/16 v39, 0xc00

    const v40, 0xdffa

    move-object/from16 v37, p2

    invoke-static/range {v16 .. v40}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_2c
    const/4 v1, 0x0

    goto :goto_2d

    :cond_3e
    move-object/from16 v9, v50

    goto :goto_2c

    :goto_2d
    invoke-virtual {v5, v1}, LJ/p;->q(Z)V

    const/4 v1, 0x1

    invoke-virtual {v5, v1}, LJ/p;->q(Z)V

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const v3, -0x1d7108f2

    invoke-virtual {v5, v3}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v14, :cond_3f

    new-instance v3, LV1/m;

    const/4 v4, 0x7

    invoke-direct {v3, v2, v4}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v5, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3f
    check-cast v3, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v5, v4}, LJ/p;->q(Z)V

    new-instance v4, LV1/z1;

    const/16 v21, 0x0

    move-object/from16 v16, v4

    move-object/from16 v17, v9

    move-object/from16 v18, v0

    move-object/from16 v19, v43

    move-object/from16 v20, v2

    invoke-direct/range {v16 .. v21}, LV1/z1;-><init>(LW1/b;LW1/a;LJ/c0;LJ/c0;I)V

    const v2, -0x106fc112

    invoke-static {v2, v4, v5}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v28

    const/16 v27, 0x0

    const/16 v30, 0x30

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v31, 0x30

    move/from16 v16, v1

    move-object/from16 v17, v3

    move-object/from16 v29, p2

    invoke-static/range {v16 .. v31}, LG/e;->a(ZLD2/a;LV/q;JLp/C0;LS0/x;Lc0/P;JFFLR/a;LJ/p;II)V

    const/4 v1, 0x1

    invoke-virtual {v5, v1}, LJ/p;->q(Z)V

    invoke-interface/range {v52 .. v52}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_40

    invoke-static {}, La/a;->l0()Li0/f;

    move-result-object v1

    move-object/from16 v16, v1

    const/4 v10, 0x3

    goto/16 :goto_2f

    :cond_40
    sget-object v1, LG2/a;->d:Li0/f;

    if-eqz v1, :cond_41

    const/4 v10, 0x3

    goto/16 :goto_2e

    :cond_41
    new-instance v1, Li0/e;

    const/16 v24, 0x0

    const/16 v25, 0x0

    const-string v17, "Rounded.GridView"

    const/high16 v18, 0x41c00000    # 24.0f

    const/high16 v19, 0x41c00000    # 24.0f

    const/high16 v20, 0x41c00000    # 24.0f

    const/high16 v21, 0x41c00000    # 24.0f

    const-wide/16 v22, 0x0

    const/16 v26, 0x60

    move-object/from16 v16, v1

    invoke-direct/range {v16 .. v26}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v2, Li0/G;->a:I

    new-instance v2, Lc0/S;

    sget-wide v3, Lc0/u;->b:J

    invoke-direct {v2, v3, v4}, Lc0/S;-><init>(J)V

    new-instance v7, LE2/z;

    const/4 v8, 0x0

    const/4 v10, 0x3

    invoke-direct {v7, v10, v8}, LE2/z;-><init>(IZ)V

    const/high16 v8, 0x40a00000    # 5.0f

    const/high16 v11, 0x41300000    # 11.0f

    invoke-virtual {v7, v8, v11}, LE2/z;->m(FF)V

    const/high16 v11, 0x40800000    # 4.0f

    invoke-virtual {v7, v11}, LE2/z;->j(F)V

    const/high16 v19, 0x40000000    # 2.0f

    const v20, -0x4099999a    # -0.9f

    const v17, 0x3f8ccccd    # 1.1f

    const/16 v18, 0x0

    const/high16 v21, 0x40000000    # 2.0f

    const/high16 v22, -0x40000000    # -2.0f

    move-object/from16 v16, v7

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v8}, LE2/z;->q(F)V

    const v19, -0x4099999a    # -0.9f

    const/high16 v20, -0x40000000    # -2.0f

    const/16 v17, 0x0

    const v18, -0x40733333    # -1.1f

    const/high16 v21, -0x40000000    # -2.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v8}, LE2/z;->i(F)V

    const/high16 v19, 0x40400000    # 3.0f

    const v20, 0x4079999a    # 3.9f

    const v17, 0x4079999a    # 3.9f

    const/high16 v18, 0x40400000    # 3.0f

    const/high16 v21, 0x40400000    # 3.0f

    const/high16 v22, 0x40a00000    # 5.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v7, v11}, LE2/z;->r(F)V

    const v19, 0x4079999a    # 3.9f

    const/high16 v20, 0x41300000    # 11.0f

    const/high16 v17, 0x40400000    # 3.0f

    const v18, 0x4121999a    # 10.1f

    const/high16 v21, 0x40a00000    # 5.0f

    const/high16 v22, 0x41300000    # 11.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    iget-object v7, v7, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v1, v7, v2}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    new-instance v2, Lc0/S;

    invoke-direct {v2, v3, v4}, Lc0/S;-><init>(J)V

    new-instance v7, LE2/z;

    const/4 v12, 0x0

    invoke-direct {v7, v10, v12}, LE2/z;-><init>(IZ)V

    const/high16 v12, 0x41a80000    # 21.0f

    invoke-virtual {v7, v8, v12}, LE2/z;->m(FF)V

    invoke-virtual {v7, v11}, LE2/z;->j(F)V

    const/high16 v19, 0x40000000    # 2.0f

    const v20, -0x4099999a    # -0.9f

    const v17, 0x3f8ccccd    # 1.1f

    const/16 v18, 0x0

    const/high16 v21, 0x40000000    # 2.0f

    const/high16 v22, -0x40000000    # -2.0f

    move-object/from16 v16, v7

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    const/high16 v13, -0x3f800000    # -4.0f

    invoke-virtual {v7, v13}, LE2/z;->r(F)V

    const v19, -0x4099999a    # -0.9f

    const/high16 v20, -0x40000000    # -2.0f

    const/16 v17, 0x0

    const v18, -0x40733333    # -1.1f

    const/high16 v21, -0x40000000    # -2.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v8}, LE2/z;->i(F)V

    const/high16 v19, -0x40000000    # -2.0f

    const v20, 0x3f666666    # 0.9f

    const v17, -0x40733333    # -1.1f

    const/16 v18, 0x0

    const/high16 v22, 0x40000000    # 2.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v11}, LE2/z;->r(F)V

    const v19, 0x4079999a    # 3.9f

    const/high16 v20, 0x41a80000    # 21.0f

    const/high16 v17, 0x40400000    # 3.0f

    const v18, 0x41a0cccd    # 20.1f

    const/high16 v21, 0x40a00000    # 5.0f

    const/high16 v22, 0x41a80000    # 21.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    iget-object v7, v7, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v1, v7, v2}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    new-instance v2, Lc0/S;

    invoke-direct {v2, v3, v4}, Lc0/S;-><init>(J)V

    new-instance v7, LE2/z;

    const/4 v6, 0x0

    invoke-direct {v7, v10, v6}, LE2/z;-><init>(IZ)V

    const/high16 v6, 0x41500000    # 13.0f

    invoke-virtual {v7, v6, v8}, LE2/z;->m(FF)V

    invoke-virtual {v7, v11}, LE2/z;->r(F)V

    const v19, 0x3f666666    # 0.9f

    const/high16 v20, 0x40000000    # 2.0f

    const/16 v17, 0x0

    const v18, 0x3f8ccccd    # 1.1f

    const/high16 v21, 0x40000000    # 2.0f

    const/high16 v22, 0x40000000    # 2.0f

    move-object/from16 v16, v7

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v11}, LE2/z;->j(F)V

    const/high16 v19, 0x40000000    # 2.0f

    const v20, -0x4099999a    # -0.9f

    const v17, 0x3f8ccccd    # 1.1f

    const/16 v18, 0x0

    const/high16 v22, -0x40000000    # -2.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v8}, LE2/z;->q(F)V

    const v19, -0x4099999a    # -0.9f

    const/high16 v20, -0x40000000    # -2.0f

    const/16 v17, 0x0

    const v18, -0x40733333    # -1.1f

    const/high16 v21, -0x40000000    # -2.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v7, v13}, LE2/z;->j(F)V

    const/high16 v19, 0x41500000    # 13.0f

    const v20, 0x4079999a    # 3.9f

    const v17, 0x415e6666    # 13.9f

    const/high16 v18, 0x40400000    # 3.0f

    const/high16 v21, 0x41500000    # 13.0f

    const/high16 v22, 0x40a00000    # 5.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v7}, LE2/z;->f()V

    iget-object v6, v7, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v1, v6, v2}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    new-instance v2, Lc0/S;

    invoke-direct {v2, v3, v4}, Lc0/S;-><init>(J)V

    new-instance v3, LE2/z;

    const/4 v4, 0x0

    invoke-direct {v3, v10, v4}, LE2/z;-><init>(IZ)V

    const/high16 v4, 0x41700000    # 15.0f

    invoke-virtual {v3, v4, v12}, LE2/z;->m(FF)V

    invoke-virtual {v3, v11}, LE2/z;->j(F)V

    const/high16 v19, 0x40000000    # 2.0f

    const v20, -0x4099999a    # -0.9f

    const v17, 0x3f8ccccd    # 1.1f

    const/16 v18, 0x0

    const/high16 v21, 0x40000000    # 2.0f

    const/high16 v22, -0x40000000    # -2.0f

    move-object/from16 v16, v3

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v3, v13}, LE2/z;->r(F)V

    const v19, -0x4099999a    # -0.9f

    const/high16 v20, -0x40000000    # -2.0f

    const/16 v17, 0x0

    const v18, -0x40733333    # -1.1f

    const/high16 v21, -0x40000000    # -2.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v3, v13}, LE2/z;->j(F)V

    const/high16 v19, -0x40000000    # -2.0f

    const v20, 0x3f666666    # 0.9f

    const v17, -0x40733333    # -1.1f

    const/16 v18, 0x0

    const/high16 v22, 0x40000000    # 2.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v3, v11}, LE2/z;->r(F)V

    const v19, 0x415e6666    # 13.9f

    const/high16 v20, 0x41a80000    # 21.0f

    const/high16 v17, 0x41500000    # 13.0f

    const v18, 0x41a0cccd    # 20.1f

    const/high16 v21, 0x41700000    # 15.0f

    const/high16 v22, 0x41a80000    # 21.0f

    invoke-virtual/range {v16 .. v22}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v3}, LE2/z;->f()V

    iget-object v3, v3, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v1, v3, v2}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v1}, Li0/e;->b()Li0/f;

    move-result-object v1

    sput-object v1, LG2/a;->d:Li0/f;

    :goto_2e
    move-object/from16 v16, v1

    :goto_2f
    const/16 v1, 0x26

    int-to-float v1, v1

    const/16 v2, 0x11

    int-to-float v2, v2

    invoke-interface/range {v52 .. v52}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_42

    const-string v3, "List view"

    :goto_30
    move-object/from16 v19, v3

    goto :goto_31

    :cond_42
    const-string v3, "Grid view"

    goto :goto_30

    :goto_31
    const v3, -0x2727eb5

    invoke-virtual {v5, v3}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v14, :cond_43

    new-instance v3, LV1/m;

    move-object/from16 v13, v52

    invoke-direct {v3, v13, v10}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v5, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_32

    :cond_43
    move-object/from16 v13, v52

    :goto_32
    move-object/from16 v17, v3

    check-cast v17, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v5, v3}, LJ/p;->q(Z)V

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const v27, 0xd80030

    const/16 v28, 0x334

    move/from16 v22, v1

    move/from16 v23, v2

    move-object/from16 v26, p2

    invoke-static/range {v16 .. v28}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    const/4 v2, 0x1

    invoke-virtual {v5, v2}, LJ/p;->q(Z)V

    move/from16 v1, v54

    invoke-static {v15, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v5, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface/range {v51 .. v51}, Ljava/util/List;->isEmpty()Z

    move-result v1

    const/16 v6, 0xa

    if-eqz v1, :cond_48

    const v1, -0x2d4b1797

    invoke-virtual {v5, v1}, LJ/p;->V(I)V

    const v1, -0x2d4afd86

    invoke-virtual {v5, v1}, LJ/p;->V(I)V

    and-int/lit8 v1, v42, 0x70

    const/16 v3, 0x20

    if-eq v1, v3, :cond_45

    and-int/lit8 v1, v42, 0x40

    move-object v12, v15

    move-object/from16 v15, p1

    if-eqz v1, :cond_44

    invoke-virtual {v5, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_44

    goto :goto_33

    :cond_44
    const/4 v11, 0x0

    goto :goto_34

    :cond_45
    move-object v12, v15

    move-object/from16 v15, p1

    :goto_33
    move v11, v2

    :goto_34
    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v11, :cond_47

    if-ne v1, v14, :cond_46

    goto :goto_35

    :cond_46
    const/4 v11, 0x2

    goto :goto_36

    :cond_47
    :goto_35
    new-instance v1, LV1/c1;

    const/4 v11, 0x2

    invoke-direct {v1, v15, v11}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v5, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_36
    move-object/from16 v20, v1

    check-cast v20, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v5, v1}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v21

    const/16 v18, 0x0

    const-string v19, "Find something to love"

    const-string v16, "Songs you like live here"

    const-string v17, "Tap the heart on any track and it will appear in this list."

    const/16 v23, 0xc36

    const/16 v24, 0x4

    move-object/from16 v22, p2

    invoke-static/range {v16 .. v24}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    const/4 v1, 0x0

    invoke-virtual {v5, v1}, LJ/p;->q(Z)V

    const/4 v10, 0x4

    move-object/from16 v3, p0

    move-object/from16 v45, v0

    move-object/from16 v49, v9

    move-object/from16 v27, v14

    move-object/from16 v11, v44

    move/from16 v13, v47

    const/4 v14, 0x0

    :goto_37
    move-object v9, v5

    goto/16 :goto_39

    :cond_48
    move-object v12, v15

    const/16 v3, 0x20

    const/4 v11, 0x2

    move-object/from16 v15, p1

    invoke-interface/range {v46 .. v46}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4a

    const v1, -0x2d4aee69

    invoke-virtual {v5, v1}, LJ/p;->V(I)V

    const v1, -0x2d4ad475

    invoke-virtual {v5, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v14, :cond_49

    new-instance v1, LV1/m;

    move-object/from16 v4, v49

    const/4 v10, 0x4

    invoke-direct {v1, v4, v10}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v5, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    goto :goto_38

    :cond_49
    const/4 v10, 0x4

    :goto_38
    move-object/from16 v20, v1

    check-cast v20, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v5, v1}, LJ/p;->q(Z)V

    invoke-static {}, Landroid/support/v4/media/session/b;->Q()Li0/f;

    move-result-object v21

    const/16 v18, 0x0

    const-string v19, "Clear filter"

    const-string v16, "No liked songs match that filter"

    const-string v17, "Try a different word, or clear the filter to see everything."

    const/16 v23, 0x6c36

    const/16 v24, 0x4

    move-object/from16 v22, p2

    invoke-static/range {v16 .. v24}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    const/4 v1, 0x0

    invoke-virtual {v5, v1}, LJ/p;->q(Z)V

    move-object/from16 v3, p0

    move-object/from16 v45, v0

    move-object/from16 v49, v9

    move-object/from16 v27, v14

    move-object/from16 v11, v44

    move/from16 v13, v47

    move v14, v1

    goto :goto_37

    :cond_4a
    const/4 v1, 0x0

    const/4 v10, 0x4

    invoke-interface {v13}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_4b

    const v4, -0x7c0e556b

    invoke-virtual {v5, v4}, LJ/p;->V(I)V

    int-to-float v4, v6

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v17

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v18

    new-instance v7, LV1/p;

    const/4 v8, 0x4

    move-object v13, v0

    move-object/from16 v4, v44

    move-object v0, v7

    move-object/from16 v27, v14

    const/16 v11, 0x8

    move v14, v1

    move-object/from16 v1, v46

    move-object/from16 v45, v13

    move/from16 v13, v47

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object v11, v4

    move-object/from16 v4, v51

    move-object/from16 v49, v9

    move-object v9, v5

    move v5, v8

    invoke-direct/range {v0 .. v5}, LV1/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v0, 0x3a837444

    invoke-static {v0, v7, v9}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v22

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x0

    const v24, 0x1801b0

    const/16 v25, 0x39

    move-object/from16 v23, p2

    invoke-static/range {v16 .. v25}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    invoke-virtual {v9, v14}, LJ/p;->q(Z)V

    move-object/from16 v3, p0

    goto :goto_39

    :cond_4b
    move-object/from16 v45, v0

    move-object/from16 v49, v9

    move-object/from16 v27, v14

    move-object/from16 v11, v44

    move/from16 v13, v47

    move v14, v1

    move-object v9, v5

    const v0, -0x2d4aa4c5

    invoke-virtual {v9, v0}, LJ/p;->V(I)V

    invoke-static {v12, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v16

    const/16 v0, 0x1c

    int-to-float v0, v0

    int-to-float v1, v6

    new-instance v2, Lt/Z;

    invoke-direct {v2, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    new-instance v1, LV1/K0;

    move-object/from16 v3, p0

    move-object/from16 v4, v46

    invoke-direct {v1, v4, v3, v15, v10}, LV1/K0;-><init>(Ljava/util/List;LV1/j4;LV1/S2;I)V

    const v4, -0x55d145cf

    invoke-static {v4, v1, v9}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v21

    const/16 v19, 0x0

    const/16 v20, 0x0

    const v23, 0x301b6

    const/16 v24, 0x18

    move/from16 v17, v0

    move-object/from16 v18, v2

    move-object/from16 v22, p2

    invoke-static/range {v16 .. v24}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v9, v14}, LJ/p;->q(Z)V

    :goto_39
    iget-object v0, v3, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4c
    :goto_3a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v11, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    if-eqz v2, :cond_4c

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3a

    :cond_4d
    const/16 v2, 0x8

    invoke-static {v1, v2}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5b

    const/16 v1, 0x1a

    int-to-float v1, v1

    invoke-static {v12, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v9, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v1, 0x0

    const/4 v11, 0x0

    const-string v7, "Recently played"

    const-string v8, "Back in rotation"

    const/4 v2, 0x0

    const/16 v4, 0x36

    const/16 v5, 0x1c

    move-object/from16 v65, v49

    move-object v9, v2

    move v2, v10

    move-object v10, v1

    const/4 v1, 0x2

    move-object v2, v12

    move-object/from16 v12, p2

    move-object/from16 v66, v45

    move v13, v4

    move-object/from16 v4, v27

    move v14, v5

    invoke-static/range {v7 .. v14}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    int-to-float v5, v6

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v6

    sget-object v7, LV/b;->p:LV/g;

    move-object/from16 v8, p2

    const/4 v9, 0x6

    invoke-static {v6, v7, v8, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v6

    iget v7, v8, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v8, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    sget-object v11, Lu0/k;->c:Lu0/j;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v12, v8, LJ/p;->O:Z

    if-eqz v12, :cond_4e

    invoke-virtual {v8, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_3b

    :cond_4e
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_3b
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v8, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v8, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->g:Lu0/h;

    iget-boolean v9, v8, LJ/p;->O:Z

    if-nez v9, :cond_4f

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v9, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_50

    :cond_4f
    invoke-static {v7, v8, v7, v6}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_50
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v8, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v6, -0x2719fda

    invoke-virtual {v8, v6}, LJ/p;->V(I)V

    invoke-static {v1, v0}, Lr2/l;->C(ILjava/util/List;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v2, v7}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v9

    invoke-static {v5}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    sget-object v11, LV/b;->m:LV/h;

    const/4 v12, 0x6

    invoke-static {v10, v11, v8, v12}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v10

    iget v11, v8, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v8, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v9

    sget-object v14, Lu0/k;->c:Lu0/j;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v12, v8, LJ/p;->O:Z

    if-eqz v12, :cond_51

    invoke-virtual {v8, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_3d

    :cond_51
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_3d
    sget-object v12, Lu0/j;->f:Lu0/h;

    invoke-static {v12, v8, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v8, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    iget-boolean v12, v8, LJ/p;->O:Z

    if-nez v12, :cond_52

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_53

    :cond_52
    invoke-static {v11, v8, v11, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_53
    sget-object v10, Lu0/j;->d:Lu0/h;

    invoke-static {v10, v8, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v9, 0x38908ec2

    invoke-virtual {v8, v9}, LJ/p;->V(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_3e
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_58

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/ar/music/app/data/Track;

    invoke-static {v7}, Lt/f0;->c(F)LV/q;

    move-result-object v16

    const v11, 0x63c57d4a

    invoke-virtual {v8, v11}, LJ/p;->V(I)V

    and-int/lit8 v11, v42, 0x70

    const/16 v12, 0x20

    if-eq v11, v12, :cond_55

    and-int/lit8 v11, v42, 0x40

    if-eqz v11, :cond_54

    invoke-virtual {v8, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_54

    goto :goto_3f

    :cond_54
    const/4 v11, 0x0

    goto :goto_40

    :cond_55
    :goto_3f
    const/4 v11, 0x1

    :goto_40
    invoke-virtual {v8, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v11, v13

    invoke-virtual {v8, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v11, v13

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v11, :cond_57

    if-ne v13, v4, :cond_56

    goto :goto_41

    :cond_56
    const/4 v11, 0x0

    goto :goto_42

    :cond_57
    :goto_41
    new-instance v13, LV1/r1;

    const/4 v11, 0x0

    invoke-direct {v13, v15, v10, v0, v11}, LV1/r1;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;Ljava/util/List;I)V

    invoke-virtual {v8, v13}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_42
    move-object/from16 v20, v13

    check-cast v20, LD2/a;

    invoke-virtual {v8, v11}, LJ/p;->q(Z)V

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v17, 0x0

    const/16 v21, 0x7

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v16

    const/16 v13, 0x16

    int-to-float v13, v13

    new-instance v14, Lt/Z;

    invoke-direct {v14, v5, v5, v5, v5}, Lt/Z;-><init>(FFFF)V

    const/4 v12, 0x5

    int-to-float v7, v12

    new-instance v12, LV1/A1;

    move-object/from16 v25, v0

    move-object/from16 v0, v65

    move-object/from16 v11, v66

    invoke-direct {v12, v10, v0, v11}, LV1/A1;-><init>(Lcom/ar/music/app/data/Track;LW1/b;LW1/a;)V

    const v10, -0x7856907c

    invoke-static {v10, v12, v8}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v21

    const/16 v24, 0x10

    const/16 v20, 0x0

    const v23, 0x30db0

    move/from16 v17, v13

    move-object/from16 v18, v14

    move/from16 v19, v7

    move-object/from16 v22, p2

    invoke-static/range {v16 .. v24}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    move-object/from16 v0, v25

    const/high16 v7, 0x3f800000    # 1.0f

    goto/16 :goto_3e

    :cond_58
    move-object/from16 v25, v0

    move-object/from16 v0, v65

    move-object/from16 v11, v66

    const/4 v7, 0x0

    invoke-virtual {v8, v7}, LJ/p;->q(Z)V

    const v9, 0x3891166d

    invoke-virtual {v8, v9}, LJ/p;->V(I)V

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    const/4 v9, 0x1

    if-ne v6, v9, :cond_59

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v6}, Lt/f0;->c(F)LV/q;

    move-result-object v10

    invoke-static {v8, v10}, Lt/b;->b(LJ/p;LV/q;)V

    goto :goto_43

    :cond_59
    const/high16 v6, 0x3f800000    # 1.0f

    :goto_43
    invoke-virtual {v8, v7}, LJ/p;->q(Z)V

    invoke-virtual {v8, v9}, LJ/p;->q(Z)V

    move-object/from16 v65, v0

    move-object/from16 v66, v11

    move-object/from16 v0, v25

    goto/16 :goto_3c

    :cond_5a
    const/4 v7, 0x0

    const/4 v9, 0x1

    invoke-virtual {v8, v7}, LJ/p;->q(Z)V

    invoke-virtual {v8, v9}, LJ/p;->q(Z)V

    goto :goto_44

    :cond_5b
    move-object v8, v9

    :goto_44
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_5c

    new-instance v1, LV1/g;

    move/from16 v2, p3

    const/4 v4, 0x4

    invoke-direct {v1, v3, v15, v2, v4}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_5c
    return-void
.end method

.method public static final h(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V
    .locals 15

    move v4, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p3

    const v1, -0x359d2b47

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v4, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p4

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v4

    goto :goto_1

    :cond_1
    move-object/from16 v1, p4

    move v3, v4

    :goto_1
    and-int/lit8 v5, v4, 0x30

    if-nez v5, :cond_4

    and-int/lit8 v5, v4, 0x40

    if-nez v5, :cond_2

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_2

    :cond_2
    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_2
    if-eqz v5, :cond_3

    const/16 v5, 0x20

    goto :goto_3

    :cond_3
    const/16 v5, 0x10

    :goto_3
    or-int/2addr v3, v5

    :cond_4
    and-int/lit16 v5, v4, 0x180

    if-nez v5, :cond_7

    and-int/lit16 v5, v4, 0x200

    if-nez v5, :cond_5

    invoke-virtual/range {p1 .. p2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    goto :goto_4

    :cond_5
    invoke-virtual/range {p1 .. p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    :goto_4
    if-eqz v5, :cond_6

    const/16 v5, 0x100

    goto :goto_5

    :cond_6
    const/16 v5, 0x80

    :goto_5
    or-int/2addr v3, v5

    :cond_7
    and-int/lit16 v3, v3, 0x93

    const/16 v5, 0x92

    if-ne v3, v5, :cond_9

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    goto :goto_9

    :cond_9
    :goto_6
    invoke-static/range {p1 .. p1}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/16 v3, 0xa4

    :goto_7
    int-to-float v3, v3

    move v9, v3

    goto :goto_8

    :cond_a
    const/16 v3, 0xc4

    goto :goto_7

    :goto_8
    const/16 v3, 0xc

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    new-instance v12, LV1/t1;

    const/4 v10, 0x1

    move-object v5, v12

    move-object/from16 v6, p4

    move-object/from16 v7, p3

    move-object/from16 v8, p2

    invoke-direct/range {v5 .. v10}, LV1/t1;-><init>(Ljava/util/List;LV1/j4;LV1/S2;FI)V

    const v5, 0x531f9f4

    invoke-static {v5, v12, v0}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v12

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    const v13, 0x1801b0

    const/16 v14, 0x39

    move-object v6, v11

    move-object v7, v3

    move-object v11, v12

    move-object/from16 v12, p1

    invoke-static/range {v5 .. v14}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    :goto_9
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v6

    if-eqz v6, :cond_b

    new-instance v7, LV1/s1;

    const/4 v5, 0x2

    move-object v0, v7

    move-object/from16 v1, p4

    move-object/from16 v2, p3

    move-object/from16 v3, p2

    move v4, p0

    invoke-direct/range {v0 .. v5}, LV1/s1;-><init>(Ljava/util/List;LV1/j4;LV1/S2;II)V

    iput-object v7, v6, LJ/s0;->d:LD2/e;

    :cond_b
    return-void
.end method

.method public static final i(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v11, p2

    move/from16 v12, p3

    const v2, -0x1fddeaed

    invoke-virtual {v11, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v12, 0x6

    if-nez v2, :cond_2

    and-int/lit8 v2, v12, 0x8

    if-nez v2, :cond_0

    invoke-virtual {v11, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_0

    :cond_0
    invoke-virtual {v11, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_0
    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_1

    :cond_1
    const/4 v2, 0x2

    :goto_1
    or-int/2addr v2, v12

    goto :goto_2

    :cond_2
    move v2, v12

    :goto_2
    and-int/lit8 v3, v12, 0x30

    const/16 v10, 0x20

    if-nez v3, :cond_5

    and-int/lit8 v3, v12, 0x40

    if-nez v3, :cond_3

    invoke-virtual {v11, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_3

    :cond_3
    invoke-virtual {v11, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    :goto_3
    if-eqz v3, :cond_4

    move v3, v10

    goto :goto_4

    :cond_4
    const/16 v3, 0x10

    :goto_4
    or-int/2addr v2, v3

    :cond_5
    move v13, v2

    and-int/lit8 v2, v13, 0x13

    const/16 v3, 0x12

    if-ne v2, v3, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    goto/16 :goto_b

    :cond_7
    :goto_5
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v11, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v11, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/b;

    iget-object v14, v0, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v2

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v3

    const/4 v15, 0x1

    if-ne v3, v15, :cond_8

    const-string v3, "playlist"

    goto :goto_6

    :cond_8
    const-string v3, "playlists"

    :goto_6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " personal "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const v3, 0x7525e2c9

    invoke-virtual {v11, v3}, LJ/p;->V(I)V

    and-int/lit8 v9, v13, 0x70

    const/4 v8, 0x0

    if-eq v9, v10, :cond_a

    and-int/lit8 v3, v13, 0x40

    if-eqz v3, :cond_9

    invoke-virtual {v11, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    goto :goto_7

    :cond_9
    move v3, v8

    goto :goto_8

    :cond_a
    :goto_7
    move v3, v15

    :goto_8
    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v7, LJ/l;->a:LJ/W;

    if-nez v3, :cond_b

    if-ne v4, v7, :cond_c

    :cond_b
    new-instance v4, LV1/c1;

    const/4 v3, 0x3

    invoke-direct {v4, v1, v3}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v11, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object v6, v4

    check-cast v6, LD2/a;

    invoke-virtual {v11, v8}, LJ/p;->q(Z)V

    const/4 v4, 0x0

    const-string v5, "New playlist"

    const-string v3, "Made by you"

    const/16 v16, 0xc30

    const/16 v17, 0x4

    move-object v15, v7

    move-object/from16 v7, p2

    move/from16 v8, v16

    move v12, v9

    move/from16 v9, v17

    invoke-static/range {v2 .. v9}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_11

    const v2, 0x2f9796cb

    invoke-virtual {v11, v2}, LJ/p;->V(I)V

    const v2, 0x75260ca9

    invoke-virtual {v11, v2}, LJ/p;->V(I)V

    if-eq v12, v10, :cond_e

    and-int/lit8 v2, v13, 0x40

    if-eqz v2, :cond_d

    invoke-virtual {v11, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    goto :goto_9

    :cond_d
    const/16 v18, 0x0

    goto :goto_a

    :cond_e
    :goto_9
    const/16 v18, 0x1

    :goto_a
    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v18, :cond_f

    if-ne v2, v15, :cond_10

    :cond_f
    new-instance v2, LV1/c1;

    const/4 v3, 0x4

    invoke-direct {v2, v1, v3}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v11, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object v6, v2

    check-cast v6, LD2/a;

    const/4 v12, 0x0

    invoke-virtual {v11, v12}, LJ/p;->q(Z)V

    invoke-static {}, Landroid/support/v4/media/session/b;->P()Li0/f;

    move-result-object v7

    const/4 v4, 0x0

    const-string v5, "New playlist"

    const-string v2, "Build your first playlist"

    const-string v3, "Collect songs you love into a personal playlist. Name it, add tracks from any menu, and it stays on this device."

    const/16 v9, 0xc36

    const/4 v10, 0x4

    move-object/from16 v8, p2

    invoke-static/range {v2 .. v10}, LV1/C0;->f(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;Li0/f;LJ/p;II)V

    invoke-virtual {v11, v12}, LJ/p;->q(Z)V

    goto :goto_b

    :cond_11
    const/4 v12, 0x0

    const v2, 0x2f9d15c8

    invoke-virtual {v11, v2}, LJ/p;->V(I)V

    shl-int/lit8 v2, v13, 0x3

    and-int/lit8 v3, v2, 0x70

    or-int/lit16 v3, v3, 0x240

    and-int/lit16 v2, v2, 0x380

    or-int/2addr v2, v3

    invoke-static {v2, v11, v1, v0, v14}, LV1/B1;->h(ILJ/p;LV1/S2;LV1/j4;Ljava/util/List;)V

    invoke-virtual {v11, v12}, LJ/p;->q(Z)V

    :goto_b
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v2

    if-eqz v2, :cond_12

    new-instance v3, LV1/g;

    const/4 v4, 0x5

    move/from16 v5, p3

    invoke-direct {v3, v0, v1, v5, v4}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v3, v2, LJ/s0;->d:LD2/e;

    :cond_12
    return-void
.end method
