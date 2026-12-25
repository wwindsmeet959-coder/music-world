.class public final Ly/u0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:LJ/c0;

.field public e:I

.field public final synthetic f:LJ/c0;

.field public final synthetic g:Z

.field public final synthetic h:Ls/i;


# direct methods
.method public constructor <init>(LJ/c0;ZLs/i;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/u0;->f:LJ/c0;

    iput-boolean p2, p0, Ly/u0;->g:Z

    iput-object p3, p0, Ly/u0;->h:Ls/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Ly/u0;

    iget-boolean v0, p0, Ly/u0;->g:Z

    iget-object v1, p0, Ly/u0;->h:Ls/i;

    iget-object v2, p0, Ly/u0;->f:LJ/c0;

    invoke-direct {p1, v2, v0, v1, p2}, Ly/u0;-><init>(LJ/c0;ZLs/i;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/u0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/u0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/u0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ly/u0;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Ly/u0;->d:LJ/c0;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Ly/u0;->f:LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls/k;

    if-eqz v1, :cond_5

    iget-boolean v3, p0, Ly/u0;->g:Z

    if-eqz v3, :cond_2

    new-instance v3, Ls/l;

    invoke-direct {v3, v1}, Ls/l;-><init>(Ls/k;)V

    goto :goto_0

    :cond_2
    new-instance v3, Ls/j;

    invoke-direct {v3, v1}, Ls/j;-><init>(Ls/k;)V

    :goto_0
    iget-object v1, p0, Ly/u0;->h:Ls/i;

    if-eqz v1, :cond_4

    iput-object p1, p0, Ly/u0;->d:LJ/c0;

    iput v2, p0, Ly/u0;->e:I

    invoke-virtual {v1, v3, p0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_3

    return-object v0

    :cond_3
    move-object v0, p1

    :goto_1
    move-object p1, v0

    :cond_4
    const/4 v0, 0x0

    invoke-interface {p1, v0}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
