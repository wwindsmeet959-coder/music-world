.class public final Landroidx/compose/foundation/lazy/layout/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:Lv/E;

.field public final synthetic f:LV/q;

.field public final synthetic g:LD2/e;

.field public final synthetic h:LJ/c0;


# direct methods
.method public constructor <init>(Lv/E;LV/q;LD2/e;LJ/c0;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Lv/E;

    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/b;->f:LV/q;

    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/b;->g:LD2/e;

    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/b;->h:LJ/c0;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, LS/c;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p3

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne p3, v0, :cond_0

    new-instance p3, Lv/v;

    new-instance v1, LF/v;

    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/b;->h:LJ/c0;

    const/4 v3, 0x2

    invoke-direct {v1, v2, v3}, LF/v;-><init>(LJ/c0;I)V

    invoke-direct {p3, p1, v1}, Lv/v;-><init>(LS/c;LF/v;)V

    invoke-virtual {p2, p3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_0
    check-cast p3, Lv/v;

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_1

    new-instance p1, Ls0/Z;

    new-instance v1, LA/A;

    invoke-direct {v1, p3}, LA/A;-><init>(Lv/v;)V

    invoke-direct {p1, v1}, Ls0/Z;-><init>(Ls0/c0;)V

    invoke-virtual {p2, p1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, Ls0/Z;

    const/4 v7, 0x0

    iget-object v8, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Lv/E;

    if-eqz v8, :cond_7

    const v1, 0xc3c1857

    invoke-virtual {p2, v1}, LJ/p;->V(I)V

    const v1, 0x650ec3

    invoke-virtual {p2, v1}, LJ/p;->V(I)V

    sget-object v1, Lv/T;->a:Lv/g;

    if-eqz v1, :cond_2

    const v2, 0x485a89af

    invoke-virtual {p2, v2}, LJ/p;->V(I)V

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    move-object v5, v1

    goto :goto_0

    :cond_2
    const v1, 0x485b21a8    # 224390.62f

    invoke-virtual {p2, v1}, LJ/p;->V(I)V

    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LJ/Y0;

    invoke-virtual {p2, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    invoke-virtual {p2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_3

    if-ne v3, v0, :cond_4

    :cond_3
    new-instance v3, Lv/b;

    invoke-direct {v3, v1}, Lv/b;-><init>(Landroid/view/View;)V

    invoke-virtual {p2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    check-cast v3, Lv/b;

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    move-object v5, v3

    :goto_0
    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    filled-new-array {v8, p3, p1, v5}, [Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {p2, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p2, p3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {p2, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_5

    if-ne v2, v0, :cond_6

    :cond_5
    new-instance v10, Lo/a;

    const/4 v6, 0x3

    move-object v1, v10

    move-object v2, v8

    move-object v3, p3

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, Lo/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p2, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v2, v10

    :cond_6
    check-cast v2, LD2/c;

    invoke-static {v9, v2, p2}, LJ/d;->f([Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    goto :goto_1

    :cond_7
    const v1, 0xc452841

    invoke-virtual {p2, v1}, LJ/p;->V(I)V

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    :goto_1
    sget v1, Lv/F;->b:I

    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/b;->f:LV/q;

    if-eqz v8, :cond_9

    new-instance v2, Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateModifierElement;

    invoke-direct {v2, v8}, Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateModifierElement;-><init>(Lv/E;)V

    invoke-interface {v1, v2}, LV/q;->c(LV/q;)LV/q;

    move-result-object v2

    if-nez v2, :cond_8

    goto :goto_2

    :cond_8
    move-object v1, v2

    :cond_9
    :goto_2
    invoke-virtual {p2, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/b;->g:LD2/e;

    invoke-virtual {p2, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v2, v4

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v2, :cond_a

    if-ne v4, v0, :cond_b

    :cond_a
    new-instance v4, LG/o;

    const/4 v0, 0x7

    invoke-direct {v4, p3, v3, v0}, LG/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p2, v4}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v4, LD2/e;

    const/16 p3, 0x8

    invoke-static {p1, v1, v4, p2, p3}, Ls0/W;->c(Ls0/Z;LV/q;LD2/e;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
