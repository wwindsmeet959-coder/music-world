.class public final LB/g;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LB/i;


# direct methods
.method public synthetic constructor <init>(LB/i;I)V
    .locals 0

    iput p2, p0, LB/g;->e:I

    iput-object p1, p0, LB/g;->f:LB/i;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    move-object/from16 v0, p0

    iget v1, v0, LB/g;->e:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v2, v0, LB/g;->f:LB/i;

    iget-object v3, v2, LB/i;->F:LB/f;

    if-nez v3, :cond_0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_1

    :cond_0
    iget-object v4, v2, LB/i;->B:LD2/c;

    if-eqz v4, :cond_1

    invoke-interface {v4, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    iget-object v3, v2, LB/i;->F:LB/f;

    if-nez v3, :cond_2

    goto :goto_0

    :cond_2
    iput-boolean v1, v3, LB/f;->c:Z

    :goto_0
    invoke-static {v2}, Lu0/f;->p(Lu0/m0;)V

    invoke-static {v2}, Lu0/f;->o(Lu0/w;)V

    invoke-static {v2}, Lu0/f;->n(Lu0/o;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_1
    return-object v1

    :pswitch_0
    move-object/from16 v3, p1

    check-cast v3, LD0/g;

    iget-object v1, v0, LB/g;->f:LB/i;

    iget-object v2, v1, LB/i;->F:LB/f;

    if-eqz v2, :cond_4

    iget-object v4, v2, LB/f;->b:LD0/g;

    invoke-static {v3, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_2

    :cond_3
    iput-object v3, v2, LB/f;->b:LD0/g;

    iget-object v2, v2, LB/f;->d:LB/d;

    const/4 v4, 0x0

    if-eqz v2, :cond_5

    iget-object v5, v1, LB/i;->r:LD0/J;

    iget-object v6, v1, LB/i;->s:LI0/k;

    iget v7, v1, LB/i;->u:I

    iget-boolean v8, v1, LB/i;->v:Z

    iget v9, v1, LB/i;->w:I

    iget v10, v1, LB/i;->x:I

    iget-object v11, v1, LB/i;->y:Ljava/util/List;

    iput-object v3, v2, LB/d;->a:LD0/g;

    iput-object v5, v2, LB/d;->b:LD0/J;

    iput-object v6, v2, LB/d;->c:LI0/k;

    iput v7, v2, LB/d;->d:I

    iput-boolean v8, v2, LB/d;->e:Z

    iput v9, v2, LB/d;->f:I

    iput v10, v2, LB/d;->g:I

    iput-object v11, v2, LB/d;->h:Ljava/util/List;

    iput-object v4, v2, LB/d;->l:LD0/p;

    iput-object v4, v2, LB/d;->n:LD0/G;

    const/4 v3, -0x1

    iput v3, v2, LB/d;->p:I

    iput v3, v2, LB/d;->o:I

    sget-object v4, Lq2/y;->a:Lq2/y;

    goto :goto_2

    :cond_4
    new-instance v11, LB/f;

    iget-object v2, v1, LB/i;->q:LD0/g;

    invoke-direct {v11, v2, v3}, LB/f;-><init>(LD0/g;LD0/g;)V

    new-instance v12, LB/d;

    iget-object v4, v1, LB/i;->r:LD0/J;

    iget-object v5, v1, LB/i;->s:LI0/k;

    iget v6, v1, LB/i;->u:I

    iget-boolean v7, v1, LB/i;->v:Z

    iget v8, v1, LB/i;->w:I

    iget v9, v1, LB/i;->x:I

    iget-object v10, v1, LB/i;->y:Ljava/util/List;

    move-object v2, v12

    invoke-direct/range {v2 .. v10}, LB/d;-><init>(LD0/g;LD0/J;LI0/k;IZIILjava/util/List;)V

    invoke-virtual {v1}, LB/i;->I0()LB/d;

    move-result-object v2

    iget-object v2, v2, LB/d;->k:LP0/b;

    invoke-virtual {v12, v2}, LB/d;->c(LP0/b;)V

    iput-object v12, v11, LB/f;->d:LB/d;

    iput-object v11, v1, LB/i;->F:LB/f;

    :cond_5
    :goto_2
    invoke-static {v1}, Lu0/f;->p(Lu0/m0;)V

    invoke-static {v1}, Lu0/f;->o(Lu0/w;)V

    invoke-static {v1}, Lu0/f;->n(Lu0/o;)V

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, Ljava/util/List;

    iget-object v2, v0, LB/g;->f:LB/i;

    invoke-virtual {v2}, LB/i;->I0()LB/d;

    move-result-object v3

    iget-object v3, v3, LB/d;->n:LD0/G;

    if-eqz v3, :cond_7

    new-instance v14, LD0/F;

    iget-object v4, v3, LD0/G;->a:LD0/F;

    iget-object v5, v4, LD0/F;->a:LD0/g;

    iget-object v15, v2, LB/i;->r:LD0/J;

    iget-object v2, v2, LB/i;->A:LA/G;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, LA/G;->p()J

    move-result-wide v6

    :goto_3
    move-wide/from16 v16, v6

    goto :goto_4

    :cond_6
    sget-wide v6, Lc0/u;->h:J

    goto :goto_3

    :goto_4
    const-wide/16 v27, 0x0

    const v29, 0xfffffe

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    invoke-static/range {v15 .. v29}, LD0/J;->e(LD0/J;JJLI0/y;LI0/s;LI0/l;JLO0/h;IJI)LD0/J;

    move-result-object v6

    iget-object v13, v4, LD0/F;->i:LI0/k;

    iget-wide v11, v4, LD0/F;->j:J

    iget-object v7, v4, LD0/F;->c:Ljava/util/List;

    iget v8, v4, LD0/F;->d:I

    iget-boolean v9, v4, LD0/F;->e:Z

    iget v10, v4, LD0/F;->f:I

    iget-object v2, v4, LD0/F;->g:LP0/b;

    iget-object v15, v4, LD0/F;->h:LP0/k;

    move-object v4, v14

    move-wide/from16 v16, v11

    move-object v11, v2

    move-object v12, v15

    move-object v2, v14

    move-wide/from16 v14, v16

    invoke-direct/range {v4 .. v15}, LD0/F;-><init>(LD0/g;LD0/J;Ljava/util/List;IZILP0/b;LP0/k;LI0/k;J)V

    new-instance v4, LD0/G;

    iget-object v5, v3, LD0/G;->b:LD0/n;

    iget-wide v6, v3, LD0/G;->c:J

    invoke-direct {v4, v2, v5, v6, v7}, LD0/G;-><init>(LD0/F;LD0/n;J)V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_7
    const/4 v4, 0x0

    :goto_5
    if-eqz v4, :cond_8

    const/4 v1, 0x1

    goto :goto_6

    :cond_8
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
