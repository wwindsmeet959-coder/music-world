.class public final Lh1/t;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public d:I

.field public final synthetic e:Lh1/F;


# direct methods
.method public constructor <init>(Lh1/F;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/t;->e:Lh1/F;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lh1/t;

    iget-object v1, p0, Lh1/t;->e:Lh1/F;

    invoke-direct {v0, v1, p1}, Lh1/t;-><init>(Lh1/F;Lu2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lu2/d;

    invoke-virtual {p0, p1}, Lh1/t;->create(Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/t;

    sget-object v0, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, v0}, Lh1/t;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/t;->d:I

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

    iput v2, p0, Lh1/t;->d:I

    iget-object p1, p0, Lh1/t;->e:Lh1/F;

    invoke-virtual {p1, p0}, Lh1/F;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    return-object p1
.end method
