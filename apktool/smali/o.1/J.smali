.class public final Lo/J;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/I;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, Lo/J;->a:I

    iput-object p1, p0, Lo/J;->b:Ljava/lang/Object;

    iput-object p2, p0, Lo/J;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    const/4 v0, 0x0

    iget-object v1, p0, Lo/J;->c:Ljava/lang/Object;

    iget-object v2, p0, Lo/J;->b:Ljava/lang/Object;

    iget v3, p0, Lo/J;->a:I

    packed-switch v3, :pswitch_data_0

    check-cast v2, Ly/G0;

    iget-object v0, v2, Ly/G0;->d:LT/t;

    check-cast v1, LD2/c;

    invoke-interface {v0, v1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    return-void

    :pswitch_0
    check-cast v2, LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls/k;

    if-eqz v3, :cond_1

    new-instance v4, Ls/j;

    invoke-direct {v4, v3}, Ls/j;-><init>(Ls/k;)V

    check-cast v1, Ls/i;

    if-eqz v1, :cond_0

    invoke-virtual {v1, v4}, Ls/i;->b(Ls/h;)V

    :cond_0
    invoke-interface {v2, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_1
    return-void

    :pswitch_1
    check-cast v2, Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    check-cast v1, Lv0/N;

    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    return-void

    :pswitch_2
    check-cast v2, Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    check-cast v1, Lv0/M;

    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    return-void

    :pswitch_3
    check-cast v2, Lv/N;

    iget-object v0, v2, Lv/N;->c:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void

    :pswitch_4
    check-cast v2, Lt/m0;

    iget v3, v2, Lt/m0;->s:I

    add-int/lit8 v3, v3, -0x1

    iput v3, v2, Lt/m0;->s:I

    if-nez v3, :cond_2

    sget v3, Ld1/p;->a:I

    check-cast v1, Landroid/view/View;

    invoke-static {v1, v0}, Ld1/k;->b(Landroid/view/View;Ld1/e;)V

    invoke-static {v1, v0}, Ld1/p;->a(Landroid/view/View;Lt/S;)V

    iget-object v0, v2, Lt/m0;->t:Lt/S;

    invoke-virtual {v1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_2
    return-void

    :pswitch_5
    check-cast v2, Lo/h0;

    iget-object v0, v2, Lo/h0;->i:LT/t;

    check-cast v1, Lo/d0;

    invoke-virtual {v0, v1}, LT/t;->remove(Ljava/lang/Object;)Z

    return-void

    :pswitch_6
    check-cast v2, Lo/h0;

    check-cast v1, Lo/b0;

    iget-object v0, v1, Lo/b0;->b:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo/a0;

    if-eqz v0, :cond_3

    iget-object v0, v0, Lo/a0;->d:Lo/d0;

    iget-object v1, v2, Lo/h0;->i:LT/t;

    invoke-virtual {v1, v0}, LT/t;->remove(Ljava/lang/Object;)Z

    :cond_3
    return-void

    :pswitch_7
    check-cast v2, Lo/h0;

    iget-object v0, v2, Lo/h0;->j:LT/t;

    check-cast v1, Lo/h0;

    invoke-virtual {v0, v1}, LT/t;->remove(Ljava/lang/Object;)Z

    return-void

    :pswitch_8
    check-cast v2, Lo/H;

    iget-object v0, v2, Lo/H;->a:LL/d;

    check-cast v1, Lo/E;

    invoke-virtual {v0, v1}, LL/d;->n(Ljava/lang/Object;)Z

    return-void

    :pswitch_data_0
    .packed-switch 0x0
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
