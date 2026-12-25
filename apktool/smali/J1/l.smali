.class public final LJ1/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ1/g;


# static fields
.field public static final f:Lh3/c;

.field public static final g:Lh3/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LP1/m;

.field public final c:Lq2/n;

.field public final d:Lq2/n;

.field public final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 29

    new-instance v14, Lh3/c;

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/4 v1, 0x1

    const/4 v2, 0x1

    const/4 v3, -0x1

    const/4 v4, -0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, -0x1

    const/4 v9, -0x1

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v0, v14

    invoke-direct/range {v0 .. v13}, Lh3/c;-><init>(ZZIIZZZIIZZZLjava/lang/String;)V

    sput-object v14, LJ1/l;->f:Lh3/c;

    new-instance v0, Lh3/c;

    const/16 v25, 0x1

    const/16 v28, 0x0

    const/16 v16, 0x1

    const/16 v17, 0x0

    const/16 v18, -0x1

    const/16 v19, -0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-object v15, v0

    invoke-direct/range {v15 .. v28}, Lh3/c;-><init>(ZZIIZZZIIZZZLjava/lang/String;)V

    sput-object v0, LJ1/l;->g:Lh3/c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LP1/m;Lq2/n;Lq2/n;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ1/l;->a:Ljava/lang/String;

    iput-object p2, p0, LJ1/l;->b:LP1/m;

    iput-object p3, p0, LJ1/l;->c:Lq2/n;

    iput-object p4, p0, LJ1/l;->d:Lq2/n;

    iput-boolean p5, p0, LJ1/l;->e:Z

    return-void
.end method

