.class public final Lp/J;
.super LV/p;
.source "SourceFile"


# instance fields
.field public q:Ls/i;

.field public r:Ls/d;


# virtual methods
.method public final I0(Ls/i;Ls/h;)V
    .locals 4

    iget-boolean v0, p0, LV/p;->p:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v0

    check-cast v0, LV2/c;

    sget-object v1, LQ2/t;->e:LQ2/t;

    iget-object v0, v0, LV2/c;->d:Lu2/i;

    invoke-interface {v0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    check-cast v0, LQ2/X;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v2, LA/w;

    const/16 v3, 0x18

    invoke-direct {v2, p1, p2, v3}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v0, v2}, LQ2/X;->i(LD2/c;)LQ2/G;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v2

    new-instance v3, Lp/I;

    invoke-direct {v3, p1, p2, v0, v1}, Lp/I;-><init>(Ls/i;Ls/h;LQ2/G;Lu2/d;)V

    const/4 p1, 0x3

    invoke-static {v2, v1, v1, v3, p1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_1

    :cond_1
    invoke-virtual {p1, p2}, Ls/i;->b(Ls/h;)V

    :goto_1
    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
