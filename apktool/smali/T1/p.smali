.class public final LT1/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LT1/p;->d:I

    iput-object p2, p0, LT1/p;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    move-object/from16 v0, p0

    sget-object v1, Lq2/y;->a:Lq2/y;

    iget-object v2, v0, LT1/p;->e:Ljava/lang/Object;

    const/4 v3, 0x2

    iget v4, v0, LT1/p;->d:I

    packed-switch v4, :pswitch_data_0

    move-object/from16 v12, p1

    check-cast v12, LJ/p;

    move-object/from16 v4, p2

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    and-int/lit8 v4, v4, 0x3

    if-ne v4, v3, :cond_1

    invoke-virtual {v12}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v12}, LJ/p;->Q()V

    goto :goto_1

    :cond_1
    :goto_0
    check-cast v2, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v2}, Lcom/ar/music/app/data/UserPlaylist;->getArtStyle()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, Lcom/ar/music/app/data/UserPlaylist;->getPaletteKey()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v8

    const-string v10, "Your playlist"

    const/4 v11, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const v13, 0x36180

    invoke-static/range {v5 .. v13}, Lp3/l;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_1
    return-object v1

    :pswitch_0
    move-object/from16 v21, p1

    check-cast v21, LJ/p;

    move-object/from16 v4, p2

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    and-int/lit8 v4, v4, 0x3

    if-ne v4, v3, :cond_3

    invoke-virtual/range {v21 .. v21}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {v21 .. v21}, LJ/p;->Q()V

    goto :goto_3

    :cond_3
    :goto_2
    check-cast v2, Lcom/ar/music/app/data/Artist;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Artist;->getArtStyle()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v2}, Lcom/ar/music/app/data/Artist;->getPaletteKey()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v2}, Lcom/ar/music/app/data/Artist;->getArtworkUrl()Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v2}, Lcom/ar/music/app/data/Artist;->getName()Ljava/lang/String;

    move-result-object v17

    const-string v19, "Artist"

    const/16 v20, 0x0

    const/16 v18, 0x1

    const v22, 0x36000

    invoke-static/range {v14 .. v22}, Lp3/l;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_3
    return-object v1

    :pswitch_1
    move-object/from16 v9, p1

    check-cast v9, LJ/p;

    move-object/from16 v4, p2

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    and-int/lit8 v4, v4, 0x3

    if-ne v4, v3, :cond_5

    invoke-virtual {v9}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v9}, LJ/p;->Q()V

    goto :goto_5

    :cond_5
    :goto_4
    check-cast v2, Lcom/ar/music/app/data/Album;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Album;->getArtStyle()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lcom/ar/music/app/data/Album;->getPaletteKey()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Lcom/ar/music/app/data/Album;->getArtworkUrl()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, Lcom/ar/music/app/data/Album;->getTitle()Ljava/lang/String;

    move-result-object v6

    const-string v7, "Album"

    const/4 v8, 0x0

    const/4 v10, 0x0

    const v11, 0x36000

    move-object v2, v3

    move-object v3, v4

    move-object v4, v5

    move-object v5, v6

    move v6, v10

    move v10, v11

    invoke-static/range {v2 .. v10}, Lp3/l;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LV/q;LJ/p;I)V

    :goto_5
    return-object v1

    :pswitch_2
    move-object/from16 v4, p1

    check-cast v4, LJ/p;

    move-object/from16 v5, p2

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    and-int/lit8 v5, v5, 0x3

    if-ne v5, v3, :cond_7

    invoke-virtual {v4}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_6

    :cond_6
    invoke-virtual {v4}, LJ/p;->Q()V

    goto :goto_7

    :cond_7
    :goto_6
    sget v3, Lcom/ar/music/app/MainActivity;->B:I

    check-cast v2, Lcom/ar/music/app/MainActivity;

    iget-object v2, v2, Lcom/ar/music/app/MainActivity;->A:LD0/p;

    invoke-virtual {v2}, LD0/p;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/S2;

    const/4 v3, 0x0

    invoke-static {v2, v4, v3}, Landroid/support/v4/media/session/b;->a(LV1/S2;LJ/p;I)V

    :goto_7
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
