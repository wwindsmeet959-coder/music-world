.class final Landroidx/compose/foundation/layout/AspectRatioElement;
.super Lu0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu0/S;"
    }
.end annotation


# instance fields
.field public final a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Landroidx/compose/foundation/layout/AspectRatioElement;->a:Z

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/layout/AspectRatioElement;

    if-eqz v1, :cond_1

    move-object v1, p1

    check-cast v1, Landroidx/compose/foundation/layout/AspectRatioElement;

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    const/4 v2, 0x0

    if-nez v1, :cond_2

    return v2

    :cond_2
    check-cast p1, Landroidx/compose/foundation/layout/AspectRatioElement;

    iget-boolean p1, p1, Landroidx/compose/foundation/layout/AspectRatioElement;->a:Z

    iget-boolean v1, p0, Landroidx/compose/foundation/layout/AspectRatioElement;->a:Z

    if-ne v1, p1, :cond_3

    goto :goto_1

    :cond_3
    move v0, v2

    :goto_1
    return v0
.end method

.method public final f()LV/p;
    .locals 2

    new-instance v0, Lt/j;

    invoke-direct {v0}, LV/p;-><init>()V

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, v0, Lt/j;->q:F

    iget-boolean v1, p0, Landroidx/compose/foundation/layout/AspectRatioElement;->a:Z

    iput-boolean v1, v0, Lt/j;->r:Z

    return-object v0
.end method

.method public final g(LV/p;)V
    .locals 1

    check-cast p1, Lt/j;

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p1, Lt/j;->q:F

    iget-boolean v0, p0, Landroidx/compose/foundation/layout/AspectRatioElement;->a:Z

    iput-boolean v0, p1, Lt/j;->r:Z

    return-void
.end method

.method public final hashCode()I
    .locals 2

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Landroidx/compose/foundation/layout/AspectRatioElement;->a:Z

    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method
