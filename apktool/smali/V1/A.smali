.class public final synthetic LV1/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;


# direct methods
.method public synthetic constructor <init>(LV1/S2;I)V
    .locals 0

    iput p2, p0, LV1/A;->d:I

    iput-object p1, p0, LV1/A;->e:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    iget v0, p0, LV1/A;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "equalizerEnabled"

    iget-object v1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v1, v0, p1}, LV1/S2;->l0(Ljava/lang/String;Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {p1, v1, v2}, LE1/b;->B(FFF)F

    move-result p1

    new-instance v1, LV1/G1;

    const/4 v2, 0x3

    invoke-direct {v1, p1, v2}, LV1/G1;-><init>(FI)V

    invoke-virtual {v0, v1}, LV1/S2;->n0(LD2/c;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LV1/G1;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, LV1/G1;-><init>(FI)V

    invoke-virtual {v0, v1}, LV1/S2;->n0(LD2/c;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "gapless"

    iget-object v1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v1, v0, p1}, LV1/S2;->l0(Ljava/lang/String;Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "visualizer"

    iget-object v1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v1, v0, p1}, LV1/S2;->l0(Ljava/lang/String;Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    const/high16 v0, 0x41400000    # 12.0f

    mul-float/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LV1/d2;

    invoke-direct {v1, p1}, LV1/d2;-><init>(I)V

    invoke-virtual {v0, v1}, LV1/S2;->n0(LD2/c;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    move-object v7, p1

    check-cast v7, Ljava/lang/Float;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    const/4 v6, 0x0

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v8, 0xbf

    invoke-static/range {v0 .. v8}, LV1/S2;->j0(LV1/S2;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    move-object v6, p1

    check-cast v6, Ljava/lang/Float;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v8, 0xdf

    invoke-static/range {v0 .. v8}, LV1/S2;->j0(LV1/S2;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_7
    move-object v5, p1

    check-cast v5, Ljava/lang/Float;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v8, 0xef

    invoke-static/range {v0 .. v8}, LV1/S2;->j0(LV1/S2;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_8
    move-object v4, p1

    check-cast v4, Ljava/lang/Float;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/16 v8, 0xf7

    invoke-static/range {v0 .. v8}, LV1/S2;->j0(LV1/S2;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_9
    move-object v3, p1

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v8, 0xfb

    invoke-static/range {v0 .. v8}, LV1/S2;->j0(LV1/S2;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_a
    move-object v2, p1

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v8, 0xfd

    invoke-static/range {v0 .. v8}, LV1/S2;->j0(LV1/S2;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_b
    move-object v1, p1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v8, 0xfe

    invoke-static/range {v0 .. v8}, LV1/S2;->j0(LV1/S2;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_c
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "reducedMotion"

    iget-object v1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v1, v0, p1}, LV1/S2;->l0(Ljava/lang/String;Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_d
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "launchSound"

    iget-object v1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v1, v0, p1}, LV1/S2;->l0(Ljava/lang/String;Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_e
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "launchAnimation"

    iget-object v1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v1, v0, p1}, LV1/S2;->l0(Ljava/lang/String;Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_f
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LV1/G1;

    const/4 v2, 0x2

    invoke-direct {v1, p1, v2}, LV1/G1;-><init>(FI)V

    invoke-virtual {v0, v1}, LV1/S2;->n0(LD2/c;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_10
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    const-string v0, "reducedMotion"

    iget-object v1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v1, v0, p1}, LV1/S2;->l0(Ljava/lang/String;Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_11
    check-cast p1, Ljava/lang/String;

    const-string v0, "it"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "theme"

    iget-object v1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v1, v0, p1}, LV1/S2;->m0(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_12
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LV1/G1;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, LV1/G1;-><init>(FI)V

    invoke-virtual {v0, v1}, LV1/S2;->n0(LD2/c;)V

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float v1, p1, v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    const v2, 0x3c23d70a    # 0.01f

    cmpg-float v1, v1, v2

    if-gez v1, :cond_0

    const-string p1, "Normal playback speed"

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Playback speed "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string p1, "\u00d7"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    const-string v1, "default"

    invoke-virtual {v0, p1, v1}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_13
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {p1, v1, v2}, LE1/b;->B(FFF)F

    move-result p1

    new-instance v1, LV1/G1;

    const/4 v2, 0x3

    invoke-direct {v1, p1, v2}, LV1/G1;-><init>(FI)V

    invoke-virtual {v0, v1}, LV1/S2;->n0(LD2/c;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_14
    check-cast p1, Ljava/lang/Double;

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    iget-object p1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {p1, v0, v1}, LV1/S2;->S(D)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_15
    check-cast p1, Ljava/lang/Double;

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    iget-object p1, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {p1, v0, v1}, LV1/S2;->S(D)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_16
    check-cast p1, LU1/c;

    const-string v0, "it"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LV1/S2;->q:LT2/Q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_17
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iget-object v0, p0, LV1/A;->e:LV1/S2;

    invoke-virtual {v0, p1}, LV1/S2;->y(Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
