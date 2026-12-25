.class public final LC/x;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LA/G;

.field public final synthetic h:LC/l;

.field public final synthetic i:Ly/m0;


# direct methods
.method public constructor <init>(LA/G;LC/l;Ly/m0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LC/x;->g:LA/G;

    iput-object p2, p0, LC/x;->h:LC/l;

    iput-object p3, p0, LC/x;->i:Ly/m0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, LC/x;

    iget-object v1, p0, LC/x;->h:LC/l;

    iget-object v2, p0, LC/x;->i:Ly/m0;

    iget-object v3, p0, LC/x;->g:LA/G;

    invoke-direct {v0, v3, v1, v2, p2}, LC/x;-><init>(LA/G;LC/l;Ly/m0;Lu2/d;)V

    iput-object p1, v0, LC/x;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LC/x;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LC/x;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LC/x;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LC/x;->e:I

    const/4 v2, 0x1

    const/4 v3, 0x3

    const/4 v4, 0x2

    if-eqz v1, :cond_3

    if-eq v1, v2, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_4

    :cond_2
    iget-object v1, p0, LC/x;->f:Ljava/lang/Object;

    check-cast v1, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LC/x;->f:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lo0/A;

    iput-object v1, p0, LC/x;->f:Ljava/lang/Object;

    iput v2, p0, LC/x;->e:I

    invoke-static {v1, p0}, LG2/a;->f(Lo0/A;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_1
    check-cast p1, Lo0/i;

    invoke-static {p1}, LG2/a;->F(Lo0/i;)Z

    move-result v2

    const/4 v5, 0x0

    if-eqz v2, :cond_7

    iget v2, p1, Lo0/i;->b:I

    and-int/lit8 v2, v2, 0x21

    if-eqz v2, :cond_7

    iget-object v2, p1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x0

    :goto_2
    if-ge v7, v6, :cond_6

    invoke-interface {v2, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lo0/s;

    invoke-virtual {v8}, Lo0/s;->b()Z

    move-result v8

    if-eqz v8, :cond_5

    goto :goto_3

    :cond_5
    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_6
    iput-object v5, p0, LC/x;->f:Ljava/lang/Object;

    iput v4, p0, LC/x;->e:I

    iget-object v2, p0, LC/x;->h:LC/l;

    iget-object v3, p0, LC/x;->g:LA/G;

    invoke-static {v1, v3, v2, p1, p0}, LG2/a;->k(Lo0/A;LA/G;LC/l;Lo0/i;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    return-object v0

    :cond_7
    :goto_3
    invoke-static {p1}, LG2/a;->F(Lo0/i;)Z

    move-result v2

    if-nez v2, :cond_8

    iput-object v5, p0, LC/x;->f:Ljava/lang/Object;

    iput v3, p0, LC/x;->e:I

    iget-object v2, p0, LC/x;->i:Ly/m0;

    invoke-static {v1, v2, p1, p0}, LG2/a;->l(Lo0/A;Ly/m0;Lo0/i;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    return-object v0

    :cond_8
    :goto_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
