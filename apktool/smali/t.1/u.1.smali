.class public abstract Lt/u;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lt/w;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lt/w;

    sget-object v1, Lt/i;->c:Lt/c;

    sget-object v2, LV/b;->p:LV/g;

    invoke-direct {v0, v1, v2}, Lt/w;-><init>(Lt/g;LV/g;)V

    sput-object v0, Lt/u;->a:Lt/w;

    return-void
.end method

.method public static final a(Lt/g;LV/g;LJ/p;I)Lt/w;
    .locals 5

    sget-object v0, Lt/i;->c:Lt/c;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v0, LV/b;->p:LV/g;

    invoke-virtual {p1, v0}, LV/g;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const p0, 0x149ef7e8

    invoke-virtual {p2, p0}, LJ/p;->V(I)V

    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    sget-object p0, Lt/u;->a:Lt/w;

    goto :goto_2

    :cond_0
    const v0, 0x149fca3f

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    and-int/lit8 v0, p3, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v2, 0x1

    const/4 v3, 0x4

    if-le v0, v3, :cond_1

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    and-int/lit8 v0, p3, 0x6

    if-ne v0, v3, :cond_3

    :cond_2
    move v0, v2

    goto :goto_0

    :cond_3
    move v0, v1

    :goto_0
    and-int/lit8 v3, p3, 0x70

    xor-int/lit8 v3, v3, 0x30

    const/16 v4, 0x20

    if-le v3, v4, :cond_4

    invoke-virtual {p2, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    :cond_4
    and-int/lit8 p3, p3, 0x30

    if-ne p3, v4, :cond_5

    goto :goto_1

    :cond_5
    move v2, v1

    :cond_6
    :goto_1
    or-int p3, v0, v2

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p3, :cond_7

    sget-object p3, LJ/l;->a:LJ/W;

    if-ne v0, p3, :cond_8

    :cond_7
    new-instance v0, Lt/w;

    invoke-direct {v0, p0, p1}, Lt/w;-><init>(Lt/g;LV/g;)V

    invoke-virtual {p2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_8
    move-object p0, v0

    check-cast p0, Lt/w;

    invoke-virtual {p2, v1}, LJ/p;->q(Z)V

    :goto_2
    return-object p0
.end method

.method public static final b(ZIII)J
    .locals 2

    const/4 v0, 0x0

    if-nez p0, :cond_0

    invoke-static {v0, p3, p1, p2}, Lp3/l;->d(IIII)J

    move-result-wide p0

    goto :goto_3

    :cond_0
    const p0, 0x3fffe

    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    move-result p1

    const v1, 0x7fffffff

    if-ne p2, v1, :cond_1

    move p0, v1

    goto :goto_0

    :cond_1
    invoke-static {p2, p0}, Ljava/lang/Math;->min(II)I

    move-result p0

    :goto_0
    if-ne p0, v1, :cond_2

    move p2, p1

    goto :goto_1

    :cond_2
    move p2, p0

    :goto_1
    invoke-static {p2}, Lp3/l;->o(I)I

    move-result p2

    if-ne p3, v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result v1

    :goto_2
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result p2

    invoke-static {p2, v1, p1, p0}, Lp3/l;->d(IIII)J

    move-result-wide p0

    :goto_3
    return-wide p0
.end method
