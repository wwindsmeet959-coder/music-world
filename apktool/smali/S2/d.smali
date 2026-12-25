.class public final synthetic LS2/d;
.super LE2/j;
.source "SourceFile"

# interfaces
.implements LD2/f;


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Throwable;

    check-cast p3, Lu2/i;

    iget-object p1, p0, LE2/d;->e:Ljava/lang/Object;

    check-cast p1, LS2/e;

    iget-object p1, p1, LS2/e;->e:LD2/c;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-static {p1, p2, p3}, LV2/a;->a(LD2/c;Ljava/lang/Object;Lu2/i;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
