.class public final LQ2/c0;
.super LQ2/h;
.source "SourceFile"


# instance fields
.field public final l:LQ2/f0;


# direct methods
.method public constructor <init>(Lu2/d;LQ2/f0;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0, p1}, LQ2/h;-><init>(ILu2/d;)V

    iput-object p2, p0, LQ2/c0;->l:LQ2/f0;

    return-void
.end method


# virtual methods
.method public final p(LQ2/f0;)Ljava/lang/Throwable;
    .locals 2

    iget-object v0, p0, LQ2/c0;->l:LQ2/f0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, LQ2/f0;->d:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LQ2/e0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LQ2/e0;

    invoke-virtual {v1}, LQ2/e0;->b()Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    return-object v1

    :cond_0
    instance-of v1, v0, LQ2/p;

    if-eqz v1, :cond_1

    check-cast v0, LQ2/p;

    iget-object p1, v0, LQ2/p;->a:Ljava/lang/Throwable;

    return-object p1

    :cond_1
    invoke-virtual {p1}, LQ2/f0;->C()Ljava/util/concurrent/CancellationException;

    move-result-object p1

    return-object p1
.end method

.method public final y()Ljava/lang/String;
    .locals 1

    const-string v0, "AwaitContinuation"

    return-object v0
.end method
