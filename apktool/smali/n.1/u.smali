.class public final Ln/u;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/w;


# instance fields
.field public final A:Ln/t;

.field public final B:Ln/t;

.field public q:Lo/h0;

.field public r:Lo/b0;

.field public s:Lo/b0;

.field public t:Lo/b0;

.field public u:Ln/v;

.field public v:Ln/w;

.field public w:LD2/a;

.field public x:Ln/m;

.field public y:J

.field public z:LV/d;


# direct methods
.method public constructor <init>(Lo/h0;Lo/b0;Lo/b0;Lo/b0;Ln/v;Ln/w;LD2/a;Ln/m;)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, Ln/u;->q:Lo/h0;

    iput-object p2, p0, Ln/u;->r:Lo/b0;

    iput-object p3, p0, Ln/u;->s:Lo/b0;

    iput-object p4, p0, Ln/u;->t:Lo/b0;

    iput-object p5, p0, Ln/u;->u:Ln/v;

    iput-object p6, p0, Ln/u;->v:Ln/w;

    iput-object p7, p0, Ln/u;->w:LD2/a;

    iput-object p8, p0, Ln/u;->x:Ln/m;

    sget-wide p1, Ln/k;->a:J

    iput-wide p1, p0, Ln/u;->y:J

    const/16 p1, 0xf

    const/4 p2, 0x0

    invoke-static {p2, p2, p1}, Lp3/l;->e(III)J

    new-instance p1, Ln/t;

    invoke-direct {p1, p0, p2}, Ln/t;-><init>(Ln/u;I)V

    iput-object p1, p0, Ln/u;->A:Ln/t;

    new-instance p1, Ln/t;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Ln/t;-><init>(Ln/u;I)V

    iput-object p1, p0, Ln/u;->B:Ln/t;

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 2

    sget-wide v0, Ln/k;->a:J

    iput-wide v0, p0, Ln/u;->y:J

    return-void
.end method

