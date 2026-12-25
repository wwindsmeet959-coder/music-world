.class public final Ly/z0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:Ly/B0;

.field public final synthetic f:Z

.field public final synthetic g:Ls/i;


# direct methods
.method public constructor <init>(Ly/B0;ZLs/i;)V
    .locals 0

    iput-object p1, p0, Ly/z0;->e:Ly/B0;

    iput-boolean p2, p0, Ly/z0;->f:Z

    iput-object p3, p0, Ly/z0;->g:Ls/i;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LV/q;

    move-object/from16 v1, p2

    check-cast v1, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    const v2, 0x3001dc2a

    invoke-virtual {v1, v2}, LJ/p;->V(I)V

    sget-object v2, Lv0/f0;->l:LJ/Y0;

    invoke-virtual {v1, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LP0/k;->e:LP0/k;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-ne v2, v3, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    move v2, v5

    :goto_0
    iget-object v3, v0, Ly/z0;->e:Ly/B0;

    iget-object v6, v3, Ly/B0;->e:LJ/j0;

    invoke-virtual {v6}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lr/T;

    sget-object v7, Lr/T;->d:Lr/T;

    if-eq v6, v7, :cond_2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    move v13, v5

    goto :goto_2

    :cond_2
    :goto_1
    move v13, v4

    :goto_2
    invoke-virtual {v1, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v7, LJ/l;->a:LJ/W;

    if-nez v2, :cond_3

    if-ne v6, v7, :cond_4

    :cond_3
    new-instance v6, Ls0/A;

    const/16 v2, 0xc

    invoke-direct {v6, v2, v3}, Ls0/A;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v1, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    check-cast v6, LD2/c;

    invoke-static {v6, v1}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v2

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v7, :cond_5

    new-instance v6, Lr/p0;

    const/4 v8, 0x0

    invoke-direct {v6, v2, v8}, Lr/p0;-><init>(LJ/c0;I)V

    new-instance v2, Lr/q;

    invoke-direct {v2, v6}, Lr/q;-><init>(LD2/c;)V

    invoke-virtual {v1, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v6, v2

    :cond_5
    check-cast v6, Lr/o0;

    invoke-virtual {v1, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v2, v8

    invoke-virtual {v1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v2, :cond_6

    if-ne v8, v7, :cond_7

    :cond_6
    new-instance v8, Ly/y0;

    invoke-direct {v8, v6, v3}, Ly/y0;-><init>(Lr/o0;Ly/B0;)V

    invoke-virtual {v1, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    move-object v9, v8

    check-cast v9, Ly/y0;

    sget-object v8, LV/n;->a:LV/n;

    iget-object v2, v3, Ly/B0;->e:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v10, v2

    check-cast v10, Lr/T;

    iget-boolean v2, v0, Ly/z0;->f:Z

    if-eqz v2, :cond_9

    iget-object v2, v3, Ly/B0;->b:LJ/f0;

    invoke-virtual {v2}, LJ/f0;->f()F

    move-result v2

    const/4 v3, 0x0

    cmpg-float v2, v2, v3

    if-nez v2, :cond_8

    goto :goto_3

    :cond_8
    move v12, v4

    goto :goto_4

    :cond_9
    :goto_3
    move v12, v5

    :goto_4
    const/4 v11, 0x0

    const/16 v16, 0x0

    const/4 v14, 0x0

    iget-object v15, v0, Ly/z0;->g:Ls/i;

    invoke-static/range {v8 .. v16}, Landroidx/compose/foundation/gestures/a;->b(LV/q;Lr/o0;Lr/T;Lp/q0;ZZLr/m;Ls/i;Lr/d;)LV/q;

    move-result-object v2

    invoke-virtual {v1, v5}, LJ/p;->q(Z)V

    return-object v2
.end method
