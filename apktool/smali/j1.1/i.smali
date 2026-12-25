.class public final Lj1/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh1/a;


# instance fields
.field public final a:Lu3/v;

.field public final b:Lu3/z;

.field public final c:Lh1/Z;

.field public final d:Lj1/e;

.field public final e:Lj1/a;

.field public final f:LY2/c;


# direct methods
.method public constructor <init>(Lu3/v;Lu3/z;Lh1/Z;Lj1/e;)V
    .locals 1

    const-string v0, "fileSystem"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "path"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "coordinator"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj1/i;->a:Lu3/v;

    iput-object p2, p0, Lj1/i;->b:Lu3/z;

    iput-object p3, p0, Lj1/i;->c:Lh1/Z;

    iput-object p4, p0, Lj1/i;->d:Lj1/e;

    new-instance p1, Lj1/a;

    invoke-direct {p1}, Lj1/a;-><init>()V

    iput-object p1, p0, Lj1/i;->e:Lj1/a;

    invoke-static {}, LY2/d;->a()LY2/c;

    move-result-object p1

    iput-object p1, p0, Lj1/i;->f:LY2/c;

    return-void
.end method


# virtual methods
.method public final a(Lh1/b0;Lw2/c;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, Lj1/g;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lj1/g;

    iget v1, v0, Lj1/g;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lj1/g;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lj1/g;

    invoke-direct {v0, p0, p2}, Lj1/g;-><init>(Lj1/i;Lw2/c;)V

    :goto_0
    iget-object p2, v0, Lj1/g;->g:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lj1/g;->i:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-boolean p1, v0, Lj1/g;->f:Z

    iget-object v1, v0, Lj1/g;->e:Lj1/c;

    iget-object v0, v0, Lj1/g;->d:Lj1/i;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lj1/i;->e:Lj1/a;

    iget-object p2, p2, Lj1/a;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p2

    if-nez p2, :cond_7

    iget-object p2, p0, Lj1/i;->f:LY2/c;

    invoke-virtual {p2, v3}, LY2/c;->d(Ljava/lang/Object;)Z

    move-result p2

    :try_start_1
    new-instance v2, Lj1/c;

    iget-object v5, p0, Lj1/i;->a:Lu3/v;

    iget-object v6, p0, Lj1/i;->b:Lu3/z;

    invoke-direct {v2, v5, v6}, Lj1/c;-><init>(Lu3/v;Lu3/z;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    :try_start_2
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    iput-object p0, v0, Lj1/g;->d:Lj1/i;

    iput-object v2, v0, Lj1/g;->e:Lj1/c;

    iput-boolean p2, v0, Lj1/g;->f:Z

    iput v4, v0, Lj1/g;->i:I

    invoke-virtual {p1, v2, v5, v0}, Lh1/b0;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    move-object v1, v2

    move v7, p2

    move-object p2, p1

    move p1, v7

    :goto_1
    :try_start_3
    invoke-interface {v1}, Lh1/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    move-object v1, v3

    goto :goto_2

    :catchall_1
    move-exception v1

    :goto_2
    if-nez v1, :cond_5

    if-eqz p1, :cond_4

    iget-object p1, v0, Lj1/i;->f:LY2/c;

    invoke-virtual {p1, v3}, LY2/c;->e(Ljava/lang/Object;)V

    :cond_4
    return-object p2

    :cond_5
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception p2

    goto :goto_6

    :catchall_3
    move-exception p1

    move-object v0, p0

    move-object v1, v2

    move v7, p2

    move-object p2, p1

    move p1, v7

    :goto_3
    :try_start_5
    invoke-interface {v1}, Lh1/a;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_4

    :catchall_4
    move-exception v1

    :try_start_6
    invoke-static {p2, v1}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_4
    throw p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :goto_5
    move-object v0, p0

    move v7, p2

    move-object p2, p1

    move p1, v7

    goto :goto_6

    :catchall_5
    move-exception p1

    goto :goto_5

    :goto_6
    if-eqz p1, :cond_6

    iget-object p1, v0, Lj1/i;->f:LY2/c;

    invoke-virtual {p1, v3}, LY2/c;->e(Ljava/lang/Object;)V

    :cond_6
    throw p2

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "StorageConnection has already been disposed."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b(Lh1/O;Lw2/c;)Ljava/lang/Object;
    .locals 9

    const-string v0, ".tmp"

    instance-of v1, p2, Lj1/h;

    if-eqz v1, :cond_0

    move-object v1, p2

    check-cast v1, Lj1/h;

    iget v2, v1, Lj1/h;->j:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lj1/h;->j:I

    goto :goto_0

    :cond_0
    new-instance v1, Lj1/h;

    invoke-direct {v1, p0, p2}, Lj1/h;-><init>(Lj1/i;Lw2/c;)V

    :goto_0
    iget-object p2, v1, Lj1/h;->h:Ljava/lang/Object;

    sget-object v2, Lv2/a;->d:Lv2/a;

    iget v3, v1, Lj1/h;->j:I

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v3, :cond_3

    if-eq v3, v5, :cond_2

    if-ne v3, v4, :cond_1

    iget-object p1, v1, Lj1/h;->g:Ljava/lang/Object;

    check-cast p1, Lh1/a;

    iget-object v0, v1, Lj1/h;->f:Lu3/z;

    iget-object v2, v1, Lj1/h;->e:Ljava/lang/Object;

    check-cast v2, LY2/a;

    iget-object v1, v1, Lj1/h;->d:Lj1/i;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_2

    :catchall_0
    move-exception p2

    goto/16 :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v1, Lj1/h;->g:Ljava/lang/Object;

    check-cast p1, LY2/a;

    iget-object v3, v1, Lj1/h;->f:Lu3/z;

    iget-object v5, v1, Lj1/h;->e:Ljava/lang/Object;

    check-cast v5, LD2/e;

    iget-object v7, v1, Lj1/h;->d:Lj1/i;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v5

    goto :goto_1

    :cond_3
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lj1/i;->e:Lj1/a;

    iget-object p2, p2, Lj1/a;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result p2

    if-nez p2, :cond_a

    iget-object p2, p0, Lj1/i;->b:Lu3/z;

    invoke-virtual {p2}, Lu3/z;->c()Lu3/z;

    move-result-object v3

    if-eqz v3, :cond_9

    iget-object p2, p0, Lj1/i;->a:Lu3/v;

    invoke-virtual {p2, v3}, Lu3/o;->a(Lu3/z;)V

    iput-object p0, v1, Lj1/h;->d:Lj1/i;

    iput-object p1, v1, Lj1/h;->e:Ljava/lang/Object;

    iput-object v3, v1, Lj1/h;->f:Lu3/z;

    iget-object p2, p0, Lj1/i;->f:LY2/c;

    iput-object p2, v1, Lj1/h;->g:Ljava/lang/Object;

    iput v5, v1, Lj1/h;->j:I

    invoke-virtual {p2, v6, v1}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v2, :cond_4

    return-object v2

    :cond_4
    move-object v7, p0

    :goto_1
    :try_start_1
    iget-object v5, v7, Lj1/i;->b:Lu3/z;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    iget-object v8, v7, Lj1/i;->a:Lu3/v;

    :try_start_2
    invoke-virtual {v5}, Lu3/z;->b()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lu3/z;->e(Ljava/lang/String;)Lu3/z;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    :try_start_3
    invoke-virtual {v8, v0}, Lu3/v;->c(Lu3/z;)V

    new-instance v3, Lj1/k;

    invoke-direct {v3, v8, v0}, Lj1/c;-><init>(Lu3/v;Lu3/z;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    :try_start_4
    iput-object v7, v1, Lj1/h;->d:Lj1/i;

    iput-object p2, v1, Lj1/h;->e:Ljava/lang/Object;

    iput-object v0, v1, Lj1/h;->f:Lu3/z;

    iput-object v3, v1, Lj1/h;->g:Ljava/lang/Object;

    iput v4, v1, Lj1/h;->j:I

    invoke-interface {p1, v3, v1}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    if-ne p1, v2, :cond_5

    return-object v2

    :cond_5
    move-object v2, p2

    move-object p1, v3

    move-object v1, v7

    :goto_2
    :try_start_5
    invoke-interface {p1}, Lh1/a;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    move-object p1, v6

    goto :goto_3

    :catchall_1
    move-exception p1

    :goto_3
    if-nez p1, :cond_7

    :try_start_6
    iget-object p1, v1, Lj1/i;->a:Lu3/v;

    invoke-virtual {p1, v0}, Lu3/o;->e(Lu3/z;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, v1, Lj1/i;->a:Lu3/v;

    iget-object p2, v1, Lj1/i;->b:Lu3/z;

    invoke-virtual {p1, v0, p2}, Lu3/v;->l(Lu3/z;Lu3/z;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception p1

    move-object p2, v2

    goto :goto_8

    :catch_0
    move-exception p1

    move-object v7, v1

    move-object p2, v2

    goto :goto_7

    :cond_6
    :goto_4
    check-cast v2, LY2/c;

    invoke-virtual {v2, v6}, LY2/c;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_7
    :try_start_7
    throw p1
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :catchall_3
    move-exception p1

    move-object v2, p2

    move-object v1, v7

    move-object p2, p1

    move-object p1, v3

    :goto_5
    :try_start_8
    invoke-interface {p1}, Lh1/a;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    goto :goto_6

    :catchall_4
    move-exception p1

    :try_start_9
    invoke-static {p2, p1}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_6
    throw p2
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :catchall_5
    move-exception p1

    goto :goto_8

    :catch_1
    move-exception p1

    :goto_7
    :try_start_a
    iget-object v1, v7, Lj1/i;->a:Lu3/v;

    invoke-virtual {v1, v0}, Lu3/o;->e(Lu3/z;)Z

    move-result v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    if-eqz v1, :cond_8

    :try_start_b
    iget-object v1, v7, Lj1/i;->a:Lu3/v;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v0}, Lu3/v;->c(Lu3/z;)V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_2
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    :catch_2
    :cond_8
    :try_start_c
    throw p1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    :goto_8
    check-cast p2, LY2/c;

    invoke-virtual {p2, v6}, LY2/c;->e(Ljava/lang/Object;)V

    throw p1

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "must have a parent path"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "StorageConnection has already been disposed."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final close()V
    .locals 2

    iget-object v0, p0, Lj1/i;->e:Lj1/a;

    iget-object v0, v0, Lj1/a;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, Lj1/i;->d:Lj1/e;

    invoke-virtual {v0}, Lj1/e;->a()Ljava/lang/Object;

    return-void
.end method
