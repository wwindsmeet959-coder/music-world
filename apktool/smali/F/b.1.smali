.class public final LF/b;
.super LF/y;
.source "SourceFile"

# interfaces
.implements LF/s;


# instance fields
.field public A:LF/r;

.field public B:LF/u;


# virtual methods
.method public final B0()V
    .locals 5

    iget-object v0, p0, LF/b;->A:LF/r;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LF/b;->i0()V

    iget-object v1, v0, LF/r;->g:LA/A;

    iget-object v2, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LF/u;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LF/u;->c()V

    iget-object v3, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-virtual {v3, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LF/u;

    if-eqz v4, :cond_0

    iget-object v1, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF/s;

    :cond_0
    invoke-interface {v3, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LF/r;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public final I0(Ls/k;JF)V
    .locals 11

    iget-object v0, p0, LF/b;->A:LF/r;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LJ/Y0;

    invoke-static {p0, v0}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    invoke-static {v0}, LF/C;->b(Landroid/view/View;)Landroid/view/ViewGroup;

    move-result-object v0

    invoke-static {v0}, LF/C;->a(Landroid/view/ViewGroup;)LF/r;

    move-result-object v0

    iput-object v0, p0, LF/b;->A:LF/r;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {v0, p0}, LF/r;->a(LF/s;)LF/u;

    move-result-object v0

    invoke-static {p4}, LG2/a;->H(F)I

    move-result v6

    iget-object p4, p0, LF/y;->t:LA/G;

    invoke-virtual {p4}, LA/G;->p()J

    move-result-wide v7

    iget-object p4, p0, LF/y;->u:LG/k;

    invoke-virtual {p4}, LG/k;->a()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, LF/h;

    new-instance v10, LA/z;

    const/4 v1, 0x6

    invoke-direct {v10, v1, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    iget-boolean v3, p0, LF/y;->r:Z

    iget v9, p4, LF/h;->d:F

    move-object v1, v0

    move-object v2, p1

    move-wide v4, p2

    invoke-virtual/range {v1 .. v10}, LF/u;->b(Ls/k;ZJIJFLD2/a;)V

    iput-object v0, p0, LF/b;->B:LF/u;

    invoke-static {p0}, Lu0/f;->n(Lu0/o;)V

    return-void
.end method

.method public final J0(Lu0/F;)V
    .locals 7

    iget-object p1, p1, Lu0/F;->d:Le0/b;

    iget-object p1, p1, Le0/b;->e:LI0/h;

    invoke-virtual {p1}, LI0/h;->j()Lc0/r;

    move-result-object p1

    iget-object v6, p0, LF/b;->B:LF/u;

    if-eqz v6, :cond_0

    iget-wide v1, p0, LF/y;->x:J

    iget-object v0, p0, LF/y;->t:LA/G;

    invoke-virtual {v0}, LA/G;->p()J

    move-result-wide v3

    iget-object v0, p0, LF/y;->u:LG/k;

    invoke-virtual {v0}, LG/k;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LF/h;

    iget v5, v0, LF/h;->d:F

    move-object v0, v6

    invoke-virtual/range {v0 .. v5}, LF/u;->e(JJF)V

    invoke-static {p1}, Lc0/d;->a(Lc0/r;)Landroid/graphics/Canvas;

    move-result-object p1

    invoke-virtual {v6, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    :cond_0
    return-void
.end method

.method public final L0(Ls/k;)V
    .locals 0

    iget-object p1, p0, LF/b;->B:LF/u;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LF/u;->d()V

    :cond_0
    return-void
.end method

.method public final i0()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LF/b;->B:LF/u;

    invoke-static {p0}, Lu0/f;->n(Lu0/o;)V

    return-void
.end method
