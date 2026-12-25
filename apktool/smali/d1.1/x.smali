.class public final Ld1/x;
.super Landroid/view/WindowInsetsAnimation$Callback;
.source "SourceFile"


# instance fields
.field public final a:Lt/S;

.field public b:Ljava/util/ArrayList;

.field public final c:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Lt/S;)V
    .locals 1

    iget v0, p1, Lt/S;->e:I

    invoke-direct {p0, v0}, Landroid/view/WindowInsetsAnimation$Callback;-><init>(I)V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Ld1/x;->c:Ljava/util/HashMap;

    iput-object p1, p0, Ld1/x;->a:Lt/S;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/WindowInsetsAnimation;)Ld1/A;
    .locals 5

    iget-object v0, p0, Ld1/x;->c:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld1/A;

    if-nez v0, :cond_1

    new-instance v0, Ld1/A;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, Ld1/A;-><init>(ILandroid/view/animation/Interpolator;J)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_0

    new-instance v1, Ld1/y;

    invoke-direct {v1, p1}, Ld1/y;-><init>(Landroid/view/WindowInsetsAnimation;)V

    iput-object v1, v0, Ld1/A;->a:Ld1/z;

    :cond_0
    iget-object v1, p0, Ld1/x;->c:Ljava/util/HashMap;

    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object v0
.end method

.method public final onEnd(Landroid/view/WindowInsetsAnimation;)V
    .locals 2

    iget-object v0, p0, Ld1/x;->a:Lt/S;

    invoke-virtual {p0, p1}, Ld1/x;->a(Landroid/view/WindowInsetsAnimation;)Ld1/A;

    move-result-object v1

    invoke-virtual {v0, v1}, Lt/S;->b(Ld1/A;)V

    iget-object v0, p0, Ld1/x;->c:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final onPrepare(Landroid/view/WindowInsetsAnimation;)V
    .locals 1

    iget-object v0, p0, Ld1/x;->a:Lt/S;

    invoke-virtual {p0, p1}, Ld1/x;->a(Landroid/view/WindowInsetsAnimation;)Ld1/A;

    const/4 p1, 0x1

    iput-boolean p1, v0, Lt/S;->g:Z

    iput-boolean p1, v0, Lt/S;->h:Z

    return-void
.end method

.method public final onProgress(Landroid/view/WindowInsets;Ljava/util/List;)Landroid/view/WindowInsets;
    .locals 4

    iget-object v0, p0, Ld1/x;->b:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Ld1/x;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_1
    if-ltz v0, :cond_1

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Ld1/w;->g(Ljava/lang/Object;)Landroid/view/WindowInsetsAnimation;

    move-result-object v1

    invoke-virtual {p0, v1}, Ld1/x;->a(Landroid/view/WindowInsetsAnimation;)Ld1/A;

    move-result-object v2

    invoke-static {v1}, Ld1/w;->p(Landroid/view/WindowInsetsAnimation;)F

    move-result v1

    iget-object v3, v2, Ld1/A;->a:Ld1/z;

    invoke-virtual {v3, v1}, Ld1/z;->c(F)V

    iget-object v1, p0, Ld1/x;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_1
    iget-object p2, p0, Ld1/x;->a:Lt/S;

    const/4 v0, 0x0

    invoke-static {v0, p1}, Ld1/N;->b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;

    move-result-object p1

    iget-object p2, p2, Lt/S;->f:Lt/m0;

    invoke-static {p2, p1}, Lt/m0;->a(Lt/m0;Ld1/N;)V

    iget-boolean p2, p2, Lt/m0;->r:Z

    if-eqz p2, :cond_2

    sget-object p1, Ld1/N;->b:Ld1/N;

    :cond_2
    invoke-virtual {p1}, Ld1/N;->a()Landroid/view/WindowInsets;

    move-result-object p1

    return-object p1
.end method

.method public final onStart(Landroid/view/WindowInsetsAnimation;Landroid/view/WindowInsetsAnimation$Bounds;)Landroid/view/WindowInsetsAnimation$Bounds;
    .locals 2

    iget-object v0, p0, Ld1/x;->a:Lt/S;

    invoke-virtual {p0, p1}, Ld1/x;->a(Landroid/view/WindowInsetsAnimation;)Ld1/A;

    invoke-static {p2}, Ld1/w;->s(Landroid/view/WindowInsetsAnimation$Bounds;)Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {p1}, LX0/c;->c(Landroid/graphics/Insets;)LX0/c;

    move-result-object p1

    invoke-static {p2}, Ld1/w;->e(Landroid/view/WindowInsetsAnimation$Bounds;)Landroid/graphics/Insets;

    move-result-object p2

    invoke-static {p2}, LX0/c;->c(Landroid/graphics/Insets;)LX0/c;

    move-result-object p2

    const/4 v1, 0x0

    iput-boolean v1, v0, Lt/S;->g:Z

    invoke-static {}, Landroidx/media3/exoplayer/source/chunk/a;->s()V

    invoke-virtual {p1}, LX0/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-virtual {p2}, LX0/c;->d()Landroid/graphics/Insets;

    move-result-object p2

    invoke-static {p1, p2}, Landroidx/media3/exoplayer/source/chunk/a;->n(Landroid/graphics/Insets;Landroid/graphics/Insets;)Landroid/view/WindowInsetsAnimation$Bounds;

    move-result-object p1

    return-object p1
.end method
