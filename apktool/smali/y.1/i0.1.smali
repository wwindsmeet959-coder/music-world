.class public final Ly/i0;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:Lo0/s;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ly/m0;


# direct methods
.method public constructor <init>(Ly/m0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Ly/i0;->h:Ly/m0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Ly/i0;

    iget-object v1, p0, Ly/i0;->h:Ly/m0;

    invoke-direct {v0, v1, p2}, Ly/i0;-><init>(Ly/m0;Lu2/d;)V

    iput-object p1, v0, Ly/i0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Ly/i0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Ly/i0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Ly/i0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Ly/i0;->f:I

    const/4 v2, 0x1

    const/4 v3, 0x2

    iget-object v4, p0, Ly/i0;->h:Ly/m0;

    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v1, p0, Ly/i0;->e:Lo0/s;

    iget-object v2, p0, Ly/i0;->g:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Ly/i0;->g:Ljava/lang/Object;

    check-cast v1, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Ly/i0;->g:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lo0/A;

    iput-object v1, p0, Ly/i0;->g:Ljava/lang/Object;

    iput v2, p0, Ly/i0;->f:I

    invoke-static {v1, p0, v3}, Lr/V0;->c(Lo0/A;Lw2/h;I)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    check-cast p1, Lo0/s;

    iget-wide v5, p1, Lo0/s;->c:J

    invoke-interface {v4}, Ly/m0;->d()V

    move-object v2, v1

    move-object v1, p1

    :goto_1
    iput-object v2, p0, Ly/i0;->g:Ljava/lang/Object;

    iput-object v1, p0, Ly/i0;->e:Lo0/s;

    iput v3, p0, Ly/i0;->f:I

    sget-object p1, Lo0/j;->e:Lo0/j;

    invoke-virtual {v2, p1, p0}, Lo0/A;->c(Lo0/j;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    check-cast p1, Lo0/i;

    iget-object p1, p1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_3
    if-ge v6, v5, :cond_6

    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lo0/s;

    iget-wide v8, v7, Lo0/s;->a:J

    iget-wide v10, v1, Lo0/s;->a:J

    invoke-static {v8, v9, v10, v11}, Lo0/r;->a(JJ)Z

    move-result v8

    if-eqz v8, :cond_5

    iget-boolean v7, v7, Lo0/s;->d:Z

    if-eqz v7, :cond_5

    goto :goto_1

    :cond_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_6
    invoke-interface {v4}, Ly/m0;->b()V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
