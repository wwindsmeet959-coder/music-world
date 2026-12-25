.class public final synthetic LQ2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LQ2/g;->d:I

    iput-object p2, p0, LQ2/g;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LQ2/g;->d:I

    check-cast p1, Ljava/lang/Throwable;

    packed-switch v0, :pswitch_data_0

    check-cast p2, Lq2/y;

    check-cast p3, Lu2/i;

    iget-object p1, p0, LQ2/g;->e:Ljava/lang/Object;

    check-cast p1, LY2/h;

    invoke-virtual {p1}, LY2/h;->b()V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p3, Lu2/i;

    iget-object p2, p0, LQ2/g;->e:Ljava/lang/Object;

    check-cast p2, LR2/c;

    invoke-virtual {p2, p1}, LR2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
