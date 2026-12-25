.class public final Lv0/a1;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LT2/O;

.field public final synthetic f:Lv0/t0;


# direct methods
.method public constructor <init>(LT2/O;Lv0/t0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lv0/a1;->e:LT2/O;

    iput-object p2, p0, Lv0/a1;->f:Lv0/t0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, Lv0/a1;

    iget-object v0, p0, Lv0/a1;->e:LT2/O;

    iget-object v1, p0, Lv0/a1;->f:Lv0/t0;

    invoke-direct {p1, v0, v1, p2}, Lv0/a1;-><init>(LT2/O;Lv0/t0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lv0/a1;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lv0/a1;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lv0/a1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lv0/a1;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p1, LA/c;

    iget-object v1, p0, Lv0/a1;->f:Lv0/t0;

    const/4 v3, 0x4

    invoke-direct {p1, v3, v1}, LA/c;-><init>(ILjava/lang/Object;)V

    iput v2, p0, Lv0/a1;->d:I

    iget-object v1, p0, Lv0/a1;->e:LT2/O;

    invoke-interface {v1, p1, p0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
.end method
