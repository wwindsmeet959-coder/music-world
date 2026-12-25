.class public final Ls1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;
.implements LQ2/w;


# instance fields
.field public final d:Lu2/i;


# direct methods
.method public constructor <init>(Lu2/i;)V
    .locals 1

    const-string v0, "coroutineContext"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls1/a;->d:Lu2/i;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    sget-object v0, LQ2/t;->e:LQ2/t;

    iget-object v1, p0, Ls1/a;->d:Lu2/i;

    invoke-interface {v1, v0}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v0

    check-cast v0, LQ2/X;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method

.method public final n()Lu2/i;
    .locals 1

    iget-object v0, p0, Ls1/a;->d:Lu2/i;

    return-object v0
.end method
