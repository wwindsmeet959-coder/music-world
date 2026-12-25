.class public final Lt0/a;
.super Ld1/r;
.source "SourceFile"


# instance fields
.field public a:Lt0/e;


# virtual methods
.method public final e(Lt0/g;)Z
    .locals 1

    iget-object v0, p0, Lt0/a;->a:Lt0/e;

    invoke-interface {v0}, Lt0/e;->getKey()Lt0/g;

    move-result-object v0

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final i(Lt0/g;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lt0/a;->a:Lt0/e;

    invoke-interface {v0}, Lt0/e;->getKey()Lt0/g;

    move-result-object v0

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lt0/a;->a:Lt0/e;

    invoke-interface {p1}, Lt0/e;->getValue()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    const-string p1, "Check failed."

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method
