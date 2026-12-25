.class public final LG1/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LT2/g;


# direct methods
.method public synthetic constructor <init>(LT2/g;I)V
    .locals 0

    iput p2, p0, LG1/p;->d:I

    iput-object p1, p0, LG1/p;->e:LT2/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 13

    sget-object v0, LQ1/b;->i:LQ1/b;

    const/4 v1, 0x0

    sget-object v2, Lq2/y;->a:Lq2/y;

    iget-object v3, p0, LG1/p;->e:LT2/g;

    const-string v4, "call to \'resume\' before \'invoke\' with coroutine"

    const/4 v5, 0x1

    sget-object v6, Lv2/a;->d:Lv2/a;

    const/high16 v7, -0x80000000

    iget v8, p0, LG1/p;->d:I

    packed-switch v8, :pswitch_data_0

    instance-of v0, p2, Lh1/x;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lh1/x;

    iget v1, v0, Lh1/x;->e:I

    and-int v8, v1, v7

    if-eqz v8, :cond_0

    sub-int/2addr v1, v7

    iput v1, v0, Lh1/x;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Lh1/x;

    invoke-direct {v0, p0, p2}, Lh1/x;-><init>(LG1/p;Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lh1/x;->d:Ljava/lang/Object;

    iget v1, v0, Lh1/x;->e:I

    if-eqz v1, :cond_2

    if-ne v1, v5, :cond_1

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    check-cast p1, Lh1/a0;

    instance-of p2, p1, Lh1/T;

    if-nez p2, :cond_7

    instance-of p2, p1, Lh1/c;

    if-eqz p2, :cond_4

    check-cast p1, Lh1/c;

    iget-object p1, p1, Lh1/c;->b:Ljava/lang/Object;

    iput v5, v0, Lh1/x;->e:I

    invoke-interface {v3, p1, v0}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v6, :cond_3

    move-object v2, v6

    :cond_3
    :goto_1
    return-object v2

    :cond_4
    instance-of p2, p1, Lh1/Q;

    if-eqz p2, :cond_5

    goto :goto_2

    :cond_5
    instance-of v5, p1, Lh1/c0;

    :goto_2
    if-eqz v5, :cond_6

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_7
    check-cast p1, Lh1/T;

    iget-object p1, p1, Lh1/T;->b:Ljava/lang/Throwable;

    throw p1

    :pswitch_0
    instance-of v8, p2, LG1/w;

    if-eqz v8, :cond_8

    move-object v8, p2

    check-cast v8, LG1/w;

    iget v9, v8, LG1/w;->e:I

    and-int v10, v9, v7

    if-eqz v10, :cond_8

    sub-int/2addr v9, v7

    iput v9, v8, LG1/w;->e:I

    goto :goto_3

    :cond_8
    new-instance v8, LG1/w;

    invoke-direct {v8, p0, p2}, LG1/w;-><init>(LG1/p;Lu2/d;)V

    :goto_3
    iget-object p2, v8, LG1/w;->d:Ljava/lang/Object;

    iget v7, v8, LG1/w;->e:I

    if-eqz v7, :cond_a

    if-ne v7, v5, :cond_9

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_6

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    check-cast p1, LP0/a;

    iget-wide p1, p1, LP0/a;->a:J

    sget-object v4, LG1/D;->b:LQ1/e;

    invoke-static {p1, p2}, LP0/a;->k(J)Z

    move-result v4

    if-eqz v4, :cond_b

    goto :goto_5

    :cond_b
    invoke-static {p1, p2}, LP0/a;->d(J)Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result v1

    new-instance v4, LQ1/a;

    invoke-direct {v4, v1}, LQ1/a;-><init>(I)V

    goto :goto_4

    :cond_c
    move-object v4, v0

    :goto_4
    invoke-static {p1, p2}, LP0/a;->c(J)Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result p1

    new-instance v0, LQ1/a;

    invoke-direct {v0, p1}, LQ1/a;-><init>(I)V

    :cond_d
    new-instance v1, LQ1/g;

    invoke-direct {v1, v4, v0}, LQ1/g;-><init>(Landroid/support/v4/media/session/b;Landroid/support/v4/media/session/b;)V

    :goto_5
    if-eqz v1, :cond_e

    iput v5, v8, LG1/w;->e:I

    invoke-interface {v3, v1, v8}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v6, :cond_e

    move-object v2, v6

    :cond_e
    :goto_6
    return-object v2

    :pswitch_1
    instance-of v8, p2, LG1/o;

    if-eqz v8, :cond_f

    move-object v8, p2

    check-cast v8, LG1/o;

    iget v9, v8, LG1/o;->e:I

    and-int v10, v9, v7

    if-eqz v10, :cond_f

    sub-int/2addr v9, v7

    iput v9, v8, LG1/o;->e:I

    goto :goto_7

    :cond_f
    new-instance v8, LG1/o;

    invoke-direct {v8, p0, p2}, LG1/o;-><init>(LG1/p;Lu2/d;)V

    :goto_7
    iget-object p2, v8, LG1/o;->d:Ljava/lang/Object;

    iget v7, v8, LG1/o;->e:I

    if-eqz v7, :cond_11

    if-ne v7, v5, :cond_10

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_a

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_11
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    check-cast p1, Lb0/f;

    iget-wide p1, p1, Lb0/f;->a:J

    const-wide v9, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v4, p1, v9

    if-nez v4, :cond_12

    sget-object v1, LQ1/g;->c:LQ1/g;

    goto :goto_9

    :cond_12
    sget-object v4, LG1/D;->b:LQ1/e;

    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v4

    float-to-double v9, v4

    const-wide/high16 v11, 0x3fe0000000000000L    # 0.5

    cmpl-double v4, v9, v11

    if-ltz v4, :cond_15

    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result v4

    float-to-double v9, v4

    cmpl-double v4, v9, v11

    if-ltz v4, :cond_15

    new-instance v1, LQ1/g;

    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v7

    if-nez v7, :cond_13

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_13

    invoke-static {p1, p2}, Lb0/f;->e(J)F

    move-result v4

    invoke-static {v4}, LG2/a;->H(F)I

    move-result v4

    new-instance v7, LQ1/a;

    invoke-direct {v7, v4}, LQ1/a;-><init>(I)V

    goto :goto_8

    :cond_13
    move-object v7, v0

    :goto_8
    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v9

    if-nez v9, :cond_14

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_14

    invoke-static {p1, p2}, Lb0/f;->b(J)F

    move-result p1

    invoke-static {p1}, LG2/a;->H(F)I

    move-result p1

    new-instance v0, LQ1/a;

    invoke-direct {v0, p1}, LQ1/a;-><init>(I)V

    :cond_14
    invoke-direct {v1, v7, v0}, LQ1/g;-><init>(Landroid/support/v4/media/session/b;Landroid/support/v4/media/session/b;)V

    :cond_15
    :goto_9
    if-eqz v1, :cond_16

    iput v5, v8, LG1/o;->e:I

    invoke-interface {v3, v1, v8}, LT2/g;->emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v6, :cond_16

    move-object v2, v6

    :cond_16
    :goto_a
    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
