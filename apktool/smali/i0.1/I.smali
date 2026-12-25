.class public final Li0/I;
.super Lh0/b;
.source "SourceFile"


# instance fields
.field public final h:LJ/j0;

.field public final i:LJ/j0;

.field public final j:Li0/E;

.field public final k:LJ/g0;

.field public l:F

.field public m:Lc0/l;

.field public n:I


# direct methods
.method public constructor <init>(Li0/c;)V
    .locals 3

    invoke-direct {p0}, Lh0/b;-><init>()V

    new-instance v0, Lb0/f;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lb0/f;-><init>(J)V

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Li0/I;->h:LJ/j0;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Li0/I;->i:LJ/j0;

    new-instance v0, Li0/E;

    invoke-direct {v0, p1}, Li0/E;-><init>(Li0/c;)V

    new-instance p1, LA/z;

    const/16 v1, 0x16

    invoke-direct {p1, v1, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    iput-object p1, v0, Li0/E;->f:LE2/m;

    iput-object v0, p0, Li0/I;->j:Li0/E;

    const/4 p1, 0x0

    invoke-static {p1}, LJ/d;->M(I)LJ/g0;

    move-result-object p1

    iput-object p1, p0, Li0/I;->k:LJ/g0;

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, Li0/I;->l:F

    const/4 p1, -0x1

    iput p1, p0, Li0/I;->n:I

    return-void
.end method


# virtual methods
.method public final b(F)V
    .locals 0

    iput p1, p0, Li0/I;->l:F

    return-void
.end method

.method public final e(Lc0/l;)V
    .locals 0

    iput-object p1, p0, Li0/I;->m:Lc0/l;

    return-void
.end method

.method public final h()J
    .locals 2

    iget-object v0, p0, Li0/I;->h:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb0/f;

    iget-wide v0, v0, Lb0/f;->a:J

    return-wide v0
.end method

.method public final i(Lu0/F;)V
    .locals 10

    iget-object v0, p0, Li0/I;->m:Lc0/l;

    iget-object v1, p0, Li0/I;->j:Li0/E;

    if-nez v0, :cond_0

    iget-object v0, v1, Li0/E;->g:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc0/l;

    :cond_0
    iget-object v2, p0, Li0/I;->i:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p1}, Lu0/F;->getLayoutDirection()LP0/k;

    move-result-object v2

    sget-object v3, LP0/k;->e:LP0/k;

    if-ne v2, v3, :cond_1

    iget-object v2, p1, Lu0/F;->d:Le0/b;

    invoke-interface {v2}, Le0/d;->W()J

    move-result-wide v3

    iget-object v2, v2, Le0/b;->e:LI0/h;

    invoke-virtual {v2}, LI0/h;->o()J

    move-result-wide v5

    invoke-virtual {v2}, LI0/h;->j()Lc0/r;

    move-result-object v7

    invoke-interface {v7}, Lc0/r;->n()V

    :try_start_0
    iget-object v7, v2, LI0/h;->e:Ljava/lang/Object;

    check-cast v7, LA/G;

    const/high16 v8, -0x40800000    # -1.0f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual {v7, v8, v9, v3, v4}, LA/G;->x(FFJ)V

    iget v3, p0, Li0/I;->l:F

    invoke-virtual {v1, p1, v3, v0}, Li0/E;->e(Le0/d;FLc0/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v2, v5, v6}, Lm0/a;->j(LI0/h;J)V

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {v2, v5, v6}, Lm0/a;->j(LI0/h;J)V

    throw p1

    :cond_1
    iget v2, p0, Li0/I;->l:F

    invoke-virtual {v1, p1, v2, v0}, Li0/E;->e(Le0/d;FLc0/l;)V

    :goto_0
    iget-object p1, p0, Li0/I;->k:LJ/g0;

    invoke-virtual {p1}, LJ/g0;->f()I

    move-result p1

    iput p1, p0, Li0/I;->n:I

    return-void
.end method
