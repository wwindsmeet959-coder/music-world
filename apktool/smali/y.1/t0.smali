.class public final Ly/t0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Ljava/lang/Object;

.field public e:I

.field public final synthetic f:LJ/c0;

.field public final synthetic g:J

.field public final synthetic h:Ls/i;


# direct methods
.method public constructor <init>(LJ/c0;JLs/i;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/t0;->f:LJ/c0;

    iput-wide p2, p0, Ly/t0;->g:J

    iput-object p4, p0, Ly/t0;->h:Ls/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6

    new-instance p1, Ly/t0;

    iget-wide v2, p0, Ly/t0;->g:J

    iget-object v4, p0, Ly/t0;->h:Ls/i;

    iget-object v1, p0, Ly/t0;->f:LJ/c0;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Ly/t0;-><init>(LJ/c0;JLs/i;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/t0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/t0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/t0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ly/t0;->e:I

    iget-object v2, p0, Ly/t0;->h:Ls/i;

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, Ly/t0;->f:LJ/c0;

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, Ly/t0;->d:Ljava/lang/Object;

    check-cast v0, Ls/k;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Ly/t0;->d:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-interface {v5}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls/k;

    if-eqz p1, :cond_4

    new-instance v1, Ls/j;

    invoke-direct {v1, p1}, Ls/j;-><init>(Ls/k;)V

    if-eqz v2, :cond_3

    iput-object v5, p0, Ly/t0;->d:Ljava/lang/Object;

    iput v4, p0, Ly/t0;->e:I

    invoke-virtual {v2, v1, p0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    move-object v1, v5

    :goto_0
    const/4 p1, 0x0

    invoke-interface {v1, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_4
    new-instance p1, Ls/k;

    iget-wide v6, p0, Ly/t0;->g:J

    invoke-direct {p1, v6, v7}, Ls/k;-><init>(J)V

    if-eqz v2, :cond_6

    iput-object p1, p0, Ly/t0;->d:Ljava/lang/Object;

    iput v3, p0, Ly/t0;->e:I

    invoke-virtual {v2, p1, p0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_5

    return-object v0

    :cond_5
    move-object v0, p1

    :goto_1
    move-object p1, v0

    :cond_6
    invoke-interface {v5, p1}, LJ/c0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
