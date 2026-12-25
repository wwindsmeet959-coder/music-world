.class public final LT2/v;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LT2/f;

.field public final synthetic g:LU2/b;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LT2/f;LT2/x;Ljava/lang/Object;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LT2/v;->f:LT2/f;

    check-cast p2, LU2/b;

    iput-object p2, p0, LT2/v;->g:LU2/b;

    iput-object p3, p0, LT2/v;->h:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, LT2/v;

    iget-object v1, p0, LT2/v;->g:LU2/b;

    iget-object v2, p0, LT2/v;->h:Ljava/lang/Object;

    iget-object v3, p0, LT2/v;->f:LT2/f;

    invoke-direct {v0, v3, v1, v2, p2}, LT2/v;-><init>(LT2/f;LT2/x;Ljava/lang/Object;Lu2/d;)V

    iput-object p1, v0, LT2/v;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LT2/H;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LT2/v;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LT2/v;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LT2/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LT2/v;->d:I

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

    iget-object p1, p0, LT2/v;->e:Ljava/lang/Object;

    check-cast p1, LT2/H;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    iget-object v1, p0, LT2/v;->g:LU2/b;

    if-eqz p1, :cond_4

    if-eq p1, v2, :cond_5

    const/4 v0, 0x2

    if-ne p1, v0, :cond_3

    sget-object p1, LT2/F;->a:LV2/u;

    iget-object v0, p0, LT2/v;->h:Ljava/lang/Object;

    if-ne v0, p1, :cond_2

    invoke-interface {v1}, LT2/x;->g()V

    goto :goto_0

    :cond_2
    invoke-interface {v1, v0}, LT2/x;->j(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_4
    iput v2, p0, LT2/v;->d:I

    iget-object p1, p0, LT2/v;->f:LT2/f;

    invoke-interface {p1, v1, p0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
