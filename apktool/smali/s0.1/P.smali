.class public abstract Ls0/P;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z


# direct methods
.method public static final a(Ls0/P;Ls0/Q;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, Lu0/T;

    if-eqz v0, :cond_0

    check-cast p1, Lu0/T;

    iget-boolean p0, p0, Ls0/P;->a:Z

    invoke-interface {p1, p0}, Lu0/T;->X(Z)V

    :cond_0
    return-void
.end method

.method public static d(Ls0/P;Ls0/Q;II)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, p3}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide p2

    invoke-static {p0, p1}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v0, p1, Ls0/Q;->h:J

    invoke-static {p2, p3, v0, v1}, LP0/h;->c(JJ)J

    move-result-wide p2

    const/4 p0, 0x0

    const/4 v0, 0x0

    invoke-virtual {p1, p2, p3, v0, p0}, Ls0/Q;->q0(JFLD2/c;)V

    return-void
.end method

.method public static e(Ls0/P;Ls0/Q;J)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, p1}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v0, p1, Ls0/Q;->h:J

    invoke-static {p2, p3, v0, v1}, LP0/h;->c(JJ)J

    move-result-wide p2

    const/4 p0, 0x0

    const/4 v0, 0x0

    invoke-virtual {p1, p2, p3, v0, p0}, Ls0/Q;->q0(JFLD2/c;)V

    return-void
.end method

.method public static f(Ls0/P;Ls0/Q;II)V
    .locals 6

    invoke-static {p2, p3}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide p2

    invoke-virtual {p0}, Ls0/P;->b()LP0/k;

    move-result-object v0

    sget-object v1, LP0/k;->d:LP0/k;

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eq v0, v1, :cond_1

    invoke-virtual {p0}, Ls0/P;->c()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ls0/P;->c()I

    move-result v0

    iget v1, p1, Ls0/Q;->d:I

    sub-int/2addr v0, v1

    const/16 v1, 0x20

    shr-long v4, p2, v1

    long-to-int v1, v4

    sub-int/2addr v0, v1

    const-wide v4, 0xffffffffL

    and-long/2addr p2, v4

    long-to-int p2, p2

    invoke-static {v0, p2}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide p2

    invoke-static {p0, p1}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v0, p1, Ls0/Q;->h:J

    invoke-static {p2, p3, v0, v1}, LP0/h;->c(JJ)J

    move-result-wide p2

    invoke-virtual {p1, p2, p3, v2, v3}, Ls0/Q;->q0(JFLD2/c;)V

    goto :goto_1

    :cond_1
    :goto_0
    invoke-static {p0, p1}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v0, p1, Ls0/Q;->h:J

    invoke-static {p2, p3, v0, v1}, LP0/h;->c(JJ)J

    move-result-wide p2

    invoke-virtual {p1, p2, p3, v2, v3}, Ls0/Q;->q0(JFLD2/c;)V

    :goto_1
    return-void
.end method

.method public static g(Ls0/P;Ls0/Q;II)V
    .locals 6

    sget v0, Ls0/T;->b:I

    sget-object v0, Ls0/S;->f:Ls0/S;

    invoke-static {p2, p3}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide p2

    invoke-virtual {p0}, Ls0/P;->b()LP0/k;

    move-result-object v1

    sget-object v2, LP0/k;->d:LP0/k;

    const/4 v3, 0x0

    if-eq v1, v2, :cond_1

    invoke-virtual {p0}, Ls0/P;->c()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ls0/P;->c()I

    move-result v1

    iget v2, p1, Ls0/Q;->d:I

    sub-int/2addr v1, v2

    const/16 v2, 0x20

    shr-long v4, p2, v2

    long-to-int v2, v4

    sub-int/2addr v1, v2

    const-wide v4, 0xffffffffL

    and-long/2addr p2, v4

    long-to-int p2, p2

    invoke-static {v1, p2}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide p2

    invoke-static {p0, p1}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v1, p1, Ls0/Q;->h:J

    invoke-static {p2, p3, v1, v2}, LP0/h;->c(JJ)J

    move-result-wide p2

    invoke-virtual {p1, p2, p3, v3, v0}, Ls0/Q;->q0(JFLD2/c;)V

    goto :goto_1

    :cond_1
    :goto_0
    invoke-static {p0, p1}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v1, p1, Ls0/Q;->h:J

    invoke-static {p2, p3, v1, v2}, LP0/h;->c(JJ)J

    move-result-wide p2

    invoke-virtual {p1, p2, p3, v3, v0}, Ls0/Q;->q0(JFLD2/c;)V

    :goto_1
    return-void
.end method

.method public static h(Ls0/P;Ls0/Q;LD2/c;)V
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-static {v0, v0}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v0

    invoke-static {p0, p1}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v2, p1, Ls0/Q;->h:J

    invoke-static {v0, v1, v2, v3}, LP0/h;->c(JJ)J

    move-result-wide v0

    const/4 p0, 0x0

    invoke-virtual {p1, v0, v1, p0, p2}, Ls0/Q;->q0(JFLD2/c;)V

    return-void
.end method


# virtual methods
.method public abstract b()LP0/k;
.end method

.method public abstract c()I
.end method
