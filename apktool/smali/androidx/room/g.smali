.class public final Landroidx/room/g;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Ljava/util/concurrent/Callable;

.field public final synthetic e:LQ2/h;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Callable;LQ2/h;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/room/g;->d:Ljava/util/concurrent/Callable;

    iput-object p2, p0, Landroidx/room/g;->e:LQ2/h;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, Landroidx/room/g;

    iget-object v0, p0, Landroidx/room/g;->d:Ljava/util/concurrent/Callable;

    iget-object v1, p0, Landroidx/room/g;->e:LQ2/h;

    invoke-direct {p1, v0, v1, p2}, Landroidx/room/g;-><init>(Ljava/util/concurrent/Callable;LQ2/h;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/room/g;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Landroidx/room/g;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Landroidx/room/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/room/g;->e:LQ2/h;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_0
    iget-object p1, p0, Landroidx/room/g;->d:Ljava/util/concurrent/Callable;

    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    invoke-virtual {v0, p1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
