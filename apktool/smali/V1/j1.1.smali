.class public final synthetic LV1/j1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LJ/f0;

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(LJ/f0;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LV1/j1;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/j1;->e:LJ/f0;

    iput-boolean p2, p0, LV1/j1;->f:Z

    return-void
.end method

.method public synthetic constructor <init>(ZLJ/f0;I)V
    .locals 0

    .line 2
    iput p3, p0, LV1/j1;->d:I

    iput-boolean p1, p0, LV1/j1;->f:Z

    iput-object p2, p0, LV1/j1;->e:LJ/f0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LV1/j1;->d:I

    check-cast p1, Lc0/M;

    packed-switch v0, :pswitch_data_0

    const-string v0, "$this$graphicsLayer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, LV1/j1;->f:Z

    const/high16 v1, 0x3f800000    # 1.0f

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    iget-object v0, p0, LV1/j1;->e:LJ/f0;

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v0

    const v2, 0x40b66666    # 5.7f

    sub-float/2addr v0, v2

    const v2, 0x3f0ccccd    # 0.55f

    div-float/2addr v0, v2

    invoke-static {v0}, LG2/a;->K(F)F

    move-result v0

    :goto_0
    invoke-virtual {p1, v0}, Lc0/M;->c(F)V

    sub-float/2addr v1, v0

    const/16 v0, 0x12

    int-to-float v0, v0

    iget-object v2, p1, Lc0/M;->v:LP0/b;

    invoke-interface {v2}, LP0/b;->a()F

    move-result v2

    mul-float/2addr v2, v0

    mul-float/2addr v2, v1

    invoke-virtual {p1, v2}, Lc0/M;->F(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    const-string v0, "$this$graphicsLayer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/j1;->e:LJ/f0;

    invoke-virtual {v0}, LJ/f0;->f()F

    move-result v0

    iget-boolean v1, p0, LV1/j1;->f:Z

    const v2, 0x4079999a    # 3.9f

    const v3, 0x409ccccd    # 4.9f

    const/high16 v4, 0x3f800000    # 1.0f

    if-eqz v1, :cond_1

    move v5, v4

    goto :goto_1

    :cond_1
    cmpg-float v5, v0, v3

    if-gez v5, :cond_2

    sub-float v5, v0, v2

    div-float/2addr v5, v4

    const/4 v6, 0x0

    invoke-static {v5, v6, v4}, LE1/b;->B(FFF)F

    move-result v5

    float-to-double v5, v5

    const-wide v7, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    move-result-wide v5

    double-to-float v5, v5

    const v6, 0x3c9374bc    # 0.018f

    mul-float/2addr v5, v6

    const v6, 0x3f3851ec    # 0.72f

    add-float/2addr v5, v6

    goto :goto_1

    :cond_2
    sub-float v5, v0, v3

    const/high16 v6, -0x3ed00000    # -11.0f

    mul-float/2addr v6, v5

    float-to-double v6, v6

    invoke-static {v6, v7}, Ljava/lang/Math;->exp(D)D

    move-result-wide v6

    double-to-float v6, v6

    const v7, 0x3e8f5c29    # 0.28f

    mul-float/2addr v6, v7

    const/high16 v7, 0x41600000    # 14.0f

    mul-float/2addr v5, v7

    float-to-double v7, v5

    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    move-result-wide v7

    double-to-float v5, v7

    mul-float/2addr v6, v5

    sub-float v5, v4, v6

    :goto_1
    invoke-virtual {p1, v5}, Lc0/M;->j(F)V

    invoke-virtual {p1, v5}, Lc0/M;->k(F)V

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    sub-float v1, v0, v2

    const v2, 0x3eb33333    # 0.35f

    div-float/2addr v1, v2

    invoke-static {v1}, LG2/a;->K(F)F

    move-result v1

    sub-float/2addr v0, v3

    const v3, 0x3f333333    # 0.7f

    div-float/2addr v0, v3

    invoke-static {v0}, LG2/a;->K(F)F

    move-result v0

    const v3, 0x3f266666    # 0.65f

    mul-float/2addr v0, v3

    add-float/2addr v0, v2

    mul-float v4, v0, v1

    :goto_2
    invoke-virtual {p1, v4}, Lc0/M;->c(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    const-string v0, "$this$graphicsLayer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, LV1/j1;->f:Z

    iget-object v1, p0, LV1/j1;->e:LJ/f0;

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v0, :cond_4

    invoke-virtual {v1}, LJ/f0;->f()F

    move-result v0

    const v1, 0x3e6147ae    # 0.22f

    sub-float/2addr v0, v1

    const v1, 0x3ea8f5c3    # 0.33f

    div-float/2addr v0, v1

    invoke-static {v0}, LG2/a;->K(F)F

    move-result v0

    :goto_3
    sub-float/2addr v2, v0

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, LJ/f0;->f()F

    move-result v0

    const v1, 0x40be6666    # 5.95f

    sub-float/2addr v0, v1

    const v1, 0x3f266668    # 0.6500001f

    div-float/2addr v0, v1

    invoke-static {v0}, LG2/a;->K(F)F

    move-result v0

    goto :goto_3

    :goto_4
    invoke-virtual {p1, v2}, Lc0/M;->c(F)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
