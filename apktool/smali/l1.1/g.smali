.class public final Ll1/g;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lw2/i;


# direct methods
.method public constructor <init>(LD2/e;Lu2/d;)V
    .locals 0

    check-cast p1, Lw2/i;

    iput-object p1, p0, Ll1/g;->f:Lw2/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Ll1/g;

    iget-object v1, p0, Ll1/g;->f:Lw2/i;

    invoke-direct {v0, v1, p2}, Ll1/g;-><init>(LD2/e;Lu2/d;)V

    iput-object p1, v0, Ll1/g;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ll1/b;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ll1/g;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ll1/g;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ll1/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ll1/g;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Ll1/g;->e:Ljava/lang/Object;

    check-cast v0, Ll1/b;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Ll1/g;->e:Ljava/lang/Object;

    check-cast p1, Ll1/b;

    new-instance v1, Ll1/b;

    invoke-virtual {p1}, Ll1/b;->a()Ljava/util/Map;

    move-result-object p1

    invoke-static {p1}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object p1

    const/4 v3, 0x0

    invoke-direct {v1, p1, v3}, Ll1/b;-><init>(Ljava/util/Map;Z)V

    iput-object v1, p0, Ll1/g;->e:Ljava/lang/Object;

    iput v2, p0, Ll1/g;->d:I

    iget-object p1, p0, Ll1/g;->f:Lw2/i;

    invoke-interface {p1, v1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, v1

    :goto_0
    return-object v0
.end method
