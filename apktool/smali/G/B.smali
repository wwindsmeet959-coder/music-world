.class public abstract LG/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;

.field public static final b:LJ/z;

.field public static final c:LG/C;

.field public static final d:LG/C;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    sget-object v0, LG/g;->k:LG/g;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, LG/B;->a:LJ/Y0;

    sget-object v0, LG/g;->j:LG/g;

    sget-object v1, LJ/W;->i:LJ/W;

    new-instance v2, LJ/z;

    invoke-direct {v2, v1, v0}, LJ/z;-><init>(LJ/M0;LD2/a;)V

    sput-object v2, LG/B;->b:LJ/z;

    new-instance v0, LG/C;

    sget-wide v1, Lc0/u;->h:J

    const/4 v3, 0x1

    const/high16 v4, 0x7fc00000    # Float.NaN

    invoke-direct {v0, v3, v4, v1, v2}, LG/C;-><init>(ZFJ)V

    sput-object v0, LG/B;->c:LG/C;

    new-instance v0, LG/C;

    const/4 v3, 0x0

    invoke-direct {v0, v3, v4, v1, v2}, LG/C;-><init>(ZFJ)V

    sput-object v0, LG/B;->d:LG/C;

    return-void
.end method

.method public static final a(IILJ/p;Z)Lp/Z;
    .locals 5

    const/4 v0, 0x1

    and-int/2addr p1, v0

    if-eqz p1, :cond_0

    move p3, v0

    :cond_0
    sget-wide v1, Lc0/u;->h:J

    const p1, -0x4c54e819

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    sget-object p1, LG/B;->a:LJ/Y0;

    invoke-virtual {p2, p1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const/high16 v3, 0x7fc00000    # Float.NaN

    const/4 v4, 0x0

    if-eqz p1, :cond_6

    sget-object p1, LF/w;->a:Lo/m0;

    new-instance p1, Lc0/u;

    invoke-direct {p1, v1, v2}, Lc0/u;-><init>(J)V

    invoke-static {p1, p2}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object p1

    and-int/lit8 v1, p0, 0xe

    xor-int/lit8 v1, v1, 0x6

    const/4 v2, 0x4

    if-le v1, v2, :cond_1

    invoke-virtual {p2, p3}, LJ/p;->h(Z)Z

    move-result v1

    if-nez v1, :cond_3

    :cond_1
    and-int/lit8 p0, p0, 0x6

    if-ne p0, v2, :cond_2

    goto :goto_0

    :cond_2
    move v0, v4

    :cond_3
    :goto_0
    invoke-virtual {p2, v3}, LJ/p;->d(F)Z

    move-result p0

    or-int/2addr p0, v0

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p0, :cond_4

    sget-object p0, LJ/l;->a:LJ/W;

    if-ne v0, p0, :cond_5

    :cond_4
    new-instance v0, LF/f;

    invoke-direct {v0, p3, v3, p1}, LF/f;-><init>(ZFLJ/c0;)V

    invoke-virtual {p2, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    check-cast v0, LF/f;

    goto :goto_2

    :cond_6
    invoke-static {v3, v3}, LP0/e;->a(FF)Z

    move-result p0

    if-eqz p0, :cond_8

    invoke-static {v1, v2, v1, v2}, Lc0/u;->d(JJ)Z

    move-result p0

    if-eqz p0, :cond_8

    if-eqz p3, :cond_7

    sget-object p0, LG/B;->c:LG/C;

    :goto_1
    move-object v0, p0

    goto :goto_2

    :cond_7
    sget-object p0, LG/B;->d:LG/C;

    goto :goto_1

    :cond_8
    new-instance p0, LG/C;

    invoke-direct {p0, p3, v3, v1, v2}, LG/C;-><init>(ZFJ)V

    goto :goto_1

    :goto_2
    invoke-virtual {p2, v4}, LJ/p;->q(Z)V

    return-object v0
.end method
