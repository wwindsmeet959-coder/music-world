.class public final Ly/x;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:Ly/b0;

.field public final synthetic f:LD0/J;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:Ly/B0;

.field public final synthetic j:LJ0/w;

.field public final synthetic k:LC/r;

.field public final synthetic l:LV/q;

.field public final synthetic m:LV/q;

.field public final synthetic n:LV/q;

.field public final synthetic o:LV/q;

.field public final synthetic p:Lw/c;

.field public final synthetic q:LC/X;

.field public final synthetic r:Z

.field public final synthetic s:Z

.field public final synthetic t:LD2/c;

.field public final synthetic u:Ly/J0;

.field public final synthetic v:LP0/b;


# direct methods
.method public constructor <init>(Ly/b0;LD0/J;IILy/B0;LJ0/w;LC/r;LV/q;LV/q;LV/q;LV/q;Lw/c;LC/X;ZZLD2/c;Ly/J0;LP0/b;)V
    .locals 2

    move-object v0, p0

    move-object v1, p1

    iput-object v1, v0, Ly/x;->e:Ly/b0;

    move-object v1, p2

    iput-object v1, v0, Ly/x;->f:LD0/J;

    move v1, p3

    iput v1, v0, Ly/x;->g:I

    move v1, p4

    iput v1, v0, Ly/x;->h:I

    move-object v1, p5

    iput-object v1, v0, Ly/x;->i:Ly/B0;

    move-object v1, p6

    iput-object v1, v0, Ly/x;->j:LJ0/w;

    move-object v1, p7

    iput-object v1, v0, Ly/x;->k:LC/r;

    move-object v1, p8

    iput-object v1, v0, Ly/x;->l:LV/q;

    move-object v1, p9

    iput-object v1, v0, Ly/x;->m:LV/q;

    move-object v1, p10

    iput-object v1, v0, Ly/x;->n:LV/q;

    move-object v1, p11

    iput-object v1, v0, Ly/x;->o:LV/q;

    move-object v1, p12

    iput-object v1, v0, Ly/x;->p:Lw/c;

    move-object v1, p13

    iput-object v1, v0, Ly/x;->q:LC/X;

    move/from16 v1, p14

    iput-boolean v1, v0, Ly/x;->r:Z

    move/from16 v1, p15

    iput-boolean v1, v0, Ly/x;->s:Z

    move-object/from16 v1, p16

    iput-object v1, v0, Ly/x;->t:LD2/c;

    move-object/from16 v1, p17

    iput-object v1, v0, Ly/x;->u:Ly/J0;

    move-object/from16 v1, p18

    iput-object v1, v0, Ly/x;->v:LP0/b;

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LJ/p;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-virtual {v1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LJ/p;->Q()V

    goto/16 :goto_3

    :cond_1
    :goto_0
    iget-object v5, v0, Ly/x;->e:Ly/b0;

    iget-object v2, v5, Ly/b0;->g:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP0/e;

    iget v2, v2, LP0/e;->d:F

    const/high16 v3, 0x7fc00000    # Float.NaN

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->k(FF)LV/q;

    move-result-object v2

    new-instance v3, Ly/Q;

    iget v4, v0, Ly/x;->g:I

    iget v6, v0, Ly/x;->h:I

    iget-object v7, v0, Ly/x;->f:LD0/J;

    invoke-direct {v3, v4, v6, v7}, Ly/Q;-><init>(IILD0/J;)V

    invoke-static {v2, v3}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v2

    invoke-virtual {v1, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_2

    sget-object v3, LJ/l;->a:LJ/W;

    if-ne v4, v3, :cond_3

    :cond_2
    new-instance v4, Lp/K;

    const/16 v3, 0xf

    invoke-direct {v4, v3, v5}, Lp/K;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v1, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v4, LD2/a;

    iget-object v3, v0, Ly/x;->i:Ly/B0;

    iget-object v6, v3, Ly/B0;->e:LJ/j0;

    invoke-virtual {v6}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/T;

    iget-object v9, v0, Ly/x;->j:LJ0/w;

    sget v8, LD0/I;->c:I

    iget-wide v10, v9, LJ0/w;->b:J

    const/16 v8, 0x20

    shr-long v12, v10, v8

    long-to-int v12, v12

    iget-wide v13, v3, Ly/B0;->d:J

    move-object/from16 p1, v7

    shr-long v7, v13, v8

    long-to-int v7, v7

    if-eq v12, v7, :cond_4

    move-object v15, v1

    move-object/from16 p2, v2

    goto :goto_1

    :cond_4
    const-wide v7, 0xffffffffL

    move-object v15, v1

    move-object/from16 p2, v2

    and-long v1, v10, v7

    long-to-int v12, v1

    and-long v1, v13, v7

    long-to-int v1, v1

    if-eq v12, v1, :cond_5

    goto :goto_1

    :cond_5
    invoke-static {v10, v11}, LD0/I;->e(J)I

    move-result v12

    :goto_1
    iput-wide v10, v3, Ly/B0;->d:J

    iget-object v1, v9, LJ0/w;->a:LD0/g;

    iget-object v2, v0, Ly/x;->k:LC/r;

    invoke-static {v2, v1}, Ly/X;->o(LC/r;LD0/g;)LJ0/D;

    move-result-object v1

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_7

    const/4 v6, 0x1

    if-ne v2, v6, :cond_6

    new-instance v2, Ly/S;

    invoke-direct {v2, v3, v12, v1, v4}, Ly/S;-><init>(Ly/B0;ILJ0/D;LD2/a;)V

    goto :goto_2

    :cond_6
    new-instance v1, LB1/c;

    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    throw v1

    :cond_7
    new-instance v2, Ly/K0;

    invoke-direct {v2, v3, v12, v1, v4}, Ly/K0;-><init>(Ly/B0;ILJ0/D;LD2/a;)V

    :goto_2
    invoke-static/range {p2 .. p2}, LG2/a;->o(LV/q;)LV/q;

    move-result-object v1

    invoke-interface {v1, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v1

    iget-object v2, v0, Ly/x;->l:LV/q;

    invoke-interface {v1, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v1

    iget-object v2, v0, Ly/x;->m:LV/q;

    invoke-interface {v1, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v1

    new-instance v2, LC/f0;

    const/4 v3, 0x5

    move-object/from16 v4, p1

    invoke-direct {v2, v3, v4}, LC/f0;-><init>(ILjava/lang/Object;)V

    invoke-static {v1, v2}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v1

    iget-object v2, v0, Ly/x;->n:LV/q;

    invoke-interface {v1, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v1

    iget-object v2, v0, Ly/x;->o:LV/q;

    invoke-interface {v1, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v1

    iget-object v2, v0, Ly/x;->p:Lw/c;

    invoke-static {v1, v2}, Landroidx/compose/foundation/relocation/a;->a(LV/q;Lw/c;)LV/q;

    move-result-object v1

    new-instance v2, Ly/w;

    iget-object v10, v0, Ly/x;->u:Ly/J0;

    iget-object v4, v0, Ly/x;->q:LC/X;

    iget-object v11, v0, Ly/x;->v:LP0/b;

    iget v12, v0, Ly/x;->h:I

    iget-boolean v6, v0, Ly/x;->r:Z

    iget-boolean v7, v0, Ly/x;->s:Z

    iget-object v8, v0, Ly/x;->t:LD2/c;

    move-object v3, v2

    invoke-direct/range {v3 .. v12}, Ly/w;-><init>(LC/X;Ly/b0;ZZLD2/c;LJ0/w;Ly/J0;LP0/b;I)V

    const v3, -0x15a57eaf

    move-object v4, v15

    invoke-static {v3, v2, v4}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v2

    const/16 v3, 0x30

    invoke-static {v1, v2, v4, v3}, Lm0/d;->o(LV/q;LR/a;LJ/p;I)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
