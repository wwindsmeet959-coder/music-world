.class public final Lp/W;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/k0;


# instance fields
.field public q:Ls/i;

.field public r:Ls/f;


# direct methods
.method public static final I0(Lp/W;Lw2/c;)Ljava/lang/Object;
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, Lp/S;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lp/S;

    iget v1, v0, Lp/S;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lp/S;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lp/S;

    invoke-direct {v0, p0, p1}, Lp/S;-><init>(Lp/W;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lp/S;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lp/S;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lp/S;->e:Ls/f;

    iget-object v0, v0, Lp/S;->d:Lp/W;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p1, p0

    move-object p0, v0

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lp/W;->r:Ls/f;

    if-nez p1, :cond_4

    new-instance p1, Ls/f;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iget-object v2, p0, Lp/W;->q:Ls/i;

    iput-object p0, v0, Lp/S;->d:Lp/W;

    iput-object p1, v0, Lp/S;->e:Ls/f;

    iput v3, v0, Lp/S;->h:I

    invoke-virtual {v2, p1, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    iput-object p1, p0, Lp/W;->r:Ls/f;

    :cond_4
    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_2
    return-object v1
.end method

.method public static final J0(Lp/W;Lw2/c;)Ljava/lang/Object;
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, Lp/T;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lp/T;

    iget v1, v0, Lp/T;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lp/T;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lp/T;

    invoke-direct {v0, p0, p1}, Lp/T;-><init>(Lp/W;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lp/T;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lp/T;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lp/T;->d:Lp/W;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lp/W;->r:Ls/f;

    if-eqz p1, :cond_4

    new-instance v2, Ls/g;

    invoke-direct {v2, p1}, Ls/g;-><init>(Ls/f;)V

    iget-object p1, p0, Lp/W;->q:Ls/i;

    iput-object p0, v0, Lp/T;->d:Lp/W;

    iput v3, v0, Lp/T;->g:I

    invoke-virtual {p1, v2, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    const/4 p1, 0x0

    iput-object p1, p0, Lp/W;->r:Ls/f;

    :cond_4
    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_2
    return-object v1
.end method


# virtual methods
.method public final B0()V
    .locals 0

    invoke-virtual {p0}, Lp/W;->K0()V

    return-void
.end method

.method public final K0()V
    .locals 2

    iget-object v0, p0, Lp/W;->r:Ls/f;

    if-eqz v0, :cond_0

    new-instance v1, Ls/g;

    invoke-direct {v1, v0}, Ls/g;-><init>(Ls/f;)V

    iget-object v0, p0, Lp/W;->q:Ls/i;

    invoke-virtual {v0, v1}, Ls/i;->b(Ls/h;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lp/W;->r:Ls/f;

    :cond_0
    return-void
.end method

.method public final f0()V
    .locals 0

    invoke-virtual {p0}, Lp/W;->K0()V

    return-void
.end method

.method public final t0(Lo0/i;Lo0/j;J)V
    .locals 0

    sget-object p3, Lo0/j;->e:Lo0/j;

    if-ne p2, p3, :cond_1

    iget p1, p1, Lo0/i;->c:I

    const/4 p2, 0x4

    invoke-static {p1, p2}, Lo0/q;->d(II)Z

    move-result p2

    const/4 p3, 0x3

    const/4 p4, 0x0

    if-eqz p2, :cond_0

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object p1

    new-instance p2, Lp/U;

    invoke-direct {p2, p0, p4}, Lp/U;-><init>(Lp/W;Lu2/d;)V

    invoke-static {p1, p4, p4, p2, p3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_0

    :cond_0
    const/4 p2, 0x5

    invoke-static {p1, p2}, Lo0/q;->d(II)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object p1

    new-instance p2, Lp/V;

    invoke-direct {p2, p0, p4}, Lp/V;-><init>(Lp/W;Lu2/d;)V

    invoke-static {p1, p4, p4, p2, p3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_1
    :goto_0
    return-void
.end method
