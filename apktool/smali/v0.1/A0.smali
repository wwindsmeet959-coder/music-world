.class public final Lv0/A0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv0/h0;


# instance fields
.field public final a:Landroid/graphics/RenderNode;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lp/F;->c()Landroid/graphics/RenderNode;

    move-result-object v0

    iput-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    return-void
.end method


# virtual methods
.method public final A(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->o(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final B()I
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->p(Landroid/graphics/RenderNode;)I

    move-result v0

    return v0
.end method

.method public final C()Z
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->t(Landroid/graphics/RenderNode;)Z

    move-result v0

    return v0
.end method

.method public final D(I)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lp/F;->g(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final E(Z)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lc0/a;->n(Landroid/graphics/RenderNode;Z)V

    return-void
.end method

.method public final F(I)V
    .locals 2

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    const/4 v1, 0x1

    invoke-static {p1, v1}, Lc0/p;->p(II)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, Lf0/f;->n(Landroid/graphics/RenderNode;)V

    invoke-static {v0}, Lf0/f;->q(Landroid/graphics/RenderNode;)V

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    invoke-static {p1, v1}, Lc0/p;->p(II)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {v0}, Lf0/f;->s(Landroid/graphics/RenderNode;)V

    invoke-static {v0}, Lf0/f;->u(Landroid/graphics/RenderNode;)V

    goto :goto_0

    :cond_1
    invoke-static {v0}, Lf0/f;->s(Landroid/graphics/RenderNode;)V

    invoke-static {v0}, Lf0/f;->q(Landroid/graphics/RenderNode;)V

    :goto_0
    return-void
.end method

.method public final G(Landroid/graphics/Outline;)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->j(Landroid/graphics/RenderNode;Landroid/graphics/Outline;)V

    return-void
.end method

.method public final H(I)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->p(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final I()Z
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->l(Landroid/graphics/RenderNode;)Z

    move-result v0

    return v0
.end method

.method public final J(Landroid/graphics/Matrix;)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->i(Landroid/graphics/RenderNode;Landroid/graphics/Matrix;)V

    return-void
.end method

.method public final K()F
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->o(Landroid/graphics/RenderNode;)F

    move-result v0

    return v0
.end method

.method public final L(Lc0/s;Lc0/I;Ls0/A;)V
    .locals 3

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lf0/f;->b(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    move-result-object v0

    iget-object v1, p1, Lc0/s;->a:Lc0/c;

    iget-object v2, v1, Lc0/c;->a:Landroid/graphics/Canvas;

    iput-object v0, v1, Lc0/c;->a:Landroid/graphics/Canvas;

    if-eqz p2, :cond_0

    invoke-virtual {v1}, Lc0/c;->n()V

    const/4 v0, 0x1

    invoke-virtual {v1, p2, v0}, Lc0/c;->m(Lc0/I;I)V

    :cond_0
    invoke-virtual {p3, v1}, Ls0/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p2, :cond_1

    invoke-virtual {v1}, Lc0/c;->l()V

    :cond_1
    iget-object p1, p1, Lc0/s;->a:Lc0/c;

    iput-object v2, p1, Lc0/c;->a:Landroid/graphics/Canvas;

    iget-object p1, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {p1}, Lf0/f;->A(Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final a()F
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->a(Landroid/graphics/RenderNode;)F

    move-result v0

    return v0
.end method

.method public final b(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->B(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final c(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lc0/a;->v(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final d()I
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->v(Landroid/graphics/RenderNode;)I

    move-result v0

    return v0
.end method

.method public final e(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->C(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final f(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->D(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final g(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->e(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final h()V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lf0/f;->d(Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final i(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->z(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final j(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lc0/a;->m(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final k()I
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->u(Landroid/graphics/RenderNode;)I

    move-result v0

    return v0
.end method

.method public final l(Lc0/K;)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    sget-object v0, Lv0/B0;->a:Lv0/B0;

    iget-object v1, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-virtual {v0, v1, p1}, Lv0/B0;->a(Landroid/graphics/RenderNode;Lc0/K;)V

    :cond_0
    return-void
.end method

.method public final m(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->x(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final n()Z
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lc0/a;->p(Landroid/graphics/RenderNode;)Z

    move-result v0

    return v0
.end method

.method public final o(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->r(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final p(I)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lp/F;->q(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final q()I
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->s(Landroid/graphics/RenderNode;)I

    move-result v0

    return v0
.end method

.method public final r()Z
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->r(Landroid/graphics/RenderNode;)Z

    move-result v0

    return v0
.end method

.method public final s(Landroid/graphics/Canvas;)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {p1, v0}, Lp/F;->f(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final t()I
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->b(Landroid/graphics/RenderNode;)I

    move-result v0

    return v0
.end method

.method public final u()I
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lp/F;->w(Landroid/graphics/RenderNode;)I

    move-result v0

    return v0
.end method

.method public final v(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->t(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final w(Z)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->k(Landroid/graphics/RenderNode;Z)V

    return-void
.end method

.method public final x(IIII)Z
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1, p2, p3, p4}, Lp/F;->m(Landroid/graphics/RenderNode;IIII)Z

    move-result p1

    return p1
.end method

.method public final y(I)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->f(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final z(F)V
    .locals 1

    iget-object v0, p0, Lv0/A0;->a:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->v(Landroid/graphics/RenderNode;F)V

    return-void
.end method
