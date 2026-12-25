.class public final LV1/t1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:LV1/j4;

.field public final synthetic g:LV1/S2;

.field public final synthetic h:F


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LV1/j4;LV1/S2;FI)V
    .locals 0

    iput p5, p0, LV1/t1;->d:I

    iput-object p1, p0, LV1/t1;->e:Ljava/util/List;

    iput-object p2, p0, LV1/t1;->f:LV1/j4;

    iput-object p3, p0, LV1/t1;->g:LV1/S2;

    iput p4, p0, LV1/t1;->h:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LV1/t1;->d:I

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

    goto :goto_2

    :cond_1
    :goto_0
    iget-object p1, p0, LV1/t1;->e:Ljava/util/List;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Lcom/ar/music/app/data/UserPlaylist;

    sget p3, Lcom/ar/music/app/data/UserPlaylist;->$stable:I

    or-int/lit16 v6, p3, 0x240

    iget-object v1, p0, LV1/t1;->f:LV1/j4;

    iget-object v2, p0, LV1/t1;->g:LV1/S2;

    const/4 v3, 0x0

    iget v4, p0, LV1/t1;->h:F

    move-object v5, p2

    invoke-static/range {v0 .. v6}, Lp3/d;->i(Lcom/ar/music/app/data/UserPlaylist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    goto :goto_1

    :cond_2
    :goto_2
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

    if-ne p1, p3, :cond_4

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_5

    :cond_4
    :goto_3
    iget-object p1, p0, LV1/t1;->e:Ljava/util/List;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    move-object v0, p3

    check-cast v0, Lcom/ar/music/app/data/Album;

    sget p3, Lcom/ar/music/app/data/Album;->$stable:I

    or-int/lit16 v6, p3, 0x240

    iget-object v1, p0, LV1/t1;->f:LV1/j4;

    iget-object v2, p0, LV1/t1;->g:LV1/S2;

    const/4 v3, 0x0

    iget v4, p0, LV1/t1;->h:F

    move-object v5, p2

    invoke-static/range {v0 .. v6}, Lp3/d;->a(Lcom/ar/music/app/data/Album;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V

    goto :goto_4

    :cond_5
    :goto_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
