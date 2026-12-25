.class public abstract Lr/F;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-wide/high16 v0, 0x3fc0000000000000L    # 0.125

    double-to-float v0, v0

    const/16 v1, 0x12

    int-to-float v1, v1

    div-float/2addr v0, v1

    sput v0, Lr/F;->a:F

    return-void
.end method

.method public static final a(Lo0/A;JLw2/c;)Ljava/lang/Object;
    .locals 17

    move-wide/from16 v0, p1

    move-object/from16 v2, p3

    instance-of v3, v2, Lr/w;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lr/w;

    iget v4, v3, Lr/w;->g:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lr/w;->g:I

    goto :goto_0

    :cond_0
    new-instance v3, Lr/w;

    invoke-direct {v3, v2}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object v2, v3, Lr/w;->f:Ljava/lang/Object;

    sget-object v4, Lv2/a;->d:Lv2/a;

    iget v5, v3, Lr/w;->g:I

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v5, :cond_2

    if-ne v5, v6, :cond_1

    iget-object v0, v3, Lr/w;->e:LE2/v;

    iget-object v1, v3, Lr/w;->d:Lo0/A;

    invoke-static {v2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v2}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v2, p0

    iget-object v5, v2, Lo0/A;->h:Lo0/C;

    iget-object v5, v5, Lo0/C;->v:Lo0/i;

    invoke-static {v5, v0, v1}, Lr/F;->f(Lo0/i;J)Z

    move-result v5

    if-eqz v5, :cond_3

    return-object v7

    :cond_3
    new-instance v5, LE2/v;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-wide v0, v5, LE2/v;->d:J

    move-object v0, v5

    :goto_1
    iput-object v2, v3, Lr/w;->d:Lo0/A;

    iput-object v0, v3, Lr/w;->e:LE2/v;

    iput v6, v3, Lr/w;->g:I

    sget-object v1, Lo0/j;->e:Lo0/j;

    invoke-virtual {v2, v1, v3}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_4

    return-object v4

    :cond_4
    move-object/from16 v16, v2

    move-object v2, v1

    move-object/from16 v1, v16

    :goto_2
    check-cast v2, Lo0/i;

    iget-object v5, v2, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v8

    const/4 v9, 0x0

    move v10, v9

    :goto_3
    if-ge v10, v8, :cond_6

    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, Lo0/s;

    iget-wide v12, v12, Lo0/s;->a:J

    iget-wide v14, v0, LE2/v;->d:J

    invoke-static {v12, v13, v14, v15}, Lo0/r;->a(JJ)Z

    move-result v12

    if-eqz v12, :cond_5

    goto :goto_4

    :cond_5
    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_6
    move-object v11, v7

    :goto_4
    check-cast v11, Lo0/s;

    if-nez v11, :cond_7

    move-object v11, v7

    goto :goto_7

    :cond_7
    invoke-static {v11}, Lo0/q;->c(Lo0/s;)Z

    move-result v5

    if-eqz v5, :cond_b

    iget-object v2, v2, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v5

    :goto_5
    if-ge v9, v5, :cond_9

    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, Lo0/s;

    iget-boolean v10, v10, Lo0/s;->d:Z

    if-eqz v10, :cond_8

    goto :goto_6

    :cond_8
    add-int/lit8 v9, v9, 0x1

    goto :goto_5

    :cond_9
    move-object v8, v7

    :goto_6
    check-cast v8, Lo0/s;

    if-nez v8, :cond_a

    goto :goto_7

    :cond_a
    iget-wide v8, v8, Lo0/s;->a:J

    iput-wide v8, v0, LE2/v;->d:J

    goto :goto_8

    :cond_b
    invoke-static {v11, v6}, Lo0/q;->i(Lo0/s;Z)J

    move-result-wide v8

    const-wide/16 v12, 0x0

    invoke-static {v8, v9, v12, v13}, Lb0/c;->b(JJ)Z

    move-result v2

    if-nez v2, :cond_d

    :goto_7
    if-eqz v11, :cond_c

    invoke-virtual {v11}, Lo0/s;->b()Z

    move-result v0

    if-nez v0, :cond_c

    move-object v7, v11

    :cond_c
    return-object v7

    :cond_d
    :goto_8
    move-object v2, v1

    goto :goto_1
.end method

