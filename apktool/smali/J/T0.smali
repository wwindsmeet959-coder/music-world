.class public final LJ/T0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lu2/i;

.field public final synthetic g:LT2/O;


# direct methods
.method public constructor <init>(Lu2/i;LT2/O;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LJ/T0;->f:Lu2/i;

    iput-object p2, p0, LJ/T0;->g:LT2/O;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, LJ/T0;

    iget-object v1, p0, LJ/T0;->f:Lu2/i;

    iget-object v2, p0, LJ/T0;->g:LT2/O;

    invoke-direct {v0, v1, v2, p2}, LJ/T0;-><init>(Lu2/i;LT2/O;Lu2/d;)V

    iput-object p1, v0, LJ/T0;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LJ/o0;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LJ/T0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LJ/T0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LJ/T0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LJ/T0;->d:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LJ/T0;->e:Ljava/lang/Object;

    check-cast p1, LJ/o0;

    sget-object v1, Lu2/j;->d:Lu2/j;

    iget-object v4, p0, LJ/T0;->f:Lu2/i;

    invoke-static {v4, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object v5, p0, LJ/T0;->g:LT2/O;

    if-eqz v1, :cond_3

    new-instance v1, LJ/R0;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LJ/R0;-><init>(LJ/o0;I)V

    iput v3, p0, LJ/T0;->d:I

    invoke-interface {v5, v1, p0}, LT2/f;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_3
    new-instance v1, LJ/S0;

    const/4 v3, 0x0

    invoke-direct {v1, v5, p1, v3}, LJ/S0;-><init>(LT2/O;LJ/o0;Lu2/d;)V

    iput v2, p0, LJ/T0;->d:I

    invoke-static {v4, v1, p0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
