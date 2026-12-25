.class public final LF1/g;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LF1/l;

.field public final synthetic f:LP1/i;


# direct methods
.method public constructor <init>(LF1/l;LP1/i;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LF1/g;->e:LF1/l;

    iput-object p2, p0, LF1/g;->f:LP1/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, LF1/g;

    iget-object v0, p0, LF1/g;->e:LF1/l;

    iget-object v1, p0, LF1/g;->f:LP1/i;

    invoke-direct {p1, v0, v1, p2}, LF1/g;-><init>(LF1/l;LP1/i;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LF1/g;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LF1/g;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LF1/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LF1/g;->d:I

    iget-object v2, p0, LF1/g;->e:LF1/l;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iput v3, p0, LF1/g;->d:I

    iget-object p1, p0, LF1/g;->f:LP1/i;

    const/4 v1, 0x0

    invoke-static {v2, p1, v1, p0}, LF1/l;->a(LF1/l;LP1/i;ILw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    move-object v0, p1

    check-cast v0, LP1/j;

    instance-of v0, v0, LP1/e;

    if-eqz v0, :cond_3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_3
    return-object p1
.end method
