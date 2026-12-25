.class public final LS0/g;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LS0/t;


# direct methods
.method public synthetic constructor <init>(LS0/t;I)V
    .locals 0

    iput p2, p0, LS0/g;->e:I

    iput-object p1, p0, LS0/g;->f:LS0/t;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LS0/g;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LD2/a;

    iget-object v0, p0, LS0/g;->f:LS0/t;

    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v2

    if-ne v1, v2, :cond_1

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, LS0/r;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LS0/r;-><init>(LD2/a;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LP0/j;

    iget-wide v0, p1, LP0/j;->a:J

    new-instance p1, LP0/j;

    invoke-direct {p1, v0, v1}, LP0/j;-><init>(J)V

    iget-object v0, p0, LS0/g;->f:LS0/t;

    invoke-virtual {v0, p1}, LS0/t;->setPopupContentSize-fhxjrPA(LP0/j;)V

    invoke-virtual {v0}, LS0/t;->l()V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Ls0/r;

    invoke-interface {p1}, Ls0/r;->k()Ls0/r;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v0, p0, LS0/g;->f:LS0/t;

    invoke-virtual {v0, p1}, LS0/t;->k(Ls0/r;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
