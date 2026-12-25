.class public final LC/A;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ly/m0;


# direct methods
.method public synthetic constructor <init>(Ly/m0;I)V
    .locals 0

    iput p2, p0, LC/A;->e:I

    iput-object p1, p0, LC/A;->f:Ly/m0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LC/A;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    iget-object p1, p0, LC/A;->f:Ly/m0;

    invoke-interface {p1, v0, v1}, Ly/m0;->c(J)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Lo0/s;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lo0/q;->i(Lo0/s;Z)J

    move-result-wide v0

    iget-object v2, p0, LC/A;->f:Ly/m0;

    invoke-interface {v2, v0, v1}, Ly/m0;->e(J)V

    invoke-virtual {p1}, Lo0/s;->a()V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
