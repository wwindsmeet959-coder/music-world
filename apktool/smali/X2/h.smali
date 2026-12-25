.class public abstract LX2/h;
.super LQ2/N;
.source "SourceFile"


# instance fields
.field public f:LX2/c;


# virtual methods
.method public final R(Lu2/i;Ljava/lang/Runnable;)V
    .locals 2

    iget-object p1, p0, LX2/h;->f:LX2/c;

    const/4 v0, 0x0

    const/4 v1, 0x6

    invoke-static {p1, p2, v0, v1}, LX2/c;->f(LX2/c;Ljava/lang/Runnable;ZI)V

    return-void
.end method

.method public final S(Lu2/i;Ljava/lang/Runnable;)V
    .locals 2

    iget-object p1, p0, LX2/h;->f:LX2/c;

    const/4 v0, 0x1

    const/4 v1, 0x2

    invoke-static {p1, p2, v0, v1}, LX2/c;->f(LX2/c;Ljava/lang/Runnable;ZI)V

    return-void
.end method
