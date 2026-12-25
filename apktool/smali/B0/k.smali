.class public final LB0/k;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    iput p2, p0, LB0/k;->e:I

    iput-object p1, p0, LB0/k;->f:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LB0/k;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LB0/i;

    iget-object v0, p0, LB0/k;->f:Ljava/lang/String;

    invoke-static {p1, v0}, LB0/s;->d(LB0/i;Ljava/lang/String;)V

    const/4 v0, 0x5

    invoke-static {p1, v0}, LB0/s;->e(LB0/i;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LK2/d;

    const-string v0, "it"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LB0/k;->f:Ljava/lang/String;

    invoke-static {v0, p1}, LN2/o;->U0(Ljava/lang/CharSequence;LK2/d;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, LB0/i;

    iget-object v0, p0, LB0/k;->f:Ljava/lang/String;

    invoke-static {p1, v0}, LB0/s;->d(LB0/i;Ljava/lang/String;)V

    const/4 v0, 0x5

    invoke-static {p1, v0}, LB0/s;->e(LB0/i;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, LB0/i;

    iget-object v0, p0, LB0/k;->f:Ljava/lang/String;

    invoke-static {p1, v0}, LB0/s;->d(LB0/i;Ljava/lang/String;)V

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
