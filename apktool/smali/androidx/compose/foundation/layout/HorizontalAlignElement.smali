.class public final Landroidx/compose/foundation/layout/HorizontalAlignElement;
.super Lu0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu0/S;"
    }
.end annotation


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, Landroidx/compose/foundation/layout/HorizontalAlignElement;

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/compose/foundation/layout/HorizontalAlignElement;

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    const/4 p1, 0x0

    return p1

    :cond_2
    sget-object p1, LV/b;->q:LV/g;

    invoke-virtual {p1, p1}, LV/g;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final f()LV/p;
    .locals 2

    new-instance v0, Lt/Q;

    invoke-direct {v0}, LV/p;-><init>()V

    sget-object v1, LV/b;->q:LV/g;

    iput-object v1, v0, Lt/Q;->q:LV/g;

    return-object v0
.end method

.method public final g(LV/p;)V
    .locals 1

    check-cast p1, Lt/Q;

    sget-object v0, LV/b;->q:LV/g;

    iput-object v0, p1, Lt/Q;->q:LV/g;

    return-void
.end method

.method public final hashCode()I
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    return v0
.end method
