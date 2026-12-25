.class public final LC/f0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LC/f0;->e:I

    iput-object p2, p0, LC/f0;->f:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    const-wide/16 v1, 0x0

    sget-object v3, Lr2/u;->d:Lr2/u;

    const-wide v4, 0xffffffffL

    const/16 v6, 0x20

    const/4 v7, 0x4

    const/4 v8, 0x1

    sget-object v9, LJ/l;->a:LJ/W;

    const/4 v10, 0x0

    iget-object v11, v0, LC/f0;->f:Ljava/lang/Object;

    iget v12, v0, LC/f0;->e:I

    packed-switch v12, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LV/q;

    move-object/from16 v1, p2

    check-cast v1, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    const v2, 0x5e56a525

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    sget-object v2, Lv0/f0;->f:LJ/Y0;

    invoke-virtual {v1, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP0/b;

    sget-object v3, Lv0/f0;->i:LJ/Y0;

    invoke-virtual {v1, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LI0/k;

    sget-object v4, Lv0/f0;->l:LJ/Y0;

    invoke-virtual {v1, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LP0/k;

    check-cast v11, LD0/J;

    invoke-virtual {v1, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v1, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_0

    if-ne v6, v9, :cond_1

    :cond_0
    invoke-static {v11, v4}, Lp3/d;->O(LD0/J;LP0/k;)LD0/J;

    move-result-object v6

    invoke-virtual {v1, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v6, LD0/J;

    invoke-virtual {v1, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v1, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v5, v12

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v5, :cond_2

    if-ne v12, v9, :cond_6

    :cond_2
    iget-object v5, v6, LD0/J;->a:LD0/B;

    iget-object v12, v5, LD0/B;->f:LI0/l;

    iget-object v13, v5, LD0/B;->c:LI0/y;

    if-nez v13, :cond_3

    sget-object v13, LI0/y;->h:LI0/y;

    :cond_3
    iget-object v14, v5, LD0/B;->d:LI0/s;

    if-eqz v14, :cond_4

    iget v14, v14, LI0/s;->a:I

    goto :goto_0

    :cond_4
    move v14, v10

    :goto_0
    iget-object v5, v5, LD0/B;->e:LI0/t;

    if-eqz v5, :cond_5

    iget v8, v5, LI0/t;->a:I

    :cond_5
    move-object v5, v3

    check-cast v5, LI0/m;

    invoke-virtual {v5, v12, v13, v14, v8}, LI0/m;->b(LI0/l;LI0/y;II)LI0/M;

    move-result-object v12

    invoke-virtual {v1, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    check-cast v12, LJ/X0;

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v9, :cond_7

    new-instance v5, Ly/C0;

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v8

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v4, v5, Ly/C0;->a:LP0/k;

    iput-object v2, v5, Ly/C0;->b:LP0/b;

    iput-object v3, v5, Ly/C0;->c:LI0/k;

    iput-object v11, v5, Ly/C0;->d:LD0/J;

    iput-object v8, v5, Ly/C0;->e:Ljava/lang/Object;

    invoke-static {v11, v2, v3}, Ly/q0;->b(LD0/J;LP0/b;LI0/k;)J

    move-result-wide v13

    iput-wide v13, v5, Ly/C0;->f:J

    invoke-virtual {v1, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    check-cast v5, Ly/C0;

    invoke-interface {v12}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v8

    iget-object v11, v5, Ly/C0;->a:LP0/k;

    if-ne v4, v11, :cond_8

    iget-object v11, v5, Ly/C0;->b:LP0/b;

    invoke-static {v2, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_8

    iget-object v11, v5, Ly/C0;->c:LI0/k;

    invoke-static {v3, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_8

    iget-object v11, v5, Ly/C0;->d:LD0/J;

    invoke-static {v6, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_8

    iget-object v11, v5, Ly/C0;->e:Ljava/lang/Object;

    invoke-static {v8, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_9

    :cond_8
    iput-object v4, v5, Ly/C0;->a:LP0/k;

    iput-object v2, v5, Ly/C0;->b:LP0/b;

    iput-object v3, v5, Ly/C0;->c:LI0/k;

    iput-object v6, v5, Ly/C0;->d:LD0/J;

    iput-object v8, v5, Ly/C0;->e:Ljava/lang/Object;

    invoke-static {v6, v2, v3}, Ly/q0;->b(LD0/J;LP0/b;LI0/k;)J

    move-result-wide v2

    iput-wide v2, v5, Ly/C0;->f:J

    :cond_9
    sget-object v2, LV/n;->a:LV/n;

    invoke-virtual {v1, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_a

    if-ne v4, v9, :cond_b

    :cond_a
    new-instance v4, LC/f0;

    invoke-direct {v4, v7, v5}, LC/f0;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v1, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v4, LD2/f;

    invoke-static {v2, v4}, Landroidx/compose/ui/layout/a;->a(LV/q;LD2/f;)LV/q;

    move-result-object v2

    invoke-virtual {v1, v10}, LJ/p;->q(Z)V

    return-object v2

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, Ls0/J;

    move-object/from16 v2, p2

    check-cast v2, Ls0/G;

    move-object/from16 v7, p3

    check-cast v7, LP0/a;

    iget-wide v12, v7, LP0/a;->a:J

    check-cast v11, Ly/C0;

    iget-wide v7, v11, Ly/C0;->f:J

    shr-long v9, v7, v6

    long-to-int v6, v9

    invoke-static {v12, v13}, LP0/a;->j(J)I

    move-result v9

    invoke-static {v12, v13}, LP0/a;->h(J)I

    move-result v10

    invoke-static {v6, v9, v10}, LE1/b;->C(III)I

    move-result v14

    and-long/2addr v4, v7

    long-to-int v4, v4

    invoke-static {v12, v13}, LP0/a;->i(J)I

    move-result v5

    invoke-static {v12, v13}, LP0/a;->g(J)I

    move-result v6

    invoke-static {v4, v5, v6}, LE1/b;->C(III)I

    move-result v16

    const/16 v17, 0x0

    const/16 v18, 0xa

    const/4 v15, 0x0

    invoke-static/range {v12 .. v18}, LP0/a;->a(JIIIII)J

    move-result-wide v4

    invoke-interface {v2, v4, v5}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v2

    iget v4, v2, Ls0/Q;->d:I

    iget v5, v2, Ls0/Q;->e:I

    new-instance v6, LB/h;

    const/16 v7, 0xd

    invoke-direct {v6, v2, v7}, LB/h;-><init>(Ls0/Q;I)V

    invoke-interface {v1, v4, v5, v3, v6}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v1

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LV/q;

    move-object/from16 v1, p2

    check-cast v1, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    const v2, -0x5461a65a

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    check-cast v11, Lt/a;

    invoke-virtual {v1, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_c

    if-ne v3, v9, :cond_d

    :cond_c
    new-instance v3, Lt/T;

    invoke-direct {v3, v11}, Lt/T;-><init>(Lt/a;)V

    invoke-virtual {v1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    check-cast v3, Lt/T;

    invoke-virtual {v1, v10}, LJ/p;->q(Z)V

    return-object v3

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, Lo0/s;

    move-object/from16 v1, p2

    check-cast v1, Lo0/s;

    move-object/from16 v2, p3

    check-cast v2, Lb0/c;

    iget-wide v2, v2, Lb0/c;->a:J

    iget-wide v1, v1, Lo0/s;->c:J

    new-instance v3, Lb0/c;

    invoke-direct {v3, v1, v2}, Lb0/c;-><init>(J)V

    check-cast v11, LD2/c;

    invoke-interface {v11, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_3
    move-object/from16 v8, p1

    check-cast v8, Ls0/J;

    move-object/from16 v9, p2

    check-cast v9, Ls0/G;

    move-object/from16 v10, p3

    check-cast v10, LP0/a;

    iget-wide v12, v10, LP0/a;->a:J

    invoke-interface {v9, v12, v13}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v9

    invoke-interface {v8}, Ls0/o;->w()Z

    move-result v10

    if-eqz v10, :cond_e

    check-cast v11, Lo/h0;

    iget-object v10, v11, Lo/h0;->d:LJ/j0;

    invoke-virtual {v10}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-nez v10, :cond_e

    goto :goto_1

    :cond_e
    iget v1, v9, Ls0/Q;->d:I

    iget v2, v9, Ls0/Q;->e:I

    invoke-static {v1, v2}, Lp3/d;->f(II)J

    move-result-wide v1

    :goto_1
    shr-long v10, v1, v6

    long-to-int v6, v10

    and-long/2addr v1, v4

    long-to-int v1, v1

    new-instance v2, LB/h;

    invoke-direct {v2, v9, v7}, LB/h;-><init>(Ls0/Q;I)V

    invoke-interface {v8, v6, v1, v3, v2}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v1

    return-object v1

    :pswitch_4
    move-object/from16 v3, p1

    check-cast v3, LV/q;

    move-object/from16 v4, p2

    check-cast v4, LJ/p;

    move-object/from16 v5, p3

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    const v5, 0x760d4197

    invoke-virtual {v4, v5}, LJ/p;->V(I)V

    sget-object v5, Lv0/f0;->f:LJ/Y0;

    invoke-virtual {v4, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LP0/b;

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v9, :cond_f

    new-instance v6, LP0/j;

    invoke-direct {v6, v1, v2}, LP0/j;-><init>(J)V

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {v6, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v6

    invoke-virtual {v4, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    check-cast v6, LJ/c0;

    check-cast v11, LC/X;

    invoke-virtual {v4, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_10

    if-ne v2, v9, :cond_11

    :cond_10
    new-instance v2, LC/c0;

    invoke-direct {v2, v11, v6, v10}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v4, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    check-cast v2, LD2/a;

    invoke-virtual {v4, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v1, :cond_12

    if-ne v7, v9, :cond_13

    :cond_12
    new-instance v7, LC/e0;

    invoke-direct {v7, v5, v6, v8}, LC/e0;-><init>(LP0/b;LJ/c0;I)V

    invoke-virtual {v4, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    check-cast v7, LD2/c;

    sget-object v1, LC/L;->a:Lo/o;

    new-instance v1, LC/H;

    invoke-direct {v1, v2, v7, v10}, LC/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v3, v1}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v1

    invoke-virtual {v4, v10}, LJ/p;->q(Z)V

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
