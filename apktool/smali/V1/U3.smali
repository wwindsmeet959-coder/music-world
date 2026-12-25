.class public final LV1/U3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:La0/h;

.field public final synthetic g:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LV1/S2;La0/h;LJ/c0;I)V
    .locals 0

    iput p4, p0, LV1/U3;->d:I

    iput-object p1, p0, LV1/U3;->e:LV1/S2;

    iput-object p2, p0, LV1/U3;->f:La0/h;

    iput-object p3, p0, LV1/U3;->g:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, LV1/U3;->d:I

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
    sget-object p1, LV1/V3;->a:Ljava/util/List;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    invoke-static {}, Landroid/support/v4/media/session/b;->R()Li0/f;

    move-result-object v6

    const v0, -0x72bb75cb

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    iget-object v2, p0, LV1/U3;->e:LV1/S2;

    invoke-virtual {p2, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    iget-object v3, p0, LV1/U3;->f:La0/h;

    invoke-virtual {p2, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_2

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v1, v0, :cond_3

    :cond_2
    new-instance v7, LV1/T3;

    iget-object v4, p0, LV1/U3;->g:LJ/c0;

    const/4 v5, 0x2

    move-object v0, v7

    move-object v1, p3

    invoke-direct/range {v0 .. v5}, LV1/T3;-><init>(Ljava/lang/String;LV1/S2;La0/h;LJ/c0;I)V

    invoke-virtual {p2, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v7

    :cond_3
    check-cast v1, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    invoke-static {v6, p3, v1, p2, v0}, LV1/V3;->e(Li0/f;Ljava/lang/String;LD2/a;LJ/p;I)V

    goto :goto_1

    :cond_4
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

    if-ne p1, p3, :cond_6

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result p1

    if-nez p1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_5

    :cond_6
    :goto_3
    sget-object p1, LV1/V3;->a:Ljava/util/List;

    const/4 p3, 0x5

    invoke-static {p1, p3}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_9

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    invoke-static {}, Landroid/support/v4/media/session/b;->R()Li0/f;

    move-result-object v6

    const v0, 0x24375cd4

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    iget-object v2, p0, LV1/U3;->e:LV1/S2;

    invoke-virtual {p2, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    iget-object v3, p0, LV1/U3;->f:La0/h;

    invoke-virtual {p2, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_7

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v1, v0, :cond_8

    :cond_7
    new-instance v7, LV1/T3;

    iget-object v4, p0, LV1/U3;->g:LJ/c0;

    const/4 v5, 0x0

    move-object v0, v7

    move-object v1, p3

    invoke-direct/range {v0 .. v5}, LV1/T3;-><init>(Ljava/lang/String;LV1/S2;La0/h;LJ/c0;I)V

    invoke-virtual {p2, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v1, v7

    :cond_8
    check-cast v1, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    invoke-static {v6, p3, v1, p2, v0}, LV1/V3;->e(Li0/f;Ljava/lang/String;LD2/a;LJ/p;I)V

    goto :goto_4

    :cond_9
    :goto_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
