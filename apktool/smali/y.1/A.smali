.class public final Ly/A;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ly/b0;


# direct methods
.method public synthetic constructor <init>(Ly/b0;I)V
    .locals 0

    .line 1
    iput p2, p0, Ly/A;->e:I

    iput-object p1, p0, Ly/A;->f:Ly/b0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ly/b0;LB0/i;)V
    .locals 0

    const/4 p2, 0x3

    iput p2, p0, Ly/A;->e:I

    .line 2
    iput-object p1, p0, Ly/A;->f:Ly/b0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    const/4 v0, 0x4

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x1

    sget-object v5, Lq2/y;->a:Lq2/y;

    iget-object v6, p0, Ly/A;->f:Ly/b0;

    iget v7, p0, Ly/A;->e:I

    packed-switch v7, :pswitch_data_0

    check-cast p1, LJ0/w;

    iget-object v0, p1, LJ0/w;->a:LD0/g;

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    iget-object v1, v6, Ly/b0;->j:LD0/g;

    if-eqz v1, :cond_0

    iget-object v1, v1, LD0/g;->a:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Ly/P;->d:Ly/P;

    iget-object v1, v6, Ly/b0;->k:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_1
    sget-wide v0, LD0/I;->b:J

    invoke-virtual {v6, v0, v1}, Ly/b0;->f(J)V

    invoke-virtual {v6, v0, v1}, Ly/b0;->e(J)V

    iget-object v0, v6, Ly/b0;->s:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v6, Ly/b0;->b:LJ/s0;

    iget-object v0, p1, LJ/s0;->b:LJ/u;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1, v3}, LJ/u;->p(LJ/s0;Ljava/lang/Object;)I

    :cond_2
    return-object v5

    :pswitch_0
    check-cast p1, LJ0/l;

    iget p1, p1, LJ0/l;->a:I

    iget-object v6, v6, Ly/b0;->r:Ly/Y;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v7, 0x7

    invoke-static {p1, v7}, LJ0/l;->a(II)Z

    move-result v8

    const/4 v9, 0x5

    const/4 v10, 0x6

    if-eqz v8, :cond_3

    invoke-virtual {v6}, Ly/Y;->a()Ly/Z;

    move-result-object v0

    iget-object v0, v0, Ly/Z;->a:LD2/c;

    goto :goto_2

    :cond_3
    invoke-static {p1, v1}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-virtual {v6}, Ly/Y;->a()Ly/Z;

    move-result-object v0

    iget-object v0, v0, Ly/Z;->b:LD2/c;

    goto :goto_2

    :cond_4
    invoke-static {p1, v10}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_5

    invoke-virtual {v6}, Ly/Y;->a()Ly/Z;

    move-result-object v0

    iget-object v0, v0, Ly/Z;->c:LD2/c;

    goto :goto_2

    :cond_5
    invoke-static {p1, v9}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-virtual {v6}, Ly/Y;->a()Ly/Z;

    move-result-object v0

    iget-object v0, v0, Ly/Z;->d:LD2/c;

    goto :goto_2

    :cond_6
    const/4 v8, 0x3

    invoke-static {p1, v8}, LJ0/l;->a(II)Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-virtual {v6}, Ly/Y;->a()Ly/Z;

    move-result-object v0

    iget-object v0, v0, Ly/Z;->e:LD2/c;

    goto :goto_2

    :cond_7
    invoke-static {p1, v0}, LJ0/l;->a(II)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {v6}, Ly/Y;->a()Ly/Z;

    move-result-object v0

    iget-object v0, v0, Ly/Z;->f:LD2/c;

    goto :goto_2

    :cond_8
    invoke-static {p1, v4}, LJ0/l;->a(II)Z

    move-result v0

    if-eqz v0, :cond_9

    move v0, v4

    goto :goto_1

    :cond_9
    invoke-static {p1, v2}, LJ0/l;->a(II)Z

    move-result v0

    :goto_1
    if-eqz v0, :cond_10

    move-object v0, v3

    :goto_2
    if-eqz v0, :cond_a

    invoke-interface {v0, v6}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v0, v5

    goto :goto_3

    :cond_a
    move-object v0, v3

    :goto_3
    if-nez v0, :cond_f

    invoke-static {p1, v10}, LJ0/l;->a(II)Z

    move-result v0

    const-string v2, "focusManager"

    if-eqz v0, :cond_c

    iget-object p1, v6, Ly/Y;->c:La0/h;

    if-eqz p1, :cond_b

    check-cast p1, Landroidx/compose/ui/focus/b;

    invoke-virtual {p1, v4}, Landroidx/compose/ui/focus/b;->d(I)Z

    goto :goto_4

    :cond_b
    invoke-static {v2}, LE2/l;->i(Ljava/lang/String;)V

    throw v3

    :cond_c
    invoke-static {p1, v9}, LJ0/l;->a(II)Z

    move-result v0

    if-eqz v0, :cond_e

    iget-object p1, v6, Ly/Y;->c:La0/h;

    if-eqz p1, :cond_d

    check-cast p1, Landroidx/compose/ui/focus/b;

    invoke-virtual {p1, v1}, Landroidx/compose/ui/focus/b;->d(I)Z

    goto :goto_4

    :cond_d
    invoke-static {v2}, LE2/l;->i(Ljava/lang/String;)V

    throw v3

    :cond_e
    invoke-static {p1, v7}, LJ0/l;->a(II)Z

    move-result p1

    if-eqz p1, :cond_f

    iget-object p1, v6, Ly/Y;->a:Lv0/I0;

    if-eqz p1, :cond_f

    check-cast p1, Lv0/g0;

    invoke-virtual {p1}, Lv0/g0;->a()V

    :cond_f
    :goto_4
    return-object v5

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "invalid ImeAction"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    check-cast p1, LD0/g;

    iget-object v7, v6, Ly/b0;->e:LJ0/C;

    iget-object v8, v6, Ly/b0;->t:Ly/A;

    if-eqz v7, :cond_11

    new-instance v9, LJ0/f;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    new-instance v10, LJ0/a;

    invoke-direct {v10, p1, v4}, LJ0/a;-><init>(LD0/g;I)V

    new-array v1, v1, [LJ0/i;

    aput-object v9, v1, v2

    aput-object v10, v1, v4

    invoke-static {v1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iget-object v2, v6, Ly/b0;->d:LA/A;

    invoke-virtual {v2, v1}, LA/A;->s(Ljava/util/List;)LJ0/w;

    move-result-object v1

    invoke-virtual {v7, v3, v1}, LJ0/C;->a(LJ0/w;LJ0/w;)V

    invoke-virtual {v8, v1}, Ly/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v3, v5

    :cond_11
    if-nez v3, :cond_12

    new-instance v1, LJ0/w;

    iget-object p1, p1, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    invoke-static {v2, v2}, Lm0/d;->p(II)J

    move-result-wide v2

    invoke-direct {v1, p1, v0, v2, v3}, LJ0/w;-><init>(Ljava/lang/String;IJ)V

    invoke-virtual {v8, v1}, Ly/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_12
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :pswitch_2
    check-cast p1, Ljava/util/List;

    invoke-virtual {v6}, Ly/b0;->d()Ly/D0;

    move-result-object v0

    if-eqz v0, :cond_13

    invoke-virtual {v6}, Ly/b0;->d()Ly/D0;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v0, v0, Ly/D0;->a:LD0/G;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move v2, v4

    :cond_13
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    iget-object v0, v6, Ly/b0;->q:LJ/j0;

    invoke-virtual {v0, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-object v5

    :pswitch_4
    check-cast p1, Ls0/r;

    invoke-virtual {v6}, Ly/b0;->d()Ly/D0;

    move-result-object v0

    if-nez v0, :cond_14

    goto :goto_5

    :cond_14
    iput-object p1, v0, Ly/D0;->c:Ls0/r;

    :goto_5
    return-object v5

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
