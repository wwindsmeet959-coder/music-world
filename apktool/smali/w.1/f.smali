.class public final Lw/f;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:Lw/i;

.field public final synthetic f:Lu0/Z;

.field public final synthetic g:LE2/m;


# direct methods
.method public constructor <init>(Lw/i;Lu0/Z;LD2/a;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lw/f;->e:Lw/i;

    iput-object p2, p0, Lw/f;->f:Lu0/Z;

    check-cast p3, LE2/m;

    iput-object p3, p0, Lw/f;->g:LE2/m;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 3

    new-instance p1, Lw/f;

    iget-object v0, p0, Lw/f;->f:Lu0/Z;

    iget-object v1, p0, Lw/f;->g:LE2/m;

    iget-object v2, p0, Lw/f;->e:Lw/i;

    invoke-direct {p1, v2, v0, v1, p2}, Lw/f;-><init>(Lw/i;Lu0/Z;LD2/a;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lw/f;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lw/f;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lw/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lw/f;->d:I

    sget-object v2, Lq2/y;->a:Lq2/y;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lw/f;->e:Lw/i;

    iget-object v1, p1, Lw/i;->q:Lr/k;

    new-instance v4, Lw/e;

    iget-object v5, p0, Lw/f;->f:Lu0/Z;

    iget-object v6, p0, Lw/f;->g:LE2/m;

    invoke-direct {v4, p1, v5, v6}, Lw/e;-><init>(Lw/i;Lu0/Z;LD2/a;)V

    iput v3, p0, Lw/f;->d:I

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4}, Lw/e;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb0/d;

    if-eqz p1, :cond_8

    iget-wide v5, v1, Lr/k;->y:J

    invoke-virtual {v1, p1, v5, v6}, Lr/k;->K0(Lb0/d;J)Z

    move-result p1

    if-nez p1, :cond_8

    new-instance p1, LQ2/h;

    invoke-static {p0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v5

    invoke-direct {p1, v3, v5}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {p1}, LQ2/h;->r()V

    new-instance v5, Lr/h;

    invoke-direct {v5, v4, p1}, Lr/h;-><init>(Lw/e;LQ2/h;)V

    iget-object v6, v1, Lr/k;->u:Lo0/h;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v4}, Lw/e;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb0/d;

    if-nez v4, :cond_2

    invoke-virtual {p1, v2}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    goto :goto_4

    :cond_2
    new-instance v7, LA/w;

    const/16 v8, 0x19

    invoke-direct {v7, v6, v5, v8}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v7}, LQ2/h;->t(LD2/c;)V

    new-instance v7, LK2/d;

    iget-object v6, v6, Lo0/h;->a:LL/d;

    iget v8, v6, LL/d;->f:I

    sub-int/2addr v8, v3

    const/4 v9, 0x0

    invoke-direct {v7, v9, v8, v3}, LK2/b;-><init>(III)V

    iget v7, v7, LK2/b;->e:I

    if-ltz v7, :cond_6

    :goto_0
    iget-object v8, v6, LL/d;->d:[Ljava/lang/Object;

    aget-object v8, v8, v7

    check-cast v8, Lr/h;

    iget-object v8, v8, Lr/h;->a:Lw/e;

    invoke-virtual {v8}, Lw/e;->a()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lb0/d;

    if-nez v8, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v4, v8}, Lb0/d;->d(Lb0/d;)Lb0/d;

    move-result-object v10

    invoke-virtual {v10, v4}, Lb0/d;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    add-int/2addr v7, v3

    invoke-virtual {v6, v7, v5}, LL/d;->a(ILjava/lang/Object;)V

    goto :goto_3

    :cond_4
    invoke-virtual {v10, v8}, Lb0/d;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_5

    new-instance v8, Ljava/util/concurrent/CancellationException;

    const-string v10, "bringIntoView call interrupted by a newer, non-overlapping call"

    invoke-direct {v8, v10}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iget v10, v6, LL/d;->f:I

    sub-int/2addr v10, v3

    if-gt v10, v7, :cond_5

    :goto_1
    iget-object v11, v6, LL/d;->d:[Ljava/lang/Object;

    aget-object v11, v11, v7

    check-cast v11, Lr/h;

    iget-object v11, v11, Lr/h;->b:LQ2/h;

    invoke-virtual {v11, v8}, LQ2/h;->h(Ljava/lang/Throwable;)Z

    if-eq v10, v7, :cond_5

    add-int/lit8 v10, v10, 0x1

    goto :goto_1

    :cond_5
    :goto_2
    if-eqz v7, :cond_6

    add-int/lit8 v7, v7, -0x1

    goto :goto_0

    :cond_6
    invoke-virtual {v6, v9, v5}, LL/d;->a(ILjava/lang/Object;)V

    :goto_3
    iget-boolean v3, v1, Lr/k;->z:Z

    if-nez v3, :cond_7

    invoke-virtual {v1}, Lr/k;->L0()V

    :cond_7
    :goto_4
    invoke-virtual {p1}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    goto :goto_5

    :cond_8
    move-object p1, v2

    :goto_5
    if-ne p1, v0, :cond_9

    return-object v0

    :cond_9
    :goto_6
    return-object v2
.end method
