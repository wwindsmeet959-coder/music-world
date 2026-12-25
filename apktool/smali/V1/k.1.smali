.class public final LV1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:LW1/b;

.field public final synthetic g:LW1/a;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/ProfileTheme;Lcom/ar/music/app/data/UserProfile;LV1/S2;ZLW1/b;LW1/a;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/k;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/k;->h:Ljava/lang/Object;

    iput-object p2, p0, LV1/k;->i:Ljava/lang/Object;

    iput-object p3, p0, LV1/k;->j:Ljava/lang/Object;

    iput-boolean p4, p0, LV1/k;->e:Z

    iput-object p5, p0, LV1/k;->f:LW1/b;

    iput-object p6, p0, LV1/k;->g:LW1/a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LW1/b;ZLW1/a;Ljava/lang/String;Li0/f;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/k;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/k;->h:Ljava/lang/Object;

    iput-object p2, p0, LV1/k;->f:LW1/b;

    iput-boolean p3, p0, LV1/k;->e:Z

    iput-object p4, p0, LV1/k;->g:LW1/a;

    iput-object p5, p0, LV1/k;->i:Ljava/lang/Object;

    iput-object p6, p0, LV1/k;->j:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 52

    move-object/from16 v0, p0

    iget v1, v0, LV1/k;->d:I

    packed-switch v1, :pswitch_data_0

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

    goto/16 :goto_d

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v12, Lt/i;->c:Lt/c;

    sget-object v13, LV/b;->p:LV/g;

    const/4 v14, 0x0

    invoke-static {v12, v13, v15, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_2

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    :cond_3
    invoke-static {v3, v15, v3, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v2, v0, LV1/k;->h:Ljava/lang/Object;

    check-cast v2, Lcom/ar/music/app/data/ProfileTheme;

    invoke-virtual {v2}, Lcom/ar/music/app/data/ProfileTheme;->getLabel()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Live preview \u00b7 "

    const-string v4, " theme"

    invoke-static {v3, v2, v4}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v6, 0x0

    const/16 v16, 0x6

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    move-object v14, v7

    move/from16 v7, v16

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/16 v2, 0xa

    int-to-float v7, v2

    invoke-static {v1, v7}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v2, LV/b;->n:LV/h;

    sget-object v3, Lt/i;->a:Lt/g0;

    const/16 v4, 0x30

    invoke-static {v3, v2, v15, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_5

    invoke-virtual {v15, v11}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v10, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v2, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    :cond_6
    invoke-static {v3, v15, v3, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v14, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v6, v0, LV1/k;->e:Z

    if-eqz v6, :cond_8

    const/16 v2, 0x44

    :goto_3
    int-to-float v2, v2

    move v4, v2

    goto :goto_4

    :cond_8
    const/16 v2, 0x4e

    goto :goto_3

    :goto_4
    const/16 v16, 0x18

    if-eqz v6, :cond_9

    invoke-static/range {v16 .. v16}, Lp3/l;->M(I)J

    move-result-wide v2

    :goto_5
    move-wide/from16 v17, v2

    goto :goto_6

    :cond_9
    const/16 v2, 0x1c

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v2

    goto :goto_5

    :goto_6
    iget-object v2, v0, LV1/k;->i:Ljava/lang/Object;

    move-object v5, v2

    check-cast v5, Lcom/ar/music/app/data/UserProfile;

    const/16 v19, 0x6000

    const/16 v20, 0x8

    iget-object v2, v0, LV1/k;->j:Ljava/lang/Object;

    move-object v3, v2

    check-cast v3, LV1/S2;

    const/16 v21, 0x0

    const/16 v22, 0x1

    move-object v2, v5

    move-object/from16 p2, v5

    move-object/from16 v5, v21

    move/from16 v21, v6

    move/from16 v6, v22

    move/from16 v28, v7

    move-object/from16 v27, v8

    move-wide/from16 v7, v17

    move-object/from16 v29, v9

    move-object v9, v15

    move-object/from16 v30, v10

    move/from16 v10, v19

    move-object v0, v11

    move/from16 v11, v20

    invoke-static/range {v2 .. v11}, Lp3/d;->j(Lcom/ar/music/app/data/UserProfile;LV1/S2;FLV/q;ZJLJ/p;II)V

    const/16 v2, 0xe

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    const/4 v11, 0x0

    invoke-static {v12, v13, v15, v11}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_a

    invoke-virtual {v15, v0}, LJ/p;->m(LD2/a;)V

    :goto_7
    move-object/from16 v0, v30

    goto :goto_8

    :cond_a
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_7

    :goto_8
    invoke-static {v0, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v0, v29

    invoke-static {v0, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v0, v15, LJ/p;->O:Z

    if-nez v0, :cond_b

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v0, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    :cond_b
    move-object/from16 v0, v27

    invoke-static {v4, v15, v4, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_c
    invoke-static {v14, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v2

    move-object/from16 v0, p0

    iget-object v14, v0, LV1/k;->f:LW1/b;

    iget-object v3, v14, LW1/b;->h:LD0/J;

    if-eqz v21, :cond_d

    const/16 v4, 0x14

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v4

    :goto_9
    move-wide/from16 v32, v4

    goto :goto_a

    :cond_d
    invoke-static/range {v16 .. v16}, Lp3/l;->M(I)J

    move-result-wide v4

    goto :goto_9

    :goto_a
    const/16 v42, 0x0

    const v43, 0xfffffd

    const-wide/16 v30, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    move-object/from16 v29, v3

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    iget-object v13, v0, LV1/k;->g:LW1/a;

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    iget-wide v4, v13, LW1/a;->b:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v16, 0x0

    move/from16 v18, v11

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v44, v13

    move-object/from16 v13, v16

    move-object/from16 v46, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v2

    const-string v3, "@"

    invoke-static {v3, v2}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v8, LI0/y;->i:LI0/y;

    const/16 v16, 0x0

    const v17, 0xfffffb

    move-object/from16 v15, v46

    iget-object v3, v15, LW1/b;->k:LD0/J;

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/16 v18, 0x0

    move-object/from16 v47, v15

    move-object/from16 v15, v18

    invoke-static/range {v3 .. v17}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v15, v44

    iget-wide v4, v15, LW1/a;->h:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v48, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v2, 0x458b87a2

    move-object/from16 v15, p1

    invoke-virtual {v15, v2}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/UserProfile;->getBio()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_e

    const/4 v2, 0x3

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/UserProfile;->getBio()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0xc

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v32

    const/16 v42, 0x0

    const v43, 0xfffffd

    move-object/from16 v3, v47

    iget-object v3, v3, LW1/b;->k:LD0/J;

    const-wide/16 v30, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    move-object/from16 v29, v3

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0xc30

    const v26, 0xd7fa

    const/4 v3, 0x0

    move-object/from16 v4, v48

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

    const/16 v17, 0x2

    const/16 v18, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v12, p1

    :goto_b
    const/4 v13, 0x0

    goto :goto_c

    :cond_e
    move-object v12, v15

    goto :goto_b

    :goto_c
    invoke-virtual {v12, v13}, LJ/p;->q(Z)V

    const/4 v14, 0x1

    invoke-virtual {v12, v14}, LJ/p;->q(Z)V

    invoke-virtual {v12, v14}, LJ/p;->q(Z)V

    const v2, -0x39c589c5

    invoke-virtual {v12, v2}, LJ/p;->V(I)V

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/UserProfile;->getGenres()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_f

    invoke-virtual/range {p2 .. p2}, Lcom/ar/music/app/data/UserProfile;->getFavoriteArtists()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_10

    :cond_f
    move/from16 v2, v28

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v12, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v1, 0x6

    int-to-float v1, v1

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    invoke-static {v1}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    new-instance v1, LV1/G3;

    const/4 v2, 0x0

    move-object/from16 v5, p2

    invoke-direct {v1, v2, v5}, LV1/G3;-><init>(ILjava/lang/Object;)V

    const v2, -0x263424d2

    invoke-static {v2, v1, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v8

    const v10, 0x1801b0

    const/16 v11, 0x39

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v9, v12

    invoke-static/range {v2 .. v11}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    :cond_10
    invoke-virtual {v12, v13}, LJ/p;->q(Z)V

    invoke-virtual {v12, v14}, LJ/p;->q(Z)V

    :goto_d
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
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

    if-ne v1, v2, :cond_12

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_11

    goto :goto_e

    :cond_11
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_16

    :cond_12
    :goto_e
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v3, LV/b;->p:LV/g;

    const/4 v14, 0x0

    invoke-static {v2, v3, v15, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v3, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_13

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_13
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_f
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Lu0/j;->e:Lu0/h;

    invoke-static {v2, v15, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v8, v15, LJ/p;->O:Z

    if-nez v8, :cond_14

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_15

    :cond_14
    invoke-static {v3, v15, v3, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_15
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, LV/b;->n:LV/h;

    const/16 v8, 0x8

    int-to-float v8, v8

    invoke-static {v8}, Lt/i;->h(F)Lt/f;

    move-result-object v8

    const/16 v9, 0x36

    invoke-static {v8, v5, v15, v9}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v8, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v10

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_16

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_16
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_10
    invoke-static {v7, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_17

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v5, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_18

    :cond_17
    invoke-static {v8, v15, v8, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_18
    invoke-static {v3, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v5, 0x1e

    int-to-float v5, v5

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v5

    sget-object v8, Lx/e;->a:Lx/d;

    invoke-static {v5, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    iget-object v13, v0, LV1/k;->g:LW1/a;

    iget-wide v8, v13, LW1/a;->j:J

    sget-object v10, Lc0/p;->a:LI0/E;

    invoke-static {v5, v8, v9, v10}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    sget-object v8, LV/b;->h:LV/i;

    invoke-static {v8, v14}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v8

    iget v9, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v15, v5}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v5

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v11, v15, LJ/p;->O:Z

    if-eqz v11, :cond_19

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_11

    :cond_19
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_11
    invoke-static {v7, v15, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_1a

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1b

    :cond_1a
    invoke-static {v9, v15, v9, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1b
    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v2, 0xf

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v4

    iget-object v2, v0, LV1/k;->j:Ljava/lang/Object;

    check-cast v2, Li0/f;

    const/16 v8, 0x1b0

    const/4 v3, 0x0

    iget-wide v5, v13, LW1/a;->h:J

    move-object v7, v15

    invoke-static/range {v2 .. v8}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v11, 0x1

    invoke-virtual {v15, v11}, LJ/p;->q(Z)V

    iget-object v2, v0, LV1/k;->i:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    const/4 v6, 0x0

    const/4 v7, 0x6

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v5, v15

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    invoke-virtual {v15, v11}, LJ/p;->q(Z)V

    const/16 v2, 0xa

    int-to-float v12, v2

    invoke-static {v1, v12}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v3, v0, LV1/k;->h:Ljava/lang/Object;

    move-object v10, v3

    check-cast v10, Ljava/lang/String;

    const-string v3, "\n\n"

    invoke-static {v10, v3, v14}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v4

    const/16 v27, 0x17

    const-wide/high16 v28, 0x402d000000000000L    # 14.5

    iget-object v9, v0, LV1/k;->f:LW1/b;

    iget-boolean v8, v0, LV1/k;->e:Z

    if-eqz v4, :cond_21

    const v4, 0x500c7f30    # 9.428582E9f

    invoke-virtual {v15, v4}, LJ/p;->V(I)V

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    aget-object v4, v3, v14

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_1c

    invoke-static {v10, v3, v14, v14}, LN2/o;->M0(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)LN2/c;

    move-result-object v3

    new-instance v4, LM2/n;

    const/4 v5, 0x0

    invoke-direct {v4, v5, v3}, LM2/n;-><init>(ILjava/lang/Object;)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v4, v2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v4}, LM2/n;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_12
    move-object v4, v2

    check-cast v4, LN2/b;

    invoke-virtual {v4}, LN2/b;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1d

    invoke-virtual {v4}, LN2/b;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LK2/d;

    invoke-static {v10, v4}, LN2/o;->U0(Ljava/lang/CharSequence;LK2/d;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_1c
    invoke-static {v14, v10, v4, v14}, LN2/o;->R0(ILjava/lang/CharSequence;Ljava/lang/String;Z)Ljava/util/List;

    move-result-object v3

    :cond_1d
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v30

    move v2, v14

    :goto_13
    invoke-interface/range {v30 .. v30}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_20

    invoke-interface/range {v30 .. v30}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v31, v2, 0x1

    if-ltz v2, :cond_1f

    move-object/from16 v22, v3

    check-cast v22, Ljava/lang/String;

    const v3, 0x6defed44

    invoke-virtual {v15, v3}, LJ/p;->V(I)V

    if-lez v2, :cond_1e

    invoke-static {v1, v12}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    :cond_1e
    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    iget-object v2, v9, LW1/b;->j:LD0/J;

    invoke-static/range {v28 .. v29}, Lp3/l;->L(D)J

    move-result-wide v35

    invoke-static/range {v27 .. v27}, Lp3/l;->M(I)J

    move-result-wide v42

    new-instance v3, LI0/s;

    invoke-direct {v3, v8}, LI0/s;-><init>(I)V

    const/16 v45, 0x0

    const v46, 0xfdfff5

    const-wide/16 v33, 0x0

    const/16 v37, 0x0

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const/16 v44, 0x0

    move-object/from16 v32, v2

    move-object/from16 v38, v3

    invoke-static/range {v32 .. v46}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    iget-wide v4, v13, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v2, 0x0

    move v10, v8

    move-object v8, v2

    move-object/from16 v49, v9

    move-object v9, v2

    move/from16 v50, v10

    move-object v10, v2

    const-wide/16 v16, 0x0

    move v2, v11

    move/from16 v32, v12

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v51, v13

    move-object/from16 v13, v16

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

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p1

    move/from16 v2, v31

    move/from16 v12, v32

    move-object/from16 v9, v49

    move/from16 v8, v50

    move-object/from16 v13, v51

    const/4 v11, 0x1

    const/4 v14, 0x0

    goto/16 :goto_13

    :cond_1f
    invoke-static {}, Lr2/m;->x()V

    const/4 v1, 0x0

    throw v1

    :cond_20
    move v2, v14

    move-object v1, v15

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_14
    const/4 v2, 0x1

    goto :goto_15

    :cond_21
    move/from16 v50, v8

    move-object/from16 v49, v9

    move-object/from16 v51, v13

    move v2, v14

    move-object v1, v15

    const v3, 0x50133525

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    move-object/from16 v3, v49

    iget-object v11, v3, LW1/b;->j:LD0/J;

    invoke-static/range {v28 .. v29}, Lp3/l;->L(D)J

    move-result-wide v14

    invoke-static/range {v27 .. v27}, Lp3/l;->M(I)J

    move-result-wide v21

    new-instance v3, LI0/s;

    move/from16 v4, v50

    invoke-direct {v3, v4}, LI0/s;-><init>(I)V

    const/16 v24, 0x0

    const v25, 0xfdfff5

    const-wide/16 v12, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v23, 0x0

    move-object/from16 v17, v3

    invoke-static/range {v11 .. v25}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    const/16 v25, 0x0

    const v26, 0xfffa

    const/4 v3, 0x0

    move-object/from16 v4, v51

    iget-wide v4, v4, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    move-object/from16 v23, v10

    move-object v10, v11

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

    move-object/from16 v2, v23

    move-object/from16 v23, v1

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    goto :goto_14

    :goto_15
    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_16
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
