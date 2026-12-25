.class public final Lo3/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# static fields
.field public static final C:Lo3/A;


# instance fields
.field public final A:LV1/Y1;

.field public final B:Ljava/util/LinkedHashSet;

.field public final d:Lo3/i;

.field public final e:Ljava/util/LinkedHashMap;

.field public final f:Ljava/lang/String;

.field public g:I

.field public h:I

.field public i:Z

.field public final j:Lk3/e;

.field public final k:Lk3/c;

.field public final l:Lk3/c;

.field public final m:Lk3/c;

.field public final n:Lo3/z;

.field public o:J

.field public p:J

.field public q:J

.field public r:J

.field public final s:Lo3/A;

.field public t:Lo3/A;

.field public u:J

.field public v:J

.field public w:J

.field public x:J

.field public final y:Ljava/net/Socket;

.field public final z:Lo3/x;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lo3/A;

    invoke-direct {v0}, Lo3/A;-><init>()V

    const/4 v1, 0x7

    const v2, 0xffff

    invoke-virtual {v0, v1, v2}, Lo3/A;->c(II)V

    const/4 v1, 0x5

    const/16 v2, 0x4000

    invoke-virtual {v0, v1, v2}, Lo3/A;->c(II)V

    sput-object v0, Lo3/o;->C:Lo3/A;

    return-void
.end method

