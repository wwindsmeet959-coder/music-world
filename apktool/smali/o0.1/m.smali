.class public final Lo0/m;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/p0;
.implements Lu0/k0;
.implements Lu0/l;


# instance fields
.field public q:Lo0/a;

.field public r:Z

.field public s:Z


# virtual methods
.method public final B0()V
    .locals 0

    invoke-virtual {p0}, Lo0/m;->K0()V

    return-void
.end method

.method public final I0()V
    .locals 3

    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lo0/l;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Lo0/l;-><init>(LE2/w;I)V

    invoke-static {p0, v1}, Lu0/f;->y(Lo0/m;LD2/c;)V

    iget-object v0, v0, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, Lo0/m;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lo0/m;->q:Lo0/a;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lo0/m;->q:Lo0/a;

    :goto_0
    sget-object v1, Lv0/f0;->s:LJ/Y0;

    invoke-static {p0, v1}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lo0/p;

    if-eqz v1, :cond_1

    check-cast v1, Lv0/q;

    sget-object v2, Lv0/I;->a:Lv0/I;

    iget-object v1, v1, Lv0/q;->a:Lv0/t;

    invoke-virtual {v2, v1, v0}, Lv0/I;->a(Landroid/view/View;Lo0/o;)V

    :cond_1
    return-void
.end method

.method public final J0()V
    .locals 3

    new-instance v0, LE2/s;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LE2/s;->d:Z

    iget-boolean v1, p0, Lo0/m;->r:Z

    if-nez v1, :cond_0

    new-instance v1, LY/c;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LY/c;-><init>(LE2/s;I)V

    invoke-static {p0, v1}, Lu0/f;->z(Lu0/p0;LD2/c;)V

    :cond_0
    iget-boolean v0, v0, LE2/s;->d:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lo0/m;->I0()V

    :cond_1
    return-void
.end method

.method public final K0()V
    .locals 3

    iget-boolean v0, p0, Lo0/m;->s:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lo0/m;->s:Z

    iget-boolean v0, p0, LV/p;->p:Z

    if-eqz v0, :cond_1

    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lo0/l;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Lo0/l;-><init>(LE2/w;I)V

    invoke-static {p0, v1}, Lu0/f;->y(Lo0/m;LD2/c;)V

    iget-object v0, v0, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, Lo0/m;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lo0/m;->I0()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    sget-object v0, Lv0/f0;->s:LJ/Y0;

    invoke-static {p0, v0}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo0/p;

    if-eqz v0, :cond_1

    check-cast v0, Lv0/q;

    sget-object v1, Lo0/o;->a:Lo0/n;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lo0/q;->a:Lo0/a;

    sget-object v2, Lv0/I;->a:Lv0/I;

    iget-object v0, v0, Lv0/q;->a:Lv0/t;

    invoke-virtual {v2, v0, v1}, Lv0/I;->a(Landroid/view/View;Lo0/o;)V

    :cond_1
    return-void
.end method

.method public final f0()V
    .locals 0

    invoke-virtual {p0}, Lo0/m;->K0()V

    return-void
.end method

.method public final bridge synthetic l()Ljava/lang/Object;
    .locals 1

    const-string v0, "androidx.compose.ui.input.pointer.PointerHoverIcon"

    return-object v0
.end method

.method public final t0(Lo0/i;Lo0/j;J)V
    .locals 0

    sget-object p3, Lo0/j;->e:Lo0/j;

    if-ne p2, p3, :cond_1

    iget p2, p1, Lo0/i;->c:I

    const/4 p3, 0x4

    invoke-static {p2, p3}, Lo0/q;->d(II)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lo0/m;->s:Z

    invoke-virtual {p0}, Lo0/m;->J0()V

    goto :goto_0

    :cond_0
    iget p1, p1, Lo0/i;->c:I

    const/4 p2, 0x5

    invoke-static {p1, p2}, Lo0/q;->d(II)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lo0/m;->K0()V

    :cond_1
    :goto_0
    return-void
.end method
