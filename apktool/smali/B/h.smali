.class public final LB/h;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ls0/Q;


# direct methods
.method public synthetic constructor <init>(Ls0/Q;I)V
    .locals 0

    iput p2, p0, LB/h;->e:I

    iput-object p1, p0, LB/h;->f:Ls0/Q;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LB/h;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Ls0/P;

    invoke-virtual {p1}, Ls0/P;->b()LP0/k;

    move-result-object v0

    sget-object v1, LP0/k;->d:LP0/k;

    iget-object v2, p0, LB/h;->f:Ls0/Q;

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-eq v0, v1, :cond_1

    invoke-virtual {p1}, Ls0/P;->c()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ls0/P;->c()I

    move-result v0

    iget v1, v2, Ls0/Q;->d:I

    sub-int/2addr v0, v1

    long-to-int v1, v3

    sub-int/2addr v0, v1

    invoke-static {v0, v1}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v0

    invoke-static {p1, v2}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v3, v2, Ls0/Q;->h:J

    invoke-static {v0, v1, v3, v4}, LP0/h;->c(JJ)J

    move-result-wide v0

    invoke-virtual {v2, v0, v1, v5, v6}, Ls0/Q;->q0(JFLD2/c;)V

    goto :goto_1

    :cond_1
    :goto_0
    invoke-static {p1, v2}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v0, v2, Ls0/Q;->h:J

    invoke-static {v3, v4, v0, v1}, LP0/h;->c(JJ)J

    move-result-wide v0

    invoke-virtual {v2, v0, v1, v5, v6}, Ls0/Q;->q0(JFLD2/c;)V

    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_4
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_5
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->g(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_6
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_7
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_8
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_9
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_a
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->f(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_b
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_c
    check-cast p1, Ls0/P;

    iget-object v0, p0, LB/h;->f:Ls0/Q;

    const/4 v1, 0x0

    invoke-static {p1, v0, v1, v1}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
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
