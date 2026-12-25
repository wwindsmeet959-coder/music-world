.class public final Ln3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu3/H;


# instance fields
.field public final d:Lu3/r;

.field public e:Z

.field public final synthetic f:Ll3/m;


# direct methods
.method public constructor <init>(Ll3/m;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln3/c;->f:Ll3/m;

    new-instance v0, Lu3/r;

    iget-object p1, p1, Ll3/m;->e:Ljava/lang/Object;

    check-cast p1, Lu3/C;

    iget-object p1, p1, Lu3/C;->d:Lu3/H;

    invoke-interface {p1}, Lu3/H;->a()Lu3/L;

    move-result-object p1

    invoke-direct {v0, p1}, Lu3/r;-><init>(Lu3/L;)V

    iput-object v0, p0, Ln3/c;->d:Lu3/r;

    return-void
.end method


# virtual methods
.method public final O(Lu3/h;J)V
    .locals 4

    const-string v0, "source"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, Ln3/c;->e:Z

    const-string v1, "closed"

    if-nez v0, :cond_2

    const-wide/16 v2, 0x0

    cmp-long v0, p2, v2

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Ln3/c;->f:Ll3/m;

    iget-object v2, v0, Ll3/m;->e:Ljava/lang/Object;

    check-cast v2, Lu3/C;

    iget-boolean v3, v2, Lu3/C;->f:Z

    if-nez v3, :cond_1

    iget-object v1, v2, Lu3/C;->e:Lu3/h;

    invoke-virtual {v1, p2, p3}, Lu3/h;->Z(J)V

    invoke-virtual {v2}, Lu3/C;->b()Lu3/i;

    iget-object v0, v0, Ll3/m;->e:Ljava/lang/Object;

    check-cast v0, Lu3/C;

    const-string v1, "\r\n"

    invoke-virtual {v0, v1}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    invoke-virtual {v0, p1, p2, p3}, Lu3/C;->O(Lu3/h;J)V

    invoke-virtual {v0, v1}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final a()Lu3/L;
    .locals 1

    iget-object v0, p0, Ln3/c;->d:Lu3/r;

    return-object v0
.end method

.method public final declared-synchronized close()V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Ln3/c;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    const/4 v0, 0x1

    :try_start_1
    iput-boolean v0, p0, Ln3/c;->e:Z

    iget-object v0, p0, Ln3/c;->f:Ll3/m;

    iget-object v0, v0, Ll3/m;->e:Ljava/lang/Object;

    check-cast v0, Lu3/C;

    const-string v1, "0\r\n\r\n"

    invoke-virtual {v0, v1}, Lu3/C;->K(Ljava/lang/String;)Lu3/i;

    iget-object v0, p0, Ln3/c;->f:Ll3/m;

    iget-object v1, p0, Ln3/c;->d:Lu3/r;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v1, Lu3/r;->e:Lu3/L;

    sget-object v2, Lu3/L;->d:Lu3/K;

    iput-object v2, v1, Lu3/r;->e:Lu3/L;

    invoke-virtual {v0}, Lu3/L;->a()Lu3/L;

    invoke-virtual {v0}, Lu3/L;->b()Lu3/L;

    iget-object v0, p0, Ln3/c;->f:Ll3/m;

    const/4 v1, 0x3

    iput v1, v0, Ll3/m;->a:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final declared-synchronized flush()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Ln3/c;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    iget-object v0, p0, Ln3/c;->f:Ll3/m;

    iget-object v0, v0, Ll3/m;->e:Ljava/lang/Object;

    check-cast v0, Lu3/C;

    invoke-virtual {v0}, Lu3/C;->flush()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method
