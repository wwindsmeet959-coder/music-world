.class public final Lq1/b;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lu2/i;

.field public final synthetic f:LT2/A;

.field public final synthetic g:LJ/o0;


# direct methods
.method public constructor <init>(Lu2/i;LT2/A;LJ/o0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lq1/b;->e:Lu2/i;

    iput-object p2, p0, Lq1/b;->f:LT2/A;

    iput-object p3, p0, Lq1/b;->g:LJ/o0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lq1/b;

    iget-object v0, p0, Lq1/b;->g:LJ/o0;

    iget-object v1, p0, Lq1/b;->e:Lu2/i;

    iget-object v2, p0, Lq1/b;->f:LT2/A;

    invoke-direct {p1, v1, v2, v0, p2}, Lq1/b;-><init>(Lu2/i;LT2/A;LJ/o0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lq1/b;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lq1/b;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lq1/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lq1/b;->d:I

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

    sget-object p1, Lu2/j;->d:Lu2/j;

    iget-object v1, p0, Lq1/b;->e:Lu2/i;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    iget-object v4, p0, Lq1/b;->g:LJ/o0;

    iget-object v5, p0, Lq1/b;->f:LT2/A;

    if-eqz p1, :cond_3

    new-instance p1, LJ/R0;

    const/4 v1, 0x2

    invoke-direct {p1, v4, v1}, LJ/R0;-><init>(LJ/o0;I)V

    iput v3, p0, Lq1/b;->d:I

    invoke-virtual {v5, p1, p0}, LT2/A;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    return-object v0

    :cond_3
    new-instance p1, Lq1/a;

    const/4 v3, 0x0

    invoke-direct {p1, v5, v4, v3}, Lq1/a;-><init>(LT2/A;LJ/o0;Lu2/d;)V

    iput v2, p0, Lq1/b;->d:I

    invoke-static {v1, p1, p0}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
