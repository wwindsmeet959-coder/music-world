.class public final Lc0/L;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lc0/L;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc0/L;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc0/L;->a:Lc0/L;

    return-void
.end method


# virtual methods
.method public final a(Lc0/K;FFI)Landroid/graphics/RenderEffect;
    .locals 0

    if-nez p1, :cond_0

    invoke-static {p4}, Lc0/p;->E(I)Landroid/graphics/Shader$TileMode;

    move-result-object p1

    invoke-static {p2, p3, p1}, Landroidx/media3/session/k;->e(FFLandroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lc0/K;->a()Landroid/graphics/RenderEffect;

    move-result-object p1

    invoke-static {p4}, Lc0/p;->E(I)Landroid/graphics/Shader$TileMode;

    move-result-object p4

    invoke-static {p2, p3, p1, p4}, Landroidx/media3/session/k;->d(FFLandroid/graphics/RenderEffect;Landroid/graphics/Shader$TileMode;)Landroid/graphics/RenderEffect;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public final b(Lc0/K;J)Landroid/graphics/RenderEffect;
    .locals 1

    if-nez p1, :cond_0

    invoke-static {p2, p3}, Lb0/c;->d(J)F

    move-result p1

    invoke-static {p2, p3}, Lb0/c;->e(J)F

    move-result p2

    invoke-static {p1, p2}, Landroidx/media3/session/k;->b(FF)Landroid/graphics/RenderEffect;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {p2, p3}, Lb0/c;->d(J)F

    move-result v0

    invoke-static {p2, p3}, Lb0/c;->e(J)F

    move-result p2

    invoke-virtual {p1}, Lc0/K;->a()Landroid/graphics/RenderEffect;

    move-result-object p1

    invoke-static {v0, p2, p1}, Landroidx/media3/session/k;->c(FFLandroid/graphics/RenderEffect;)Landroid/graphics/RenderEffect;

    move-result-object p1

    :goto_0
    return-object p1
.end method
