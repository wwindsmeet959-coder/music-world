.class public final LU2/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, LU2/m;->d:I

    iput-object p1, p0, LU2/m;->e:Ljava/lang/Object;

    iput-object p2, p0, LU2/m;->f:Ljava/lang/Object;

    iput-object p3, p0, LU2/m;->g:Ljava/lang/Object;

    iput-object p4, p0, LU2/m;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LU2/m;->d:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iget-object p2, p0, LU2/m;->e:Ljava/lang/Object;

    check-cast p2, Ly/b0;

    if-eqz p1, :cond_0

    invoke-virtual {p2}, Ly/b0;->b()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LU2/m;->g:Ljava/lang/Object;

    check-cast p1, LC/X;

    invoke-virtual {p1}, LC/X;->j()LJ0/w;

    move-result-object v0

    iget-object p1, p1, LC/X;->b:Ly/J0;

    iget-object v1, p0, LU2/m;->f:Ljava/lang/Object;

    check-cast v1, LJ0/x;

    iget-object v2, p0, LU2/m;->h:Ljava/lang/Object;

    check-cast v2, LJ0/m;

    invoke-static {v1, p2, v0, v2, p1}, Ly/X;->m(LJ0/x;Ly/b0;LJ0/w;LJ0/m;Ly/J0;)V

    goto :goto_0

    :cond_0
    invoke-static {p2}, Ly/X;->i(Ly/b0;)V

    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, Ls/h;

    instance-of p2, p1, Ls/k;

    iget-object v0, p0, LU2/m;->g:Ljava/lang/Object;

    check-cast v0, LE2/u;

    iget-object v1, p0, LU2/m;->f:Ljava/lang/Object;

    check-cast v1, LE2/u;

    iget-object v2, p0, LU2/m;->e:Ljava/lang/Object;

    check-cast v2, LE2/u;

    const/4 v3, 0x1

    if-eqz p2, :cond_1

    iget p1, v2, LE2/u;->d:I

    add-int/2addr p1, v3

    iput p1, v2, LE2/u;->d:I

    goto :goto_1

    :cond_1
    instance-of p2, p1, Ls/l;

    if-eqz p2, :cond_2

    iget p1, v2, LE2/u;->d:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v2, LE2/u;->d:I

    goto :goto_1

    :cond_2
    instance-of p2, p1, Ls/j;

    if-eqz p2, :cond_3

    iget p1, v2, LE2/u;->d:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v2, LE2/u;->d:I

    goto :goto_1

    :cond_3
    instance-of p2, p1, Ls/f;

    if-eqz p2, :cond_4

    iget p1, v1, LE2/u;->d:I

    add-int/2addr p1, v3

    iput p1, v1, LE2/u;->d:I

    goto :goto_1

    :cond_4
    instance-of p2, p1, Ls/g;

    if-eqz p2, :cond_5

    iget p1, v1, LE2/u;->d:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v1, LE2/u;->d:I

    goto :goto_1

    :cond_5
    instance-of p2, p1, Ls/d;

    if-eqz p2, :cond_6

    iget p1, v0, LE2/u;->d:I

    add-int/2addr p1, v3

    iput p1, v0, LE2/u;->d:I

    goto :goto_1

    :cond_6
    instance-of p1, p1, Ls/e;

    if-eqz p1, :cond_7

    iget p1, v0, LE2/u;->d:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v0, LE2/u;->d:I

    :cond_7
    :goto_1
    iget p1, v2, LE2/u;->d:I

    const/4 p2, 0x0

    if-lez p1, :cond_8

    move p1, v3

    goto :goto_2

    :cond_8
    move p1, p2

    :goto_2
    iget v1, v1, LE2/u;->d:I

    if-lez v1, :cond_9

    move v1, v3

    goto :goto_3

    :cond_9
    move v1, p2

    :goto_3
    iget v0, v0, LE2/u;->d:I

    if-lez v0, :cond_a

    move v0, v3

    goto :goto_4

    :cond_a
    move v0, p2

    :goto_4
    iget-object v2, p0, LU2/m;->h:Ljava/lang/Object;

    check-cast v2, Lp/C;

    iget-boolean v4, v2, Lp/C;->r:Z

    if-eq v4, p1, :cond_b

    iput-boolean p1, v2, Lp/C;->r:Z

    move p2, v3

    :cond_b
    iget-boolean p1, v2, Lp/C;->s:Z

    if-eq p1, v1, :cond_c

    iput-boolean v1, v2, Lp/C;->s:Z

    move p2, v3

    :cond_c
    iget-boolean p1, v2, Lp/C;->t:Z

    if-eq p1, v0, :cond_d

    iput-boolean v0, v2, Lp/C;->t:Z

    goto :goto_5

    :cond_d
    move v3, p2

    :goto_5
    if-eqz v3, :cond_e

    invoke-static {v2}, Lu0/f;->n(Lu0/o;)V

    :cond_e
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    instance-of v0, p2, LU2/l;

    if-eqz v0, :cond_f

    move-object v0, p2

    check-cast v0, LU2/l;

    iget v1, v0, LU2/l;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_f

    sub-int/2addr v1, v2

    iput v1, v0, LU2/l;->h:I

    goto :goto_6

    :cond_f
    new-instance v0, LU2/l;

    invoke-direct {v0, p0, p2}, LU2/l;-><init>(LU2/m;Lu2/d;)V

    :goto_6
    iget-object p2, v0, LU2/l;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LU2/l;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_11

    if-ne v2, v3, :cond_10

    iget-object p1, v0, LU2/l;->e:Ljava/lang/Object;

    iget-object v0, v0, LU2/l;->d:LU2/m;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_7

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_11
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, LU2/m;->e:Ljava/lang/Object;

    check-cast p2, LE2/w;

    iget-object p2, p2, LE2/w;->d:Ljava/lang/Object;

    check-cast p2, LQ2/X;

    if-eqz p2, :cond_12

    new-instance v2, LJ/V;

    const-string v4, "Child of the scoped flow was cancelled"

    const/4 v5, 0x1

    invoke-direct {v2, v4, v5}, LJ/V;-><init>(Ljava/lang/String;I)V

    invoke-interface {p2, v2}, LQ2/X;->b(Ljava/util/concurrent/CancellationException;)V

    iput-object p0, v0, LU2/l;->d:LU2/m;

    iput-object p1, v0, LU2/l;->e:Ljava/lang/Object;

    iput v3, v0, LU2/l;->h:I

    invoke-interface {p2, v0}, LQ2/X;->B(Lw2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_12

    goto :goto_8

    :cond_12
    move-object v0, p0

    :goto_7
    iget-object p2, v0, LU2/m;->e:Ljava/lang/Object;

    check-cast p2, LE2/w;

    sget-object v1, LQ2/x;->g:LQ2/x;

    new-instance v2, LU2/k;

    iget-object v4, v0, LU2/m;->h:Ljava/lang/Object;

    check-cast v4, LT2/g;

    iget-object v5, v0, LU2/m;->g:Ljava/lang/Object;

    check-cast v5, LU2/o;

    const/4 v6, 0x0

    invoke-direct {v2, v5, v4, p1, v6}, LU2/k;-><init>(LU2/o;LT2/g;Ljava/lang/Object;Lu2/d;)V

    iget-object p1, v0, LU2/m;->f:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    invoke-static {p1, v6, v1, v2, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1

    iput-object p1, p2, LE2/w;->d:Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_8
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
