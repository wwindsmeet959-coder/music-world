.class public final Lt/Q;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/i0;


# instance fields
.field public q:LV/g;


# virtual methods
.method public final m0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    iget-object v0, p0, Lt/Q;->q:LV/g;

    new-instance v1, Lt/y;

    invoke-direct {v1, v0}, Lt/y;-><init>(LV/g;)V

    iput-object v1, p1, Lt/c0;->c:Lt/b;

    return-object p1
.end method
