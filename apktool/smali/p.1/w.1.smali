.class public final Lp/w;
.super Lp/j;
.source "SourceFile"


# virtual methods
.method public final M0(Lo0/C;Lp/i;)Ljava/lang/Object;
    .locals 7

    new-instance v2, Lp/v;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {v2, p0, v0, v1}, Lp/v;-><init>(Lp/j;Lu2/d;I)V

    new-instance v3, LA/J;

    const/16 v0, 0x16

    invoke-direct {v3, v0, p0}, LA/J;-><init>(ILjava/lang/Object;)V

    sget-object v0, Lr/V0;->a:Lr/O;

    new-instance v4, Lr/W;

    invoke-direct {v4, p1}, Lr/W;-><init>(LP0/b;)V

    new-instance v6, Lr/F0;

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lr/F0;-><init>(Lo0/C;LD2/f;LD2/c;Lr/W;Lu2/d;)V

    invoke-static {v6, p2}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    sget-object v0, Lq2/y;->a:Lq2/y;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-ne p1, p2, :cond_1

    move-object v0, p1

    :cond_1
    return-object v0
.end method
