.class public final Lq/e;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LA/J;


# direct methods
.method public constructor <init>(LA/J;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lq/e;->g:LA/J;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lq/e;

    iget-object v1, p0, Lq/e;->g:LA/J;

    invoke-direct {v0, v1, p2}, Lq/e;-><init>(LA/J;Lu2/d;)V

    iput-object p1, v0, Lq/e;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lq/e;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lq/e;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lq/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lq/e;->e:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lq/e;->f:Ljava/lang/Object;

    check-cast v1, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lq/e;->f:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lo0/A;

    iput-object v1, p0, Lq/e;->f:Ljava/lang/Object;

    iput v3, p0, Lq/e;->e:I

    invoke-static {v1, p0}, Le1/f;->d(Lo0/A;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Lo0/s;

    invoke-virtual {p1}, Lo0/s;->a()V

    iget-object v3, p0, Lq/e;->g:LA/J;

    new-instance v4, Lq/l;

    iget-wide v5, p1, Lo0/s;->c:J

    invoke-direct {v4, v5, v6}, Lq/l;-><init>(J)V

    iget-object p1, v3, LA/J;->f:Ljava/lang/Object;

    check-cast p1, Lq/n;

    iget-object p1, p1, Lq/n;->a:LJ/j0;

    invoke-virtual {p1, v4}, LJ/j0;->setValue(Ljava/lang/Object;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lq/e;->f:Ljava/lang/Object;

    iput v2, p0, Lq/e;->e:I

    sget-object p1, Lo0/j;->e:Lo0/j;

    invoke-static {v1, p1, p0}, Lr/V0;->e(Lo0/A;Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    check-cast p1, Lo0/s;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lo0/s;->a()V

    :cond_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
