.class public final LV1/n3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, LV1/n3;->d:I

    iput-object p1, p0, LV1/n3;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/n3;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LV1/n3;->d:I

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

    goto/16 :goto_1

    :cond_1
    :goto_0
    const p1, 0x75d377c

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    iget-object p1, p0, LV1/n3;->e:Ljava/lang/Object;

    check-cast p1, Lcom/ar/music/app/data/UserProfile;

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->isPrivate()Z

    move-result p3

    if-eqz p3, :cond_2

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v0, "Private \u00b7 local only"

    const/4 v1, 0x0

    const/16 v5, 0x186

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_2
    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    const v0, 0x75d43d8

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getLocation()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->isPrivate()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getLocation()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/16 v5, 0x180

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_3
    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    const v0, 0x75d537d

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    iget-object v0, p0, LV1/n3;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_4

    const-string v1, "Joined "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/16 v5, 0x180

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_4
    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    const v0, 0x75d5fe0

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getShowProfilePicture()Z

    move-result v0

    if-nez v0, :cond_5

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v0, "Picture hidden"

    const/4 v1, 0x0

    const/16 v5, 0x186

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_5
    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    const v0, 0x75d6ca0

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getShowListeningHistory()Z

    move-result v0

    if-nez v0, :cond_6

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v0, "Stats hidden"

    const/4 v1, 0x0

    const/16 v5, 0x186

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_6
    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/UserProfile;->getShowRecentlyPlayed()Z

    move-result p1

    if-nez p1, :cond_7

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v0, "Recent hidden"

    const/4 v1, 0x0

    const/16 v5, 0x186

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_7
    :goto_1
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

    if-ne p1, p3, :cond_9

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_8

    goto :goto_2

    :cond_8
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_3

    :cond_9
    :goto_2
    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v0, "AR Stream"

    const/4 v1, 0x0

    const/16 v5, 0x186

    const/16 v6, 0xa

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    const/4 v2, 0x0

    const-string v0, "High quality"

    const/4 v5, 0x6

    const/16 v6, 0xe

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    iget-object p1, p0, LV1/n3;->e:Ljava/lang/Object;

    check-cast p1, Lcom/ar/music/app/data/Track;

    invoke-static {p1}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, Lcom/ar/music/app/data/ModelsKt;->moodLabel(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    const p3, -0x746cb0c5

    invoke-virtual {p2, p3}, LJ/p;->V(I)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getPrimaryArtist()Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result p3

    if-nez p3, :cond_a

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getPrimaryArtist()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xe

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_a
    const/4 p3, 0x0

    invoke-virtual {p2, p3}, LJ/p;->q(Z)V

    iget-object p3, p0, LV1/n3;->f:Ljava/lang/Object;

    check-cast p3, LV1/j4;

    iget-object p3, p3, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {p3}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object p3

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p3, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    const/4 v2, 0x0

    const/4 v3, 0x1

    const-string v0, "Liked"

    const/4 v1, 0x0

    const/16 v5, 0xc06

    const/4 v6, 0x6

    move-object v4, p2

    invoke-static/range {v0 .. v6}, LV1/C0;->c(Ljava/lang/String;LV/q;ZZLJ/p;II)V

    :cond_b
    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
