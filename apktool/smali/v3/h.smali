.class public final Lv3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Lv3/g;

    iget-object p1, p1, Lv3/g;->a:Lu3/z;

    check-cast p2, Lv3/g;

    iget-object p2, p2, Lv3/g;->a:Lu3/z;

    invoke-static {p1, p2}, Ld1/L;->h(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    move-result p1

    return p1
.end method
