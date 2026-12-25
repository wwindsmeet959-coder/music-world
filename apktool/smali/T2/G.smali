.class public final LT2/G;
.super LU2/d;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:LQ2/h;


# virtual methods
.method public final a(LU2/b;)Z
    .locals 4

    check-cast p1, LT2/E;

    iget-wide v0, p0, LT2/G;->a:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-wide v0, p1, LT2/E;->l:J

    iget-wide v2, p1, LT2/E;->m:J

    cmp-long v2, v0, v2

    if-gez v2, :cond_1

    iput-wide v0, p1, LT2/E;->m:J

    :cond_1
    iput-wide v0, p0, LT2/G;->a:J

    const/4 p1, 0x1

    :goto_0
    return p1
.end method

.method public final b(LU2/b;)[Lu2/d;
    .locals 4

    check-cast p1, LT2/E;

    iget-wide v0, p0, LT2/G;->a:J

    const-wide/16 v2, -0x1

    iput-wide v2, p0, LT2/G;->a:J

    const/4 v2, 0x0

    iput-object v2, p0, LT2/G;->b:LQ2/h;

    invoke-virtual {p1, v0, v1}, LT2/E;->u(J)[Lu2/d;

    move-result-object p1

    return-object p1
.end method
