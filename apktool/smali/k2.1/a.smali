.class public abstract Lk2/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk2/a$a;,
        Lk2/a$b;
    }
.end annotation


# direct methods
.method public static a(Lc/l;Landroidx/lifecycle/V;)Landroidx/lifecycle/V;
    .locals 5

    const-class v0, Lk2/a$a;

    invoke-static {p0, v0}, Lf2/a;->a(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk2/a$a;

    check-cast v0, LT1/g;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v2, "V1.S2"

    filled-new-array {v2, v1}, [Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-static {v3, v1, v2}, LZ1/E0;->h(I[Ljava/lang/Object;LZ1/b0;)LZ1/E0;

    move-result-object v1

    new-instance v2, Lo2/b;

    invoke-direct {v2, v1}, Lo2/b;-><init>(LZ1/E0;)V

    new-instance v1, LI0/h;

    iget-object v3, v0, LT1/g;->b:LT1/i;

    iget-object v0, v0, LT1/g;->a:LT1/l;

    const/16 v4, 0x9

    invoke-direct {v1, v0, v3, v4}, LI0/h;-><init>(LT1/l;LT1/i;I)V

    invoke-static {v2, v1}, Lk2/b;->a(Ljava/util/Map;Lj2/d;)Lk2/a$b;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lk2/a$b;->a(Lc/l;Landroidx/lifecycle/V;)Landroidx/lifecycle/V;

    move-result-object p0

    return-object p0
.end method
