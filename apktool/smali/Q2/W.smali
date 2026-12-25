.class public final LQ2/W;
.super LQ2/b0;
.source "SourceFile"


# instance fields
.field public final synthetic h:I

.field public final i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LQ2/W;->h:I

    invoke-direct {p0}, LV2/j;-><init>()V

    iput-object p2, p0, LQ2/W;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final j()Z
    .locals 1

    iget v0, p0, LQ2/W;->h:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    const/4 v0, 0x0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final k(Ljava/lang/Throwable;)V
    .locals 2

    iget v0, p0, LQ2/W;->h:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LQ2/b0;->i()LQ2/f0;

    move-result-object p1

    sget-object v0, LQ2/f0;->d:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, LQ2/p;

    iget-object v1, p0, LQ2/W;->i:Ljava/lang/Object;

    check-cast v1, LQ2/c0;

    if-eqz v0, :cond_0

    check-cast p1, LQ2/p;

    iget-object p1, p1, LQ2/p;->a:Ljava/lang/Throwable;

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    invoke-virtual {v1, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-static {p1}, LQ2/y;->w(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v1, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, LQ2/W;->i:Ljava/lang/Object;

    check-cast v0, LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
