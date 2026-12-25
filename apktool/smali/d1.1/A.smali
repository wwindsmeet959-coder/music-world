.class public final Ld1/A;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ld1/z;


# direct methods
.method public constructor <init>(ILandroid/view/animation/Interpolator;J)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Ld1/y;

    invoke-static {p1, p2, p3, p4}, Landroidx/media3/exoplayer/source/chunk/a;->o(ILandroid/view/animation/Interpolator;J)Landroid/view/WindowInsetsAnimation;

    move-result-object p1

    invoke-direct {v0, p1}, Ld1/y;-><init>(Landroid/view/WindowInsetsAnimation;)V

    iput-object v0, p0, Ld1/A;->a:Ld1/z;

    goto :goto_0

    :cond_0
    new-instance p1, Ld1/v;

    invoke-direct {p1, p2, p3, p4}, Ld1/z;-><init>(Landroid/view/animation/Interpolator;J)V

    iput-object p1, p0, Ld1/A;->a:Ld1/z;

    :goto_0
    return-void
.end method
