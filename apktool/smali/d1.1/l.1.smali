.class public abstract Ld1/l;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/view/View;)Ld1/N;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-static {v1, v0}, Ld1/N;->b(Landroid/view/View;Landroid/view/WindowInsets;)Ld1/N;

    move-result-object v0

    iget-object v1, v0, Ld1/N;->a:Ld1/K;

    invoke-virtual {v1, v0}, Ld1/K;->q(Ld1/N;)V

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {v1, p0}, Ld1/K;->d(Landroid/view/View;)V

    return-object v0
.end method
