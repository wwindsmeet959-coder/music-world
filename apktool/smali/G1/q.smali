.class public final LG1/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/f;


# instance fields
.field public final synthetic d:I

.field public final e:LT2/Q;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LG1/q;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, Lh1/c0;->b:Lh1/c0;

    .line 4
    invoke-static {v0}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v0

    iput-object v0, p0, LG1/q;->e:LT2/Q;

    return-void
.end method

.method public synthetic constructor <init>(LT2/Q;I)V
    .locals 0

    .line 1
    iput p2, p0, LG1/q;->d:I

    iput-object p1, p0, LG1/q;->e:LT2/Q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lh1/a0;
    .locals 1

    iget-object v0, p0, LG1/q;->e:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh1/a0;

    return-object v0
.end method

.method public b(Lh1/a0;)V
    .locals 5

    const-string v0, "newState"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p0, LG1/q;->e:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lh1/a0;

    instance-of v3, v2, Lh1/T;

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    goto :goto_0

    :cond_1
    sget-object v3, Lh1/c0;->b:Lh1/c0;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    :goto_0
    if-eqz v3, :cond_2

    goto :goto_1

    :cond_2
    instance-of v3, v2, Lh1/c;

    if-eqz v3, :cond_3

    iget v3, v2, Lh1/a0;->a:I

    iget v4, p1, Lh1/a0;->a:I

    if-le v4, v3, :cond_4

    :goto_1
    move-object v2, p1

    goto :goto_2

    :cond_3
    instance-of v3, v2, Lh1/Q;

    if-eqz v3, :cond_5

    :cond_4
    :goto_2
    invoke-virtual {v0, v1, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_5
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
.end method

.method public collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LG1/q;->d:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LG1/p;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, LG1/p;-><init>(LT2/g;I)V

    iget-object p1, p0, LG1/q;->e:LT2/Q;

    invoke-virtual {p1, v0, p2}, LT2/Q;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1

    :pswitch_0
    new-instance v0, LG1/p;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LG1/p;-><init>(LT2/g;I)V

    iget-object p1, p0, LG1/q;->e:LT2/Q;

    invoke-virtual {p1, v0, p2}, LT2/Q;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
