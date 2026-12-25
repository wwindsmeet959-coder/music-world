.class public final Lo0/y;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:J

.field public final synthetic f:Lo0/A;


# direct methods
.method public constructor <init>(JLo0/A;Lu2/d;)V
    .locals 0

    iput-wide p1, p0, Lo0/y;->e:J

    iput-object p3, p0, Lo0/y;->f:Lo0/A;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lo0/y;

    iget-wide v0, p0, Lo0/y;->e:J

    iget-object v2, p0, Lo0/y;->f:Lo0/A;

    invoke-direct {p1, v0, v1, v2, p2}, Lo0/y;-><init>(JLo0/A;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lo0/y;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lo0/y;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lo0/y;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lo0/y;->d:I

    const-wide/16 v2, 0x1

    iget-wide v4, p0, Lo0/y;->e:J

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v7, :cond_1

    if-ne v1, v6, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    sub-long v8, v4, v2

    iput v7, p0, Lo0/y;->d:I

    invoke-static {v8, v9, p0}, LQ2/y;->f(JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    iput v6, p0, Lo0/y;->d:I

    invoke-static {v2, v3, p0}, LQ2/y;->f(JLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    iget-object p1, p0, Lo0/y;->f:Lo0/A;

    iget-object p1, p1, Lo0/A;->f:LQ2/h;

    if-eqz p1, :cond_5

    new-instance v0, Lo0/k;

    invoke-direct {v0, v4, v5}, Lo0/k;-><init>(J)V

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    invoke-virtual {p1, v0}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :cond_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
