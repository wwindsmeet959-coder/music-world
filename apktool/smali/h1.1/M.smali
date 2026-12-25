.class public final Lh1/M;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lh1/P;


# direct methods
.method public constructor <init>(Lh1/P;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/M;->f:Lh1/P;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lh1/M;

    iget-object v1, p0, Lh1/M;->f:Lh1/P;

    invoke-direct {v0, v1, p2}, Lh1/M;-><init>(Lh1/P;Lu2/d;)V

    iput-object p1, v0, Lh1/M;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lh1/S;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lh1/M;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/M;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lh1/M;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/M;->d:I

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

    iget-object p1, p0, Lh1/M;->e:Ljava/lang/Object;

    check-cast p1, Lh1/S;

    iput v2, p0, Lh1/M;->d:I

    iget-object v1, p0, Lh1/M;->f:Lh1/P;

    invoke-static {v1, p1, p0}, Lh1/P;->c(Lh1/P;Lh1/S;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
