.class public final synthetic Lv0/n;
.super LE2/o;
.source "SourceFile"

# interfaces
.implements LL2/c;


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lv0/n;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final d()LL2/a;
    .locals 1

    sget-object v0, LE2/x;->a:LE2/y;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0
.end method

.method public final get()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LE2/d;->e:Ljava/lang/Object;

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getLayoutDirection()LP0/k;

    move-result-object v0

    return-object v0
.end method
