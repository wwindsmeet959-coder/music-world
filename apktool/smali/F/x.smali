.class public final LF/x;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LF/y;


# direct methods
.method public constructor <init>(LF/y;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LF/x;->f:LF/y;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, LF/x;

    iget-object v1, p0, LF/x;->f:LF/y;

    invoke-direct {v0, v1, p2}, LF/x;-><init>(LF/y;Lu2/d;)V

    iput-object p1, v0, LF/x;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LF/x;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LF/x;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LF/x;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LF/x;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LF/x;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    iget-object v1, p0, LF/x;->f:LF/y;

    iget-object v3, v1, LF/y;->q:Ls/i;

    iget-object v3, v3, Ls/i;->a:LT2/E;

    new-instance v4, LC/J;

    const/4 v5, 0x2

    invoke-direct {v4, v1, p1, v5}, LC/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v2, p0, LF/x;->d:I

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3, v4, p0}, LT2/E;->k(LT2/E;LT2/g;Lu2/d;)V

    return-object v0
.end method
