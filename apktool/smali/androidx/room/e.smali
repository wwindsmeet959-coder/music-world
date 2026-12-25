.class public final Landroidx/room/e;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Landroidx/room/v;

.field public final synthetic g:[Ljava/lang/String;

.field public final synthetic h:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Landroidx/room/v;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Landroidx/room/e;->f:Landroidx/room/v;

    iput-object p2, p0, Landroidx/room/e;->g:[Ljava/lang/String;

    iput-object p3, p0, Landroidx/room/e;->h:Ljava/util/concurrent/Callable;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, Landroidx/room/e;

    iget-object v1, p0, Landroidx/room/e;->g:[Ljava/lang/String;

    iget-object v2, p0, Landroidx/room/e;->h:Ljava/util/concurrent/Callable;

    iget-object v3, p0, Landroidx/room/e;->f:Landroidx/room/v;

    invoke-direct {v0, v3, v1, v2, p2}, Landroidx/room/e;-><init>(Landroidx/room/v;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lu2/d;)V

    iput-object p1, v0, Landroidx/room/e;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/g;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Landroidx/room/e;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Landroidx/room/e;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Landroidx/room/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Landroidx/room/e;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Landroidx/room/e;->e:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, LT2/g;

    new-instance p1, Landroidx/room/d;

    iget-object v7, p0, Landroidx/room/e;->h:Ljava/util/concurrent/Callable;

    iget-object v6, p0, Landroidx/room/e;->g:[Ljava/lang/String;

    iget-object v4, p0, Landroidx/room/e;->f:Landroidx/room/v;

    const/4 v8, 0x0

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, Landroidx/room/d;-><init>(Landroidx/room/v;LT2/g;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lu2/d;)V

    iput v2, p0, Landroidx/room/e;->d:I

    invoke-static {p1, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
