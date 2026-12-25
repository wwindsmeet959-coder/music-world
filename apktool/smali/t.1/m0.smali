.class public final Lt/m0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final u:Ljava/util/WeakHashMap;


# instance fields
.field public final a:Lt/a;

.field public final b:Lt/a;

.field public final c:Lt/a;

.field public final d:Lt/a;

.field public final e:Lt/a;

.field public final f:Lt/a;

.field public final g:Lt/a;

.field public final h:Lt/a;

.field public final i:Lt/a;

.field public final j:Lt/k0;

.field public final k:Lt/k0;

.field public final l:Lt/k0;

.field public final m:Lt/k0;

.field public final n:Lt/k0;

.field public final o:Lt/k0;

.field public final p:Lt/k0;

.field public final q:Lt/k0;

.field public final r:Z

.field public s:I

.field public final t:Lt/S;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    sput-object v0, Lt/m0;->u:Ljava/util/WeakHashMap;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 16

    move-object/from16 v0, p0

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    const-string v1, "captionBar"

    const/4 v2, 0x4

    invoke-static {v2, v1}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->a:Lt/a;

    const/16 v1, 0x80

    const-string v3, "displayCutout"

    invoke-static {v1, v3}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->b:Lt/a;

    const-string v3, "ime"

    const/16 v4, 0x8

    invoke-static {v4, v3}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v3

    iput-object v3, v0, Lt/m0;->c:Lt/a;

    const/16 v5, 0x20

    const-string v6, "mandatorySystemGestures"

    invoke-static {v5, v6}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v5

    iput-object v5, v0, Lt/m0;->d:Lt/a;

    const-string v6, "navigationBars"

    const/4 v7, 0x2

    invoke-static {v7, v6}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v6

    iput-object v6, v0, Lt/m0;->e:Lt/a;

    const-string v6, "statusBars"

    const/4 v8, 0x1

    invoke-static {v8, v6}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v6

    iput-object v6, v0, Lt/m0;->f:Lt/a;

    const-string v6, "systemBars"

    const/4 v9, 0x7

    invoke-static {v9, v6}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v6

    iput-object v6, v0, Lt/m0;->g:Lt/a;

    const/16 v10, 0x10

    const-string v11, "systemGestures"

    invoke-static {v10, v11}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v10

    iput-object v10, v0, Lt/m0;->h:Lt/a;

    const-string v11, "tappableElement"

    const/16 v12, 0x40

    invoke-static {v12, v11}, Lt/g0;->d(ILjava/lang/String;)Lt/a;

    move-result-object v11

    iput-object v11, v0, Lt/m0;->i:Lt/a;

    sget-object v13, LX0/c;->e:LX0/c;

    new-instance v14, Lt/k0;

    invoke-static {v13}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v13

    const-string v15, "waterfall"

    invoke-direct {v14, v13, v15}, Lt/k0;-><init>(Lt/U;Ljava/lang/String;)V

    iput-object v14, v0, Lt/m0;->j:Lt/k0;

    new-instance v13, Lt/i0;

    invoke-direct {v13, v6, v3}, Lt/i0;-><init>(Lt/l0;Lt/l0;)V

    new-instance v3, Lt/i0;

    invoke-direct {v3, v13, v1}, Lt/i0;-><init>(Lt/l0;Lt/l0;)V

    new-instance v1, Lt/i0;

    invoke-direct {v1, v11, v5}, Lt/i0;-><init>(Lt/l0;Lt/l0;)V

    new-instance v3, Lt/i0;

    invoke-direct {v3, v1, v10}, Lt/i0;-><init>(Lt/l0;Lt/l0;)V

    new-instance v1, Lt/i0;

    invoke-direct {v1, v3, v14}, Lt/i0;-><init>(Lt/l0;Lt/l0;)V

    const-string v1, "captionBarIgnoringVisibility"

    invoke-static {v2, v1}, Lt/g0;->e(ILjava/lang/String;)Lt/k0;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->k:Lt/k0;

    const-string v1, "navigationBarsIgnoringVisibility"

    invoke-static {v7, v1}, Lt/g0;->e(ILjava/lang/String;)Lt/k0;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->l:Lt/k0;

    const-string v1, "statusBarsIgnoringVisibility"

    invoke-static {v8, v1}, Lt/g0;->e(ILjava/lang/String;)Lt/k0;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->m:Lt/k0;

    const-string v1, "systemBarsIgnoringVisibility"

    invoke-static {v9, v1}, Lt/g0;->e(ILjava/lang/String;)Lt/k0;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->n:Lt/k0;

    const-string v1, "tappableElementIgnoringVisibility"

    invoke-static {v12, v1}, Lt/g0;->e(ILjava/lang/String;)Lt/k0;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->o:Lt/k0;

    const-string v1, "imeAnimationTarget"

    invoke-static {v4, v1}, Lt/g0;->e(ILjava/lang/String;)Lt/k0;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->p:Lt/k0;

    const-string v1, "imeAnimationSource"

    invoke-static {v4, v1}, Lt/g0;->e(ILjava/lang/String;)Lt/k0;

    move-result-object v1

    iput-object v1, v0, Lt/m0;->q:Lt/k0;

    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v2, v1, Landroid/view/View;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v1, Landroid/view/View;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    if-eqz v1, :cond_1

    const v2, 0x7f07002e

    invoke-virtual {v1, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v3

    :goto_1
    instance-of v2, v1, Ljava/lang/Boolean;

    if-eqz v2, :cond_2

    move-object v3, v1

    check-cast v3, Ljava/lang/Boolean;

    :cond_2
    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    :cond_3
    iput-boolean v8, v0, Lt/m0;->r:Z

    new-instance v1, Lt/S;

    invoke-direct {v1, v0}, Lt/S;-><init>(Lt/m0;)V

    iput-object v1, v0, Lt/m0;->t:Lt/S;

    return-void
.end method

.method public static a(Lt/m0;Ld1/N;)V
    .locals 5

    iget-object v0, p0, Lt/m0;->a:Lt/a;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->c:Lt/a;

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->b:Lt/a;

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->e:Lt/a;

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->f:Lt/a;

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->g:Lt/a;

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->h:Lt/a;

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->i:Lt/a;

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->d:Lt/a;

    invoke-virtual {v0, p1, v1}, Lt/a;->f(Ld1/N;I)V

    iget-object v0, p0, Lt/m0;->k:Lt/k0;

    iget-object v2, p1, Ld1/N;->a:Ld1/K;

    const/4 v3, 0x4

    invoke-virtual {v2, v3}, Ld1/K;->g(I)LX0/c;

    move-result-object v2

    invoke-static {v2}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v2

    invoke-virtual {v0, v2}, Lt/k0;->f(Lt/U;)V

    iget-object v0, p0, Lt/m0;->l:Lt/k0;

    iget-object v2, p1, Ld1/N;->a:Ld1/K;

    const/4 v3, 0x2

    invoke-virtual {v2, v3}, Ld1/K;->g(I)LX0/c;

    move-result-object v2

    invoke-static {v2}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v2

    invoke-virtual {v0, v2}, Lt/k0;->f(Lt/U;)V

    iget-object v0, p0, Lt/m0;->m:Lt/k0;

    iget-object v2, p1, Ld1/N;->a:Ld1/K;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Ld1/K;->g(I)LX0/c;

    move-result-object v2

    invoke-static {v2}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v2

    invoke-virtual {v0, v2}, Lt/k0;->f(Lt/U;)V

    iget-object v0, p0, Lt/m0;->n:Lt/k0;

    iget-object v2, p1, Ld1/N;->a:Ld1/K;

    const/4 v4, 0x7

    invoke-virtual {v2, v4}, Ld1/K;->g(I)LX0/c;

    move-result-object v2

    invoke-static {v2}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v2

    invoke-virtual {v0, v2}, Lt/k0;->f(Lt/U;)V

    iget-object v0, p0, Lt/m0;->o:Lt/k0;

    iget-object v2, p1, Ld1/N;->a:Ld1/K;

    const/16 v4, 0x40

    invoke-virtual {v2, v4}, Ld1/K;->g(I)LX0/c;

    move-result-object v2

    invoke-static {v2}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v2

    invoke-virtual {v0, v2}, Lt/k0;->f(Lt/U;)V

    iget-object p1, p1, Ld1/N;->a:Ld1/K;

    invoke-virtual {p1}, Ld1/K;->e()Ld1/c;

    move-result-object p1

    if-eqz p1, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v0, v2, :cond_0

    iget-object p1, p1, Ld1/c;->a:Landroid/view/DisplayCutout;

    invoke-static {p1}, LY0/a;->d(Landroid/view/DisplayCutout;)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LX0/c;->c(Landroid/graphics/Insets;)LX0/c;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, LX0/c;->e:LX0/c;

    :goto_0
    iget-object p0, p0, Lt/m0;->j:Lt/k0;

    invoke-static {p1}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object p1

    invoke-virtual {p0, p1}, Lt/k0;->f(Lt/U;)V

    :cond_1
    sget-object p0, LT/p;->b:Ljava/lang/Object;

    monitor-enter p0

    :try_start_0
    sget-object p1, LT/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LT/c;

    iget-object p1, p1, LT/d;->h:Ll/D;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ll/D;->h()Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, v3, :cond_2

    move v1, v3

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_2
    :goto_1
    monitor-exit p0

    if-eqz v1, :cond_3

    invoke-static {}, LT/p;->a()V

    :cond_3
    return-void

    :goto_2
    monitor-exit p0

    throw p1
.end method
