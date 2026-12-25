.class public final synthetic LV1/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LJ/c0;I)V
    .locals 0

    iput p2, p0, LV1/l;->d:I

    iput-object p1, p0, LV1/l;->e:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    const/16 v0, 0x28

    const-string v1, "it"

    sget-object v2, Lq2/y;->a:Lq2/y;

    iget-object v3, p0, LV1/l;->e:LJ/c0;

    iget v4, p0, LV1/l;->d:I

    packed-switch v4, :pswitch_data_0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_3
    check-cast p1, Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0x1e

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_4
    check-cast p1, Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_5
    check-cast p1, Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0xa0

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_6
    check-cast p1, Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0x18

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_7
    check-cast p1, Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_8
    check-cast p1, Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0x2a

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_9
    check-cast p1, Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0x32

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_a
    check-cast p1, LP0/j;

    iget-wide v0, p1, LP0/j;->a:J

    const/16 p1, 0x20

    shr-long/2addr v0, p1

    long-to-int p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    :pswitch_b
    check-cast p1, Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v0, 0x3c

    invoke-static {v0, p1}, LN2/o;->a1(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget-object v0, LV1/q;->a:Ljava/util/List;

    invoke-interface {v3, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
