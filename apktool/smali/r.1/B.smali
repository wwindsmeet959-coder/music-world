.class public final Lr/B;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:LE2/v;

.field public i:Ln3/a;

.field public j:Lo0/s;

.field public k:Z

.field public l:F

.field public m:I

.field public synthetic n:Ljava/lang/Object;

.field public final synthetic o:LE2/m;

.field public final synthetic p:LE2/v;

.field public final synthetic q:Lr/T;

.field public final synthetic r:LE2/m;

.field public final synthetic s:LD2/e;

.field public final synthetic t:LD2/a;

.field public final synthetic u:LE2/m;


# direct methods
.method public constructor <init>(LD2/a;LE2/v;Lr/T;LD2/f;LD2/e;LD2/a;LD2/c;Lu2/d;)V
    .locals 0

    check-cast p1, LE2/m;

    iput-object p1, p0, Lr/B;->o:LE2/m;

    iput-object p2, p0, Lr/B;->p:LE2/v;

    iput-object p3, p0, Lr/B;->q:Lr/T;

    check-cast p4, LE2/m;

    iput-object p4, p0, Lr/B;->r:LE2/m;

    iput-object p5, p0, Lr/B;->s:LD2/e;

    iput-object p6, p0, Lr/B;->t:LD2/a;

    check-cast p7, LE2/m;

    iput-object p7, p0, Lr/B;->u:LE2/m;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 10

    new-instance v9, Lr/B;

    iget-object v6, p0, Lr/B;->t:LD2/a;

    iget-object v7, p0, Lr/B;->u:LE2/m;

    iget-object v1, p0, Lr/B;->o:LE2/m;

    iget-object v2, p0, Lr/B;->p:LE2/v;

    iget-object v4, p0, Lr/B;->r:LE2/m;

    iget-object v5, p0, Lr/B;->s:LD2/e;

    iget-object v3, p0, Lr/B;->q:Lr/T;

    move-object v0, v9

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, Lr/B;-><init>(LD2/a;LE2/v;Lr/T;LD2/f;LD2/e;LD2/a;LD2/c;Lu2/d;)V

    iput-object p1, v9, Lr/B;->n:Ljava/lang/Object;

    return-object v9
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/B;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/B;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/B;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/B;->m:I

    iget-object v3, v0, Lr/B;->p:LE2/v;

    sget-object v4, Lo0/j;->e:Lo0/j;

    const/4 v5, 0x2

    const/4 v6, 0x1

    iget-object v7, v0, Lr/B;->q:Lr/T;

    const/4 v10, 0x5

    const/4 v11, 0x4

    const/4 v12, 0x3

    const/4 v13, 0x0

    if-eqz v2, :cond_5

    if-eq v2, v6, :cond_4

    if-eq v2, v5, :cond_3

    if-eq v2, v12, :cond_2

    if-eq v2, v11, :cond_1

    if-ne v2, v10, :cond_0

    iget-object v2, v0, Lr/B;->h:LE2/v;

    iget-object v3, v0, Lr/B;->g:Ljava/lang/Object;

    check-cast v3, Lo0/A;

    iget-object v5, v0, Lr/B;->f:Ljava/lang/Object;

    check-cast v5, Lr/T;

    iget-object v7, v0, Lr/B;->e:Ljava/lang/Object;

    check-cast v7, LD2/e;

    iget-object v8, v0, Lr/B;->n:Ljava/lang/Object;

    check-cast v8, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v9, p1

    move-object v6, v4

    move-object v4, v5

    move v5, v10

    const/4 v14, 0x0

    goto/16 :goto_12

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget v2, v0, Lr/B;->l:F

    iget-object v5, v0, Lr/B;->j:Lo0/s;

    iget-object v15, v0, Lr/B;->i:Ln3/a;

    iget-object v10, v0, Lr/B;->h:LE2/v;

    iget-object v11, v0, Lr/B;->g:Ljava/lang/Object;

    check-cast v11, LE2/v;

    iget-object v12, v0, Lr/B;->f:Ljava/lang/Object;

    check-cast v12, Lo0/A;

    iget-object v14, v0, Lr/B;->e:Ljava/lang/Object;

    check-cast v14, Lo0/s;

    iget-object v8, v0, Lr/B;->n:Ljava/lang/Object;

    check-cast v8, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v19, v4

    move-object/from16 v17, v7

    move-object v9, v12

    const/4 v6, 0x4

    move-object v7, v3

    move-object v12, v11

    move-object v3, v14

    move-object v11, v15

    const-wide/16 v13, 0x0

    move-object/from16 v20, v10

    move-object v10, v8

    move-object/from16 v8, v20

    goto/16 :goto_c

    :cond_2
    iget v2, v0, Lr/B;->l:F

    iget-object v5, v0, Lr/B;->i:Ln3/a;

    iget-object v8, v0, Lr/B;->h:LE2/v;

    iget-object v9, v0, Lr/B;->g:Ljava/lang/Object;

    check-cast v9, LE2/v;

    iget-object v10, v0, Lr/B;->f:Ljava/lang/Object;

    check-cast v10, Lo0/A;

    iget-object v11, v0, Lr/B;->e:Ljava/lang/Object;

    check-cast v11, Lo0/s;

    iget-object v12, v0, Lr/B;->n:Ljava/lang/Object;

    check-cast v12, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v15, p1

    const/4 v14, 0x3

    move-object/from16 v20, v11

    move-object v11, v5

    move-object/from16 v5, v20

    move-object/from16 v21, v12

    move-object v12, v9

    move-object v9, v10

    move-object/from16 v10, v21

    goto/16 :goto_4

    :cond_3
    iget-boolean v2, v0, Lr/B;->k:Z

    iget-object v5, v0, Lr/B;->e:Ljava/lang/Object;

    check-cast v5, Lo0/s;

    iget-object v8, v0, Lr/B;->n:Ljava/lang/Object;

    check-cast v8, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v9, v8

    move-object v8, v5

    move-object/from16 v5, p1

    goto :goto_1

    :cond_4
    iget-object v2, v0, Lr/B;->n:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v8, p1

    goto :goto_0

    :cond_5
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v0, Lr/B;->n:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    sget-object v8, Lo0/j;->d:Lo0/j;

    iput-object v2, v0, Lr/B;->n:Ljava/lang/Object;

    iput v6, v0, Lr/B;->m:I

    invoke-static {v2, v13, v8, v0}, Lr/V0;->b(Lo0/A;ZLo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v1, :cond_6

    return-object v1

    :cond_6
    :goto_0
    check-cast v8, Lo0/s;

    iget-object v9, v0, Lr/B;->o:LE2/m;

    invoke-interface {v9}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Boolean;

    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    if-nez v9, :cond_7

    invoke-virtual {v8}, Lo0/s;->a()V

    :cond_7
    iput-object v2, v0, Lr/B;->n:Ljava/lang/Object;

    iput-object v8, v0, Lr/B;->e:Ljava/lang/Object;

    iput-boolean v9, v0, Lr/B;->k:Z

    iput v5, v0, Lr/B;->m:I

    invoke-static {v2, v0, v5}, Lr/V0;->c(Lo0/A;Lw2/h;I)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_8

    return-object v1

    :cond_8
    move/from16 v20, v9

    move-object v9, v2

    move/from16 v2, v20

    :goto_1
    check-cast v5, Lo0/s;

    const-wide/16 v10, 0x0

    iput-wide v10, v3, LE2/v;->d:J

    if-eqz v2, :cond_18

    :goto_2
    iget-wide v10, v5, Lo0/s;->a:J

    iget-object v2, v9, Lo0/A;->h:Lo0/C;

    iget-object v2, v2, Lo0/C;->v:Lo0/i;

    invoke-static {v2, v10, v11}, Lr/F;->f(Lo0/i;J)Z

    move-result v2

    if-eqz v2, :cond_9

    move-object/from16 v19, v4

    move-object/from16 v17, v7

    const/4 v6, 0x4

    const/4 v8, 0x0

    const-wide/16 v13, 0x0

    move-object v7, v3

    goto/16 :goto_d

    :cond_9
    invoke-virtual {v9}, Lo0/A;->j()Lv0/N0;

    move-result-object v2

    iget v8, v5, Lo0/s;->i:I

    invoke-static {v2, v8}, Lr/F;->g(Lv0/N0;I)F

    move-result v2

    new-instance v8, LE2/v;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    iput-wide v10, v8, LE2/v;->d:J

    new-instance v10, Ln3/a;

    invoke-direct {v10, v7}, Ln3/a;-><init>(Lr/T;)V

    move-object v12, v3

    move-object v11, v10

    move-object v10, v9

    :goto_3
    iput-object v10, v0, Lr/B;->n:Ljava/lang/Object;

    iput-object v5, v0, Lr/B;->e:Ljava/lang/Object;

    iput-object v9, v0, Lr/B;->f:Ljava/lang/Object;

    iput-object v12, v0, Lr/B;->g:Ljava/lang/Object;

    iput-object v8, v0, Lr/B;->h:LE2/v;

    iput-object v11, v0, Lr/B;->i:Ln3/a;

    const/4 v14, 0x0

    iput-object v14, v0, Lr/B;->j:Lo0/s;

    iput v2, v0, Lr/B;->l:F

    const/4 v14, 0x3

    iput v14, v0, Lr/B;->m:I

    invoke-virtual {v9, v4, v0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v1, :cond_a

    return-object v1

    :cond_a
    :goto_4
    check-cast v15, Lo0/i;

    iget-object v14, v15, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v13

    const/4 v6, 0x0

    :goto_5
    if-ge v6, v13, :cond_c

    invoke-interface {v14, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v17, v7

    move-object/from16 v7, v16

    check-cast v7, Lo0/s;

    move/from16 v18, v13

    move-object/from16 p1, v14

    iget-wide v13, v7, Lo0/s;->a:J

    move-object v7, v3

    move-object/from16 v19, v4

    iget-wide v3, v8, LE2/v;->d:J

    invoke-static {v13, v14, v3, v4}, Lo0/r;->a(JJ)Z

    move-result v3

    if-eqz v3, :cond_b

    move-object/from16 v14, v16

    goto :goto_6

    :cond_b
    add-int/lit8 v6, v6, 0x1

    move-object/from16 v14, p1

    move-object v3, v7

    move-object/from16 v7, v17

    move/from16 v13, v18

    move-object/from16 v4, v19

    goto :goto_5

    :cond_c
    move-object/from16 v19, v4

    move-object/from16 v17, v7

    move-object v7, v3

    const/4 v14, 0x0

    :goto_6
    move-object v3, v14

    check-cast v3, Lo0/s;

    if-nez v3, :cond_d

    :goto_7
    move-object v9, v10

    const/4 v6, 0x4

    const/4 v8, 0x0

    :goto_8
    const-wide/16 v13, 0x0

    goto/16 :goto_d

    :cond_d
    invoke-virtual {v3}, Lo0/s;->b()Z

    move-result v4

    if-eqz v4, :cond_e

    goto :goto_7

    :cond_e
    invoke-static {v3}, Lo0/q;->c(Lo0/s;)Z

    move-result v4

    if-eqz v4, :cond_12

    iget-object v3, v15, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    const/4 v6, 0x0

    :goto_9
    if-ge v6, v4, :cond_10

    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    move-object v13, v14

    check-cast v13, Lo0/s;

    iget-boolean v13, v13, Lo0/s;->d:Z

    if-eqz v13, :cond_f

    goto :goto_a

    :cond_f
    add-int/lit8 v6, v6, 0x1

    goto :goto_9

    :cond_10
    const/4 v14, 0x0

    :goto_a
    check-cast v14, Lo0/s;

    if-nez v14, :cond_11

    goto :goto_7

    :cond_11
    iget-wide v3, v14, Lo0/s;->a:J

    iput-wide v3, v8, LE2/v;->d:J

    const-wide/16 v13, 0x0

    goto :goto_b

    :cond_12
    invoke-virtual {v11, v3, v2}, Ln3/a;->a(Lo0/s;F)Lb0/c;

    move-result-object v4

    if-eqz v4, :cond_15

    invoke-virtual {v3}, Lo0/s;->a()V

    iget-wide v13, v4, Lb0/c;->a:J

    iput-wide v13, v12, LE2/v;->d:J

    invoke-virtual {v3}, Lo0/s;->b()Z

    move-result v4

    if-eqz v4, :cond_13

    move-object v8, v3

    move-object v9, v10

    const/4 v6, 0x4

    goto :goto_8

    :cond_13
    const-wide/16 v13, 0x0

    iput-wide v13, v11, Ln3/a;->a:J

    :cond_14
    :goto_b
    move-object v3, v7

    move-object/from16 v7, v17

    move-object/from16 v4, v19

    const/4 v6, 0x1

    const/4 v13, 0x0

    goto/16 :goto_3

    :cond_15
    const-wide/16 v13, 0x0

    sget-object v4, Lo0/j;->f:Lo0/j;

    iput-object v10, v0, Lr/B;->n:Ljava/lang/Object;

    iput-object v5, v0, Lr/B;->e:Ljava/lang/Object;

    iput-object v9, v0, Lr/B;->f:Ljava/lang/Object;

    iput-object v12, v0, Lr/B;->g:Ljava/lang/Object;

    iput-object v8, v0, Lr/B;->h:LE2/v;

    iput-object v11, v0, Lr/B;->i:Ln3/a;

    iput-object v3, v0, Lr/B;->j:Lo0/s;

    iput v2, v0, Lr/B;->l:F

    const/4 v6, 0x4

    iput v6, v0, Lr/B;->m:I

    invoke-virtual {v9, v4, v0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_16

    return-object v1

    :cond_16
    move-object/from16 v20, v5

    move-object v5, v3

    move-object/from16 v3, v20

    :goto_c
    invoke-virtual {v5}, Lo0/s;->b()Z

    move-result v4

    move-object v5, v3

    if-eqz v4, :cond_14

    move-object v9, v10

    const/4 v8, 0x0

    :goto_d
    if-eqz v8, :cond_19

    invoke-virtual {v8}, Lo0/s;->b()Z

    move-result v2

    if-eqz v2, :cond_17

    goto :goto_e

    :cond_17
    move-object v3, v7

    move-object/from16 v7, v17

    move-object/from16 v4, v19

    const/4 v6, 0x1

    const/4 v13, 0x0

    goto/16 :goto_2

    :cond_18
    move-object/from16 v19, v4

    move-object/from16 v17, v7

    move-object v7, v3

    :cond_19
    :goto_e
    if-eqz v8, :cond_2a

    iget-wide v2, v7, LE2/v;->d:J

    new-instance v4, Lb0/c;

    invoke-direct {v4, v2, v3}, Lb0/c;-><init>(J)V

    iget-object v2, v0, Lr/B;->r:LE2/m;

    invoke-interface {v2, v5, v8, v4}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v2, v7, LE2/v;->d:J

    new-instance v4, Lb0/c;

    invoke-direct {v4, v2, v3}, Lb0/c;-><init>(J)V

    iget-object v2, v0, Lr/B;->s:LD2/e;

    invoke-interface {v2, v8, v4}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v9, Lo0/A;->h:Lo0/C;

    iget-object v3, v3, Lo0/C;->v:Lo0/i;

    iget-wide v4, v8, Lo0/s;->a:J

    invoke-static {v3, v4, v5}, Lr/F;->f(Lo0/i;J)Z

    move-result v3

    if-eqz v3, :cond_1a

    :goto_f
    const/4 v14, 0x0

    goto/16 :goto_19

    :cond_1a
    move-object/from16 v7, v17

    :goto_10
    new-instance v3, LE2/v;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-wide v4, v3, LE2/v;->d:J

    move-object v4, v7

    move-object v8, v9

    move-object v7, v2

    move-object v2, v3

    move-object v3, v8

    :goto_11
    iput-object v8, v0, Lr/B;->n:Ljava/lang/Object;

    iput-object v7, v0, Lr/B;->e:Ljava/lang/Object;

    iput-object v4, v0, Lr/B;->f:Ljava/lang/Object;

    iput-object v3, v0, Lr/B;->g:Ljava/lang/Object;

    iput-object v2, v0, Lr/B;->h:LE2/v;

    const/4 v14, 0x0

    iput-object v14, v0, Lr/B;->i:Ln3/a;

    iput-object v14, v0, Lr/B;->j:Lo0/s;

    const/4 v5, 0x5

    iput v5, v0, Lr/B;->m:I

    move-object/from16 v6, v19

    invoke-virtual {v3, v6, v0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v1, :cond_1b

    return-object v1

    :cond_1b
    :goto_12
    check-cast v9, Lo0/i;

    iget-object v10, v9, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v11

    const/4 v12, 0x0

    :goto_13
    if-ge v12, v11, :cond_1d

    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    move-object v15, v13

    check-cast v15, Lo0/s;

    move-object/from16 v19, v6

    iget-wide v5, v15, Lo0/s;->a:J

    iget-wide v14, v2, LE2/v;->d:J

    invoke-static {v5, v6, v14, v15}, Lo0/r;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_1c

    move-object v14, v13

    goto :goto_14

    :cond_1c
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v6, v19

    const/4 v5, 0x5

    const/4 v14, 0x0

    goto :goto_13

    :cond_1d
    move-object/from16 v19, v6

    const/4 v14, 0x0

    :goto_14
    check-cast v14, Lo0/s;

    if-nez v14, :cond_1e

    const/4 v5, 0x1

    const/4 v14, 0x0

    goto :goto_18

    :cond_1e
    invoke-static {v14}, Lo0/q;->c(Lo0/s;)Z

    move-result v5

    if-eqz v5, :cond_22

    iget-object v5, v9, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    const/4 v9, 0x0

    :goto_15
    if-ge v9, v6, :cond_20

    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    move-object v11, v10

    check-cast v11, Lo0/s;

    iget-boolean v11, v11, Lo0/s;->d:Z

    if-eqz v11, :cond_1f

    goto :goto_16

    :cond_1f
    add-int/lit8 v9, v9, 0x1

    goto :goto_15

    :cond_20
    const/4 v10, 0x0

    :goto_16
    check-cast v10, Lo0/s;

    if-nez v10, :cond_21

    const/4 v5, 0x1

    goto :goto_18

    :cond_21
    iget-wide v5, v10, Lo0/s;->a:J

    iput-wide v5, v2, LE2/v;->d:J

    const/4 v5, 0x1

    goto :goto_11

    :cond_22
    const/4 v5, 0x1

    invoke-static {v14, v5}, Lo0/q;->i(Lo0/s;Z)J

    move-result-wide v9

    if-nez v4, :cond_23

    invoke-static {v9, v10}, Lb0/c;->c(J)F

    move-result v6

    goto :goto_17

    :cond_23
    sget-object v6, Lr/T;->d:Lr/T;

    if-ne v4, v6, :cond_24

    invoke-static {v9, v10}, Lb0/c;->e(J)F

    move-result v6

    goto :goto_17

    :cond_24
    invoke-static {v9, v10}, Lb0/c;->d(J)F

    move-result v6

    :goto_17
    const/4 v9, 0x0

    cmpg-float v6, v6, v9

    if-nez v6, :cond_25

    goto/16 :goto_11

    :cond_25
    :goto_18
    if-nez v14, :cond_26

    goto/16 :goto_f

    :cond_26
    invoke-virtual {v14}, Lo0/s;->b()Z

    move-result v2

    if-eqz v2, :cond_27

    goto/16 :goto_f

    :cond_27
    invoke-static {v14}, Lo0/q;->c(Lo0/s;)Z

    move-result v2

    if-eqz v2, :cond_29

    :goto_19
    if-nez v14, :cond_28

    iget-object v1, v0, Lr/B;->t:LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    goto :goto_1a

    :cond_28
    iget-object v1, v0, Lr/B;->u:LE2/m;

    invoke-interface {v1, v14}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1a

    :cond_29
    const/4 v2, 0x0

    invoke-static {v14, v2}, Lo0/q;->i(Lo0/s;Z)J

    move-result-wide v9

    new-instance v3, Lb0/c;

    invoke-direct {v3, v9, v10}, Lb0/c;-><init>(J)V

    invoke-interface {v7, v14, v3}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v14}, Lo0/s;->a()V

    iget-wide v9, v14, Lo0/s;->a:J

    move-object v2, v7

    move-object v7, v4

    move-wide v4, v9

    move-object v9, v8

    goto/16 :goto_10

    :cond_2a
    :goto_1a
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
