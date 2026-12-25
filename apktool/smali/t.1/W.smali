.class public final Lt/W;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/i0;


# instance fields
.field public q:F

.field public r:Z


# virtual methods
.method public final m0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, Lt/c0;

    if-eqz v0, :cond_0

    check-cast p1, Lt/c0;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    new-instance p1, Lt/c0;

    invoke-direct {p1}, Lt/c0;-><init>()V

    :cond_1
    iget v0, p0, Lt/W;->q:F

    iput v0, p1, Lt/c0;->a:F

    iget-boolean v0, p0, Lt/W;->r:Z

    iput-boolean v0, p1, Lt/c0;->b:Z

    return-object p1
.end method
