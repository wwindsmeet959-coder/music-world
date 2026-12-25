.class public final synthetic LV1/P0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ/c0;LV1/S2;La0/h;)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    iput v0, p0, LV1/P0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/P0;->g:Ljava/lang/Object;

    iput-object p2, p0, LV1/P0;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/P0;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ar/music/app/data/Track;LV1/S2;Lcom/ar/music/app/data/DownloadRecord;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LV1/P0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/P0;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/P0;->f:Ljava/lang/Object;

    iput-object p3, p0, LV1/P0;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p4, p0, LV1/P0;->d:I

    iput-object p1, p0, LV1/P0;->f:Ljava/lang/Object;

    iput-object p2, p0, LV1/P0;->g:Ljava/lang/Object;

    iput-object p3, p0, LV1/P0;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 7

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget-object v1, p0, LV1/P0;->e:Ljava/lang/Object;

    iget-object v2, p0, LV1/P0;->f:Ljava/lang/Object;

    iget-object v3, p0, LV1/P0;->g:Ljava/lang/Object;

    iget v4, p0, LV1/P0;->d:I

    packed-switch v4, :pswitch_data_0

    check-cast v3, LJ/c0;

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    check-cast v2, LV1/S2;

    check-cast v1, La0/h;

    invoke-static {v2, v1, v3, v4}, LV1/V3;->c(LV1/S2;La0/h;LJ/c0;Ljava/lang/String;)V

    return-object v0

    :pswitch_0
    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    const/16 v5, 0x1e

    invoke-static {v5, v4}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_0

    goto :goto_2

    :cond_0
    check-cast v3, LJ/c0;

    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v5

    const/16 v6, 0x8

    if-lt v5, v6, :cond_1

    const-string v2, "You can list up to 8 favourite artists."

    check-cast v1, LJ/c0;

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_2

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-static {v5, v4}, LN2/v;->m0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_1

    :cond_4
    :goto_0
    invoke-interface {v3}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v1, v4}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-interface {v3, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :goto_1
    const-string v1, ""

    invoke-interface {v2, v1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :goto_2
    return-object v0

    :pswitch_1
    check-cast v3, LV1/i4;

    iget-object v3, v3, LV1/i4;->b:Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    check-cast v2, LV1/S2;

    iget-object v4, v2, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v4, :cond_5

    goto :goto_3

    :cond_5
    iget-object v5, v2, LV1/S2;->m:LT2/Q;

    invoke-virtual {v5}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget v6, v5, LV1/j4;->I:I

    if-eq v3, v6, :cond_6

    if-ltz v3, :cond_6

    iget-object v5, v5, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    if-ge v3, v5, :cond_6

    invoke-virtual {v4, v3}, Landroidx/media3/session/MediaController;->removeMediaItem(I)V

    invoke-virtual {v2}, LV1/S2;->c0()V

    invoke-virtual {v2}, LV1/S2;->G()V

    :cond_6
    :goto_3
    const-string v3, "Removed from queue"

    const-string v4, "default"

    invoke-virtual {v2, v3, v4}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    check-cast v1, LD2/a;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    return-object v0

    :pswitch_2
    sget-object v4, LV1/B1;->a:Ljava/util/List;

    check-cast v3, LJ/c0;

    check-cast v2, Ljava/lang/String;

    invoke-interface {v3, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    check-cast v1, LJ/c0;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v1, v2}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v0

    :pswitch_3
    check-cast v1, Lcom/ar/music/app/data/Track;

    if-eqz v1, :cond_7

    check-cast v3, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v3}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast v2, LV1/S2;

    invoke-virtual {v2, v1, v3}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    :cond_7
    return-object v0

    :pswitch_4
    check-cast v3, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v3}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v3

    check-cast v1, Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    check-cast v2, LV1/S2;

    invoke-virtual {v2, v3, v1}, LV1/S2;->N(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
