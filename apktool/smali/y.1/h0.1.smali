.class public final Ly/h0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ly/m0;


# direct methods
.method public synthetic constructor <init>(Ly/m0;I)V
    .locals 0

    iput p2, p0, Ly/h0;->e:I

    iput-object p1, p0, Ly/h0;->f:Ly/m0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Ly/h0;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ly/h0;->f:Ly/m0;

    invoke-interface {v0}, Ly/m0;->onCancel()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Ly/h0;->f:Ly/m0;

    invoke-interface {v0}, Ly/m0;->a()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
