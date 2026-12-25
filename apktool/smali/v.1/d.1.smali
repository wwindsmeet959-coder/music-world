.class public final Lv/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV/o;


# instance fields
.field public a:Z

.field public b:Lu2/k;


# virtual methods
.method public final f(Lw2/c;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p1, Lv/c;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lv/c;

    iget v1, v0, Lv/c;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lv/c;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lv/c;

    invoke-direct {v0, p0, p1}, Lv/c;-><init>(Lv/d;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lv/c;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lv/c;->g:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, Lv/c;->d:Lu2/k;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-boolean p1, p0, Lv/d;->a:Z

    if-nez p1, :cond_4

    iget-object p1, p0, Lv/d;->b:Lu2/k;

    iput-object p1, v0, Lv/c;->d:Lu2/k;

    iput v4, v0, Lv/c;->g:I

    new-instance v2, Lu2/k;

    invoke-static {v0}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object v0

    sget-object v4, Lv2/a;->e:Lv2/a;

    invoke-direct {v2, v0, v4}, Lu2/k;-><init>(Lu2/d;Lv2/a;)V

    iput-object v2, p0, Lv/d;->b:Lu2/k;

    invoke-virtual {v2}, Lu2/k;->a()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p1

    :goto_1
    if-eqz v0, :cond_4

    invoke-interface {v0, v3}, Lu2/d;->resumeWith(Ljava/lang/Object;)V

    :cond_4
    return-object v3
.end method
