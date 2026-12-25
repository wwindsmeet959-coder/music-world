.class public final Lr/n;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lr/q;

.field public final synthetic g:LD2/e;


# direct methods
.method public constructor <init>(Lr/q;LD2/e;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/n;->f:Lr/q;

    iput-object p2, p0, Lr/n;->g:LD2/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, Lr/n;

    iget-object v1, p0, Lr/n;->f:Lr/q;

    iget-object v2, p0, Lr/n;->g:LD2/e;

    invoke-direct {v0, v1, v2, p2}, Lr/n;-><init>(Lr/q;LD2/e;Lu2/d;)V

    iput-object p1, v0, Lr/n;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lr/X;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/n;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/n;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/n;->d:I

    const/4 v2, 0x1

    iget-object v3, p0, Lr/n;->f:Lr/q;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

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

    iget-object p1, p0, Lr/n;->e:Ljava/lang/Object;

    check-cast p1, Lr/X;

    iget-object v1, v3, Lr/q;->d:LJ/j0;

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v4}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :try_start_1
    iget-object v1, p0, Lr/n;->g:LD2/e;

    iput v2, p0, Lr/n;->d:I

    invoke-interface {v1, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, v3, Lr/q;->d:LJ/j0;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_1
    iget-object v0, v3, Lr/q;->d:LJ/j0;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    throw p1
.end method
