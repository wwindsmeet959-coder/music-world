.class public final synthetic LV1/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/Track;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V
    .locals 0

    iput p3, p0, LV1/P;->d:I

    iput-object p1, p0, LV1/P;->e:LV1/S2;

    iput-object p2, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LV1/P;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->d0(Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/P;->e:LV1/S2;

    const/4 v2, 0x0

    const/4 v3, 0x6

    invoke-static {v1, v0, v2, v3}, LV1/S2;->F(LV1/S2;Ljava/lang/String;Ljava/lang/Integer;I)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->e0(Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    const-string v0, "album"

    iget-object v1, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getAlbumId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    const-string v0, "artist"

    iget-object v1, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getArtistId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    iget-object v0, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->e0(Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    iget-object v0, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/P;->e:LV1/S2;

    const/4 v2, 0x0

    const/4 v3, 0x6

    invoke-static {v1, v0, v2, v3}, LV1/S2;->F(LV1/S2;Ljava/lang/String;Ljava/lang/Integer;I)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    iget-object v0, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->l()V

    const-string v1, "artist"

    iget-object v2, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getArtistId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    iget-object v0, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v0}, LV1/S2;->l()V

    const-string v1, "artist"

    iget-object v2, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Track;->getArtistId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_8
    const-string v0, "album"

    iget-object v1, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getAlbumId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_9
    iget-object v0, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->e0(Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_a
    const-string v0, "album"

    iget-object v1, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getAlbumId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_b
    iget-object v0, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    iget-object v2, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->I(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_c
    iget-object v0, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v1, v0}, LV1/S2;->e0(Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_d
    const-string v0, "album"

    iget-object v1, p0, LV1/P;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getAlbumId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LV1/P;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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
