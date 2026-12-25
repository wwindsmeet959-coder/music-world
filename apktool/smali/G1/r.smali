.class public final LG1/r;
.super Lh0/b;
.source "SourceFile"

# interfaces
.implements LJ/A0;


# static fields
.field public static final w:LG1/c;


# instance fields
.field public h:LV2/c;

.field public final i:LT2/Q;

.field public final j:LJ/j0;

.field public final k:LJ/f0;

.field public final l:LJ/j0;

.field public m:LG1/i;

.field public n:Lh0/b;

.field public o:LD2/c;

.field public p:LD2/c;

.field public q:Ls0/j;

.field public r:I

.field public s:Z

.field public final t:LJ/j0;

.field public final u:LJ/j0;

.field public final v:LJ/j0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LG1/c;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LG1/c;-><init>(I)V

    sput-object v0, LG1/r;->w:LG1/c;

    return-void
.end method

.method public constructor <init>(LP1/i;LF1/l;)V
    .locals 3

    invoke-direct {p0}, Lh0/b;-><init>()V

    new-instance v0, Lb0/f;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lb0/f;-><init>(J)V

    invoke-static {v0}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v0

    iput-object v0, p0, LG1/r;->i:LT2/Q;

    sget-object v0, LJ/W;->i:LJ/W;

    const/4 v1, 0x0

    invoke-static {v1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v2

    iput-object v2, p0, LG1/r;->j:LJ/j0;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v2}, LJ/d;->L(F)LJ/f0;

    move-result-object v2

    iput-object v2, p0, LG1/r;->k:LJ/f0;

    invoke-static {v1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v1

    iput-object v1, p0, LG1/r;->l:LJ/j0;

    sget-object v1, LG1/e;->a:LG1/e;

    iput-object v1, p0, LG1/r;->m:LG1/i;

    sget-object v2, LG1/r;->w:LG1/c;

    iput-object v2, p0, LG1/r;->o:LD2/c;

    sget-object v2, Ls0/i;->b:Ls0/L;

    iput-object v2, p0, LG1/r;->q:Ls0/j;

    const/4 v2, 0x1

    iput v2, p0, LG1/r;->r:I

    invoke-static {v1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v1

    iput-object v1, p0, LG1/r;->t:LJ/j0;

    invoke-static {p1, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LG1/r;->u:LJ/j0;

    invoke-static {p2, v0}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LG1/r;->v:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    const-string v0, "AsyncImagePainter.onRemembered"

    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, LG1/r;->h:LV2/c;

    if-nez v0, :cond_4

    invoke-static {}, LQ2/y;->b()LQ2/m0;

    move-result-object v0

    sget-object v1, LQ2/F;->a:LX2/e;

    sget-object v1, LV2/n;->a:LR2/d;

    iget-object v1, v1, LR2/d;->i:LR2/d;

    invoke-static {v0, v1}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object v0

    invoke-static {v0}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object v0

    iput-object v0, p0, LG1/r;->h:LV2/c;

    iget-object v1, p0, LG1/r;->n:Lh0/b;

    instance-of v2, v1, LJ/A0;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v1, LJ/A0;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_1

    invoke-interface {v1}, LJ/A0;->a()V

    :cond_1
    iget-boolean v1, p0, LG1/r;->s:Z

    if-eqz v1, :cond_3

    iget-object v0, p0, LG1/r;->u:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP1/i;

    invoke-static {v0}, LP1/i;->a(LP1/i;)LP1/h;

    move-result-object v0

    iget-object v1, p0, LG1/r;->v:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF1/l;

    iget-object v1, v1, LF1/l;->b:LP1/c;

    iput-object v1, v0, LP1/h;->b:LP1/c;

    iput-object v3, v0, LP1/h;->s:LQ1/f;

    invoke-virtual {v0}, LP1/h;->a()LP1/i;

    move-result-object v0

    new-instance v1, LG1/g;

    iget-object v0, v0, LP1/i;->B:LP1/c;

    iget-object v0, v0, LP1/c;->j:Landroid/graphics/drawable/Drawable;

    sget-object v2, LS1/d;->a:LP1/c;

    if-eqz v0, :cond_2

    invoke-virtual {p0, v0}, LG1/r;->j(Landroid/graphics/drawable/Drawable;)Lh0/b;

    move-result-object v3

    :cond_2
    invoke-direct {v1, v3}, LG1/g;-><init>(Lh0/b;)V

    invoke-virtual {p0, v1}, LG1/r;->k(LG1/i;)V

    goto :goto_1

    :cond_3
    new-instance v1, LG1/m;

    invoke-direct {v1, p0, v3}, LG1/m;-><init>(LG1/r;Lu2/d;)V

    const/4 v2, 0x3

    invoke-static {v0, v3, v3, v1, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public final b(F)V
    .locals 1

    iget-object v0, p0, LG1/r;->k:LJ/f0;

    invoke-virtual {v0, p1}, LJ/f0;->i(F)V

    return-void
.end method

.method public final c()V
    .locals 3

    iget-object v0, p0, LG1/r;->h:LV2/c;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0, v1}, LQ2/y;->c(LQ2/w;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, LG1/r;->h:LV2/c;

    iget-object v0, p0, LG1/r;->n:Lh0/b;

    instance-of v2, v0, LJ/A0;

    if-eqz v2, :cond_1

    move-object v1, v0

    check-cast v1, LJ/A0;

    :cond_1
    if-eqz v1, :cond_2

    invoke-interface {v1}, LJ/A0;->c()V

    :cond_2
    return-void
.end method

.method public final d()V
    .locals 3

    iget-object v0, p0, LG1/r;->h:LV2/c;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0, v1}, LQ2/y;->c(LQ2/w;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, LG1/r;->h:LV2/c;

    iget-object v0, p0, LG1/r;->n:Lh0/b;

    instance-of v2, v0, LJ/A0;

    if-eqz v2, :cond_1

    move-object v1, v0

    check-cast v1, LJ/A0;

    :cond_1
    if-eqz v1, :cond_2

    invoke-interface {v1}, LJ/A0;->d()V

    :cond_2
    return-void
.end method

.method public final e(Lc0/l;)V
    .locals 1

    iget-object v0, p0, LG1/r;->l:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final h()J
    .locals 2

    iget-object v0, p0, LG1/r;->j:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh0/b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh0/b;->h()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    :goto_0
    return-wide v0
.end method

.method public final i(Lu0/F;)V
    .locals 8

    iget-object v0, p1, Lu0/F;->d:Le0/b;

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    new-instance v3, Lb0/f;

    invoke-direct {v3, v1, v2}, Lb0/f;-><init>(J)V

    iget-object v1, p0, LG1/r;->i:LT2/Q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v3}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v1, p0, LG1/r;->j:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lh0/b;

    if-eqz v2, :cond_0

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v4

    iget-object v0, p0, LG1/r;->k:LJ/f0;

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v6

    iget-object v0, p0, LG1/r;->l:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lc0/l;

    move-object v3, p1

    invoke-virtual/range {v2 .. v7}, Lh0/b;->g(Lu0/F;JFLc0/l;)V

    :cond_0
    return-void
.end method

.method public final j(Landroid/graphics/drawable/Drawable;)Lh0/b;
    .locals 7

    instance-of v0, p1, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v0, :cond_0

    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object p1

    new-instance v1, Lc0/g;

    invoke-direct {v1, p1}, Lc0/g;-><init>(Landroid/graphics/Bitmap;)V

    iget v6, p0, LG1/r;->r:I

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p1

    invoke-static {v0, p1}, Lp3/d;->f(II)J

    move-result-wide v4

    new-instance p1, Lh0/a;

    const-wide/16 v2, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v5}, Lh0/a;-><init>(Lc0/g;JJ)V

    iput v6, p1, Lh0/a;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, LX1/b;

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    invoke-direct {v0, p1}, LX1/b;-><init>(Landroid/graphics/drawable/Drawable;)V

    move-object p1, v0

    :goto_0
    return-object p1
.end method

.method public final k(LG1/i;)V
    .locals 13

    iget-object v0, p0, LG1/r;->m:LG1/i;

    iget-object v1, p0, LG1/r;->o:LD2/c;

    invoke-interface {v1, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LG1/i;

    iput-object p1, p0, LG1/r;->m:LG1/i;

    iget-object v1, p0, LG1/r;->t:LJ/j0;

    invoke-virtual {v1, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    instance-of v1, p1, LG1/h;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, LG1/h;

    iget-object v1, v1, LG1/h;->b:LP1/p;

    goto :goto_0

    :cond_0
    instance-of v1, p1, LG1/f;

    if-eqz v1, :cond_4

    move-object v1, p1

    check-cast v1, LG1/f;

    iget-object v1, v1, LG1/f;->b:LP1/e;

    :goto_0
    invoke-virtual {v1}, LP1/j;->a()LP1/i;

    move-result-object v3

    iget-object v3, v3, LP1/i;->i:LR1/b;

    sget-object v4, LG1/t;->a:LG1/s;

    invoke-virtual {v3, v4, v1}, LR1/b;->a(LG1/s;LP1/j;)LR1/d;

    move-result-object v3

    instance-of v4, v3, LR1/a;

    if-eqz v4, :cond_4

    invoke-virtual {v0}, LG1/i;->a()Lh0/b;

    move-result-object v4

    instance-of v5, v0, LG1/g;

    if-eqz v5, :cond_1

    move-object v7, v4

    goto :goto_1

    :cond_1
    move-object v7, v2

    :goto_1
    invoke-virtual {p1}, LG1/i;->a()Lh0/b;

    move-result-object v8

    iget-object v9, p0, LG1/r;->q:Ls0/j;

    check-cast v3, LR1/a;

    instance-of v4, v1, LP1/p;

    if-eqz v4, :cond_3

    check-cast v1, LP1/p;

    iget-boolean v1, v1, LP1/p;->g:Z

    if-nez v1, :cond_2

    goto :goto_3

    :cond_2
    const/4 v1, 0x0

    :goto_2
    move v11, v1

    goto :goto_4

    :cond_3
    :goto_3
    const/4 v1, 0x1

    goto :goto_2

    :goto_4
    new-instance v1, LG1/z;

    const/4 v12, 0x0

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v10, 0x0

    move-object v6, v1

    invoke-direct/range {v6 .. v12}, LG1/z;-><init>(Lh0/b;Lh0/b;Ls0/j;IZZ)V

    goto :goto_5

    :cond_4
    move-object v1, v2

    :goto_5
    if-eqz v1, :cond_5

    goto :goto_6

    :cond_5
    invoke-virtual {p1}, LG1/i;->a()Lh0/b;

    move-result-object v1

    :goto_6
    iput-object v1, p0, LG1/r;->n:Lh0/b;

    iget-object v3, p0, LG1/r;->j:LJ/j0;

    invoke-virtual {v3, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v1, p0, LG1/r;->h:LV2/c;

    if-eqz v1, :cond_9

    invoke-virtual {v0}, LG1/i;->a()Lh0/b;

    move-result-object v1

    invoke-virtual {p1}, LG1/i;->a()Lh0/b;

    move-result-object v3

    if-eq v1, v3, :cond_9

    invoke-virtual {v0}, LG1/i;->a()Lh0/b;

    move-result-object v0

    instance-of v1, v0, LJ/A0;

    if-eqz v1, :cond_6

    check-cast v0, LJ/A0;

    goto :goto_7

    :cond_6
    move-object v0, v2

    :goto_7
    if-eqz v0, :cond_7

    invoke-interface {v0}, LJ/A0;->d()V

    :cond_7
    invoke-virtual {p1}, LG1/i;->a()Lh0/b;

    move-result-object v0

    instance-of v1, v0, LJ/A0;

    if-eqz v1, :cond_8

    move-object v2, v0

    check-cast v2, LJ/A0;

    :cond_8
    if-eqz v2, :cond_9

    invoke-interface {v2}, LJ/A0;->a()V

    :cond_9
    iget-object v0, p0, LG1/r;->p:LD2/c;

    if-eqz v0, :cond_a

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    return-void
.end method
