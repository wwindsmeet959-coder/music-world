.class public final Lu/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Ljava/util/List;

.field public final c:Z

.field public final d:LV/c;

.field public final e:LV/h;

.field public final f:LP0/k;

.field public final g:Z

.field public final h:I

.field public final i:J

.field public final j:Ljava/lang/Object;

.field public final k:Ljava/lang/Object;

.field public final l:Landroidx/compose/foundation/lazy/layout/a;

.field public m:I

.field public final n:I

.field public final o:I

.field public final p:I

.field public q:I

.field public final r:[I


# direct methods
.method public constructor <init>(ILjava/util/List;ZLV/c;LV/h;LP0/k;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/a;J)V
    .locals 10

    move-object v0, p0

    move-object v1, p2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move v2, p1

    iput v2, v0, Lu/p;->a:I

    iput-object v1, v0, Lu/p;->b:Ljava/util/List;

    move v2, p3

    iput-boolean v2, v0, Lu/p;->c:Z

    move-object v2, p4

    iput-object v2, v0, Lu/p;->d:LV/c;

    move-object v2, p5

    iput-object v2, v0, Lu/p;->e:LV/h;

    move-object/from16 v2, p6

    iput-object v2, v0, Lu/p;->f:LP0/k;

    move/from16 v2, p7

    iput-boolean v2, v0, Lu/p;->g:Z

    move/from16 v2, p10

    iput v2, v0, Lu/p;->h:I

    move-wide/from16 v2, p11

    iput-wide v2, v0, Lu/p;->i:J

    move-object/from16 v2, p13

    iput-object v2, v0, Lu/p;->j:Ljava/lang/Object;

    move-object/from16 v2, p14

    iput-object v2, v0, Lu/p;->k:Ljava/lang/Object;

    move-object/from16 v2, p15

    iput-object v2, v0, Lu/p;->l:Landroidx/compose/foundation/lazy/layout/a;

    const/high16 v2, -0x80000000

    iput v2, v0, Lu/p;->q:I

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    move v5, v4

    move v6, v5

    :goto_0
    if-ge v4, v2, :cond_2

    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ls0/Q;

    iget-boolean v8, v0, Lu/p;->c:Z

    if-eqz v8, :cond_0

    iget v9, v7, Ls0/Q;->e:I

    goto :goto_1

    :cond_0
    iget v9, v7, Ls0/Q;->d:I

    :goto_1
    add-int/2addr v5, v9

    if-nez v8, :cond_1

    iget v7, v7, Ls0/Q;->e:I

    goto :goto_2

    :cond_1
    iget v7, v7, Ls0/Q;->d:I

    :goto_2
    invoke-static {v6, v7}, Ljava/lang/Math;->max(II)I

    move-result v6

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    iput v5, v0, Lu/p;->n:I

    iget v1, v0, Lu/p;->h:I

    add-int/2addr v5, v1

    if-gez v5, :cond_3

    goto :goto_3

    :cond_3
    move v3, v5

    :goto_3
    iput v3, v0, Lu/p;->o:I

    iput v6, v0, Lu/p;->p:I

    iget-object v1, v0, Lu/p;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    mul-int/lit8 v1, v1, 0x2

    new-array v1, v1, [I

    iput-object v1, v0, Lu/p;->r:[I

    return-void
.end method


# virtual methods
.method public final a(I)J
    .locals 2

    mul-int/lit8 p1, p1, 0x2

    iget-object v0, p0, Lu/p;->r:[I

    aget v1, v0, p1

    add-int/lit8 p1, p1, 0x1

    aget p1, v0, p1

    invoke-static {v1, p1}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v0

    return-wide v0
.end method

.method public final b(Ls0/P;)V
    .locals 14

    iget v0, p0, Lu/p;->q:I

    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_a

    iget-object v0, p0, Lu/p;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_9

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls0/Q;

    iget-boolean v4, p0, Lu/p;->c:Z

    if-eqz v4, :cond_0

    iget v5, v3, Ls0/Q;->e:I

    goto :goto_1

    :cond_0
    iget v5, v3, Ls0/Q;->d:I

    :goto_1
    invoke-virtual {p0, v2}, Lu/p;->a(I)J

    move-result-wide v5

    iget-object v7, p0, Lu/p;->j:Ljava/lang/Object;

    iget-object v8, p0, Lu/p;->l:Landroidx/compose/foundation/lazy/layout/a;

    iget-object v8, v8, Landroidx/compose/foundation/lazy/layout/a;->a:Ll/A;

    invoke-virtual {v8, v7}, Ll/A;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lm0/a;->k(Ljava/lang/Object;)V

    iget-boolean v7, p0, Lu/p;->g:Z

    const-wide v8, 0xffffffffL

    const/16 v10, 0x20

    if-eqz v7, :cond_5

    if-eqz v4, :cond_1

    shr-long v11, v5, v10

    long-to-int v7, v11

    goto :goto_3

    :cond_1
    shr-long v11, v5, v10

    long-to-int v7, v11

    iget v11, p0, Lu/p;->q:I

    sub-int/2addr v11, v7

    if-eqz v4, :cond_2

    iget v7, v3, Ls0/Q;->e:I

    goto :goto_2

    :cond_2
    iget v7, v3, Ls0/Q;->d:I

    :goto_2
    sub-int v7, v11, v7

    :goto_3
    if-eqz v4, :cond_4

    and-long/2addr v5, v8

    long-to-int v5, v5

    iget v6, p0, Lu/p;->q:I

    sub-int/2addr v6, v5

    if-eqz v4, :cond_3

    iget v5, v3, Ls0/Q;->e:I

    goto :goto_4

    :cond_3
    iget v5, v3, Ls0/Q;->d:I

    :goto_4
    sub-int/2addr v6, v5

    goto :goto_5

    :cond_4
    and-long/2addr v5, v8

    long-to-int v6, v5

    :goto_5
    invoke-static {v7, v6}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v5

    :cond_5
    iget-wide v11, p0, Lu/p;->i:J

    invoke-static {v5, v6, v11, v12}, LP0/h;->c(JJ)J

    move-result-wide v5

    sget-object v7, Ls0/S;->f:Ls0/S;

    const/4 v11, 0x0

    if-eqz v4, :cond_6

    sget v4, Ls0/T;->b:I

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v3}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v8, v3, Ls0/Q;->h:J

    invoke-static {v5, v6, v8, v9}, LP0/h;->c(JJ)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5, v11, v7}, Ls0/Q;->q0(JFLD2/c;)V

    goto :goto_7

    :cond_6
    sget v4, Ls0/T;->b:I

    invoke-virtual {p1}, Ls0/P;->b()LP0/k;

    move-result-object v4

    sget-object v12, LP0/k;->d:LP0/k;

    if-eq v4, v12, :cond_8

    invoke-virtual {p1}, Ls0/P;->c()I

    move-result v4

    if-nez v4, :cond_7

    goto :goto_6

    :cond_7
    invoke-virtual {p1}, Ls0/P;->c()I

    move-result v4

    iget v12, v3, Ls0/Q;->d:I

    sub-int/2addr v4, v12

    shr-long v12, v5, v10

    long-to-int v10, v12

    sub-int/2addr v4, v10

    and-long/2addr v5, v8

    long-to-int v5, v5

    invoke-static {v4, v5}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v4

    invoke-static {p1, v3}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v8, v3, Ls0/Q;->h:J

    invoke-static {v4, v5, v8, v9}, LP0/h;->c(JJ)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5, v11, v7}, Ls0/Q;->q0(JFLD2/c;)V

    goto :goto_7

    :cond_8
    :goto_6
    invoke-static {p1, v3}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v8, v3, Ls0/Q;->h:J

    invoke-static {v5, v6, v8, v9}, LP0/h;->c(JJ)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5, v11, v7}, Ls0/Q;->q0(JFLD2/c;)V

    :goto_7
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_9
    return-void

    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "position() should be called first"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c(III)V
    .locals 10

    iput p1, p0, Lu/p;->m:I

    iget-boolean v0, p0, Lu/p;->c:Z

    if-eqz v0, :cond_0

    move v1, p3

    goto :goto_0

    :cond_0
    move v1, p2

    :goto_0
    iput v1, p0, Lu/p;->q:I

    iget-object v1, p0, Lu/p;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_4

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ls0/Q;

    mul-int/lit8 v5, v3, 0x2

    iget-object v6, p0, Lu/p;->r:[I

    if-eqz v0, :cond_2

    iget-object v7, p0, Lu/p;->d:LV/c;

    if-eqz v7, :cond_1

    iget v8, v4, Ls0/Q;->d:I

    iget-object v9, p0, Lu/p;->f:LP0/k;

    invoke-interface {v7, v8, p2, v9}, LV/c;->a(IILP0/k;)I

    move-result v7

    aput v7, v6, v5

    add-int/lit8 v5, v5, 0x1

    aput p1, v6, v5

    iget v4, v4, Ls0/Q;->e:I

    :goto_2
    add-int/2addr p1, v4

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "null horizontalAlignment when isVertical == true"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    aput p1, v6, v5

    add-int/lit8 v5, v5, 0x1

    iget-object v7, p0, Lu/p;->e:LV/h;

    if-eqz v7, :cond_3

    iget v8, v4, Ls0/Q;->e:I

    invoke-virtual {v7, v8, p3}, LV/h;->a(II)I

    move-result v7

    aput v7, v6, v5

    iget v4, v4, Ls0/Q;->d:I

    goto :goto_2

    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "null verticalAlignment when isVertical == false"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    return-void
.end method