.method public final H(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-interface {p2, p3}, Ls0/G;->d(I)I

    move-result p1

    return p1
.end method

.method public final I0()LV/d;
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, Ln/u;->q:Lo/h0;

    invoke-virtual {v1}, Lo/h0;->f()Lo/c0;

    move-result-object v1

    sget-object v2, Ln/l;->d:Ln/l;

    sget-object v3, Ln/l;->e:Ln/l;

    invoke-virtual {v1, v2, v3}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-object v0
.end method

.method public final V(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-interface {p2, p3}, Ls0/G;->j0(I)I

    move-result p1

    return p1
.end method

.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Ln/u;->q:Lo/h0;

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v2

    iget-object v3, v0, Ln/u;->q:Lo/h0;

    iget-object v3, v3, Lo/h0;->d:LJ/j0;

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v3

    const/4 v4, 0x0

    if-ne v2, v3, :cond_0

    iput-object v4, v0, Ln/u;->z:LV/d;

    goto :goto_0

    :cond_0
    iget-object v2, v0, Ln/u;->z:LV/d;

    if-nez v2, :cond_2

    invoke-virtual/range {p0 .. p0}, Ln/u;->I0()LV/d;

    move-result-object v2

    if-nez v2, :cond_1

    sget-object v2, LV/b;->d:LV/i;

    :cond_1
    iput-object v2, v0, Ln/u;->z:LV/d;

    :cond_2
    :goto_0
    invoke-interface/range {p1 .. p1}, Ls0/o;->w()Z

    move-result v2

    sget-object v3, Lr2/u;->d:Lr2/u;

    const-wide v5, 0xffffffffL

    const/16 v7, 0x20

    if-eqz v2, :cond_3

    invoke-interface/range {p2 .. p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v2

    iget v4, v2, Ls0/Q;->d:I

    iget v8, v2, Ls0/Q;->e:I

    invoke-static {v4, v8}, Lp3/d;->f(II)J

    move-result-wide v8

    iput-wide v8, v0, Ln/u;->y:J

    shr-long v10, v8, v7

    long-to-int v4, v10

    and-long/2addr v5, v8

    long-to-int v5, v5

    new-instance v6, LB/h;

    const/4 v7, 0x5

    invoke-direct {v6, v2, v7}, LB/h;-><init>(Ls0/Q;I)V

    invoke-interface {v1, v4, v5, v3, v6}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v1

    return-object v1

    :cond_3
    iget-object v2, v0, Ln/u;->w:LD2/a;

    invoke-interface {v2}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_b

    iget-object v2, v0, Ln/u;->x:Ln/m;

    iget-object v8, v2, Ln/m;->a:Lo/b0;

    iget-object v9, v2, Ln/m;->c:Ln/v;

    iget-object v10, v2, Ln/m;->d:Ln/w;

    if-eqz v8, :cond_4

    new-instance v11, Ln/n;

    const/4 v12, 0x0

    invoke-direct {v11, v9, v10, v12}, Ln/n;-><init>(Ln/v;Ln/w;I)V

    new-instance v12, Ln/n;

    const/4 v13, 0x1

    invoke-direct {v12, v9, v10, v13}, Ln/n;-><init>(Ln/v;Ln/w;I)V

    invoke-virtual {v8, v11, v12}, Lo/b0;->a(LD2/c;LD2/c;)Lo/a0;

    move-result-object v8

    goto :goto_1

    :cond_4
    move-object v8, v4

    :goto_1
    iget-object v2, v2, Ln/m;->b:Lo/h0;

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    new-instance v11, LS/h;

    const/4 v2, 0x4

    invoke-direct {v11, v8, v4, v4, v2}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface/range {p2 .. p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v10

    iget v2, v10, Ls0/Q;->d:I

    iget v8, v10, Ls0/Q;->e:I

    invoke-static {v2, v8}, Lp3/d;->f(II)J

    move-result-wide v8

    iget-wide v12, v0, Ln/u;->y:J

    sget-wide v14, Ln/k;->a:J

    invoke-static {v12, v13, v14, v15}, LP0/j;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_5

    iget-wide v12, v0, Ln/u;->y:J

    goto :goto_2

    :cond_5
    move-wide v12, v8

    :goto_2
    iget-object v2, v0, Ln/u;->r:Lo/b0;

    if-eqz v2, :cond_6

    new-instance v4, Ln/s;

    const/4 v14, 0x0

    invoke-direct {v4, v0, v12, v13, v14}, Ln/s;-><init>(Ln/u;JI)V

    iget-object v14, v0, Ln/u;->A:Ln/t;

    invoke-virtual {v2, v14, v4}, Lo/b0;->a(LD2/c;LD2/c;)Lo/a0;

    move-result-object v4

    :cond_6
    if-eqz v4, :cond_7

    invoke-virtual {v4}, Lo/a0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP0/j;

    iget-wide v8, v2, LP0/j;->a:J

    :cond_7
    move-wide/from16 v14, p3

    invoke-static {v14, v15, v8, v9}, Lp3/l;->x(JJ)J

    move-result-wide v8

    iget-object v2, v0, Ln/u;->s:Lo/b0;

    if-eqz v2, :cond_8

    sget-object v4, Ln/g;->h:Ln/g;

    new-instance v14, Ln/s;

    const/4 v15, 0x1

    invoke-direct {v14, v0, v12, v13, v15}, Ln/s;-><init>(Ln/u;JI)V

    invoke-virtual {v2, v4, v14}, Lo/b0;->a(LD2/c;LD2/c;)Lo/a0;

    move-result-object v2

    invoke-virtual {v2}, Lo/a0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP0/h;

    iget-wide v14, v2, LP0/h;->a:J

    move-wide/from16 v20, v14

    goto :goto_3

    :cond_8
    const-wide/16 v20, 0x0

    :goto_3
    iget-object v2, v0, Ln/u;->t:Lo/b0;

    if-eqz v2, :cond_9

    new-instance v4, Ln/s;

    const/4 v14, 0x2

    invoke-direct {v4, v0, v12, v13, v14}, Ln/s;-><init>(Ln/u;JI)V

    iget-object v14, v0, Ln/u;->B:Ln/t;

    invoke-virtual {v2, v14, v4}, Lo/b0;->a(LD2/c;LD2/c;)Lo/a0;

    move-result-object v2

    invoke-virtual {v2}, Lo/a0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP0/h;

    iget-wide v14, v2, LP0/h;->a:J

    goto :goto_4

    :cond_9
    const-wide/16 v14, 0x0

    :goto_4
    iget-object v2, v0, Ln/u;->z:LV/d;

    if-eqz v2, :cond_a

    sget-object v19, LP0/k;->d:LP0/k;

    move-wide v5, v14

    move-object v14, v2

    move-wide v15, v12

    move-wide/from16 v17, v8

    invoke-interface/range {v14 .. v19}, LV/d;->a(JJLP0/k;)J

    move-result-wide v14

    goto :goto_5

    :cond_a
    move-wide v5, v14

    const-wide/16 v14, 0x0

    :goto_5
    invoke-static {v14, v15, v5, v6}, LP0/h;->c(JJ)J

    move-result-wide v13

    shr-long v4, v8, v7

    long-to-int v2, v4

    const-wide v4, 0xffffffffL

    and-long/2addr v4, v8

    long-to-int v4, v4

    new-instance v5, Ln/r;

    const/4 v12, 0x0

    move-object v9, v5

    move-wide/from16 v15, v20

    invoke-direct/range {v9 .. v16}, Ln/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;IJJ)V

    invoke-interface {v1, v2, v4, v3, v5}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v1

    return-object v1

    :cond_b
    move-wide/from16 v14, p3

    invoke-interface/range {p2 .. p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v2

    iget v4, v2, Ls0/Q;->d:I

    iget v5, v2, Ls0/Q;->e:I

    new-instance v6, LB/h;

    const/4 v7, 0x6

    invoke-direct {v6, v2, v7}, LB/h;-><init>(Ls0/Q;I)V

    invoke-interface {v1, v4, v5, v3, v6}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v1

    return-object v1
.end method

.method public final k0(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-interface {p2, p3}, Ls0/G;->i0(I)I

    move-result p1

    return p1
.end method

.method public final u(Lu0/N;Ls0/G;I)I
    .locals 0

    invoke-interface {p2, p3}, Ls0/G;->f0(I)I

    move-result p1

    return p1
.end method
