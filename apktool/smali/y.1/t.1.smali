.class public final Ly/t;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LC/X;


# direct methods
.method public synthetic constructor <init>(LC/X;I)V
    .locals 0

    iput p2, p0, Ly/t;->e:I

    iput-object p1, p0, Ly/t;->f:LC/X;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Ly/t;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    iget-object p1, p0, Ly/t;->f:LC/X;

    invoke-virtual {p1}, LC/X;->o()V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LJ/J;

    new-instance p1, LS0/b;

    iget-object v0, p0, Ly/t;->f:LC/X;

    const/16 v1, 0x8

    invoke-direct {p1, v1, v0}, LS0/b;-><init>(ILjava/lang/Object;)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