.method public constructor <init>(Lo3/g;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lo3/g;->f:Ljava/lang/Object;

    check-cast v0, Lo3/i;

    iput-object v0, p0, Lo3/o;->d:Lo3/i;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lo3/o;->e:Ljava/util/LinkedHashMap;

    iget-object v0, p1, Lo3/g;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iput-object v0, p0, Lo3/o;->f:Ljava/lang/String;

    const/4 v0, 0x3

    iput v0, p0, Lo3/o;->h:I

    iget-object v0, p1, Lo3/g;->a:Ljava/lang/Object;

    check-cast v0, Lk3/e;

    iput-object v0, p0, Lo3/o;->j:Lk3/e;

    invoke-virtual {v0}, Lk3/e;->e()Lk3/c;

    move-result-object v2

    iput-object v2, p0, Lo3/o;->k:Lk3/c;

    invoke-virtual {v0}, Lk3/e;->e()Lk3/c;

    move-result-object v2

    iput-object v2, p0, Lo3/o;->l:Lk3/c;

    invoke-virtual {v0}, Lk3/e;->e()Lk3/c;

    move-result-object v0

    iput-object v0, p0, Lo3/o;->m:Lk3/c;

    sget-object v0, Lo3/z;->a:Lo3/z;

    iput-object v0, p0, Lo3/o;->n:Lo3/z;

    new-instance v0, Lo3/A;

    invoke-direct {v0}, Lo3/A;-><init>()V

    const/4 v2, 0x7

    const/high16 v3, 0x1000000

    invoke-virtual {v0, v2, v3}, Lo3/A;->c(II)V

    iput-object v0, p0, Lo3/o;->s:Lo3/A;

    sget-object v0, Lo3/o;->C:Lo3/A;

    iput-object v0, p0, Lo3/o;->t:Lo3/A;

    invoke-virtual {v0}, Lo3/A;->a()I

    move-result v0

    int-to-long v2, v0

    iput-wide v2, p0, Lo3/o;->x:J

    iget-object v0, p1, Lo3/g;->b:Ljava/lang/Object;

    check-cast v0, Ljava/net/Socket;

    if-eqz v0, :cond_2

    iput-object v0, p0, Lo3/o;->y:Ljava/net/Socket;

    new-instance v0, Lo3/x;

    iget-object v2, p1, Lo3/g;->e:Ljava/lang/Object;

    check-cast v2, Lu3/C;

    if-eqz v2, :cond_1

    invoke-direct {v0, v2}, Lo3/x;-><init>(Lu3/C;)V

    iput-object v0, p0, Lo3/o;->z:Lo3/x;

    new-instance v0, LV1/Y1;

    new-instance v2, Lo3/s;

    iget-object p1, p1, Lo3/g;->d:Ljava/lang/Object;

    check-cast p1, Lu3/D;

    if-eqz p1, :cond_0

    invoke-direct {v2, p1}, Lo3/s;-><init>(Lu3/D;)V

    invoke-direct {v0, p0, v2}, LV1/Y1;-><init>(Lo3/o;Lo3/s;)V

    iput-object v0, p0, Lo3/o;->A:LV1/Y1;

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lo3/o;->B:Ljava/util/LinkedHashSet;

    return-void

    :cond_0
    const-string p1, "source"

    invoke-static {p1}, LE2/l;->i(Ljava/lang/String;)V

    throw v1

    :cond_1
    const-string p1, "sink"

    invoke-static {p1}, LE2/l;->i(Ljava/lang/String;)V

    throw v1

    :cond_2
    const-string p1, "socket"

    invoke-static {p1}, LE2/l;->i(Ljava/lang/String;)V

    throw v1

    :cond_3
    const-string p1, "connectionName"

    invoke-static {p1}, LE2/l;->i(Ljava/lang/String;)V

    throw v1
.end method


# virtual methods
.method public final b(IILjava/io/IOException;)V
    .locals 3

    const-string v0, "connectionCode"

    invoke-static {p1, v0}, LB/j;->s(ILjava/lang/String;)V

    const-string v0, "streamCode"

    invoke-static {p2, v0}, LB/j;->s(ILjava/lang/String;)V

    sget-object v0, Li3/b;->a:[B

    :try_start_0
    invoke-virtual {p0, p1}, Lo3/o;->i(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    monitor-enter p0

    :try_start_1
    iget-object p1, p0, Lo3/o;->e:Ljava/util/LinkedHashMap;

    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    iget-object p1, p0, Lo3/o;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {p1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object p1

    new-array v1, v0, [Lo3/w;

    invoke-interface {p1, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    iget-object v1, p0, Lo3/o;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    const/4 p1, 0x0

    :goto_0
    monitor-exit p0

    check-cast p1, [Lo3/w;

    if-eqz p1, :cond_1

    array-length v1, p1

    :goto_1
    if-ge v0, v1, :cond_1

    aget-object v2, p1, v0

    :try_start_2
    invoke-virtual {v2, p3, p2}, Lo3/w;->c(Ljava/io/IOException;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    :try_start_3
    iget-object p1, p0, Lo3/o;->z:Lo3/x;

    invoke-virtual {p1}, Lo3/x;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    :try_start_4
    iget-object p1, p0, Lo3/o;->y:Ljava/net/Socket;

    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    :catch_3
    iget-object p1, p0, Lo3/o;->k:Lk3/c;

    invoke-virtual {p1}, Lk3/c;->e()V

    iget-object p1, p0, Lo3/o;->l:Lk3/c;

    invoke-virtual {p1}, Lk3/c;->e()V

    iget-object p1, p0, Lo3/o;->m:Lk3/c;

    invoke-virtual {p1}, Lk3/c;->e()V

    return-void

    :goto_2
    monitor-exit p0

    throw p1
.end method

.method public final declared-synchronized c(I)Lo3/w;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lo3/o;->e:Ljava/util/LinkedHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo3/w;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final close()V
    .locals 3

    const/16 v0, 0x9

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {p0, v2, v0, v1}, Lo3/o;->b(IILjava/io/IOException;)V

    return-void
.end method

.method public final declared-synchronized f(I)Lo3/w;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lo3/o;->e:Ljava/util/LinkedHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo3/w;

    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final flush()V
    .locals 1

    iget-object v0, p0, Lo3/o;->z:Lo3/x;

    invoke-virtual {v0}, Lo3/x;->flush()V

    return-void
.end method

.method public final i(I)V
    .locals 4

    const-string v0, "statusCode"

    invoke-static {p1, v0}, LB/j;->s(ILjava/lang/String;)V

    iget-object v0, p0, Lo3/o;->z:Lo3/x;

    monitor-enter v0

    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-boolean v1, p0, Lo3/o;->i:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v1, :cond_0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    :try_start_3
    iput-boolean v1, p0, Lo3/o;->i:Z

    iget v1, p0, Lo3/o;->g:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    monitor-exit p0

    iget-object v2, p0, Lo3/o;->z:Lo3/x;

    sget-object v3, Li3/b;->a:[B

    invoke-virtual {v2, v3, v1, p1}, Lo3/x;->i([BII)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit v0

    return-void

    :catchall_1
    move-exception p1

    :try_start_5
    monitor-exit p0

    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_0
    monitor-exit v0

    throw p1
.end method

.method public final declared-synchronized j(J)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-wide v0, p0, Lo3/o;->u:J

    add-long/2addr v0, p1

    iput-wide v0, p0, Lo3/o;->u:J

    iget-wide p1, p0, Lo3/o;->v:J

    sub-long/2addr v0, p1

    iget-object p1, p0, Lo3/o;->s:Lo3/A;

    invoke-virtual {p1}, Lo3/A;->a()I

    move-result p1

    div-int/lit8 p1, p1, 0x2

    int-to-long p1, p1

    cmp-long p1, v0, p1

    if-ltz p1, :cond_0

    const/4 p1, 0x0

    invoke-virtual {p0, p1, v0, v1}, Lo3/o;->u(IJ)V

    iget-wide p1, p0, Lo3/o;->v:J

    add-long/2addr p1, v0

    iput-wide p1, p0, Lo3/o;->v:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final k(IZLu3/h;J)V
    .locals 8

    const-wide/16 v0, 0x0

    cmp-long v2, p4, v0

    const/4 v3, 0x0

    if-nez v2, :cond_0

    iget-object p4, p0, Lo3/o;->z:Lo3/x;

    invoke-virtual {p4, p2, p1, p3, v3}, Lo3/x;->c(ZILu3/h;I)V

    return-void

    :cond_0
    :goto_0
    cmp-long v2, p4, v0

    if-lez v2, :cond_4

    monitor-enter p0

    :goto_1
    :try_start_0
    iget-wide v4, p0, Lo3/o;->w:J

    iget-wide v6, p0, Lo3/o;->x:J

    cmp-long v2, v4, v6

    if-ltz v2, :cond_2

    iget-object v2, p0, Lo3/o;->e:Ljava/util/LinkedHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Ljava/lang/Object;->wait()V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/io/IOException;

    const-string p2, "stream closed"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    sub-long/2addr v6, v4

    :try_start_1
    invoke-static {p4, p5, v6, v7}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v4

    long-to-int v2, v4

    iget-object v4, p0, Lo3/o;->z:Lo3/x;

    iget v4, v4, Lo3/x;->f:I

    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    move-result v2

    iget-wide v4, p0, Lo3/o;->w:J

    int-to-long v6, v2

    add-long/2addr v4, v6

    iput-wide v4, p0, Lo3/o;->w:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    sub-long/2addr p4, v6

    iget-object v4, p0, Lo3/o;->z:Lo3/x;

    if-eqz p2, :cond_3

    cmp-long v5, p4, v0

    if-nez v5, :cond_3

    const/4 v5, 0x1

    goto :goto_2

    :cond_3
    move v5, v3

    :goto_2
    invoke-virtual {v4, v5, p1, p3, v2}, Lo3/x;->c(ZILu3/h;I)V

    goto :goto_0

    :catch_0
    :try_start_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    new-instance p1, Ljava/io/InterruptedIOException;

    invoke-direct {p1}, Ljava/io/InterruptedIOException;-><init>()V

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_3
    monitor-exit p0

    throw p1

    :cond_4
    return-void
.end method

.method public final n(II)V
    .locals 8

    const-string v0, "errorCode"

    invoke-static {p2, v0}, LB/j;->s(ILjava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lo3/o;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x5b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "] writeSynReset"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v0, Lo3/k;

    const/4 v7, 0x2

    move-object v2, v0

    move-object v4, p0

    move v5, p1

    move v6, p2

    invoke-direct/range {v2 .. v7}, Lo3/k;-><init>(Ljava/lang/String;Lo3/o;III)V

    iget-object p1, p0, Lo3/o;->k:Lk3/c;

    const-wide/16 v1, 0x0

    invoke-virtual {p1, v0, v1, v2}, Lk3/c;->c(Lk3/a;J)V

    return-void
.end method

.method public final u(IJ)V
    .locals 8

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lo3/o;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x5b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "] windowUpdate"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v0, Lo3/n;

    move-object v2, v0

    move-object v4, p0

    move v5, p1

    move-wide v6, p2

    invoke-direct/range {v2 .. v7}, Lo3/n;-><init>(Ljava/lang/String;Lo3/o;IJ)V

    iget-object p1, p0, Lo3/o;->k:Lk3/c;

    const-wide/16 p2, 0x0

    invoke-virtual {p1, v0, p2, p3}, Lk3/c;->c(Lk3/a;J)V

    return-void
.end method
