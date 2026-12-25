.class public final LC/d0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LD2/a;


# direct methods
.method public synthetic constructor <init>(LD2/a;I)V
    .locals 0

    iput p2, p0, LC/d0;->e:I

    iput-object p1, p0, LC/d0;->f:LD2/a;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LC/d0;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lo0/s;

    iget-object p1, p0, LC/d0;->f:LD2/a;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LP0/b;

    iget-object p1, p0, LC/d0;->f:LD2/a;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    new-instance p1, Lb0/c;

    invoke-direct {p1, v0, v1}, Lb0/c;-><init>(J)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
