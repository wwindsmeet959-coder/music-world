.class public final synthetic LV1/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Ljava/util/List;I)V
    .locals 0

    .line 1
    iput p3, p0, LV1/U;->d:I

    iput-object p1, p0, LV1/U;->e:LV1/S2;

    iput-object p2, p0, LV1/U;->f:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;LV1/S2;I)V
    .locals 0

    .line 2
    iput p3, p0, LV1/U;->d:I

    iput-object p1, p0, LV1/U;->f:Ljava/util/List;

    iput-object p2, p0, LV1/U;->e:LV1/S2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LV1/U;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/U;->e:LV1/S2;

    iget-object v1, p0, LV1/U;->f:Ljava/util/List;

    invoke-virtual {v0, v1}, LV1/S2;->J(Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/U;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/U;->e:LV1/S2;

    invoke-virtual {v2, v1, v0}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    :cond_0
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LV1/U;->f:Ljava/util/List;

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    iget-object v2, p0, LV1/U;->e:LV1/S2;

    invoke-virtual {v2, v0, v1}, LV1/S2;->I(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    iget-object v0, p0, LV1/U;->e:LV1/S2;

    iget-object v1, p0, LV1/U;->f:Ljava/util/List;

    invoke-virtual {v0, v1}, LV1/S2;->J(Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_3
    iget-object v0, p0, LV1/U;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/U;->e:LV1/S2;

    invoke-virtual {v2, v1, v0}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    :cond_1
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    iget-object v0, p0, LV1/U;->e:LV1/S2;

    iget-object v1, p0, LV1/U;->f:Ljava/util/List;

    invoke-virtual {v0, v1}, LV1/S2;->J(Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    iget-object v0, p0, LV1/U;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/U;->e:LV1/S2;

    invoke-virtual {v2, v1, v0}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    :cond_2
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    iget-object v0, p0, LV1/U;->e:LV1/S2;

    iget-object v1, p0, LV1/U;->f:Ljava/util/List;

    invoke-virtual {v0, v1}, LV1/S2;->J(Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    iget-object v0, p0, LV1/U;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/U;->e:LV1/S2;

    invoke-virtual {v2, v1, v0}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    :cond_3
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_8
    iget-object v0, p0, LV1/U;->f:Ljava/util/List;

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/U;->e:LV1/S2;

    invoke-virtual {v2, v1, v0}, LV1/S2;->h0(Ljava/lang/String;Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_9
    iget-object v0, p0, LV1/U;->f:Ljava/util/List;

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/U;->e:LV1/S2;

    invoke-virtual {v2, v1, v0}, LV1/S2;->h0(Ljava/lang/String;Ljava/util/List;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_a
    iget-object v0, p0, LV1/U;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    invoke-static {v0}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LV1/U;->e:LV1/S2;

    invoke-virtual {v2, v1, v0}, LV1/S2;->h0(Ljava/lang/String;Ljava/util/List;)V

    :cond_4
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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
