.class public Ld1/C;
.super Ld1/E;
.source "SourceFile"


# instance fields
.field public final c:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ld1/E;-><init>()V

    .line 2
    invoke-static {}, Lb1/a;->c()Landroid/view/WindowInsets$Builder;

    move-result-object v0

    iput-object v0, p0, Ld1/C;->c:Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public constructor <init>(Ld1/N;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Ld1/E;-><init>(Ld1/N;)V

    .line 4
    invoke-virtual {p1}, Ld1/N;->a()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    invoke-static {p1}, Lc0/a;->h(Landroid/view/WindowInsets;)Landroid/view/WindowInsets$Builder;

    move-result-object p1

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lb1/a;->c()Landroid/view/WindowInsets$Builder;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Ld1/C;->c:Landroid/view/WindowInsets$Builder;

    return-void
.end method


# virtual methods
.method public b()Ld1/N;
    .locals 3

    invoke-virtual {p0}, Ld1/E;->a()V

    iget-object v0, p0, Ld1/C;->c:Landroid/view/WindowInsets$Builder;

    invoke-static {v0}, Lb1/a;->d(Landroid/view/WindowInsets$Builder;)Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ld1/N;->b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;

    move-result-object v0

    iget-object v1, p0, Ld1/E;->b:[LX0/c;

    iget-object v2, v0, Ld1/N;->a:Ld1/K;

    invoke-virtual {v2, v1}, Ld1/K;->p([LX0/c;)V

    return-object v0
.end method

.method public d(LX0/c;)V
    .locals 1

    iget-object v0, p0, Ld1/C;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LX0/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, Lc0/a;->A(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public e(LX0/c;)V
    .locals 1

    iget-object v0, p0, Ld1/C;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LX0/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, Lc0/a;->w(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public f(LX0/c;)V
    .locals 1

    iget-object v0, p0, Ld1/C;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LX0/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, Lc0/a;->o(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method

.method public g(LX0/c;)V
    .locals 1

    iget-object v0, p0, Ld1/C;->c:Landroid/view/WindowInsets$Builder;

    invoke-virtual {p1}, LX0/c;->d()Landroid/graphics/Insets;

    move-result-object p1

    invoke-static {v0, p1}, Lc0/a;->D(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    return-void
.end method
