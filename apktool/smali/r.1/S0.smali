.class public final Lr/S0;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:LE2/w;

.field public h:J

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LQ2/w;

.field public final synthetic l:LD2/f;

.field public final synthetic m:LD2/c;

.field public final synthetic n:LD2/c;

.field public final synthetic o:LD2/c;

.field public final synthetic p:Lr/W;


# direct methods
.method public constructor <init>(LQ2/w;LD2/f;LD2/c;LD2/c;LD2/c;Lr/W;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/S0;->k:LQ2/w;

    iput-object p2, p0, Lr/S0;->l:LD2/f;

    iput-object p3, p0, Lr/S0;->m:LD2/c;

    iput-object p4, p0, Lr/S0;->n:LD2/c;

    iput-object p5, p0, Lr/S0;->o:LD2/c;

    iput-object p6, p0, Lr/S0;->p:Lr/W;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 9

    new-instance v8, Lr/S0;

    iget-object v5, p0, Lr/S0;->o:LD2/c;

    iget-object v6, p0, Lr/S0;->p:Lr/W;

    iget-object v1, p0, Lr/S0;->k:LQ2/w;

    iget-object v2, p0, Lr/S0;->l:LD2/f;

    iget-object v3, p0, Lr/S0;->m:LD2/c;

    iget-object v4, p0, Lr/S0;->n:LD2/c;

    move-object v0, v8

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lr/S0;-><init>(LQ2/w;LD2/f;LD2/c;LD2/c;LD2/c;Lr/W;Lu2/d;)V

    iput-object p1, v8, Lr/S0;->j:Ljava/lang/Object;

    return-object v8
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/S0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/S0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/S0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/S0;->i:I

    iget-object v10, v0, Lr/S0;->p:Lr/W;

    iget-object v11, v0, Lr/S0;->k:LQ2/w;

    const/4 v12, 0x3

    const/4 v13, 0x0

    iget-object v3, v0, Lr/S0;->l:LD2/f;

    iget-object v14, v0, Lr/S0;->o:LD2/c;

    iget-object v15, v0, Lr/S0;->m:LD2/c;

    packed-switch v2, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v20, v11

    move-object v2, v13

    goto/16 :goto_9

    :pswitch_1
    iget-object v2, v0, Lr/S0;->f:Ljava/lang/Object;

    check-cast v2, Lo0/s;

    iget-object v3, v0, Lr/S0;->e:Ljava/lang/Object;

    check-cast v3, LE2/w;

    iget-object v4, v0, Lr/S0;->j:Ljava/lang/Object;

    check-cast v4, Lo0/A;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch Lo0/k; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_a

    :catch_0
    move-object/from16 v20, v11

    move-object/from16 v18, v14

    move-object/from16 v19, v15

    goto/16 :goto_8

    :pswitch_2
    iget-wide v4, v0, Lr/S0;->h:J

    iget-object v2, v0, Lr/S0;->e:Ljava/lang/Object;

    check-cast v2, LE2/w;

    iget-object v6, v0, Lr/S0;->j:Ljava/lang/Object;

    check-cast v6, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object v9, v2

    move-object v8, v6

    move-object/from16 v2, p1

    move-wide v6, v4

    goto/16 :goto_6

    :pswitch_3
    iget-wide v4, v0, Lr/S0;->h:J

    iget-object v2, v0, Lr/S0;->e:Ljava/lang/Object;

    check-cast v2, LE2/w;

    iget-object v6, v0, Lr/S0;->j:Ljava/lang/Object;

    check-cast v6, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_4
    iget-wide v4, v0, Lr/S0;->h:J

    iget-object v2, v0, Lr/S0;->g:LE2/w;

    iget-object v6, v0, Lr/S0;->f:Ljava/lang/Object;

    check-cast v6, LE2/w;

    iget-object v7, v0, Lr/S0;->e:Ljava/lang/Object;

    check-cast v7, Lo0/s;

    iget-object v8, v0, Lr/S0;->j:Ljava/lang/Object;

    check-cast v8, Lo0/A;

    :try_start_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_1
    .catch Lo0/k; {:try_start_1 .. :try_end_1} :catch_1

    move-object v9, v8

    move-object v8, v7

    move-object v7, v6

    move-object/from16 v6, p1

    goto/16 :goto_2

    :catch_1
    move-object v2, v6

    :catch_2
    move-object v6, v8

    goto/16 :goto_3

    :pswitch_5
    iget-object v2, v0, Lr/S0;->j:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v4, p1

    :cond_0
    move-object v8, v2

    goto :goto_0

    :pswitch_6
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v0, Lr/S0;->j:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    iput-object v2, v0, Lr/S0;->j:Ljava/lang/Object;

    const/4 v4, 0x1

    iput v4, v0, Lr/S0;->i:I

    invoke-static {v2, v0, v12}, Lr/V0;->c(Lo0/A;Lw2/h;I)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_0

    return-object v1

    :goto_0
    move-object v7, v4

    check-cast v7, Lo0/s;

    invoke-virtual {v7}, Lo0/s;->a()V

    new-instance v2, Lr/H0;

    invoke-direct {v2, v10, v13}, Lr/H0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v11, v13, v13, v2, v12}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    sget-object v2, Lr/V0;->a:Lr/O;

    if-eq v3, v2, :cond_1

    new-instance v2, Lr/I0;

    invoke-direct {v2, v3, v10, v7, v13}, Lr/I0;-><init>(LD2/f;Lr/W;Lo0/s;Lu2/d;)V

    invoke-static {v11, v13, v13, v2, v12}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_1
    if-eqz v15, :cond_2

    invoke-virtual {v8}, Lo0/A;->j()Lv0/N0;

    move-result-object v2

    invoke-interface {v2}, Lv0/N0;->c()J

    move-result-wide v4

    goto :goto_1

    :cond_2
    const-wide v4, 0x3fffffffffffffffL    # 1.9999999999999998

    :goto_1
    new-instance v2, LE2/w;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    :try_start_2
    new-instance v6, Lr/J0;

    const/4 v9, 0x2

    invoke-direct {v6, v9, v13}, Lw2/h;-><init>(ILu2/d;)V

    iput-object v8, v0, Lr/S0;->j:Ljava/lang/Object;

    iput-object v7, v0, Lr/S0;->e:Ljava/lang/Object;

    iput-object v2, v0, Lr/S0;->f:Ljava/lang/Object;

    iput-object v2, v0, Lr/S0;->g:LE2/w;

    iput-wide v4, v0, Lr/S0;->h:J

    iput v9, v0, Lr/S0;->i:I

    invoke-virtual {v8, v4, v5, v6, v0}, Lo0/A;->k(JLD2/e;Lw2/a;)Ljava/lang/Object;

    move-result-object v6
    :try_end_2
    .catch Lo0/k; {:try_start_2 .. :try_end_2} :catch_2

    if-ne v6, v1, :cond_3

    return-object v1

    :cond_3
    move-object v9, v8

    move-object v8, v7

    move-object v7, v2

    :goto_2
    :try_start_3
    iput-object v6, v2, LE2/w;->d:Ljava/lang/Object;

    iget-object v2, v7, LE2/w;->d:Ljava/lang/Object;

    if-nez v2, :cond_4

    new-instance v2, Lr/K0;

    invoke-direct {v2, v10, v13}, Lr/K0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v11, v13, v13, v2, v12}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_5

    :catch_3
    move-object v2, v7

    move-object v7, v8

    move-object v6, v9

    goto :goto_3

    :cond_4
    check-cast v2, Lo0/s;

    invoke-virtual {v2}, Lo0/s;->a()V

    new-instance v2, Lr/L0;

    invoke-direct {v2, v10, v13}, Lr/L0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v11, v13, v13, v2, v12}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;
    :try_end_3
    .catch Lo0/k; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_5

    :goto_3
    if-eqz v15, :cond_5

    iget-wide v7, v7, Lo0/s;->c:J

    new-instance v9, Lb0/c;

    invoke-direct {v9, v7, v8}, Lb0/c;-><init>(J)V

    invoke-interface {v15, v9}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    iput-object v6, v0, Lr/S0;->j:Ljava/lang/Object;

    iput-object v2, v0, Lr/S0;->e:Ljava/lang/Object;

    iput-object v13, v0, Lr/S0;->f:Ljava/lang/Object;

    iput-object v13, v0, Lr/S0;->g:LE2/w;

    iput-wide v4, v0, Lr/S0;->h:J

    iput v12, v0, Lr/S0;->i:I

    invoke-static {v6, v0}, Lr/V0;->a(Lo0/A;Lw2/a;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v1, :cond_6

    return-object v1

    :cond_6
    :goto_4
    new-instance v7, Lr/M0;

    invoke-direct {v7, v10, v13}, Lr/M0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v11, v13, v13, v7, v12}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-object v7, v2

    move-object v9, v6

    :goto_5
    iget-object v2, v7, LE2/w;->d:Ljava/lang/Object;

    if-eqz v2, :cond_e

    iget-object v6, v0, Lr/S0;->n:LD2/c;

    if-nez v6, :cond_7

    if-eqz v14, :cond_e

    check-cast v2, Lo0/s;

    new-instance v1, Lb0/c;

    iget-wide v2, v2, Lo0/s;->c:J

    invoke-direct {v1, v2, v3}, Lb0/c;-><init>(J)V

    invoke-interface {v14, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_a

    :cond_7
    check-cast v2, Lo0/s;

    iput-object v9, v0, Lr/S0;->j:Ljava/lang/Object;

    iput-object v7, v0, Lr/S0;->e:Ljava/lang/Object;

    iput-object v13, v0, Lr/S0;->f:Ljava/lang/Object;

    iput-object v13, v0, Lr/S0;->g:LE2/w;

    iput-wide v4, v0, Lr/S0;->h:J

    const/4 v6, 0x4

    iput v6, v0, Lr/S0;->i:I

    sget-object v6, Lr/V0;->a:Lr/O;

    invoke-virtual {v9}, Lo0/A;->j()Lv0/N0;

    move-result-object v6

    move-wide/from16 v16, v4

    invoke-interface {v6}, Lv0/N0;->b()J

    move-result-wide v4

    new-instance v6, Lr/y0;

    invoke-direct {v6, v2, v13}, Lr/y0;-><init>(Lo0/s;Lu2/d;)V

    invoke-virtual {v9, v4, v5, v6, v0}, Lo0/A;->l(JLr/y0;Lw2/a;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_8

    return-object v1

    :cond_8
    move-object v8, v9

    move-object v9, v7

    move-wide/from16 v6, v16

    :goto_6
    check-cast v2, Lo0/s;

    if-nez v2, :cond_9

    if-eqz v14, :cond_e

    iget-object v1, v9, LE2/w;->d:Ljava/lang/Object;

    check-cast v1, Lo0/s;

    iget-wide v1, v1, Lo0/s;->c:J

    new-instance v3, Lb0/c;

    invoke-direct {v3, v1, v2}, Lb0/c;-><init>(J)V

    invoke-interface {v14, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_a

    :cond_9
    new-instance v4, Lr/N0;

    invoke-direct {v4, v10, v13}, Lr/N0;-><init>(Lr/W;Lu2/d;)V

    invoke-static {v11, v13, v13, v4, v12}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    sget-object v4, Lr/V0;->a:Lr/O;

    if-eq v3, v4, :cond_a

    new-instance v4, Lr/O0;

    invoke-direct {v4, v3, v10, v2, v13}, Lr/O0;-><init>(LD2/f;Lr/W;Lo0/s;Lu2/d;)V

    invoke-static {v11, v13, v13, v4, v12}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_a
    :try_start_4
    new-instance v5, Lr/R0;

    iget-object v4, v0, Lr/S0;->k:LQ2/w;

    iget-object v3, v0, Lr/S0;->n:LD2/c;

    iget-object v12, v0, Lr/S0;->o:LD2/c;
    :try_end_4
    .catch Lo0/k; {:try_start_4 .. :try_end_4} :catch_5

    const/16 v17, 0x0

    move-object/from16 v18, v3

    move-object v3, v5

    move-object v13, v5

    move-object/from16 v5, v18

    move-object/from16 v18, v14

    move-object/from16 v19, v15

    move-wide v14, v6

    move-object v6, v12

    move-object v7, v9

    move-object v12, v8

    move-object v8, v10

    move-object/from16 v20, v11

    move-object v11, v9

    move-object/from16 v9, v17

    :try_start_5
    invoke-direct/range {v3 .. v9}, Lr/R0;-><init>(LQ2/w;LD2/c;LD2/c;LE2/w;Lr/W;Lu2/d;)V

    iput-object v12, v0, Lr/S0;->j:Ljava/lang/Object;

    iput-object v11, v0, Lr/S0;->e:Ljava/lang/Object;

    iput-object v2, v0, Lr/S0;->f:Ljava/lang/Object;

    const/4 v3, 0x5

    iput v3, v0, Lr/S0;->i:I

    invoke-virtual {v12, v14, v15, v13, v0}, Lo0/A;->k(JLD2/e;Lw2/a;)Ljava/lang/Object;

    move-result-object v2
    :try_end_5
    .catch Lo0/k; {:try_start_5 .. :try_end_5} :catch_4

    if-ne v2, v1, :cond_e

    return-object v1

    :catch_4
    :goto_7
    move-object v3, v11

    move-object v4, v12

    goto :goto_8

    :catch_5
    move-object v12, v8

    move-object/from16 v20, v11

    move-object/from16 v18, v14

    move-object/from16 v19, v15

    move-object v11, v9

    goto :goto_7

    :goto_8
    if-eqz v18, :cond_b

    iget-object v3, v3, LE2/w;->d:Ljava/lang/Object;

    check-cast v3, Lo0/s;

    iget-wide v5, v3, Lo0/s;->c:J

    new-instance v3, Lb0/c;

    invoke-direct {v3, v5, v6}, Lb0/c;-><init>(J)V

    move-object/from16 v5, v18

    invoke-interface {v5, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    if-eqz v19, :cond_c

    iget-wide v2, v2, Lo0/s;->c:J

    new-instance v5, Lb0/c;

    invoke-direct {v5, v2, v3}, Lb0/c;-><init>(J)V

    move-object/from16 v2, v19

    invoke-interface {v2, v5}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_c
    const/4 v2, 0x0

    iput-object v2, v0, Lr/S0;->j:Ljava/lang/Object;

    iput-object v2, v0, Lr/S0;->e:Ljava/lang/Object;

    iput-object v2, v0, Lr/S0;->f:Ljava/lang/Object;

    const/4 v3, 0x6

    iput v3, v0, Lr/S0;->i:I

    invoke-static {v4, v0}, Lr/V0;->a(Lo0/A;Lw2/a;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v1, :cond_d

    return-object v1

    :cond_d
    :goto_9
    new-instance v1, Lr/G0;

    invoke-direct {v1, v10, v2}, Lr/G0;-><init>(Lr/W;Lu2/d;)V

    move-object/from16 v3, v20

    const/4 v4, 0x3

    invoke-static {v3, v2, v2, v1, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_e
    :goto_a
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
