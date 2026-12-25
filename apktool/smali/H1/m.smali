.class public final LH1/m;
.super LH1/n;
.source "SourceFile"


# instance fields
.field public final d:Lu3/z;

.field public final e:Lu3/o;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/io/Closeable;

.field public h:Z

.field public i:Lu3/D;


# direct methods
.method public constructor <init>(Lu3/z;Lu3/o;Ljava/lang/String;Ljava/io/Closeable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH1/m;->d:Lu3/z;

    iput-object p2, p0, LH1/m;->e:Lu3/o;

    iput-object p3, p0, LH1/m;->f:Ljava/lang/String;

    iput-object p4, p0, LH1/m;->g:Ljava/io/Closeable;

    return-void
.end method


# virtual methods
.method public final declared-synchronized close()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, LH1/m;->h:Z

    iget-object v0, p0, LH1/m;->i:Lu3/D;

    if-eqz v0, :cond_0

    invoke-static {v0}, LS1/e;->a(Ljava/io/Closeable;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, LH1/m;->g:Ljava/io/Closeable;

    if-eqz v0, :cond_1

    invoke-static {v0}, LS1/e;->a(Ljava/io/Closeable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final f()Lp3/l;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final declared-synchronized i()Lu3/j;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, LH1/m;->h:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LH1/m;->i:Lu3/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-object v0

    :cond_0
    :try_start_1
    iget-object v0, p0, LH1/m;->e:Lu3/o;

    iget-object v1, p0, LH1/m;->d:Lu3/z;

    invoke-virtual {v0, v1}, Lu3/o;->k(Lu3/z;)Lu3/J;

    move-result-object v0

    invoke-static {v0}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v0

    iput-object v0, p0, LH1/m;->i:Lu3/D;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_1
    :try_start_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_0
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method
