.class public final LV1/L0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LW1/b;

.field public final synthetic f:LW1/a;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:LD2/a;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:LR/a;


# direct methods
.method public constructor <init>(Ljava/lang/String;LW1/b;LW1/a;Ljava/lang/String;Ljava/lang/String;LD2/a;Ljava/lang/String;Ljava/lang/String;LR/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/L0;->d:Ljava/lang/String;

    iput-object p2, p0, LV1/L0;->e:LW1/b;

    iput-object p3, p0, LV1/L0;->f:LW1/a;

    iput-object p4, p0, LV1/L0;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/L0;->h:Ljava/lang/String;

    iput-object p6, p0, LV1/L0;->i:LD2/a;

    iput-object p7, p0, LV1/L0;->j:Ljava/lang/String;

    iput-object p8, p0, LV1/L0;->k:Ljava/lang/String;

    iput-object p9, p0, LV1/L0;->l:LR/a;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 63

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    check-cast v14, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v15, 0x2

    if-ne v1, v15, :cond_1

    invoke-virtual {v14}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v14}, LJ/p;->Q()V

    goto/16 :goto_d

    :cond_1
    :goto_0
    sget-object v13, LV/n;->a:LV/n;

    sget-object v1, Lt/i;->c:Lt/c;

    sget-object v2, LV/b;->p:LV/g;

    const/4 v12, 0x0

    invoke-static {v1, v2, v14, v12}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v2, v14, LJ/p;->P:I

    invoke-virtual {v14}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {v14, v13}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lu0/k;->c:Lu0/j;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, Lu0/j;->b:Lu0/i;

    invoke-virtual {v14}, LJ/p;->Z()V

    iget-boolean v5, v14, LJ/p;->O:Z

    if-eqz v5, :cond_2

    invoke-virtual {v14, v10}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v14}, LJ/p;->i0()V

    :goto_1
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v14, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->e:Lu0/h;

    invoke-static {v9, v14, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v8, Lu0/j;->g:Lu0/h;

    iget-boolean v1, v14, LJ/p;->O:Z

    if-nez v1, :cond_3

    invoke-virtual {v14}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    :cond_3
    invoke-static {v2, v14, v2, v8}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v14, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 v5, 0x0

    const/4 v6, 0x6

    iget-object v1, v0, LV1/L0;->d:Ljava/lang/String;

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v4, v14

    invoke-static/range {v1 .. v6}, LV1/C0;->i(Ljava/lang/String;LV/q;Lc0/u;LJ/p;II)V

    const/16 v1, 0x8

    int-to-float v3, v1

    invoke-static {v13, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v14, v1}, Lt/b;->b(LJ/p;LV/q;)V

    iget-object v4, v0, LV1/L0;->e:LW1/b;

    iget-object v1, v4, LW1/b;->g:LD0/J;

    invoke-static {v14}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-eqz v2, :cond_5

    const/16 v2, 0x20

    :goto_2
    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v5

    move-wide/from16 v19, v5

    goto :goto_3

    :cond_5
    const/16 v2, 0x2c

    goto :goto_2

    :goto_3
    invoke-static {v14}, LV1/C0;->w(LJ/p;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x22

    :goto_4
    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v5

    move-wide/from16 v26, v5

    goto :goto_5

    :cond_6
    const/16 v2, 0x2f

    goto :goto_4

    :goto_5
    const/16 v29, 0x0

    const v30, 0xfdfffd

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v21

    iget-object v5, v0, LV1/L0;->f:LW1/a;

    iget-wide v1, v5, LW1/a;->b:J

    const/16 v24, 0x0

    const v25, 0xfffa

    iget-object v6, v0, LV1/L0;->g:Ljava/lang/String;

    move-wide/from16 v26, v1

    move-object v1, v6

    const/4 v2, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v31, v5

    move-wide/from16 v5, v16

    const/16 v16, 0x0

    move-object/from16 v32, v7

    move-object/from16 v7, v16

    move-object/from16 v33, v8

    move-object/from16 v8, v16

    move-object/from16 v34, v9

    move-object/from16 v9, v16

    const-wide/16 v16, 0x0

    move-object/from16 v35, v10

    move-object/from16 v36, v11

    move-wide/from16 v10, v16

    const/16 v16, 0x0

    move-object/from16 v12, v16

    move-object/from16 v37, v13

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v14

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    move/from16 p2, v3

    move-object/from16 v38, v4

    move-wide/from16 v3, v26

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v1, 0x2355e54f

    move-object/from16 v14, p1

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    const/4 v1, 0x6

    const/4 v15, 0x1

    iget-object v13, v0, LV1/L0;->h:Ljava/lang/String;

    if-eqz v13, :cond_7

    invoke-static {v13}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_8

    :cond_7
    move-object/from16 v57, v31

    move-object/from16 v41, v37

    move-object/from16 v58, v38

    const/4 v15, 0x0

    goto/16 :goto_6

    :cond_8
    int-to-float v2, v1

    move-object/from16 v12, v37

    invoke-static {v12, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v2, 0xf

    iget-object v7, v0, LV1/L0;->i:LD2/a;

    if-eqz v7, :cond_9

    const v3, 0x47687d99

    invoke-virtual {v14, v3}, LJ/p;->V(I)V

    sget-object v21, LI0/y;->j:LI0/y;

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v19

    const/16 v29, 0x0

    const v30, 0xfffff9

    move-object/from16 v10, v38

    iget-object v2, v10, LW1/b;->j:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v21

    invoke-static/range {p2 .. p2}, Lx/e;->a(F)Lx/d;

    move-result-object v2

    invoke-static {v12, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v8, 0x7

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v2

    const/4 v3, 0x2

    int-to-float v3, v3

    const/4 v4, 0x0

    invoke-static {v2, v4, v3, v15}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v2

    const/16 v24, 0x0

    const v25, 0xfff8

    move-object/from16 v11, v31

    iget-wide v3, v11, LW1/a;->h:J

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v39, v10

    move-object/from16 v40, v11

    move-wide/from16 v10, v16

    const/16 v16, 0x0

    move-object/from16 v41, v12

    move-object/from16 v12, v16

    move-object/from16 v22, v13

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v14

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    move-object/from16 v1, v22

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v1, p1

    const/4 v14, 0x0

    invoke-virtual {v1, v14}, LJ/p;->q(Z)V

    move v15, v14

    move-object/from16 v58, v39

    move-object/from16 v57, v40

    move-object v14, v1

    goto :goto_6

    :cond_9
    move-object/from16 v41, v12

    move-object/from16 v22, v13

    move-object v1, v14

    move-object/from16 v40, v31

    move-object/from16 v39, v38

    const/4 v14, 0x0

    const v3, 0x476e78f3

    invoke-virtual {v1, v3}, LJ/p;->V(I)V

    sget-object v47, LI0/y;->i:LI0/y;

    invoke-static {v2}, Lp3/l;->M(I)J

    move-result-wide v45

    const/16 v55, 0x0

    const v56, 0xfffff9

    move-object/from16 v15, v39

    iget-object v2, v15, LW1/b;->j:LD0/J;

    const-wide/16 v43, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const-wide/16 v50, 0x0

    const-wide/16 v52, 0x0

    const/16 v54, 0x0

    move-object/from16 v42, v2

    invoke-static/range {v42 .. v56}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v21

    const/16 v24, 0x0

    const v25, 0xfffa

    const/4 v2, 0x0

    move-object/from16 v13, v40

    iget-wide v3, v13, LW1/a;->c:J

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x0

    move-object/from16 v57, v13

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-object/from16 v58, v15

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    move-object/from16 p1, v1

    move-object/from16 v1, v22

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v14, p1

    const/4 v15, 0x0

    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    :goto_6
    invoke-virtual {v14, v15}, LJ/p;->q(Z)V

    move/from16 v1, p2

    move-object/from16 v13, v41

    invoke-static {v13, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v14, v1}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v12, 0xa

    invoke-static {v12}, Lp3/l;->M(I)J

    move-result-wide v19

    const-wide/high16 v1, 0x3fe0000000000000L    # 0.5

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v29, 0x0

    const v30, 0xffff7d

    move-object/from16 v10, v58

    iget-object v1, v10, LW1/b;->e:LD0/J;

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    move-object/from16 v16, v1

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v21

    const/16 v24, 0x0

    const v25, 0xfffa

    iget-object v1, v0, LV1/L0;->j:Ljava/lang/String;

    const/4 v2, 0x0

    move-object/from16 v11, v57

    iget-wide v3, v11, LW1/a;->d:J

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 v59, v10

    move-object/from16 v60, v11

    move-wide/from16 v10, v16

    const/16 v16, 0x0

    move-object/from16 v12, v16

    move-object/from16 v61, v13

    move-object/from16 v13, v16

    const-wide/16 v16, 0x0

    move-object/from16 p1, v14

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    move-object/from16 v22, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const v1, 0x23564eea

    move-object/from16 v14, p1

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    iget-object v1, v0, LV1/L0;->k:Ljava/lang/String;

    if-eqz v1, :cond_a

    invoke-static {v1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_b

    :cond_a
    move-object/from16 p1, v14

    move-object/from16 v62, v61

    goto :goto_7

    :cond_b
    const/16 v2, 0xa

    int-to-float v2, v2

    move-object/from16 v15, v61

    invoke-static {v15, v2}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v14, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v24, 0x0

    const v25, 0xfffa

    const/4 v2, 0x0

    move-object/from16 v3, v60

    iget-wide v3, v3, LW1/a;->c:J

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v16, 0x0

    move-object/from16 p1, v14

    move-object/from16 v62, v15

    move-wide/from16 v14, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v2, v59

    iget-object v2, v2, LW1/b;->j:LD0/J;

    move-object/from16 v21, v2

    const/16 v23, 0x0

    move-object/from16 v22, p1

    const/4 v2, 0x0

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_7
    move-object/from16 v1, p1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    const/16 v3, 0x10

    int-to-float v3, v3

    move-object/from16 v4, v62

    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v1, v3}, Lt/b;->b(LJ/p;LV/q;)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v4, v3}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    invoke-static {v1}, Ld1/d;->o(LJ/p;)Lp/C0;

    move-result-object v4

    invoke-static {v3, v4}, Ld1/d;->l(LV/q;Lp/C0;)LV/q;

    move-result-object v3

    const/16 v4, 0x9

    int-to-float v4, v4

    invoke-static {v4}, Lt/i;->h(F)Lt/f;

    move-result-object v4

    sget-object v5, LV/b;->m:LV/h;

    const/4 v6, 0x6

    invoke-static {v4, v5, v1, v6}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v4

    iget v5, v1, LJ/p;->P:I

    invoke-virtual {v1}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v1, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    invoke-virtual {v1}, LJ/p;->Z()V

    iget-boolean v7, v1, LJ/p;->O:Z

    if-eqz v7, :cond_c

    move-object/from16 v7, v35

    invoke-virtual {v1, v7}, LJ/p;->m(LD2/a;)V

    :goto_8
    move-object/from16 v7, v36

    goto :goto_9

    :cond_c
    invoke-virtual {v1}, LJ/p;->i0()V

    goto :goto_8

    :goto_9
    invoke-static {v7, v1, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    move-object/from16 v4, v34

    invoke-static {v4, v1, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v4, v1, LJ/p;->O:Z

    if-nez v4, :cond_d

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_e

    :cond_d
    move-object/from16 v4, v33

    goto :goto_b

    :cond_e
    :goto_a
    move-object/from16 v4, v32

    goto :goto_c

    :goto_b
    invoke-static {v5, v1, v5, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    goto :goto_a

    :goto_c
    invoke-static {v4, v1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, v0, LV1/L0;->l:LR/a;

    invoke-virtual {v3, v1, v2}, LR/a;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    invoke-virtual {v1, v2}, LJ/p;->q(Z)V

    :goto_d
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
