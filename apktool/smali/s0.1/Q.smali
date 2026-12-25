.class public abstract Ls0/Q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public d:I

.field public e:I

.field public f:J

.field public g:J

.field public h:J


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    invoke-static {v0, v0}, Lp3/d;->f(II)J

    move-result-wide v0

    iput-wide v0, p0, Ls0/Q;->f:J

    sget-wide v0, Ls0/T;->a:J

    iput-wide v0, p0, Ls0/Q;->g:J

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Ls0/Q;->h:J

    return-void
.end method


# virtual methods
.method public j()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public m0()I
    .locals 4

    iget-wide v0, p0, Ls0/Q;->f:J

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    long-to-int v0, v0

    return v0
.end method

.method public n0()I
    .locals 3

    iget-wide v0, p0, Ls0/Q;->f:J

    const/16 v2, 0x20

    shr-long/2addr v0, v2

    long-to-int v0, v0

    return v0
.end method

.method public final p0()V
    .locals 9

    iget-wide v0, p0, Ls0/Q;->f:J

    const/16 v2, 0x20

    shr-long/2addr v0, v2

    long-to-int v0, v0

    iget-wide v3, p0, Ls0/Q;->g:J

    invoke-static {v3, v4}, LP0/a;->j(J)I

    move-result v1

    iget-wide v3, p0, Ls0/Q;->g:J

    invoke-static {v3, v4}, LP0/a;->h(J)I

    move-result v3

    invoke-static {v0, v1, v3}, LE1/b;->C(III)I

    move-result v0

    iput v0, p0, Ls0/Q;->d:I

    iget-wide v0, p0, Ls0/Q;->f:J

    const-wide v3, 0xffffffffL

    and-long/2addr v0, v3

    long-to-int v0, v0

    iget-wide v5, p0, Ls0/Q;->g:J

    invoke-static {v5, v6}, LP0/a;->i(J)I

    move-result v1

    iget-wide v5, p0, Ls0/Q;->g:J

    invoke-static {v5, v6}, LP0/a;->g(J)I

    move-result v5

    invoke-static {v0, v1, v5}, LE1/b;->C(III)I

    move-result v0

    iput v0, p0, Ls0/Q;->e:I

    iget v1, p0, Ls0/Q;->d:I

    iget-wide v5, p0, Ls0/Q;->f:J

    shr-long v7, v5, v2

    long-to-int v2, v7

    sub-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x2

    and-long v2, v5, v3

    long-to-int v2, v2

    sub-int/2addr v0, v2

    div-int/lit8 v0, v0, 0x2

    invoke-static {v1, v0}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v0

    iput-wide v0, p0, Ls0/Q;->h:J

    return-void
.end method

.method public abstract q0(JFLD2/c;)V
.end method

.method public final t0(J)V
    .locals 2

    iget-wide v0, p0, Ls0/Q;->f:J

    invoke-static {v0, v1, p1, p2}, LP0/j;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iput-wide p1, p0, Ls0/Q;->f:J

    invoke-virtual {p0}, Ls0/Q;->p0()V

    :cond_0
    return-void
.end method

.method public final w0(J)V
    .locals 2

    iget-wide v0, p0, Ls0/Q;->g:J

    invoke-static {v0, v1, p1, p2}, LP0/a;->b(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iput-wide p1, p0, Ls0/Q;->g:J

    invoke-virtual {p0}, Ls0/Q;->p0()V

    :cond_0
    return-void
.end method
