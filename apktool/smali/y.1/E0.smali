.class public final Ly/E0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Ly/c0;

.field public final synthetic f:Ls/i;


# direct methods
.method public constructor <init>(Ly/c0;Ls/i;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/E0;->e:Ly/c0;

    iput-object p2, p0, Ly/E0;->f:Ls/i;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, Ly/E0;

    iget-object v0, p0, Ly/E0;->e:Ly/c0;

    iget-object v1, p0, Ly/E0;->f:Ls/i;

    invoke-direct {p1, v0, v1, p2}, Ly/E0;-><init>(Ly/c0;Ls/i;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/E0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/E0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/E0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ly/E0;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iput v2, p0, Ly/E0;->d:I

    iget-object p1, p0, Ly/E0;->e:Ly/c0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ll/y;

    invoke-direct {v1}, Ll/y;-><init>()V

    iget-object v2, p0, Ly/E0;->f:Ls/i;

    iget-object v2, v2, Ls/i;->a:LT2/E;

    new-instance v3, LC/J;

    const/4 v4, 0x5

    invoke-direct {v3, v1, p1, v4}, LC/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v3, p0}, LT2/E;->k(LT2/E;LT2/g;Lu2/d;)V

    return-object v0
.end method
