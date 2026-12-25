.class public final LC/W;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LC/X;


# direct methods
.method public synthetic constructor <init>(LC/X;I)V
    .locals 0

    iput p2, p0, LC/W;->e:I

    iput-object p1, p0, LC/W;->f:LC/X;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LC/W;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC/W;->f:LC/X;

    invoke-virtual {v0}, LC/X;->d()V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LC/W;->f:LC/X;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LC/X;->b(Z)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LC/W;->f:LC/X;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LC/X;->f(Z)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_2
    iget-object v0, p0, LC/W;->f:LC/X;

    invoke-virtual {v0}, LC/X;->l()V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_3
    iget-object v0, p0, LC/W;->f:LC/X;

    invoke-virtual {v0}, LC/X;->m()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    iget-object v0, p0, LC/W;->f:LC/X;

    invoke-virtual {v0}, LC/X;->l()V

    invoke-virtual {v0}, LC/X;->k()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    iget-object v0, p0, LC/W;->f:LC/X;

    invoke-virtual {v0}, LC/X;->d()V

    invoke-virtual {v0}, LC/X;->k()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    const/4 v0, 0x1

    iget-object v1, p0, LC/W;->f:LC/X;

    invoke-virtual {v1, v0}, LC/X;->b(Z)V

    invoke-virtual {v1}, LC/X;->k()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
