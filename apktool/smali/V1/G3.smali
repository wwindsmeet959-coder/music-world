.class public final LV1/G3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LV1/G3;->d:I

    iput-object p2, p0, LV1/G3;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LV1/G3;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lt/P;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string v0, "$this$FlowRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_1

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LJ/p;->Q()V

    goto/16 :goto_3

    :cond_1
    :goto_0
    iget-object p1, p0, LV1/G3;->e:Ljava/lang/Object;

    check-cast p1, Lcom/ar/music/app/data/Settings;

    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getPlaybackSpeed()F

    move-result p3

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float v0, p3, v0

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const v1, 0x3c23d70a    # 0.01f

    cmpg-float v0, v0, v1

    if-gez v0, :cond_2

    const-string p3, "1\u00d7 speed"

    :goto_1
    move-object v0, p3

    goto :goto_2

    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string p3, "\u00d7 speed"

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    goto :goto_1

    :goto_2
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xe

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    const p3, 0x23b762c6

    invoke-virtual {p2, p3}, LJ/p;->V(I)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getCrossfade()I

    move-result p3

    if-lez p3, :cond_3

    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getCrossfade()I

    move-result p3

    const-string v0, "Crossfade "

    const-string v1, "s"

    invoke-static {v0, v1, p3}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xe

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_3
    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    const v0, 0x23b76d47

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getGapless()Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-string v0, "Gapless"

    const/4 v1, 0x0

    const/4 v5, 0x6

    const/16 v6, 0xe

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_4
    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getEqualizerEnabled()Z

    move-result p1

    if-eqz p1, :cond_5

    const/4 v2, 0x0

    const/4 v3, 0x1

    const-string v0, "EQ on"

    const/4 v1, 0x0

    const/16 v5, 0xc06

    const/4 v6, 0x6

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_5
    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lt/P;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string v0, "$this$FlowRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_7

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_6

    :cond_7
    :goto_4
    iget-object p1, p0, LV1/G3;->e:Ljava/lang/Object;

    check-cast p1, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getFavoriteArtists()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Ljava/lang/String;

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/16 v5, 0x180

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    goto :goto_5

    :cond_8
    :goto_6
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Lt/P;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string v0, "$this$FlowRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_a

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_9

    goto :goto_7

    :cond_9
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_9

    :cond_a
    :goto_7
    iget-object p1, p0, LV1/G3;->e:Ljava/lang/Object;

    check-cast p1, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getGenres()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Ljava/lang/String;

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v1, 0x0

    const/16 v5, 0xc00

    const/4 v6, 0x6

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    goto :goto_8

    :cond_b
    :goto_9
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Lt/P;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string v0, "$this$FlowRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_d

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_c

    goto :goto_a

    :cond_c
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_d

    :cond_d
    :goto_a
    const p1, -0x7b76b992

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    iget-object p1, p0, LV1/G3;->e:Ljava/lang/Object;

    check-cast p1, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getGenres()Ljava/util/List;

    move-result-object p3

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_b
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v1, 0x0

    const/16 v5, 0xc00

    const/4 v6, 0x6

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    goto :goto_b

    :cond_e
    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getFavoriteArtists()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_f

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Ljava/lang/String;

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/16 v5, 0x180

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    goto :goto_c

    :cond_f
    :goto_d
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
