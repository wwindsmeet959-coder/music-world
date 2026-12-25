.class public abstract Ly/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x19

    int-to-float v0, v0

    sput v0, Ly/f;->a:F

    const/high16 v1, 0x40000000    # 2.0f

    mul-float/2addr v0, v1

    const v1, 0x401a827a

    div-float/2addr v0, v1

    sput v0, Ly/f;->b:F

    return-void
.end method

.method public static final a(LC/n;LV/q;JLJ/p;I)V
    .locals 9

    const v0, 0x69deb1cb

    invoke-virtual {p4, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p5, 0x6

    const/4 v1, 0x4

    if-nez v0, :cond_2

    and-int/lit8 v0, p5, 0x8

    if-nez v0, :cond_0

    invoke-virtual {p4, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p4, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, p5

    goto :goto_2

    :cond_2
    move v0, p5

    :goto_2
    and-int/lit8 v2, p5, 0x30

    if-nez v2, :cond_4

    invoke-virtual {p4, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0x20

    goto :goto_3

    :cond_3
    const/16 v2, 0x10

    :goto_3
    or-int/2addr v0, v2

    :cond_4
    and-int/lit16 v2, p5, 0x180

    if-nez v2, :cond_5

    or-int/lit16 v0, v0, 0x80

    :cond_5
    and-int/lit16 v2, v0, 0x93

    const/16 v3, 0x92

    if-ne v2, v3, :cond_7

    invoke-virtual {p4}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {p4}, LJ/p;->Q()V

    :goto_4
    move-wide v6, p2

    goto :goto_a

    :cond_7
    :goto_5
    invoke-virtual {p4}, LJ/p;->S()V

    and-int/lit8 v2, p5, 0x1

    if-eqz v2, :cond_9

    invoke-virtual {p4}, LJ/p;->A()Z

    move-result v2

    if-eqz v2, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual {p4}, LJ/p;->Q()V

    and-int/lit16 v0, v0, -0x381

    goto :goto_7

    :cond_9
    :goto_6
    and-int/lit16 v0, v0, -0x381

    const-wide p2, 0x7fc000007fc00000L    # 2.247117487993712E307

    :goto_7
    invoke-virtual {p4}, LJ/p;->r()V

    and-int/lit8 v2, v0, 0xe

    if-eq v2, v1, :cond_b

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_a

    invoke-virtual {p4, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_8

    :cond_a
    const/4 v0, 0x0

    goto :goto_9

    :cond_b
    :goto_8
    const/4 v0, 0x1

    :goto_9
    invoke-virtual {p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_c

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v1, v0, :cond_d

    :cond_c
    new-instance v1, Ls0/A;

    const/16 v0, 0xa

    invoke-direct {v1, v0, p0}, Ls0/A;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p4, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v1, LD2/c;

    invoke-static {p1, v1}, LB0/j;->a(LV/q;LD2/c;)LV/q;

    move-result-object v0

    sget-object v1, LV/b;->e:LV/i;

    new-instance v3, Ly/a;

    invoke-direct {v3, p2, p3, v0}, Ly/a;-><init>(JLV/q;)V

    const v0, -0x628ed1fe

    invoke-static {v0, v3, p4}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    or-int/lit16 v2, v2, 0x1b0

    invoke-static {p0, v1, v0, p4, v2}, Lp3/d;->e(LC/n;LV/d;LR/a;LJ/p;I)V

    goto :goto_4

    :goto_a
    invoke-virtual {p4}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_e

    new-instance p3, Ly/b;

    move-object v3, p3

    move-object v4, p0

    move-object v5, p1

    move v8, p5

    invoke-direct/range {v3 .. v8}, Ly/b;-><init>(LC/n;LV/q;JI)V

    iput-object p3, p2, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static final b(IILJ/p;LV/q;)V
    .locals 3

    const v0, 0x29616e63

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    or-int/lit8 v2, p0, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v2, p0, 0x6

    if-nez v2, :cond_2

    invoke-virtual {p2, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    move v2, v1

    :goto_0
    or-int/2addr v2, p0

    goto :goto_1

    :cond_2
    move v2, p0

    :goto_1
    and-int/lit8 v2, v2, 0x3

    if-ne v2, v1, :cond_4

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_3

    :cond_4
    :goto_2
    if-eqz v0, :cond_5

    sget-object p3, LV/n;->a:LV/n;

    :cond_5
    sget v0, Ly/f;->b:F

    sget v1, Ly/f;->a:F

    invoke-static {p3, v0, v1}, Landroidx/compose/foundation/layout/a;->u(LV/q;FF)LV/q;

    move-result-object v0

    sget-object v1, Ly/e;->f:Ly/e;

    invoke-static {v0, v1}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v0

    invoke-static {p2, v0}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_3
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_6

    new-instance v0, Ly/c;

    invoke-direct {v0, p3, p0, p1}, Ly/c;-><init>(LV/q;II)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_6
    return-void
.end method
