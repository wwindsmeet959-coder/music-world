.class public final synthetic LV1/U0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:LV1/S2;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ZLV1/S2;Ljava/lang/Object;I)V
    .locals 0

    iput p4, p0, LV1/U0;->d:I

    iput-boolean p1, p0, LV1/U0;->e:Z

    iput-object p2, p0, LV1/U0;->f:LV1/S2;

    iput-object p3, p0, LV1/U0;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 7

    iget v0, p0, LV1/U0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, LV1/U0;->e:Z

    iget-object v1, p0, LV1/U0;->f:LV1/S2;

    iget-object v2, p0, LV1/U0;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    const-string v3, "default"

    const-string v4, "trackIds"

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v0, :cond_1

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-static {v2}, Lr2/l;->b0(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    new-instance v2, LI1/b;

    const/4 v4, 0x6

    invoke-direct {v2, v4, v0}, LI1/b;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v1, v2}, LV1/S2;->k0(LD2/c;)V

    const-string v0, "Removed songs from Liked Songs"

    invoke-virtual {v1, v0, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2

    :cond_1
    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    goto/16 :goto_2

    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_3
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Ljava/lang/String;

    iget-object v6, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v6}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LV1/j4;

    iget-object v6, v6, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v6}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_5

    const-string v0, "All songs already liked"

    invoke-virtual {v1, v0, v3}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_5
    new-instance v2, LV1/g2;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0}, LV1/g2;-><init>(ILjava/util/ArrayList;)V

    invoke-virtual {v1, v2}, LV1/S2;->k0(LD2/c;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v3, 0x1

    if-ne v0, v3, :cond_6

    const-string v0, "song"

    goto :goto_1

    :cond_6
    const-string v0, "songs"

    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Added "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " to Liked Songs"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "success"

    invoke-virtual {v1, v0, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-boolean v0, p0, LV1/U0;->e:Z

    iget-object v1, p0, LV1/U0;->f:LV1/S2;

    if-eqz v0, :cond_7

    invoke-virtual {v1}, LV1/S2;->C()V

    goto :goto_3

    :cond_7
    iget-object v0, p0, LV1/U0;->g:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LV1/S2;->g0(LV1/S2;Ljava/lang/String;)V

    :goto_3
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-boolean v0, p0, LV1/U0;->e:Z

    iget-object v1, p0, LV1/U0;->f:LV1/S2;

    if-eqz v0, :cond_8

    invoke-virtual {v1}, LV1/S2;->C()V

    goto :goto_4

    :cond_8
    iget-object v0, p0, LV1/U0;->g:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LV1/S2;->g0(LV1/S2;Ljava/lang/String;)V

    :goto_4
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    iget-boolean v0, p0, LV1/U0;->e:Z

    iget-object v1, p0, LV1/U0;->f:LV1/S2;

    if-eqz v0, :cond_9

    invoke-virtual {v1}, LV1/S2;->f0()V

    goto :goto_5

    :cond_9
    iget-object v0, p0, LV1/U0;->g:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LV1/S2;->g0(LV1/S2;Ljava/lang/String;)V

    :goto_5
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    iget-boolean v0, p0, LV1/U0;->e:Z

    iget-object v1, p0, LV1/U0;->f:LV1/S2;

    if-eqz v0, :cond_a

    invoke-virtual {v1}, LV1/S2;->f0()V

    goto :goto_6

    :cond_a
    iget-object v0, p0, LV1/U0;->g:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, LV1/S2;->g0(LV1/S2;Ljava/lang/String;)V

    :goto_6
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
