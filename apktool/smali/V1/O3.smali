.class public final LV1/O3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:LV1/S2;

.field public final synthetic h:Ljava/util/List;

.field public final synthetic i:Ljava/util/List;

.field public final synthetic j:LW1/b;

.field public final synthetic k:LW1/a;

.field public final synthetic l:J

.field public final synthetic m:Ljava/util/List;

.field public final synthetic n:Ljava/util/List;

.field public final synthetic o:I


# direct methods
.method public constructor <init>(ZZZLV1/S2;Ljava/util/List;Ljava/util/List;LW1/b;LW1/a;JLjava/util/List;Ljava/util/List;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/O3;->d:Z

    iput-boolean p2, p0, LV1/O3;->e:Z

    iput-boolean p3, p0, LV1/O3;->f:Z

    iput-object p4, p0, LV1/O3;->g:LV1/S2;

    iput-object p5, p0, LV1/O3;->h:Ljava/util/List;

    iput-object p6, p0, LV1/O3;->i:Ljava/util/List;

    iput-object p7, p0, LV1/O3;->j:LW1/b;

    iput-object p8, p0, LV1/O3;->k:LW1/a;

    iput-wide p9, p0, LV1/O3;->l:J

    iput-object p11, p0, LV1/O3;->m:Ljava/util/List;

    iput-object p12, p0, LV1/O3;->n:Ljava/util/List;

    iput p13, p0, LV1/O3;->o:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 32

    move-object/from16 v0, p0

    move-object/from16 v10, p1

    check-cast v10, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v10}, LJ/p;->Q()V

    goto/16 :goto_c

    :cond_1
    :goto_0
    sget-object v11, LV/n;->a:LV/n;

    sget-object v1, Lt/i;->c:Lt/c;

    sget-object v12, LV/b;->p:LV/g;

    const/4 v13, 0x0

    invoke-static {v1, v12, v10, v13}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v2, v10, LJ/p;->P:I

    invoke-virtual {v10}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v10, v11}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual {v10}, LJ/p;->Z()V

    iget-boolean v5, v10, LJ/p;->O:Z

    if-eqz v5, :cond_2

    invoke-virtual {v10, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v10}, LJ/p;->i0()V

    :goto_1
    sget-object v15, Lu0/j;->f:Lu0/h;

    invoke-static {v15, v10, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v10, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v1, v10, LJ/p;->O:Z

    if-nez v1, :cond_3

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    :cond_3
    invoke-static {v2, v10, v2, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v10, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v6, 0x3f800000    # 1.0f

    const/16 v5, 0x12

    const/16 v4, 0x1c

    iget-boolean v1, v0, LV1/O3;->d:Z

    iget-object v3, v0, LV1/O3;->g:LV1/S2;

    iget-object v2, v0, LV1/O3;->j:LW1/b;

    iget-object v13, v0, LV1/O3;->k:LW1/a;

    if-eqz v1, :cond_5

    const v1, 0x39abfb48

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    const/16 v16, 0x36

    const/16 v17, 0x1c

    const-string v1, "From your library and recent plays"

    const-string v18, "Your listening at a glance"

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 p2, v2

    move-object/from16 v2, v18

    move-object/from16 v23, v3

    move-object/from16 v3, v19

    move-object/from16 v24, v9

    move v9, v4

    move-object/from16 v4, v20

    move-object/from16 v5, v21

    move v9, v6

    move-object v6, v10

    move-object/from16 v25, v7

    move/from16 v7, v16

    move-object/from16 v26, v8

    move/from16 v8, v17

    invoke-static/range {v1 .. v8}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    invoke-static {v11, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    const/16 v8, 0x1c

    int-to-float v7, v8

    const/16 v6, 0x12

    int-to-float v5, v6

    new-instance v3, Lt/Z;

    invoke-direct {v3, v5, v5, v5, v5}, Lt/Z;-><init>(FFFF)V

    new-instance v2, LV1/M3;

    iget-object v4, v0, LV1/O3;->i:Ljava/util/List;

    iget-wide v8, v0, LV1/O3;->l:J

    move-object/from16 v16, v2

    move-object/from16 v17, v4

    move-object/from16 v18, p2

    move-object/from16 v19, v13

    move-object/from16 v20, v23

    move-wide/from16 v21, v8

    invoke-direct/range {v16 .. v22}, LV1/M3;-><init>(Ljava/util/List;LW1/b;LW1/a;LV1/S2;J)V

    const v4, 0x1e6da7d2

    invoke-static {v4, v2, v10}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v9, 0x301b6

    const/16 v16, 0x18

    const/4 v4, 0x0

    const/16 v17, 0x0

    move v2, v7

    move/from16 v27, v5

    move/from16 v5, v17

    move-object v6, v8

    move/from16 v28, v7

    move-object v7, v10

    const/16 v17, 0x1c

    move v8, v9

    move-object/from16 v29, v24

    move-object/from16 v24, v15

    const/high16 v15, 0x3f800000    # 1.0f

    move/from16 v9, v16

    invoke-static/range {v1 .. v9}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/16 v1, 0xe

    int-to-float v1, v1

    invoke-static {v11, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v11, v15}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    new-instance v3, Lt/Z;

    move/from16 v2, v27

    invoke-direct {v3, v2, v2, v2, v2}, Lt/Z;-><init>(FFFF)V

    new-instance v2, LV1/N3;

    iget-object v4, v0, LV1/O3;->m:Ljava/util/List;

    iget-object v5, v0, LV1/O3;->n:Ljava/util/List;

    iget v6, v0, LV1/O3;->o:I

    move-object/from16 v16, v2

    move-object/from16 v17, v4

    move-object/from16 v18, p2

    move-object/from16 v19, v13

    move-object/from16 v20, v5

    move-object/from16 v21, v23

    move/from16 v22, v6

    invoke-direct/range {v16 .. v22}, LV1/N3;-><init>(Ljava/util/List;LW1/b;LW1/a;Ljava/util/List;LV1/S2;I)V

    const v4, 0x4307cc49

    invoke-static {v4, v2, v10}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v6

    const v8, 0x301b6

    const/16 v9, 0x18

    const/4 v4, 0x0

    const/4 v5, 0x0

    move/from16 v2, v28

    move-object v7, v10

    invoke-static/range {v1 .. v9}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v1, 0x0

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    goto :goto_3

    :cond_5
    move-object/from16 p2, v2

    move-object/from16 v23, v3

    move-object/from16 v25, v7

    move-object/from16 v26, v8

    move-object/from16 v29, v9

    move-object/from16 v24, v15

    move v15, v6

    const v1, 0x39ffc1d5

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    const/16 v7, 0x36

    const/16 v8, 0x1c

    const-string v1, "Listening"

    const-string v2, "Private presentation"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v6, v10

    invoke-static/range {v1 .. v8}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    iget-boolean v1, v0, LV1/O3;->e:Z

    if-eqz v1, :cond_6

    const-string v1, "Listening history is hidden"

    goto :goto_2

    :cond_6
    const-string v1, "Private local presentation is on"

    :goto_2
    const-string v2, "Top artists, moods and listening history stay off this profile screen. You can change either switch in Edit profile \u2014 your data is still saved on this device."

    const/16 v3, 0x30

    invoke-static {v1, v2, v10, v3}, LE1/b;->h(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const/4 v1, 0x0

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    :goto_3
    const/16 v1, 0x14

    int-to-float v9, v1

    invoke-static {v11, v9}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v10, v1}, Lt/b;->b(LJ/p;LV/q;)V

    iget-boolean v1, v0, LV1/O3;->f:Z

    const/4 v8, 0x1

    if-eqz v1, :cond_10

    const v1, 0x3a08c527

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    const v1, 0x22e787c5

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    move-object/from16 v7, v23

    invoke-virtual {v10, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v6, LJ/l;->a:LJ/W;

    if-nez v1, :cond_7

    if-ne v2, v6, :cond_8

    :cond_7
    new-instance v2, LV1/h3;

    const/16 v1, 0x14

    invoke-direct {v2, v7, v1}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    move-object v5, v2

    check-cast v5, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    const/16 v16, 0xc36

    const/16 v17, 0x4

    const-string v1, "On repeat"

    const-string v2, "Recently played"

    const/4 v3, 0x0

    const-string v4, "Your library"

    move-object/from16 v30, v6

    move-object v6, v10

    move-object/from16 v31, v7

    move/from16 v7, v16

    move/from16 v8, v17

    invoke-static/range {v1 .. v8}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    iget-object v8, v0, LV1/O3;->h:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_9

    const v1, 0x3a0ae787

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    invoke-static {v11, v15}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    const/16 v2, 0x1c

    int-to-float v2, v2

    const/16 v3, 0x12

    int-to-float v3, v3

    new-instance v4, Lt/Z;

    invoke-direct {v4, v3, v3, v3, v3}, Lt/Z;-><init>(FFFF)V

    new-instance v3, LV1/i;

    const/4 v5, 0x3

    move-object/from16 v7, p2

    invoke-direct {v3, v7, v13, v5}, LV1/i;-><init>(LW1/b;LW1/a;I)V

    const v5, -0x7d28b6dc

    invoke-static {v5, v3, v10}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v6

    const v8, 0x301b6

    const/16 v9, 0x18

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object v3, v4

    move v4, v5

    move v5, v7

    move-object v7, v10

    invoke-static/range {v1 .. v9}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/4 v1, 0x0

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    const/4 v1, 0x0

    const/4 v9, 0x1

    goto/16 :goto_a

    :cond_9
    move-object/from16 v7, p2

    const v1, 0x3a0feea2

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    const/16 v1, 0x8

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v1

    const/4 v2, 0x6

    invoke-static {v1, v12, v10, v2}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v2, v10, LJ/p;->P:I

    invoke-virtual {v10}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v10, v11}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    invoke-virtual {v10}, LJ/p;->Z()V

    iget-boolean v5, v10, LJ/p;->O:Z

    if-eqz v5, :cond_a

    invoke-virtual {v10, v14}, LJ/p;->m(LD2/a;)V

    :goto_4
    move-object/from16 v5, v24

    goto :goto_5

    :cond_a
    invoke-virtual {v10}, LJ/p;->i0()V

    goto :goto_4

    :goto_5
    invoke-static {v5, v10, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v1, v29

    invoke-static {v1, v10, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v10, LJ/p;->O:Z

    if-nez v1, :cond_b

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    :cond_b
    move-object/from16 v1, v26

    goto :goto_7

    :cond_c
    :goto_6
    move-object/from16 v1, v25

    goto :goto_8

    :goto_7
    invoke-static {v2, v10, v2, v1}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_6

    :goto_8
    invoke-static {v1, v10, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, -0x78109e8f

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_9
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    invoke-static {v11, v15}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v16

    const v2, -0x114384cc

    invoke-virtual {v10, v2}, LJ/p;->V(I)V

    move-object/from16 v14, v31

    invoke-virtual {v10, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v10, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v10, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v6, v30

    if-nez v2, :cond_d

    if-ne v3, v6, :cond_e

    :cond_d
    new-instance v3, LV1/r1;

    const/4 v2, 0x3

    invoke-direct {v3, v14, v1, v8, v2}, LV1/r1;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;Ljava/util/List;I)V

    invoke-virtual {v10, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    move-object/from16 v20, v3

    check-cast v20, LD2/a;

    const/4 v2, 0x0

    invoke-virtual {v10, v2}, LJ/p;->q(Z)V

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v2

    const/16 v3, 0x9

    int-to-float v3, v3

    new-instance v4, Lt/Z;

    invoke-direct {v4, v3, v3, v3, v3}, Lt/Z;-><init>(FFFF)V

    const/4 v3, 0x4

    int-to-float v5, v3

    new-instance v3, LV1/A1;

    invoke-direct {v3, v1, v13, v7}, LV1/A1;-><init>(Lcom/ar/music/app/data/Track;LW1/a;LW1/b;)V

    const v1, -0x50b09a29

    invoke-static {v1, v3, v10}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/16 v17, 0x0

    const v18, 0x30db0

    const/16 v19, 0x10

    move-object v1, v2

    move v2, v9

    move-object v3, v4

    move v4, v5

    move/from16 v5, v17

    move-object/from16 v17, v6

    move-object/from16 v6, v16

    move-object/from16 v16, v7

    move-object v7, v10

    move-object/from16 v20, v8

    move/from16 v8, v18

    move/from16 v18, v9

    move/from16 v9, v19

    invoke-static/range {v1 .. v9}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    move-object/from16 v31, v14

    move-object/from16 v7, v16

    move-object/from16 v30, v17

    move/from16 v9, v18

    move-object/from16 v8, v20

    goto/16 :goto_9

    :cond_f
    const/4 v1, 0x0

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    const/4 v9, 0x1

    invoke-virtual {v10, v9}, LJ/p;->q(Z)V

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    :goto_a
    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    goto :goto_b

    :cond_10
    move v9, v8

    const v1, 0x3a27f5b6

    invoke-virtual {v10, v1}, LJ/p;->V(I)V

    const/16 v7, 0x36

    const/16 v8, 0x1c

    const-string v1, "On repeat"

    const-string v2, "Recently played"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v6, v10

    invoke-static/range {v1 .. v8}, LV1/C0;->r(Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;LD2/a;LJ/p;II)V

    const-string v1, "Recently played is hidden"

    const-string v2, "The recent list does not appear on this profile screen. Turn on \u201cShow recently played\u201d in Edit profile to display it again."

    const/16 v3, 0x36

    invoke-static {v1, v2, v10, v3}, LE1/b;->h(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V

    const/4 v1, 0x0

    invoke-virtual {v10, v1}, LJ/p;->q(Z)V

    :goto_b
    invoke-virtual {v10, v9}, LJ/p;->q(Z)V

    :goto_c
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
