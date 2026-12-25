.class public final Lu0/c;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;
.implements Lu0/o;
.implements Lu0/m0;
.implements Lu0/k0;
.implements Lt0/d;
.implements Lt0/f;
.implements Lu0/i0;
.implements Lu0/v;
.implements Lu0/p;
.implements La0/c;
.implements La0/n;
.implements La0/q;
.implements Lu0/g0;
.implements LZ/b;


# instance fields
.field public q:LV/o;

.field public r:Lt0/a;

.field public s:Ljava/util/HashSet;


# virtual methods
.method public final A0()V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lu0/c;->I0(Z)V

    return-void
.end method

.method public final B(LB0/i;)V
    .locals 7

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    new-instance v1, LB0/i;

    invoke-direct {v1}, LB0/i;-><init>()V

    iget-boolean v2, v0, Landroidx/compose/ui/semantics/AppendedSemanticsElement;->a:Z

    iput-boolean v2, v1, LB0/i;->e:Z

    iget-object v0, v0, Landroidx/compose/ui/semantics/AppendedSemanticsElement;->b:LD2/c;

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, v1, LB0/i;->e:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iput-boolean v2, p1, LB0/i;->e:Z

    :cond_0
    iget-boolean v0, v1, LB0/i;->f:Z

    if-eqz v0, :cond_1

    iput-boolean v2, p1, LB0/i;->f:Z

    :cond_1
    iget-object v0, v1, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LB0/t;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p1, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v3, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    invoke-interface {v3, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    instance-of v4, v1, LB0/a;

    if-eqz v4, :cond_2

    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"

    invoke-static {v5, v4}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v4, LB0/a;

    new-instance v5, LB0/a;

    iget-object v6, v4, LB0/a;->a:Ljava/lang/String;

    if-nez v6, :cond_4

    move-object v6, v1

    check-cast v6, LB0/a;

    iget-object v6, v6, LB0/a;->a:Ljava/lang/String;

    :cond_4
    iget-object v4, v4, LB0/a;->b:Lq2/e;

    if-nez v4, :cond_5

    check-cast v1, LB0/a;

    iget-object v4, v1, LB0/a;->b:Lq2/e;

    :cond_5
    invoke-direct {v5, v6, v4}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-interface {v3, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_6
    return-void
.end method

.method public final B0()V
    .locals 0

    invoke-virtual {p0}, Lu0/c;->J0()V

    return-void
.end method

.method public final F()Z
    .locals 1

    iget-boolean v0, p0, LV/p;->p:Z

    return v0
.end method

.method public final H(Lu0/N;Ls0/G;I)I
    .locals 4

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ls0/s;

    new-instance v1, Ls0/k;

    const/4 v2, 0x2

    const/4 v3, 0x1

    invoke-direct {v1, p2, v2, v2, v3}, Ls0/k;-><init>(Ls0/G;III)V

    const/16 p2, 0xd

    const/4 v2, 0x0

    invoke-static {p3, v2, p2}, Lp3/l;->e(III)J

    move-result-wide p2

    new-instance v2, Ls0/q;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    invoke-direct {v2, p1, v3}, Ls0/q;-><init>(Ls0/o;LP0/k;)V

    invoke-interface {v0, v2, v1, p2, p3}, Ls0/s;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->d()I

    move-result p1

    return p1
.end method

.method public final I0(Z)V
    .locals 4

    iget-boolean v0, p0, LV/p;->p:Z

    if-eqz v0, :cond_9

    iget-object v0, p0, Lu0/c;->q:LV/o;

    iget v1, p0, LV/p;->f:I

    and-int/lit8 v1, v1, 0x20

    if-eqz v1, :cond_2

    instance-of v1, v0, Lt/T;

    if-eqz v1, :cond_0

    new-instance v1, Lu0/b;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lu0/b;-><init>(Lu0/c;I)V

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v2

    check-cast v2, Lv0/t;

    iget-object v2, v2, Lv0/t;->s0:LL/d;

    invoke-virtual {v2, v1}, LL/d;->i(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-virtual {v2, v1}, LL/d;->c(Ljava/lang/Object;)V

    :cond_0
    instance-of v1, v0, Lt0/e;

    if-eqz v1, :cond_2

    move-object v1, v0

    check-cast v1, Lt0/e;

    iget-object v2, p0, Lu0/c;->r:Lt0/a;

    if-eqz v2, :cond_1

    invoke-interface {v1}, Lt0/e;->getKey()Lt0/g;

    move-result-object v3

    invoke-virtual {v2, v3}, Lt0/a;->e(Lt0/g;)Z

    move-result v3

    if-eqz v3, :cond_1

    iput-object v1, v2, Lt0/a;->a:Lt0/e;

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v2

    check-cast v2, Lv0/t;

    invoke-virtual {v2}, Lv0/t;->getModifierLocalManager()Lt0/c;

    move-result-object v2

    invoke-interface {v1}, Lt0/e;->getKey()Lt0/g;

    move-result-object v1

    iget-object v3, v2, Lt0/c;->b:LL/d;

    invoke-virtual {v3, p0}, LL/d;->c(Ljava/lang/Object;)V

    iget-object v3, v2, Lt0/c;->c:LL/d;

    invoke-virtual {v3, v1}, LL/d;->c(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lt0/c;->a()V

    goto :goto_0

    :cond_1
    new-instance v2, Lt0/a;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v1, v2, Lt0/a;->a:Lt0/e;

    iput-object v2, p0, Lu0/c;->r:Lt0/a;

    invoke-static {p0}, Lu0/f;->d(Lu0/c;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v2

    check-cast v2, Lv0/t;

    invoke-virtual {v2}, Lv0/t;->getModifierLocalManager()Lt0/c;

    move-result-object v2

    invoke-interface {v1}, Lt0/e;->getKey()Lt0/g;

    move-result-object v1

    iget-object v3, v2, Lt0/c;->b:LL/d;

    invoke-virtual {v3, p0}, LL/d;->c(Ljava/lang/Object;)V

    iget-object v3, v2, Lt0/c;->c:LL/d;

    invoke-virtual {v3, v1}, LL/d;->c(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lt0/c;->a()V

    :cond_2
    :goto_0
    iget v1, p0, LV/p;->f:I

    and-int/lit8 v1, v1, 0x4

    const/4 v2, 0x2

    if-eqz v1, :cond_3

    if-nez p1, :cond_3

    invoke-static {p0, v2}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v1

    invoke-virtual {v1}, Lu0/Z;->b1()V

    :cond_3
    iget v1, p0, LV/p;->f:I

    and-int/2addr v1, v2

    if-eqz v1, :cond_5

    invoke-static {p0}, Lu0/f;->d(Lu0/c;)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, p0, LV/p;->k:Lu0/Z;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    move-object v3, v1

    check-cast v3, Lu0/y;

    invoke-virtual {v3, p0}, Lu0/y;->s1(Lu0/w;)V

    iget-object v1, v1, Lu0/Z;->G:Lu0/e0;

    if-eqz v1, :cond_4

    invoke-interface {v1}, Lu0/e0;->invalidate()V

    :cond_4
    if-nez p1, :cond_5

    invoke-static {p0, v2}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object p1

    invoke-virtual {p1}, Lu0/Z;->b1()V

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object p1

    invoke-virtual {p1}, Lu0/D;->A()V

    :cond_5
    instance-of p1, v0, Lu/r;

    if-eqz p1, :cond_6

    move-object p1, v0

    check-cast p1, Lu/r;

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v1

    iget-object p1, p1, Lu/r;->a:Lu/w;

    iput-object v1, p1, Lu/w;->k:Lu0/D;

    :cond_6
    iget p1, p0, LV/p;->f:I

    and-int/lit16 p1, p1, 0x100

    if-eqz p1, :cond_7

    instance-of p1, v0, Lv/d;

    if-eqz p1, :cond_7

    invoke-static {p0}, Lu0/f;->d(Lu0/c;)Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object p1

    invoke-virtual {p1}, Lu0/D;->A()V

    :cond_7
    iget p1, p0, LV/p;->f:I

    and-int/lit8 p1, p1, 0x8

    if-eqz p1, :cond_8

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object p1

    check-cast p1, Lv0/t;

    invoke-virtual {p1}, Lv0/t;->B()V

    :cond_8
    return-void

    :cond_9
    const-string p1, "initializeModifier called on unattached node"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final J0()V
    .locals 5

    iget-boolean v0, p0, LV/p;->p:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lu0/c;->q:LV/o;

    iget v1, p0, LV/p;->f:I

    and-int/lit8 v1, v1, 0x20

    if-eqz v1, :cond_1

    instance-of v1, v0, Lt0/e;

    if-eqz v1, :cond_0

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v1

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getModifierLocalManager()Lt0/c;

    move-result-object v1

    move-object v2, v0

    check-cast v2, Lt0/e;

    invoke-interface {v2}, Lt0/e;->getKey()Lt0/g;

    move-result-object v2

    iget-object v3, v1, Lt0/c;->d:LL/d;

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v4

    invoke-virtual {v3, v4}, LL/d;->c(Ljava/lang/Object;)V

    iget-object v3, v1, Lt0/c;->e:LL/d;

    invoke-virtual {v3, v2}, LL/d;->c(Ljava/lang/Object;)V

    invoke-virtual {v1}, Lt0/c;->a()V

    :cond_0
    instance-of v1, v0, Lt/T;

    if-eqz v1, :cond_1

    check-cast v0, Lt/T;

    sget-object v1, Lu0/f;->a:Lu0/d;

    invoke-virtual {v0, v1}, Lt/T;->f(Lt0/f;)V

    :cond_1
    iget v0, p0, LV/p;->f:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_2

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->B()V

    :cond_2
    return-void

    :cond_3
    const-string v0, "unInitializeModifier called on unattached node"

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final K(Ls0/r;)V
    .locals 0

    return-void
.end method

.method public final K0()V
    .locals 4

    iget-boolean v0, p0, LV/p;->p:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lu0/c;->s:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object v0

    check-cast v0, Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getSnapshotObserver()Lu0/h0;

    move-result-object v0

    sget-object v1, Lu0/e;->f:Lu0/e;

    new-instance v2, Lu0/b;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, Lu0/b;-><init>(Lu0/c;I)V

    invoke-virtual {v0, p0, v1, v2}, Lu0/h0;->a(Lu0/g0;LD2/c;LD2/a;)V

    :cond_0
    return-void
.end method

.method public final V(Lu0/N;Ls0/G;I)I
    .locals 5

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ls0/s;

    new-instance v1, Ls0/k;

    const/4 v2, 0x1

    const/4 v3, 0x2

    const/4 v4, 0x1

    invoke-direct {v1, p2, v2, v3, v4}, Ls0/k;-><init>(Ls0/G;III)V

    const/16 p2, 0xd

    const/4 v2, 0x0

    invoke-static {p3, v2, p2}, Lp3/l;->e(III)J

    move-result-wide p2

    new-instance v2, Ls0/q;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    invoke-direct {v2, p1, v3}, Ls0/q;-><init>(Ls0/o;LP0/k;)V

    invoke-interface {v0, v2, v1, p2, p3}, Ls0/s;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->d()I

    move-result p1

    return p1
.end method

.method public final X()Z
    .locals 2

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public final Y(La0/s;)V
    .locals 0

    const-string p1, "onFocusEvent called on wrong node"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final a()LP0/b;
    .locals 1

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    return-object v0
.end method

.method public final b()J
    .locals 2

    const/16 v0, 0x80

    invoke-static {p0, v0}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v0

    iget-wide v0, v0, Ls0/Q;->f:J

    invoke-static {v0, v1}, Lp3/d;->R(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final c(Lt0/g;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, Lu0/c;->s:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, LV/p;->d:LV/p;

    iget-boolean v1, v0, LV/p;->p:Z

    if-eqz v1, :cond_b

    iget-object v0, v0, LV/p;->h:LV/p;

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_a

    iget-object v2, v1, Lu0/D;->y:LJ/t;

    iget-object v2, v2, LJ/t;->f:Ljava/lang/Object;

    check-cast v2, LV/p;

    iget v2, v2, LV/p;->g:I

    and-int/lit8 v2, v2, 0x20

    const/4 v3, 0x0

    if-eqz v2, :cond_8

    :goto_1
    if-eqz v0, :cond_8

    iget v2, v0, LV/p;->f:I

    and-int/lit8 v2, v2, 0x20

    if-eqz v2, :cond_7

    move-object v2, v0

    move-object v4, v3

    :goto_2
    if-eqz v2, :cond_7

    instance-of v5, v2, Lt0/d;

    if-eqz v5, :cond_0

    check-cast v2, Lt0/d;

    invoke-interface {v2}, Lt0/d;->i()Ld1/r;

    move-result-object v5

    invoke-virtual {v5, p1}, Ld1/r;->e(Lt0/g;)Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v2}, Lt0/d;->i()Ld1/r;

    move-result-object v0

    invoke-virtual {v0, p1}, Ld1/r;->i(Lt0/g;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    iget v5, v2, LV/p;->f:I

    and-int/lit8 v5, v5, 0x20

    if-eqz v5, :cond_6

    instance-of v5, v2, Lu0/n;

    if-eqz v5, :cond_6

    move-object v5, v2

    check-cast v5, Lu0/n;

    iget-object v5, v5, Lu0/n;->r:LV/p;

    const/4 v6, 0x0

    :goto_3
    const/4 v7, 0x1

    if-eqz v5, :cond_5

    iget v8, v5, LV/p;->f:I

    and-int/lit8 v8, v8, 0x20

    if-eqz v8, :cond_4

    add-int/lit8 v6, v6, 0x1

    if-ne v6, v7, :cond_1

    move-object v2, v5

    goto :goto_4

    :cond_1
    if-nez v4, :cond_2

    new-instance v4, LL/d;

    const/16 v7, 0x10

    new-array v7, v7, [LV/p;

    invoke-direct {v4, v7}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_2
    if-eqz v2, :cond_3

    invoke-virtual {v4, v2}, LL/d;->c(Ljava/lang/Object;)V

    move-object v2, v3

    :cond_3
    invoke-virtual {v4, v5}, LL/d;->c(Ljava/lang/Object;)V

    :cond_4
    :goto_4
    iget-object v5, v5, LV/p;->i:LV/p;

    goto :goto_3

    :cond_5
    if-ne v6, v7, :cond_6

    goto :goto_2

    :cond_6
    invoke-static {v4}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v2

    goto :goto_2

    :cond_7
    iget-object v0, v0, LV/p;->h:LV/p;

    goto :goto_1

    :cond_8
    invoke-virtual {v1}, Lu0/D;->s()Lu0/D;

    move-result-object v1

    if-eqz v1, :cond_9

    iget-object v0, v1, Lu0/D;->y:LJ/t;

    if-eqz v0, :cond_9

    iget-object v0, v0, LJ/t;->e:Ljava/lang/Object;

    check-cast v0, Lu0/n0;

    goto/16 :goto_0

    :cond_9
    move-object v0, v3

    goto/16 :goto_0

    :cond_a
    iget-object p1, p1, Lt0/g;->a:LE2/m;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "visitAncestors called on an unattached node"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d(Lu0/F;)V
    .locals 2

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, LZ/f;

    invoke-interface {v0, p1}, LZ/f;->d(Lu0/F;)V

    return-void
.end method

.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 2

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ls0/s;

    invoke-interface {v0, p1, p2, p3, p4}, Ls0/s;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    return-object p1
.end method

.method public final f0()V
    .locals 2

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public final getLayoutDirection()LP0/k;
    .locals 1

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->u:LP0/k;

    return-object v0
.end method

.method public final h(Lu0/Z;)V
    .locals 2

    iget-object p1, p0, Lu0/c;->q:LV/o;

    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Lv/d;

    iget-boolean v0, p1, Lv/d;->a:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p1, Lv/d;->a:Z

    iget-object v0, p1, Lv/d;->b:Lu2/k;

    if-eqz v0, :cond_0

    sget-object v1, Lq2/y;->a:Lq2/y;

    invoke-virtual {v0, v1}, Lu2/k;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p1, Lv/d;->b:Lu2/k;

    :cond_1
    return-void
.end method

.method public final i()Ld1/r;
    .locals 1

    iget-object v0, p0, Lu0/c;->r:Lt0/a;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lt0/b;->a:Lt0/b;

    :goto_0
    return-object v0
.end method

.method public final k0(Lu0/N;Ls0/G;I)I
    .locals 5

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ls0/s;

    new-instance v1, Ls0/k;

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x1

    invoke-direct {v1, p2, v2, v3, v4}, Ls0/k;-><init>(Ls0/G;III)V

    const/4 p2, 0x7

    const/4 v2, 0x0

    invoke-static {v2, p3, p2}, Lp3/l;->e(III)J

    move-result-wide p2

    new-instance v2, Ls0/q;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    invoke-direct {v2, p1, v3}, Ls0/q;-><init>(Ls0/o;LP0/k;)V

    invoke-interface {v0, v2, v1, p2, p3}, Ls0/s;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->k()I

    move-result p1

    return p1
.end method

.method public final m0(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object p1, p0, Lu0/c;->q:LV/o;

    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Ly/H0;

    return-object p1
.end method

.method public final n0()V
    .locals 0

    invoke-static {p0}, Lu0/f;->n(Lu0/o;)V

    return-void
.end method

.method public final q0()Z
    .locals 2

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public final t0(Lo0/i;Lo0/j;J)V
    .locals 0

    iget-object p1, p0, Lu0/c;->q:LV/o;

    const-string p2, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    invoke-static {p2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lu0/c;->q:LV/o;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u(Lu0/N;Ls0/G;I)I
    .locals 4

    iget-object v0, p0, Lu0/c;->q:LV/o;

    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    invoke-static {v1, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ls0/s;

    new-instance v1, Ls0/k;

    const/4 v2, 0x1

    const/4 v3, 0x1

    invoke-direct {v1, p2, v2, v2, v3}, Ls0/k;-><init>(Ls0/G;III)V

    const/4 p2, 0x7

    const/4 v2, 0x0

    invoke-static {v2, p3, p2}, Lp3/l;->e(III)J

    move-result-wide p2

    new-instance v2, Ls0/q;

    invoke-interface {p1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    invoke-direct {v2, p1, v3}, Ls0/q;-><init>(Ls0/o;LP0/k;)V

    invoke-interface {v0, v2, v1, p2, p3}, Ls0/s;->e(Ls0/J;Ls0/G;J)Ls0/I;

    move-result-object p1

    invoke-interface {p1}, Ls0/I;->k()I

    move-result p1

    return p1
.end method

.method public final v(J)V
    .locals 0

    return-void
.end method

.method public final z(La0/k;)V
    .locals 0

    const-string p1, "applyFocusProperties called on wrong node"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method
