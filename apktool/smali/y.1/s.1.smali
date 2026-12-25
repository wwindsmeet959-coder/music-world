.class public final Ly/s;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Ly/b0;

.field public final synthetic f:LJ/c0;

.field public final synthetic g:LJ0/x;

.field public final synthetic h:LC/X;

.field public final synthetic i:LJ0/m;


# direct methods
.method public constructor <init>(Ly/b0;LJ/c0;LJ0/x;LC/X;LJ0/m;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/s;->e:Ly/b0;

    iput-object p2, p0, Ly/s;->f:LJ/c0;

    iput-object p3, p0, Ly/s;->g:LJ0/x;

    iput-object p4, p0, Ly/s;->h:LC/X;

    iput-object p5, p0, Ly/s;->i:LJ0/m;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance p1, Ly/s;

    iget-object v4, p0, Ly/s;->h:LC/X;

    iget-object v1, p0, Ly/s;->e:Ly/b0;

    iget-object v2, p0, Ly/s;->f:LJ/c0;

    iget-object v3, p0, Ly/s;->g:LJ0/x;

    iget-object v5, p0, Ly/s;->i:LJ0/m;

    move-object v0, p1

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Ly/s;-><init>(Ly/b0;LJ/c0;LJ0/x;LC/X;LJ0/m;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/s;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/s;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ly/s;->d:I

    iget-object v8, p0, Ly/s;->e:Ly/b0;

    const/4 v9, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v9, :cond_0

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_1
    new-instance p1, LF/v;

    iget-object v1, p0, Ly/s;->f:LJ/c0;

    const/4 v2, 0x4

    invoke-direct {p1, v1, v2}, LF/v;-><init>(LJ/c0;I)V

    invoke-static {p1}, LJ/d;->W(LD2/a;)LA/G;

    move-result-object p1

    new-instance v1, LU2/m;

    iget-object v4, p0, Ly/s;->g:LJ0/x;

    iget-object v5, p0, Ly/s;->h:LC/X;

    iget-object v6, p0, Ly/s;->i:LJ0/m;

    const/4 v7, 0x2

    move-object v2, v1

    move-object v3, v8

    invoke-direct/range {v2 .. v7}, LU2/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v9, p0, Ly/s;->d:I

    invoke-virtual {p1, v1, p0}, LA/G;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    invoke-static {v8}, Ly/X;->i(Ly/b0;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_1
    invoke-static {v8}, Ly/X;->i(Ly/b0;)V

    throw p1
.end method
