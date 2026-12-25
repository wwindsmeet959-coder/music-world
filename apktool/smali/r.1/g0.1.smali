.class public final Lr/g0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lr/n0;

.field public final synthetic f:J


# direct methods
.method public constructor <init>(Lr/n0;JLu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/g0;->e:Lr/n0;

    iput-wide p2, p0, Lr/g0;->f:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lr/g0;

    iget-object v0, p0, Lr/g0;->e:Lr/n0;

    iget-wide v1, p0, Lr/g0;->f:J

    invoke-direct {p1, v0, v1, v2, p2}, Lr/g0;-><init>(Lr/n0;JLu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/g0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/g0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/g0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/g0;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/g0;->e:Lr/n0;

    iget-object p1, p1, Lr/n0;->F:Lr/w0;

    iput v3, p0, Lr/g0;->d:I

    iget-object v1, p1, Lr/w0;->d:Lr/T;

    sget-object v4, Lr/T;->e:Lr/T;

    const/4 v5, 0x0

    iget-wide v6, p0, Lr/g0;->f:J

    if-ne v1, v4, :cond_2

    invoke-static {v6, v7, v5, v5, v3}, LP0/o;->a(JFFI)J

    move-result-wide v3

    goto :goto_0

    :cond_2
    const/4 v1, 0x2

    invoke-static {v6, v7, v5, v5, v1}, LP0/o;->a(JFFI)J

    move-result-wide v3

    :goto_0
    new-instance v1, Lr/u0;

    const/4 v5, 0x0

    invoke-direct {v1, p1, v5}, Lr/u0;-><init>(Lr/w0;Lu2/d;)V

    iget-object v5, p1, Lr/w0;->b:Lp/q0;

    if-eqz v5, :cond_5

    iget-object v6, p1, Lr/w0;->a:Lr/o0;

    invoke-interface {v6}, Lr/o0;->d()Z

    move-result v6

    if-nez v6, :cond_3

    iget-object v6, p1, Lr/w0;->a:Lr/o0;

    invoke-interface {v6}, Lr/o0;->a()Z

    move-result v6

    if-eqz v6, :cond_5

    :cond_3
    invoke-interface {v5, v3, v4, v1, p0}, Lp/q0;->f(JLr/u0;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_1

    :cond_4
    move-object p1, v2

    goto :goto_1

    :cond_5
    new-instance v1, Lr/u0;

    invoke-direct {v1, p1, p0}, Lr/u0;-><init>(Lr/w0;Lu2/d;)V

    iput-wide v3, v1, Lr/u0;->f:J

    invoke-virtual {v1, v2}, Lr/u0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    :goto_2
    return-object v2
.end method
