.class public abstract Lc0/K;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/graphics/RenderEffect;


# virtual methods
.method public final a()Landroid/graphics/RenderEffect;
    .locals 5

    iget-object v0, p0, Lc0/K;->a:Landroid/graphics/RenderEffect;

    if-nez v0, :cond_0

    move-object v0, p0

    check-cast v0, Lc0/o;

    sget-object v1, Lc0/L;->a:Lc0/L;

    iget v2, v0, Lc0/o;->c:F

    iget v3, v0, Lc0/o;->d:I

    const/4 v4, 0x0

    iget v0, v0, Lc0/o;->b:F

    invoke-virtual {v1, v4, v0, v2, v3}, Lc0/L;->a(Lc0/K;FFI)Landroid/graphics/RenderEffect;

    move-result-object v0

    iput-object v0, p0, Lc0/K;->a:Landroid/graphics/RenderEffect;

    :cond_0
    return-object v0
.end method
