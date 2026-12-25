.class public final LV1/W2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:LV1/j4;

.field public final synthetic e:Lcom/ar/music/app/data/Track;

.field public final synthetic f:LD2/a;

.field public final synthetic g:LW1/b;

.field public final synthetic h:LW1/a;

.field public final synthetic i:LJ/c0;

.field public final synthetic j:LV1/S2;

.field public final synthetic k:LV1/i4;


# direct methods
.method public constructor <init>(LV1/j4;Lcom/ar/music/app/data/Track;LD2/a;LW1/b;LW1/a;LJ/c0;LV1/S2;LV1/i4;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/W2;->d:LV1/j4;

    iput-object p2, p0, LV1/W2;->e:Lcom/ar/music/app/data/Track;

    iput-object p3, p0, LV1/W2;->f:LD2/a;

    iput-object p4, p0, LV1/W2;->g:LW1/b;

    iput-object p5, p0, LV1/W2;->h:LW1/a;

    iput-object p6, p0, LV1/W2;->i:LJ/c0;

    iput-object p7, p0, LV1/W2;->j:LV1/S2;

    iput-object p8, p0, LV1/W2;->k:LV1/i4;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 103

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

    const/16 v1, 0x11

    and-int/2addr v2, v1

    const/16 v14, 0x10

    if-ne v2, v14, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_2b

    :cond_1
    :goto_0
    sget-object v13, LV/n;->a:LV/n;

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v13, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    sget-object v12, Lt/i;->c:Lt/c;

    sget-object v10, LV/b;->p:LV/g;

    const/4 v9, 0x0

    invoke-static {v12, v10, v15, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_2

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v6, Lu0/j;->e:Lu0/h;

    invoke-static {v6, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v3, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v4, v15, v4, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v14, Lu0/j;->d:Lu0/h;

    invoke-static {v14, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v13, v11}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0x14

    int-to-float v3, v3

    const/16 v4, 0xc

    int-to-float v4, v4

    const/16 v1, 0x12

    int-to-float v1, v1

    const/16 v9, 0xa

    int-to-float v9, v9

    invoke-static {v2, v3, v1, v4, v9}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v1

    sget-object v2, LV/b;->m:LV/h;

    sget-object v3, Lt/i;->a:Lt/g0;

    move/from16 v16, v9

    const/16 v9, 0x30

    invoke-static {v3, v2, v15, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_5

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v7, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v2, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    invoke-static {v3, v15, v3, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v14, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    const/4 v9, 0x0

    invoke-static {v12, v10, v15, v9}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v11, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v1

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v9, v15, LJ/p;->O:Z

    if-eqz v9, :cond_8

    invoke-virtual {v15, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_3

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_3
    invoke-static {v7, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v6, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v15, LJ/p;->O:Z

    if-nez v1, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    :cond_9
    invoke-static {v11, v15, v11, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v14, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/W2;->i:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    const-string v11, "root"

    invoke-static {v2, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b

    const-string v2, "Track options"

    goto :goto_4

    :cond_b
    const-string v2, "Add to playlist"

    :goto_4
    const/4 v9, 0x0

    const/16 v19, 0x6

    const/4 v3, 0x0

    const/16 v20, 0x0

    move/from16 v27, v4

    move-object/from16 v4, v20

    move-object/from16 v28, v5

    move-object v5, v15

    move-object/from16 v29, v6

    move v6, v9

    move-object v9, v7

    move/from16 v7, v19

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x4

    int-to-float v2, v2

    invoke-static {v13, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    iget-object v6, v0, LV1/W2;->e:Lcom/ar/music/app/data/Track;

    if-eqz v3, :cond_c

    invoke-virtual {v6}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v3

    :goto_5
    move-object/from16 v22, v3

    goto :goto_6

    :cond_c
    const-string v3, "Choose a playlist"

    goto :goto_5

    :goto_6
    iget-object v7, v0, LV1/W2;->g:LW1/b;

    iget-object v3, v7, LW1/b;->h:LD0/J;

    const/16 v4, 0x18

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v33

    const/16 v43, 0x0

    const v44, 0xfffffd

    const-wide/16 v31, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    move-object/from16 v30, v3

    invoke-static/range {v30 .. v44}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    iget-object v4, v0, LV1/W2;->h:LW1/a;

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v19, v6

    iget-wide v5, v4, LW1/a;->b:J

    move-object/from16 v45, v4

    move-wide v4, v5

    const-wide/16 v20, 0x0

    move-object/from16 v46, v7

    move-object/from16 v30, v19

    move-wide/from16 v6, v20

    const/16 v19, 0x0

    move-object/from16 v47, v8

    move-object/from16 v8, v19

    move-object/from16 v49, v9

    move/from16 v50, v16

    move-object/from16 v9, v19

    const/16 v16, 0x0

    move-object/from16 v51, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v53, v11

    move-object/from16 v52, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v54, v13

    move-object/from16 v13, v16

    move-object/from16 v55, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move/from16 v56, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x3

    int-to-float v2, v2

    move-object/from16 v15, v54

    invoke-static {v15, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v14, p1

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    move-object/from16 v13, v53

    invoke-static {v2, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const-string v11, " \u00b7 "

    const-string v31, "Single"

    if-eqz v2, :cond_e

    invoke-virtual/range {v30 .. v30}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {v30 .. v30}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_d

    move-object/from16 v3, v31

    :cond_d
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_7

    :cond_e
    const-string v2, "Plays in your personal collection"

    :goto_7
    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v12, v45

    iget-wide v4, v12, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v58, v11

    move-object/from16 v57, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v59, v13

    move-object/from16 v13, v16

    move-object/from16 p1, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v60, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v3, v46

    iget-object v6, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x0

    move-object/from16 v23, p1

    move-object/from16 v61, v3

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v15, 0x1

    move-object/from16 v14, p1

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v2

    const/16 v3, 0x22

    int-to-float v8, v3

    const/16 v3, 0x11

    int-to-float v9, v3

    const v3, 0x2f51b7c1

    invoke-virtual {v14, v3}, LJ/p;->V(I)V

    iget-object v13, v0, LV1/W2;->f:LD2/a;

    invoke-virtual {v14, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v12, LJ/l;->a:LJ/W;

    if-nez v3, :cond_f

    if-ne v4, v12, :cond_10

    :cond_f
    new-instance v4, LV1/a;

    const/4 v3, 0x3

    invoke-direct {v4, v13, v3}, LV1/a;-><init>(LD2/a;I)V

    invoke-virtual {v14, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v11, 0x0

    invoke-virtual {v14, v11}, LJ/p;->q(Z)V

    const v16, 0xd80c00

    const/16 v17, 0x334

    const/4 v4, 0x0

    const-string v5, "Close menu"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/16 v18, 0x0

    move/from16 v11, v18

    move-object/from16 v62, v12

    move-object v12, v14

    move-object/from16 v63, v13

    move/from16 v13, v16

    move-object v0, v14

    move/from16 v14, v17

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    const/16 v2, 0x10

    int-to-float v14, v2

    const/4 v2, 0x2

    const/4 v3, 0x0

    move-object/from16 v13, v60

    invoke-static {v13, v14, v3, v2}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v2

    const/4 v11, 0x6

    const/4 v12, 0x0

    invoke-static {v11, v12, v0, v2}, LV1/C0;->e(IILJ/p;LV/q;)V

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    move-object/from16 v4, v59

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    sget-object v10, LV/b;->n:LV/h;

    const/16 v4, 0x8

    move-object v8, v0

    move-object/from16 v0, p0

    iget-object v7, v0, LV1/W2;->d:LV1/j4;

    iget-object v6, v0, LV1/W2;->j:LV1/S2;

    if-eqz v2, :cond_33

    const v2, -0x61c8d94f

    invoke-virtual {v8, v2}, LJ/p;->V(I)V

    iget-object v2, v7, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v2}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v2

    invoke-virtual/range {v30 .. v30}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v2, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v14

    iget-object v2, v7, LV1/j4;->g:Ljava/util/List;

    if-eqz v2, :cond_12

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_12

    :cond_11
    move/from16 v16, v12

    goto :goto_9

    :cond_12
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_11

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v5}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {v30 .. v30}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_13

    move/from16 v16, v15

    goto :goto_9

    :cond_13
    const/4 v3, 0x0

    goto :goto_8

    :goto_9
    invoke-virtual/range {v30 .. v30}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v7, LV1/j4;->j:Ljava/util/Set;

    invoke-interface {v3, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v17

    invoke-virtual/range {v30 .. v30}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v7, LV1/j4;->k:Ljava/util/Map;

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    if-eqz v2, :cond_14

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v3

    goto :goto_a

    :cond_14
    const/4 v3, 0x0

    :goto_a
    const/16 v2, 0x64

    int-to-float v2, v2

    mul-float/2addr v3, v2

    float-to-int v7, v3

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v13, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v8}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v3

    invoke-static {v2, v3}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v2

    int-to-float v4, v4

    move/from16 v3, v50

    invoke-static {v2, v3, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    sget-object v5, Lt/i;->c:Lt/c;

    move-object/from16 p1, v10

    move-object/from16 v10, v51

    invoke-static {v5, v10, v8, v12}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v5

    iget v10, v8, LJ/p;->P:I

    invoke-virtual {v8}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v8, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v18, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual {v8}, LJ/p;->Z()V

    iget-boolean v15, v8, LJ/p;->O:Z

    if-eqz v15, :cond_15

    invoke-virtual {v8, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_b

    :cond_15
    invoke-virtual {v8}, LJ/p;->i0()V

    :goto_b
    sget-object v15, Lu0/j;->f:Lu0/h;

    invoke-static {v15, v8, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v8, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    iget-boolean v12, v8, LJ/p;->O:Z

    if-nez v12, :cond_16

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    move/from16 v50, v3

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v12, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_17

    goto :goto_c

    :cond_16
    move/from16 v50, v3

    :goto_c
    invoke-static {v10, v8, v10, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_17
    sget-object v12, Lu0/j;->d:Lu0/h;

    invoke-static {v12, v8, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lp3/l;->K()Li0/f;

    move-result-object v2

    const v3, 0x2f521238

    invoke-virtual {v8, v3}, LJ/p;->V(I)V

    invoke-virtual {v8, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    move-object/from16 v10, v30

    invoke-virtual {v8, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v19

    or-int v3, v3, v19

    move-object/from16 v19, v9

    move-object/from16 v9, v63

    invoke-virtual {v8, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v20

    or-int v3, v3, v20

    move/from16 v20, v4

    invoke-virtual {v8}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_19

    move-object/from16 v3, v62

    if-ne v4, v3, :cond_18

    goto :goto_d

    :cond_18
    move-object/from16 v62, v3

    goto :goto_e

    :cond_19
    move-object/from16 v3, v62

    :goto_d
    new-instance v4, LV1/V2;

    move-object/from16 v62, v3

    const/4 v3, 0x0

    invoke-direct {v4, v6, v10, v9, v3}, LV1/V2;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;LD2/a;I)V

    invoke-virtual {v8, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_e
    move-object/from16 v21, v4

    check-cast v21, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v8, v3}, LJ/p;->q(Z)V

    const-string v3, "Play next"

    const/4 v4, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x30

    const/16 v25, 0x1c

    move/from16 v64, v50

    move-object/from16 v65, v62

    move/from16 v66, v20

    move-object/from16 v67, v5

    move/from16 v5, v22

    move-object/from16 v68, v6

    move-object/from16 v6, v23

    move/from16 v69, v7

    move-object/from16 v7, v21

    move-object/from16 v30, v8

    move-object/from16 v70, v9

    move-object/from16 v71, v19

    move/from16 v9, v24

    move-object/from16 p2, v12

    move-object v12, v10

    move-object/from16 v102, v15

    move-object/from16 v15, p1

    move-object/from16 p1, v102

    move/from16 v10, v25

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    invoke-static {}, Lm0/d;->T()Li0/f;

    move-result-object v2

    const v3, 0x2f521fda

    move-object/from16 v10, v30

    invoke-virtual {v10, v3}, LJ/p;->V(I)V

    move-object/from16 v9, v68

    invoke-virtual {v10, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v10, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    move-object/from16 v8, v70

    invoke-virtual {v10, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v7, v65

    if-nez v3, :cond_1a

    if-ne v4, v7, :cond_1b

    :cond_1a
    new-instance v4, LV1/V2;

    const/4 v3, 0x1

    invoke-direct {v4, v9, v12, v8, v3}, LV1/V2;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;LD2/a;I)V

    invoke-virtual {v10, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    move-object/from16 v19, v4

    check-cast v19, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v10, v3}, LJ/p;->q(Z)V

    const-string v3, "Add to queue"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v20, 0x30

    const/16 v21, 0x1c

    move-object/from16 v72, v7

    move-object/from16 v7, v19

    move-object/from16 v73, v8

    move-object v8, v10

    move-object/from16 v74, v9

    move/from16 v9, v20

    move-object/from16 v25, v11

    move-object v11, v10

    move/from16 v10, v21

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    if-eqz v16, :cond_1c

    invoke-static {}, LE1/b;->J()Li0/f;

    move-result-object v2

    goto :goto_f

    :cond_1c
    invoke-static {}, LG2/a;->y()Li0/f;

    move-result-object v2

    :goto_f
    if-eqz v17, :cond_1d

    const-string v3, "Downloading\u2026 "

    const-string v4, "%"

    move/from16 v5, v69

    invoke-static {v3, v4, v5}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v3

    :goto_10
    const/16 v18, 0x1

    goto :goto_11

    :cond_1d
    if-eqz v16, :cond_1e

    const-string v3, "Remove download"

    goto :goto_10

    :cond_1e
    const-string v3, "Download high quality"

    goto :goto_10

    :goto_11
    xor-int/lit8 v5, v17, 0x1

    const/16 v17, 0x0

    if-eqz v16, :cond_1f

    new-instance v4, Lc0/u;

    move-object/from16 v10, v57

    iget-wide v6, v10, LW1/a;->k:J

    invoke-direct {v4, v6, v7}, Lc0/u;-><init>(J)V

    move-object v6, v4

    goto :goto_12

    :cond_1f
    move-object/from16 v10, v57

    move-object/from16 v6, v17

    :goto_12
    const v4, 0x2f526a1e

    invoke-virtual {v11, v4}, LJ/p;->V(I)V

    move-object/from16 v9, v74

    invoke-virtual {v11, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v11, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v4, v7

    move-object/from16 v8, v73

    invoke-virtual {v11, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v4, v7

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_21

    move-object/from16 v4, v72

    if-ne v7, v4, :cond_20

    goto :goto_13

    :cond_20
    move-object/from16 v62, v4

    goto :goto_14

    :cond_21
    move-object/from16 v4, v72

    :goto_13
    new-instance v7, LV1/V2;

    move-object/from16 v62, v4

    const/4 v4, 0x2

    invoke-direct {v7, v9, v12, v8, v4}, LV1/V2;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;LD2/a;I)V

    invoke-virtual {v11, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :goto_14
    check-cast v7, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v11, v4}, LJ/p;->q(Z)V

    const/4 v4, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x4

    move-object/from16 v75, v62

    move-object/from16 v76, v8

    move-object v8, v11

    move-object/from16 v77, v9

    move/from16 v9, v16

    move-object/from16 v16, v15

    move-object v15, v10

    move/from16 v10, v19

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    if-eqz v14, :cond_22

    invoke-static {}, Lp3/d;->B()Li0/f;

    move-result-object v2

    goto :goto_15

    :cond_22
    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v2

    :goto_15
    if-eqz v14, :cond_23

    const-string v3, "Remove from Liked Songs"

    goto :goto_16

    :cond_23
    const-string v3, "Add to Liked Songs"

    :goto_16
    if-eqz v14, :cond_24

    new-instance v4, Lc0/u;

    iget-wide v5, v15, LW1/a;->h:J

    invoke-direct {v4, v5, v6}, Lc0/u;-><init>(J)V

    move-object v6, v4

    goto :goto_17

    :cond_24
    move-object/from16 v6, v17

    :goto_17
    const v4, 0x2f52985a

    invoke-virtual {v11, v4}, LJ/p;->V(I)V

    move-object/from16 v14, v77

    invoke-virtual {v11, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v11, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    move-object/from16 v10, v76

    invoke-virtual {v11, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v4, v5

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v9, v75

    if-nez v4, :cond_25

    if-ne v5, v9, :cond_26

    :cond_25
    new-instance v5, LV1/V2;

    const/4 v4, 0x3

    invoke-direct {v5, v14, v12, v10, v4}, LV1/V2;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;LD2/a;I)V

    invoke-virtual {v11, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_26
    move-object v7, v5

    check-cast v7, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v11, v4}, LJ/p;->q(Z)V

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v17, 0x0

    const/16 v19, 0xc

    move-object v8, v11

    move-object/from16 v78, v9

    move/from16 v9, v17

    move-object/from16 v45, v15

    move-object v15, v10

    move/from16 v10, v19

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    invoke-static {}, Landroid/support/v4/media/session/b;->P()Li0/f;

    move-result-object v2

    invoke-static {}, Lp3/l;->D()Li0/f;

    move-result-object v4

    const v3, 0x2f52aa6c

    invoke-virtual {v11, v3}, LJ/p;->V(I)V

    invoke-virtual {v11, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v10, v78

    if-nez v3, :cond_27

    if-ne v5, v10, :cond_28

    :cond_27
    new-instance v5, LV1/m;

    const/16 v3, 0xa

    invoke-direct {v5, v1, v3}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v11, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_28
    move-object v7, v5

    check-cast v7, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    const-string v3, "Add to playlist"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v9, 0x30

    const/16 v1, 0x18

    move-object v8, v11

    move-object/from16 v54, v13

    move-object v13, v10

    move v10, v1

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    const v1, 0x2f52b199

    invoke-virtual {v11, v1}, LJ/p;->V(I)V

    iget-object v1, v0, LV1/W2;->k:LV1/i4;

    iget-object v2, v1, LV1/i4;->b:Ljava/lang/Integer;

    if-eqz v2, :cond_2b

    invoke-static {}, LE1/b;->R()Li0/f;

    move-result-object v2

    const v3, 0x2f52c064

    invoke-virtual {v11, v3}, LJ/p;->V(I)V

    invoke-virtual {v11, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v11, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v11, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_29

    if-ne v4, v13, :cond_2a

    :cond_29
    new-instance v4, LV1/P0;

    const/4 v3, 0x3

    invoke-direct {v4, v14, v1, v15, v3}, LV1/P0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v11, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2a
    move-object v7, v4

    check-cast v7, LD2/a;

    const/4 v3, 0x0

    invoke-virtual {v11, v3}, LJ/p;->q(Z)V

    const-string v3, "Remove from queue"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v9, 0x30

    const/16 v10, 0x1c

    move-object v8, v11

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    :cond_2b
    const/4 v2, 0x0

    invoke-virtual {v11, v2}, LJ/p;->q(Z)V

    const v2, 0x2f52e131

    invoke-virtual {v11, v2}, LJ/p;->V(I)V

    iget-object v2, v1, LV1/i4;->c:Ljava/lang/String;

    if-eqz v2, :cond_2e

    invoke-static {}, LE1/b;->R()Li0/f;

    move-result-object v2

    const v3, 0x2f52f0f4

    invoke-virtual {v11, v3}, LJ/p;->V(I)V

    invoke-virtual {v11, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v11, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v11, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v11, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_2c

    if-ne v4, v13, :cond_2d

    :cond_2c
    new-instance v4, LV1/o0;

    const/16 v24, 0x2

    move-object/from16 v19, v4

    move-object/from16 v20, v14

    move-object/from16 v21, v1

    move-object/from16 v22, v12

    move-object/from16 v23, v15

    invoke-direct/range {v19 .. v24}, LV1/o0;-><init>(LV1/S2;Ljava/lang/Object;Lcom/ar/music/app/data/Track;LD2/a;I)V

    invoke-virtual {v11, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_2d
    move-object v7, v4

    check-cast v7, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    const-string v3, "Remove from this playlist"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v9, 0x30

    const/16 v10, 0x1c

    move-object v8, v11

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    :cond_2e
    const/4 v1, 0x0

    invoke-virtual {v11, v1}, LJ/p;->q(Z)V

    move-object/from16 v13, v54

    move/from16 v9, v64

    move/from16 v2, v66

    invoke-static {v13, v9, v2}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    const/4 v8, 0x6

    invoke-static {v8, v1, v11, v3}, LV1/C0;->e(IILJ/p;LV/q;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v13, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    int-to-float v4, v8

    move/from16 v5, v27

    invoke-static {v3, v5, v4}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    invoke-static {v2}, Lt/i;->h(F)Lt/f;

    move-result-object v2

    const/16 v4, 0x36

    move-object/from16 v5, v16

    invoke-static {v2, v5, v11, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v4, v11, LJ/p;->P:I

    invoke-virtual {v11}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v11, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v11}, LJ/p;->Z()V

    iget-boolean v6, v11, LJ/p;->O:Z

    if-eqz v6, :cond_2f

    move-object/from16 v6, v25

    invoke-virtual {v11, v6}, LJ/p;->m(LD2/a;)V

    :goto_18
    move-object/from16 v6, p1

    goto :goto_19

    :cond_2f
    invoke-virtual {v11}, LJ/p;->i0()V

    goto :goto_18

    :goto_19
    invoke-static {v6, v11, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v2, v67

    invoke-static {v2, v11, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v11, LJ/p;->O:Z

    if-nez v2, :cond_30

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v2, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_31

    :cond_30
    move-object/from16 v2, v71

    goto :goto_1b

    :cond_31
    :goto_1a
    move-object/from16 v2, p2

    goto :goto_1c

    :goto_1b
    invoke-static {v4, v11, v4, v2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_1a

    :goto_1c
    invoke-static {v2, v11, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LG2/a;->z()Li0/f;

    move-result-object v2

    const/16 v3, 0xe

    int-to-float v3, v3

    invoke-static {v13, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    const/4 v3, 0x0

    const/16 v8, 0x1b0

    move-object/from16 v9, v45

    iget-wide v5, v9, LW1/a;->d:J

    move-object v7, v11

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    invoke-virtual {v12}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_32

    move-object/from16 v2, v31

    :cond_32
    invoke-static {v12}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/ar/music/app/data/ModelsKt;->moodLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-object/from16 v2, v58

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " \u00b7 AR Stream"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-wide/high16 v3, 0x4027000000000000L    # 11.5

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v22

    const/16 v32, 0x0

    const v33, 0xfffffd

    move-object/from16 v3, v61

    iget-object v3, v3, LW1/b;->k:LD0/J;

    const-wide/16 v20, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    move-object/from16 v19, v3

    invoke-static/range {v19 .. v33}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    iget-wide v4, v9, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v14, 0x0

    move-object v1, v11

    move-wide v11, v14

    const/4 v14, 0x0

    move-object v15, v13

    move-object v13, v14

    const-wide/16 v16, 0x0

    move-object/from16 v79, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v11, 0x1

    invoke-virtual {v1, v11}, LJ/p;->q(Z)V

    move/from16 v3, v56

    move-object/from16 v2, v79

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v1, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v1, v11}, LJ/p;->q(Z)V

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    move-object v11, v1

    goto/16 :goto_2a

    :cond_33
    move-object/from16 v82, v6

    move-object v15, v8

    move-object/from16 v17, v10

    move v8, v11

    move-object v2, v13

    move/from16 v16, v14

    move/from16 v5, v27

    move/from16 v9, v50

    move-object/from16 v10, v51

    move/from16 v80, v56

    move-object/from16 v11, v57

    move-object/from16 v81, v61

    move-object/from16 v13, v62

    const/high16 v6, 0x3f800000    # 1.0f

    move v14, v12

    move-object/from16 v12, v30

    const v3, -0x61929059

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-static {v2, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v6

    invoke-static {v3, v6}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v3

    int-to-float v6, v4

    invoke-static {v3, v9, v6}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    move-object/from16 v4, v52

    invoke-static {v4, v10, v15, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    iget v8, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-eqz v0, :cond_34

    move-object/from16 v0, v47

    invoke-virtual {v15, v0}, LJ/p;->m(LD2/a;)V

    :goto_1d
    move-object/from16 v0, v49

    goto :goto_1e

    :cond_34
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_1d

    :goto_1e
    invoke-static {v0, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v0, v29

    invoke-static {v0, v15, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-nez v0, :cond_35

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v0, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_36

    :cond_35
    move-object/from16 v0, v28

    goto :goto_20

    :cond_36
    :goto_1f
    move-object/from16 v0, v55

    goto :goto_21

    :goto_20
    invoke-static {v8, v15, v8, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_1f

    :goto_21
    invoke-static {v0, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, LG2/a;->w()Li0/f;

    move-result-object v0

    const v3, 0x2f53b007

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    invoke-virtual {v15, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_37

    if-ne v4, v13, :cond_38

    :cond_37
    new-instance v4, LV1/m;

    const/16 v3, 0xb

    invoke-direct {v4, v1, v3}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v15, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_38
    move-object v1, v4

    check-cast v1, LD2/a;

    const/4 v14, 0x0

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const-string v3, "Back"

    const/4 v4, 0x0

    const/4 v8, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x30

    const/16 v20, 0x1c

    move-object v14, v2

    move-object v2, v0

    const/16 v0, 0xe

    move/from16 v83, v5

    move v5, v8

    move/from16 v84, v6

    const/high16 v8, 0x3f800000    # 1.0f

    move-object/from16 v6, v18

    move-object/from16 v62, v13

    move-object v13, v7

    move-object v7, v1

    move v1, v8

    const/16 v18, 0x6

    move-object v8, v15

    move v1, v9

    move/from16 v9, v19

    move-object/from16 v85, v10

    move/from16 v10, v20

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    const v2, 0x2f53b6d3

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    iget-object v2, v13, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_39

    int-to-float v2, v0

    invoke-static {v14, v2, v1}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    const-string v2, "No personal playlists yet. Create one in Your Library."

    iget-wide v4, v11, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v19, 0x0

    move-object/from16 v18, v11

    move-object/from16 v86, v12

    move-wide/from16 v11, v19

    const/16 v19, 0x0

    move-object v0, v13

    move-object/from16 v87, v62

    move-object/from16 v13, v19

    move-object/from16 v88, v14

    move/from16 v89, v16

    move-object/from16 v14, v19

    const-wide/16 v19, 0x0

    move-object/from16 p1, v15

    move-object/from16 v92, v17

    move-object/from16 v90, v18

    move-object/from16 v91, v63

    move-wide/from16 v15, v19

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v6, v81

    iget-object v7, v6, LW1/b;->k:LD0/J;

    move-object/from16 v22, v7

    const/16 v24, 0x36

    move-object/from16 v23, p1

    move-object/from16 v93, v6

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p1

    :goto_22
    const/4 v15, 0x0

    goto :goto_23

    :cond_39
    move-object/from16 v90, v11

    move-object/from16 v86, v12

    move-object v0, v13

    move-object/from16 v88, v14

    move/from16 v89, v16

    move-object/from16 v92, v17

    move-object/from16 v87, v62

    move-object/from16 v91, v63

    move-object/from16 v93, v81

    move-object v2, v15

    goto :goto_22

    :goto_23
    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    const v3, 0x2f53f496

    invoke-virtual {v2, v3}, LJ/p;->V(I)V

    iget-object v0, v0, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_24
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_46

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v14, v3

    check-cast v14, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v14}, Lcom/ar/music/app/data/UserPlaylist;->getPaletteKey()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/ar/music/app/data/ModelsKt;->paletteFor(Ljava/lang/String;)Lcom/ar/music/app/data/Palette;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ar/music/app/data/Palette;->getAccent()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v3

    move-object/from16 v13, v88

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v13, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v6

    const/16 v11, 0xe

    int-to-float v5, v11

    invoke-static {v5}, Lx/e;->a(F)Lx/d;

    move-result-object v5

    invoke-static {v6, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v16

    const v5, 0x5d39ef42    # 8.37375E17f

    invoke-virtual {v2, v5}, LJ/p;->V(I)V

    move-object/from16 v12, v82

    invoke-virtual {v2, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v2, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    move-object/from16 v10, v86

    invoke-virtual {v2, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    move-object/from16 v9, v91

    invoke-virtual {v2, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v8, v87

    if-nez v5, :cond_3a

    if-ne v6, v8, :cond_3b

    :cond_3a
    new-instance v6, LV1/o0;

    const/16 v24, 0x1

    move-object/from16 v19, v6

    move-object/from16 v20, v12

    move-object/from16 v21, v14

    move-object/from16 v22, v10

    move-object/from16 v23, v9

    invoke-direct/range {v19 .. v24}, LV1/o0;-><init>(LV1/S2;Ljava/lang/Object;Lcom/ar/music/app/data/Track;LD2/a;I)V

    invoke-virtual {v2, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3b
    move-object/from16 v20, v6

    check-cast v20, LD2/a;

    invoke-virtual {v2, v15}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v5

    const/16 v6, 0xb

    int-to-float v7, v6

    move/from16 v11, v83

    invoke-static {v5, v11, v7}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v5

    sget-object v7, Lt/i;->a:Lt/g0;

    move/from16 v27, v11

    move-object/from16 v68, v12

    move-object/from16 v12, v92

    const/16 v11, 0x30

    invoke-static {v7, v12, v2, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v7

    iget v6, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v2, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, Lu0/j;->b:Lu0/i;

    invoke-virtual {v2}, LJ/p;->Z()V

    move-object/from16 p2, v0

    iget-boolean v0, v2, LJ/p;->O:Z

    if-eqz v0, :cond_3c

    invoke-virtual {v2, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_25

    :cond_3c
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_25
    sget-object v0, Lu0/j;->f:Lu0/h;

    invoke-static {v0, v2, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v7, Lu0/j;->e:Lu0/h;

    invoke-static {v7, v2, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v11, Lu0/j;->g:Lu0/h;

    move-object/from16 v62, v8

    iget-boolean v8, v2, LJ/p;->O:Z

    if-nez v8, :cond_3d

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v63, v9

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_3e

    goto :goto_26

    :cond_3d
    move-object/from16 v63, v9

    :goto_26
    invoke-static {v6, v2, v6, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_3e
    sget-object v6, Lu0/j;->d:Lu0/h;

    invoke-static {v6, v2, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v5, 0x16

    int-to-float v5, v5

    invoke-static {v13, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    sget-object v8, Lx/e;->a:Lx/d;

    invoke-static {v5, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    const v9, 0x3e3851ec    # 0.18f

    move-object/from16 v30, v10

    invoke-static {v9, v3, v4}, Lc0/u;->c(FJ)J

    move-result-wide v9

    move-object/from16 v92, v12

    sget-object v12, Lc0/p;->a:LI0/E;

    invoke-static {v5, v9, v10, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    sget-object v9, LV/b;->h:LV/i;

    const/4 v10, 0x0

    invoke-static {v9, v10}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v9

    iget v10, v2, LJ/p;->P:I

    move-object/from16 p3, v14

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v2, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v2}, LJ/p;->Z()V

    move/from16 v50, v1

    iget-boolean v1, v2, LJ/p;->O:Z

    if-eqz v1, :cond_3f

    invoke-virtual {v2, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_27

    :cond_3f
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_27
    invoke-static {v0, v2, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v2, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v2, LJ/p;->O:Z

    if-nez v1, :cond_40

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v1, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_41

    :cond_40
    invoke-static {v10, v2, v10, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_41
    invoke-static {v6, v2, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move/from16 v1, v84

    invoke-static {v13, v1}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    invoke-static {v5, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    invoke-static {v5, v3, v4, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    const/4 v14, 0x0

    invoke-static {v3, v2, v14}, Lt/n;->a(LV/q;LJ/p;I)V

    const/4 v12, 0x1

    invoke-virtual {v2, v12}, LJ/p;->q(Z)V

    move/from16 v10, v50

    invoke-static {v13, v10}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v2, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v28, 0x3f800000    # 1.0f

    invoke-static/range {v28 .. v28}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    sget-object v4, Lt/i;->c:Lt/c;

    move-object/from16 v9, v85

    invoke-static {v4, v9, v2, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    iget v5, v2, LJ/p;->P:I

    invoke-virtual {v2}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {v2, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v2}, LJ/p;->Z()V

    iget-boolean v12, v2, LJ/p;->O:Z

    if-eqz v12, :cond_42

    invoke-virtual {v2, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_28

    :cond_42
    invoke-virtual {v2}, LJ/p;->i0()V

    :goto_28
    invoke-static {v0, v2, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v7, v2, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v2, LJ/p;->O:Z

    if-nez v0, :cond_43

    invoke-virtual {v2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v0, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_44

    :cond_43
    invoke-static {v5, v2, v5, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_44
    invoke-static {v6, v2, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {p3 .. p3}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v0

    sget-object v36, LI0/y;->i:LI0/y;

    const/16 v44, 0x0

    const v45, 0xfffffb

    move-object/from16 v15, v93

    iget-object v3, v15, LW1/b;->j:LD0/J;

    const-wide/16 v32, 0x0

    const-wide/16 v34, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const-wide/16 v41, 0x0

    const/16 v43, 0x0

    move-object/from16 v31, v3

    invoke-static/range {v31 .. v45}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v11, v90

    iget-wide v4, v11, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/16 v29, 0xb

    const/4 v8, 0x0

    move-object/from16 v12, v62

    const/16 v16, 0x0

    move-object/from16 v31, v9

    move-object/from16 v94, v63

    move-object/from16 v9, v16

    move/from16 v95, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v96, v11

    move-object/from16 v97, v12

    move-object/from16 v98, v68

    move-object/from16 v33, v92

    const/16 v32, 0x30

    const/16 v34, 0xe

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v99, v13

    move-object/from16 v13, v16

    move-object/from16 v35, p3

    move/from16 v17, v14

    move-object/from16 v14, v16

    const-wide/16 v18, 0x0

    move-object/from16 v100, v15

    move-wide/from16 v15, v18

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 p1, v2

    move-object v2, v0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {v35 .. v35}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual/range {v35 .. v35}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const/4 v15, 0x1

    if-ne v2, v15, :cond_45

    const-string v2, "track"

    goto :goto_29

    :cond_45
    const-string v2, "tracks"

    :goto_29
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static/range {v29 .. v29}, Lp3/l;->M(I)J

    move-result-wide v38

    const/16 v48, 0x0

    const v49, 0xfffffd

    move-object/from16 v0, v100

    iget-object v3, v0, LW1/b;->k:LD0/J;

    const-wide/16 v36, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const-wide/16 v43, 0x0

    const-wide/16 v45, 0x0

    const/16 v47, 0x0

    move-object/from16 v35, v3

    invoke-static/range {v35 .. v49}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v14, v96

    iget-wide v4, v14, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v101, v14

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

    move-object/from16 v11, p1

    const/4 v9, 0x1

    invoke-virtual {v11, v9}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->D()Li0/f;

    move-result-object v2

    move/from16 v10, v89

    move-object/from16 v12, v99

    invoke-static {v12, v10}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    const/4 v3, 0x0

    const/16 v8, 0x1b0

    move-object/from16 v13, v101

    iget-wide v5, v13, LW1/a;->d:J

    move-object v7, v11

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    invoke-virtual {v11, v9}, LJ/p;->q(Z)V

    move-object/from16 v93, v0

    move/from16 v84, v1

    move/from16 v89, v10

    move-object v2, v11

    move-object/from16 v88, v12

    move-object/from16 v90, v13

    move/from16 v83, v27

    move-object/from16 v86, v30

    move-object/from16 v85, v31

    move-object/from16 v92, v33

    move-object/from16 v91, v94

    move/from16 v1, v95

    move-object/from16 v87, v97

    move-object/from16 v82, v98

    const/4 v15, 0x0

    move-object/from16 v0, p2

    goto/16 :goto_24

    :cond_46
    move/from16 v95, v1

    move-object v11, v2

    move-object/from16 v98, v82

    move-object/from16 v97, v87

    move-object/from16 v12, v88

    move-object/from16 v94, v91

    invoke-virtual {v11}, LJ/p;->t()V

    const/4 v0, 0x6

    int-to-float v1, v0

    move/from16 v2, v95

    invoke-static {v12, v2, v1}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v2, v11, v1}, LV1/C0;->e(IILJ/p;LV/q;)V

    invoke-static {}, Lp3/l;->D()Li0/f;

    move-result-object v2

    const v0, 0x2f54c6ef

    invoke-virtual {v11, v0}, LJ/p;->V(I)V

    move-object/from16 v0, v94

    invoke-virtual {v11, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    move-object/from16 v3, v98

    invoke-virtual {v11, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    invoke-virtual {v11}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_47

    move-object/from16 v1, v97

    if-ne v4, v1, :cond_48

    :cond_47
    new-instance v4, LV1/Y0;

    invoke-direct {v4, v0, v3}, LV1/Y0;-><init>(LD2/a;LV1/S2;)V

    invoke-virtual {v11, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_48
    move-object v7, v4

    check-cast v7, LD2/a;

    invoke-virtual {v11}, LJ/p;->t()V

    const-string v3, "New playlist\u2026"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v9, 0x30

    const/16 v10, 0x1c

    move-object v8, v11

    invoke-static/range {v2 .. v10}, Landroid/support/v4/media/session/b;->f(Li0/f;Ljava/lang/String;Li0/f;ZLc0/u;LD2/a;LJ/p;II)V

    move/from16 v0, v80

    invoke-static {v12, v0}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v0

    invoke-static {v11, v0}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v11}, LJ/p;->s()V

    invoke-virtual {v11}, LJ/p;->t()V

    :goto_2a
    invoke-virtual {v11}, LJ/p;->s()V

    :goto_2b
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
