.class public final synthetic LV1/z3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:F


# direct methods
.method public synthetic constructor <init>(FFF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LV1/z3;->d:F

    iput p2, p0, LV1/z3;->e:F

    iput p3, p0, LV1/z3;->f:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lc0/M;

    const-string v0, "$this$graphicsLayer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/high16 v0, 0x41600000    # 14.0f

    iget v1, p0, LV1/z3;->d:F

    mul-float/2addr v1, v0

    iget v0, p0, LV1/z3;->e:F

    mul-float/2addr v1, v0

    invoke-virtual {p1, v1}, Lc0/M;->i(F)V

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    iget v2, p0, LV1/z3;->f:F

    invoke-static {v2, v0, v1}, LE1/b;->B(FFF)F

    move-result v0

    invoke-virtual {p1, v0}, Lc0/M;->c(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
