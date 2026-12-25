.class public final Lp/H;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/l;
.implements La0/n;


# virtual methods
.method public final z(La0/k;)V
    .locals 2

    sget-object v0, Lv0/f0;->k:LJ/Y0;

    invoke-static {p0, v0}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll0/b;

    check-cast v0, Ll0/c;

    iget-object v0, v0, Ll0/c;->a:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll0/a;

    iget v0, v0, Ll0/a;->a:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    xor-int/2addr v0, v1

    invoke-interface {p1, v0}, La0/k;->b(Z)V

    return-void
.end method
