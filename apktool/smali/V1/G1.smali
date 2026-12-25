.class public final synthetic LV1/G1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:F


# direct methods
.method public synthetic constructor <init>(FI)V
    .locals 0

    iput p2, p0, LV1/G1;->d:I

    iput p1, p0, LV1/G1;->e:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v1, p0

    iget v0, v1, LV1/G1;->d:I

    packed-switch v0, :pswitch_data_0

    move-object/from16 v0, p1

    check-cast v0, Lc0/M;

    const-string v2, "$this$graphicsLayer"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/high16 v2, 0x3f800000    # 1.0f

    iget v3, v1, LV1/G1;->e:F

    sub-float v4, v2, v3

    const/4 v5, 0x0

    invoke-static {v4, v5, v2}, LE1/b;->B(FFF)F

    move-result v2

    invoke-virtual {v0, v2}, Lc0/M;->c(F)V

    const v2, 0x3e0f5c29    # 0.14f

    mul-float/2addr v2, v3

    const v4, 0x3f91eb85    # 1.14f

    sub-float/2addr v4, v2

    invoke-virtual {v0, v4}, Lc0/M;->j(F)V

    invoke-virtual {v0, v4}, Lc0/M;->k(F)V

    const/high16 v2, 0x41000000    # 8.0f

    mul-float/2addr v3, v2

    invoke-virtual {v0, v3}, Lc0/M;->i(F)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    move-object/from16 v0, p1

    check-cast v0, Lc0/M;

    const-string v2, "$this$graphicsLayer"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/high16 v2, 0x3f800000    # 1.0f

    iget v3, v1, LV1/G1;->e:F

    sub-float v4, v2, v3

    const/4 v5, 0x0

    invoke-static {v4, v5, v2}, LE1/b;->B(FFF)F

    move-result v4

    invoke-virtual {v0, v4}, Lc0/M;->c(F)V

    const v4, 0x3d75c28f    # 0.06f

    mul-float/2addr v3, v4

    add-float/2addr v3, v2

    invoke-virtual {v0, v3}, Lc0/M;->j(F)V

    invoke-virtual {v0, v3}, Lc0/M;->k(F)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    move-object/from16 v0, p1

    check-cast v0, Lc0/M;

    const-string v2, "$this$graphicsLayer"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget v2, v1, LV1/G1;->e:F

    float-to-double v3, v2

    const-wide v5, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    move-result-wide v3

    double-to-float v3, v3

    const v4, 0x3ee66666    # 0.45f

    mul-float/2addr v4, v3

    const/high16 v5, 0x3f800000    # 1.0f

    sub-float v4, v5, v4

    invoke-virtual {v0, v4}, Lc0/M;->j(F)V

    const v4, 0x3e6147ae    # 0.22f

    mul-float/2addr v3, v4

    sub-float v3, v5, v3

    invoke-virtual {v0, v3}, Lc0/M;->k(F)V

    const/high16 v3, -0x3e800000    # -16.0f

    mul-float/2addr v3, v2

    invoke-virtual {v0, v3}, Lc0/M;->i(F)V

    mul-float/2addr v2, v2

    sub-float v2, v5, v2

    const/4 v3, 0x0

    invoke-static {v2, v3, v5}, LE1/b;->B(FFF)F

    move-result v2

    invoke-virtual {v0, v2}, Lc0/M;->c(F)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    move-object/from16 v2, p1

    check-cast v2, Lcom/ar/music/app/data/Settings;

    const-string v0, "it"

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    iget v15, v1, LV1/G1;->e:F

    cmpl-float v0, v15, v0

    if-lez v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    move/from16 v22, v0

    goto :goto_1

    :cond_0
    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v0

    goto :goto_0

    :goto_1
    const v26, 0x73ffff

    const/16 v27, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v0, 0x0

    move/from16 v21, v15

    move v15, v0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v0

    return-object v0

    :pswitch_3
    move-object/from16 v2, p1

    check-cast v2, Lcom/ar/music/app/data/Settings;

    const-string v0, "it"

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/high16 v0, 0x3fc00000    # 1.5f

    const/high16 v3, 0x40800000    # 4.0f

    iget v4, v1, LV1/G1;->e:F

    invoke-static {v4, v0, v3}, LE1/b;->B(FFF)F

    move-result v25

    const v26, 0x3fffff

    const/16 v27, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v0

    return-object v0

    :pswitch_4
    move-object/from16 v2, p1

    check-cast v2, Lcom/ar/music/app/data/Settings;

    const-string v0, "it"

    invoke-static {v0, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v26, 0x7f7fff

    const/16 v27, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    iget v0, v1, LV1/G1;->e:F

    move/from16 v18, v0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-static/range {v2 .. v27}, Lcom/ar/music/app/data/Settings;->copy$default(Lcom/ar/music/app/data/Settings;Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILjava/lang/Object;)Lcom/ar/music/app/data/Settings;

    move-result-object v0

    return-object v0

    :pswitch_5
    move-object/from16 v0, p1

    check-cast v0, Lu0/F;

    const-string v2, "$this$drawWithContent"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v0, Lu0/F;->d:Le0/b;

    invoke-interface {v2}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->e(J)F

    move-result v3

    iget v4, v1, LV1/G1;->e:F

    mul-float v8, v3, v4

    invoke-interface {v2}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->b(J)F

    move-result v9

    iget-object v2, v2, Le0/b;->e:LI0/h;

    invoke-virtual {v2}, LI0/h;->o()J

    move-result-wide v3

    invoke-virtual {v2}, LI0/h;->j()Lc0/r;

    move-result-object v5

    invoke-interface {v5}, Lc0/r;->n()V

    :try_start_0
    iget-object v5, v2, LI0/h;->e:Ljava/lang/Object;

    check-cast v5, LA/G;

    iget-object v5, v5, LA/G;->e:Ljava/lang/Object;

    check-cast v5, LI0/h;

    invoke-virtual {v5}, LI0/h;->j()Lc0/r;

    move-result-object v5

    const/4 v10, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-interface/range {v5 .. v10}, Lc0/r;->i(FFFFI)V

    invoke-virtual {v0}, Lu0/F;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v2, v3, v4}, Lm0/a;->j(LI0/h;J)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :catchall_0
    move-exception v0

    invoke-static {v2, v3, v4}, Lm0/a;->j(LI0/h;J)V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
