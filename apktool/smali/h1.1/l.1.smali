.class public final Lh1/l;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public d:Ljava/lang/Object;

.field public e:Ljava/io/Serializable;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:Ljava/util/Iterator;

.field public i:I

.field public j:I

.field public final synthetic k:Lh1/P;

.field public final synthetic l:Lh1/m;


# direct methods
.method public constructor <init>(Lh1/P;Lh1/m;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/l;->k:Lh1/P;

    iput-object p2, p0, Lh1/l;->l:Lh1/m;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, Lh1/l;

    iget-object v1, p0, Lh1/l;->k:Lh1/P;

    iget-object v2, p0, Lh1/l;->l:Lh1/m;

    invoke-direct {v0, v1, v2, p1}, Lh1/l;-><init>(Lh1/P;Lh1/m;Lu2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lu2/d;

    invoke-virtual {p0, p1}, Lh1/l;->create(Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/l;

    sget-object v0, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, v0}, Lh1/l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/l;->j:I

    iget-object v2, p0, Lh1/l;->l:Lh1/m;

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    iget-object v6, p0, Lh1/l;->k:Lh1/P;

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v1, :cond_4

    if-eq v1, v7, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget v0, p0, Lh1/l;->i:I

    iget-object v1, p0, Lh1/l;->d:Ljava/lang/Object;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lh1/l;->f:Ljava/lang/Object;

    check-cast v1, LY2/a;

    iget-object v2, p0, Lh1/l;->e:Ljava/io/Serializable;

    check-cast v2, LE2/w;

    iget-object v4, p0, Lh1/l;->d:Ljava/lang/Object;

    check-cast v4, LE2/s;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_2
    iget-object v1, p0, Lh1/l;->h:Ljava/util/Iterator;

    iget-object v9, p0, Lh1/l;->g:Ljava/lang/Object;

    check-cast v9, Lh1/k;

    iget-object v10, p0, Lh1/l;->f:Ljava/lang/Object;

    check-cast v10, LE2/w;

    iget-object v11, p0, Lh1/l;->e:Ljava/io/Serializable;

    check-cast v11, LE2/s;

    iget-object v12, p0, Lh1/l;->d:Ljava/lang/Object;

    check-cast v12, LY2/a;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    iget-object v1, p0, Lh1/l;->g:Ljava/lang/Object;

    check-cast v1, LE2/w;

    iget-object v9, p0, Lh1/l;->f:Ljava/lang/Object;

    check-cast v9, LE2/w;

    iget-object v10, p0, Lh1/l;->e:Ljava/io/Serializable;

    check-cast v10, LE2/s;

    iget-object v11, p0, Lh1/l;->d:Ljava/lang/Object;

    check-cast v11, LY2/a;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    invoke-static {}, LY2/d;->a()LY2/c;

    move-result-object v11

    new-instance v10, LE2/s;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    new-instance v1, LE2/w;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v11, p0, Lh1/l;->d:Ljava/lang/Object;

    iput-object v10, p0, Lh1/l;->e:Ljava/io/Serializable;

    iput-object v1, p0, Lh1/l;->f:Ljava/lang/Object;

    iput-object v1, p0, Lh1/l;->g:Ljava/lang/Object;

    iput v7, p0, Lh1/l;->j:I

    invoke-static {v6, v7, p0}, Lh1/P;->e(Lh1/P;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    move-object v9, v1

    :goto_0
    check-cast p1, Lh1/c;

    iget-object p1, p1, Lh1/c;->b:Ljava/lang/Object;

    iput-object p1, v1, LE2/w;->d:Ljava/lang/Object;

    new-instance p1, Lh1/k;

    invoke-direct {p1, v11, v10, v9, v6}, Lh1/k;-><init>(LY2/a;LE2/s;LE2/w;Lh1/P;)V

    iget-object v1, v2, Lh1/m;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object v12, v11

    move-object v11, v10

    move-object v10, v9

    move-object v9, p1

    :cond_6
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LD2/e;

    iput-object v12, p0, Lh1/l;->d:Ljava/lang/Object;

    iput-object v11, p0, Lh1/l;->e:Ljava/io/Serializable;

    iput-object v10, p0, Lh1/l;->f:Ljava/lang/Object;

    iput-object v9, p0, Lh1/l;->g:Ljava/lang/Object;

    iput-object v1, p0, Lh1/l;->h:Ljava/util/Iterator;

    iput v5, p0, Lh1/l;->j:I

    invoke-interface {p1, v9, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_7
    move-object v9, v10

    move-object v10, v11

    move-object v11, v12

    :cond_8
    iput-object v8, v2, Lh1/m;->f:Ljava/lang/Object;

    iput-object v10, p0, Lh1/l;->d:Ljava/lang/Object;

    iput-object v9, p0, Lh1/l;->e:Ljava/io/Serializable;

    iput-object v11, p0, Lh1/l;->f:Ljava/lang/Object;

    iput-object v8, p0, Lh1/l;->g:Ljava/lang/Object;

    iput-object v8, p0, Lh1/l;->h:Ljava/util/Iterator;

    iput v4, p0, Lh1/l;->j:I

    move-object v1, v11

    check-cast v1, LY2/c;

    invoke-virtual {v1, v8, p0}, LY2/c;->c(Ljava/lang/Object;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    return-object v0

    :cond_9
    move-object v2, v9

    move-object v4, v10

    :goto_2
    :try_start_0
    iput-boolean v7, v4, LE2/s;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, LY2/c;

    invoke-virtual {v1, v8}, LY2/c;->e(Ljava/lang/Object;)V

    iget-object v1, v2, LE2/w;->d:Ljava/lang/Object;

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    goto :goto_3

    :cond_a
    const/4 p1, 0x0

    :goto_3
    invoke-virtual {v6}, Lh1/P;->f()Lh1/Z;

    move-result-object v2

    iput-object v1, p0, Lh1/l;->d:Ljava/lang/Object;

    iput-object v8, p0, Lh1/l;->e:Ljava/io/Serializable;

    iput-object v8, p0, Lh1/l;->f:Ljava/lang/Object;

    iput p1, p0, Lh1/l;->i:I

    iput v3, p0, Lh1/l;->j:I

    invoke-virtual {v2}, Lh1/Z;->a()Ljava/lang/Integer;

    move-result-object v2

    if-ne v2, v0, :cond_b

    return-object v0

    :cond_b
    move v0, p1

    move-object p1, v2

    :goto_4
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    new-instance v2, Lh1/c;

    invoke-direct {v2, v1, v0, p1}, Lh1/c;-><init>(Ljava/lang/Object;II)V

    return-object v2

    :catchall_0
    move-exception p1

    check-cast v1, LY2/c;

    invoke-virtual {v1, v8}, LY2/c;->e(Ljava/lang/Object;)V

    throw p1
.end method
