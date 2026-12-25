.class public LV2/r;
.super LQ2/a;
.source "SourceFile"

# interfaces
.implements Lw2/d;


# instance fields
.field public final g:Lu2/d;


# direct methods
.method public constructor <init>(Lu2/d;Lu2/i;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p2, v0}, LQ2/a;-><init>(Lu2/i;Z)V

    iput-object p1, p0, LV2/r;->g:Lu2/d;

    return-void
.end method


# virtual methods
.method public final P()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final getCallerFrame()Lw2/d;
    .locals 2

    iget-object v0, p0, LV2/r;->g:Lu2/d;

    instance-of v1, v0, Lw2/d;

    if-eqz v1, :cond_0

    check-cast v0, Lw2/d;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public o(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LV2/r;->g:Lu2/d;

    invoke-static {v0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v0

    invoke-static {p1}, LQ2/y;->s(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1, v0}, LV2/a;->j(Ljava/lang/Object;Lu2/d;)V

    return-void
.end method

.method public p(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LV2/r;->g:Lu2/d;

    invoke-static {p1}, LQ2/y;->s(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
