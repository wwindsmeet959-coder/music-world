.class public final Lf0/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf0/d;


# instance fields
.field public final b:Lc0/s;

.field public final c:Le0/b;

.field public final d:Landroid/graphics/RenderNode;

.field public e:J

.field public f:Landroid/graphics/Matrix;

.field public g:Z

.field public h:F

.field public final i:I

.field public j:F

.field public k:F

.field public l:F

.field public m:F

.field public n:F

.field public o:J

.field public p:J

.field public q:F

.field public r:F

.field public s:F

.field public t:F

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:Lc0/K;

.field public y:I


# direct methods
.method public constructor <init>()V
    .locals 4

    new-instance v0, Lc0/s;

    invoke-direct {v0}, Lc0/s;-><init>()V

    new-instance v1, Le0/b;

    invoke-direct {v1}, Le0/b;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lf0/g;->b:Lc0/s;

    iput-object v1, p0, Lf0/g;->c:Le0/b;

    invoke-static {}, Lf0/f;->c()Landroid/graphics/RenderNode;

    move-result-object v0

    iput-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lf0/g;->e:J

    invoke-static {v0}, Lf0/f;->y(Landroid/graphics/RenderNode;)V

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lf0/g;->k(Landroid/graphics/RenderNode;I)V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lf0/g;->h:F

    const/4 v2, 0x3

    iput v2, p0, Lf0/g;->i:I

    iput v0, p0, Lf0/g;->j:F

    iput v0, p0, Lf0/g;->k:F

    sget-wide v2, Lc0/u;->b:J

    iput-wide v2, p0, Lf0/g;->o:J

    iput-wide v2, p0, Lf0/g;->p:J

    const/high16 v0, 0x41000000    # 8.0f

    iput v0, p0, Lf0/g;->t:F

    iput v1, p0, Lf0/g;->y:I

    return-void
.end method

.method public static k(Landroid/graphics/RenderNode;I)V
    .locals 1

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ld1/d;->i(II)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lf0/f;->n(Landroid/graphics/RenderNode;)V

    invoke-static {p0}, Lf0/f;->q(Landroid/graphics/RenderNode;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    invoke-static {p1, v0}, Ld1/d;->i(II)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {p0}, Lf0/f;->s(Landroid/graphics/RenderNode;)V

    invoke-static {p0}, Lf0/f;->u(Landroid/graphics/RenderNode;)V

    goto :goto_0

    :cond_1
    invoke-static {p0}, Lf0/f;->s(Landroid/graphics/RenderNode;)V

    invoke-static {p0}, Lf0/f;->q(Landroid/graphics/RenderNode;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 0

    iput-boolean p1, p0, Lf0/g;->u:Z

    invoke-virtual {p0}, Lf0/g;->d()V

    return-void
.end method

.method public final B()I
    .locals 1

    iget v0, p0, Lf0/g;->y:I

    return v0
.end method

.method public final C()F
    .locals 1

    iget v0, p0, Lf0/g;->q:F

    return v0
.end method

.method public final D(I)V
    .locals 2

    iput p1, p0, Lf0/g;->y:I

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ld1/d;->i(II)Z

    move-result p1

    if-nez p1, :cond_1

    const/4 p1, 0x3

    iget v1, p0, Lf0/g;->i:I

    invoke-static {v1, p1}, Lc0/p;->o(II)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lf0/g;->x:Lc0/K;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    iget v0, p0, Lf0/g;->y:I

    invoke-static {p1, v0}, Lf0/g;->k(Landroid/graphics/RenderNode;I)V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object p1, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, v0}, Lf0/g;->k(Landroid/graphics/RenderNode;I)V

    :goto_1
    return-void
.end method

.method public final E(J)V
    .locals 1

    iput-wide p1, p0, Lf0/g;->p:J

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, p2}, Lc0/p;->F(J)I

    move-result p1

    invoke-static {v0, p1}, Lf0/f;->p(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final F(Lc0/r;)V
    .locals 1

    invoke-static {p1}, Lc0/d;->a(Lc0/r;)Landroid/graphics/Canvas;

    move-result-object p1

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, v0}, Lp/F;->f(Landroid/graphics/Canvas;Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final G()Landroid/graphics/Matrix;
    .locals 2

    iget-object v0, p0, Lf0/g;->f:Landroid/graphics/Matrix;

    if-nez v0, :cond_0

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lf0/g;->f:Landroid/graphics/Matrix;

    :cond_0
    iget-object v1, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v1, v0}, Lf0/f;->i(Landroid/graphics/RenderNode;Landroid/graphics/Matrix;)V

    return-object v0
