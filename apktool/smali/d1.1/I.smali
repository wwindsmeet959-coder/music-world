.class public Ld1/I;
.super Ld1/H;
.source "SourceFile"


# instance fields
.field public n:LX0/c;

.field public o:LX0/c;

.field public p:LX0/c;


# direct methods
.method public constructor <init>(Ld1/N;Landroid/view/WindowInsets;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ld1/H;-><init>(Ld1/N;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    iput-object p1, p0, Ld1/I;->n:LX0/c;

    iput-object p1, p0, Ld1/I;->o:LX0/c;

    iput-object p1, p0, Ld1/I;->p:LX0/c;

    return-void
.end method


# virtual methods
.method public h()LX0/c;
    .locals 1

    iget-object v0, p0, Ld1/I;->o:LX0/c;

    if-nez v0, :cond_0

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Lc0/a;->s(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LX0/c;->c(Landroid/graphics/Insets;)LX0/c;

    move-result-object v0

    iput-object v0, p0, Ld1/I;->o:LX0/c;

    :cond_0
    iget-object v0, p0, Ld1/I;->o:LX0/c;

    return-object v0
.end method

.method public j()LX0/c;
    .locals 1

    iget-object v0, p0, Ld1/I;->n:LX0/c;

    if-nez v0, :cond_0

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Lc0/a;->y(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LX0/c;->c(Landroid/graphics/Insets;)LX0/c;

    move-result-object v0

    iput-object v0, p0, Ld1/I;->n:LX0/c;

    :cond_0
    iget-object v0, p0, Ld1/I;->n:LX0/c;

    return-object v0
.end method

.method public l()LX0/c;
    .locals 1

    iget-object v0, p0, Ld1/I;->p:LX0/c;

    if-nez v0, :cond_0

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-static {v0}, Lc0/a;->f(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    move-result-object v0

    invoke-static {v0}, LX0/c;->c(Landroid/graphics/Insets;)LX0/c;

    move-result-object v0

    iput-object v0, p0, Ld1/I;->p:LX0/c;

    :cond_0
    iget-object v0, p0, Ld1/I;->p:LX0/c;

    return-object v0
.end method

.method public r(LX0/c;)V
    .locals 0

    return-void
.end method
