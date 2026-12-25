.class public final LV1/K0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:LV1/j4;

.field public final synthetic g:LV1/S2;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LV1/j4;LV1/S2;I)V
    .locals 0

    iput p4, p0, LV1/K0;->d:I

    iput-object p1, p0, LV1/K0;->e:Ljava/util/List;

    iput-object p2, p0, LV1/K0;->f:LV1/j4;

    iput-object p3, p0, LV1/K0;->g:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    iget v0, p0, LV1/K0;->d:I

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

    goto :goto_4

    :cond_1
    :goto_0
    iget-object p1, p0, LV1/K0;->e:Ljava/util/List;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Lcom/ar/music/app/data/UserPlaylist;

    invoke-static {p2}, LV1/C0;->w(LJ/p;)Z

    move-result p3

    if-eqz p3, :cond_2

    const/16 p3, 0xa4

    :goto_2
    int-to-float p3, p3

    move v4, p3

    goto :goto_3

    :cond_2
    const/16 p3, 0xc4

    goto :goto_2

    :goto_3
    sget p3, Lcom/ar/music/app/data/UserPlaylist;->$stable:I

    or-int/lit16 v6, p3, 0x240

    const/4 v3, 0x0

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    move-object v5, p2

    invoke-static/range {v0 .. v6}, Lp3/d;->i(Lcom/ar/music/app/data/UserPlaylist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    goto :goto_1

    :cond_3
    :goto_4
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

    if-ne p1, p3, :cond_5

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_5

    :cond_4
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_9

    :cond_5
    :goto_5
    iget-object p1, p0, LV1/K0;->e:Ljava/util/List;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Lcom/ar/music/app/data/Album;

    invoke-static {p2}, LV1/C0;->w(LJ/p;)Z

    move-result p3

    if-eqz p3, :cond_6

    const/16 p3, 0xa4

    :goto_7
    int-to-float p3, p3

    move v4, p3

    goto :goto_8

    :cond_6
    const/16 p3, 0xc4

    goto :goto_7

    :goto_8
    sget p3, Lcom/ar/music/app/data/Album;->$stable:I

    or-int/lit16 v6, p3, 0x240

    const/4 v3, 0x0

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    move-object v5, p2

    invoke-static/range {v0 .. v6}, Lp3/d;->a(Lcom/ar/music/app/data/Album;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    goto :goto_6

    :cond_7
    :goto_9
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

    if-ne p1, p3, :cond_9

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_8

    goto :goto_a

    :cond_8
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_e

    :cond_9
    :goto_a
    iget-object p1, p0, LV1/K0;->e:Ljava/util/List;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Lcom/ar/music/app/data/Artist;

    invoke-static {p2}, LV1/C0;->w(LJ/p;)Z

    move-result p3

    if-eqz p3, :cond_a

    const/16 p3, 0x96

    :goto_c
    int-to-float p3, p3

    move v4, p3

    goto :goto_d

    :cond_a
    const/16 p3, 0xb4

    goto :goto_c

    :goto_d
    sget p3, Lcom/ar/music/app/data/Artist;->$stable:I

    or-int/lit16 v6, p3, 0x1230

    const/4 v3, 0x0

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    move-object v5, p2

    invoke-static/range {v0 .. v6}, Lp3/d;->b(Lcom/ar/music/app/data/Artist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    goto :goto_b

    :cond_b
    :goto_e
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Lt/r;

    move-object v8, p2

    check-cast v8, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p2

    const-string p3, "$this$GlassPanel"

    invoke-static {p3, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p2, 0x11

    const/16 p2, 0x10

    if-ne p1, p2, :cond_d

    invoke-virtual {v8}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_c

    goto :goto_f

    :cond_c
    invoke-virtual {v8}, LJ/p;->Q()V

    goto :goto_12

    :cond_d
    :goto_f
    new-instance v0, Ljava/util/ArrayList;

    iget-object p1, p0, LV1/K0;->e:Ljava/util/List;

    const/16 p2, 0xa

    invoke-static {p1, p2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result p3

    invoke-direct {v0, p3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_10
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_e
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {p1, p2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result p2

    invoke-direct {v3, p2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_11
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_f

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ar/music/app/data/Track;

    invoke-virtual {p2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_f
    invoke-static {v8}, LV1/C0;->w(LJ/p;)Z

    move-result p1

    xor-int/lit8 v5, p1, 0x1

    const/4 v4, 0x1

    const/16 v9, 0x6240

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v9}, LE1/b;->l(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_12
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Lt/r;

    move-object v8, p2

    check-cast v8, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p2

    const-string p3, "$this$GlassPanel"

    invoke-static {p3, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p2, 0x11

    const/16 p2, 0x10

    if-ne p1, p2, :cond_11

    invoke-virtual {v8}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_10

    goto :goto_13

    :cond_10
    invoke-virtual {v8}, LJ/p;->Q()V

    goto :goto_16

    :cond_11
    :goto_13
    new-instance v0, Ljava/util/ArrayList;

    iget-object p1, p0, LV1/K0;->e:Ljava/util/List;

    const/16 p2, 0xa

    invoke-static {p1, p2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result p3

    invoke-direct {v0, p3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_14
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_12

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_12
    new-instance v3, Ljava/util/ArrayList;

    invoke-static {p1, p2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result p2

    invoke-direct {v3, p2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_15
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_13

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ar/music/app/data/Track;

    invoke-virtual {p2}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_15

    :cond_13
    invoke-static {v8}, LV1/C0;->w(LJ/p;)Z

    move-result p1

    xor-int/lit8 v5, p1, 0x1

    const/4 v4, 0x0

    const/16 v9, 0x6240

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v9}, LE1/b;->l(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_16
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Lt/P;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string v0, "$this$FlowRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_15

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_14

    goto :goto_17

    :cond_14
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_1c

    :cond_15
    :goto_17
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iget-object p3, p0, LV1/K0;->e:Ljava/util/List;

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_16
    :goto_18
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_17

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/ar/music/app/data/Artist;

    iget-object v2, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, v2, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v2}, Lcom/ar/music/app/data/LibrarySnapshot;->getFollowedArtistIds()Ljava/util/List;

    move-result-object v2

    invoke-virtual {v1}, Lcom/ar/music/app/data/Artist;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_16

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_18

    :cond_17
    const/16 p3, 0xc

    invoke-static {p1, p3}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_19
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_19

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Lcom/ar/music/app/data/Artist;

    invoke-static {p2}, LV1/C0;->w(LJ/p;)Z

    move-result p3

    if-eqz p3, :cond_18

    const/16 p3, 0x96

    :goto_1a
    int-to-float p3, p3

    move v4, p3

    goto :goto_1b

    :cond_18
    const/16 p3, 0xb0

    goto :goto_1a

    :goto_1b
    sget p3, Lcom/ar/music/app/data/Artist;->$stable:I

    or-int/lit16 v6, p3, 0x1230

    const/4 v3, 0x0

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    move-object v5, p2

    invoke-static/range {v0 .. v6}, Lp3/d;->b(Lcom/ar/music/app/data/Artist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    goto :goto_19

    :cond_19
    :goto_1c
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    check-cast p1, Lt/P;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    const-string v0, "$this$FlowRow"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_1b

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_1a

    goto :goto_1d

    :cond_1a
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_21

    :cond_1b
    :goto_1d
    iget-object p1, p0, LV1/K0;->e:Ljava/util/List;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1e
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_1d

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Lcom/ar/music/app/data/Artist;

    invoke-static {p2}, LV1/C0;->w(LJ/p;)Z

    move-result p3

    if-eqz p3, :cond_1c

    const/16 p3, 0x96

    :goto_1f
    int-to-float p3, p3

    move v4, p3

    goto :goto_20

    :cond_1c
    const/16 p3, 0xb0

    goto :goto_1f

    :goto_20
    sget p3, Lcom/ar/music/app/data/Artist;->$stable:I

    or-int/lit16 v6, p3, 0x1230

    const/4 v3, 0x0

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    move-object v5, p2

    invoke-static/range {v0 .. v6}, Lp3/d;->b(Lcom/ar/music/app/data/Artist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    goto :goto_1e

    :cond_1d
    :goto_21
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    check-cast p1, Lt/r;

    move-object v8, p2

    check-cast v8, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p2

    const-string p3, "$this$GlassPanel"

    invoke-static {p3, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p2, 0x11

    const/16 p2, 0x10

    if-ne p1, p2, :cond_1f

    invoke-virtual {v8}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_1e

    goto :goto_22

    :cond_1e
    invoke-virtual {v8}, LJ/p;->Q()V

    goto :goto_23

    :cond_1f
    :goto_22
    invoke-static {v8}, LV1/C0;->w(LJ/p;)Z

    move-result p1

    xor-int/lit8 v5, p1, 0x1

    const/4 v4, 0x0

    const/16 v9, 0x6240

    iget-object v3, p0, LV1/K0;->e:Ljava/util/List;

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, v3

    invoke-static/range {v0 .. v9}, LE1/b;->l(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_23
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_7
    check-cast p1, Lt/r;

    move-object v8, p2

    check-cast v8, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p2

    const-string p3, "$this$GlassPanel"

    invoke-static {p3, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 p1, p2, 0x11

    const/16 p2, 0x10

    if-ne p1, p2, :cond_21

    invoke-virtual {v8}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_20

    goto :goto_24

    :cond_20
    invoke-virtual {v8}, LJ/p;->Q()V

    goto :goto_25

    :cond_21
    :goto_24
    const/4 v5, 0x0

    const v9, 0x36240

    iget-object v3, p0, LV1/K0;->e:Ljava/util/List;

    iget-object v1, p0, LV1/K0;->f:LV1/j4;

    iget-object v2, p0, LV1/K0;->g:LV1/S2;

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, v3

    invoke-static/range {v0 .. v9}, LE1/b;->l(Ljava/util/List;LV1/j4;LV1/S2;Ljava/util/List;ZZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_25
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
