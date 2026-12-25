.class public final LY/e;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/p0;
.implements Lu0/m;


# instance fields
.field public q:LY/e;


# virtual methods
.method public final B0()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LY/e;->q:LY/e;

    return-void
.end method

.method public final I0(LA/G;)Z
    .locals 1

    iget-object v0, p0, LY/e;->q:LY/e;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1}, LY/e;->I0(LA/G;)Z

    move-result p1

    :goto_0
    return p1
.end method

.method public final J0(LA/G;)V
    .locals 1

    iget-object v0, p0, LY/e;->q:LY/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LY/e;->J0(LA/G;)V

    :cond_0
    return-void
.end method

.method public final K0(LA/G;)V
    .locals 1

    iget-object v0, p0, LY/e;->q:LY/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LY/e;->K0(LA/G;)V

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, LY/e;->q:LY/e;

    return-void
.end method

.method public final L0(LA/G;)V
    .locals 4

    iget-object v0, p0, LY/e;->q:LY/e;

    if-eqz v0, :cond_0

    iget-object v1, p1, LA/G;->e:Ljava/lang/Object;

    check-cast v1, Landroid/view/DragEvent;

    invoke-virtual {v1}, Landroid/view/DragEvent;->getX()F

    move-result v2

    invoke-virtual {v1}, Landroid/view/DragEvent;->getY()F

    move-result v1

    invoke-static {v2, v1}, La/a;->P(FF)J

    move-result-wide v1

    invoke-static {v0, v1, v2}, Lp3/d;->p(LY/e;J)Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    move-object v1, v0

    goto :goto_1

    :cond_0
    iget-object v1, p0, LV/p;->d:LV/p;

    iget-boolean v1, v1, LV/p;->p:Z

    if-nez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    :cond_1
    new-instance v1, LE2/w;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LS/h;

    const/4 v3, 0x1

    invoke-direct {v2, v1, p0, p1, v3}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {p0, v2}, Lu0/f;->z(Lu0/p0;LD2/c;)V

    iget-object v1, v1, LE2/w;->d:Ljava/lang/Object;

    check-cast v1, Lu0/p0;

    :goto_0
    check-cast v1, LY/e;

    :goto_1
    if-eqz v1, :cond_2

    if-nez v0, :cond_2

    invoke-virtual {v1, p1}, LY/e;->J0(LA/G;)V

    invoke-virtual {v1, p1}, LY/e;->L0(LA/G;)V

    goto :goto_2

    :cond_2
    if-nez v1, :cond_3

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1}, LY/e;->K0(LA/G;)V

    goto :goto_2

    :cond_3
    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    if-eqz v1, :cond_4

    invoke-virtual {v1, p1}, LY/e;->J0(LA/G;)V

    invoke-virtual {v1, p1}, LY/e;->L0(LA/G;)V

    :cond_4
    if-eqz v0, :cond_6

    invoke-virtual {v0, p1}, LY/e;->K0(LA/G;)V

    goto :goto_2

    :cond_5
    if-eqz v1, :cond_6

    invoke-virtual {v1, p1}, LY/e;->L0(LA/G;)V

    :cond_6
    :goto_2
    iput-object v1, p0, LY/e;->q:LY/e;

    return-void
.end method

.method public final M0(LA/G;)V
    .locals 1

    iget-object v0, p0, LY/e;->q:LY/e;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LY/e;->M0(LA/G;)V

    :cond_0
    return-void
.end method

.method public final l()Ljava/lang/Object;
    .locals 1

    sget-object v0, LY/b;->a:LY/b;

    return-object v0
.end method
