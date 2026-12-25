.class public abstract LG/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:Lt/Z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget v0, LI/c;->a:F

    sput v0, LG/r;->a:F

    sget v0, LI/f;->a:F

    sput v0, LG/r;->b:F

    sget v0, LG/y;->c:F

    const/4 v1, 0x0

    int-to-float v1, v1

    new-instance v2, Lt/Z;

    invoke-direct {v2, v0, v1, v0, v1}, Lt/Z;-><init>(FFFF)V

    sput-object v2, LG/r;->c:Lt/Z;

    return-void
.end method
