.class public final synthetic LV1/I1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/ar/music/app/data/Palette;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/Palette;I)V
    .locals 0

    iput p2, p0, LV1/I1;->d:I

    iput-object p1, p0, LV1/I1;->e:Lcom/ar/music/app/data/Palette;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    iget v0, p0, LV1/I1;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Le0/d;

    const-string v0, "$this$Canvas"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/I1;->e:Lcom/ar/music/app/data/Palette;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Palette;->getGlow()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v1

    const v3, 0x3e851eb8    # 0.26f

    invoke-static {v3, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v1

    new-instance v3, Lc0/u;

    invoke-direct {v3, v1, v2}, Lc0/u;-><init>(J)V

    sget-wide v10, Lc0/u;->g:J

    new-instance v1, Lc0/u;

    invoke-direct {v1, v10, v11}, Lc0/u;-><init>(J)V

    filled-new-array {v3, v1}, [Lc0/u;

    move-result-object v1

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v2

    const/high16 v3, 0x3e800000    # 0.25f

    mul-float/2addr v2, v3

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v3

    const v12, 0x3e4ccccd    # 0.2f

    mul-float/2addr v3, v12

    invoke-static {v2, v3}, La/a;->P(FF)J

    move-result-wide v2

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v4

    invoke-static {v4, v5}, Lb0/f;->c(J)F

    move-result v4

    const/high16 v5, 0x3f400000    # 0.75f

    mul-float/2addr v4, v5

    const/16 v13, 0x8

    invoke-static {v1, v2, v3, v4, v13}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v2

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    const/16 v9, 0x7e

    move-object v1, p1

    invoke-static/range {v1 .. v9}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    invoke-virtual {v0}, Lcom/ar/music/app/data/Palette;->getAccent()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    invoke-static {v12, v0, v1}, Lc0/u;->c(FJ)J

    move-result-wide v0

    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    new-instance v0, Lc0/u;

    invoke-direct {v0, v10, v11}, Lc0/u;-><init>(J)V

    filled-new-array {v2, v0}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v1

    const v2, 0x3f59999a    # 0.85f

    mul-float/2addr v1, v2

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v3

    mul-float/2addr v3, v2

    invoke-static {v1, v3}, La/a;->P(FF)J

    move-result-wide v1

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->c(J)F

    move-result v3

    const v4, 0x3f333333    # 0.7f

    mul-float/2addr v3, v4

    invoke-static {v0, v1, v2, v3, v13}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v2

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    const/16 v9, 0x7e

    move-object v1, p1

    invoke-static/range {v1 .. v9}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v0, p1

    check-cast v0, Le0/d;

    const-string p1, "$this$Canvas"

    invoke-static {p1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p0, LV1/I1;->e:Lcom/ar/music/app/data/Palette;

    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getGlow()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v1

    const v3, 0x3f1eb852    # 0.62f

    invoke-static {v3, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v1

    new-instance v3, Lc0/u;

    invoke-direct {v3, v1, v2}, Lc0/u;-><init>(J)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Palette;->getAccent()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v1

    const p1, 0x3eae147b    # 0.34f

    invoke-static {p1, v1, v2}, Lc0/u;->c(FJ)J

    move-result-wide v1

    new-instance p1, Lc0/u;

    invoke-direct {p1, v1, v2}, Lc0/u;-><init>(J)V

    sget-wide v1, Lc0/u;->g:J

    new-instance v4, Lc0/u;

    invoke-direct {v4, v1, v2}, Lc0/u;-><init>(J)V

    filled-new-array {v3, p1, v4}, [Lc0/u;

    move-result-object p1

    invoke-static {p1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v1

    const v2, 0x3eeb851f    # 0.46f

    mul-float/2addr v1, v2

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v3

    const v4, 0x3ed70a3d    # 0.42f

    mul-float/2addr v3, v4

    invoke-static {v1, v3}, La/a;->P(FF)J

    move-result-wide v5

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v7

    invoke-static {v7, v8}, Lb0/f;->d(J)F

    move-result v1

    const v3, 0x3f23d70a    # 0.64f

    mul-float/2addr v1, v3

    const/16 v7, 0x8

    invoke-static {p1, v5, v6, v1, v7}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v1

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, Lb0/f;->d(J)F

    move-result p1

    mul-float/2addr p1, v3

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, Lb0/f;->e(J)F

    move-result v3

    mul-float/2addr v3, v2

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, Lb0/f;->b(J)F

    move-result v2

    mul-float/2addr v2, v4

    invoke-static {v3, v2}, La/a;->P(FF)J

    move-result-wide v3

    const/16 v6, 0x78

    const/4 v5, 0x0

    move v2, p1

    invoke-static/range {v0 .. v6}, Le0/d;->C(Le0/d;Lc0/N;FJFI)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Le0/d;

    const-string v0, "$this$Canvas"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v9, p0, LV1/I1;->e:Lcom/ar/music/app/data/Palette;

    invoke-virtual {v9}, Lcom/ar/music/app/data/Palette;->getGlow()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    const v2, 0x3e6147ae    # 0.22f

    invoke-static {v2, v0, v1}, Lc0/u;->c(FJ)J

    move-result-wide v0

    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    sget-wide v10, Lc0/u;->g:J

    new-instance v0, Lc0/u;

    invoke-direct {v0, v10, v11}, Lc0/u;-><init>(J)V

    filled-new-array {v2, v0}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v1

    const v2, 0x3e4ccccd    # 0.2f

    mul-float/2addr v1, v2

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lb0/f;->b(J)F

    move-result v2

    const v3, 0x3df5c28f    # 0.12f

    mul-float/2addr v2, v3

    invoke-static {v1, v2}, La/a;->P(FF)J

    move-result-wide v1

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->c(J)F

    move-result v3

    const v4, 0x3f333333    # 0.7f

    mul-float/2addr v3, v4

    const/16 v12, 0x8

    invoke-static {v0, v1, v2, v3, v12}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    const/16 v8, 0x7e

    move-object v0, p1

    invoke-static/range {v0 .. v8}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    invoke-virtual {v9}, Lcom/ar/music/app/data/Palette;->getAccent()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/ar/music/app/data/ModelsKt;->asColor(Ljava/lang/String;)J

    move-result-wide v0

    const v2, 0x3e23d70a    # 0.16f

    invoke-static {v2, v0, v1}, Lc0/u;->c(FJ)J

    move-result-wide v0

    new-instance v2, Lc0/u;

    invoke-direct {v2, v0, v1}, Lc0/u;-><init>(J)V

    new-instance v0, Lc0/u;

    invoke-direct {v0, v10, v11}, Lc0/u;-><init>(J)V

    filled-new-array {v2, v0}, [Lc0/u;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v1

    invoke-static {v1, v2}, Lb0/f;->e(J)F

    move-result v1

    const v2, 0x3f666666    # 0.9f

    mul-float/2addr v1, v2

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v3

    mul-float/2addr v3, v2

    invoke-static {v1, v3}, La/a;->P(FF)J

    move-result-wide v1

    invoke-interface {p1}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->c(J)F

    move-result v3

    const v4, 0x3f266666    # 0.65f

    mul-float/2addr v3, v4

    invoke-static {v0, v1, v2, v3, v12}, LI0/E;->q(Ljava/util/List;JFI)Lc0/J;

    move-result-object v1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x0

    const/16 v8, 0x7e

    move-object v0, p1

    invoke-static/range {v0 .. v8}, Le0/d;->b0(Le0/d;Lc0/p;JJFLe0/c;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
