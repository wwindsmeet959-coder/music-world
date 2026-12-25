.class public final synthetic LV1/c3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/ar/music/app/data/Track;

.field public final synthetic f:F


# direct methods
.method public synthetic constructor <init>(FLcom/ar/music/app/data/Track;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LV1/c3;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LV1/c3;->f:F

    iput-object p2, p0, LV1/c3;->e:Lcom/ar/music/app/data/Track;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;FI)V
    .locals 0

    .line 2
    iput p3, p0, LV1/c3;->d:I

    iput-object p1, p0, LV1/c3;->e:Lcom/ar/music/app/data/Track;

    iput p2, p0, LV1/c3;->f:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LV1/c3;->d:I

    check-cast p1, Lc0/M;

    packed-switch v0, :pswitch_data_0

    const-string v0, "$this$graphicsLayer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/c3;->e:Lcom/ar/music/app/data/Track;

    iget v1, p0, LV1/c3;->f:F

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-static {v1, v0, v2}, LE1/b;->B(FFF)F

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    invoke-virtual {p1, v0}, Lc0/M;->c(F)V

    const v0, 0x3e0f5c29    # 0.14f

    mul-float/2addr v0, v1

    const v3, 0x3f5c28f6    # 0.86f

    add-float/2addr v0, v3

    invoke-virtual {p1, v0}, Lc0/M;->j(F)V

    invoke-virtual {p1, v0}, Lc0/M;->k(F)V

    const/high16 v0, -0x3f400000    # -6.0f

    sub-float/2addr v2, v1

    mul-float/2addr v2, v0

    invoke-virtual {p1, v2}, Lc0/M;->i(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    const-string v0, "$this$graphicsLayer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/c3;->e:Lcom/ar/music/app/data/Track;

    iget v1, p0, LV1/c3;->f:F

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    invoke-static {v1, v0, v2}, LE1/b;->B(FFF)F

    move-result v2

    :cond_1
    invoke-virtual {p1, v2}, Lc0/M;->c(F)V

    const v0, 0x3d75c28f    # 0.06f

    mul-float/2addr v1, v0

    const v0, 0x3f70a3d7    # 0.94f

    add-float/2addr v1, v0

    invoke-virtual {p1, v1}, Lc0/M;->j(F)V

    invoke-virtual {p1, v1}, Lc0/M;->k(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    const-string v0, "$this$graphicsLayer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/high16 v0, 0x3f800000    # 1.0f

    iget v1, p0, LV1/c3;->f:F

    sub-float v2, v0, v1

    float-to-double v3, v2

    const-wide v5, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    const v4, 0x3eb851ec    # 0.36f

    mul-float/2addr v4, v3

    sub-float v4, v0, v4

    invoke-virtual {p1, v4}, Lc0/M;->j(F)V

    const v4, 0x3e3851ec    # 0.18f

    mul-float/2addr v3, v4

    sub-float v3, v0, v3

    invoke-virtual {p1, v3}, Lc0/M;->k(F)V

    const/high16 v3, 0x41400000    # 12.0f

    mul-float/2addr v2, v3

    invoke-virtual {p1, v2}, Lc0/M;->i(F)V

    iget-object v2, p0, LV1/c3;->e:Lcom/ar/music/app/data/Track;

    if-eqz v2, :cond_2

    const/4 v2, 0x0

    invoke-static {v1, v2, v0}, LE1/b;->B(FFF)F

    move-result v0

    :cond_2
    invoke-virtual {p1, v0}, Lc0/M;->c(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
