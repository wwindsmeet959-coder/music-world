.class public abstract Ly/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lq2/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lq2/i;

    sget-object v1, Lr2/t;->d:Lr2/t;

    invoke-direct {v0, v1, v1}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sput-object v0, Ly/h;->a:Lq2/i;

    return-void
.end method

.method public static final a(LD0/g;Ljava/util/List;LJ/p;I)V
    .locals 11

    const v0, -0x6af76057

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v0, v0, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_5

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, LJ/p;->Q()V

    goto/16 :goto_6

    :cond_5
    :goto_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_4
    if-ge v2, v0, :cond_9

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD0/e;

    iget-object v4, v3, LD0/e;->a:Ljava/lang/Object;

    check-cast v4, LD2/f;

    sget-object v5, Ly/g;->b:Ly/g;

    sget-object v6, LV/n;->a:LV/n;

    iget v7, p2, LJ/p;->P:I

    invoke-virtual {p2}, LJ/p;->n()LJ/n0;

    move-result-object v8

    invoke-static {p2, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v9, Lu0/k;->c:Lu0/j;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Lu0/j;->b:Lu0/i;

    invoke-virtual {p2}, LJ/p;->Z()V

    iget-boolean v10, p2, LJ/p;->O:Z

    if-eqz v10, :cond_6

    invoke-virtual {p2, v9}, LJ/p;->m(LD2/a;)V

    goto :goto_5

    :cond_6
    invoke-virtual {p2}, LJ/p;->i0()V

    :goto_5
    sget-object v9, Lu0/j;->f:Lu0/h;

    invoke-static {v9, p2, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, p2, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v8, p2, LJ/p;->O:Z

    if-nez v8, :cond_7

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v8, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_8

    :cond_7
    invoke-static {v7, p2, v7, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, p2, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget v5, v3, LD0/e;->b:I

    iget v3, v3, LD0/e;->c:I

    invoke-virtual {p0, v5, v3}, LD0/g;->c(II)LD0/g;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-object v3, v3, LD0/g;->a:Ljava/lang/String;

    invoke-interface {v4, v3, p2, v5}, LD2/f;->b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v3, 0x1

    invoke-virtual {p2, v3}, LJ/p;->q(Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_9
    :goto_6
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_a

    new-instance v0, LC/Q;

    const/16 v1, 0xb

    invoke-direct {v0, p3, v1, p0, p1}, LC/Q;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_a
    return-void
.end method