.end method

.method public final H()F
    .locals 1

    iget v0, p0, Lf0/g;->r:F

    return v0
.end method

.method public final I()F
    .locals 1

    iget v0, p0, Lf0/g;->n:F

    return v0
.end method

.method public final J()F
    .locals 1

    iget v0, p0, Lf0/g;->k:F

    return v0
.end method

.method public final K()F
    .locals 1

    iget v0, p0, Lf0/g;->s:F

    return v0
.end method

.method public final L()I
    .locals 1

    iget v0, p0, Lf0/g;->i:I

    return v0
.end method

.method public final M(J)V
    .locals 2

    invoke-static {p1, p2}, La/a;->u0(J)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p1, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p1}, Lf0/f;->w(Landroid/graphics/RenderNode;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v1

    invoke-static {v0, v1}, Lf0/f;->t(Landroid/graphics/RenderNode;F)V

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    invoke-static {v0, p1}, Lf0/f;->v(Landroid/graphics/RenderNode;F)V

    :goto_0
    return-void
.end method

.method public final N()J
    .locals 2

    iget-wide v0, p0, Lf0/g;->o:J

    return-wide v0
.end method

.method public final a()F
    .locals 1

    iget v0, p0, Lf0/g;->h:F

    return v0
.end method

.method public final b(F)V
    .locals 1

    iput p1, p0, Lf0/g;->r:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->B(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final c(F)V
    .locals 1

    iput p1, p0, Lf0/g;->h:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lc0/a;->v(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final d()V
    .locals 4

    iget-boolean v0, p0, Lf0/g;->u:Z

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iget-boolean v3, p0, Lf0/g;->g:Z

    if-nez v3, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lf0/g;->g:Z

    if-eqz v0, :cond_1

    move v1, v2

    :cond_1
    iget-boolean v0, p0, Lf0/g;->v:Z

    if-eq v3, v0, :cond_2

    iput-boolean v3, p0, Lf0/g;->v:Z

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, v3}, Lf0/f;->k(Landroid/graphics/RenderNode;Z)V

    :cond_2
    iget-boolean v0, p0, Lf0/g;->w:Z

    if-eq v1, v0, :cond_3

    iput-boolean v1, p0, Lf0/g;->w:Z

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, v1}, Lc0/a;->n(Landroid/graphics/RenderNode;Z)V

    :cond_3
    return-void
.end method

.method public final e(F)V
    .locals 1

    iput p1, p0, Lf0/g;->s:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->C(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final f(F)V
    .locals 1

    iput p1, p0, Lf0/g;->m:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->D(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final g(F)V
    .locals 1

    iput p1, p0, Lf0/g;->j:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->e(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final h()V
    .locals 1

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lf0/f;->d(Landroid/graphics/RenderNode;)V

    return-void
.end method

.method public final i(F)V
    .locals 1

    iput p1, p0, Lf0/g;->l:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->z(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final j(F)V
    .locals 1

    iput p1, p0, Lf0/g;->k:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lc0/a;->m(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final l(Lc0/K;)V
    .locals 2

    iput-object p1, p0, Lf0/g;->x:Lc0/K;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    sget-object v0, Lf0/n;->a:Lf0/n;

    iget-object v1, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-virtual {v0, v1, p1}, Lf0/n;->a(Landroid/graphics/RenderNode;Lc0/K;)V

    :cond_0
    return-void
.end method

.method public final m(F)V
    .locals 1

    iput p1, p0, Lf0/g;->t:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->x(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final n()Z
    .locals 1

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0}, Lc0/a;->p(Landroid/graphics/RenderNode;)Z

    move-result v0

    return v0
.end method

.method public final o(F)V
    .locals 1

    iput p1, p0, Lf0/g;->q:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->r(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final p()F
    .locals 1

    iget v0, p0, Lf0/g;->j:F

    return v0
.end method

.method public final q(F)V
    .locals 1

    iput p1, p0, Lf0/g;->n:F

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v0, p1}, Lf0/f;->o(Landroid/graphics/RenderNode;F)V

    return-void
.end method

.method public final r()F
    .locals 1

    iget v0, p0, Lf0/g;->m:F

    return v0
.end method

.method public final s()Lc0/K;
    .locals 1

    iget-object v0, p0, Lf0/g;->x:Lc0/K;

    return-object v0
.end method

.method public final t()J
    .locals 2

    iget-wide v0, p0, Lf0/g;->p:J

    return-wide v0
.end method

.method public final u(J)V
    .locals 1

    iput-wide p1, p0, Lf0/g;->o:J

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p1, p2}, Lc0/p;->F(J)I

    move-result p1

    invoke-static {v0, p1}, Lf0/f;->f(Landroid/graphics/RenderNode;I)V

    return-void
.end method

.method public final v(Landroid/graphics/Outline;J)V
    .locals 0

    iget-object p2, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p2, p1}, Lf0/f;->j(Landroid/graphics/RenderNode;Landroid/graphics/Outline;)V

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lf0/g;->g:Z

    invoke-virtual {p0}, Lf0/g;->d()V

    return-void
.end method

.method public final w()F
    .locals 1

    iget v0, p0, Lf0/g;->t:F

    return v0
.end method

.method public final x(IJI)V
    .locals 4

    iget-object v0, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    const/16 v1, 0x20

    shr-long v1, p2, v1

    long-to-int v1, v1

    add-int/2addr v1, p1

    const-wide v2, 0xffffffffL

    and-long/2addr v2, p2

    long-to-int v2, v2

    add-int/2addr v2, p4

    invoke-static {v0, p1, p4, v1, v2}, Lf0/f;->h(Landroid/graphics/RenderNode;IIII)V

    invoke-static {p2, p3}, Lp3/d;->R(J)J

    move-result-wide p1

    iput-wide p1, p0, Lf0/g;->e:J

    return-void
.end method

.method public final y()F
    .locals 1

    iget v0, p0, Lf0/g;->l:F

    return v0
.end method

.method public final z(LP0/b;LP0/k;Lf0/b;LA/J;)V
    .locals 5

    iget-object v0, p0, Lf0/g;->c:Le0/b;

    iget-object v1, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {v1}, Lf0/f;->b(Landroid/graphics/RenderNode;)Landroid/graphics/RecordingCanvas;

    move-result-object v1

    :try_start_0
    iget-object v2, p0, Lf0/g;->b:Lc0/s;

    iget-object v3, v2, Lc0/s;->a:Lc0/c;

    iget-object v4, v3, Lc0/c;->a:Landroid/graphics/Canvas;

    iput-object v1, v3, Lc0/c;->a:Landroid/graphics/Canvas;

    iget-object v1, v0, Le0/b;->e:LI0/h;

    invoke-virtual {v1, p1}, LI0/h;->w(LP0/b;)V

    invoke-virtual {v1, p2}, LI0/h;->y(LP0/k;)V

    iput-object p3, v1, LI0/h;->f:Ljava/lang/Object;

    iget-wide p1, p0, Lf0/g;->e:J

    invoke-virtual {v1, p1, p2}, LI0/h;->z(J)V

    invoke-virtual {v1, v3}, LI0/h;->v(Lc0/r;)V

    invoke-virtual {p4, v0}, LA/J;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v2, Lc0/s;->a:Lc0/c;

    iput-object v4, p1, Lc0/c;->a:Landroid/graphics/Canvas;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p1, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p1}, Lf0/f;->A(Landroid/graphics/RenderNode;)V

    return-void

    :catchall_0
    move-exception p1

    iget-object p2, p0, Lf0/g;->d:Landroid/graphics/RenderNode;

    invoke-static {p2}, Lf0/f;->A(Landroid/graphics/RenderNode;)V

    throw p1
.end method
