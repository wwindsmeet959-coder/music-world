.class public final LF/c;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LF/p;

.field public final synthetic f:LF/d;

.field public final synthetic g:Ls/k;


# direct methods
.method public constructor <init>(LF/p;LF/d;Ls/k;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LF/c;->e:LF/p;

    iput-object p2, p0, LF/c;->f:LF/d;

    iput-object p3, p0, LF/c;->g:Ls/k;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, LF/c;

    iget-object v0, p0, LF/c;->f:LF/d;

    iget-object v1, p0, LF/c;->g:Ls/k;

    iget-object v2, p0, LF/c;->e:LF/p;

    invoke-direct {p1, v2, v0, v1, p2}, LF/c;-><init>(LF/p;LF/d;Ls/k;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LF/c;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LF/c;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LF/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LF/c;->d:I

    iget-object v2, p0, LF/c;->g:Ls/k;

    const/4 v3, 0x1

    iget-object v4, p0, LF/c;->f:LF/d;

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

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
    iget-object p1, p0, LF/c;->e:LF/p;

    iput v3, p0, LF/c;->d:I

    invoke-virtual {p1, p0}, LF/p;->a(Lw2/c;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, v4, LF/d;->A:Ll/A;

    invoke-virtual {p1, v2}, Ll/A;->g(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v4}, Lu0/f;->n(Lu0/o;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_1
    iget-object v0, v4, LF/d;->A:Ll/A;

    invoke-virtual {v0, v2}, Ll/A;->g(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v4}, Lu0/f;->n(Lu0/o;)V

    throw p1
.end method
