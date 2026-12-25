.class public final LV1/w1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;


# direct methods
.method public synthetic constructor <init>(LV1/S2;I)V
    .locals 0

    iput p2, p0, LV1/w1;->d:I

    iput-object p1, p0, LV1/w1;->e:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LV1/w1;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance p2, LV1/w1;

    iget-object v0, p0, LV1/w1;->e:LV1/S2;

    const/4 v1, 0x3

    invoke-direct {p2, v0, v1}, LV1/w1;-><init>(LV1/S2;I)V

    const v1, -0x5f1d95c2

    invoke-static {v1, p2, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object p2

    const-string v1, "About the Creator"

    const-string v2, "The story, vision and message from Nishant, founder and creator of AR MUSIC."

    const/16 v3, 0x1b6

    invoke-static {v1, v2, p2, p1, v3}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    new-instance p2, LV1/w1;

    const/4 v1, 0x4

    invoke-direct {p2, v0, v1}, LV1/w1;-><init>(LV1/S2;I)V

    const v0, 0x1515c67

    invoke-static {v0, p2, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object p2

    const-string v0, "Help & Guide"

    const-string v1, "Getting started, playback, library, lyrics, personalization, customization, troubleshooting and privacy."

    invoke-static {v0, v1, p2, p1, v3}, LV1/g4;->e(Ljava/lang/String;Ljava/lang/String;LR/a;LJ/p;I)V

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_3

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v10}, LJ/p;->Q()V

    goto :goto_3

    :cond_3
    :goto_2
    invoke-static {}, Lm0/d;->R()Li0/f;

    move-result-object v3

    sget-object p1, LV/n;->a:LV/n;

    const-string p2, "open-guide"

    invoke-static {p1, p2}, Landroidx/compose/ui/platform/a;->a(LV/q;Ljava/lang/String;)LV/q;

    move-result-object v2

    const p1, 0xf9913cc

    invoke-virtual {v10, p1}, LJ/p;->V(I)V

    iget-object p1, p0, LV1/w1;->e:LV1/S2;

    invoke-virtual {v10, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_4

    sget-object p2, LJ/l;->a:LJ/W;

    if-ne v0, p2, :cond_5

    :cond_4
    new-instance v0, LV1/a4;

    const/16 p2, 0xa

    invoke-direct {v0, p1, p2}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    move-object v1, v0

    check-cast v1, LD2/a;

    const/4 p1, 0x0

    invoke-virtual {v10, p1}, LJ/p;->q(Z)V

    const v11, 0x30000186

    const/16 v12, 0x1f0

    const-string v0, "Open guide"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x1

    invoke-static/range {v0 .. v12}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_7

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v10}, LJ/p;->Q()V

    goto :goto_5

    :cond_7
    :goto_4
    invoke-static {}, Lp3/d;->C()Li0/f;

    move-result-object v3

    sget-object p1, LV/n;->a:LV/n;

    const-string p2, "open-about"

    invoke-static {p1, p2}, Landroidx/compose/ui/platform/a;->a(LV/q;Ljava/lang/String;)LV/q;

    move-result-object v2

    const p1, 0xf98e72c

    invoke-virtual {v10, p1}, LJ/p;->V(I)V

    iget-object p1, p0, LV1/w1;->e:LV1/S2;

    invoke-virtual {v10, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_8

    sget-object p2, LJ/l;->a:LJ/W;

    if-ne v0, p2, :cond_9

    :cond_8
    new-instance v0, LV1/a4;

    const/16 p2, 0x9

    invoke-direct {v0, p1, p2}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_9
    move-object v1, v0

    check-cast v1, LD2/a;

    const/4 p1, 0x0

    invoke-virtual {v10, p1}, LJ/p;->q(Z)V

    const v11, 0x30000186

    const/16 v12, 0x1f0

    const-string v0, "Open"

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x1

    invoke-static/range {v0 .. v12}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :goto_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_b

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {v10}, LJ/p;->Q()V

    goto :goto_7

    :cond_b
    :goto_6
    const p1, 0xf90c589

    invoke-virtual {v10, p1}, LJ/p;->V(I)V

    iget-object p1, p0, LV1/w1;->e:LV1/S2;

    invoke-virtual {v10, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_c

    sget-object p2, LJ/l;->a:LJ/W;

    if-ne v0, p2, :cond_d

    :cond_c
    new-instance v0, LV1/a4;

    const/4 p2, 0x2

    invoke-direct {v0, p1, p2}, LV1/a4;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object v1, v0

    check-cast v1, LD2/a;

    const/4 p1, 0x0

    invoke-virtual {v10, p1}, LJ/p;->q(Z)V

    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v3

    const v11, 0x30000006

    const/16 v12, 0x1f4

    const-string v0, "Preview"

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x1

    invoke-static/range {v0 .. v12}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :goto_7
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_f

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_e

    goto :goto_8

    :cond_e
    invoke-virtual {v10}, LJ/p;->Q()V

    goto :goto_9

    :cond_f
    :goto_8
    invoke-static {v10}, LV1/C0;->w(LJ/p;)Z

    move-result p1

    if-nez p1, :cond_12

    const p1, -0x131a6865

    invoke-virtual {v10, p1}, LJ/p;->V(I)V

    iget-object p1, p0, LV1/w1;->e:LV1/S2;

    invoke-virtual {v10, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_10

    sget-object p2, LJ/l;->a:LJ/W;

    if-ne v0, p2, :cond_11

    :cond_10
    new-instance v0, LV1/h3;

    const/16 p2, 0xc

    invoke-direct {v0, p1, p2}, LV1/h3;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    move-object v1, v0

    check-cast v1, LD2/a;

    const/4 p1, 0x0

    invoke-virtual {v10, p1}, LJ/p;->q(Z)V

    invoke-static {}, Lm0/d;->V()Li0/f;

    move-result-object v3

    const/4 v11, 0x6

    const/16 v12, 0x3f4

    const-string v0, "Open settings"

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v0 .. v12}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :cond_12
    :goto_9
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    move-object v10, p1

    check-cast v10, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_14

    invoke-virtual {v10}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_13

    goto :goto_a

    :cond_13
    invoke-virtual {v10}, LJ/p;->Q()V

    goto :goto_b

    :cond_14
    :goto_a
    const p1, -0x22c26c6e

    invoke-virtual {v10, p1}, LJ/p;->V(I)V

    iget-object p1, p0, LV1/w1;->e:LV1/S2;

    invoke-virtual {v10, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result p2

    invoke-virtual {v10}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p2, :cond_15

    sget-object p2, LJ/l;->a:LJ/W;

    if-ne v0, p2, :cond_16

    :cond_15
    new-instance v0, LV1/c1;

    const/16 p2, 0x9

    invoke-direct {v0, p1, p2}, LV1/c1;-><init>(LV1/S2;I)V

    invoke-virtual {v10, v0}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_16
    move-object v1, v0

    check-cast v1, LD2/a;

    const/4 p1, 0x0

    invoke-virtual {v10, p1}, LJ/p;->q(Z)V

    invoke-static {}, Lp3/l;->D()Li0/f;

    move-result-object v3

    invoke-static {v10}, LV1/C0;->w(LJ/p;)Z

    move-result v9

    const/4 v11, 0x6

    const/16 v12, 0x1f4

    const-string v0, "New playlist"

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v0 .. v12}, LV1/C0;->j(Ljava/lang/String;LD2/a;LV/q;Li0/f;Li0/f;ZZZZZLJ/p;II)V

    :goto_b
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
