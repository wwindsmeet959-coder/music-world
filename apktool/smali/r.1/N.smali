.class public final Lr/N;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LE2/w;

.field public e:LE2/w;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lr/n0;


# direct methods
.method public constructor <init>(Lr/n0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/N;->h:Lr/n0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lr/N;

    iget-object v1, p0, Lr/N;->h:Lr/n0;

    invoke-direct {v0, v1, p2}, Lr/N;-><init>(Lr/n0;Lu2/d;)V

    iput-object p1, v0, Lr/N;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/N;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/N;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/N;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/N;->f:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    iget-object v3, p0, Lr/N;->h:Lr/n0;

    const/4 v4, 0x0

    packed-switch v1, :pswitch_data_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_0
    iget-object v1, p0, Lr/N;->g:Ljava/lang/Object;

    check-cast v1, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :pswitch_1
    iget-object v1, p0, Lr/N;->g:Ljava/lang/Object;

    check-cast v1, LQ2/w;

    :goto_0
    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2

    goto :goto_1

    :pswitch_2
    iget-object v1, p0, Lr/N;->g:Ljava/lang/Object;

    check-cast v1, LQ2/w;

    goto :goto_0

    :cond_0
    :goto_1
    move-object v6, v1

    goto :goto_2

    :pswitch_3
    iget-object v1, p0, Lr/N;->d:LE2/w;

    iget-object v5, p0, Lr/N;->g:Ljava/lang/Object;

    check-cast v5, LQ2/w;

    :try_start_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    :cond_1
    move-object v6, v5

    goto/16 :goto_7

    :catch_0
    move-object v1, v5

    goto/16 :goto_8

    :pswitch_4
    iget-object v1, p0, Lr/N;->d:LE2/w;

    iget-object v5, p0, Lr/N;->g:Ljava/lang/Object;

    check-cast v5, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_5

    :pswitch_5
    iget-object v1, p0, Lr/N;->e:LE2/w;

    iget-object v5, p0, Lr/N;->d:LE2/w;

    iget-object v6, p0, Lr/N;->g:Ljava/lang/Object;

    check-cast v6, LQ2/w;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :pswitch_6
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/N;->g:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    move-object v6, p1

    :cond_2
    :goto_2
    invoke-static {v6}, LQ2/y;->n(LQ2/w;)Z

    move-result p1

    if-eqz p1, :cond_8

    new-instance v1, LE2/w;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iget-object p1, v3, Lr/n0;->w:LS2/e;

    if-eqz p1, :cond_4

    iput-object v6, p0, Lr/N;->g:Ljava/lang/Object;

    iput-object v1, p0, Lr/N;->d:LE2/w;

    iput-object v1, p0, Lr/N;->e:LE2/w;

    const/4 v5, 0x1

    iput v5, p0, Lr/N;->f:I

    invoke-virtual {p1, p0}, LS2/e;->a(Lw2/i;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    move-object v5, v1

    :goto_3
    check-cast p1, Lr/v;

    goto :goto_4

    :cond_4
    move-object v5, v1

    move-object p1, v4

    :goto_4
    iput-object p1, v1, LE2/w;->d:Ljava/lang/Object;

    iget-object p1, v5, LE2/w;->d:Ljava/lang/Object;

    instance-of v1, p1, Lr/t;

    if-eqz v1, :cond_2

    check-cast p1, Lr/t;

    iput-object v6, p0, Lr/N;->g:Ljava/lang/Object;

    iput-object v5, p0, Lr/N;->d:LE2/w;

    iput-object v4, p0, Lr/N;->e:LE2/w;

    const/4 v1, 0x2

    iput v1, p0, Lr/N;->f:I

    invoke-static {v3, p1, p0}, Lr/n0;->M0(Lr/n0;Lr/t;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    move-object v1, v5

    move-object v5, v6

    :goto_5
    :try_start_2
    new-instance p1, Lr/M;

    invoke-direct {p1, v1, v3, v4}, Lr/M;-><init>(LE2/w;Lr/n0;Lu2/d;)V

    iput-object v5, p0, Lr/N;->g:Ljava/lang/Object;

    iput-object v1, p0, Lr/N;->d:LE2/w;

    const/4 v6, 0x3

    iput v6, p0, Lr/N;->f:I

    sget-object v6, Lp/j0;->e:Lp/j0;

    new-instance v7, Lr/f0;

    iget-object v8, v3, Lr/n0;->F:Lr/w0;

    invoke-direct {v7, p1, v8, v4}, Lr/f0;-><init>(Lr/M;Lr/w0;Lu2/d;)V

    invoke-virtual {v8, v6, v7, p0}, Lr/w0;->e(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    if-ne p1, v0, :cond_6

    goto :goto_6

    :cond_6
    move-object p1, v2

    :goto_6
    if-ne p1, v0, :cond_1

    return-object v0

    :goto_7
    :try_start_3
    iget-object p1, v1, LE2/w;->d:Ljava/lang/Object;

    instance-of v1, p1, Lr/u;

    if-eqz v1, :cond_7

    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped"

    invoke-static {v1, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Lr/u;

    iput-object v6, p0, Lr/N;->g:Ljava/lang/Object;

    iput-object v4, p0, Lr/N;->d:LE2/w;

    const/4 v1, 0x4

    iput v1, p0, Lr/N;->f:I

    invoke-static {v3, p1, p0}, Lr/n0;->N0(Lr/n0;Lr/u;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :catch_1
    move-object v1, v6

    goto :goto_8

    :cond_7
    instance-of p1, p1, Lr/r;

    if-eqz p1, :cond_2

    iput-object v6, p0, Lr/N;->g:Ljava/lang/Object;

    iput-object v4, p0, Lr/N;->d:LE2/w;

    const/4 p1, 0x5

    iput p1, p0, Lr/N;->f:I

    invoke-static {v3, p0}, Lr/n0;->L0(Lr/n0;Lw2/c;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1

    if-ne p1, v0, :cond_2

    return-object v0

    :catch_2
    :goto_8
    iput-object v1, p0, Lr/N;->g:Ljava/lang/Object;

    iput-object v4, p0, Lr/N;->d:LE2/w;

    const/4 p1, 0x6

    iput p1, p0, Lr/N;->f:I

    invoke-static {v3, p0}, Lr/n0;->L0(Lr/n0;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_0

    return-object v0

    :cond_8
    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
