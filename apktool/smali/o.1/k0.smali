.class public final Lo/k0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lo/h0;


# direct methods
.method public synthetic constructor <init>(Lo/h0;I)V
    .locals 0

    iput p2, p0, Lo/k0;->e:I

    iput-object p1, p0, Lo/k0;->f:Lo/h0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lo/k0;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/J;

    new-instance p1, Lo/j0;

    iget-object v0, p0, Lo/k0;->f:Lo/h0;

    const/4 v1, 0x1

    invoke-direct {p1, v0, v1}, Lo/j0;-><init>(Lo/h0;I)V

    return-object p1

    :pswitch_0
    check-cast p1, LJ/J;

    new-instance p1, Lo/j0;

    iget-object v0, p0, Lo/k0;->f:Lo/h0;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Lo/j0;-><init>(Lo/h0;I)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
