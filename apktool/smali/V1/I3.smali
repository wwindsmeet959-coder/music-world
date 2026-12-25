.class public final LV1/I3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic A:LJ/c0;

.field public final synthetic B:LJ/c0;

.field public final synthetic C:LV1/j4;

.field public final synthetic D:LJ/c0;

.field public final synthetic d:Z

.field public final synthetic e:LD2/a;

.field public final synthetic f:Lcom/ar/music/app/data/UserProfile;

.field public final synthetic g:LW1/b;

.field public final synthetic h:LW1/a;

.field public final synthetic i:Lcom/ar/music/app/data/ProfileTheme;

.field public final synthetic j:Lcom/ar/music/app/data/UserProfile;

.field public final synthetic k:LV1/S2;

.field public final synthetic l:Ld/i;

.field public final synthetic m:LJ/c0;

.field public final synthetic n:LJ/c0;

.field public final synthetic o:LJ/c0;

.field public final synthetic p:LJ/c0;

.field public final synthetic q:LJ/c0;

.field public final synthetic r:LJ/c0;

.field public final synthetic s:LJ/c0;

.field public final synthetic t:LJ/c0;

.field public final synthetic u:LJ/c0;

.field public final synthetic v:LJ/c0;

.field public final synthetic w:LJ/c0;

.field public final synthetic x:LJ/c0;

.field public final synthetic y:LJ/c0;

.field public final synthetic z:LJ/c0;


