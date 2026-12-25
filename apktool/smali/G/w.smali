.class public final LG/w;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LD2/e;


# direct methods
.method public synthetic constructor <init>(LD2/e;I)V
    .locals 0

    iput p2, p0, LG/w;->e:I

    iput-object p1, p0, LG/w;->f:LD2/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LG/w;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_2

    :cond_1
    :goto_0
    sget p2, LI/e;->e:F

    invoke-static {p2}, Landroidx/compose/foundation/layout/a;->e(F)LV/q;

    move-result-object p2

    sget-object v0, LV/b;->d:LV/i;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v0

    iget v2, p1, LJ/p;->P:I

    invoke-virtual {p1}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {p1, p2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object p2

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual {p1}, LJ/p;->Z()V

    iget-boolean v5, p1, LJ/p;->O:Z

    if-eqz v5, :cond_2

    invoke-virtual {p1, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, LJ/p;->i0()V

    :goto_1
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, p1, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, p1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v3, p1, LJ/p;->O:Z

    if-nez v3, :cond_3

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    :cond_3
    invoke-static {v2, p1, v2, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, p1, p2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LG/w;->f:LD2/e;

    invoke-interface {v0, p1, p2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LJ/p;->q(Z)V

    :goto_2
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_6

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_5

    :cond_6
    :goto_3
    sget p2, LI/e;->d:F

    invoke-static {p2}, Landroidx/compose/foundation/layout/a;->e(F)LV/q;

    move-result-object p2

    sget-object v0, LV/b;->d:LV/i;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v0

    iget v2, p1, LJ/p;->P:I

    invoke-virtual {p1}, LJ/p;->n()LJ/n0;

    move-result-object v3

    invoke-static {p1, p2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object p2

    sget-object v4, Lu0/k;->c:Lu0/j;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lu0/j;->b:Lu0/i;

    invoke-virtual {p1}, LJ/p;->Z()V

    iget-boolean v5, p1, LJ/p;->O:Z

    if-eqz v5, :cond_7

    invoke-virtual {p1, v4}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_7
    invoke-virtual {p1}, LJ/p;->i0()V

    :goto_4
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, p1, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->e:Lu0/h;

    invoke-static {v0, p1, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v0, Lu0/j;->g:Lu0/h;

    iget-boolean v3, p1, LJ/p;->O:Z

    if-nez v3, :cond_8

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    :cond_8
    invoke-static {v2, p1, v2, v0}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_9
    sget-object v0, Lu0/j;->d:Lu0/h;

    invoke-static {v0, p1, p2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object v0, p0, LG/w;->f:LD2/e;

    invoke-interface {v0, p1, p2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LJ/p;->q(Z)V

    :goto_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
