.class public abstract Lc0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroid/graphics/Canvas;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0}, Landroid/graphics/Canvas;-><init>()V

    sput-object v0, Lc0/d;->a:Landroid/graphics/Canvas;

    return-void
.end method

.method public static final a(Lc0/r;)Landroid/graphics/Canvas;
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidCanvas"

    invoke-static {v0, p0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p0, Lc0/c;

    iget-object p0, p0, Lc0/c;->a:Landroid/graphics/Canvas;

    return-object p0
.end method
