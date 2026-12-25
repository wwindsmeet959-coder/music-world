.class public final Lh1/F;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public d:Ljava/io/Serializable;

.field public e:I

.field public final synthetic f:LE2/w;

.field public final synthetic g:Lh1/P;

.field public final synthetic h:LE2/u;


# direct methods
.method public constructor <init>(LE2/w;Lh1/P;LE2/u;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lh1/F;->f:LE2/w;

    iput-object p2, p0, Lh1/F;->g:Lh1/P;

    iput-object p3, p0, Lh1/F;->h:LE2/u;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, Lh1/F;

    iget-object v1, p0, Lh1/F;->g:Lh1/P;

    iget-object v2, p0, Lh1/F;->h:LE2/u;

    iget-object v3, p0, Lh1/F;->f:LE2/w;

    invoke-direct {v0, v3, v1, v2, p1}, Lh1/F;-><init>(LE2/w;Lh1/P;LE2/u;Lu2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lu2/d;

    invoke-virtual {p0, p1}, Lh1/F;->create(Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lh1/F;

    sget-object v0, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, v0}, Lh1/F;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lh1/F;->e:I

    iget-object v2, p0, Lh1/F;->h:LE2/u;

    iget-object v3, p0, Lh1/F;->f:LE2/w;

    const/4 v4, 0x3

    const/4 v5, 0x2

    iget-object v6, p0, Lh1/F;->g:Lh1/P;

    const/4 v7, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v7, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v4, :cond_0

    iget-object v0, p0, Lh1/F;->d:Ljava/io/Serializable;

    move-object v2, v0

    check-cast v2, LE2/u;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lh1/F;->d:Ljava/io/Serializable;

    check-cast v1, LE2/u;

    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Lh1/b; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lh1/F;->d:Ljava/io/Serializable;

    check-cast v1, LE2/w;

    :try_start_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catch Lh1/b; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    :try_start_2
    iput-object v3, p0, Lh1/F;->d:Ljava/io/Serializable;

    iput v7, p0, Lh1/F;->e:I

    invoke-virtual {v6, p0}, Lh1/P;->h(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v1, v3

    :goto_0
    iput-object p1, v1, LE2/w;->d:Ljava/lang/Object;

    invoke-virtual {v6}, Lh1/P;->f()Lh1/Z;

    move-result-object p1

    iput-object v2, p0, Lh1/F;->d:Ljava/io/Serializable;

    iput v5, p0, Lh1/F;->e:I

    invoke-virtual {p1}, Lh1/Z;->a()Ljava/lang/Integer;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    move-object v1, v2

    :goto_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, v1, LE2/u;->d:I
    :try_end_2
    .catch Lh1/b; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_3

    :catch_0
    iget-object p1, v3, LE2/w;->d:Ljava/lang/Object;

    iput-object v2, p0, Lh1/F;->d:Ljava/io/Serializable;

    iput v4, p0, Lh1/F;->e:I

    invoke-virtual {v6, p1, v7, p0}, Lh1/P;->i(Ljava/lang/Object;ZLw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    :goto_2
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, v2, LE2/u;->d:I

    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
