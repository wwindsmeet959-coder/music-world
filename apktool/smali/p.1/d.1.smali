.class public final Lp/d;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:Z

.field public e:I

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lr/W;

.field public final synthetic h:J

.field public final synthetic i:Ls/i;

.field public final synthetic j:Lp/j;


# direct methods
.method public constructor <init>(Lr/W;JLs/i;Lp/j;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lp/d;->g:Lr/W;

    iput-wide p2, p0, Lp/d;->h:J

    iput-object p4, p0, Lp/d;->i:Ls/i;

    iput-object p5, p0, Lp/d;->j:Lp/j;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 8

    new-instance v7, Lp/d;

    iget-object v4, p0, Lp/d;->i:Ls/i;

    iget-object v5, p0, Lp/d;->j:Lp/j;

    iget-object v1, p0, Lp/d;->g:Lr/W;

    iget-wide v2, p0, Lp/d;->h:J

    move-object v0, v7

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Lp/d;-><init>(Lr/W;JLs/i;Lp/j;Lu2/d;)V

    iput-object p1, v7, Lp/d;->f:Ljava/lang/Object;

    return-object v7
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lp/d;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lp/d;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lp/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lp/d;->e:I

    const/4 v3, 0x3

    const/4 v4, 0x0

    iget-object v5, v0, Lp/d;->j:Lp/j;

    const/4 v6, 0x5

    const/4 v7, 0x4

    const/4 v8, 0x2

    const/4 v9, 0x1

    iget-object v10, v0, Lp/d;->i:Ls/i;

    if-eqz v2, :cond_5

    if-eq v2, v9, :cond_4

    if-eq v2, v8, :cond_3

    if-eq v2, v3, :cond_2

    if-eq v2, v7, :cond_1

    if-ne v2, v6, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_2
    iget-object v2, v0, Lp/d;->f:Ljava/lang/Object;

    check-cast v2, Ls/l;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_3
    iget-boolean v2, v0, Lp/d;->d:Z

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    iget-object v2, v0, Lp/d;->f:Ljava/lang/Object;

    check-cast v2, LQ2/X;

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object/from16 v6, p1

    goto :goto_1

    :cond_5
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v2, v0, Lp/d;->f:Ljava/lang/Object;

    check-cast v2, LQ2/w;

    new-instance v15, Lp/c;

    iget-object v12, v0, Lp/d;->j:Lp/j;

    iget-wide v13, v0, Lp/d;->h:J

    iget-object v11, v0, Lp/d;->i:Ls/i;

    const/16 v16, 0x0

    move-object/from16 v17, v11

    move-object v11, v15

    move-object v6, v15

    move-object/from16 v15, v17

    invoke-direct/range {v11 .. v16}, Lp/c;-><init>(Lp/j;JLs/i;Lu2/d;)V

    invoke-static {v2, v4, v4, v6, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v2

    iput-object v2, v0, Lp/d;->f:Ljava/lang/Object;

    iput v9, v0, Lp/d;->e:I

    iget-object v6, v0, Lp/d;->g:Lr/W;

    invoke-virtual {v6, v0}, Lr/W;->d(Lw2/c;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_6

    return-object v1

    :cond_6
    :goto_1
    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-interface {v2}, LQ2/X;->isActive()Z

    move-result v9

    if-eqz v9, :cond_9

    iput-object v4, v0, Lp/d;->f:Ljava/lang/Object;

    iput-boolean v6, v0, Lp/d;->d:Z

    iput v8, v0, Lp/d;->e:I

    invoke-static {v2, v0}, LQ2/y;->d(LQ2/X;Lw2/i;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_7

    return-object v1

    :cond_7
    move v2, v6

    :goto_2
    if-eqz v2, :cond_b

    new-instance v2, Ls/k;

    iget-wide v8, v0, Lp/d;->h:J

    invoke-direct {v2, v8, v9}, Ls/k;-><init>(J)V

    new-instance v6, Ls/l;

    invoke-direct {v6, v2}, Ls/l;-><init>(Ls/k;)V

    iput-object v6, v0, Lp/d;->f:Ljava/lang/Object;

    iput v3, v0, Lp/d;->e:I

    invoke-virtual {v10, v2, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_8

    return-object v1

    :cond_8
    move-object v2, v6

    :goto_3
    iput-object v4, v0, Lp/d;->f:Ljava/lang/Object;

    iput v7, v0, Lp/d;->e:I

    invoke-virtual {v10, v2, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_b

    return-object v1

    :cond_9
    iget-object v2, v5, Lp/j;->C:Ls/k;

    if-eqz v2, :cond_b

    if-eqz v6, :cond_a

    new-instance v3, Ls/l;

    invoke-direct {v3, v2}, Ls/l;-><init>(Ls/k;)V

    goto :goto_4

    :cond_a
    new-instance v3, Ls/j;

    invoke-direct {v3, v2}, Ls/j;-><init>(Ls/k;)V

    :goto_4
    iput-object v4, v0, Lp/d;->f:Ljava/lang/Object;

    const/4 v2, 0x5

    iput v2, v0, Lp/d;->e:I

    invoke-virtual {v10, v3, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_b

    return-object v1

    :cond_b
    :goto_5
    iput-object v4, v5, Lp/j;->C:Ls/k;

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
