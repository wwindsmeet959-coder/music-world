.class public final Lv0/P;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lv0/Q;


# direct methods
.method public constructor <init>(Lv0/Q;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lv0/P;->f:Lv0/Q;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lv0/P;

    iget-object v1, p0, Lv0/P;->f:Lv0/Q;

    invoke-direct {v0, v1, p2}, Lv0/P;-><init>(Lv0/Q;Lu2/d;)V

    iput-object p1, v0, Lv0/P;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lv0/q0;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lv0/P;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lv0/P;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lv0/P;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lv0/P;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    iget-object v0, p0, Lv0/P;->e:Ljava/lang/Object;

    check-cast v0, Lv0/q0;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lv0/P;->e:Ljava/lang/Object;

    check-cast p1, Lv0/q0;

    iput-object p1, p0, Lv0/P;->e:Ljava/lang/Object;

    iget-object v1, p0, Lv0/P;->f:Lv0/Q;

    iput v2, p0, Lv0/P;->d:I

    new-instance v3, LQ2/h;

    invoke-static {p0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v4

    invoke-direct {v3, v2, v4}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v3}, LQ2/h;->r()V

    iget-object v2, v1, Lv0/Q;->e:LJ0/x;

    iget-object v4, v2, LJ0/x;->a:LJ0/r;

    invoke-interface {v4}, LJ0/r;->a()V

    new-instance v5, LJ0/C;

    invoke-direct {v5, v2, v4}, LJ0/C;-><init>(LJ0/x;LJ0/r;)V

    iget-object v2, v2, LJ0/x;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2, v5}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance v2, Lv/M;

    const/4 v4, 0x4

    invoke-direct {v2, p1, v1, v4}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v3, v2}, LQ2/h;->t(LD2/c;)V

    invoke-virtual {v3}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
.end method
