.class public final Lz/a;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:Lo0/s;

.field public f:Lo0/j;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lz/c;


# direct methods
.method public constructor <init>(Lz/c;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lz/a;->i:Lz/c;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lz/a;

    iget-object v1, p0, Lz/a;->i:Lz/c;

    invoke-direct {v0, v1, p2}, Lz/a;-><init>(Lz/c;Lu2/d;)V

    iput-object p1, v0, Lz/a;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lz/a;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lz/a;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lz/a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lz/a;->g:I

    iget-object v3, v0, Lz/a;->i:Lz/c;

    sget-object v4, Lq2/y;->a:Lq2/y;

    sget-object v5, Lo0/j;->d:Lo0/j;

    const/4 v6, 0x1

    const/4 v7, 0x2

    const/4 v9, 0x3

    if-eqz v2, :cond_3

    if-eq v2, v6, :cond_2

    if-eq v2, v7, :cond_1

    if-ne v2, v9, :cond_0

    iget-object v2, v0, Lz/a;->e:Lo0/s;

    iget-object v3, v0, Lz/a;->h:Ljava/lang/Object;

    check-cast v3, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v6, p1

    move v8, v9

    const/4 v7, 0x0

    goto/16 :goto_c

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object v2, v0, Lz/a;->f:Lo0/j;

    iget-object v6, v0, Lz/a;->e:Lo0/s;

    iget-object v11, v0, Lz/a;->h:Ljava/lang/Object;

    check-cast v11, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v8, p1

    goto/16 :goto_6

    :cond_2
    iget-object v2, v0, Lz/a;->h:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v11, p1

    goto :goto_0

    :cond_3
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v0, Lz/a;->h:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    iput-object v2, v0, Lz/a;->h:Ljava/lang/Object;

    iput v6, v0, Lz/a;->g:I

    invoke-static {v2, v6, v5, v0}, Lr/V0;->b(Lo0/A;ZLo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v1, :cond_4

    return-object v1

    :cond_4
    :goto_0
    check-cast v11, Lo0/s;

    iget v12, v11, Lo0/s;->i:I

    invoke-static {v12, v9}, Lo0/q;->e(II)Z

    move-result v12

    if-nez v12, :cond_6

    const/4 v12, 0x4

    iget v13, v11, Lo0/s;->i:I

    invoke-static {v13, v12}, Lo0/q;->e(II)Z

    move-result v12

    if-eqz v12, :cond_5

    goto :goto_1

    :cond_5
    return-object v4

    :cond_6
    :goto_1
    iget-wide v12, v11, Lo0/s;->c:J

    invoke-static {v12, v13}, Lb0/c;->d(J)F

    move-result v14

    const/4 v15, 0x0

    cmpl-float v14, v14, v15

    if-ltz v14, :cond_7

    invoke-static {v12, v13}, Lb0/c;->d(J)F

    move-result v14

    iget-object v6, v2, Lo0/A;->h:Lo0/C;

    iget-wide v8, v6, Lo0/C;->z:J

    const/16 v6, 0x20

    shr-long/2addr v8, v6

    long-to-int v6, v8

    int-to-float v6, v6

    cmpg-float v6, v14, v6

    if-gez v6, :cond_7

    invoke-static {v12, v13}, Lb0/c;->e(J)F

    move-result v6

    cmpl-float v6, v6, v15

    if-ltz v6, :cond_7

    invoke-static {v12, v13}, Lb0/c;->e(J)F

    move-result v6

    iget-object v8, v2, Lo0/A;->h:Lo0/C;

    iget-wide v8, v8, Lo0/C;->z:J

    const-wide v12, 0xffffffffL

    and-long/2addr v8, v12

    long-to-int v8, v8

    int-to-float v8, v8

    cmpg-float v6, v6, v8

    if-gez v6, :cond_7

    const/4 v6, 0x1

    goto :goto_2

    :cond_7
    const/4 v6, 0x0

    :goto_2
    iget-boolean v8, v3, Lz/c;->t:Z

    if-nez v8, :cond_9

    if-eqz v6, :cond_8

    goto :goto_3

    :cond_8
    sget-object v6, Lo0/j;->e:Lo0/j;

    goto :goto_4

    :cond_9
    :goto_3
    move-object v6, v5

    :goto_4
    move-object/from16 v17, v11

    move-object v11, v2

    move-object v2, v6

    move-object/from16 v6, v17

    :goto_5
    iput-object v11, v0, Lz/a;->h:Ljava/lang/Object;

    iput-object v6, v0, Lz/a;->e:Lo0/s;

    iput-object v2, v0, Lz/a;->f:Lo0/j;

    iput v7, v0, Lz/a;->g:I

    invoke-virtual {v11, v2, v0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v1, :cond_a

    return-object v1

    :cond_a
    :goto_6
    check-cast v8, Lo0/i;

    iget-object v8, v8, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v9

    const/4 v12, 0x0

    :goto_7
    if-ge v12, v9, :cond_d

    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, Lo0/s;

    invoke-virtual {v14}, Lo0/s;->b()Z

    move-result v15

    move-object/from16 v16, v8

    if-nez v15, :cond_b

    iget-wide v7, v6, Lo0/s;->a:J

    move-object/from16 p1, v11

    iget-wide v10, v14, Lo0/s;->a:J

    invoke-static {v10, v11, v7, v8}, Lo0/r;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_c

    iget-boolean v7, v14, Lo0/s;->d:Z

    if-eqz v7, :cond_c

    goto :goto_8

    :cond_b
    move-object/from16 p1, v11

    :cond_c
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v11, p1

    move-object/from16 v8, v16

    const/4 v7, 0x2

    goto :goto_7

    :cond_d
    move-object/from16 p1, v11

    const/4 v13, 0x0

    :goto_8
    check-cast v13, Lo0/s;

    if-nez v13, :cond_e

    goto :goto_9

    :cond_e
    iget-wide v7, v6, Lo0/s;->b:J

    iget-wide v9, v13, Lo0/s;->b:J

    sub-long/2addr v9, v7

    invoke-virtual/range {p1 .. p1}, Lo0/A;->j()Lv0/N0;

    move-result-object v7

    invoke-interface {v7}, Lv0/N0;->c()J

    move-result-wide v7

    cmp-long v7, v9, v7

    if-ltz v7, :cond_f

    :goto_9
    const/4 v13, 0x0

    goto :goto_a

    :cond_f
    iget-wide v7, v13, Lo0/s;->c:J

    iget-wide v9, v6, Lo0/s;->c:J

    invoke-static {v7, v8, v9, v10}, Lb0/c;->g(JJ)J

    move-result-wide v7

    invoke-static {v7, v8}, Lb0/c;->c(J)F

    move-result v7

    invoke-virtual/range {p1 .. p1}, Lo0/A;->j()Lv0/N0;

    move-result-object v8

    invoke-interface {v8}, Lv0/N0;->e()F

    move-result v8

    cmpl-float v7, v7, v8

    if-lez v7, :cond_16

    :goto_a
    if-eqz v13, :cond_15

    iget-object v2, v3, Lz/c;->s:LD2/a;

    invoke-interface {v2}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_10

    goto :goto_f

    :cond_10
    invoke-virtual {v13}, Lo0/s;->a()V

    move-object/from16 v3, p1

    move-object v2, v6

    :goto_b
    iput-object v3, v0, Lz/a;->h:Ljava/lang/Object;

    iput-object v2, v0, Lz/a;->e:Lo0/s;

    const/4 v7, 0x0

    iput-object v7, v0, Lz/a;->f:Lo0/j;

    const/4 v8, 0x3

    iput v8, v0, Lz/a;->g:I

    invoke-virtual {v3, v5, v0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_11

    return-object v1

    :cond_11
    :goto_c
    check-cast v6, Lo0/i;

    iget-object v6, v6, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v9

    const/4 v10, 0x0

    :goto_d
    if-ge v10, v9, :cond_13

    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, Lo0/s;

    invoke-virtual {v12}, Lo0/s;->b()Z

    move-result v13

    if-nez v13, :cond_12

    iget-wide v13, v2, Lo0/s;->a:J

    iget-wide v7, v12, Lo0/s;->a:J

    invoke-static {v7, v8, v13, v14}, Lo0/r;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_12

    iget-boolean v7, v12, Lo0/s;->d:Z

    if-eqz v7, :cond_12

    goto :goto_e

    :cond_12
    add-int/lit8 v10, v10, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x3

    goto :goto_d

    :cond_13
    const/4 v11, 0x0

    :goto_e
    check-cast v11, Lo0/s;

    if-nez v11, :cond_14

    return-object v4

    :cond_14
    invoke-virtual {v11}, Lo0/s;->a()V

    goto :goto_b

    :cond_15
    :goto_f
    return-object v4

    :cond_16
    move-object/from16 v11, p1

    const/4 v7, 0x2

    goto/16 :goto_5
.end method
