.class public final LE0/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LE0/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LE0/i;->a:LE0/i;

    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;FFFF)Z
    .locals 0

    invoke-static {p1, p2, p3, p4, p5}, LE0/h;->x(Landroid/graphics/Canvas;FFFF)Z

    move-result p1

    return p1
.end method

.method public final b(Landroid/graphics/Canvas;Landroid/graphics/Path;)Z
    .locals 0

    invoke-static {p1, p2}, LE0/h;->y(Landroid/graphics/Canvas;Landroid/graphics/Path;)Z

    move-result p1

    return p1
.end method

.method public final c(Landroid/graphics/Canvas;Landroid/graphics/RectF;)Z
    .locals 0

    invoke-static {p1, p2}, LE0/h;->z(Landroid/graphics/Canvas;Landroid/graphics/RectF;)Z

    move-result p1

    return p1
.end method
