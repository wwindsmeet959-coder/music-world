.class public final LV1/L3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/ProfileTheme;

.field public final synthetic e:Lcom/ar/music/app/data/UserProfile;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:LV1/S2;

.field public final synthetic i:LV1/j4;

.field public final synthetic j:Ljava/util/List;

.field public final synthetic k:J

.field public final synthetic l:LW1/b;

.field public final synthetic m:LW1/a;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:LJ/c0;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/ProfileTheme;Lcom/ar/music/app/data/UserProfile;ZLjava/util/List;LV1/S2;LV1/j4;Ljava/util/List;JLW1/b;LW1/a;Ljava/lang/String;LJ/c0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/L3;->d:Lcom/ar/music/app/data/ProfileTheme;

    iput-object p2, p0, LV1/L3;->e:Lcom/ar/music/app/data/UserProfile;

    iput-boolean p3, p0, LV1/L3;->f:Z

    iput-object p4, p0, LV1/L3;->g:Ljava/util/List;

    iput-object p5, p0, LV1/L3;->h:LV1/S2;

    iput-object p6, p0, LV1/L3;->i:LV1/j4;

    iput-object p7, p0, LV1/L3;->j:Ljava/util/List;

    iput-wide p8, p0, LV1/L3;->k:J

    iput-object p10, p0, LV1/L3;->l:LW1/b;

    iput-object p11, p0, LV1/L3;->m:LW1/a;

    iput-object p12, p0, LV1/L3;->n:Ljava/lang/String;

    iput-object p13, p0, LV1/L3;->o:LJ/c0;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 78

    move-object/from16 v0, p0

    const/4 v3, 0x4

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const/16 v6, 0x10

    const/16 v7, 0x11

    move-object/from16 v9, p1

    check-cast v9, Lt/r;

    move-object/from16 v15, p2

    check-cast v15, LJ/p;

    move-object/from16 v10, p3

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    move-result v10

    const-string v11, "$this$GlassPanel"

    invoke-static {v11, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v9, v10, 0x11

    if-ne v9, v6, :cond_1

    invoke-virtual {v15}, LJ/p;->C()Z

    move-result v9

    if-nez v9, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v15}, LJ/p;->Q()V

    goto/16 :goto_29

    :cond_1
    :goto_0
    sget-object v9, LV/n;->a:LV/n;

    sget-object v14, Lt/i;->c:Lt/c;

    sget-object v13, LV/b;->p:LV/g;

    invoke-static {v14, v13, v15, v5}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v10

    iget v11, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v15, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v7

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lu0/j;->b:Lu0/i;

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v8, v15, LJ/p;->O:Z

    if-eqz v8, :cond_2

    invoke-virtual {v15, v1}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_1
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v12, Lu0/j;->g:Lu0/h;

    iget-boolean v2, v15, LJ/p;->O:Z

    if-nez v2, :cond_3

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v2, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    :cond_3
    invoke-static {v11, v15, v11, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v15, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9, v4}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v6

    int-to-float v7, v3

    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v6

    sget-object v7, Lx/e;->a:Lx/d;

    invoke-static {v6, v7}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v6

    iget-object v7, v0, LV1/L3;->d:Lcom/ar/music/app/data/ProfileTheme;

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileTheme;->getC1()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v11, Lc0/u;

    invoke-direct {v11, v3, v4}, Lc0/u;-><init>(J)V

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileTheme;->getC2()J

    move-result-wide v3

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    new-instance v5, Lc0/u;

    invoke-direct {v5, v3, v4}, Lc0/u;-><init>(J)V

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileTheme;->getC3()J

    move-result-wide v3

    invoke-static {v3, v4}, Lc0/p;->d(J)J

    move-result-wide v3

    move-object/from16 p1, v13

    new-instance v13, Lc0/u;

    invoke-direct {v13, v3, v4}, Lc0/u;-><init>(J)V

    filled-new-array {v11, v5, v13}, [Lc0/u;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v3}, LI0/E;->m(Ljava/util/List;)Lc0/C;

    move-result-object v3

    invoke-static {v6, v3}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v3, v15, v4}, Lt/n;->a(LV/q;LJ/p;I)V

    const/16 v3, 0x10

    int-to-float v4, v3

    invoke-static {v9, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v15, v3}, Lt/b;->b(LJ/p;LV/q;)V

    sget-object v3, LV/b;->n:LV/h;

    sget-object v5, Lt/i;->a:Lt/g0;

    const/16 v6, 0x30

    invoke-static {v5, v3, v15, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v15, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v13

    invoke-virtual {v15}, LJ/p;->Z()V

    move-object/from16 p2, v14

    iget-boolean v14, v15, LJ/p;->O:Z

    if-eqz v14, :cond_5

    invoke-virtual {v15, v1}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_5
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_2
    invoke-static {v8, v15, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v10, v15, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v5, v15, LJ/p;->O:Z

    if-nez v5, :cond_6

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v5, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_7

    :cond_6
    invoke-static {v6, v15, v6, v12}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_7
    invoke-static {v2, v15, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v5

    if-eqz v5, :cond_8

    const/16 v5, 0x4a

    :goto_3
    int-to-float v5, v5

    goto :goto_4

    :cond_8
    const/16 v5, 0x5a

    goto :goto_3

    :goto_4
    invoke-static {v15}, LV1/C0;->w(LJ/p;)Z

    move-result v6

    const/16 v20, 0x20

    const/16 v41, 0x1a

    if-eqz v6, :cond_9

    invoke-static/range {v41 .. v41}, Lp3/l;->M(I)J

    move-result-wide v13

    :goto_5
    move-wide/from16 v16, v13

    goto :goto_6

    :cond_9
    invoke-static/range {v20 .. v20}, Lp3/l;->M(I)J

    move-result-wide v13

    goto :goto_5

    :goto_6
    sget v6, Lcom/ar/music/app/data/UserProfile;->$stable:I

    or-int/lit8 v18, v6, 0x40

    iget-object v6, v0, LV1/L3;->e:Lcom/ar/music/app/data/UserProfile;

    const/16 v19, 0x18

    iget-object v14, v0, LV1/L3;->h:LV1/S2;

    const/4 v13, 0x0

    const/16 v21, 0x0

    move-object v11, v10

    move-object v10, v6

    move-object/from16 v42, v11

    move-object v11, v14

    move-object/from16 v43, v12

    move v12, v5

    move-object/from16 v5, p1

    move-object/from16 v44, p2

    move-object/from16 v45, v14

    move/from16 v14, v21

    move-object/from16 p1, v15

    move-wide/from16 v15, v16

    move-object/from16 v17, p1

    invoke-static/range {v10 .. v19}, Lp3/d;->j(Lcom/ar/music/app/data/UserProfile;LV1/S2;FLV/q;ZJLJ/p;II)V

    invoke-static {v9, v4}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v10

    move-object/from16 v15, p1

    invoke-static {v15, v10}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v10}, Lt/f0;->c(F)LV/q;

    move-result-object v11

    move-object/from16 v10, v44

    const/4 v12, 0x0

    invoke-static {v10, v5, v15, v12}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v10

    iget v12, v15, LJ/p;->P:I

    invoke-virtual {v15}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v15, v11}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v11

    invoke-virtual {v15}, LJ/p;->Z()V

    iget-boolean v14, v15, LJ/p;->O:Z

    if-eqz v14, :cond_a

    invoke-virtual {v15, v1}, LJ/p;->m(LD2/a;)V

    goto :goto_7

    :cond_a
    invoke-virtual {v15}, LJ/p;->i0()V

    :goto_7
    invoke-static {v8, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v14, v42

    invoke-static {v14, v15, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v10, v15, LJ/p;->O:Z

    if-nez v10, :cond_b

    invoke-virtual {v15}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v10, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_c

    :cond_b
    move-object/from16 v13, v43

    goto :goto_8

    :cond_c
    move-object/from16 v13, v43

    goto :goto_9

    :goto_8
    invoke-static {v12, v15, v12, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :goto_9
    invoke-static {v2, v15, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {v7}, Lcom/ar/music/app/data/ProfileTheme;->getLabel()Ljava/lang/String;

    move-result-object v7

    const-string v10, "Local profile \u00b7 "

    const-string v11, " theme"

    invoke-static {v10, v7, v11}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/4 v7, 0x0

    const/16 v16, 0x6

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object/from16 v46, v13

    move-object v13, v15

    move-object/from16 v47, v14

    move v14, v7

    move-object v7, v15

    move/from16 v15, v16

    invoke-static/range {v10 .. v15}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/4 v10, 0x2

    int-to-float v12, v10

    invoke-static {v9, v12}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v7, v10}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v10

    iget-object v13, v0, LV1/L3;->l:LW1/b;

    iget-object v11, v13, LW1/b;->h:LD0/J;

    invoke-static {v7}, LV1/C0;->w(LJ/p;)Z

    move-result v14

    if-eqz v14, :cond_d

    invoke-static/range {v41 .. v41}, Lp3/l;->M(I)J

    move-result-wide v14

    :goto_a
    move-wide/from16 v51, v14

    goto :goto_b

    :cond_d
    invoke-static/range {v20 .. v20}, Lp3/l;->M(I)J

    move-result-wide v14

    goto :goto_a

    :goto_b
    const/16 v60, 0x0

    const/16 v61, 0x0

    const-wide/16 v49, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const-wide/16 v56, 0x0

    const-wide/16 v58, 0x0

    const v62, 0xfffffd

    move-object/from16 v48, v11

    invoke-static/range {v48 .. v62}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v30

    iget-object v14, v0, LV1/L3;->m:LW1/a;

    move/from16 v31, v12

    iget-wide v11, v14, LW1/a;->b:J

    const/16 v27, 0x2

    const/16 v28, 0x0

    const/4 v15, 0x0

    move-wide/from16 v42, v11

    move-object v11, v15

    const-wide/16 v15, 0x0

    move-object v12, v14

    move-wide v14, v15

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x2

    const/16 v26, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    const/16 v33, 0xc30

    const v34, 0xd7fa

    move-object/from16 v65, v12

    move-object/from16 v64, v13

    move/from16 v63, v31

    move-wide/from16 v12, v42

    move-object/from16 v31, v7

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move/from16 v10, v63

    invoke-static {v9, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v11

    invoke-static {v7, v11}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v11

    const-string v12, "@"

    invoke-static {v12, v11}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v30

    sget-object v42, LI0/y;->j:LI0/y;

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 v14, v64

    iget-object v11, v14, LW1/b;->k:LD0/J;

    const-wide/16 v12, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const-wide/16 v21, 0x0

    const v25, 0xfffffb

    move-object/from16 v66, v14

    move-wide v14, v15

    move-object/from16 v16, v42

    invoke-static/range {v11 .. v25}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    const/16 v27, 0x1

    const/16 v28, 0x0

    const/4 v11, 0x0

    move-object/from16 v14, v65

    iget-wide v12, v14, LW1/a;->h:J

    const-wide/16 v15, 0x0

    move-object/from16 v67, v14

    move-wide v14, v15

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x2

    const/16 v26, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    const/16 v33, 0xc30

    const v34, 0xd7fa

    move/from16 v68, v10

    move-object/from16 v10, v30

    move-object/from16 v30, v31

    move-object/from16 v31, v7

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v10, -0x114b46b5

    invoke-virtual {v7, v10}, LJ/p;->V(I)V

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getBio()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_e

    const/4 v10, 0x5

    int-to-float v10, v10

    invoke-static {v9, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v7, v10}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getBio()Ljava/lang/String;

    move-result-object v10

    const/16 v33, 0x0

    const v34, 0xfffa

    const/4 v11, 0x0

    move-object/from16 v14, v67

    iget-wide v12, v14, LW1/a;->c:J

    const-wide/16 v15, 0x0

    move-object/from16 v69, v14

    move-wide v14, v15

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    move-object/from16 v11, v66

    iget-object v14, v11, LW1/b;->k:LD0/J;

    move-object/from16 v30, v14

    const/16 v32, 0x0

    move-object/from16 v31, v7

    move-object/from16 v43, v3

    move-object v3, v11

    const/4 v11, 0x0

    const-wide/16 v14, 0x0

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_c
    const/4 v10, 0x0

    goto :goto_d

    :cond_e
    move-object/from16 v43, v3

    move-object/from16 v3, v66

    move-object/from16 v69, v67

    goto :goto_c

    :goto_d
    invoke-virtual {v7, v10}, LJ/p;->q(Z)V

    const/16 v10, 0x8

    int-to-float v15, v10

    invoke-static {v9, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v7, v10}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v14, 0x6

    int-to-float v13, v14

    invoke-static {v13}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    invoke-static {v13}, Lt/i;->h(F)Lt/f;

    move-result-object v12

    new-instance v10, LV1/n3;

    iget-object v14, v0, LV1/L3;->n:Ljava/lang/String;

    move/from16 v16, v13

    const/4 v13, 0x1

    invoke-direct {v10, v6, v14, v13}, LV1/n3;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const v13, -0x656cd5f4

    invoke-static {v13, v10, v7}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v17

    const v18, 0x1801b0

    const/16 v19, 0x39

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v20, 0x0

    move/from16 v70, v16

    move/from16 v44, v15

    move-object/from16 v15, v20

    move-object/from16 v16, v17

    move-object/from16 v17, v7

    invoke-static/range {v10 .. v19}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    const/4 v10, 0x1

    invoke-virtual {v7, v10}, LJ/p;->q(Z)V

    invoke-virtual {v7, v10}, LJ/p;->q(Z)V

    const v10, 0x22e0a704

    invoke-virtual {v7, v10}, LJ/p;->V(I)V

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getGenres()Ljava/util/List;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    const/16 v15, 0xa

    const/16 v14, 0xe

    if-eqz v10, :cond_10

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getFavoriteArtists()Ljava/util/List;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_f

    goto :goto_e

    :cond_f
    move-object/from16 v64, v3

    move v3, v15

    const/4 v10, 0x0

    const/16 v37, 0x2

    goto/16 :goto_12

    :cond_10
    :goto_e
    int-to-float v10, v14

    invoke-static {v9, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v7, v10}, Lt/b;->b(LJ/p;LV/q;)V

    const v10, 0x22e0b775

    invoke-virtual {v7, v10}, LJ/p;->V(I)V

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getGenres()Ljava/util/List;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_11

    const/16 v16, 0x6

    const/16 v17, 0x6

    const-string v10, "Favourite genres"

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v13, v7

    move/from16 v14, v16

    move-object/from16 v64, v3

    move v3, v15

    move/from16 v15, v17

    invoke-static/range {v10 .. v15}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    move/from16 v15, v70

    invoke-static {v9, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v7, v10}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v15}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    invoke-static {v15}, Lt/i;->h(F)Lt/f;

    move-result-object v12

    new-instance v10, LV1/G3;

    const/4 v13, 0x1

    invoke-direct {v10, v13, v6}, LV1/G3;-><init>(ILjava/lang/Object;)V

    const v13, 0x2a050e68

    invoke-static {v13, v10, v7}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const v18, 0x1801b0

    const/16 v19, 0x39

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v17, 0x0

    move/from16 v71, v15

    move-object/from16 v15, v17

    move-object/from16 v17, v7

    invoke-static/range {v10 .. v19}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    :goto_f
    const/4 v10, 0x0

    goto :goto_10

    :cond_11
    move-object/from16 v64, v3

    move v3, v15

    move/from16 v71, v70

    goto :goto_f

    :goto_10
    invoke-virtual {v7, v10}, LJ/p;->q(Z)V

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getFavoriteArtists()Ljava/util/List;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_12

    int-to-float v10, v3

    invoke-static {v9, v10}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v7, v10}, Lt/b;->b(LJ/p;LV/q;)V

    const/4 v14, 0x6

    const/4 v15, 0x6

    const-string v10, "Favourite artists"

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v13, v7

    invoke-static/range {v10 .. v15}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    move/from16 v15, v71

    invoke-static {v9, v15}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v7, v10}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {v15}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    invoke-static {v15}, Lt/i;->h(F)Lt/f;

    move-result-object v12

    new-instance v10, LV1/G3;

    const/4 v14, 0x2

    invoke-direct {v10, v14, v6}, LV1/G3;-><init>(ILjava/lang/Object;)V

    const v13, -0x4323a8e1

    invoke-static {v13, v10, v7}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const v18, 0x1801b0

    const/16 v19, 0x39

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    move/from16 v37, v14

    move/from16 v14, v17

    move/from16 v70, v15

    move-object/from16 v15, v20

    move-object/from16 v17, v7

    invoke-static/range {v10 .. v19}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    :goto_11
    const/4 v10, 0x0

    goto :goto_12

    :cond_12
    move/from16 v70, v71

    const/16 v37, 0x2

    goto :goto_11

    :goto_12
    invoke-virtual {v7, v10}, LJ/p;->q(Z)V

    invoke-static {v9, v4}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    invoke-static {v7, v4}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static/range {v44 .. v44}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    invoke-static/range {v44 .. v44}, Lt/i;->h(F)Lt/f;

    move-result-object v12

    new-instance v4, LV1/d1;

    iget-object v15, v0, LV1/L3;->o:LJ/c0;

    move-object/from16 v14, v45

    const/4 v13, 0x4

    invoke-direct {v4, v14, v6, v15, v13}, LV1/d1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v10, -0x3c1708e

    invoke-static {v10, v4, v7}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v16

    const v18, 0x1801b0

    const/16 v19, 0x39

    const/4 v10, 0x0

    const/4 v4, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    move/from16 v39, v13

    move v13, v4

    move-object v4, v14

    move/from16 v14, v17

    move-object/from16 p1, v15

    move-object/from16 v15, v20

    move-object/from16 v17, v7

    invoke-static/range {v10 .. v19}, Lt/I;->a(LV/q;Lt/e;Lt/g;IILt/O;LR/a;LJ/p;II)V

    invoke-interface/range {p1 .. p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    const v11, 0x22e1a688

    invoke-virtual {v7, v11}, LJ/p;->V(I)V

    sget-object v14, LV/b;->m:LV/h;

    sget-object v15, LJ/l;->a:LJ/W;

    const/16 v12, 0x14

    const/16 v13, 0xc

    if-nez v10, :cond_13

    move-object v3, v4

    move-object/from16 v46, v5

    move/from16 p2, v13

    move-object v5, v14

    move-object v2, v15

    move-object/from16 v42, v64

    move-object/from16 v47, v69

    const/4 v4, 0x6

    goto/16 :goto_1d

    :cond_13
    int-to-float v11, v13

    const/high16 v13, 0x3f800000    # 1.0f

    invoke-static {v9, v11, v7, v9, v13}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v11

    int-to-float v13, v12

    invoke-static {v13}, Lx/e;->a(F)Lx/d;

    move-result-object v12

    invoke-static {v11, v12}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v11

    const v12, 0x3dcccccd    # 0.1f

    move-object/from16 v16, v14

    move-object/from16 v17, v15

    move-object/from16 v3, v69

    iget-wide v14, v3, LW1/a;->l:J

    move-object/from16 v65, v3

    move-object/from16 v48, v4

    invoke-static {v12, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v3

    sget-object v12, Lc0/p;->a:LI0/E;

    invoke-static {v11, v3, v4, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v3

    const/4 v4, 0x1

    int-to-float v11, v4

    const v4, 0x3eb33333    # 0.35f

    invoke-static {v4, v14, v15}, Lc0/u;->c(FJ)J

    move-result-wide v14

    invoke-static {v13}, Lx/e;->a(F)Lx/d;

    move-result-object v4

    invoke-static {v3, v11, v14, v15, v4}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v3

    const/16 v4, 0xe

    int-to-float v11, v4

    invoke-static {v3, v11}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v3

    invoke-static/range {v44 .. v44}, Lt/i;->h(F)Lt/f;

    move-result-object v11

    const/4 v14, 0x6

    invoke-static {v11, v5, v7, v14}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v11

    iget v12, v7, LJ/p;->P:I

    invoke-virtual {v7}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v7, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v7}, LJ/p;->Z()V

    iget-boolean v15, v7, LJ/p;->O:Z

    if-eqz v15, :cond_14

    invoke-virtual {v7, v1}, LJ/p;->m(LD2/a;)V

    goto :goto_13

    :cond_14
    invoke-virtual {v7}, LJ/p;->i0()V

    :goto_13
    invoke-static {v8, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v15, v47

    invoke-static {v15, v7, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v11, v7, LJ/p;->O:Z

    if-nez v11, :cond_15

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v11, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_16

    :cond_15
    move-object/from16 v13, v46

    goto :goto_14

    :cond_16
    move-object/from16 v13, v46

    goto :goto_15

    :goto_14
    invoke-static {v12, v7, v12, v13}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :goto_15
    invoke-static {v2, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const-string v3, "delete"

    invoke-virtual {v10, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_17

    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v11

    const-string v12, "Delete \u201c"

    const-string v14, "\u201d?"

    invoke-static {v12, v11, v14}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    :goto_16
    move-object/from16 v30, v11

    goto :goto_17

    :cond_17
    invoke-virtual {v6}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v11

    const-string v12, "Reset \u201c"

    const-string v14, "\u201d details?"

    invoke-static {v12, v11, v14}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    goto :goto_16

    :goto_17
    const/16 v24, 0x0

    const v25, 0xfffffb

    move-object/from16 v14, v64

    iget-object v11, v14, LW1/b;->j:LD0/J;

    const-wide/16 v18, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const-wide/16 v28, 0x0

    const/16 v31, 0x0

    move-object/from16 v46, v5

    move-object v4, v13

    const/16 p2, 0xc

    const/16 v5, 0x14

    move-wide/from16 v12, v18

    move-object/from16 v72, v14

    move-object v5, v15

    move-object/from16 v73, v16

    move-object/from16 v74, v17

    move-wide/from16 v14, v20

    move-object/from16 v16, v42

    move-object/from16 v17, v22

    move-object/from16 v18, v23

    move-wide/from16 v19, v26

    move-wide/from16 v21, v28

    move-object/from16 v23, v31

    invoke-static/range {v11 .. v25}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    const/16 v33, 0x0

    const v34, 0xfffa

    const/4 v11, 0x0

    move-object/from16 v14, v65

    iget-wide v12, v14, LW1/a;->b:J

    const-wide/16 v15, 0x0

    move-object/from16 v75, v14

    move-wide v14, v15

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    move-object/from16 v76, v10

    move-object/from16 v10, v30

    move-object/from16 v30, v31

    move-object/from16 v31, v7

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v10, v76

    invoke-virtual {v10, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_18

    const-string v11, "Removes this local profile and its picture from this device. Your library, downloads and listening history stay; this cannot be undone."

    :goto_18
    move-object/from16 v30, v11

    goto :goto_19

    :cond_18
    const-string v11, "Clears bio, location, picture, theme, genres, favourite artists and privacy switches back to defaults. Your name and username stay."

    goto :goto_18

    :goto_19
    invoke-static/range {p2 .. p2}, Lp3/l;->M(I)J

    move-result-wide v14

    const/16 v24, 0x0

    const v25, 0xfffffd

    move-object/from16 v12, v72

    iget-object v11, v12, LW1/b;->k:LD0/J;

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const-wide/16 v26, 0x0

    const/16 v23, 0x0

    move-object/from16 v42, v12

    move-wide/from16 v12, v16

    move-object/from16 v16, v18

    move-object/from16 v17, v19

    move-object/from16 v18, v20

    move-wide/from16 v19, v21

    move-wide/from16 v21, v26

    invoke-static/range {v11 .. v25}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v31

    const/16 v33, 0x0

    const v34, 0xfffa

    const/4 v11, 0x0

    move-object/from16 v14, v75

    iget-wide v12, v14, LW1/a;->c:J

    const-wide/16 v15, 0x0

    move-object/from16 v47, v14

    move-wide v14, v15

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    move-object/from16 v77, v10

    move-object/from16 v10, v30

    move-object/from16 v30, v31

    move-object/from16 v31, v7

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-static/range {v44 .. v44}, Lt/i;->h(F)Lt/f;

    move-result-object v10

    move-object/from16 v14, v73

    const/4 v15, 0x6

    invoke-static {v10, v14, v7, v15}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v10

    iget v11, v7, LJ/p;->P:I

    invoke-virtual {v7}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v7, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v13

    invoke-virtual {v7}, LJ/p;->Z()V

    iget-boolean v15, v7, LJ/p;->O:Z

    if-eqz v15, :cond_19

    invoke-virtual {v7, v1}, LJ/p;->m(LD2/a;)V

    goto :goto_1a

    :cond_19
    invoke-virtual {v7}, LJ/p;->i0()V

    :goto_1a
    invoke-static {v8, v7, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v5, v7, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v7, LJ/p;->O:Z

    if-nez v1, :cond_1a

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v1, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    :cond_1a
    invoke-static {v11, v7, v11, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1b
    invoke-static {v2, v7, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v1, 0x75f5633

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    move-object/from16 v1, p1

    invoke-virtual {v7, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_1c

    move-object/from16 v2, v74

    if-ne v4, v2, :cond_1d

    goto :goto_1b

    :cond_1c
    move-object/from16 v2, v74

    :goto_1b
    new-instance v4, LV1/m;

    const/16 v5, 0xf

    invoke-direct {v4, v1, v5}, LV1/m;-><init>(LJ/c0;I)V

    invoke-virtual {v7, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    move-object v11, v4

    check-cast v11, LD2/a;

    const/4 v4, 0x0

    invoke-virtual {v7, v4}, LJ/p;->q(Z)V

    const v21, 0x30000006

    const/16 v22, 0x1fc

    const-string v10, "Cancel"

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v4, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    move-object v5, v14

    move-object v14, v4

    const/4 v4, 0x6

    move-object/from16 v20, v7

    invoke-static/range {v10 .. v22}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    move-object/from16 v10, v77

    invoke-virtual {v10, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1e

    const-string v8, "Yes, delete"

    goto :goto_1c

    :cond_1e
    const-string v8, "Yes, reset"

    :goto_1c
    invoke-static {v10, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v15

    const v3, 0x75f71fd

    invoke-virtual {v7, v3}, LJ/p;->V(I)V

    invoke-virtual {v7, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v7, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v3, v11

    move-object/from16 v14, v48

    invoke-virtual {v7, v14}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v3, v11

    invoke-virtual {v7, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v3, v11

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v3, :cond_1f

    if-ne v11, v2, :cond_20

    :cond_1f
    new-instance v11, LV1/o0;

    invoke-direct {v11, v10, v14, v6, v1}, LV1/o0;-><init>(Ljava/lang/String;LV1/S2;Lcom/ar/music/app/data/UserProfile;LJ/c0;)V

    invoke-virtual {v7, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_20
    check-cast v11, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v7, v1}, LJ/p;->q(Z)V

    const/high16 v21, 0x30000000

    const/16 v22, 0x1dc

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v1, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x1

    move-object v10, v8

    move-object v3, v14

    move-object v14, v1

    move-object/from16 v20, v7

    invoke-static/range {v10 .. v22}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    const/4 v1, 0x1

    invoke-virtual {v7, v1}, LJ/p;->q(Z)V

    invoke-virtual {v7}, LJ/p;->s()V

    :goto_1d
    invoke-virtual {v7}, LJ/p;->t()V

    const/16 v1, 0x12

    int-to-float v1, v1

    invoke-static {v9, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v7, v1}, Lt/b;->b(LJ/p;LV/q;)V

    iget-boolean v1, v0, LV1/L3;->f:Z

    if-eqz v1, :cond_36

    const v1, 0x3977a271

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    iget-object v1, v0, LV1/L3;->g:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    const-string v6, "Liked songs"

    invoke-static {v6, v1}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v1

    invoke-static {}, Lp3/l;->E()Li0/f;

    move-result-object v6

    const v8, 0x22e2e8e5

    invoke-virtual {v7, v8}, LJ/p;->V(I)V

    invoke-virtual {v7, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v8, :cond_21

    if-ne v10, v2, :cond_22

    :cond_21
    new-instance v10, LV1/h3;

    const/16 v8, 0xf

    invoke-direct {v10, v3, v8}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_22
    check-cast v10, LD2/a;

    invoke-virtual {v7}, LJ/p;->t()V

    new-instance v8, Lq2/o;

    invoke-direct {v8, v1, v6, v10}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/L3;->i:LV1/j4;

    iget-object v1, v1, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    const-string v6, "Total playlists"

    invoke-static {v6, v1}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v1

    invoke-static {}, LG2/a;->z()Li0/f;

    move-result-object v6

    const v10, 0x22e2fd49

    invoke-virtual {v7, v10}, LJ/p;->V(I)V

    invoke-virtual {v7, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_23

    if-ne v11, v2, :cond_24

    :cond_23
    new-instance v11, LV1/h3;

    const/16 v10, 0x10

    invoke-direct {v11, v3, v10}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v11}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_24
    check-cast v11, LD2/a;

    invoke-virtual {v7}, LJ/p;->t()V

    new-instance v10, Lq2/o;

    invoke-direct {v10, v1, v6, v11}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v1, v0, LV1/L3;->j:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    const-string v6, "Recently played"

    invoke-static {v6, v1}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v1

    invoke-static {}, LG2/a;->x()Li0/f;

    move-result-object v6

    const v11, 0x22e310c5

    invoke-virtual {v7, v11}, LJ/p;->V(I)V

    invoke-virtual {v7, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_25

    if-ne v12, v2, :cond_26

    :cond_25
    new-instance v12, LV1/h3;

    const/16 v2, 0x11

    invoke-direct {v12, v3, v2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v7, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_26
    check-cast v12, LD2/a;

    invoke-virtual {v7}, LJ/p;->t()V

    new-instance v2, Lq2/o;

    invoke-direct {v2, v1, v6, v12}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lq2/o;

    const/16 v3, 0x3c

    int-to-long v11, v3

    iget-wide v13, v0, LV1/L3;->k:J

    div-long/2addr v13, v11

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v6, " min"

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v6, "Collection time"

    invoke-static {v6, v3}, Lq2/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Lq2/i;

    move-result-object v3

    sget-object v6, Lp3/l;->g:Li0/f;

    if-eqz v6, :cond_27

    goto/16 :goto_1e

    :cond_27
    new-instance v6, Li0/e;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-string v12, "Rounded.DiscFull"

    const/high16 v13, 0x41c00000    # 24.0f

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const/high16 v16, 0x41c00000    # 24.0f

    const-wide/16 v17, 0x0

    const/16 v21, 0x60

    move-object v11, v6

    invoke-direct/range {v11 .. v21}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v11, Li0/G;->a:I

    new-instance v11, Lc0/S;

    sget-wide v12, Lc0/u;->b:J

    invoke-direct {v11, v12, v13}, Lc0/S;-><init>(J)V

    new-instance v12, LE2/z;

    const/4 v13, 0x3

    const/4 v14, 0x0

    invoke-direct {v12, v13, v14}, LE2/z;-><init>(IZ)V

    const/high16 v13, 0x41a00000    # 20.0f

    const/high16 v14, 0x41800000    # 16.0f

    invoke-virtual {v12, v13, v14}, LE2/z;->m(FF)V

    const/high16 v15, 0x40000000    # 2.0f

    invoke-virtual {v12, v15}, LE2/z;->j(F)V

    const/high16 v14, -0x40000000    # -2.0f

    invoke-virtual {v12, v14}, LE2/z;->r(F)V

    invoke-virtual {v12, v14}, LE2/z;->j(F)V

    invoke-virtual {v12, v15}, LE2/z;->r(F)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v4, 0x41000000    # 8.0f

    invoke-virtual {v12, v13, v4}, LE2/z;->m(FF)V

    const/high16 v13, 0x40400000    # 3.0f

    invoke-virtual {v12, v13}, LE2/z;->r(F)V

    const v17, 0x3ee66666    # 0.45f

    const/high16 v18, 0x3f800000    # 1.0f

    const/4 v13, 0x0

    const v16, 0x3f0ccccd    # 0.55f

    const/high16 v19, 0x3f800000    # 1.0f

    const/high16 v20, 0x3f800000    # 1.0f

    move-object v14, v12

    move v15, v13

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const v13, -0x4119999a    # -0.45f

    const/high16 v15, -0x40800000    # -1.0f

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-virtual {v12, v14, v13, v14, v15}, LE2/z;->o(FFFF)V

    const/high16 v13, 0x41b00000    # 22.0f

    invoke-virtual {v12, v13, v4}, LE2/z;->k(FF)V

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/4 v13, 0x0

    const v16, -0x40f33333    # -0.55f

    const/high16 v19, -0x40800000    # -1.0f

    const/high16 v20, -0x40800000    # -1.0f

    move-object v14, v12

    move v4, v15

    move v15, v13

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const v13, 0x3ee66666    # 0.45f

    const/high16 v14, 0x3f800000    # 1.0f

    invoke-virtual {v12, v4, v13, v4, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v4, 0x41200000    # 10.0f

    const/high16 v13, 0x40800000    # 4.0f

    invoke-virtual {v12, v4, v13}, LE2/z;->m(FF)V

    const/high16 v17, -0x3f000000    # -8.0f

    const v18, 0x40651eb8    # 3.58f

    const v15, -0x3f728f5c    # -4.42f

    const/16 v16, 0x0

    const/high16 v19, -0x3f000000    # -8.0f

    const/high16 v20, 0x41000000    # 8.0f

    move-object v14, v12

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const v13, 0x40651eb8    # 3.58f

    const/high16 v14, 0x41000000    # 8.0f

    invoke-virtual {v12, v13, v14, v14, v14}, LE2/z;->o(FFFF)V

    const v13, -0x3f9ae148    # -3.58f

    const/high16 v15, -0x3f000000    # -8.0f

    invoke-virtual {v12, v14, v13, v14, v15}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v13, v15, v15, v15}, LE2/z;->o(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v13, 0x41600000    # 14.0f

    invoke-virtual {v12, v4, v13}, LE2/z;->m(FF)V

    const/high16 v17, -0x40000000    # -2.0f

    const v18, -0x4099999a    # -0.9f

    const v15, -0x40733333    # -1.1f

    const/high16 v19, -0x40000000    # -2.0f

    const/high16 v20, -0x40000000    # -2.0f

    move-object v14, v12

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const v4, 0x3f666666    # 0.9f

    const/high16 v13, 0x40000000    # 2.0f

    const/high16 v14, -0x40000000    # -2.0f

    invoke-virtual {v12, v4, v14, v13, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v13, v4, v13, v13}, LE2/z;->o(FFFF)V

    const v4, -0x4099999a    # -0.9f

    invoke-virtual {v12, v4, v13, v14, v13}, LE2/z;->o(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    iget-object v4, v12, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v6, v4, v11}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v6}, Li0/e;->b()Li0/f;

    move-result-object v6

    sput-object v6, Lp3/l;->g:Li0/f;

    :goto_1e
    const/4 v4, 0x0

    invoke-direct {v1, v3, v6, v4}, Lq2/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v8, v10, v2, v1}, [Lq2/o;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v7}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-eqz v2, :cond_28

    move/from16 v2, v37

    goto :goto_1f

    :cond_28
    move/from16 v2, v39

    :goto_1f
    invoke-static {v2, v1}, Lr2/l;->C(ILjava/util/List;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_20
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_35

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-static {v9}, Landroidx/compose/foundation/layout/a;->i(LV/q;)LV/q;

    move-result-object v3

    const/16 v4, 0xa

    int-to-float v6, v4

    invoke-static {v6}, Lt/i;->h(F)Lt/f;

    move-result-object v8

    const/4 v15, 0x6

    invoke-static {v8, v5, v7, v15}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v8

    invoke-static {v7}, LJ/d;->H(LJ/p;)I

    move-result v10

    invoke-virtual {v7}, LJ/p;->y()LJ/n0;

    move-result-object v11

    invoke-static {v7, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v12, Lu0/k;->c:Lu0/j;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v12

    invoke-virtual {v7}, LJ/p;->Z()V

    invoke-virtual {v7}, LJ/p;->B()Z

    move-result v13

    if-eqz v13, :cond_29

    invoke-virtual {v7, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_21

    :cond_29
    invoke-virtual {v7}, LJ/p;->i0()V

    :goto_21
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v12

    invoke-static {v12, v7, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v8

    invoke-static {v8, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v8

    invoke-virtual {v7}, LJ/p;->B()Z

    move-result v11

    if-nez v11, :cond_2a

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v11, v12}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_2b

    :cond_2a
    invoke-static {v10, v7, v10, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_2b
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v8

    invoke-static {v8, v7, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const v3, -0x1148111b

    invoke-virtual {v7, v3}, LJ/p;->V(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_22
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_34

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq2/o;

    iget-object v8, v3, Lq2/o;->d:Ljava/lang/Object;

    check-cast v8, Lq2/i;

    iget-object v10, v3, Lq2/o;->e:Ljava/lang/Object;

    check-cast v10, Li0/f;

    iget-object v3, v3, Lq2/o;->f:Ljava/lang/Object;

    move-object/from16 v20, v3

    check-cast v20, LD2/a;

    iget-object v3, v8, Lq2/i;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v8, v8, Lq2/i;->e:Ljava/lang/Object;

    check-cast v8, Ljava/lang/String;

    const/high16 v35, 0x3f800000    # 1.0f

    invoke-static/range {v35 .. v35}, Lt/f0;->c(F)LV/q;

    move-result-object v11

    const/16 v13, 0x14

    int-to-float v12, v13

    invoke-static {v12}, Lx/e;->a(F)Lx/d;

    move-result-object v14

    invoke-static {v11, v14}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v11

    invoke-virtual/range {v47 .. v47}, LW1/a;->f()Z

    move-result v14

    if-eqz v14, :cond_2c

    sget v14, Lc0/u;->i:I

    move-object/from16 v73, v5

    invoke-static {}, Lc0/p;->w()J

    move-result-wide v4

    const v14, 0x3d4ccccd    # 0.05f

    :goto_23
    invoke-static {v14, v4, v5}, Lc0/u;->c(FJ)J

    move-result-wide v4

    goto :goto_24

    :cond_2c
    move-object/from16 v73, v5

    sget v4, Lc0/u;->i:I

    invoke-static {}, Lc0/p;->w()J

    move-result-wide v4

    const v14, 0x3f0ccccd    # 0.55f

    goto :goto_23

    :goto_24
    invoke-static {v4, v5, v11}, Landroidx/compose/foundation/a;->c(JLV/q;)LV/q;

    move-result-object v4

    const/4 v5, 0x1

    int-to-float v11, v5

    invoke-virtual/range {v47 .. v47}, LW1/a;->e()J

    move-result-wide v13

    invoke-static {v12}, Lx/e;->a(F)Lx/d;

    move-result-object v12

    invoke-static {v4, v11, v13, v14, v12}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v16

    if-eqz v20, :cond_2d

    const/16 v17, 0x0

    const/16 v21, 0x7

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-static/range {v16 .. v21}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v16

    :cond_2d
    move/from16 v13, p2

    move-object/from16 v4, v16

    int-to-float v11, v13

    invoke-static {v4, v11}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v4

    sget-object v11, Lt/i;->c:Lt/c;

    move-object/from16 v14, v46

    const/4 v12, 0x0

    invoke-static {v11, v14, v7, v12}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v11

    invoke-static {v7}, LJ/d;->H(LJ/p;)I

    move-result v5

    invoke-virtual {v7}, LJ/p;->y()LJ/n0;

    move-result-object v12

    invoke-static {v7, v4}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v13

    invoke-virtual {v7}, LJ/p;->Z()V

    invoke-virtual {v7}, LJ/p;->B()Z

    move-result v16

    if-eqz v16, :cond_2e

    invoke-virtual {v7, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_25

    :cond_2e
    invoke-virtual {v7}, LJ/p;->i0()V

    :goto_25
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v13

    invoke-static {v13, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v11

    invoke-static {v11, v7, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v11

    invoke-virtual {v7}, LJ/p;->B()Z

    move-result v12

    if-nez v12, :cond_2f

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_30

    :cond_2f
    invoke-static {v5, v7, v5, v11}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_30
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v5

    invoke-static {v5, v7, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static/range {v70 .. v70}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    const/16 v5, 0x36

    move-object/from16 v13, v43

    invoke-static {v4, v13, v7, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    invoke-static {v7}, LJ/d;->H(LJ/p;)I

    move-result v5

    invoke-virtual {v7}, LJ/p;->y()LJ/n0;

    move-result-object v11

    invoke-static {v7, v9}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v12

    invoke-static {}, Lu0/j;->a()Lu0/i;

    move-result-object v15

    invoke-virtual {v7}, LJ/p;->Z()V

    invoke-virtual {v7}, LJ/p;->B()Z

    move-result v16

    if-eqz v16, :cond_31

    invoke-virtual {v7, v15}, LJ/p;->m(LD2/a;)V

    goto :goto_26

    :cond_31
    invoke-virtual {v7}, LJ/p;->i0()V

    :goto_26
    invoke-static {}, Lu0/j;->c()Lu0/h;

    move-result-object v15

    invoke-static {v15, v7, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->e()Lu0/h;

    move-result-object v4

    invoke-static {v4, v7, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {}, Lu0/j;->b()Lu0/h;

    move-result-object v4

    invoke-virtual {v7}, LJ/p;->B()Z

    move-result v11

    if-nez v11, :cond_32

    invoke-virtual {v7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    invoke-static {v11, v15}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_33

    :cond_32
    invoke-static {v5, v7, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_33
    invoke-static {}, Lu0/j;->d()Lu0/h;

    move-result-object v4

    invoke-static {v4, v7, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual/range {v47 .. v47}, LW1/a;->a()J

    move-result-wide v4

    const/16 v15, 0xe

    int-to-float v11, v15

    invoke-static {v9, v11}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v12

    const/4 v11, 0x0

    const/16 v16, 0x1b0

    const/16 v36, 0x0

    move-object/from16 v38, v13

    move-object/from16 v37, v14

    const/16 v39, 0x14

    const/16 v40, 0xc

    move-wide v13, v4

    move v5, v15

    const/4 v4, 0x6

    move-object v15, v7

    invoke-static/range {v10 .. v16}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    invoke-virtual/range {v42 .. v42}, LW1/b;->b()LD0/J;

    move-result-object v17

    const-wide/high16 v10, 0x4027000000000000L    # 11.5

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v20

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v18, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v25, 0x0

    const-wide/16 v27, 0x0

    const v31, 0xfffffd

    invoke-static/range {v17 .. v31}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v30

    invoke-virtual/range {v47 .. v47}, LW1/a;->c()J

    move-result-wide v12

    const/16 v27, 0x1

    const/16 v28, 0x0

    const/4 v11, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x2

    const/16 v26, 0x0

    const/16 v32, 0x0

    const/16 v33, 0xc30

    const v34, 0xd7fa

    move-object v10, v3

    move-object/from16 v31, v7

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v7}, LJ/p;->s()V

    move/from16 v3, v70

    invoke-static {v9, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v10

    invoke-static {v7, v10}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {v42 .. v42}, LW1/b;->c()LD0/J;

    move-result-object v11

    invoke-static/range {v41 .. v41}, Lp3/l;->M(I)J

    move-result-wide v14

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-wide/16 v12, 0x0

    const-wide/16 v21, 0x0

    const v25, 0xfffffd

    invoke-static/range {v11 .. v25}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v30

    invoke-virtual/range {v47 .. v47}, LW1/a;->b()J

    move-result-wide v12

    const/16 v27, 0x0

    const/4 v11, 0x0

    const-wide/16 v14, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v33, 0x0

    const v34, 0xfffa

    move-object v10, v8

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v7}, LJ/p;->s()V

    move v15, v4

    move-object/from16 v46, v37

    move-object/from16 v43, v38

    move/from16 p2, v40

    move-object/from16 v5, v73

    const/16 v4, 0xa

    goto/16 :goto_22

    :cond_34
    move/from16 v40, p2

    move-object/from16 v73, v5

    move v4, v15

    move-object/from16 v38, v43

    move-object/from16 v37, v46

    move/from16 v3, v70

    const/16 v5, 0xe

    const/high16 v35, 0x3f800000    # 1.0f

    const/16 v36, 0x0

    const/16 v39, 0x14

    invoke-virtual {v7}, LJ/p;->t()V

    invoke-virtual {v7}, LJ/p;->s()V

    invoke-static {v9, v6}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v7, v2}, Lt/b;->b(LJ/p;LV/q;)V

    move-object/from16 v5, v73

    goto/16 :goto_20

    :cond_35
    invoke-virtual {v7}, LJ/p;->t()V

    :goto_27
    move/from16 v1, v68

    goto :goto_28

    :cond_36
    move/from16 v40, p2

    const v1, 0x399d425c    # 2.9994815E-4f

    invoke-virtual {v7, v1}, LJ/p;->V(I)V

    invoke-virtual/range {v42 .. v42}, LW1/b;->b()LD0/J;

    move-result-object v10

    invoke-static/range {v40 .. v40}, Lp3/l;->M(I)J

    move-result-wide v13

    const/16 v23, 0x0

    const v24, 0xfffffd

    const-wide/16 v11, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const-wide/16 v20, 0x0

    const/16 v22, 0x0

    invoke-static/range {v10 .. v24}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v30

    invoke-virtual/range {v47 .. v47}, LW1/a;->d()J

    move-result-wide v12

    const/16 v33, 0x0

    const v34, 0xfffa

    const-string v10, "Listening stats, top artists, moods and recently played are hidden on this profile because \u201cPrivate local presentation\u201d is on. Turn it off in Edit profile to show them."

    const/4 v11, 0x0

    const-wide/16 v14, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x6

    move-object/from16 v31, v7

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v7}, LJ/p;->t()V

    goto :goto_27

    :goto_28
    invoke-static {v9, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v7, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-static {}, Lcom/ar/music/app/data/ProfileKt;->consentLine()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {v42 .. v42}, LW1/b;->b()LD0/J;

    move-result-object v11

    const/16 v1, 0xb

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v14

    const/16 v24, 0x0

    const v25, 0xfffffd

    const-wide/16 v12, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    invoke-static/range {v11 .. v25}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v30

    invoke-virtual/range {v47 .. v47}, LW1/a;->d()J

    move-result-wide v12

    const/16 v33, 0x0

    const v34, 0xfffa

    const/4 v11, 0x0

    const-wide/16 v14, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v32, 0x0

    move-object/from16 v31, v7

    invoke-static/range {v10 .. v34}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    invoke-virtual {v7}, LJ/p;->s()V

    :goto_29
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
