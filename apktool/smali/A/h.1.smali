.class public final LA/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ0/r;


# instance fields
.field public a:LA/C;

.field public b:LQ2/B;

.field public c:LA/H;

.field public d:LT2/E;


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LA/h;->j(LA/a;)V

    return-void
.end method

.method public final b(LJ0/w;LJ0/w;)V
    .locals 11

    iget-object v0, p0, LA/h;->c:LA/H;

    if-eqz v0, :cond_e

    iget-object v1, v0, LA/H;->h:LJ0/w;

    iget-wide v1, v1, LJ0/w;->b:J

    iget-wide v3, p2, LJ0/w;->b:J

    invoke-static {v1, v2, v3, v4}, LD0/I;->a(JJ)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v1, v0, LA/H;->h:LJ0/w;

    iget-object v1, v1, LJ0/w;->c:LD0/I;

    iget-object v3, p2, LJ0/w;->c:LD0/I;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    move v1, v2

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    iput-object p2, v0, LA/H;->h:LJ0/w;

    iget-object v3, v0, LA/H;->j:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    move v4, v2

    :goto_2
    if-ge v4, v3, :cond_3

    iget-object v5, v0, LA/H;->j:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LA/K;

    if-nez v5, :cond_2

    goto :goto_3

    :cond_2
    iput-object p2, v5, LA/K;->g:LJ0/w;

    :goto_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_3
    iget-object v3, v0, LA/H;->m:LA/D;

    iget-object v4, v3, LA/D;->c:Ljava/lang/Object;

    monitor-enter v4

    const/4 v5, 0x0

    :try_start_0
    iput-object v5, v3, LA/D;->j:LJ0/w;

    iput-object v5, v3, LA/D;->l:Ly/J0;

    iput-object v5, v3, LA/D;->k:LD0/G;

    iput-object v5, v3, LA/D;->m:Lb0/d;

    iput-object v5, v3, LA/D;->n:Lb0/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v4

    invoke-static {p1, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, -0x1

    if-eqz v3, :cond_6

    if-eqz v1, :cond_e

    iget-object p1, v0, LA/H;->b:LA/A;

    iget-wide v1, p2, LJ0/w;->b:J

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result v7

    iget-wide v1, p2, LJ0/w;->b:J

    invoke-static {v1, v2}, LD0/I;->d(J)I

    move-result v8

    iget-object p2, v0, LA/H;->h:LJ0/w;

    iget-object p2, p2, LJ0/w;->c:LD0/I;

    if-eqz p2, :cond_4

    iget-wide v1, p2, LD0/I;->a:J

    invoke-static {v1, v2}, LD0/I;->e(J)I

    move-result p2

    move v9, p2

    goto :goto_4

    :cond_4
    move v9, v4

    :goto_4
    iget-object p2, v0, LA/H;->h:LJ0/w;

    iget-object p2, p2, LJ0/w;->c:LD0/I;

    if-eqz p2, :cond_5

    iget-wide v0, p2, LD0/I;->a:J

    invoke-static {v0, v1}, LD0/I;->d(J)I

    move-result v4

    :cond_5
    move v10, v4

    invoke-virtual {p1}, LA/A;->x()Landroid/view/inputmethod/InputMethodManager;

    move-result-object v5

    iget-object p1, p1, LA/A;->e:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, Landroid/view/View;

    invoke-virtual/range {v5 .. v10}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    goto/16 :goto_9

    :cond_6
    if-eqz p1, :cond_8

    iget-object v1, p1, LJ0/w;->a:LD0/g;

    iget-object v1, v1, LD0/g;->a:Ljava/lang/String;

    iget-object v3, p2, LJ0/w;->a:LD0/g;

    iget-object v3, v3, LD0/g;->a:Ljava/lang/String;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-wide v5, p1, LJ0/w;->b:J

    iget-wide v7, p2, LJ0/w;->b:J

    invoke-static {v5, v6, v7, v8}, LD0/I;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object p1, p1, LJ0/w;->c:LD0/I;

    iget-object p2, p2, LJ0/w;->c:LD0/I;

    invoke-static {p1, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    :cond_7
    iget-object p1, v0, LA/H;->b:LA/A;

    invoke-virtual {p1}, LA/A;->x()Landroid/view/inputmethod/InputMethodManager;

    move-result-object p2

    iget-object p1, p1, LA/A;->e:Ljava/lang/Object;

    check-cast p1, Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    goto/16 :goto_9

    :cond_8
    iget-object p1, v0, LA/H;->j:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    :goto_5
    if-ge v2, p1, :cond_e

    iget-object p2, v0, LA/H;->j:Ljava/util/ArrayList;

    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/ref/WeakReference;

    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LA/K;

    if-eqz p2, :cond_d

    iget-object v1, v0, LA/H;->h:LJ0/w;

    iget-object v3, v0, LA/H;->b:LA/A;

    iget-boolean v5, p2, LA/K;->k:Z

    if-nez v5, :cond_9

    goto :goto_8

    :cond_9
    iput-object v1, p2, LA/K;->g:LJ0/w;

    iget-boolean v5, p2, LA/K;->i:Z

    if-eqz v5, :cond_a

    iget p2, p2, LA/K;->h:I

    invoke-static {v1}, La/a;->V(LJ0/w;)Landroid/view/inputmethod/ExtractedText;

    move-result-object v5

    invoke-virtual {v3}, LA/A;->x()Landroid/view/inputmethod/InputMethodManager;

    move-result-object v6

    iget-object v7, v3, LA/A;->e:Ljava/lang/Object;

    check-cast v7, Landroid/view/View;

    invoke-virtual {v6, v7, p2, v5}, Landroid/view/inputmethod/InputMethodManager;->updateExtractedText(Landroid/view/View;ILandroid/view/inputmethod/ExtractedText;)V

    :cond_a
    iget-object p2, v1, LJ0/w;->c:LD0/I;

    if-eqz p2, :cond_b

    iget-wide v5, p2, LD0/I;->a:J

    invoke-static {v5, v6}, LD0/I;->e(J)I

    move-result p2

    move v9, p2

    goto :goto_6

    :cond_b
    move v9, v4

    :goto_6
    iget-object p2, v1, LJ0/w;->c:LD0/I;

    if-eqz p2, :cond_c

    iget-wide v5, p2, LD0/I;->a:J

    invoke-static {v5, v6}, LD0/I;->d(J)I

    move-result p2

    move v10, p2

    goto :goto_7

    :cond_c
    move v10, v4

    :goto_7
    iget-wide v5, v1, LJ0/w;->b:J

    invoke-static {v5, v6}, LD0/I;->e(J)I

    move-result v7

    invoke-static {v5, v6}, LD0/I;->d(J)I

    move-result v8

    invoke-virtual {v3}, LA/A;->x()Landroid/view/inputmethod/InputMethodManager;

    move-result-object v5

    iget-object p2, v3, LA/A;->e:Ljava/lang/Object;

    move-object v6, p2

    check-cast v6, Landroid/view/View;

    invoke-virtual/range {v5 .. v10}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    :cond_d
    :goto_8
    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :catchall_0
    move-exception p1

    monitor-exit v4

    throw p1

    :cond_e
    :goto_9
    return-void
.end method

.method public final c(Lb0/d;)V
    .locals 5

    iget-object v0, p0, LA/h;->c:LA/H;

    if-eqz v0, :cond_0

    new-instance v1, Landroid/graphics/Rect;

    iget v2, p1, Lb0/d;->a:F

    invoke-static {v2}, LG2/a;->H(F)I

    move-result v2

    iget v3, p1, Lb0/d;->b:F

    invoke-static {v3}, LG2/a;->H(F)I

    move-result v3

    iget v4, p1, Lb0/d;->c:F

    invoke-static {v4}, LG2/a;->H(F)I

    move-result v4

    iget p1, p1, Lb0/d;->d:F

    invoke-static {p1}, LG2/a;->H(F)I

    move-result p1

    invoke-direct {v1, v2, v3, v4, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v1, v0, LA/H;->l:Landroid/graphics/Rect;

    iget-object p1, v0, LA/H;->j:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, v0, LA/H;->l:Landroid/graphics/Rect;

    if-eqz p1, :cond_0

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    iget-object p1, v0, LA/H;->a:Landroid/view/View;

    invoke-virtual {p1, v1}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    :cond_0
    return-void
.end method

.method public final d()V
    .locals 2

    iget-object v0, p0, LA/h;->a:LA/C;

    if-eqz v0, :cond_0

    sget-object v1, Lv0/f0;->n:LJ/Y0;

    invoke-static {v0, v1}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/I0;

    if-eqz v0, :cond_0

    check-cast v0, Lv0/g0;

    invoke-virtual {v0}, Lv0/g0;->b()V

    :cond_0
    return-void
.end method

.method public final e(LJ0/w;Ly/J0;LD0/G;Ls0/A;Lb0/d;Lb0/d;)V
    .locals 1

    iget-object p4, p0, LA/h;->c:LA/H;

    if-eqz p4, :cond_2

    iget-object p4, p4, LA/H;->m:LA/D;

    iget-object v0, p4, LA/D;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p4, LA/D;->j:LJ0/w;

    iput-object p2, p4, LA/D;->l:Ly/J0;

    iput-object p3, p4, LA/D;->k:LD0/G;

    iput-object p5, p4, LA/D;->m:Lb0/d;

    iput-object p6, p4, LA/D;->n:Lb0/d;

    iget-boolean p1, p4, LA/D;->e:Z

    if-nez p1, :cond_0

    iget-boolean p1, p4, LA/D;->d:Z

    if-eqz p1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p4}, LA/D;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0

    throw p1

    :cond_2
    :goto_2
    return-void
.end method

.method public final f()V
    .locals 2

    iget-object v0, p0, LA/h;->a:LA/C;

    if-eqz v0, :cond_0

    sget-object v1, Lv0/f0;->n:LJ/Y0;

    invoke-static {v0, v1}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/I0;

    if-eqz v0, :cond_0

    check-cast v0, Lv0/g0;

    invoke-virtual {v0}, Lv0/g0;->a()V

    :cond_0
    return-void
.end method

.method public final g(LJ0/w;LJ0/m;LS/h;Ly/A;)V
    .locals 8

    new-instance v7, LA/a;

    const/4 v6, 0x0

    move-object v0, v7

    move-object v1, p1

    move-object v2, p0

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v6}, LA/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p0, v7}, LA/h;->j(LA/a;)V

    return-void
