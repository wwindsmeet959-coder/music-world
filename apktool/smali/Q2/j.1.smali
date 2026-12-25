.class public final LQ2/j;
.super LQ2/b0;
.source "SourceFile"


# instance fields
.field public final synthetic h:I

.field public final i:LQ2/h;


# direct methods
.method public synthetic constructor <init>(LQ2/h;I)V
    .locals 0

    iput p2, p0, LQ2/j;->h:I

    invoke-direct {p0}, LV2/j;-><init>()V

    iput-object p1, p0, LQ2/j;->i:LQ2/h;

    return-void
.end method


# virtual methods
.method public final j()Z
    .locals 1

    iget v0, p0, LQ2/j;->h:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    const/4 v0, 0x1

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final k(Ljava/lang/Throwable;)V
    .locals 6

    iget p1, p0, LQ2/j;->h:I

    packed-switch p1, :pswitch_data_0

    sget-object p1, Lq2/y;->a:Lq2/y;

    iget-object v0, p0, LQ2/j;->i:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    return-void

    :pswitch_0
    invoke-virtual {p0}, LQ2/b0;->i()LQ2/f0;

    move-result-object p1

    iget-object v0, p0, LQ2/j;->i:LQ2/h;

    invoke-virtual {v0, p1}, LQ2/h;->p(LQ2/f0;)Ljava/lang/Throwable;

    move-result-object p1

    invoke-virtual {v0}, LQ2/h;->w()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, v0, LQ2/h;->g:Lu2/d;

    check-cast v1, LV2/f;

    :goto_0
    sget-object v2, LV2/f;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LV2/a;->c:LV2/u;

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    :cond_1
    invoke-virtual {v2, v1, v4, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v4, :cond_1

    goto :goto_0

    :cond_3
    instance-of v4, v3, Ljava/lang/Throwable;

    if-eqz v4, :cond_4

    goto :goto_2

    :cond_4
    const/4 v4, 0x0

    invoke-virtual {v2, v1, v3, v4}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_6

    :goto_1
    invoke-virtual {v0, p1}, LQ2/h;->h(Ljava/lang/Throwable;)Z

    invoke-virtual {v0}, LQ2/h;->w()Z

    move-result p1

    if-nez p1, :cond_5

    invoke-virtual {v0}, LQ2/h;->n()V

    :cond_5
    :goto_2
    return-void

    :cond_6
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v3, :cond_4

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
