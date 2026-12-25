.class public final LC/G;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lo/m;


# direct methods
.method public synthetic constructor <init>(ILo/m;)V
    .locals 0

    iput p1, p0, LC/G;->e:I

    iput-object p2, p0, LC/G;->f:Lo/m;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LC/G;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LC/G;->f:Lo/m;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lo/m;->i:Z

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LC/G;->f:Lo/m;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lo/m;->i:Z

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LC/G;->f:Lo/m;

    iget-object v0, v0, Lo/m;->e:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb0/c;

    iget-wide v0, v0, Lb0/c;->a:J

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
