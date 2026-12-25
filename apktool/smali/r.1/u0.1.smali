.class public final Lr/u0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:J

.field public e:I

.field public synthetic f:J

.field public final synthetic g:Lr/w0;


# direct methods
.method public constructor <init>(Lr/w0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/u0;->g:Lr/w0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lr/u0;

    iget-object v1, p0, Lr/u0;->g:Lr/w0;

    invoke-direct {v0, v1, p2}, Lr/u0;-><init>(Lr/w0;Lu2/d;)V

    check-cast p1, LP0/o;

    iget-wide p1, p1, LP0/o;->a:J

    iput-wide p1, v0, Lr/u0;->f:J

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LP0/o;

    iget-wide v0, p1, LP0/o;->a:J

    check-cast p2, Lu2/d;

    new-instance p1, Lr/u0;

    iget-object v2, p0, Lr/u0;->g:Lr/w0;

    invoke-direct {p1, v2, p2}, Lr/u0;-><init>(Lr/w0;Lu2/d;)V

    iput-wide v0, p1, Lr/u0;->f:J

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/u0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    sget-object v6, Lv2/a;->d:Lv2/a;

    iget v0, p0, Lr/u0;->e:I

    const/4 v1, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, Lr/u0;->g:Lr/w0;

    if-eqz v0, :cond_3

    if-eq v0, v3, :cond_2

    if-eq v0, v2, :cond_1

    if-ne v0, v1, :cond_0

    iget-wide v0, p0, Lr/u0;->d:J

    iget-wide v2, p0, Lr/u0;->f:J

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-wide v9, v0

    move-object v0, p1

    goto :goto_2

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget-wide v2, p0, Lr/u0;->d:J

    iget-wide v7, p0, Lr/u0;->f:J

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v0, p1

    goto :goto_1

    :cond_2
    iget-wide v7, p0, Lr/u0;->f:J

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v0, p1

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-wide v7, p0, Lr/u0;->f:J

    iget-object v0, v4, Lr/w0;->f:LI0/h;

    iput-wide v7, p0, Lr/u0;->f:J

    iput v3, p0, Lr/u0;->e:I

    invoke-virtual {v0, v7, v8, p0}, LI0/h;->g(JLw2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_4

    return-object v6

    :cond_4
    :goto_0
    check-cast v0, LP0/o;

    iget-wide v9, v0, LP0/o;->a:J

    invoke-static {v7, v8, v9, v10}, LP0/o;->d(JJ)J

    move-result-wide v9

    iput-wide v7, p0, Lr/u0;->f:J

    iput-wide v9, p0, Lr/u0;->d:J

    iput v2, p0, Lr/u0;->e:I

    invoke-virtual {v4, v9, v10, p0}, Lr/w0;->b(JLw2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_5

    return-object v6

    :cond_5
    move-wide v2, v9

    :goto_1
    check-cast v0, LP0/o;

    iget-wide v9, v0, LP0/o;->a:J

    iget-object v0, v4, Lr/w0;->f:LI0/h;

    invoke-static {v2, v3, v9, v10}, LP0/o;->d(JJ)J

    move-result-wide v2

    iput-wide v7, p0, Lr/u0;->f:J

    iput-wide v9, p0, Lr/u0;->d:J

    iput v1, p0, Lr/u0;->e:I

    move-wide v1, v2

    move-wide v3, v9

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, LI0/h;->f(JJLw2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_6

    return-object v6

    :cond_6
    move-wide v2, v7

    :goto_2
    check-cast v0, LP0/o;

    iget-wide v0, v0, LP0/o;->a:J

    invoke-static {v9, v10, v0, v1}, LP0/o;->d(JJ)J

    move-result-wide v0

    invoke-static {v2, v3, v0, v1}, LP0/o;->d(JJ)J

    move-result-wide v0

    new-instance v2, LP0/o;

    invoke-direct {v2, v0, v1}, LP0/o;-><init>(J)V

    return-object v2
.end method
