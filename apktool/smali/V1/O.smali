.class public final synthetic LV1/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/Album;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Lcom/ar/music/app/data/Album;I)V
    .locals 0

    iput p3, p0, LV1/O;->d:I

    iput-object p1, p0, LV1/O;->e:LV1/S2;

    iput-object p2, p0, LV1/O;->f:Lcom/ar/music/app/data/Album;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LV1/O;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/O;->f:Lcom/ar/music/app/data/Album;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Album;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/O;->e:LV1/S2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "albumId"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v2}, Lcom/ar/music/app/data/LibrarySnapshot;->getSavedAlbumIds()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    new-instance v3, LV1/b2;

    const/4 v4, 0x3

    invoke-direct {v3, v2, v0, v4}, LV1/b2;-><init>(ZLjava/lang/String;I)V

    invoke-virtual {v1, v3}, LV1/S2;->k0(LD2/c;)V

    if-eqz v2, :cond_0

    const-string v0, "Removed from Your Library"

    goto :goto_0

    :cond_0
    const-string v0, "Saved to Your Library"

    :goto_0
    const-string v2, "success"

    invoke-virtual {v1, v0, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    const-string v0, "artist"

    iget-object v1, p0, LV1/O;->f:Lcom/ar/music/app/data/Album;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Album;->getArtistId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LV1/O;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    const-string v0, "album"

    iget-object v1, p0, LV1/O;->f:Lcom/ar/music/app/data/Album;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Album;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LV1/O;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->z(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
