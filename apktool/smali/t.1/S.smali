.class public final Lt/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Ld1/e;
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public d:Landroid/view/WindowInsets;

.field public final e:I

.field public final f:Lt/m0;

.field public g:Z

.field public h:Z

.field public i:Ld1/N;


# direct methods
.method public constructor <init>(Lt/m0;)V
    .locals 1

    iget-boolean v0, p1, Lt/m0;->r:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput v0, p0, Lt/S;->e:I

    iput-object p1, p0, Lt/S;->f:Lt/m0;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Ld1/N;)Ld1/N;
    .locals 5

    iput-object p2, p0, Lt/S;->i:Ld1/N;

    iget-object v0, p0, Lt/S;->f:Lt/m0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p2, Ld1/N;->a:Ld1/K;

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Ld1/K;->f(I)LX0/c;

    move-result-object v3

    invoke-static {v3}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v3

    iget-object v4, v0, Lt/m0;->p:Lt/k0;

    invoke-virtual {v4, v3}, Lt/k0;->f(Lt/U;)V

    iget-boolean v3, p0, Lt/S;->g:Z

    if-eqz v3, :cond_0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-ne v1, v2, :cond_1

    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    iget-boolean p1, p0, Lt/S;->h:Z

    if-nez p1, :cond_1

    invoke-virtual {v1, v2}, Ld1/K;->f(I)LX0/c;

    move-result-object p1

    invoke-static {p1}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object p1

    iget-object v1, v0, Lt/m0;->q:Lt/k0;

    invoke-virtual {v1, p1}, Lt/k0;->f(Lt/U;)V

    invoke-static {v0, p2}, Lt/m0;->a(Lt/m0;Ld1/N;)V

    :cond_1
    :goto_0
    iget-boolean p1, v0, Lt/m0;->r:Z

    if-eqz p1, :cond_2

    sget-object p2, Ld1/N;->b:Ld1/N;

    :cond_2
    return-object p2
.end method

.method public final b(Ld1/A;)V
    .locals 5

    const/4 v0, 0x0

    iput-boolean v0, p0, Lt/S;->g:Z

    iput-boolean v0, p0, Lt/S;->h:Z

    iget-object v0, p0, Lt/S;->i:Ld1/N;

    iget-object p1, p1, Ld1/A;->a:Ld1/z;

    invoke-virtual {p1}, Ld1/z;->a()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long p1, v1, v3

    if-eqz p1, :cond_0

    if-eqz v0, :cond_0

    iget-object p1, p0, Lt/S;->f:Lt/m0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v0, Ld1/N;->a:Ld1/K;

    const/16 v2, 0x8

    invoke-virtual {v1, v2}, Ld1/K;->f(I)LX0/c;

    move-result-object v3

    invoke-static {v3}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v3

    iget-object v4, p1, Lt/m0;->q:Lt/k0;

    invoke-virtual {v4, v3}, Lt/k0;->f(Lt/U;)V

    invoke-virtual {v1, v2}, Ld1/K;->f(I)LX0/c;

    move-result-object v1

    invoke-static {v1}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v1

    iget-object v2, p1, Lt/m0;->p:Lt/k0;

    invoke-virtual {v2, v1}, Lt/k0;->f(Lt/U;)V

    invoke-static {p1, v0}, Lt/m0;->a(Lt/m0;Ld1/N;)V

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, Lt/S;->i:Ld1/N;

    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0

    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public final run()V
    .locals 4

    iget-boolean v0, p0, Lt/S;->g:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Lt/S;->g:Z

    iput-boolean v0, p0, Lt/S;->h:Z

    iget-object v0, p0, Lt/S;->i:Ld1/N;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lt/S;->f:Lt/m0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v0, Ld1/N;->a:Ld1/K;

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Ld1/K;->f(I)LX0/c;

    move-result-object v2

    invoke-static {v2}, Lt/b;->k(LX0/c;)Lt/U;

    move-result-object v2

    iget-object v3, v1, Lt/m0;->q:Lt/k0;

    invoke-virtual {v3, v2}, Lt/k0;->f(Lt/U;)V

    invoke-static {v1, v0}, Lt/m0;->a(Lt/m0;Ld1/N;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lt/S;->i:Ld1/N;

    :cond_0
    return-void
.end method
