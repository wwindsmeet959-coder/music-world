.class public abstract LQ2/M;
.super LQ2/s;
.source "SourceFile"


# static fields
.field public static final synthetic i:I


# instance fields
.field public f:J

.field public g:Z

.field public h:Lr2/j;


# virtual methods
.method public final V(Z)V
    .locals 4

    iget-wide v0, p0, LQ2/M;->f:J

    if-eqz p1, :cond_0

    const-wide v2, 0x100000000L

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x1

    :goto_0
    sub-long/2addr v0, v2

    iput-wide v0, p0, LQ2/M;->f:J

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-lez p1, :cond_1

    return-void

    :cond_1
    iget-boolean p1, p0, LQ2/M;->g:Z

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LQ2/M;->shutdown()V

    :cond_2
    return-void
.end method

.method public final W(LQ2/E;)V
    .locals 1

    iget-object v0, p0, LQ2/M;->h:Lr2/j;

    if-nez v0, :cond_0

    new-instance v0, Lr2/j;

    invoke-direct {v0}, Lr2/j;-><init>()V

    iput-object v0, p0, LQ2/M;->h:Lr2/j;

    :cond_0
    invoke-virtual {v0, p1}, Lr2/j;->addLast(Ljava/lang/Object;)V

    return-void
.end method

.method public abstract X()Ljava/lang/Thread;
.end method

.method public final Y(Z)V
    .locals 4

    iget-wide v0, p0, LQ2/M;->f:J

    if-eqz p1, :cond_0

    const-wide v2, 0x100000000L

    goto :goto_0

    :cond_0
    const-wide/16 v2, 0x1

    :goto_0
    add-long/2addr v2, v0

    iput-wide v2, p0, LQ2/M;->f:J

    if-nez p1, :cond_1

    const/4 p1, 0x1

    iput-boolean p1, p0, LQ2/M;->g:Z

    :cond_1
    return-void
.end method

.method public final Z()Z
    .locals 4

    iget-wide v0, p0, LQ2/M;->f:J

    const-wide v2, 0x100000000L

    cmp-long v0, v0, v2

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public abstract a0()J
.end method

.method public final b0()Z
    .locals 3

    iget-object v0, p0, LQ2/M;->h:Lr2/j;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {v0}, Lr2/j;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lr2/j;->removeFirst()Ljava/lang/Object;

    move-result-object v0

    :goto_0
    check-cast v0, LQ2/E;

    if-nez v0, :cond_2

    return v1

    :cond_2
    invoke-virtual {v0}, LQ2/E;->run()V

    const/4 v0, 0x1

    return v0
.end method

.method public c0(JLQ2/J;)V
    .locals 1

    sget-object v0, LQ2/z;->m:LQ2/z;

    invoke-virtual {v0, p1, p2, p3}, LQ2/L;->h0(JLQ2/J;)V

    return-void
.end method

.method public abstract shutdown()V
.end method
