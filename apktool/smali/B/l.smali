.class public final LB/l;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LB/m;


# direct methods
.method public synthetic constructor <init>(LB/m;I)V
    .locals 0

    iput p2, p0, LB/l;->e:I

    iput-object p1, p0, LB/l;->f:LB/m;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 31

    move-object/from16 v0, p0

    iget v1, v0, LB/l;->e:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v2, v0, LB/l;->f:LB/m;

    iget-object v3, v2, LB/m;->B:LB/k;

    if-nez v3, :cond_0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_0

    :cond_0
    iput-boolean v1, v3, LB/k;->c:Z

    invoke-static {v2}, Lu0/f;->p(Lu0/m0;)V

    invoke-static {v2}, Lu0/f;->o(Lu0/w;)V

    invoke-static {v2}, Lu0/f;->n(Lu0/o;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_0
    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LD0/g;

    iget-object v3, v1, LD0/g;->a:Ljava/lang/String;

    iget-object v1, v0, LB/l;->f:LB/m;

    iget-object v2, v1, LB/m;->B:LB/k;

    if-eqz v2, :cond_2

    iget-object v4, v2, LB/k;->b:Ljava/lang/String;

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    iput-object v3, v2, LB/k;->b:Ljava/lang/String;

    iget-object v2, v2, LB/k;->d:LB/e;

    const/4 v4, 0x0

    if-eqz v2, :cond_3

    iget-object v5, v1, LB/m;->r:LD0/J;

    iget-object v6, v1, LB/m;->s:LI0/k;

    iget v7, v1, LB/m;->t:I

    iget-boolean v8, v1, LB/m;->u:Z

    iget v9, v1, LB/m;->v:I

    iget v10, v1, LB/m;->w:I

    iput-object v3, v2, LB/e;->a:Ljava/lang/String;

    iput-object v5, v2, LB/e;->b:LD0/J;

    iput-object v6, v2, LB/e;->c:LI0/k;

    iput v7, v2, LB/e;->d:I

    iput-boolean v8, v2, LB/e;->e:Z

    iput v9, v2, LB/e;->f:I

    iput v10, v2, LB/e;->g:I

    iput-object v4, v2, LB/e;->j:LD0/b;

    iput-object v4, v2, LB/e;->n:LD0/s;

    iput-object v4, v2, LB/e;->o:LP0/k;

    const/4 v3, -0x1

    iput v3, v2, LB/e;->q:I

    iput v3, v2, LB/e;->r:I

    const/4 v3, 0x0

    invoke-static {v3, v3, v3, v3}, Lp3/l;->B(IIII)J

    move-result-wide v4

    iput-wide v4, v2, LB/e;->p:J

    invoke-static {v3, v3}, Lp3/d;->f(II)J

    move-result-wide v4

    iput-wide v4, v2, LB/e;->l:J

    iput-boolean v3, v2, LB/e;->k:Z

    sget-object v4, Lq2/y;->a:Lq2/y;

    goto :goto_1

    :cond_2
    new-instance v10, LB/k;

    iget-object v2, v1, LB/m;->q:Ljava/lang/String;

    invoke-direct {v10, v2, v3}, LB/k;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v11, LB/e;

    iget-object v4, v1, LB/m;->r:LD0/J;

    iget-object v5, v1, LB/m;->s:LI0/k;

    iget v6, v1, LB/m;->t:I

    iget-boolean v7, v1, LB/m;->u:Z

    iget v8, v1, LB/m;->v:I

    iget v9, v1, LB/m;->w:I

    move-object v2, v11

    invoke-direct/range {v2 .. v9}, LB/e;-><init>(Ljava/lang/String;LD0/J;LI0/k;IZII)V

    invoke-virtual {v1}, LB/m;->I0()LB/e;

    move-result-object v2

    iget-object v2, v2, LB/e;->i:LP0/b;

    invoke-virtual {v11, v2}, LB/e;->c(LP0/b;)V

    iput-object v11, v10, LB/k;->d:LB/e;

    iput-object v10, v1, LB/m;->B:LB/k;

    :cond_3
    :goto_1
    invoke-static {v1}, Lu0/f;->p(Lu0/m0;)V

    invoke-static {v1}, Lu0/f;->o(Lu0/w;)V

    invoke-static {v1}, Lu0/f;->n(Lu0/o;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Ljava/util/List;

    iget-object v2, v0, LB/l;->f:LB/m;

    invoke-virtual {v2}, LB/m;->I0()LB/e;

    move-result-object v3

    iget-object v4, v2, LB/m;->r:LD0/J;

    iget-object v2, v2, LB/m;->x:LA/G;

    if-eqz v2, :cond_4

    invoke-virtual {v2}, LA/G;->p()J

    move-result-wide v5

    goto :goto_2

    :cond_4
    sget-wide v5, Lc0/u;->h:J

    :goto_2
    const-wide/16 v16, 0x0

    const v18, 0xfffffe

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-static/range {v4 .. v18}, LD0/J;->e(LD0/J;JJLI0/y;LI0/s;LI0/l;JLO0/h;IJI)LD0/J;

    move-result-object v2

    iget-object v4, v3, LB/e;->o:LP0/k;

    const/4 v5, 0x0

    if-nez v4, :cond_5

    :goto_3
    move-object v10, v5

    goto/16 :goto_4

    :cond_5
    iget-object v6, v3, LB/e;->i:LP0/b;

    if-nez v6, :cond_6

    goto :goto_3

    :cond_6
    new-instance v7, LD0/g;

    iget-object v8, v3, LB/e;->a:Ljava/lang/String;

    const/4 v9, 0x6

    invoke-direct {v7, v8, v5, v9}, LD0/g;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    iget-object v8, v3, LB/e;->j:LD0/b;

    if-nez v8, :cond_7

    goto :goto_3

    :cond_7
    iget-object v8, v3, LB/e;->n:LD0/s;

    if-nez v8, :cond_8

    goto :goto_3

    :cond_8
    iget-wide v9, v3, LB/e;->p:J

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v15, 0xa

    invoke-static/range {v9 .. v15}, LP0/a;->a(JIIIII)J

    move-result-wide v8

    new-instance v10, LD0/G;

    new-instance v11, LD0/F;

    sget-object v12, Lr2/t;->d:Lr2/t;

    iget v13, v3, LB/e;->f:I

    iget-boolean v14, v3, LB/e;->e:Z

    iget v15, v3, LB/e;->d:I

    iget-object v5, v3, LB/e;->c:LI0/k;

    move-object/from16 v19, v11

    move-object/from16 v20, v7

    move-object/from16 v21, v2

    move-object/from16 v22, v12

    move/from16 v23, v13

    move/from16 v24, v14

    move/from16 v25, v15

    move-object/from16 v26, v6

    move-object/from16 v27, v4

    move-object/from16 v28, v5

    move-wide/from16 v29, v8

    invoke-direct/range {v19 .. v30}, LD0/F;-><init>(LD0/g;LD0/J;Ljava/util/List;IZILP0/b;LP0/k;LI0/k;J)V

    new-instance v4, LD0/n;

    new-instance v17, LD0/p;

    move-object/from16 v19, v17

    move-object/from16 v23, v6

    move-object/from16 v24, v5

    invoke-direct/range {v19 .. v24}, LD0/p;-><init>(LD0/g;LD0/J;Ljava/util/List;LP0/b;LI0/k;)V

    iget v2, v3, LB/e;->f:I

    iget v5, v3, LB/e;->d:I

    const/4 v6, 0x2

    invoke-static {v5, v6}, LG2/a;->r(II)Z

    move-result v21

    move-object/from16 v16, v4

    move-wide/from16 v18, v8

    move/from16 v20, v2

    invoke-direct/range {v16 .. v21}, LD0/n;-><init>(LD0/p;JIZ)V

    iget-wide v2, v3, LB/e;->l:J

    invoke-direct {v10, v11, v4, v2, v3}, LD0/G;-><init>(LD0/F;LD0/n;J)V

    :goto_4
    if-eqz v10, :cond_9

    invoke-interface {v1, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v5, v10

    goto :goto_5

    :cond_9
    const/4 v5, 0x0

    :goto_5
    if-eqz v5, :cond_a

    const/4 v1, 0x1

    goto :goto_6

    :cond_a
    const/4 v1, 0x0

    :goto_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
