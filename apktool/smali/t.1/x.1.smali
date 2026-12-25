.class public final Lt/x;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lt/x;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt/x;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lt/x;->a:Lt/x;

    return-void
.end method

.method public static a(LV/q;)LV/q;
    .locals 5

    const/high16 v0, 0x3f800000    # 1.0f

    float-to-double v1, v0

    const-wide/16 v3, 0x0

    cmpl-double v1, v1, v3

    if-lez v1, :cond_0

    new-instance v1, Landroidx/compose/foundation/layout/LayoutWeightElement;

    const v2, 0x7f7fffff    # Float.MAX_VALUE

    invoke-static {v0, v2}, LE1/b;->z(FF)F

    move-result v0

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Landroidx/compose/foundation/layout/LayoutWeightElement;-><init>(FZ)V

    invoke-interface {p0, v1}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "invalid weight 1.0; must be greater than zero"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
