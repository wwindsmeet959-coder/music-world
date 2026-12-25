.class public Ld1/G;
.super Ld1/F;
.source "SourceFile"


# instance fields
.field public m:LX0/c;


# direct methods
.method public constructor <init>(Ld1/N;Landroid/view/WindowInsets;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ld1/F;-><init>(Ld1/N;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    iput-object p1, p0, Ld1/G;->m:LX0/c;

    return-void
.end method


# virtual methods
.method public b()Ld1/N;
    .locals 2

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeStableInsets()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ld1/N;->b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;

    move-result-object v0

    return-object v0
.end method

.method public c()Ld1/N;
    .locals 2

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->consumeSystemWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ld1/N;->b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;

    move-result-object v0

    return-object v0
.end method

.method public final i()LX0/c;
    .locals 4

    iget-object v0, p0, Ld1/G;->m:LX0/c;

    if-nez v0, :cond_0

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetLeft()I

    move-result v1

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetTop()I

    move-result v2

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetRight()I

    move-result v3

    invoke-virtual {v0}, Landroid/view/WindowInsets;->getStableInsetBottom()I

    move-result v0

    invoke-static {v1, v2, v3, v0}, LX0/c;->b(IIII)LX0/c;

    move-result-object v0

    iput-object v0, p0, Ld1/G;->m:LX0/c;

    :cond_0
    iget-object v0, p0, Ld1/G;->m:LX0/c;

    return-object v0
.end method

.method public m()Z
    .locals 1

    iget-object v0, p0, Ld1/F;->c:Landroid/view/WindowInsets;

    invoke-virtual {v0}, Landroid/view/WindowInsets;->isConsumed()Z

    move-result v0

    return v0
.end method

.method public r(LX0/c;)V
    .locals 0

    iput-object p1, p0, Ld1/G;->m:LX0/c;

    return-void
.end method
