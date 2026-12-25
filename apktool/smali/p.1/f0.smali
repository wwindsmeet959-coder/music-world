.class public final Lp/f0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lp/h0;


# direct methods
.method public synthetic constructor <init>(Lp/h0;I)V
    .locals 0

    iput p2, p0, Lp/f0;->e:I

    iput-object p1, p0, Lp/f0;->f:Lp/h0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lp/f0;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lp/f0;->f:Lp/h0;

    invoke-virtual {v0}, Lp/h0;->K0()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lp/f0;->f:Lp/h0;

    iget-wide v0, v0, Lp/h0;->F:J

    new-instance v2, Lb0/c;

    invoke-direct {v2, v0, v1}, Lb0/c;-><init>(J)V

    return-object v2

    :pswitch_1
    iget-object v0, p0, Lp/f0;->f:Lp/h0;

    iget-object v0, v0, Lp/h0;->D:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls0/r;

    if-eqz v0, :cond_0

    const-wide/16 v1, 0x0

    invoke-interface {v0, v1, v2}, Ls0/r;->a0(J)J

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    :goto_0
    new-instance v2, Lb0/c;

    invoke-direct {v2, v0, v1}, Lb0/c;-><init>(J)V

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
