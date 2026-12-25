.class public final Lr/O;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(ILu2/d;I)V
    .locals 0

    iput p3, p0, Lr/O;->d:I

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lr/O;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lr/W;

    check-cast p2, Lb0/c;

    iget-wide p1, p2, Lb0/c;->a:J

    check-cast p3, Lu2/d;

    new-instance p1, Lr/O;

    const/4 p2, 0x3

    const/4 v0, 0x2

    invoke-direct {p1, p2, p3, v0}, Lr/O;-><init>(ILu2/d;I)V

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2

    :pswitch_0
    check-cast p1, LQ2/w;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    check-cast p3, Lu2/d;

    new-instance p1, Lr/O;

    const/4 p2, 0x3

    const/4 v0, 0x1

    invoke-direct {p1, p2, p3, v0}, Lr/O;-><init>(ILu2/d;I)V

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2

    :pswitch_1
    check-cast p1, LQ2/w;

    check-cast p2, Lb0/c;

    iget-wide p1, p2, Lb0/c;->a:J

    check-cast p3, Lu2/d;

    new-instance p1, Lr/O;

    const/4 p2, 0x3

    const/4 v0, 0x0

    invoke-direct {p1, p2, p3, v0}, Lr/O;-><init>(ILu2/d;I)V

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/O;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget v1, p0, Lr/O;->d:I

    packed-switch v1, :pswitch_data_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    return-object v0

    :pswitch_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    return-object v0

    :pswitch_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
