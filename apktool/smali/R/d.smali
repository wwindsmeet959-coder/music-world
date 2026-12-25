.class public final LR/d;
.super LO/c;
.source "SourceFile"

# interfaces
.implements LJ/n0;


# static fields
.field public static final g:LR/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LR/d;

    sget-object v1, LO/m;->e:LO/m;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LO/c;-><init>(LO/m;I)V

    sput-object v0, LR/d;->g:LR/d;

    return-void
.end method


# virtual methods
.method public final bridge containsKey(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LJ/p0;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, LJ/p0;

    invoke-super {p0, p1}, LO/c;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final bridge containsValue(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LJ/a1;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, LJ/a1;

    invoke-super {p0, p1}, Lr2/e;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final bridge get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, LJ/p0;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    check-cast p1, LJ/p0;

    invoke-super {p0, p1}, LO/c;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJ/a1;

    return-object p1
.end method

.method public final bridge getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, LJ/p0;

    if-nez v0, :cond_0

    return-object p2

    :cond_0
    check-cast p1, LJ/p0;

    check-cast p2, LJ/a1;

    invoke-super {p0, p1, p2}, Ljava/util/Map;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJ/a1;

    return-object p1
.end method