.method public static d(Ljava/lang/String;Lh3/q;)Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p1, Lh3/q;->a:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p1, :cond_1

    const/4 v1, 0x0

    const-string v2, "text/plain"

    invoke-static {p1, v1, v2}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_1
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    move-result-object v1

    invoke-static {v1, p0}, LS1/e;->b(Landroid/webkit/MimeTypeMap;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_2

    return-object p0

    :cond_2
    if-eqz p1, :cond_3

    const/16 p0, 0x3b

    invoke-static {p1, p0}, LN2/o;->Y0(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    :cond_3
    return-object v0
.end method


# virtual methods
.method public final a(Lu2/d;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    instance-of v2, v0, LJ1/k;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, LJ1/k;

    iget v3, v2, LJ1/k;->i:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LJ1/k;->i:I

    goto :goto_0

    :cond_0
    new-instance v2, LJ1/k;

    check-cast v0, Lw2/c;

    invoke-direct {v2, v1, v0}, LJ1/k;-><init>(LJ1/l;Lw2/c;)V

    :goto_0
    iget-object v0, v2, LJ1/k;->g:Ljava/lang/Object;

    sget-object v3, Lv2/a;->d:Lv2/a;

    iget v4, v2, LJ1/k;->i:I

    const-string v5, "response body == null"

    sget-object v6, LH1/f;->g:LH1/f;

    const/4 v7, 0x0

    sget-object v8, LH1/f;->f:LH1/f;

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-eqz v4, :cond_3

    if-eq v4, v10, :cond_2

    if-ne v4, v9, :cond_1

    iget-object v3, v2, LJ1/k;->f:Ljava/lang/Object;

    check-cast v3, Lh3/w;

    iget-object v4, v2, LJ1/k;->e:LI1/j;

    iget-object v2, v2, LJ1/k;->d:LJ1/l;

    :try_start_0
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_7

    :catch_0
    move-exception v0

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v4, v2, LJ1/k;->f:Ljava/lang/Object;

    check-cast v4, LO1/d;

    iget-object v10, v2, LJ1/k;->e:LI1/j;

    iget-object v11, v2, LJ1/k;->d:LJ1/l;

    :try_start_1
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move-object/from16 v16, v10

    move-object v10, v4

    move-object/from16 v4, v16

    goto/16 :goto_3

    :catch_1
    move-exception v0

    goto/16 :goto_a

    :cond_3
    invoke-static {v0}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v0, v1, LJ1/l;->b:LP1/m;

    iget-object v4, v0, LP1/m;->n:LP1/b;

    iget-boolean v4, v4, LP1/b;->d:Z

    iget-object v11, v1, LJ1/l;->a:Ljava/lang/String;

    if-eqz v4, :cond_5

    iget-object v4, v1, LJ1/l;->d:Lq2/n;

    invoke-virtual {v4}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LI1/k;

    if-eqz v4, :cond_5

    iget-object v0, v0, LP1/m;->i:Ljava/lang/String;

    if-nez v0, :cond_4

    move-object v0, v11

    :cond_4
    sget-object v12, Lu3/k;->g:Lu3/k;

    invoke-static {v0}, Lu1/c;->g(Ljava/lang/String;)Lu3/k;

    move-result-object v0

    const-string v12, "SHA-256"

    invoke-virtual {v0, v12}, Lu3/k;->b(Ljava/lang/String;)Lu3/k;

    move-result-object v0

    invoke-virtual {v0}, Lu3/k;->d()Ljava/lang/String;

    move-result-object v0

    iget-object v4, v4, LI1/k;->b:LI1/h;

    invoke-virtual {v4, v0}, LI1/h;->f(Ljava/lang/String;)LI1/e;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v4, LI1/j;

    invoke-direct {v4, v0}, LI1/j;-><init>(LI1/e;)V

    goto :goto_1

    :cond_5
    move-object v4, v7

    :goto_1
    if-eqz v4, :cond_b

    :try_start_2
    invoke-virtual/range {p0 .. p0}, LJ1/l;->c()Lu3/o;

    move-result-object v0

    iget-object v12, v4, LI1/j;->d:LI1/e;

    iget-boolean v13, v12, LI1/e;->e:Z

    if-nez v13, :cond_a

    iget-object v12, v12, LI1/e;->d:LI1/d;

    iget-object v12, v12, LI1/d;->c:Ljava/util/ArrayList;

    const/4 v13, 0x0

    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lu3/z;

    invoke-virtual {v0, v12}, Lu3/o;->g(Lu3/z;)Lu3/n;

    move-result-object v0

    iget-object v0, v0, Lu3/n;->d:Ljava/lang/Long;

    if-nez v0, :cond_6

    goto :goto_2

    :cond_6
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v12

    const-wide/16 v14, 0x0

    cmp-long v0, v12, v14

    if-nez v0, :cond_7

    new-instance v0, LJ1/m;

    invoke-virtual {v1, v4}, LJ1/l;->g(LI1/j;)LH1/m;

    move-result-object v2

    invoke-static {v11, v7}, LJ1/l;->d(Ljava/lang/String;Lh3/q;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v3, v8}, LJ1/m;-><init>(LH1/n;Ljava/lang/String;LH1/f;)V

    return-object v0

    :catch_2
    move-exception v0

    move-object v10, v4

    goto/16 :goto_a

    :cond_7
    :goto_2
    iget-boolean v0, v1, LJ1/l;->e:Z

    if-eqz v0, :cond_8

    new-instance v0, LO1/c;

    invoke-virtual/range {p0 .. p0}, LJ1/l;->e()Lh3/u;

    move-result-object v12

    invoke-virtual {v1, v4}, LJ1/l;->f(LI1/j;)LO1/b;

    move-result-object v13

    invoke-direct {v0, v12, v13}, LO1/c;-><init>(Lh3/u;LO1/b;)V

    invoke-virtual {v0}, LO1/c;->a()LO1/d;

    move-result-object v0

    iget-object v12, v0, LO1/d;->a:Lh3/u;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    if-nez v12, :cond_c

    iget-object v12, v0, LO1/d;->b:LO1/b;

    if-eqz v12, :cond_c

    :try_start_3
    new-instance v0, LJ1/m;

    invoke-virtual {v1, v4}, LJ1/l;->g(LI1/j;)LH1/m;

    move-result-object v2

    iget-object v3, v12, LO1/b;->b:Ljava/lang/Object;

    invoke-interface {v3}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh3/q;

    invoke-static {v11, v3}, LJ1/l;->d(Ljava/lang/String;Lh3/q;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v3, v8}, LJ1/m;-><init>(LH1/n;Ljava/lang/String;LH1/f;)V

    return-object v0

    :cond_8
    new-instance v0, LJ1/m;

    invoke-virtual {v1, v4}, LJ1/l;->g(LI1/j;)LH1/m;

    move-result-object v2

    invoke-virtual {v1, v4}, LJ1/l;->f(LI1/j;)LO1/b;

    move-result-object v3

    if-eqz v3, :cond_9

    iget-object v3, v3, LO1/b;->b:Ljava/lang/Object;

    invoke-interface {v3}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v7, v3

    check-cast v7, Lh3/q;

    :cond_9
    invoke-static {v11, v7}, LJ1/l;->d(Ljava/lang/String;Lh3/q;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v3, v8}, LJ1/m;-><init>(LH1/n;Ljava/lang/String;LH1/f;)V

    return-object v0

    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "snapshot is closed"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_b
    new-instance v0, LO1/c;

    invoke-virtual/range {p0 .. p0}, LJ1/l;->e()Lh3/u;

    move-result-object v11

    invoke-direct {v0, v11, v7}, LO1/c;-><init>(Lh3/u;LO1/b;)V

    invoke-virtual {v0}, LO1/c;->a()LO1/d;

    move-result-object v0

    :cond_c
    iget-object v11, v0, LO1/d;->a:Lh3/u;

    invoke-static {v11}, LE2/l;->b(Ljava/lang/Object;)V

    iput-object v1, v2, LJ1/k;->d:LJ1/l;

    iput-object v4, v2, LJ1/k;->e:LI1/j;

    iput-object v0, v2, LJ1/k;->f:Ljava/lang/Object;

    iput v10, v2, LJ1/k;->i:I

    invoke-virtual {v1, v11, v2}, LJ1/l;->b(Lh3/u;Lw2/c;)Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v3, :cond_d

    return-object v3

    :cond_d
    move-object v11, v1

    move-object/from16 v16, v10

    move-object v10, v0

    move-object/from16 v0, v16

    :goto_3
    move-object v12, v0

    check-cast v12, Lh3/w;

    sget-object v0, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    iget-object v0, v12, Lh3/w;->j:LH1/n;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    if-eqz v0, :cond_15

    :try_start_4
    iget-object v13, v10, LO1/d;->a:Lh3/u;

    iget-object v10, v10, LO1/d;->b:LO1/b;

    invoke-virtual {v11, v4, v13, v12, v10}, LJ1/l;->h(LI1/j;Lh3/u;Lh3/w;LO1/b;)LI1/j;

    move-result-object v4
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    iget-object v10, v11, LJ1/l;->a:Ljava/lang/String;

    if-eqz v4, :cond_f

    :try_start_5
    new-instance v0, LJ1/m;

    invoke-virtual {v11, v4}, LJ1/l;->g(LI1/j;)LH1/m;

    move-result-object v2

    invoke-virtual {v11, v4}, LJ1/l;->f(LI1/j;)LO1/b;

    move-result-object v3

    if-eqz v3, :cond_e

    iget-object v3, v3, LO1/b;->b:Ljava/lang/Object;

    invoke-interface {v3}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v7, v3

    check-cast v7, Lh3/q;

    goto :goto_5

    :goto_4
    move-object v3, v12

    goto/16 :goto_9

    :cond_e
    :goto_5
    invoke-static {v10, v7}, LJ1/l;->d(Ljava/lang/String;Lh3/q;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v3, v6}, LJ1/m;-><init>(LH1/n;Ljava/lang/String;LH1/f;)V

    return-object v0

    :catch_3
    move-exception v0

    goto :goto_4

    :cond_f
    invoke-virtual {v0}, LH1/n;->i()Lu3/j;

    move-result-object v13

    const-wide/16 v14, 0x1

    invoke-interface {v13, v14, v15}, Lu3/j;->l(J)Z

    move-result v13

    if-eqz v13, :cond_11

    new-instance v2, LJ1/m;

    invoke-virtual {v0}, LH1/n;->i()Lu3/j;

    move-result-object v3

    iget-object v5, v11, LJ1/l;->b:LP1/m;

    iget-object v5, v5, LP1/m;->a:Landroid/content/Context;

    new-instance v5, LH1/p;

    invoke-direct {v5, v3, v7}, LH1/p;-><init>(Lu3/j;Lp3/l;)V

    invoke-virtual {v0}, LH1/n;->c()Lh3/q;

    move-result-object v0

    invoke-static {v10, v0}, LJ1/l;->d(Ljava/lang/String;Lh3/q;)Ljava/lang/String;

    move-result-object v0

    iget-object v3, v12, Lh3/w;->k:Lh3/w;

    if-eqz v3, :cond_10

    goto :goto_6

    :cond_10
    move-object v6, v8

    :goto_6
    invoke-direct {v2, v5, v0, v6}, LJ1/m;-><init>(LH1/n;Ljava/lang/String;LH1/f;)V

    return-object v2

    :cond_11
    invoke-static {v12}, LS1/e;->a(Ljava/io/Closeable;)V

    invoke-virtual {v11}, LJ1/l;->e()Lh3/u;

    move-result-object v0

    iput-object v11, v2, LJ1/k;->d:LJ1/l;

    iput-object v4, v2, LJ1/k;->e:LI1/j;

    iput-object v12, v2, LJ1/k;->f:Ljava/lang/Object;

    iput v9, v2, LJ1/k;->i:I

    invoke-virtual {v11, v0, v2}, LJ1/l;->b(Lh3/u;Lw2/c;)Ljava/lang/Object;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    if-ne v0, v3, :cond_12

    return-object v3

    :cond_12
    move-object v2, v11

    move-object v3, v12

    :goto_7
    :try_start_6
    move-object v9, v0

    check-cast v9, Lh3/w;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    :try_start_7
    sget-object v0, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    iget-object v0, v9, Lh3/w;->j:LH1/n;

    if-eqz v0, :cond_14

    new-instance v3, LJ1/m;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, LH1/n;->i()Lu3/j;

    move-result-object v5

    iget-object v10, v2, LJ1/l;->b:LP1/m;

    iget-object v10, v10, LP1/m;->a:Landroid/content/Context;

    new-instance v10, LH1/p;

    invoke-direct {v10, v5, v7}, LH1/p;-><init>(Lu3/j;Lp3/l;)V

    iget-object v2, v2, LJ1/l;->a:Ljava/lang/String;

    invoke-virtual {v0}, LH1/n;->c()Lh3/q;

    move-result-object v0

    invoke-static {v2, v0}, LJ1/l;->d(Ljava/lang/String;Lh3/q;)Ljava/lang/String;

    move-result-object v0

    iget-object v2, v9, Lh3/w;->k:Lh3/w;

    if-eqz v2, :cond_13

    goto :goto_8

    :cond_13
    move-object v6, v8

    :goto_8
    invoke-direct {v3, v10, v0, v6}, LJ1/m;-><init>(LH1/n;Ljava/lang/String;LH1/f;)V

    return-object v3

    :catch_4
    move-exception v0

    move-object v3, v9

    goto :goto_9

    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4

    :goto_9
    :try_start_8
    invoke-static {v3}, LS1/e;->a(Ljava/io/Closeable;)V

    throw v0

    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    :goto_a
    if-eqz v10, :cond_16

    invoke-static {v10}, LS1/e;->a(Ljava/io/Closeable;)V

    :cond_16
    throw v0
.end method

.method public final b(Lh3/u;Lw2/c;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, LJ1/j;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LJ1/j;

    iget v1, v0, LJ1/j;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LJ1/j;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, LJ1/j;

    invoke-direct {v0, p0, p2}, LJ1/j;-><init>(LJ1/l;Lw2/c;)V

    :goto_0
    iget-object p2, v0, LJ1/j;->d:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LJ1/j;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object p2, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-static {p2, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    iget-object p2, p0, LJ1/l;->b:LP1/m;

    iget-object p2, p2, LP1/m;->o:LP1/b;

    iget-boolean p2, p2, LP1/b;->d:Z

    if-nez p2, :cond_3

    iget-object p2, p0, LJ1/l;->c:Lq2/n;

    invoke-virtual {p2}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lh3/d;

    check-cast p2, Lh3/s;

    invoke-virtual {p2, p1}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object p1

    invoke-virtual {p1}, Ll3/h;->e()Lh3/w;

    move-result-object p1

    goto/16 :goto_3

    :cond_3
    new-instance p1, Landroid/os/NetworkOnMainThreadException;

    invoke-direct {p1}, Landroid/os/NetworkOnMainThreadException;-><init>()V

    throw p1

    :cond_4
    iget-object p2, p0, LJ1/l;->c:Lq2/n;

    invoke-virtual {p2}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lh3/d;

    check-cast p2, Lh3/s;

    invoke-virtual {p2, p1}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object p1

    iput v3, v0, LJ1/j;->f:I

    new-instance p2, LQ2/h;

    invoke-static {v0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v0

    invoke-direct {p2, v3, v0}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {p2}, LQ2/h;->r()V

    new-instance v0, LS1/f;

    invoke-direct {v0, p1, p2}, LS1/f;-><init>(Ll3/h;LQ2/h;)V

    iget-object v2, p1, Ll3/h;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x0

    invoke-virtual {v2, v4, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v2

    if-eqz v2, :cond_d

    sget-object v2, Lp3/n;->a:Lp3/n;

    sget-object v2, Lp3/n;->a:Lp3/n;

    invoke-virtual {v2}, Lp3/n;->g()Ljava/lang/Object;

    move-result-object v2

    iput-object v2, p1, Ll3/h;->i:Ljava/lang/Object;

    iget-object v2, p1, Ll3/h;->d:Lh3/s;

    iget-object v2, v2, Lh3/s;->d:Lh1/m;

    new-instance v3, Ll3/e;

    invoke-direct {v3, p1, v0}, Ll3/e;-><init>(Ll3/h;LS1/f;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v2

    :try_start_0
    iget-object v4, v2, Lh1/m;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayDeque;

    invoke-virtual {v4, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object p1, p1, Ll3/h;->e:Lh3/u;

    iget-object p1, p1, Lh3/u;->a:Lh3/o;

    iget-object p1, p1, Lh3/o;->d:Ljava/lang/String;

    iget-object v4, v2, Lh1/m;->f:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayDeque;

    invoke-virtual {v4}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ll3/e;

    iget-object v6, v5, Ll3/e;->f:Ll3/h;

    iget-object v6, v6, Ll3/h;->e:Lh3/u;

    iget-object v6, v6, Lh3/u;->a:Lh3/o;

    iget-object v6, v6, Lh3/o;->d:Ljava/lang/String;

    invoke-static {v6, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    goto :goto_1

    :cond_6
    iget-object v4, v2, Lh1/m;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayDeque;

    invoke-virtual {v4}, Ljava/util/ArrayDeque;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ll3/e;

    iget-object v6, v5, Ll3/e;->f:Ll3/h;

    iget-object v6, v6, Ll3/h;->e:Lh3/u;

    iget-object v6, v6, Lh3/u;->a:Lh3/o;

    iget-object v6, v6, Lh3/o;->d:Ljava/lang/String;

    invoke-static {v6, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_7

    goto :goto_1

    :cond_8
    const/4 v5, 0x0

    :goto_1
    if-eqz v5, :cond_9

    iget-object p1, v5, Ll3/e;->e:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p1, v3, Ll3/e;->e:Ljava/util/concurrent/atomic/AtomicInteger;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_9
    monitor-exit v2

    invoke-virtual {v2}, Lh1/m;->j()V

    invoke-virtual {p2, v0}, LQ2/h;->t(LD2/c;)V

    invoke-virtual {p2}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_a

    return-object v1

    :cond_a
    :goto_2
    move-object p1, p2

    check-cast p1, Lh3/w;

    :goto_3
    invoke-virtual {p1}, Lh3/w;->c()Z

    move-result p2

    if-nez p2, :cond_c

    iget p2, p1, Lh3/w;->g:I

    const/16 v0, 0x130

    if-eq p2, v0, :cond_c

    iget-object p2, p1, Lh3/w;->j:LH1/n;

    if-eqz p2, :cond_b

    invoke-static {p2}, LS1/e;->a(Ljava/io/Closeable;)V

    :cond_b
    new-instance p2, LB1/c;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "HTTP "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lh3/w;->g:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lh3/w;->f:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_c
    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1

    :cond_d
    const-string p1, "Already Executed"

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final c()Lu3/o;
    .locals 1

    iget-object v0, p0, LJ1/l;->d:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v0, LI1/k;

    iget-object v0, v0, LI1/k;->a:Lu3/v;

    return-object v0
.end method

.method public final e()Lh3/u;
    .locals 6

    new-instance v0, LD0/p;

    invoke-direct {v0}, LD0/p;-><init>()V

    iget-object v1, p0, LJ1/l;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, LD0/p;->q(Ljava/lang/String;)V

    iget-object v1, p0, LJ1/l;->b:LP1/m;

    iget-object v2, v1, LP1/m;->j:Lh3/m;

    const-string v3, "headers"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2}, Lh3/m;->h()LE2/z;

    move-result-object v2

    iput-object v2, v0, LD0/p;->g:Ljava/lang/Object;

    iget-object v2, v1, LP1/m;->k:LP1/q;

    iget-object v2, v2, LP1/q;->a:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type java.lang.Class<kotlin.Any>"

    invoke-static {v5, v4}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v4, Ljava/lang/Class;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_0

    iget-object v3, v0, LD0/p;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-interface {v3, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v5, v0, LD0/p;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/LinkedHashMap;

    invoke-interface {v5}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_1

    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v5, v0, LD0/p;->d:Ljava/lang/Object;

    :cond_1
    iget-object v5, v0, LD0/p;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/LinkedHashMap;

    invoke-virtual {v4, v3}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v5, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    iget-object v2, v1, LP1/m;->n:LP1/b;

    iget-boolean v3, v2, LP1/b;->d:Z

    iget-object v1, v1, LP1/m;->o:LP1/b;

    iget-boolean v1, v1, LP1/b;->d:Z

    if-nez v1, :cond_3

    if-eqz v3, :cond_3

    sget-object v1, Lh3/c;->o:Lh3/c;

    invoke-virtual {v0, v1}, LD0/p;->i(Lh3/c;)V

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_5

    if-nez v3, :cond_5

    iget-boolean v1, v2, LP1/b;->e:Z

    if-eqz v1, :cond_4

    sget-object v1, Lh3/c;->n:Lh3/c;

    invoke-virtual {v0, v1}, LD0/p;->i(Lh3/c;)V

    goto :goto_1

    :cond_4
    sget-object v1, LJ1/l;->f:Lh3/c;

    invoke-virtual {v0, v1}, LD0/p;->i(Lh3/c;)V

    goto :goto_1

    :cond_5
    if-nez v1, :cond_6

    if-nez v3, :cond_6

    sget-object v1, LJ1/l;->g:Lh3/c;

    invoke-virtual {v0, v1}, LD0/p;->i(Lh3/c;)V

    :cond_6
    :goto_1
    invoke-virtual {v0}, LD0/p;->h()Lh3/u;

    move-result-object v0

    return-object v0
.end method

.method public final f(LI1/j;)LO1/b;
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, LJ1/l;->c()Lu3/o;

    move-result-object v1

    iget-object p1, p1, LI1/j;->d:LI1/e;

    iget-boolean v2, p1, LI1/e;->e:Z

    if-nez v2, :cond_1

    iget-object p1, p1, LI1/e;->d:LI1/d;

    iget-object p1, p1, LI1/d;->c:Ljava/util/ArrayList;

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lu3/z;

    invoke-virtual {v1, p1}, Lu3/o;->k(Lu3/z;)Lu3/J;

    move-result-object p1

    invoke-static {p1}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    new-instance v1, LO1/b;

    invoke-direct {v1, p1}, LO1/b;-><init>(Lu3/D;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {p1}, Lu3/D;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object p1, v0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_1

    :catchall_1
    move-exception v1

    :try_start_3
    invoke-virtual {p1}, Lu3/D;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception p1

    :try_start_4
    invoke-static {v1, p1}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_0
    move-object p1, v1

    move-object v1, v0

    :goto_1
    if-nez p1, :cond_0

    return-object v1

    :cond_0
    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v1, "snapshot is closed"

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    return-object v0
.end method

.method public final g(LI1/j;)LH1/m;
    .locals 4

    iget-object v0, p1, LI1/j;->d:LI1/e;

    iget-boolean v1, v0, LI1/e;->e:Z

    if-nez v1, :cond_1

    iget-object v0, v0, LI1/e;->d:LI1/d;

    iget-object v0, v0, LI1/d;->c:Ljava/util/ArrayList;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu3/z;

    invoke-virtual {p0}, LJ1/l;->c()Lu3/o;

    move-result-object v1

    iget-object v2, p0, LJ1/l;->b:LP1/m;

    iget-object v2, v2, LP1/m;->i:Ljava/lang/String;

    if-nez v2, :cond_0

    iget-object v2, p0, LJ1/l;->a:Ljava/lang/String;

    :cond_0
    new-instance v3, LH1/m;

    invoke-direct {v3, v0, v1, v2, p1}, LH1/m;-><init>(Lu3/z;Lu3/o;Ljava/lang/String;Ljava/io/Closeable;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "snapshot is closed"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final h(LI1/j;Lh3/u;Lh3/w;LO1/b;)LI1/j;
    .locals 3

    const/4 v0, 0x5

    iget-object v1, p0, LJ1/l;->b:LP1/m;

    iget-object v1, v1, LP1/m;->n:LP1/b;

    iget-boolean v1, v1, LP1/b;->e:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_a

    iget-boolean v1, p0, LJ1/l;->e:Z

    if-eqz v1, :cond_1

    invoke-virtual {p2}, Lh3/u;->a()Lh3/c;

    move-result-object p2

    iget-boolean p2, p2, Lh3/c;->b:Z

    if-nez p2, :cond_a

    iget-object p2, p3, Lh3/w;->q:Lh3/c;

    if-nez p2, :cond_0

    sget-object p2, Lh3/c;->n:Lh3/c;

    iget-object p2, p3, Lh3/w;->i:Lh3/m;

    invoke-static {p2}, Ld1/d;->m(Lh3/m;)Lh3/c;

    move-result-object p2

    iput-object p2, p3, Lh3/w;->q:Lh3/c;

    :cond_0
    iget-boolean p2, p2, Lh3/c;->b:Z

    if-nez p2, :cond_a

    const-string p2, "Vary"

    iget-object v1, p3, Lh3/w;->i:Lh3/m;

    invoke-virtual {v1, p2}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const-string v1, "*"

    invoke-static {p2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_a

    :cond_1
    if-eqz p1, :cond_2

    iget-object p1, p1, LI1/j;->d:LI1/e;

    iget-object p2, p1, LI1/e;->f:LI1/h;

    monitor-enter p2

    :try_start_0
    invoke-virtual {p1}, LI1/e;->close()V

    iget-object p1, p1, LI1/e;->d:LI1/d;

    iget-object p1, p1, LI1/d;->a:Ljava/lang/String;

    invoke-virtual {p2, p1}, LI1/h;->c(Ljava/lang/String;)LI1/c;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    if-eqz p1, :cond_4

    new-instance p2, LA/G;

    invoke-direct {p2, v0, p1}, LA/G;-><init>(ILjava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1

    :cond_2
    iget-object p1, p0, LJ1/l;->d:Lq2/n;

    invoke-virtual {p1}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LI1/k;

    if-eqz p1, :cond_4

    iget-object p2, p0, LJ1/l;->b:LP1/m;

    iget-object p2, p2, LP1/m;->i:Ljava/lang/String;

    if-nez p2, :cond_3

    iget-object p2, p0, LJ1/l;->a:Ljava/lang/String;

    :cond_3
    iget-object p1, p1, LI1/k;->b:LI1/h;

    sget-object v1, Lu3/k;->g:Lu3/k;

    invoke-static {p2}, Lu1/c;->g(Ljava/lang/String;)Lu3/k;

    move-result-object p2

    const-string v1, "SHA-256"

    invoke-virtual {p2, v1}, Lu3/k;->b(Ljava/lang/String;)Lu3/k;

    move-result-object p2

    invoke-virtual {p2}, Lu3/k;->d()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LI1/h;->c(Ljava/lang/String;)LI1/c;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance p2, LA/G;

    invoke-direct {p2, v0, p1}, LA/G;-><init>(ILjava/lang/Object;)V

    goto :goto_0

    :cond_4
    move-object p2, v2

    :goto_0
    if-nez p2, :cond_5

    return-object v2

    :cond_5
    const/4 p1, 0x0

    :try_start_1
    iget v0, p3, Lh3/w;->g:I

    const/16 v1, 0x130

    if-ne v0, v1, :cond_7

    if-eqz p4, :cond_7

    invoke-virtual {p3}, Lh3/w;->f()Lh3/v;

    move-result-object v0

    iget-object p4, p4, LO1/b;->f:Lh3/m;

    iget-object v1, p3, Lh3/w;->i:Lh3/m;

    invoke-static {p4, v1}, La/a;->b0(Lh3/m;Lh3/m;)Lh3/m;

    move-result-object p4

    invoke-virtual {p4}, Lh3/m;->h()LE2/z;

    move-result-object p4

    iput-object p4, v0, Lh3/v;->f:LE2/z;

    invoke-virtual {v0}, Lh3/v;->a()Lh3/w;

    move-result-object p4

    invoke-virtual {p0}, LJ1/l;->c()Lu3/o;

    move-result-object v0

    iget-object v1, p2, LA/G;->e:Ljava/lang/Object;

    check-cast v1, LI1/c;

    invoke-virtual {v1, p1}, LI1/c;->b(I)Lu3/z;

    move-result-object v1

    invoke-virtual {v0, v1}, Lu3/o;->j(Lu3/z;)Lu3/H;

    move-result-object v0

    invoke-static {v0}, Ld1/r;->c(Lu3/H;)Lu3/C;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    :try_start_2
    new-instance v1, LO1/b;

    invoke-direct {v1, p4}, LO1/b;-><init>(Lh3/w;)V

    invoke-virtual {v1, v0}, LO1/b;->a(Lu3/C;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-virtual {v0}, Lu3/C;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v2

    goto :goto_3

    :goto_1
    move-object v2, p4

    goto :goto_2

    :catchall_2
    move-exception p4

    goto :goto_1

    :goto_2
    :try_start_4
    invoke-virtual {v0}, Lu3/C;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception p4

    :try_start_5
    invoke-static {v2, p4}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_3
    if-nez v2, :cond_6

    goto/16 :goto_9

    :cond_6
    throw v2

    :catchall_4
    move-exception p1

    goto/16 :goto_b

    :catch_0
    move-exception p4

    goto/16 :goto_a

    :cond_7
    invoke-virtual {p0}, LJ1/l;->c()Lu3/o;

    move-result-object p4

    iget-object v0, p2, LA/G;->e:Ljava/lang/Object;

    check-cast v0, LI1/c;

    invoke-virtual {v0, p1}, LI1/c;->b(I)Lu3/z;

    move-result-object v0

    invoke-virtual {p4, v0}, Lu3/o;->j(Lu3/z;)Lu3/H;

    move-result-object p4

    invoke-static {p4}, Ld1/r;->c(Lu3/H;)Lu3/C;

    move-result-object p4
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    :try_start_6
    new-instance v0, LO1/b;

    invoke-direct {v0, p3}, LO1/b;-><init>(Lh3/w;)V

    invoke-virtual {v0, p4}, LO1/b;->a(Lu3/C;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    :try_start_7
    invoke-virtual {p4}, Lu3/C;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    move-object p4, v2

    goto :goto_5

    :catchall_5
    move-exception p4

    goto :goto_5

    :catchall_6
    move-exception v0

    :try_start_8
    invoke-virtual {p4}, Lu3/C;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    goto :goto_4

    :catchall_7
    move-exception p4

    :try_start_9
    invoke-static {v0, p4}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_4
    move-object p4, v0

    :goto_5
    if-nez p4, :cond_9

    invoke-virtual {p0}, LJ1/l;->c()Lu3/o;

    move-result-object p4

    iget-object v0, p2, LA/G;->e:Ljava/lang/Object;

    check-cast v0, LI1/c;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LI1/c;->b(I)Lu3/z;

    move-result-object v0

    invoke-virtual {p4, v0}, Lu3/o;->j(Lu3/z;)Lu3/H;

    move-result-object p4

    invoke-static {p4}, Ld1/r;->c(Lu3/H;)Lu3/C;

    move-result-object p4
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    :try_start_a
    iget-object v0, p3, Lh3/w;->j:LH1/n;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, LH1/n;->i()Lu3/j;

    move-result-object v0

    invoke-interface {v0, p4}, Lu3/j;->x(Lu3/C;)J
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    :try_start_b
    invoke-virtual {p4}, Lu3/C;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    goto :goto_8

    :catchall_8
    move-exception v2

    goto :goto_8

    :goto_6
    move-object v2, v0

    goto :goto_7

    :catchall_9
    move-exception v0

    goto :goto_6

    :goto_7
    :try_start_c
    invoke-virtual {p4}, Lu3/C;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_a

    goto :goto_8

    :catchall_a
    move-exception p4

    :try_start_d
    invoke-static {v2, p4}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_8
    if-nez v2, :cond_8

    :goto_9
    invoke-virtual {p2}, LA/G;->f()LI1/j;

    move-result-object p1
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    invoke-static {p3}, LS1/e;->a(Ljava/io/Closeable;)V

    return-object p1

    :cond_8
    :try_start_e
    throw v2

    :cond_9
    throw p4
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_0
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    :goto_a
    :try_start_f
    sget-object v0, LS1/e;->a:Landroid/graphics/Bitmap$Config;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_4

    :try_start_10
    iget-object p2, p2, LA/G;->e:Ljava/lang/Object;

    check-cast p2, LI1/c;

    invoke-virtual {p2, p1}, LI1/c;->a(Z)V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_1
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    :catch_1
    :try_start_11
    throw p4
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    :goto_b
    invoke-static {p3}, LS1/e;->a(Ljava/io/Closeable;)V

    throw p1

    :cond_a
    if-eqz p1, :cond_b

    invoke-static {p1}, LS1/e;->a(Ljava/io/Closeable;)V

    :cond_b
    return-object v2
.end method
