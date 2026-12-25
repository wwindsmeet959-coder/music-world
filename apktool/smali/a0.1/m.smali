.class public final synthetic La0/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE2/h;


# virtual methods
.method public final a()Lq2/e;
    .locals 1

    sget-object v0, La0/i;->f:La0/i;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, La0/m;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    instance-of v0, p1, LE2/h;

    if-eqz v0, :cond_0

    check-cast p1, LE2/h;

    invoke-interface {p1}, LE2/h;->a()Lq2/e;

    move-result-object p1

    sget-object v0, La0/i;->f:La0/i;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 1

    sget-object v0, La0/i;->f:La0/i;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
