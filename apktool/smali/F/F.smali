.class public final LF/F;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD2/a;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, LF/F;->a:Z

    check-cast p1, LE2/m;

    iput-object p1, p0, LF/F;->b:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-static {p1}, Lo/e;->a(F)Lo/d;

    move-result-object p1

    iput-object p1, p0, LF/F;->c:Ljava/lang/Object;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LF/F;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(ZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 2

    if-eqz p3, :cond_0

    invoke-virtual {p0, p3}, LF/F;->h(Ljava/io/IOException;)V

    :cond_0
    const-string v0, "call"

    iget-object v1, p0, LF/F;->b:Ljava/lang/Object;

    check-cast v1, Ll3/h;

    if-eqz p2, :cond_2

    if-eqz p3, :cond_1

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_2
    :goto_0
    if-eqz p1, :cond_4

    if-eqz p3, :cond_3

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_4
    :goto_1
    invoke-virtual {v1, p0, p2, p1, p3}, Ll3/h;->h(LF/F;ZZLjava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    return-object p1
.end method

.method public b(Lu0/F;FJ)V
    .locals 11

    iget-object v0, p0, LF/F;->c:Ljava/lang/Object;

    check-cast v0, Lo/d;

    invoke-virtual {v0}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v1, v0, v1

    if-lez v1, :cond_1

    invoke-static {v0, p3, p4}, Lc0/u;->c(FJ)J

    move-result-wide v3

    iget-boolean p3, p0, LF/F;->a:Z

    if-eqz p3, :cond_0

    iget-object p3, p1, Lu0/F;->d:Le0/b;

    invoke-interface {p3}, Le0/d;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, Lb0/f;->e(J)F

    move-result v8

    invoke-interface {p3}, Le0/d;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, Lb0/f;->b(J)F

    move-result v9

    iget-object p3, p3, Le0/b;->e:LI0/h;

    invoke-virtual {p3}, LI0/h;->o()J

    move-result-wide v0

    invoke-virtual {p3}, LI0/h;->j()Lc0/r;

    move-result-object p4

    invoke-interface {p4}, Lc0/r;->n()V

    :try_start_0
    iget-object p4, p3, LI0/h;->e:Ljava/lang/Object;

    check-cast p4, LA/G;

    iget-object p4, p4, LA/G;->e:Ljava/lang/Object;

    check-cast p4, LI0/h;

    invoke-virtual {p4}, LI0/h;->j()Lc0/r;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x1

    invoke-interface/range {v5 .. v10}, Lc0/r;->i(FFFFI)V

    const/16 v10, 0x7c

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v2, p1

    move v5, p2

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {p3, v0, v1}, Lm0/a;->j(LI0/h;J)V

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p3, v0, v1}, Lm0/a;->j(LI0/h;J)V

    throw p1

    :cond_0
    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v6, 0x0

    const/16 v10, 0x7c

    move-object v2, p1

    move v5, p2

    invoke-static/range {v2 .. v10}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    :cond_1
    :goto_0
    return-void
.end method

.method public c(Ls/h;LQ2/w;)V
    .locals 7

    instance-of v0, p1, Ls/f;

    iget-object v1, p0, LF/F;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    instance-of v2, p1, Ls/g;

    if-eqz v2, :cond_1

    move-object v2, p1

    check-cast v2, Ls/g;

    iget-object v2, v2, Ls/g;->a:Ls/f;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    instance-of v2, p1, Ls/d;

    if-eqz v2, :cond_2

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    instance-of v2, p1, Ls/e;

    if-eqz v2, :cond_3

    move-object v2, p1

    check-cast v2, Ls/e;

    iget-object v2, v2, Ls/e;->a:Ls/d;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    instance-of v2, p1, Ls/b;

    if-eqz v2, :cond_4

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    instance-of v2, p1, Ls/c;

    if-eqz v2, :cond_5

    move-object v2, p1

    check-cast v2, Ls/c;

    iget-object v2, v2, Ls/c;->a:Ls/b;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    instance-of v2, p1, Ls/a;

    if-eqz v2, :cond_10

    move-object v2, p1

    check-cast v2, Ls/a;

    iget-object v2, v2, Ls/a;->a:Ls/b;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :goto_0
    invoke-static {v1}, Lr2/l;->O(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/h;

    iget-object v2, p0, LF/F;->e:Ljava/lang/Object;

    check-cast v2, Ls/h;

    invoke-static {v2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_10

    const/4 v2, 0x3

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v1, :cond_c

    iget-object v5, p0, LF/F;->b:Ljava/lang/Object;

    check-cast v5, LE2/m;

    invoke-interface {v5}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LF/h;

    if-eqz v0, :cond_6

    iget p1, v5, LF/h;->c:F

    goto :goto_1

    :cond_6
    instance-of v0, p1, Ls/d;

    if-eqz v0, :cond_7

    iget p1, v5, LF/h;->b:F

    goto :goto_1

    :cond_7
    instance-of p1, p1, Ls/b;

    if-eqz p1, :cond_8

    iget p1, v5, LF/h;->a:F

    goto :goto_1

    :cond_8
    const/4 p1, 0x0

    :goto_1
    sget-object v0, LF/w;->a:Lo/m0;

    instance-of v0, v1, Ls/f;

    sget-object v5, LF/w;->a:Lo/m0;

    if-eqz v0, :cond_9

    goto :goto_2

    :cond_9
    instance-of v0, v1, Ls/d;

    const/16 v6, 0x2d

    if-eqz v0, :cond_a

    new-instance v5, Lo/m0;

    sget-object v0, Lo/y;->c:Landroidx/media3/extractor/metadata/id3/a;

    invoke-direct {v5, v6, v3, v0}, Lo/m0;-><init>(IILo/x;)V

    goto :goto_2

    :cond_a
    instance-of v0, v1, Ls/b;

    if-eqz v0, :cond_b

    new-instance v5, Lo/m0;

    sget-object v0, Lo/y;->c:Landroidx/media3/extractor/metadata/id3/a;

    invoke-direct {v5, v6, v3, v0}, Lo/m0;-><init>(IILo/x;)V

    :cond_b
    :goto_2
    new-instance v0, LF/D;

    invoke-direct {v0, p0, p1, v5, v4}, LF/D;-><init>(LF/F;FLo/m0;Lu2/d;)V

    invoke-static {p2, v4, v4, v0, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_4

    :cond_c
    iget-object p1, p0, LF/F;->e:Ljava/lang/Object;

    check-cast p1, Ls/h;

    sget-object v0, LF/w;->a:Lo/m0;

    instance-of v0, p1, Ls/f;

    sget-object v5, LF/w;->a:Lo/m0;

    if-eqz v0, :cond_d

    goto :goto_3

    :cond_d
    instance-of v0, p1, Ls/d;

    if-eqz v0, :cond_e

    goto :goto_3

    :cond_e
    instance-of p1, p1, Ls/b;

    if-eqz p1, :cond_f

    new-instance v5, Lo/m0;

    sget-object p1, Lo/y;->c:Landroidx/media3/extractor/metadata/id3/a;

    const/16 v0, 0x96

    invoke-direct {v5, v0, v3, p1}, Lo/m0;-><init>(IILo/x;)V

    :cond_f
    :goto_3
    new-instance p1, LF/E;

    invoke-direct {p1, p0, v5, v4}, LF/E;-><init>(LF/F;Lo/m0;Lu2/d;)V

    invoke-static {p2, v4, v4, p1, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :goto_4
    iput-object v1, p0, LF/F;->e:Ljava/lang/Object;

    :cond_10
    return-void
.end method

.method public d(Lh3/w;)Lh3/x;
    .locals 8

    iget-object v0, p0, LF/F;->d:Ljava/lang/Object;

    check-cast v0, Lm3/d;

    :try_start_0
    const-string v1, "Content-Type"

    invoke-static {p1, v1}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, p1}, Lm3/d;->a(Lh3/w;)J

    move-result-wide v4

    invoke-interface {v0, p1}, Lm3/d;->d(Lh3/w;)Lu3/J;

    move-result-object p1

    new-instance v0, Ll3/c;

    invoke-direct {v0, p0, p1, v4, v5}, Ll3/c;-><init>(LF/F;Lu3/J;J)V

    new-instance p1, Lh3/x;

    invoke-static {v0}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v6

    const/4 v7, 0x1

    move-object v2, p1

    invoke-direct/range {v2 .. v7}, Lh3/x;-><init>(Ljava/lang/Object;JLu3/j;I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    const-string v0, "call"

    iget-object v1, p0, LF/F;->b:Ljava/lang/Object;

    check-cast v1, Ll3/h;

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, LF/F;->h(Ljava/io/IOException;)V

    throw p1
.end method

.method public e(LA/A;Lv0/t;Z)I
    .locals 18

    move-object/from16 v1, p0

    iget-object v0, v1, LF/F;->e:Ljava/lang/Object;

    check-cast v0, Lu0/r;

    iget-boolean v2, v1, LF/F;->a:Z

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    return v3

    :cond_0
    const/4 v2, 0x1

    :try_start_0
    iput-boolean v2, v1, LF/F;->a:Z

    iget-object v4, v1, LF/F;->d:Ljava/lang/Object;

    check-cast v4, Lk3/d;

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    invoke-virtual {v4, v5, v6}, Lk3/d;->m(LA/A;Lv0/t;)LA/A;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v5, v4, LA/A;->e:Ljava/lang/Object;

    check-cast v5, Ll/n;

    :try_start_1
    invoke-virtual {v5}, Ll/n;->d()I

    move-result v6

    move v7, v3

    :goto_0
    if-ge v7, v6, :cond_3

    invoke-virtual {v5, v7}, Ll/n;->e(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lo0/s;

    iget-boolean v9, v8, Lo0/s;->d:Z

    if-nez v9, :cond_2

    iget-boolean v8, v8, Lo0/s;->h:Z

    if-eqz v8, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    move v6, v3

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_6

    :cond_3
    move v6, v2

    :goto_2
    invoke-virtual {v5}, Ll/n;->d()I

    move-result v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move v8, v3

    :goto_3
    iget-object v9, v1, LF/F;->c:Ljava/lang/Object;

    check-cast v9, LI0/h;

    if-ge v8, v7, :cond_6

    :try_start_2
    invoke-virtual {v5, v8}, Ll/n;->e(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lo0/s;

    if-nez v6, :cond_4

    invoke-static {v10}, Lo0/q;->a(Lo0/s;)Z

    move-result v11

    if-eqz v11, :cond_5

    :cond_4
    iget v11, v10, Lo0/s;->i:I

    invoke-static {v11, v2}, Lo0/q;->e(II)Z

    move-result v16

    iget-object v11, v1, LF/F;->b:Ljava/lang/Object;

    move-object v12, v11

    check-cast v12, Lu0/D;

    iget-wide v13, v10, Lo0/s;->c:J

    iget-object v11, v1, LF/F;->e:Ljava/lang/Object;

    move-object v15, v11

    check-cast v15, Lu0/r;

    const/16 v17, 0x1

    invoke-virtual/range {v12 .. v17}, Lu0/D;->w(JLu0/r;ZZ)V

    invoke-virtual {v0}, Lu0/r;->isEmpty()Z

    move-result v11

    if-nez v11, :cond_5

    iget-wide v11, v10, Lo0/s;->a:J

    invoke-static {v10}, Lo0/q;->a(Lo0/s;)Z

    move-result v10

    invoke-virtual {v9, v11, v12, v0, v10}, LI0/h;->b(JLjava/util/List;Z)V

    invoke-virtual {v0}, Lu0/r;->clear()V

    :cond_5
    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_6
    iget-object v0, v9, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, Lo0/h;

    invoke-virtual {v0}, Lo0/h;->d()V

    move/from16 v0, p3

    invoke-virtual {v9, v4, v0}, LI0/h;->d(LA/A;Z)Z

    move-result v0

    invoke-virtual {v5}, Ll/n;->d()I

    move-result v4

    move v6, v3

    :goto_4
    if-ge v6, v4, :cond_8

    invoke-virtual {v5, v6}, Ll/n;->e(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lo0/s;

    invoke-static {v7, v2}, Lo0/q;->i(Lo0/s;Z)J

    move-result-wide v8

    const-wide/16 v10, 0x0

    invoke-static {v8, v9, v10, v11}, Lb0/c;->b(JJ)Z

    move-result v8

    if-nez v8, :cond_7

    invoke-virtual {v7}, Lo0/s;->b()Z

    move-result v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v7, :cond_7

    const/4 v2, 0x2

    goto :goto_5

    :cond_7
    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_8
    move v2, v3

    :goto_5
    or-int/2addr v0, v2

    iput-boolean v3, v1, LF/F;->a:Z

    return v0

    :goto_6
    iput-boolean v3, v1, LF/F;->a:Z

    throw v0
.end method

.method public f()V
    .locals 6

    iget-boolean v0, p0, LF/F;->a:Z

    if-nez v0, :cond_3

    iget-object v0, p0, LF/F;->d:Ljava/lang/Object;

    check-cast v0, Lk3/d;

    iget-object v0, v0, Lk3/d;->e:Ljava/lang/Object;

    check-cast v0, Ll/n;

    iget v1, v0, Ll/n;->g:I

    iget-object v2, v0, Ll/n;->f:[Ljava/lang/Object;

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v1, :cond_0

    const/4 v5, 0x0

    aput-object v5, v2, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    iput v3, v0, Ll/n;->g:I

    iput-boolean v3, v0, Ll/n;->d:Z

    iget-object v0, p0, LF/F;->c:Ljava/lang/Object;

    check-cast v0, LI0/h;

    iget-object v1, v0, LI0/h;->f:Ljava/lang/Object;

    check-cast v1, Lo0/h;

    iget-object v1, v1, Lo0/h;->a:LL/d;

    iget v2, v1, LL/d;->f:I

    if-lez v2, :cond_2

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    :cond_1
    aget-object v4, v1, v3

    check-cast v4, Lo0/g;

    invoke-virtual {v4}, Lo0/g;->f()V

    add-int/lit8 v3, v3, 0x1

    if-lt v3, v2, :cond_1

    :cond_2
    iget-object v0, v0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, Lo0/h;

    iget-object v0, v0, Lo0/h;->a:LL/d;

    invoke-virtual {v0}, LL/d;->h()V

    :cond_3
    return-void
.end method

.method public g(Z)Lh3/v;
    .locals 2

    :try_start_0
    iget-object v0, p0, LF/F;->d:Ljava/lang/Object;

    check-cast v0, Lm3/d;

    invoke-interface {v0, p1}, Lm3/d;->g(Z)Lh3/v;

    move-result-object p1

    if-eqz p1, :cond_0

    iput-object p0, p1, Lh3/v;->m:LF/F;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    return-object p1

    :catch_0
    move-exception p1

    const-string v0, "call"

    iget-object v1, p0, LF/F;->b:Ljava/lang/Object;

    check-cast v1, Ll3/h;

    invoke-static {v0, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, LF/F;->h(Ljava/io/IOException;)V

    throw p1
.end method

.method public h(Ljava/io/IOException;)V
    .locals 5

    const/4 v0, 0x1

    iput-boolean v0, p0, LF/F;->a:Z

    iget-object v1, p0, LF/F;->c:Ljava/lang/Object;

    check-cast v1, Ll3/d;

    invoke-virtual {v1, p1}, Ll3/d;->c(Ljava/io/IOException;)V

    iget-object v1, p0, LF/F;->d:Ljava/lang/Object;

    check-cast v1, Lm3/d;

    invoke-interface {v1}, Lm3/d;->h()Ll3/j;

    move-result-object v1

    iget-object v2, p0, LF/F;->b:Ljava/lang/Object;

    check-cast v2, Ll3/h;

    monitor-enter v1

    :try_start_0
    const-string v3, "call"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v3, p1, Lo3/B;

    if-eqz v3, :cond_2

    move-object v3, p1

    check-cast v3, Lo3/B;

    iget v3, v3, Lo3/B;->d:I

    const/16 v4, 0x8

    if-ne v3, v4, :cond_0

    iget p1, v1, Ll3/j;->n:I

    add-int/2addr p1, v0

    iput p1, v1, Ll3/j;->n:I

    if-le p1, v0, :cond_5

    iput-boolean v0, v1, Ll3/j;->j:Z

    iget p1, v1, Ll3/j;->l:I

    add-int/2addr p1, v0

    iput p1, v1, Ll3/j;->l:I

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    check-cast p1, Lo3/B;

    iget p1, p1, Lo3/B;->d:I

    const/16 v3, 0x9

    if-ne p1, v3, :cond_1

    iget-boolean p1, v2, Ll3/h;->p:Z

    if-nez p1, :cond_5

    :cond_1
    iput-boolean v0, v1, Ll3/j;->j:Z

    iget p1, v1, Ll3/j;->l:I

    add-int/2addr p1, v0

    iput p1, v1, Ll3/j;->l:I

    goto :goto_1

    :cond_2
    iget-object v3, v1, Ll3/j;->g:Lo3/o;

    if-eqz v3, :cond_3

    move v3, v0

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_4

    instance-of v3, p1, Lo3/a;

    if-eqz v3, :cond_5

    :cond_4
    iput-boolean v0, v1, Ll3/j;->j:Z

    iget v3, v1, Ll3/j;->m:I

    if-nez v3, :cond_5

    iget-object v2, v2, Ll3/h;->d:Lh3/s;

    iget-object v3, v1, Ll3/j;->b:Lh3/y;

    invoke-static {v2, v3, p1}, Ll3/j;->d(Lh3/s;Lh3/y;Ljava/io/IOException;)V

    iget p1, v1, Ll3/j;->l:I

    add-int/2addr p1, v0

    iput p1, v1, Ll3/j;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_5
    :goto_1
    monitor-exit v1

    return-void

    :goto_2
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public i(II)V
    .locals 3

    int-to-float v0, p1

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_1

    iget-object v0, p0, LF/F;->b:Ljava/lang/Object;

    check-cast v0, LJ/g0;

    invoke-virtual {v0, p1}, LJ/g0;->i(I)V

    iget-object v0, p0, LF/F;->e:Ljava/lang/Object;

    check-cast v0, Lv/z;

    iget v1, v0, Lv/z;->e:I

    if-eq p1, v1, :cond_0

    iput p1, v0, Lv/z;->e:I

    div-int/lit8 p1, p1, 0x1e

    mul-int/lit8 p1, p1, 0x1e

    add-int/lit8 v1, p1, -0x64

    const/4 v2, 0x0

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    add-int/lit16 p1, p1, 0x82

    invoke-static {v1, p1}, LE1/b;->h0(II)LK2/d;

    move-result-object p1

    iget-object v0, v0, Lv/z;->d:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_0
    iget-object p1, p0, LF/F;->c:Ljava/lang/Object;

    check-cast p1, LJ/g0;

    invoke-virtual {p1, p2}, LJ/g0;->i(I)V

    return-void

    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Index should be non-negative ("

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 p1, 0x29

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method
