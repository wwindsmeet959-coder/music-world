.class public final LB0/c;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/m0;


# instance fields
.field public q:Z

.field public r:LD2/c;


# virtual methods
.method public final B(LB0/i;)V
    .locals 1

    iget-object v0, p0, LB0/c;->r:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final g0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j0()Z
    .locals 1

    iget-boolean v0, p0, LB0/c;->q:Z

    return v0
.end method