.method public static final b(Lo0/A;JILD0/a;Lw2/a;)Ljava/lang/Object;
    .locals 17

    move-wide/from16 v0, p1

    move-object/from16 v2, p5

    instance-of v3, v2, Lr/x;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Lr/x;

    iget v4, v3, Lr/x;->k:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Lr/x;->k:I

    goto :goto_0

    :cond_0
    new-instance v3, Lr/x;

    invoke-direct {v3, v2}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object v2, v3, Lr/x;->j:Ljava/lang/Object;

    sget-object v4, Lv2/a;->d:Lv2/a;

    iget v5, v3, Lr/x;->k:I

    const/4 v6, 0x1

    const/4 v7, 0x2

    const/4 v8, 0x0

    if-eqz v5, :cond_3

    if-eq v5, v6, :cond_2

    if-ne v5, v7, :cond_1

    iget v0, v3, Lr/x;->i:F

    iget-object v1, v3, Lr/x;->h:Lo0/s;

    iget-object v5, v3, Lr/x;->g:Ln3/a;

    iget-object v9, v3, Lr/x;->f:LE2/v;

    iget-object v10, v3, Lr/x;->e:Lo0/A;

    iget-object v11, v3, Lr/x;->d:LD2/e;

    invoke-static {v2}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v2, v9

    move v9, v0

    move-object v0, v11

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v0, v3, Lr/x;->i:F

    iget-object v1, v3, Lr/x;->g:Ln3/a;

    iget-object v5, v3, Lr/x;->f:LE2/v;

    iget-object v9, v3, Lr/x;->e:Lo0/A;

    iget-object v10, v3, Lr/x;->d:LD2/e;

    invoke-static {v2}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v16, v9

    move v9, v0

    move-object v0, v10

    move-object v10, v5

    move-object/from16 v5, v16

    goto :goto_2

    :cond_3
    invoke-static {v2}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object v2, Lr/T;->e:Lr/T;

    move-object/from16 v5, p0

    iget-object v9, v5, Lo0/A;->h:Lo0/C;

    iget-object v9, v9, Lo0/C;->v:Lo0/i;

    invoke-static {v9, v0, v1}, Lr/F;->f(Lo0/i;J)Z

    move-result v9

    if-eqz v9, :cond_4

    goto/16 :goto_a

    :cond_4
    invoke-virtual/range {p0 .. p0}, Lo0/A;->j()Lv0/N0;

    move-result-object v9

    move/from16 v10, p3

    invoke-static {v9, v10}, Lr/F;->g(Lv0/N0;I)F

    move-result v9

    new-instance v10, LE2/v;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    iput-wide v0, v10, LE2/v;->d:J

    new-instance v0, Ln3/a;

    invoke-direct {v0, v2}, Ln3/a;-><init>(Lr/T;)V

    move-object v1, v0

    move-object/from16 v0, p4

    :goto_1
    iput-object v0, v3, Lr/x;->d:LD2/e;

    iput-object v5, v3, Lr/x;->e:Lo0/A;

    iput-object v10, v3, Lr/x;->f:LE2/v;

    iput-object v1, v3, Lr/x;->g:Ln3/a;

    iput-object v8, v3, Lr/x;->h:Lo0/s;

    iput v9, v3, Lr/x;->i:F

    iput v6, v3, Lr/x;->k:I

    sget-object v2, Lo0/j;->e:Lo0/j;

    invoke-virtual {v5, v2, v3}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_5

    return-object v4

    :cond_5
    :goto_2
    check-cast v2, Lo0/i;

    iget-object v11, v2, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v12

    const/4 v14, 0x0

    :goto_3
    if-ge v14, v12, :cond_7

    invoke-interface {v11, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    move-object v6, v15

    check-cast v6, Lo0/s;

    iget-wide v7, v6, Lo0/s;->a:J

    move v6, v14

    iget-wide v13, v10, LE2/v;->d:J

    invoke-static {v7, v8, v13, v14}, Lo0/r;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_6

    goto :goto_4

    :cond_6
    add-int/lit8 v14, v6, 0x1

    const/4 v6, 0x1

    const/4 v7, 0x2

    const/4 v8, 0x0

    goto :goto_3

    :cond_7
    const/4 v15, 0x0

    :goto_4
    move-object v6, v15

    check-cast v6, Lo0/s;

    if-nez v6, :cond_8

    :goto_5
    const/4 v8, 0x0

    goto/16 :goto_a

    :cond_8
    invoke-virtual {v6}, Lo0/s;->b()Z

    move-result v7

    if-eqz v7, :cond_9

    goto :goto_5

    :cond_9
    invoke-static {v6}, Lo0/q;->c(Lo0/s;)Z

    move-result v7

    if-eqz v7, :cond_d

    iget-object v2, v2, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    const/4 v13, 0x0

    :goto_6
    if-ge v13, v6, :cond_b

    invoke-interface {v2, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Lo0/s;

    iget-boolean v8, v8, Lo0/s;->d:Z

    if-eqz v8, :cond_a

    goto :goto_7

    :cond_a
    add-int/lit8 v13, v13, 0x1

    goto :goto_6

    :cond_b
    const/4 v7, 0x0

    :goto_7
    check-cast v7, Lo0/s;

    if-nez v7, :cond_c

    goto :goto_5

    :cond_c
    iget-wide v6, v7, Lo0/s;->a:J

    iput-wide v6, v10, LE2/v;->d:J

    goto :goto_8

    :cond_d
    invoke-virtual {v1, v6, v9}, Ln3/a;->a(Lo0/s;F)Lb0/c;

    move-result-object v2

    if-eqz v2, :cond_f

    iget-wide v7, v2, Lb0/c;->a:J

    invoke-static {v7, v8}, Lb0/c;->d(J)F

    move-result v2

    new-instance v7, Ljava/lang/Float;

    invoke-direct {v7, v2}, Ljava/lang/Float;-><init>(F)V

    invoke-interface {v0, v6, v7}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v6}, Lo0/s;->b()Z

    move-result v2

    if-eqz v2, :cond_e

    move-object v8, v6

    goto :goto_a

    :cond_e
    const-wide/16 v6, 0x0

    iput-wide v6, v1, Ln3/a;->a:J

    :goto_8
    const/4 v6, 0x1

    const/4 v7, 0x2

    const/4 v8, 0x0

    goto/16 :goto_1

    :cond_f
    sget-object v2, Lo0/j;->f:Lo0/j;

    iput-object v0, v3, Lr/x;->d:LD2/e;

    iput-object v5, v3, Lr/x;->e:Lo0/A;

    iput-object v10, v3, Lr/x;->f:LE2/v;

    iput-object v1, v3, Lr/x;->g:Ln3/a;

    iput-object v6, v3, Lr/x;->h:Lo0/s;

    iput v9, v3, Lr/x;->i:F

    const/4 v7, 0x2

    iput v7, v3, Lr/x;->k:I

    invoke-virtual {v5, v2, v3}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v4, :cond_10

    return-object v4

    :cond_10
    move-object v2, v10

    move-object v10, v5

    move-object v5, v1

    move-object v1, v6

    :goto_9
    invoke-virtual {v1}, Lo0/s;->b()Z

    move-result v1

    if-eqz v1, :cond_11

    goto :goto_5

    :goto_a
    return-object v8

    :cond_11
    move-object v1, v5

    move-object v5, v10

    const/4 v6, 0x1

    const/4 v8, 0x0

    move-object v10, v2

    goto/16 :goto_1
.end method

.method public static final c(Lo0/A;JLw2/c;)Ljava/lang/Object;
    .locals 9

    instance-of v0, p3, Lr/y;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lr/y;

    iget v1, v0, Lr/y;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/y;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/y;

    invoke-direct {v0, p3}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p3, v0, Lr/y;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/y;->g:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lr/y;->e:LE2/w;

    iget-object p1, v0, Lr/y;->d:Lo0/s;

    :try_start_0
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Lo0/k; {:try_start_0 .. :try_end_0} :catch_1

    goto/16 :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p3, p0, Lo0/A;->h:Lo0/C;

    iget-object p3, p3, Lo0/C;->v:Lo0/i;

    invoke-static {p3, p1, p2}, Lr/F;->f(Lo0/i;J)Z

    move-result p3

    if-eqz p3, :cond_3

    return-object v4

    :cond_3
    iget-object p3, p0, Lo0/A;->h:Lo0/C;

    iget-object p3, p3, Lo0/C;->v:Lo0/i;

    iget-object p3, p3, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p3}, Ljava/util/List;->size()I

    move-result v2

    const/4 v5, 0x0

    :goto_1
    if-ge v5, v2, :cond_5

    invoke-interface {p3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lo0/s;

    iget-wide v7, v7, Lo0/s;->a:J

    invoke-static {v7, v8, p1, p2}, Lo0/r;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_5
    move-object v6, v4

    :goto_2
    move-object p1, v6

    check-cast p1, Lo0/s;

    if-nez p1, :cond_6

    return-object v4

    :cond_6
    new-instance p2, LE2/w;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    new-instance p3, LE2/w;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    iput-object p1, p3, LE2/w;->d:Ljava/lang/Object;

    invoke-virtual {p0}, Lo0/A;->j()Lv0/N0;

    move-result-object v2

    invoke-interface {v2}, Lv0/N0;->c()J

    move-result-wide v5

    :try_start_1
    new-instance v2, Lr/z;

    invoke-direct {v2, p3, p2, v4}, Lr/z;-><init>(LE2/w;LE2/w;Lu2/d;)V

    iput-object p1, v0, Lr/y;->d:Lo0/s;

    iput-object p2, v0, Lr/y;->e:LE2/w;

    iput v3, v0, Lr/y;->g:I

    invoke-virtual {p0, v5, v6, v2, v0}, Lo0/A;->k(JLD2/e;Lw2/a;)Ljava/lang/Object;

    move-result-object p0
    :try_end_1
    .catch Lo0/k; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p0, v1, :cond_8

    return-object v1

    :catch_0
    move-object p0, p2

    :catch_1
    iget-object p0, p0, LE2/w;->d:Ljava/lang/Object;

    check-cast p0, Lo0/s;

    if-nez p0, :cond_7

    move-object v4, p1

    goto :goto_3

    :cond_7
    move-object v4, p0

    :cond_8
    :goto_3
    return-object v4
.end method

.method public static final d(Lo0/A;JLD2/c;Lw2/c;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p4, Lr/D;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lr/D;

    iget v1, v0, Lr/D;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/D;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/D;

    invoke-direct {v0, p4}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p4, v0, Lr/D;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/D;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lr/D;->e:LD2/c;

    iget-object p1, v0, Lr/D;->d:Lo0/A;

    invoke-static {p4}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p3, p0

    move-object p0, p1

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p4}, Lq2/a;->e(Ljava/lang/Object;)V

    :goto_1
    iput-object p0, v0, Lr/D;->d:Lo0/A;

    iput-object p3, v0, Lr/D;->e:LD2/c;

    iput v3, v0, Lr/D;->g:I

    invoke-static {p0, p1, p2, v0}, Lr/F;->a(Lo0/A;JLw2/c;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_3

    return-object v1

    :cond_3
    :goto_2
    check-cast p4, Lo0/s;

    if-nez p4, :cond_4

    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p0

    :cond_4
    invoke-static {p4}, Lo0/q;->c(Lo0/s;)Z

    move-result p1

    if-eqz p1, :cond_5

    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p0

    :cond_5
    invoke-interface {p3, p4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide p1, p4, Lo0/s;->a:J

    goto :goto_1
.end method

.method public static final e(Lo0/A;JLA/J;Lw2/a;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p4

    instance-of v1, v0, Lr/E;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lr/E;

    iget v2, v1, Lr/E;->j:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lr/E;->j:I

    goto :goto_0

    :cond_0
    new-instance v1, Lr/E;

    invoke-direct {v1, v0}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object v0, v1, Lr/E;->i:Ljava/lang/Object;

    sget-object v2, Lv2/a;->d:Lv2/a;

    iget v3, v1, Lr/E;->j:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    iget-object v3, v1, Lr/E;->h:LE2/v;

    iget-object v7, v1, Lr/E;->g:Lo0/A;

    iget-object v8, v1, Lr/E;->f:Lr/T;

    iget-object v9, v1, Lr/E;->e:Lo0/A;

    iget-object v10, v1, Lr/E;->d:LD2/c;

    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v16, v9

    move-object v9, v3

    move-object/from16 v3, v16

    goto :goto_4

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object v0, Lr/T;->e:Lr/T;

    move-object/from16 v3, p0

    iget-object v7, v3, Lo0/A;->h:Lo0/C;

    iget-object v7, v7, Lo0/C;->v:Lo0/i;

    move-wide/from16 v8, p1

    invoke-static {v7, v8, v9}, Lr/F;->f(Lo0/i;J)Z

    move-result v7

    if-eqz v7, :cond_3

    :goto_1
    const/4 v6, 0x0

    goto/16 :goto_c

    :cond_3
    move-object v7, v1

    move-object v1, v0

    move-object/from16 v0, p3

    :goto_2
    new-instance v10, LE2/v;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    iput-wide v8, v10, LE2/v;->d:J

    move-object v8, v1

    move-object v1, v7

    move-object v7, v3

    :goto_3
    iput-object v0, v1, Lr/E;->d:LD2/c;

    iput-object v3, v1, Lr/E;->e:Lo0/A;

    iput-object v8, v1, Lr/E;->f:Lr/T;

    iput-object v7, v1, Lr/E;->g:Lo0/A;

    iput-object v10, v1, Lr/E;->h:LE2/v;

    iput v4, v1, Lr/E;->j:I

    sget-object v9, Lo0/j;->e:Lo0/j;

    invoke-virtual {v7, v9, v1}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object v9

    if-ne v9, v2, :cond_4

    return-object v2

    :cond_4
    move-object/from16 v16, v10

    move-object v10, v0

    move-object v0, v9

    move-object/from16 v9, v16

    :goto_4
    check-cast v0, Lo0/i;

    iget-object v11, v0, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v12

    const/4 v13, 0x0

    :goto_5
    if-ge v13, v12, :cond_6

    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, Lo0/s;

    iget-wide v5, v15, Lo0/s;->a:J

    move-object/from16 p0, v1

    move-object v15, v2

    iget-wide v1, v9, LE2/v;->d:J

    invoke-static {v5, v6, v1, v2}, Lo0/r;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_6

    :cond_5
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v1, p0

    move-object v2, v15

    goto :goto_5

    :cond_6
    move-object/from16 p0, v1

    move-object v15, v2

    const/4 v14, 0x0

    :goto_6
    check-cast v14, Lo0/s;

    if-nez v14, :cond_7

    const/4 v14, 0x0

    goto :goto_b

    :cond_7
    invoke-static {v14}, Lo0/q;->c(Lo0/s;)Z

    move-result v1

    if-eqz v1, :cond_b

    iget-object v0, v0, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_7
    if-ge v2, v1, :cond_9

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lo0/s;

    iget-boolean v6, v6, Lo0/s;->d:Z

    if-eqz v6, :cond_8

    goto :goto_8

    :cond_8
    add-int/lit8 v2, v2, 0x1

    goto :goto_7

    :cond_9
    const/4 v5, 0x0

    :goto_8
    check-cast v5, Lo0/s;

    if-nez v5, :cond_a

    goto :goto_b

    :cond_a
    iget-wide v0, v5, Lo0/s;->a:J

    iput-wide v0, v9, LE2/v;->d:J

    goto :goto_a

    :cond_b
    invoke-static {v14, v4}, Lo0/q;->i(Lo0/s;Z)J

    move-result-wide v0

    if-nez v8, :cond_c

    invoke-static {v0, v1}, Lb0/c;->c(J)F

    move-result v0

    goto :goto_9

    :cond_c
    sget-object v2, Lr/T;->d:Lr/T;

    if-ne v8, v2, :cond_d

    invoke-static {v0, v1}, Lb0/c;->e(J)F

    move-result v0

    goto :goto_9

    :cond_d
    invoke-static {v0, v1}, Lb0/c;->d(J)F

    move-result v0

    :goto_9
    const/4 v1, 0x0

    cmpg-float v0, v0, v1

    if-nez v0, :cond_e

    :goto_a
    move-object/from16 v1, p0

    move-object v0, v10

    move-object v2, v15

    move-object v10, v9

    goto/16 :goto_3

    :cond_e
    :goto_b
    if-nez v14, :cond_f

    goto/16 :goto_1

    :cond_f
    invoke-virtual {v14}, Lo0/s;->b()Z

    move-result v0

    if-eqz v0, :cond_10

    goto/16 :goto_1

    :cond_10
    invoke-static {v14}, Lo0/q;->c(Lo0/s;)Z

    move-result v0

    if-eqz v0, :cond_12

    move-object v6, v14

    :goto_c
    if-eqz v6, :cond_11

    goto :goto_d

    :cond_11
    const/4 v4, 0x0

    :goto_d
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_12
    invoke-interface {v10, v14}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v0, v14, Lo0/s;->a:J

    move-object/from16 v7, p0

    move-object v2, v15

    move-wide/from16 v16, v0

    move-object v1, v8

    move-wide/from16 v8, v16

    move-object v0, v10

    goto/16 :goto_2
.end method

.method public static final f(Lo0/i;J)Z
    .locals 6

    iget-object p0, p0, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1

    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lo0/s;

    iget-wide v4, v4, Lo0/s;->a:J

    invoke-static {v4, v5, p1, p2}, Lo0/r;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_1
    check-cast v3, Lo0/s;

    const/4 p0, 0x1

    if-eqz v3, :cond_2

    iget-boolean p1, v3, Lo0/s;->d:Z

    if-ne p1, p0, :cond_2

    move v1, p0

    :cond_2
    xor-int/2addr p0, v1

    return p0
.end method

.method public static final g(Lv0/N0;I)F
    .locals 1

    const/4 v0, 0x2

    invoke-static {p1, v0}, Lo0/q;->e(II)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-interface {p0}, Lv0/N0;->d()F

    move-result p0

    sget p1, Lr/F;->a:F

    mul-float/2addr p0, p1

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lv0/N0;->d()F

    move-result p0

    :goto_0
    return p0
.end method
