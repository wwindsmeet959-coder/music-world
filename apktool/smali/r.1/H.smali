.class public final Lr/H;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lr/n0;


# direct methods
.method public synthetic constructor <init>(Lr/n0;I)V
    .locals 0

    iput p2, p0, Lr/H;->e:I

    iput-object p1, p0, Lr/H;->f:Lr/n0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lr/H;->e:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lv0/f0;->f:LJ/Y0;

    iget-object v1, p0, Lr/H;->f:Lr/n0;

    invoke-static {v1, v0}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP0/b;

    new-instance v2, Lk3/d;

    invoke-direct {v2, v0}, Lk3/d;-><init>(LP0/b;)V

    new-instance v0, Lo/w;

    invoke-direct {v0, v2}, Lo/w;-><init>(Lk3/d;)V

    iget-object v1, v1, Lr/n0;->E:Lr/m;

    iput-object v0, v1, Lr/m;->a:Lo/w;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lr/H;->f:Lr/n0;

    iget-object v0, v0, Lr/n0;->F:Lr/w0;

    iget-object v1, v0, Lr/w0;->a:Lr/o0;

    invoke-interface {v1}, Lr/o0;->c()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_1

    iget-object v0, v0, Lr/w0;->b:Lp/q0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lp/q0;->a()Z

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-eqz v0, :cond_2

    :cond_1
    move v1, v2

    :cond_2
    xor-int/lit8 v0, v1, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lr/H;->f:Lr/n0;

    iget-object v0, v0, Lr/n0;->w:LS2/e;

    if-eqz v0, :cond_3

    sget-object v1, Lr/r;->a:Lr/r;

    invoke-interface {v0, v1}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
