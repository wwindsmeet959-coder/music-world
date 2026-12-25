.class public abstract Lu0/a0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ll/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Ll/E;->a:Ll/x;

    new-instance v0, Ll/x;

    invoke-direct {v0}, Ll/x;-><init>()V

    sput-object v0, Lu0/a0;->a:Ll/x;

    return-void
.end method

.method public static final a(LV/p;)V
    .locals 2

    iget-boolean v0, p0, LV/p;->p:Z

    if-eqz v0, :cond_0

    const/4 v0, -0x1

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Lu0/a0;->b(LV/p;II)V

    return-void

    :cond_0
    const-string p0, "autoInvalidateInsertedNode called on unattached node"

    invoke-static {p0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static final b(LV/p;II)V
    .locals 2

    instance-of v0, p0, Lu0/n;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Lu0/n;

    iget v1, v0, Lu0/n;->q:I

    and-int/2addr v1, p1

    invoke-static {p0, v1, p2}, Lu0/a0;->c(LV/p;II)V

    iget p0, v0, Lu0/n;->q:I

    not-int p0, p0

    and-int/2addr p0, p1

    iget-object p1, v0, Lu0/n;->r:LV/p;

    :goto_0
    if-eqz p1, :cond_1

    invoke-static {p1, p0, p2}, Lu0/a0;->b(LV/p;II)V

    iget-object p1, p1, LV/p;->i:LV/p;

    goto :goto_0

    :cond_0
    iget v0, p0, LV/p;->f:I

    and-int/2addr p1, v0

    invoke-static {p0, p1, p2}, Lu0/a0;->c(LV/p;II)V

    :cond_1
    return-void
.end method

.method public static final c(LV/p;II)V
    .locals 9

    if-nez p2, :cond_0

    invoke-virtual {p0}, LV/p;->x0()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    and-int/lit8 v0, p1, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v0, :cond_1

    instance-of v0, p0, Lu0/w;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Lu0/w;

    invoke-static {v0}, Lu0/f;->o(Lu0/w;)V

    if-ne p2, v2, :cond_1

    invoke-static {p0, v2}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v0

    iput-boolean v4, v0, Lu0/Z;->r:Z

    iget-object v5, v0, Lu0/Z;->E:Lp/K;

    invoke-virtual {v5}, Lp/K;->a()Ljava/lang/Object;

    iget-object v5, v0, Lu0/Z;->G:Lu0/e0;

    if-eqz v5, :cond_1

    invoke-virtual {v0, v3, v1}, Lu0/Z;->q1(LD2/c;Z)V

    iget-object v0, v0, Lu0/Z;->o:Lu0/D;

    invoke-virtual {v0, v1}, Lu0/D;->Q(Z)V

    :cond_1
    and-int/lit16 v0, p1, 0x80

    if-eqz v0, :cond_2

    instance-of v0, p0, Lu0/v;

    if-eqz v0, :cond_2

    if-eq p2, v2, :cond_2

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    invoke-virtual {v0}, Lu0/D;->A()V

    :cond_2
    and-int/lit16 v0, p1, 0x100

    if-eqz v0, :cond_4

    instance-of v0, p0, Lu0/p;

    if-eqz v0, :cond_4

    if-eq p2, v2, :cond_4

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v5, v0, Lu0/D;->z:Lu0/K;

    iget-boolean v6, v5, Lu0/K;->e:Z

    if-nez v6, :cond_4

    iget-boolean v5, v5, Lu0/K;->d:Z

    if-nez v5, :cond_4

    iget-boolean v5, v0, Lu0/D;->F:Z

    if-eqz v5, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {v0}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v5

    check-cast v5, Lv0/t;

    iget-object v6, v5, Lv0/t;->J:Lu0/Q;

    iget-object v6, v6, Lu0/Q;->e:LA/A;

    iget-object v6, v6, LA/A;->e:Ljava/lang/Object;

    check-cast v6, LL/d;

    invoke-virtual {v6, v0}, LL/d;->c(Ljava/lang/Object;)V

    iput-boolean v4, v0, Lu0/D;->F:Z

    invoke-virtual {v5, v3}, Lv0/t;->E(Lu0/D;)V

    :cond_4
    :goto_0
    and-int/lit8 v0, p1, 0x4

    if-eqz v0, :cond_5

    instance-of v0, p0, Lu0/o;

    if-eqz v0, :cond_5

    move-object v0, p0

    check-cast v0, Lu0/o;

    invoke-static {v0}, Lu0/f;->n(Lu0/o;)V

    :cond_5
    and-int/lit8 v0, p1, 0x8

    if-eqz v0, :cond_6

    instance-of v0, p0, Lu0/m0;

    if-eqz v0, :cond_6

    move-object v0, p0

    check-cast v0, Lu0/m0;

    invoke-static {v0}, Lu0/f;->p(Lu0/m0;)V

    :cond_6
    and-int/lit8 v0, p1, 0x40

    if-eqz v0, :cond_7

    instance-of v0, p0, Lu0/i0;

    if-eqz v0, :cond_7

    move-object v0, p0

    check-cast v0, Lu0/i0;

    invoke-static {v0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->z:Lu0/K;

    iget-object v5, v0, Lu0/K;->r:Lu0/J;

    iput-boolean v4, v5, Lu0/J;->r:Z

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    if-eqz v0, :cond_7

    iput-boolean v4, v0, Lu0/I;->w:Z

    :cond_7
    and-int/lit16 v0, p1, 0x400

    if-eqz v0, :cond_8

    instance-of v0, p0, La0/t;

    if-eqz v0, :cond_8

    if-eq p2, v2, :cond_8

    move-object v0, p0

    check-cast v0, La0/t;

    invoke-static {v0}, La0/d;->q(La0/t;)V

    :cond_8
    and-int/lit16 v0, p1, 0x800

    if-eqz v0, :cond_16

    instance-of v0, p0, La0/n;

    if-eqz v0, :cond_16

    move-object v0, p0

    check-cast v0, La0/n;

    sput-object v3, Lu0/g;->b:Ljava/lang/Boolean;

    sget-object v5, Lu0/g;->a:Lu0/g;

    invoke-interface {v0, v5}, La0/n;->z(La0/k;)V

    sget-object v5, Lu0/g;->b:Ljava/lang/Boolean;

    if-eqz v5, :cond_16

    if-ne p2, v2, :cond_15

    check-cast v0, LV/p;

    iget-object p2, v0, LV/p;->d:LV/p;

    iget-boolean v0, p2, LV/p;->p:Z

    if-eqz v0, :cond_14

    new-instance v0, LL/d;

    const/16 v2, 0x10

    new-array v5, v2, [LV/p;

    invoke-direct {v0, v5}, LL/d;-><init>([Ljava/lang/Object;)V

    iget-object v5, p2, LV/p;->i:LV/p;

    if-nez v5, :cond_9

    invoke-static {v0, p2}, Lu0/f;->b(LL/d;LV/p;)V

    goto :goto_1

    :cond_9
    invoke-virtual {v0, v5}, LL/d;->c(Ljava/lang/Object;)V

    :cond_a
    :goto_1
    invoke-virtual {v0}, LL/d;->m()Z

    move-result p2

    if-eqz p2, :cond_16

    iget p2, v0, LL/d;->f:I

    sub-int/2addr p2, v4

    invoke-virtual {v0, p2}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LV/p;

    iget v5, p2, LV/p;->g:I

    and-int/lit16 v5, v5, 0x400

    if-nez v5, :cond_b

    invoke-static {v0, p2}, Lu0/f;->b(LL/d;LV/p;)V

    goto :goto_1

    :cond_b
    :goto_2
    if-eqz p2, :cond_a

    iget v5, p2, LV/p;->f:I

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_13

    move-object v5, v3

    :goto_3
    if-eqz p2, :cond_a

    instance-of v6, p2, La0/t;

    if-eqz v6, :cond_c

    check-cast p2, La0/t;

    invoke-static {p2}, La0/d;->q(La0/t;)V

    goto :goto_6

    :cond_c
    iget v6, p2, LV/p;->f:I

    and-int/lit16 v6, v6, 0x400

    if-eqz v6, :cond_12

    instance-of v6, p2, Lu0/n;

    if-eqz v6, :cond_12

    move-object v6, p2

    check-cast v6, Lu0/n;

    iget-object v6, v6, Lu0/n;->r:LV/p;

    move v7, v1

    :goto_4
    if-eqz v6, :cond_11

    iget v8, v6, LV/p;->f:I

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_10

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v4, :cond_d

    move-object p2, v6

    goto :goto_5

    :cond_d
    if-nez v5, :cond_e

    new-instance v5, LL/d;

    new-array v8, v2, [LV/p;

    invoke-direct {v5, v8}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_e
    if-eqz p2, :cond_f

    invoke-virtual {v5, p2}, LL/d;->c(Ljava/lang/Object;)V

    move-object p2, v3

    :cond_f
    invoke-virtual {v5, v6}, LL/d;->c(Ljava/lang/Object;)V

    :cond_10
    :goto_5
    iget-object v6, v6, LV/p;->i:LV/p;

    goto :goto_4

    :cond_11
    if-ne v7, v4, :cond_12

    goto :goto_3

    :cond_12
    :goto_6
    invoke-static {v5}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object p2

    goto :goto_3

    :cond_13
    iget-object p2, p2, LV/p;->i:LV/p;

    goto :goto_2

    :cond_14
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "visitChildren called on an unattached node"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_15
    invoke-static {v0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object p2

    check-cast p2, Lv0/t;

    invoke-virtual {p2}, Lv0/t;->getFocusOwner()La0/h;

    move-result-object p2

    check-cast p2, Landroidx/compose/ui/focus/b;

    iget-object p2, p2, Landroidx/compose/ui/focus/b;->g:La0/f;

    iget-object v1, p2, La0/f;->e:Ll/D;

    invoke-virtual {p2, v1, v0}, La0/f;->b(Ll/D;Ljava/lang/Object;)V

    :cond_16
    and-int/lit16 p1, p1, 0x1000

    if-eqz p1, :cond_17

    instance-of p1, p0, La0/c;

    if-eqz p1, :cond_17

    check-cast p0, La0/c;

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object p1

    check-cast p1, Lv0/t;

    invoke-virtual {p1}, Lv0/t;->getFocusOwner()La0/h;

    move-result-object p1

    check-cast p1, Landroidx/compose/ui/focus/b;

    iget-object p1, p1, Landroidx/compose/ui/focus/b;->g:La0/f;

    iget-object p2, p1, La0/f;->d:Ll/D;

    invoke-virtual {p1, p2, p0}, La0/f;->b(Ll/D;Ljava/lang/Object;)V

    :cond_17
    return-void
.end method

.method public static final d(LV/p;)V
    .locals 2

    iget-boolean v0, p0, LV/p;->p:Z

    if-eqz v0, :cond_0

    const/4 v0, -0x1

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lu0/a0;->b(LV/p;II)V

    return-void

    :cond_0
    const-string p0, "autoInvalidateUpdatedNode called on unattached node"

    invoke-static {p0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static final e(LV/o;)I
    .locals 2

    instance-of v0, p0, Ls0/s;

    if-eqz v0, :cond_0

    const/4 v0, 0x3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    instance-of v1, p0, LZ/f;

    if-eqz v1, :cond_1

    or-int/lit8 v0, v0, 0x4

    :cond_1
    instance-of v1, p0, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    if-eqz v1, :cond_2

    or-int/lit8 v0, v0, 0x8

    :cond_2
    instance-of v1, p0, Lt/T;

    if-nez v1, :cond_3

    instance-of v1, p0, Lt0/e;

    if-eqz v1, :cond_4

    :cond_3
    or-int/lit8 v0, v0, 0x20

    :cond_4
    instance-of v1, p0, Lv/d;

    if-eqz v1, :cond_5

    or-int/lit16 v0, v0, 0x100

    :cond_5
    instance-of p0, p0, Ly/H0;

    if-eqz p0, :cond_6

    or-int/lit8 v0, v0, 0x40

    :cond_6
    return v0
.end method

.method public static final f(LV/p;)I
    .locals 4

    iget v0, p0, LV/p;->f:I

    if-eqz v0, :cond_0

    return v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    sget-object v1, Lu0/a0;->a:Ll/x;

    invoke-virtual {v1, v0}, Ll/x;->c(Ljava/lang/Object;)I

    move-result v2

    if-ltz v2, :cond_1

    iget-object p0, v1, Ll/x;->c:[I

    aget p0, p0, v2

    goto :goto_2

    :cond_1
    instance-of v2, p0, Lu0/w;

    if-eqz v2, :cond_2

    const/4 v2, 0x3

    goto :goto_0

    :cond_2
    const/4 v2, 0x1

    :goto_0
    instance-of v3, p0, Lu0/o;

    if-eqz v3, :cond_3

    or-int/lit8 v2, v2, 0x4

    :cond_3
    instance-of v3, p0, Lu0/m0;

    if-eqz v3, :cond_4

    or-int/lit8 v2, v2, 0x8

    :cond_4
    instance-of v3, p0, Lu0/k0;

    if-eqz v3, :cond_5

    or-int/lit8 v2, v2, 0x10

    :cond_5
    instance-of v3, p0, Lt0/d;

    if-eqz v3, :cond_6

    or-int/lit8 v2, v2, 0x20

    :cond_6
    instance-of v3, p0, Lu0/i0;

    if-eqz v3, :cond_7

    or-int/lit8 v2, v2, 0x40

    :cond_7
    instance-of v3, p0, Lu0/v;

    if-eqz v3, :cond_8

    or-int/lit16 v2, v2, 0x80

    :cond_8
    instance-of v3, p0, Lu0/p;

    if-eqz v3, :cond_9

    or-int/lit16 v2, v2, 0x100

    :cond_9
    instance-of v3, p0, La0/t;

    if-eqz v3, :cond_a

    or-int/lit16 v2, v2, 0x400

    :cond_a
    instance-of v3, p0, La0/n;

    if-eqz v3, :cond_b

    or-int/lit16 v2, v2, 0x800

    :cond_b
    instance-of v3, p0, La0/c;

    if-eqz v3, :cond_c

    or-int/lit16 v2, v2, 0x1000

    :cond_c
    instance-of v3, p0, Lm0/e;

    if-eqz v3, :cond_d

    or-int/lit16 v2, v2, 0x2000

    :cond_d
    instance-of v3, p0, Lq0/a;

    if-eqz v3, :cond_e

    or-int/lit16 v2, v2, 0x4000

    :cond_e
    instance-of v3, p0, Lu0/l;

    if-eqz v3, :cond_f

    const v3, 0x8000

    or-int/2addr v2, v3

    :cond_f
    instance-of p0, p0, Lu0/p0;

    if-eqz p0, :cond_10

    const/high16 p0, 0x40000

    or-int/2addr p0, v2

    goto :goto_1

    :cond_10
    move p0, v2

    :goto_1
    invoke-virtual {v1, p0, v0}, Ll/x;->f(ILjava/lang/Object;)V

    :goto_2
    return p0
.end method

.method public static final g(LV/p;)I
    .locals 2

    instance-of v0, p0, Lu0/n;

    if-eqz v0, :cond_0

    check-cast p0, Lu0/n;

    iget v0, p0, Lu0/n;->q:I

    iget-object p0, p0, Lu0/n;->r:LV/p;

    :goto_0
    if-eqz p0, :cond_1

    invoke-static {p0}, Lu0/a0;->g(LV/p;)I

    move-result v1

    or-int/2addr v0, v1

    iget-object p0, p0, LV/p;->i:LV/p;

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lu0/a0;->f(LV/p;)I

    move-result v0

    :cond_1
    return v0
.end method

.method public static final h(I)Z
    .locals 0

    and-int/lit16 p0, p0, 0x80

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method
