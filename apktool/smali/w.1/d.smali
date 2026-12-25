.class public final Lw/d;
.super LV/p;
.source "SourceFile"


# instance fields
.field public q:Lw/c;


# virtual methods
.method public final A0()V
    .locals 2

    iget-object v0, p0, Lw/d;->q:Lw/c;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lw/c;->a:LL/d;

    invoke-virtual {v1, p0}, LL/d;->n(Ljava/lang/Object;)Z

    :cond_0
    if-eqz v0, :cond_1

    iget-object v1, v0, Lw/c;->a:LL/d;

    invoke-virtual {v1, p0}, LL/d;->c(Ljava/lang/Object;)V

    :cond_1
    iput-object v0, p0, Lw/d;->q:Lw/c;

    return-void
.end method

.method public final B0()V
    .locals 2

    iget-object v0, p0, Lw/d;->q:Lw/c;

    if-eqz v0, :cond_0

    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, v0, Lw/c;->a:LL/d;

    invoke-virtual {v0, p0}, LL/d;->n(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
