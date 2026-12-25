.class public final LJ/R0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LJ/o0;


# direct methods
.method public synthetic constructor <init>(LJ/o0;I)V
    .locals 0

    iput p2, p0, LJ/R0;->d:I

    iput-object p1, p0, LJ/R0;->e:LJ/o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 0

    iget p2, p0, LJ/R0;->d:I

    packed-switch p2, :pswitch_data_0

    iget-object p2, p0, LJ/R0;->e:LJ/o0;

    invoke-virtual {p2, p1}, LJ/o0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget-object p2, p0, LJ/R0;->e:LJ/o0;

    invoke-virtual {p2, p1}, LJ/o0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    iget-object p2, p0, LJ/R0;->e:LJ/o0;

    invoke-virtual {p2, p1}, LJ/o0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    iget-object p2, p0, LJ/R0;->e:LJ/o0;

    invoke-virtual {p2, p1}, LJ/o0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
