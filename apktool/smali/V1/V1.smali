.class public final LV1/V1;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:I

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Lu/w;

.field public final synthetic i:Z

.field public final synthetic j:LJ/h0;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(ILjava/util/List;Lu/w;ZLJ/h0;ZLu2/d;)V
    .locals 0

    iput p1, p0, LV1/V1;->f:I

    iput-object p2, p0, LV1/V1;->g:Ljava/util/List;

    iput-object p3, p0, LV1/V1;->h:Lu/w;

    iput-boolean p4, p0, LV1/V1;->i:Z

    iput-object p5, p0, LV1/V1;->j:LJ/h0;

    iput-boolean p6, p0, LV1/V1;->k:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 9

    new-instance v8, LV1/V1;

    iget-object v5, p0, LV1/V1;->j:LJ/h0;

    iget-boolean v6, p0, LV1/V1;->k:Z

    iget v1, p0, LV1/V1;->f:I

    iget-object v2, p0, LV1/V1;->g:Ljava/util/List;

    iget-object v3, p0, LV1/V1;->h:Lu/w;

    iget-boolean v4, p0, LV1/V1;->i:Z

    move-object v0, v8

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, LV1/V1;-><init>(ILjava/util/List;Lu/w;ZLJ/h0;ZLu2/d;)V

    iput-object p1, v8, LV1/V1;->e:Ljava/lang/Object;

    return-object v8
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LV1/V1;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LV1/V1;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LV1/V1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LV1/V1;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_0

    if-ne v1, v3, :cond_1

    :cond_0
    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_6

    :catchall_0
    move-exception p1

    goto/16 :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LV1/V1;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget p1, p0, LV1/V1;->f:I

    if-ltz p1, :cond_b

    iget-object p1, p0, LV1/V1;->g:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_3

    goto/16 :goto_6

    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iget-object p1, p0, LV1/V1;->j:LJ/h0;

    invoke-virtual {p1}, LJ/h0;->f()J

    move-result-wide v7

    sub-long/2addr v5, v7

    const-wide/16 v7, 0xaf0

    cmp-long p1, v5, v7

    if-gez p1, :cond_4

    return-object v2

    :cond_4
    iget-object p1, p0, LV1/V1;->h:Lu/w;

    invoke-virtual {p1}, Lu/w;->g()Lu/o;

    move-result-object v1

    iget-object v1, v1, Lu/o;->q:Ls0/I;

    invoke-interface {v1}, Ls0/I;->k()I

    move-result v5

    invoke-interface {v1}, Ls0/I;->d()I

    move-result v1

    invoke-static {v5, v1}, Lp3/d;->f(II)J

    move-result-wide v5

    const-wide v7, 0xffffffffL

    and-long/2addr v5, v7

    long-to-int v1, v5

    int-to-float v1, v1

    iget-boolean v5, p0, LV1/V1;->i:Z

    if-eqz v5, :cond_5

    const v5, 0x3e851eb8    # 0.26f

    goto :goto_0

    :cond_5
    const v5, 0x3eae147b    # 0.34f

    :goto_0
    mul-float/2addr v1, v5

    float-to-int v1, v1

    neg-int v9, v1

    sget-object v1, Lp/j0;->d:Lp/j0;

    iget-boolean v5, p0, LV1/V1;->k:Z

    iget v6, p0, LV1/V1;->f:I

    if-eqz v5, :cond_7

    :try_start_1
    iput v4, p0, LV1/V1;->d:I

    new-instance v3, Lu/t;

    const/4 v4, 0x0

    invoke-direct {v3, p1, v6, v9, v4}, Lu/t;-><init>(Lu/w;IILu2/d;)V

    invoke-virtual {p1, v1, v3, p0}, Lu/w;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_1

    :cond_6
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_b

    return-object v0

    :cond_7
    iput v3, p0, LV1/V1;->d:I

    iget-object v3, p1, Lu/w;->f:LJ/j0;

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu/o;

    iget-object v7, v3, Lu/o;->h:LP0/b;

    sget v3, Lv/l;->a:F

    new-instance v3, Lv/k;

    iget-object p1, p1, Lu/w;->e:Lu/e;

    const/4 v10, 0x0

    move-object v5, v3

    move-object v8, p1

    invoke-direct/range {v5 .. v10}, Lv/k;-><init>(ILP0/b;Lu/e;ILu2/d;)V

    iget-object p1, p1, Lu/e;->a:Lu/w;

    invoke-virtual {p1, v1, v3, p0}, Lu/w;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_8

    goto :goto_2

    :cond_8
    move-object p1, v2

    :goto_2
    if-ne p1, v0, :cond_9

    goto :goto_3

    :cond_9
    move-object p1, v2

    :goto_3
    if-ne p1, v0, :cond_a

    goto :goto_4

    :cond_a
    move-object p1, v2

    :goto_4
    if-ne p1, v0, :cond_b

    return-object v0

    :goto_5
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_b
    :goto_6
    return-object v2
.end method
