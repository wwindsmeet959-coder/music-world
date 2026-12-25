.class public final Ls0/N;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/v;


# instance fields
.field public q:LD2/c;

.field public r:J


# virtual methods
.method public final v(J)V
    .locals 2

    iget-wide v0, p0, Ls0/N;->r:J

    invoke-static {v0, v1, p1, p2}, LP0/j;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ls0/N;->q:LD2/c;

    new-instance v1, LP0/j;

    invoke-direct {v1, p1, p2}, LP0/j;-><init>(J)V

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iput-wide p1, p0, Ls0/N;->r:J

    :cond_0
    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
