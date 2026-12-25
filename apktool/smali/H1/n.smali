.class public abstract LH1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# virtual methods
.method public abstract b()J
.end method

.method public abstract c()Lh3/q;
.end method

.method public close()V
    .locals 1

    invoke-virtual {p0}, LH1/n;->i()Lu3/j;

    move-result-object v0

    invoke-static {v0}, Li3/b;->d(Ljava/io/Closeable;)V

    return-void
.end method

.method public abstract f()Lp3/l;
.end method

.method public abstract i()Lu3/j;
.end method

.method public j()Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, LH1/n;->i()Lu3/j;

    move-result-object v0

    :try_start_0
    invoke-virtual {p0}, LH1/n;->c()Lh3/q;

    move-result-object v1

    if-eqz v1, :cond_0

    sget-object v2, LN2/a;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v1, v2}, Lh3/q;->a(Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;

    move-result-object v1

    if-nez v1, :cond_1

    :cond_0
    sget-object v1, LN2/a;->a:Ljava/nio/charset/Charset;

    :cond_1
    invoke-static {v0, v1}, Li3/b;->s(Lu3/j;Ljava/nio/charset/Charset;)Ljava/nio/charset/Charset;

    move-result-object v1

    invoke-interface {v0, v1}, Lu3/j;->P(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    invoke-static {v0, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-object v1

    :catchall_0
    move-exception v1

    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v2

    invoke-static {v0, v1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
.end method