.end method

.method public final h()V
    .locals 2

    iget-object v0, p0, LA/h;->b:LQ2/B;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, LA/h;->b:LQ2/B;

    invoke-virtual {p0}, LA/h;->i()LT2/x;

    move-result-object v0

    if-eqz v0, :cond_1

    check-cast v0, LT2/E;

    invoke-virtual {v0}, LT2/E;->g()V

    :cond_1
    return-void
.end method

.method public final i()LT2/x;
    .locals 3

    iget-object v0, p0, LA/h;->d:LT2/E;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    sget-boolean v0, Lz/d;->a:Z

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    sget-object v0, LS2/a;->f:LS2/a;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v2, v1, v0}, LT2/F;->a(IILS2/a;)LT2/E;

    move-result-object v0

    iput-object v0, p0, LA/h;->d:LT2/E;

    return-object v0
.end method

.method public final j(LA/a;)V
    .locals 5

    iget-object v0, p0, LA/h;->a:LA/C;

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v1, LA/g;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v0, v2}, LA/g;-><init>(LA/a;LA/h;LA/C;Lu2/d;)V

    iget-boolean p1, v0, LV/p;->p:Z

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LV/p;->w0()LQ2/w;

    move-result-object p1

    sget-object v3, LQ2/x;->g:LQ2/x;

    new-instance v4, LA/B;

    invoke-direct {v4, v0, v1, v2}, LA/B;-><init>(LA/C;LA/g;Lu2/d;)V

    const/4 v0, 0x1

    invoke-static {p1, v2, v3, v4, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v2

    :goto_0
    iput-object v2, p0, LA/h;->b:LQ2/B;

    return-void
.end method

.method public final k(LA/C;)V
    .locals 2

    iget-object v0, p0, LA/h;->a:LA/C;

    if-ne v0, p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, LA/h;->a:LA/C;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Expected textInputModifierNode to be "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " but was "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, LA/h;->a:LA/C;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
