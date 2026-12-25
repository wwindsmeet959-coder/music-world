.class public final LU2/j;
.super LU2/i;
.source "SourceFile"


# virtual methods
.method public final b(Lu2/i;ILS2/a;)LU2/g;
    .locals 2

    new-instance v0, LU2/j;

    iget-object v1, p0, LU2/i;->g:LT2/f;

    invoke-direct {v0, p2, p3, v1, p1}, LU2/i;-><init>(ILS2/a;LT2/f;Lu2/i;)V

    return-object v0
.end method

.method public final c()LT2/f;
    .locals 1

    iget-object v0, p0, LU2/i;->g:LT2/f;

    return-object v0
.end method

.method public final d(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LU2/i;->g:LT2/f;

    invoke-interface {v0, p1, p2}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
