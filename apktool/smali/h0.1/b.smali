.class public abstract Lh0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public d:LT2/I;

.field public e:Lc0/l;

.field public f:F

.field public g:LP0/k;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lh0/b;->f:F

    sget-object v0, LP0/k;->d:LP0/k;

    iput-object v0, p0, Lh0/b;->g:LP0/k;

    return-void
.end method


# virtual methods
.method public abstract b(F)V
.end method

.method public abstract e(Lc0/l;)V
.end method

.method public f(LP0/k;)V
    .locals 0

    return-void
.end method

.method public final g(Lu0/F;JFLc0/l;)V
    .locals 4

    iget v0, p0, Lh0/b;->f:F

    cmpg-float v0, v0, p4

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p4}, Lh0/b;->b(F)V

    iput p4, p0, Lh0/b;->f:F

    :goto_0
    iget-object v0, p0, Lh0/b;->e:Lc0/l;

    invoke-static {v0, p5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0, p5}, Lh0/b;->e(Lc0/l;)V

    iput-object p5, p0, Lh0/b;->e:Lc0/l;

    :cond_1
    invoke-virtual {p1}, Lu0/F;->getLayoutDirection()LP0/k;

    move-result-object p5

    iget-object v0, p0, Lh0/b;->g:LP0/k;

    if-eq v0, p5, :cond_2

    invoke-virtual {p0, p5}, Lh0/b;->f(LP0/k;)V

    iput-object p5, p0, Lh0/b;->g:LP0/k;

    :cond_2
    iget-object p5, p1, Lu0/F;->d:Le0/b;

    invoke-interface {p5}, Le0/d;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, Lb0/f;->e(J)F

    move-result v0

    invoke-static {p2, p3}, Lb0/f;->e(J)F

    move-result v1

    sub-float/2addr v0, v1

    invoke-interface {p5}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v1

    invoke-static {p2, p3}, Lb0/f;->b(J)F

    move-result v2

    sub-float/2addr v1, v2

    iget-object v2, p5, Le0/b;->e:LI0/h;

    iget-object v2, v2, LI0/h;->e:Ljava/lang/Object;

    check-cast v2, LA/G;

    const/4 v3, 0x0

    invoke-virtual {v2, v3, v3, v0, v1}, LA/G;->n(FFFF)V

    cmpl-float p4, p4, v3

    const/high16 v2, -0x80000000

    if-lez p4, :cond_3

    :try_start_0
    invoke-static {p2, p3}, Lb0/f;->e(J)F

    move-result p4

    cmpl-float p4, p4, v3

    if-lez p4, :cond_3

    invoke-static {p2, p3}, Lb0/f;->b(J)F

    move-result p2

    cmpl-float p2, p2, v3

    if-lez p2, :cond_3

    invoke-virtual {p0, p1}, Lh0/b;->i(Lu0/F;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    iget-object p2, p5, Le0/b;->e:LI0/h;

    iget-object p2, p2, LI0/h;->e:Ljava/lang/Object;

    check-cast p2, LA/G;

    neg-float p3, v0

    neg-float p4, v1

    invoke-virtual {p2, v2, v2, p3, p4}, LA/G;->n(FFFF)V

    throw p1

    :cond_3
    :goto_1
    iget-object p1, p5, Le0/b;->e:LI0/h;

    iget-object p1, p1, LI0/h;->e:Ljava/lang/Object;

    check-cast p1, LA/G;

    neg-float p2, v0

    neg-float p3, v1

    invoke-virtual {p1, v2, v2, p2, p3}, LA/G;->n(FFFF)V

    return-void
.end method

.method public abstract h()J
.end method

.method public abstract i(Lu0/F;)V
.end method
