.class public final Lh1/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo/q0;


# instance fields
.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/graphics/Typeface;Ln1/b;)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lh1/m;->g:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lh1/m;->d:Ljava/lang/Object;

    .line 5
    new-instance p1, Lm1/p;

    const/16 v0, 0x400

    invoke-direct {p1, v0}, Lm1/p;-><init>(I)V

    iput-object p1, p0, Lh1/m;->f:Ljava/lang/Object;

    const/4 p1, 0x6

    .line 6
    invoke-virtual {p2, p1}, Ln1/c;->a(I)I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 7
    iget v2, p2, Ln1/c;->d:I

    add-int/2addr v0, v2

    .line 8
    iget-object v2, p2, Ln1/c;->g:Ljava/lang/Object;

    check-cast v2, Ljava/nio/ByteBuffer;

    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    add-int/2addr v2, v0

    .line 9
    iget-object v0, p2, Ln1/c;->g:Ljava/lang/Object;

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    mul-int/lit8 v0, v0, 0x2

    .line 10
    new-array v0, v0, [C

    iput-object v0, p0, Lh1/m;->e:Ljava/lang/Object;

    .line 11
    invoke-virtual {p2, p1}, Ln1/c;->a(I)I

    move-result p1

    if-eqz p1, :cond_1

    .line 12
    iget v0, p2, Ln1/c;->d:I

    add-int/2addr p1, v0

    .line 13
    iget-object v0, p2, Ln1/c;->g:Ljava/lang/Object;

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    add-int/2addr v0, p1

    .line 14
    iget-object p1, p2, Ln1/c;->g:Ljava/lang/Object;

    check-cast p1, Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result p1

    goto :goto_1

    :cond_1
    move p1, v1

    :goto_1
    move p2, v1

    :goto_2
    if-ge p2, p1, :cond_5

    .line 15
    new-instance v0, Lm1/q;

    invoke-direct {v0, p0, p2}, Lm1/q;-><init>(Lh1/m;I)V

    .line 16
    invoke-virtual {v0}, Lm1/q;->c()Ln1/a;

    move-result-object v2

    const/4 v3, 0x4

    .line 17
    invoke-virtual {v2, v3}, Ln1/c;->a(I)I

    move-result v3

    if-eqz v3, :cond_2

    iget-object v4, v2, Ln1/c;->g:Ljava/lang/Object;

    check-cast v4, Ljava/nio/ByteBuffer;

    iget v2, v2, Ln1/c;->d:I

    add-int/2addr v3, v2

    invoke-virtual {v4, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v2

    goto :goto_3

    :cond_2
    move v2, v1

    :goto_3
    mul-int/lit8 v3, p2, 0x2

    .line 18
    iget-object v4, p0, Lh1/m;->e:Ljava/lang/Object;

    check-cast v4, [C

    invoke-static {v2, v4, v3}, Ljava/lang/Character;->toChars(I[CI)I

    .line 19
    invoke-virtual {v0}, Lm1/q;->b()I

    move-result v2

    const/4 v3, 0x1

    if-lez v2, :cond_3

    move v2, v3

    goto :goto_4

    :cond_3
    move v2, v1

    :goto_4
    if-eqz v2, :cond_4

    .line 20
    invoke-virtual {v0}, Lm1/q;->b()I

    move-result v2

    sub-int/2addr v2, v3

    iget-object v3, p0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v3, Lm1/p;

    invoke-virtual {v3, v0, v1, v2}, Lm1/p;->a(Lm1/q;II)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_2

    .line 21
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "invalid metadata codepoint length"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh1/m;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lo/A;)V
    .locals 2

    .line 22
    new-instance v0, Lk3/d;

    const/4 v1, 0x4

    invoke-direct {v0, v1, p1}, Lk3/d;-><init>(ILjava/lang/Object;)V

    invoke-direct {p0, v0}, Lh1/m;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public b(Lw2/c;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, Lh1/i;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lh1/i;

    iget v1, v0, Lh1/i;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/i;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/i;

    invoke-direct {v0, p0, p1}, Lh1/i;-><init>(Lh1/m;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lh1/i;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/i;->g:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lh1/i;->d:Lh1/m;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v0, v0, Lh1/i;->d:Lh1/m;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/m;->f:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    iget-object v2, p0, Lh1/m;->g:Ljava/lang/Object;

    check-cast v2, Lh1/P;

    if-eqz p1, :cond_6

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, Lh1/P;->f()Lh1/Z;

    move-result-object p1

    new-instance v4, Lh1/l;

    const/4 v5, 0x0

    invoke-direct {v4, v2, p0, v5}, Lh1/l;-><init>(Lh1/P;Lh1/m;Lu2/d;)V

    iput-object p0, v0, Lh1/i;->d:Lh1/m;

    iput v3, v0, Lh1/i;->g:I

    invoke-virtual {p1, v4, v0}, Lh1/Z;->b(LD2/c;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    move-object v0, p0

    :goto_1
    check-cast p1, Lh1/c;

    goto :goto_4

    :cond_6
    :goto_2
    iput-object p0, v0, Lh1/i;->d:Lh1/m;

    iput v4, v0, Lh1/i;->g:I

    const/4 p1, 0x0

    invoke-static {v2, p1, v0}, Lh1/P;->e(Lh1/P;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    return-object v1

    :cond_7
    move-object v0, p0

    :goto_3
    check-cast p1, Lh1/c;

    :goto_4
    iget-object v0, v0, Lh1/m;->g:Ljava/lang/Object;

    check-cast v0, Lh1/P;

    iget-object v0, v0, Lh1/P;->g:LG1/q;

    invoke-virtual {v0, p1}, LG1/q;->b(Lh1/a0;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public c(Ljava/util/ArrayDeque;Ljava/lang/Object;)V
    .locals 0

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1, p2}, Ljava/util/ArrayDeque;->remove(Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_0

    monitor-exit p0

    invoke-virtual {p0}, Lh1/m;->j()V

    return-void

    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/AssertionError;

    const-string p2, "Call wasn\'t in-flight!"

    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public d(Ll3/e;)V
    .locals 1

    const-string v0, "call"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p1, Ll3/e;->e:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    iget-object v0, p0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayDeque;

    invoke-virtual {p0, v0, p1}, Lh1/m;->c(Ljava/util/ArrayDeque;Ljava/lang/Object;)V

    return-void
.end method

.method public e(JLo/r;Lo/r;Lo/r;)Lo/r;
    .locals 15

    move-object v0, p0

    iget-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v1, Lo/r;

    if-nez v1, :cond_0

    invoke-virtual/range {p5 .. p5}, Lo/r;->c()Lo/r;

    move-result-object v1

    iput-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    :cond_0
    iget-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v1, Lo/r;

    const/4 v2, 0x0

    const-string v3, "velocityVector"

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lo/r;->b()I

    move-result v1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_2

    iget-object v5, v0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v5, Lo/r;

    if-eqz v5, :cond_1

    iget-object v6, v0, Lh1/m;->d:Ljava/lang/Object;

    check-cast v6, Lo/s;

    invoke-interface {v6, v4}, Lo/s;->get(I)Lo/A;

    move-result-object v7

    move-object/from16 v6, p3

    invoke-virtual {v6, v4}, Lo/r;->a(I)F

    move-result v10

    move-object/from16 v13, p4

    invoke-virtual {v13, v4}, Lo/r;->a(I)F

    move-result v11

    move-object/from16 v14, p5

    invoke-virtual {v14, v4}, Lo/r;->a(I)F

    move-result v12

    move-wide/from16 v8, p1

    invoke-interface/range {v7 .. v12}, Lo/A;->c(JFFF)F

    move-result v7

    invoke-virtual {v5, v7, v4}, Lo/r;->e(FI)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2

    :cond_2
    iget-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v1, Lo/r;

    if-eqz v1, :cond_3

    return-object v1

    :cond_3
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2

    :cond_4
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2
.end method

.method public f(JLo/r;Lo/r;Lo/r;)Lo/r;
    .locals 15

    move-object v0, p0

    iget-object v1, v0, Lh1/m;->e:Ljava/lang/Object;

    check-cast v1, Lo/r;

    if-nez v1, :cond_0

    invoke-virtual/range {p3 .. p3}, Lo/r;->c()Lo/r;

    move-result-object v1

    iput-object v1, v0, Lh1/m;->e:Ljava/lang/Object;

    :cond_0
    iget-object v1, v0, Lh1/m;->e:Ljava/lang/Object;

    check-cast v1, Lo/r;

    const/4 v2, 0x0

    const-string v3, "valueVector"

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lo/r;->b()I

    move-result v1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_2

    iget-object v5, v0, Lh1/m;->e:Ljava/lang/Object;

    check-cast v5, Lo/r;

    if-eqz v5, :cond_1

    iget-object v6, v0, Lh1/m;->d:Ljava/lang/Object;

    check-cast v6, Lo/s;

    invoke-interface {v6, v4}, Lo/s;->get(I)Lo/A;

    move-result-object v7

    move-object/from16 v6, p3

    invoke-virtual {v6, v4}, Lo/r;->a(I)F

    move-result v10

    move-object/from16 v13, p4

    invoke-virtual {v13, v4}, Lo/r;->a(I)F

    move-result v11

    move-object/from16 v14, p5

    invoke-virtual {v14, v4}, Lo/r;->a(I)F

    move-result v12

    move-wide/from16 v8, p1

    invoke-interface/range {v7 .. v12}, Lo/A;->b(JFFF)F

    move-result v7

    invoke-virtual {v5, v7, v4}, Lo/r;->e(FI)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2

    :cond_2
    iget-object v1, v0, Lh1/m;->e:Ljava/lang/Object;

    check-cast v1, Lo/r;

    if-eqz v1, :cond_3

    return-object v1

    :cond_3
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2

    :cond_4
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2
.end method

.method public g(Lo/r;Lo/r;Lo/r;)J
    .locals 7

    invoke-virtual {p1}, Lo/r;->b()I

    move-result v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, LE1/b;->h0(II)LK2/d;

    move-result-object v0

    invoke-virtual {v0}, LK2/b;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-wide/16 v1, 0x0

    :goto_0
    move-object v3, v0

    check-cast v3, LK2/c;

    iget-boolean v3, v3, LK2/c;->f:Z

    if-eqz v3, :cond_0

    move-object v3, v0

    check-cast v3, LK2/c;

    invoke-virtual {v3}, LK2/c;->a()I

    move-result v3

    iget-object v4, p0, Lh1/m;->d:Ljava/lang/Object;

    check-cast v4, Lo/s;

    invoke-interface {v4, v3}, Lo/s;->get(I)Lo/A;

    move-result-object v4

    invoke-virtual {p1, v3}, Lo/r;->a(I)F

    move-result v5

    invoke-virtual {p2, v3}, Lo/r;->a(I)F

    move-result v6

    invoke-virtual {p3, v3}, Lo/r;->a(I)F

    move-result v3

    invoke-interface {v4, v5, v6, v3}, Lo/A;->d(FFF)J

    move-result-wide v3

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    goto :goto_0

    :cond_0
    return-wide v1
.end method

.method public h(Lo/r;Lo/r;Lo/r;)Lo/r;
    .locals 9

    iget-object v0, p0, Lh1/m;->g:Ljava/lang/Object;

    check-cast v0, Lo/r;

    if-nez v0, :cond_0

    invoke-virtual {p3}, Lo/r;->c()Lo/r;

    move-result-object v0

    iput-object v0, p0, Lh1/m;->g:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, Lh1/m;->g:Ljava/lang/Object;

    check-cast v0, Lo/r;

    const/4 v1, 0x0

    const-string v2, "endVelocityVector"

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lo/r;->b()I

    move-result v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_2

    iget-object v4, p0, Lh1/m;->g:Ljava/lang/Object;

    check-cast v4, Lo/r;

    if-eqz v4, :cond_1

    iget-object v5, p0, Lh1/m;->d:Ljava/lang/Object;

    check-cast v5, Lo/s;

    invoke-interface {v5, v3}, Lo/s;->get(I)Lo/A;

    move-result-object v5

    invoke-virtual {p1, v3}, Lo/r;->a(I)F

    move-result v6

    invoke-virtual {p2, v3}, Lo/r;->a(I)F

    move-result v7

    invoke-virtual {p3, v3}, Lo/r;->a(I)F

    move-result v8

    invoke-interface {v5, v6, v7, v8}, Lo/A;->e(FFF)F

    move-result v5

    invoke-virtual {v4, v5, v3}, Lo/r;->e(FI)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v2}, LE2/l;->i(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-object p1, p0, Lh1/m;->g:Ljava/lang/Object;

    check-cast p1, Lo/r;

    if-eqz p1, :cond_3

    return-object p1

    :cond_3
    invoke-static {v2}, LE2/l;->i(Ljava/lang/String;)V

    throw v1

    :cond_4
    invoke-static {v2}, LE2/l;->i(Ljava/lang/String;)V

    throw v1
.end method

.method public i(JLo/r;Lo/r;)Lo/r;
    .locals 15

    move-object v0, p0

    iget-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v1, Lo/r;

    if-nez v1, :cond_0

    invoke-virtual/range {p3 .. p3}, Lo/r;->c()Lo/r;

    move-result-object v1

    iput-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    :cond_0
    iget-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v1, Lo/r;

    const/4 v2, 0x0

    const-string v3, "velocityVector"

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Lo/r;->b()I

    move-result v1

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_3

    iget-object v5, v0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v5, Lo/r;

    if-eqz v5, :cond_2

    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v6, p4

    invoke-virtual {v6, v4}, Lo/r;->a(I)F

    move-result v7

    iget-object v8, v0, Lh1/m;->d:Ljava/lang/Object;

    check-cast v8, Lk3/d;

    const-wide/32 v9, 0xf4240

    div-long v9, p1, v9

    iget-object v8, v8, Lk3/d;->e:Ljava/lang/Object;

    check-cast v8, Ln/z;

    invoke-virtual {v8, v7}, Ln/z;->a(F)Ln/y;

    move-result-object v7

    iget-wide v11, v7, Ln/y;->c:J

    const-wide/16 v13, 0x0

    cmp-long v8, v11, v13

    if-lez v8, :cond_1

    long-to-float v8, v9

    long-to-float v9, v11

    div-float/2addr v8, v9

    goto :goto_1

    :cond_1
    const/high16 v8, 0x3f800000    # 1.0f

    :goto_1
    invoke-static {v8}, Ln/b;->a(F)Ln/a;

    move-result-object v8

    iget v9, v7, Ln/y;->a:F

    invoke-static {v9}, Ljava/lang/Math;->signum(F)F

    move-result v9

    iget v8, v8, Ln/a;->b:F

    mul-float/2addr v9, v8

    iget v7, v7, Ln/y;->b:F

    mul-float/2addr v9, v7

    long-to-float v7, v11

    div-float/2addr v9, v7

    const/high16 v7, 0x447a0000    # 1000.0f

    mul-float/2addr v9, v7

    invoke-virtual {v5, v9, v4}, Lo/r;->e(FI)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2

    :cond_3
    iget-object v1, v0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v1, Lo/r;

    if-eqz v1, :cond_4

    return-object v1

    :cond_4
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2

    :cond_5
    invoke-static {v3}, LE2/l;->i(Ljava/lang/String;)V

    throw v2
.end method

.method public j()V
    .locals 14

    sget-object v0, Li3/b;->a:[B

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    monitor-enter p0

    :try_start_0
    iget-object v1, p0, Lh1/m;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const-string v2, "readyAsyncCalls.iterator()"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll3/e;

    iget-object v3, p0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayDeque;

    invoke-virtual {v3}, Ljava/util/ArrayDeque;->size()I

    move-result v3

    const/16 v4, 0x40

    if-ge v3, v4, :cond_1

    iget-object v3, v2, Ll3/e;->e:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v3

    const/4 v4, 0x5

    if-ge v3, v4, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    iget-object v3, v2, Ll3/e;->e:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v3, p0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayDeque;

    invoke-virtual {v3, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_5

    :cond_1
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v1, p0, Lh1/m;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I

    iget-object v1, p0, Lh1/m;->g:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->size()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-ge v3, v1, :cond_4

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ll3/e;

    monitor-enter p0

    :try_start_3
    iget-object v5, p0, Lh1/m;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/ThreadPoolExecutor;

    if-nez v5, :cond_2

    new-instance v5, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v11, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v12, Ljava/util/concurrent/SynchronousQueue;

    invoke-direct {v12}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v7, Li3/b;->g:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " Dispatcher"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, "name"

    invoke-static {v7, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v13, Li3/a;

    invoke-direct {v13, v6, v2}, Li3/a;-><init>(Ljava/lang/String;Z)V

    const-wide/16 v9, 0x3c

    const/4 v7, 0x0

    const v8, 0x7fffffff

    move-object v6, v5

    invoke-direct/range {v6 .. v13}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    iput-object v5, p0, Lh1/m;->d:Ljava/lang/Object;

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_4

    :cond_2
    :goto_2
    iget-object v5, p0, Lh1/m;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit p0

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v6, v4, Ll3/e;->f:Ll3/h;

    iget-object v7, v6, Ll3/h;->d:Lh3/s;

    iget-object v7, v7, Lh3/s;->d:Lh1/m;

    sget-object v7, Li3/b;->a:[B

    :try_start_4
    invoke-virtual {v5, v4}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V
    :try_end_4
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_3

    :catch_0
    move-exception v5

    :try_start_5
    new-instance v7, Ljava/io/InterruptedIOException;

    const-string v8, "executor rejected"

    invoke-direct {v7, v8}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v5}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    invoke-virtual {v6, v7}, Ll3/h;->i(Ljava/io/IOException;)Ljava/io/IOException;

    iget-object v5, v4, Ll3/e;->d:LS1/f;

    iget-boolean v8, v6, Ll3/h;->p:Z

    if-nez v8, :cond_3

    iget-object v5, v5, LS1/f;->e:LQ2/h;

    invoke-static {v7}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v7

    invoke-virtual {v5, v7}, LQ2/h;->resumeWith(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :cond_3
    iget-object v5, v6, Ll3/h;->d:Lh3/s;

    iget-object v5, v5, Lh3/s;->d:Lh1/m;

    invoke-virtual {v5, v4}, Lh1/m;->d(Ll3/e;)V

    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_1

    :catchall_2
    move-exception v0

    iget-object v1, v6, Ll3/h;->d:Lh3/s;

    iget-object v1, v1, Lh3/s;->d:Lh1/m;

    invoke-virtual {v1, v4}, Lh1/m;->d(Ll3/e;)V

    throw v0

    :goto_4
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    throw v0

    :cond_4
    return-void

    :catchall_3
    move-exception v0

    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :try_start_8
    throw v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :goto_5
    monitor-exit p0

    throw v0
.end method

.method public k(Lw2/c;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, Lh1/U;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lh1/U;

    iget v1, v0, Lh1/U;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lh1/U;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/U;

    invoke-direct {v0, p0, p1}, Lh1/U;-><init>(Lh1/m;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lh1/U;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lh1/U;->h:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v1, v0, Lh1/U;->e:LY2/a;

    iget-object v0, v0, Lh1/U;->d:Lh1/m;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, Lh1/U;->e:LY2/a;

    iget-object v5, v0, Lh1/U;->d:Lh1/m;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p1, v2

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lh1/m;->e:Ljava/lang/Object;

    check-cast p1, LQ2/n;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LQ2/f0;->d:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of p1, p1, LQ2/S;

    if-nez p1, :cond_4

    return-object v3

    :cond_4
    iput-object p0, v0, Lh1/U;->d:Lh1/m;

    iget-object p1, p0, Lh1/m;->d:Ljava/lang/Object;

    check-cast p1, LY2/c;

    iput-object p1, v0, Lh1/U;->e:LY2/a;

    iput v5, v0, Lh1/U;->h:I

    invoke-virtual {p1, v6, v0}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_5

    return-object v1

    :cond_5
    move-object v5, p0

    :goto_1
    :try_start_1
    iget-object v2, v5, Lh1/m;->e:Ljava/lang/Object;

    check-cast v2, LQ2/n;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LQ2/f0;->d:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v7, v2}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v2, v2, LQ2/S;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez v2, :cond_6

    check-cast p1, LY2/c;

    invoke-virtual {p1, v6}, LY2/c;->e(Ljava/lang/Object;)V

    return-object v3

    :cond_6
    :try_start_2
    iput-object v5, v0, Lh1/U;->d:Lh1/m;

    iput-object p1, v0, Lh1/U;->e:LY2/a;

    iput v4, v0, Lh1/U;->h:I

    invoke-virtual {v5, v0}, Lh1/m;->b(Lw2/c;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v0, v1, :cond_7

    return-object v1

    :cond_7
    move-object v1, p1

    move-object v0, v5

    :goto_2
    :try_start_3
    iget-object p1, v0, Lh1/m;->e:Ljava/lang/Object;

    check-cast p1, LQ2/n;

    invoke-virtual {p1, v3}, LQ2/f0;->Q(Ljava/lang/Object;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    check-cast v1, LY2/c;

    invoke-virtual {v1, v6}, LY2/c;->e(Ljava/lang/Object;)V

    return-object v3

    :goto_3
    move-object v1, p1

    move-object p1, v0

    goto :goto_4

    :catchall_1
    move-exception v0

    goto :goto_3

    :goto_4
    check-cast v1, LY2/c;

    invoke-virtual {v1, v6}, LY2/c;->e(Ljava/lang/Object;)V

    throw p1
.end method
