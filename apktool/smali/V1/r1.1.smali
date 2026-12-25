.class public final synthetic LV1/r1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Lcom/ar/music/app/data/Track;

.field public final synthetic g:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Lcom/ar/music/app/data/Track;Ljava/util/List;I)V
    .locals 0

    iput p4, p0, LV1/r1;->d:I

    iput-object p1, p0, LV1/r1;->e:LV1/S2;

    iput-object p2, p0, LV1/r1;->f:Lcom/ar/music/app/data/Track;

    iput-object p3, p0, LV1/r1;->g:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LV1/r1;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/r1;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    iget-object v3, p0, LV1/r1;->g:Ljava/util/List;

    invoke-static {v3, v2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/Track;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget-object v2, p0, LV1/r1;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->h0(Ljava/lang/String;Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/r1;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/r1;->e:LV1/S2;

    iget-object v2, p0, LV1/r1;->g:Ljava/util/List;

    invoke-virtual {v1, v0, v2}, LV1/S2;->h0(Ljava/lang/String;Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LV1/r1;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LV1/r1;->e:LV1/S2;

    iget-object v2, p0, LV1/r1;->g:Ljava/util/List;

    invoke-virtual {v1, v0, v2}, LV1/S2;->h0(Ljava/lang/String;Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    iget-object v0, p0, LV1/r1;->f:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    iget-object v3, p0, LV1/r1;->g:Ljava/util/List;

    invoke-static {v3, v2}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/Track;

    invoke-virtual {v3}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    iget-object v2, p0, LV1/r1;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->h0(Ljava/lang/String;Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