# direct methods
.method public constructor <init>(ZLD2/a;Lcom/ar/music/app/data/UserProfile;LW1/b;LW1/a;Lcom/ar/music/app/data/ProfileTheme;Lcom/ar/music/app/data/UserProfile;LV1/S2;Ld/i;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LV1/j4;LJ/c0;)V
    .locals 2

    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move v1, p1

    iput-boolean v1, v0, LV1/I3;->d:Z

    move-object v1, p2

    iput-object v1, v0, LV1/I3;->e:LD2/a;

    move-object v1, p3

    iput-object v1, v0, LV1/I3;->f:Lcom/ar/music/app/data/UserProfile;

    move-object v1, p4

    iput-object v1, v0, LV1/I3;->g:LW1/b;

    move-object v1, p5

    iput-object v1, v0, LV1/I3;->h:LW1/a;

    move-object v1, p6

    iput-object v1, v0, LV1/I3;->i:Lcom/ar/music/app/data/ProfileTheme;

    move-object v1, p7

    iput-object v1, v0, LV1/I3;->j:Lcom/ar/music/app/data/UserProfile;

    move-object v1, p8

    iput-object v1, v0, LV1/I3;->k:LV1/S2;

    move-object v1, p9

    iput-object v1, v0, LV1/I3;->l:Ld/i;

    move-object v1, p10

    iput-object v1, v0, LV1/I3;->m:LJ/c0;

    move-object v1, p11

    iput-object v1, v0, LV1/I3;->n:LJ/c0;

    move-object v1, p12

    iput-object v1, v0, LV1/I3;->o:LJ/c0;

    move-object v1, p13

    iput-object v1, v0, LV1/I3;->p:LJ/c0;

    move-object/from16 v1, p14

    iput-object v1, v0, LV1/I3;->q:LJ/c0;

    move-object/from16 v1, p15

    iput-object v1, v0, LV1/I3;->r:LJ/c0;

    move-object/from16 v1, p16

    iput-object v1, v0, LV1/I3;->s:LJ/c0;

    move-object/from16 v1, p17

    iput-object v1, v0, LV1/I3;->t:LJ/c0;

    move-object/from16 v1, p18

    iput-object v1, v0, LV1/I3;->u:LJ/c0;

    move-object/from16 v1, p19

    iput-object v1, v0, LV1/I3;->v:LJ/c0;

    move-object/from16 v1, p20

    iput-object v1, v0, LV1/I3;->w:LJ/c0;

    move-object/from16 v1, p21

    iput-object v1, v0, LV1/I3;->x:LJ/c0;

    move-object/from16 v1, p22

    iput-object v1, v0, LV1/I3;->y:LJ/c0;

    move-object/from16 v1, p23

    iput-object v1, v0, LV1/I3;->z:LJ/c0;

    move-object/from16 v1, p24

    iput-object v1, v0, LV1/I3;->A:LJ/c0;

    move-object/from16 v1, p25

    iput-object v1, v0, LV1/I3;->B:LJ/c0;

    move-object/from16 v1, p26

    iput-object v1, v0, LV1/I3;->C:LV1/j4;

    move-object/from16 v1, p27

    iput-object v1, v0, LV1/I3;->D:LJ/c0;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 100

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

    const/16 v14, 0x10

    if-ne v1, v14, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_21

    :cond_1
    :goto_0
    sget-object v1, LV/n;->a:LV/n;

    sget-object v2, Lt/i;->c:Lt/c;

    sget-object v13, LV/b;->p:LV/g;

    const/4 v11, 0x0

    invoke-static {v2, v13, v15, v11}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    sget-object v6, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v15, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v7, v15, LJ/p;->O:Z

    if-eqz v7, :cond_2

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v10, Lu0/j;->f:Lu0/h;

    invoke-static {v10, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v4, v15, v4, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v15, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v1, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    const/16 v5, 0x12

    const/16 v4, 0x1c

    iget-boolean v11, v0, LV1/I3;->d:Z

    if-eqz v11, :cond_5

    int-to-float v6, v5

    goto :goto_2

    :cond_5
    int-to-float v6, v4

    :goto_2
    const/16 v4, 0xc

    if-eqz v11, :cond_6

    int-to-float v5, v4

    goto :goto_3

    :cond_6
    const/16 v5, 0x14

    int-to-float v5, v5

    :goto_3
    const/16 v4, 0x18

    if-eqz v11, :cond_7

    move/from16 v18, v11

    int-to-float v11, v14

    :goto_4
    const/16 v4, 0xc

    goto :goto_5

    :cond_7
    move/from16 v18, v11

    int-to-float v11, v4

    goto :goto_4

    :goto_5
    int-to-float v4, v4

    invoke-static {v3, v6, v11, v5, v4}, Landroidx/compose/foundation/layout/a;->q(LV/q;FFFF)LV/q;

    move-result-object v3

    sget-object v5, LV/b;->m:LV/h;

    sget-object v6, Lt/i;->a:Lt/g0;

    const/16 v11, 0x30

    invoke-static {v6, v5, v15, v11}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v14, v15, LJ/p;->O:Z

    if-eqz v14, :cond_8

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_6

    :cond_8
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_6
    invoke-static {v10, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v15, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_9

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v5, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    :cond_9
    invoke-static {v6, v15, v6, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    invoke-static {v7, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v6}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/4 v11, 0x0

    invoke-static {v2, v13, v15, v11}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v2

    iget v5, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v14

    invoke-static {v15, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_b

    invoke-virtual {v15, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_b
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_7
    invoke-static {v10, v15, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v15, v14}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_c

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    :cond_c
    invoke-static {v5, v15, v5, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_d
    invoke-static {v7, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v6, 0x6

    const/4 v14, 0x6

    const-string v2, "Local profile"

    const/4 v3, 0x0

    const/4 v5, 0x0

    move/from16 v28, v4

    const/16 p1, 0x1c

    move-object v4, v5

    move-object v5, v15

    move-object/from16 v31, v7

    move v7, v14

    invoke-static/range {v2 .. v7}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v2, 0x4

    int-to-float v2, v2

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const-string v32, "Create profile"

    iget-object v14, v0, LV1/I3;->f:Lcom/ar/music/app/data/UserProfile;

    if-nez v14, :cond_e

    move-object/from16 v22, v32

    goto :goto_8

    :cond_e
    const-string v3, "Edit profile"

    move-object/from16 v22, v3

    :goto_8
    iget-object v6, v0, LV1/I3;->g:LW1/b;

    iget-object v3, v6, LW1/b;->g:LD0/J;

    if-eqz v18, :cond_f

    invoke-static/range {p1 .. p1}, Lp3/l;->M(I)J

    move-result-wide v4

    :goto_9
    move-wide/from16 v36, v4

    goto :goto_a

    :cond_f
    const/16 v4, 0x24

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v4

    goto :goto_9

    :goto_a
    const/16 v45, 0x0

    const/16 v46, 0x0

    const-wide/16 v34, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v41, 0x0

    const-wide/16 v43, 0x0

    const v47, 0xfffffd

    move-object/from16 v33, v3

    invoke-static/range {v33 .. v47}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v23

    iget-object v7, v0, LV1/I3;->h:LW1/a;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v3, 0x0

    iget-wide v4, v7, LW1/a;->b:J

    const-wide/16 v16, 0x0

    move-object/from16 v53, v6

    move-object/from16 v54, v7

    move-wide/from16 v6, v16

    const/16 v16, 0x0

    move-object/from16 v55, v8

    move-object/from16 v8, v16

    move-object/from16 v56, v9

    move-object/from16 v9, v16

    move-object/from16 v57, v10

    move-object/from16 v10, v16

    const-wide/16 v16, 0x0

    move-object/from16 v58, v12

    move/from16 v41, v18

    move-wide/from16 v11, v16

    const/16 v16, 0x0

    move-object/from16 v59, v13

    move-object/from16 v13, v16

    move-object/from16 p2, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 p3, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const v26, 0xfffa

    move/from16 v60, v2

    move-object/from16 v2, v22

    move-object/from16 v22, v23

    move-object/from16 v23, p3

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move/from16 v15, v60

    invoke-static {v1, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    move-object/from16 v14, p3

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-string v2, "Saved only on this device. Nothing here is uploaded or shared with other users."

    const/4 v3, 0x0

    move-object/from16 v13, v54

    iget-wide v4, v13, LW1/a;->c:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/16 v16, 0x0

    move-object/from16 v13, v16

    move-object/from16 p3, v14

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move/from16 v60, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v3, v53

    iget-object v6, v3, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x6

    const/16 v25, 0x0

    const v26, 0xfffa

    move-object/from16 v23, p3

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v15, 0x1

    move-object/from16 v14, p3

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    invoke-static {}, Lm0/d;->M()Li0/f;

    move-result-object v2

    const/16 v3, 0x26

    int-to-float v8, v3

    const/16 v3, 0x12

    int-to-float v9, v3

    const v3, -0x24beef21

    invoke-virtual {v14, v3}, LJ/p;->V(I)V

    iget-object v13, v0, LV1/I3;->e:LD2/a;

    invoke-virtual {v14, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v12, LJ/l;->a:LJ/W;

    if-nez v3, :cond_10

    if-ne v4, v12, :cond_11

    :cond_10
    new-instance v4, LV1/a;

    const/4 v3, 0x6

    invoke-direct {v4, v13, v3}, LV1/a;-><init>(LD2/a;I)V

    invoke-virtual {v14, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object v3, v4

    check-cast v3, LD2/a;

    const/4 v11, 0x0

    invoke-virtual {v14, v11}, LJ/p;->q(Z)V

    const v16, 0xd80c00

    const/16 v17, 0x334

    const/4 v4, 0x0

    const-string v5, "Close profile editor"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/16 v18, 0x0

    move/from16 v11, v18

    move-object/from16 v61, v12

    move-object v12, v14

    move-object/from16 v62, v13

    move/from16 v13, v16

    move-object v0, v14

    move/from16 v14, v17

    invoke-static/range {v2 .. v14}, LV1/C0;->k(Li0/f;LD2/a;LV/q;Ljava/lang/String;ZZFFLc0/u;ZLJ/p;II)V

    invoke-virtual {v0, v15}, LJ/p;->q(Z)V

    const/4 v14, 0x0

    const/4 v13, 0x0

    invoke-static {v13, v15, v0, v14}, LV1/C0;->e(IILJ/p;LV/q;)V

    invoke-static {v1}, Lt/x;->a(LV/q;)LV/q;

    move-result-object v2

    invoke-static {v0}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v3

    invoke-static {v2, v3}, Ld1/d;->r(LV/q;Lp/C0;)LV/q;

    move-result-object v2

    const/16 v11, 0xe

    if-eqz v41, :cond_12

    int-to-float v3, v11

    :goto_b
    const/16 v4, 0x10

    goto :goto_c

    :cond_12
    move/from16 v3, p1

    int-to-float v3, v3

    goto :goto_b

    :goto_c
    int-to-float v12, v4

    invoke-static {v2, v3, v12}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    invoke-static {v12}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    const/4 v4, 0x6

    move-object/from16 v5, v59

    invoke-static {v3, v5, v0, v4}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v3

    iget v5, v0, LJ/p;->P:I

    invoke-virtual {v0}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v0}, LJ/p;->Z()V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_13

    move-object/from16 v10, v58

    invoke-virtual {v0, v10}, LJ/p;->m(LD2/a;)V

    :goto_d
    move-object/from16 v9, v57

    goto :goto_e

    :cond_13
    move-object/from16 v10, v58

    invoke-virtual {v0}, LJ/p;->i0()V

    goto :goto_d

    :goto_e
    invoke-static {v9, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v8, v56

    invoke-static {v8, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v0, LJ/p;->O:Z

    if-nez v3, :cond_14

    invoke-virtual {v0}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v3, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_15

    :cond_14
    move-object/from16 v7, v55

    goto :goto_f

    :cond_15
    move-object/from16 v6, v31

    move-object/from16 v7, v55

    goto :goto_10

    :goto_f
    invoke-static {v5, v0, v5, v7}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    move-object/from16 v6, v31

    :goto_10
    invoke-static {v6, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0x1a

    int-to-float v3, v3

    new-instance v5, Lt/Z;

    invoke-direct {v5, v12, v12, v12, v12}, Lt/Z;-><init>(FFFF)V

    int-to-float v4, v4

    new-instance v13, LV1/k;

    move-object v14, v0

    move-object/from16 v0, p0

    iget-object v15, v0, LV1/I3;->j:Lcom/ar/music/app/data/UserProfile;

    iget-object v11, v0, LV1/I3;->i:Lcom/ar/music/app/data/ProfileTheme;

    move-object/from16 v58, v10

    iget-object v10, v0, LV1/I3;->k:LV1/S2;

    move-object/from16 v16, v13

    move-object/from16 v17, v11

    move-object/from16 v18, v15

    move-object/from16 v19, v10

    move/from16 v20, v41

    move-object/from16 v21, v53

    move-object/from16 v22, v54

    invoke-direct/range {v16 .. v22}, LV1/k;-><init>(Lcom/ar/music/app/data/ProfileTheme;Lcom/ar/music/app/data/UserProfile;LV1/S2;ZLW1/b;LW1/a;)V

    const v11, 0x7389938

    invoke-static {v11, v13, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v11

    const/4 v13, 0x0

    const v15, 0x30db6

    const/16 v16, 0x10

    move/from16 v17, v4

    move-object v4, v5

    move/from16 v5, v17

    move-object/from16 v63, v6

    move v6, v13

    move-object v13, v7

    move-object v7, v11

    move-object v11, v8

    move-object v8, v14

    move-object/from16 v64, v9

    move v9, v15

    move-object/from16 v29, v10

    move-object/from16 v15, v58

    move/from16 v10, v16

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v1, v10}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0x18

    int-to-float v9, v3

    new-instance v4, Lt/Z;

    invoke-direct {v4, v12, v12, v12, v12}, Lt/Z;-><init>(FFFF)V

    new-instance v3, LV1/x0;

    iget-object v8, v0, LV1/I3;->m:LJ/c0;

    iget-object v7, v0, LV1/I3;->n:LJ/c0;

    iget-object v5, v0, LV1/I3;->l:Ld/i;

    move-object/from16 v33, v3

    move-object/from16 v34, v53

    move-object/from16 v35, v54

    move-object/from16 v36, v5

    move-object/from16 v37, p2

    move-object/from16 v38, v29

    move-object/from16 v39, v8

    move-object/from16 v40, v7

    invoke-direct/range {v33 .. v40}, LV1/x0;-><init>(LW1/b;LW1/a;Ld/i;Lcom/ar/music/app/data/UserProfile;LV1/S2;LJ/c0;LJ/c0;)V

    const v5, 0x5c3b761

    invoke-static {v5, v3, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const/4 v6, 0x0

    const v17, 0x30db6

    const/16 v18, 0x10

    move v3, v9

    move/from16 v5, v60

    move-object/from16 v65, v7

    move-object/from16 v7, v16

    move-object/from16 v66, v8

    move-object v8, v14

    move/from16 v27, v9

    move/from16 v9, v17

    move-object/from16 v55, v13

    move v13, v10

    move/from16 v10, v18

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    new-instance v4, Lt/Z;

    invoke-direct {v4, v12, v12, v12, v12}, Lt/Z;-><init>(FFFF)V

    new-instance v3, LV1/p;

    iget-object v10, v0, LV1/I3;->o:LJ/c0;

    iget-object v9, v0, LV1/I3;->p:LJ/c0;

    iget-object v8, v0, LV1/I3;->q:LJ/c0;

    iget-object v7, v0, LV1/I3;->r:LJ/c0;

    const/16 v16, 0x5

    move-object v5, v3

    move-object v6, v10

    move-object/from16 v30, v7

    move-object v7, v9

    move-object/from16 v31, v8

    move-object/from16 v67, v9

    move-object/from16 v9, v30

    move-object/from16 v68, v10

    move/from16 v10, v16

    invoke-direct/range {v5 .. v10}, LV1/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v5, -0x66369b00

    invoke-static {v5, v3, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v6, 0x0

    const v9, 0x30db6

    const/16 v10, 0x10

    move/from16 v3, v27

    move/from16 v5, v60

    move-object v8, v14

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    new-instance v4, Lt/Z;

    invoke-direct {v4, v12, v12, v12, v12}, Lt/Z;-><init>(FFFF)V

    new-instance v3, LV1/n;

    iget-object v10, v0, LV1/I3;->s:LJ/c0;

    const/4 v5, 0x2

    move-object/from16 v9, v53

    move-object/from16 v8, v54

    invoke-direct {v3, v9, v8, v10, v5}, LV1/n;-><init>(LW1/b;LW1/a;LJ/c0;I)V

    const v5, 0x2dcf129f

    invoke-static {v5, v3, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v6, 0x0

    const v16, 0x30db6

    const/16 v17, 0x10

    move/from16 v3, v27

    move/from16 v5, v60

    move-object v8, v14

    move/from16 v9, v16

    move-object/from16 v69, v10

    move/from16 v10, v17

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    new-instance v4, Lt/Z;

    invoke-direct {v4, v12, v12, v12, v12}, Lt/Z;-><init>(FFFF)V

    new-instance v3, LV1/z1;

    iget-object v10, v0, LV1/I3;->t:LJ/c0;

    iget-object v9, v0, LV1/I3;->u:LJ/c0;

    const/16 v38, 0x2

    move-object/from16 v33, v3

    move-object/from16 v34, v53

    move-object/from16 v35, v54

    move-object/from16 v36, v10

    move-object/from16 v37, v9

    invoke-direct/range {v33 .. v38}, LV1/z1;-><init>(LW1/b;LW1/a;LJ/c0;LJ/c0;I)V

    const v5, -0x3e2b3fc2

    invoke-static {v5, v3, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v6, 0x0

    const v16, 0x30db6

    const/16 v17, 0x10

    move/from16 v3, v27

    move/from16 v5, v60

    move-object v8, v14

    move-object/from16 v40, v9

    move/from16 v9, v16

    move-object/from16 v70, v10

    move/from16 v10, v17

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    new-instance v4, Lt/Z;

    invoke-direct {v4, v12, v12, v12, v12}, Lt/Z;-><init>(FFFF)V

    new-instance v3, LV1/O0;

    iget-object v10, v0, LV1/I3;->v:LJ/c0;

    iget-object v5, v0, LV1/I3;->w:LJ/c0;

    move-object/from16 v33, v3

    move-object/from16 v34, v53

    move-object/from16 v35, v54

    move-object/from16 v36, v10

    move-object/from16 v37, v5

    move-object/from16 v38, v40

    invoke-direct/range {v33 .. v38}, LV1/O0;-><init>(LW1/b;LW1/a;LJ/c0;LJ/c0;LJ/c0;)V

    const v5, 0x55da6ddd

    invoke-static {v5, v3, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v6, 0x0

    const v9, 0x30db6

    const/16 v16, 0x10

    move/from16 v3, v27

    move/from16 v5, v60

    move-object v8, v14

    move-object/from16 v71, v10

    move/from16 v10, v16

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    new-instance v4, Lt/Z;

    invoke-direct {v4, v12, v12, v12, v12}, Lt/Z;-><init>(FFFF)V

    new-instance v3, LV1/y3;

    iget-object v12, v0, LV1/I3;->x:LJ/c0;

    iget-object v10, v0, LV1/I3;->y:LJ/c0;

    iget-object v9, v0, LV1/I3;->z:LJ/c0;

    iget-object v8, v0, LV1/I3;->A:LJ/c0;

    move-object/from16 v33, v3

    move-object/from16 v34, v12

    move-object/from16 v35, v10

    move-object/from16 v36, v9

    move-object/from16 v37, v8

    move-object/from16 v38, v53

    move-object/from16 v39, v54

    invoke-direct/range {v33 .. v39}, LV1/y3;-><init>(LJ/c0;LJ/c0;LJ/c0;LJ/c0;LW1/b;LW1/a;)V

    const v5, -0x161fe484

    invoke-static {v5, v3, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v7

    const/4 v6, 0x0

    const v16, 0x30db6

    const/16 v17, 0x10

    move/from16 v3, v27

    move/from16 v5, v60

    move-object/from16 v72, v8

    move-object v8, v14

    move-object/from16 v73, v9

    move/from16 v9, v16

    move-object/from16 v74, v10

    move/from16 v10, v17

    invoke-static/range {v2 .. v10}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    const v2, -0x24b72fba

    invoke-virtual {v14, v2}, LJ/p;->V(I)V

    invoke-interface/range {v40 .. v40}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    sget-object v10, LV/b;->n:LV/h;

    const/16 v8, 0x8

    if-eqz v2, :cond_1a

    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v6, 0xe

    int-to-float v3, v6

    invoke-static {v3}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    invoke-static {v2, v4}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v2

    const v4, 0x3e0f5c29    # 0.14f

    move-object/from16 v16, v10

    move-object/from16 v7, v54

    iget-wide v9, v7, LW1/a;->l:J

    invoke-static {v4, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v4

    sget-object v6, Lc0/p;->a:LI0/E;

    invoke-static {v2, v4, v5, v6}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    const/4 v6, 0x1

    int-to-float v4, v6

    const v5, 0x3ecccccd    # 0.4f

    invoke-static {v5, v9, v10}, Lc0/u;->c(FJ)J

    move-result-wide v9

    invoke-static {v3}, Lx/e;->a(F)Lx/d;

    move-result-object v3

    invoke-static {v2, v4, v9, v10, v3}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v2

    move/from16 v10, v28

    invoke-static {v2, v10}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v2

    int-to-float v3, v8

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    move-object/from16 v9, v16

    const/16 v4, 0x36

    invoke-static {v3, v9, v14, v4}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v5, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v4

    invoke-static {v14, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v6, v14, LJ/p;->O:Z

    if-eqz v6, :cond_16

    invoke-virtual {v14, v15}, LJ/p;->m(LD2/a;)V

    :goto_11
    move-object/from16 v6, v64

    goto :goto_12

    :cond_16
    invoke-virtual {v14}, LJ/p;->i0()V

    goto :goto_11

    :goto_12
    invoke-static {v6, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v11, v14, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v14, LJ/p;->O:Z

    if-nez v3, :cond_17

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_18

    :cond_17
    move-object/from16 v4, v55

    goto :goto_14

    :cond_18
    move-object/from16 v4, v55

    :goto_13
    move-object/from16 v5, v63

    goto :goto_15

    :goto_14
    invoke-static {v5, v14, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_13

    :goto_15
    invoke-static {v5, v14, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-interface/range {v40 .. v40}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_19

    const-string v2, ""

    :cond_19
    sget-object v80, LI0/y;->i:LI0/y;

    const/16 v88, 0x0

    const v89, 0xfffffb

    move-object/from16 v3, v53

    iget-object v8, v3, LW1/b;->k:LD0/J;

    const-wide/16 v76, 0x0

    const-wide/16 v78, 0x0

    const/16 v81, 0x0

    const/16 v82, 0x0

    const-wide/16 v83, 0x0

    const-wide/16 v85, 0x0

    const/16 v87, 0x0

    move-object/from16 v75, v8

    invoke-static/range {v75 .. v89}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    invoke-static {v13}, Lt/f0;->c(F)LV/q;

    move-result-object v8

    move-object/from16 v90, v3

    move-object v3, v8

    const/16 v25, 0x0

    const v26, 0xfff8

    move-object/from16 v18, v14

    iget-wide v13, v7, LW1/a;->l:J

    move-object/from16 v17, v4

    move-object v8, v5

    const/16 v19, 0x36

    move-wide v4, v13

    const-wide/16 v13, 0x0

    move-object/from16 v91, v6

    move-object/from16 v92, v7

    const/16 v20, 0x1

    const/16 v21, 0xe

    move-wide v6, v13

    const/4 v13, 0x0

    move-object v14, v8

    move-object v8, v13

    move-object/from16 v16, v9

    move-object v9, v13

    move/from16 v93, v10

    move-object/from16 v94, v16

    move-object v10, v13

    const-wide/16 v23, 0x0

    move-object v13, v11

    move-object/from16 v95, v12

    move-wide/from16 v11, v23

    const/16 v16, 0x0

    move-object/from16 v96, v13

    move-object/from16 v97, v17

    move-object/from16 v13, v16

    move-object/from16 v98, v14

    move-object/from16 p3, v18

    move-object/from16 v14, v16

    const-wide/16 v16, 0x0

    move-object/from16 v99, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v24, 0x0

    move-object/from16 v23, p3

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v15, p3

    const/4 v14, 0x1

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    :goto_16
    const/4 v13, 0x0

    goto :goto_17

    :cond_1a
    move-object/from16 v94, v10

    move-object/from16 v96, v11

    move-object/from16 v95, v12

    move-object/from16 v99, v15

    move/from16 v93, v28

    move-object/from16 v90, v53

    move-object/from16 v92, v54

    move-object/from16 v97, v55

    move-object/from16 v98, v63

    move-object/from16 v91, v64

    move-object v15, v14

    const/4 v14, 0x1

    goto :goto_16

    :goto_17
    invoke-virtual {v15, v13}, LJ/p;->q(Z)V

    move/from16 v2, v60

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v15, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v15, v14}, LJ/p;->q(Z)V

    const/4 v2, 0x0

    invoke-static {v13, v14, v15, v2}, LV1/C0;->e(IILJ/p;LV/q;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    if-eqz v41, :cond_1b

    const/16 v3, 0xe

    int-to-float v9, v3

    :goto_18
    move/from16 v3, v93

    goto :goto_19

    :cond_1b
    move/from16 v9, v27

    goto :goto_18

    :goto_19
    invoke-static {v1, v9, v3}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    const/16 v3, 0x8

    int-to-float v3, v3

    invoke-static {v3}, Lt/i;->h(F)Lt/f;

    move-result-object v3

    move-object/from16 v4, v94

    const/16 v5, 0x36

    invoke-static {v3, v4, v15, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v15, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v6, v15, LJ/p;->O:Z

    if-eqz v6, :cond_1c

    move-object/from16 v6, v99

    invoke-virtual {v15, v6}, LJ/p;->m(LD2/a;)V

    :goto_1a
    move-object/from16 v6, v91

    goto :goto_1b

    :cond_1c
    invoke-virtual {v15}, LJ/p;->i0()V

    goto :goto_1a

    :goto_1b
    invoke-static {v6, v15, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v3, v96

    invoke-static {v3, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v3, v15, LJ/p;->O:Z

    if-nez v3, :cond_1d

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v3, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1e

    :cond_1d
    move-object/from16 v3, v97

    goto :goto_1d

    :cond_1e
    :goto_1c
    move-object/from16 v3, v98

    goto :goto_1e

    :goto_1d
    invoke-static {v4, v15, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_1c

    :goto_1e
    invoke-static {v3, v15, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-nez v41, :cond_1f

    const v1, -0x721eedaa

    invoke-virtual {v15, v1}, LJ/p;->V(I)V

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v3

    const/16 v25, 0x0

    const v26, 0xfff8

    const-string v2, "Usernames are local to this device only."

    move-object/from16 v1, v92

    iget-wide v4, v1, LW1/a;->d:J

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v1, 0x0

    move-object v13, v1

    move-object v14, v1

    const-wide/16 v16, 0x0

    move-object v1, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v6, v90

    iget-object v6, v6, LW1/b;->k:LD0/J;

    move-object/from16 v22, v6

    const/16 v24, 0x6

    move-object/from16 v23, v1

    const-wide/16 v6, 0x0

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v15, 0x0

    invoke-virtual {v1, v15}, LJ/p;->q(Z)V

    goto :goto_1f

    :cond_1f
    move-object v1, v15

    move v15, v13

    const v3, -0x721c6d33

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    invoke-static {v2}, Lt/f0;->c(F)LV/q;

    move-result-object v2

    invoke-static {v1, v2}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v1, v15}, LJ/p;->q(Z)V

    :goto_1f
    const v2, -0x24b689a1

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    move-object/from16 v2, v62

    invoke-virtual {v1, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v14, v61

    if-nez v3, :cond_20

    if-ne v4, v14, :cond_21

    :cond_20
    new-instance v4, LV1/a;

    const/4 v3, 0x7

    invoke-direct {v4, v2, v3}, LV1/a;-><init>(LD2/a;I)V

    invoke-virtual {v1, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_21
    move-object v3, v4

    check-cast v3, LD2/a;

    invoke-virtual {v1, v15}, LJ/p;->q(Z)V

    const v13, 0x30000006

    const/16 v16, 0x1fc

    const-string v2, "Cancel"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x1

    move-object v12, v1

    move-object v15, v14

    move/from16 v14, v16

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    move-object/from16 v2, p2

    if-nez v2, :cond_22

    goto :goto_20

    :cond_22
    const-string v3, "Save changes"

    move-object/from16 v32, v3

    :goto_20
    iget-object v3, v0, LV1/I3;->B:LJ/c0;

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    const/4 v14, 0x1

    xor-int/lit8 v9, v4, 0x1

    invoke-static {}, Landroid/support/v4/media/session/b;->M()Li0/f;

    move-result-object v5

    const v4, -0x24b6734a

    invoke-virtual {v1, v4}, LJ/p;->V(I)V

    invoke-virtual {v1, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    move-object/from16 v6, v68

    invoke-virtual {v1, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v4, v7

    move-object/from16 v7, v67

    invoke-virtual {v1, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v4, v8

    move-object/from16 v8, v40

    invoke-virtual {v1, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v4, v10

    iget-object v10, v0, LV1/I3;->C:LV1/j4;

    invoke-virtual {v1, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v4, v11

    invoke-virtual {v1, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v4, v11

    move-object/from16 v11, v29

    invoke-virtual {v1, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v4, v12

    move-object/from16 v12, v31

    invoke-virtual {v1, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v13

    or-int/2addr v4, v13

    move-object/from16 v13, v30

    invoke-virtual {v1, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move-object/from16 v14, v66

    invoke-virtual {v1, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move/from16 p1, v9

    move-object/from16 v9, v65

    invoke-virtual {v1, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move-object/from16 p2, v5

    move-object/from16 v5, v69

    invoke-virtual {v1, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move-object/from16 v5, v70

    invoke-virtual {v1, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move-object/from16 v5, v71

    invoke-virtual {v1, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move-object/from16 v5, v95

    invoke-virtual {v1, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move-object/from16 v5, v74

    invoke-virtual {v1, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move-object/from16 v5, v73

    invoke-virtual {v1, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    move-object/from16 v5, v72

    invoke-virtual {v1, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    iget-object v5, v0, LV1/I3;->D:LJ/c0;

    invoke-virtual {v1, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v16

    or-int v4, v4, v16

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v4, :cond_23

    if-ne v0, v15, :cond_24

    :cond_23
    new-instance v0, LV1/F3;

    move-object/from16 v33, v0

    move-object/from16 v34, v10

    move-object/from16 v35, v11

    move-object/from16 v36, v2

    move-object/from16 v37, v3

    move-object/from16 v38, v6

    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move-object/from16 v41, v12

    move-object/from16 v42, v13

    move-object/from16 v43, v14

    move-object/from16 v44, v9

    move-object/from16 v45, v69

    move-object/from16 v46, v70

    move-object/from16 v47, v71

    move-object/from16 v48, v95

    move-object/from16 v49, v74

    move-object/from16 v50, v73

    move-object/from16 v51, v72

    move-object/from16 v52, v5

    invoke-direct/range {v33 .. v52}, LV1/F3;-><init>(LV1/j4;LV1/S2;Lcom/ar/music/app/data/UserProfile;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;LJ/c0;)V

    invoke-virtual {v1, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_24
    move-object v3, v0

    check-cast v3, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    const/high16 v13, 0x30030000

    const/16 v14, 0x154

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x1

    move-object/from16 v2, v32

    move-object/from16 v5, p2

    move/from16 v9, p1

    move-object v12, v1

    const/4 v0, 0x1

    invoke-static/range {v2 .. v14}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    invoke-virtual {v1, v0}, LJ/p;->q(Z)V

    :goto_21
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
