.class public final Ld1/h;
.super LA/G;
.source "SourceFile"


# instance fields
.field public f:Landroid/view/View;


# virtual methods
.method public final m()V
    .locals 6

    iget-object v0, p0, Ld1/h;->f:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/a;->p(Landroid/view/View;)Landroid/view/WindowInsetsController;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_2

    new-instance v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    new-instance v4, Ld1/g;

    invoke-direct {v4, v2}, Ld1/g;-><init>(Ljava/util/concurrent/atomic/AtomicBoolean;)V

    invoke-static {v1, v4}, Landroidx/media3/exoplayer/source/chunk/a;->x(Landroid/view/WindowInsetsController;Ld1/g;)V

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-nez v2, :cond_1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v5, "input_method"

    invoke-virtual {v2, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v0

    invoke-virtual {v2, v0, v3}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    :cond_1
    invoke-static {v1, v4}, Landroidx/media3/exoplayer/source/chunk/a;->B(Landroid/view/WindowInsetsController;Ld1/g;)V

    invoke-static {}, Landroidx/media3/exoplayer/source/chunk/a;->a()I

    move-result v0

    invoke-static {v1, v0}, Landroidx/media3/exoplayer/source/chunk/a;->A(Landroid/view/WindowInsetsController;I)V

    goto :goto_1

    :cond_2
    invoke-super {p0}, LA/G;->m()V

    :goto_1
    return-void
.end method

.method public final z()V
    .locals 3

    iget-object v0, p0, Ld1/h;->f:Landroid/view/View;

    if-eqz v0, :cond_0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-ge v1, v2, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "input_method"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v1}, Landroid/view/inputmethod/InputMethodManager;->isActive()Z

    :cond_0
    if-eqz v0, :cond_1

    invoke-static {v0}, Landroidx/media3/exoplayer/source/chunk/a;->p(Landroid/view/View;)Landroid/view/WindowInsetsController;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-static {}, Landroidx/media3/exoplayer/source/chunk/a;->a()I

    move-result v1

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/source/chunk/a;->w(Landroid/view/WindowInsetsController;I)V

    :cond_2
    invoke-super {p0}, LA/G;->z()V

    return-void
.end method
