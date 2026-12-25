.class public abstract Lw2/c;
.super Lw2/a;
.source "SourceFile"


# instance fields
.field private final _context:Lu2/i;

.field private transient intercepted:Lu2/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu2/d;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lu2/d;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Lu2/d;->getContext()Lu2/i;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, p1, v0}, Lw2/c;-><init>(Lu2/d;Lu2/i;)V

    return-void
.end method

.method public constructor <init>(Lu2/d;Lu2/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lw2/a;-><init>(Lu2/d;)V

    .line 2
    iput-object p2, p0, Lw2/c;->_context:Lu2/i;

    return-void
.end method


# virtual methods
.method public getContext()Lu2/i;
    .locals 1

    iget-object v0, p0, Lw2/c;->_context:Lu2/i;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    return-object v0
.end method

.method public final intercepted()Lu2/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lu2/d;"
        }
    .end annotation

    iget-object v0, p0, Lw2/c;->intercepted:Lu2/d;

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lw2/c;->getContext()Lu2/i;

    move-result-object v0

    sget-object v1, Lu2/e;->d:Lu2/e;

    invoke-interface {v0, v1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    check-cast v0, Lu2/f;

    if-eqz v0, :cond_0

    check-cast v0, LQ2/s;

    new-instance v1, LV2/f;

    invoke-direct {v1, v0, p0}, LV2/f;-><init>(LQ2/s;Lw2/c;)V

    move-object v0, v1

    goto :goto_0

    :cond_0
    move-object v0, p0

    :goto_0
    iput-object v0, p0, Lw2/c;->intercepted:Lu2/d;

    :cond_1
    return-object v0
.end method

.method public releaseIntercepted()V
    .locals 4

    iget-object v0, p0, Lw2/c;->intercepted:Lu2/d;

    if-eqz v0, :cond_2

    if-eq v0, p0, :cond_2

    invoke-virtual {p0}, Lw2/c;->getContext()Lu2/i;

    move-result-object v1

    sget-object v2, Lu2/e;->d:Lu2/e;

    invoke-interface {v1, v2}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v1, Lu2/f;

    check-cast v0, LV2/f;

    :cond_0
    sget-object v1, LV2/f;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LV2/a;->c:LV2/u;

    if-eq v2, v3, :cond_0

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LQ2/h;

    if-eqz v1, :cond_1

    check-cast v0, LQ2/h;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, LQ2/h;->n()V

    :cond_2
    sget-object v0, Lw2/b;->d:Lw2/b;

    iput-object v0, p0, Lw2/c;->intercepted:Lu2/d;

    return-void
.end method
