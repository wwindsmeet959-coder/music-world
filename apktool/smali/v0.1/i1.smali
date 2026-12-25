.class public final Lv0/i1;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lv0/j1;

.field public final synthetic g:LR/a;


# direct methods
.method public synthetic constructor <init>(Lv0/j1;LR/a;I)V
    .locals 0

    iput p3, p0, Lv0/i1;->e:I

    iput-object p1, p0, Lv0/i1;->f:Lv0/j1;

    iput-object p2, p0, Lv0/i1;->g:LR/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lv0/i1;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LJ/p;->Q()V

    goto/16 :goto_6

    :cond_1
    :goto_0
    iget-object p2, p0, Lv0/i1;->f:Lv0/j1;

    iget-object v0, p2, Lv0/j1;->d:Lv0/t;

    const v1, 0x7f07003a

    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/util/Set;

    const/4 v3, 0x1

    if-eqz v2, :cond_3

    instance-of v2, v0, LF2/a;

    if-eqz v2, :cond_2

    instance-of v2, v0, LF2/e;

    if-eqz v2, :cond_3

    :cond_2
    move v2, v3

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    :goto_1
    const/4 v4, 0x0

    if-eqz v2, :cond_4

    check-cast v0, Ljava/util/Set;

    goto :goto_2

    :cond_4
    move-object v0, v4

    :goto_2
    iget-object v2, p2, Lv0/j1;->d:Lv0/t;

    if-nez v0, :cond_9

    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v5, v0, Landroid/view/View;

    if-eqz v5, :cond_5

    check-cast v0, Landroid/view/View;

    goto :goto_3

    :cond_5
    move-object v0, v4

    :goto_3
    if-eqz v0, :cond_6

    invoke-virtual {v0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v0

    goto :goto_4

    :cond_6
    move-object v0, v4

    :goto_4
    instance-of v1, v0, Ljava/util/Set;

    if-eqz v1, :cond_8

    instance-of v1, v0, LF2/a;

    if-eqz v1, :cond_7

    instance-of v1, v0, LF2/e;

    if-eqz v1, :cond_8

    :cond_7
    check-cast v0, Ljava/util/Set;

    goto :goto_5

    :cond_8
    move-object v0, v4

    :cond_9
    :goto_5
    if-eqz v0, :cond_a

    iget-object v1, p1, LJ/p;->c:LJ/F0;

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iput-boolean v3, p1, LJ/p;->p:Z

    iput-boolean v3, p1, LJ/p;->B:Z

    iget-object v1, p1, LJ/p;->c:LJ/F0;

    invoke-virtual {v1}, LJ/F0;->g()V

    iget-object v1, p1, LJ/p;->G:LJ/F0;

    invoke-virtual {v1}, LJ/F0;->g()V

    iget-object v1, p1, LJ/p;->H:LJ/H0;

    iget-object v3, v1, LJ/H0;->a:LJ/F0;

    iget-object v5, v3, LJ/F0;->l:Ljava/util/HashMap;

    iput-object v5, v1, LJ/H0;->e:Ljava/util/HashMap;

    iget-object v3, v3, LJ/F0;->m:Ll/s;

    iput-object v3, v1, LJ/H0;->f:Ll/s;

    :cond_a
    invoke-virtual {p1, p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v5, LJ/l;->a:LJ/W;

    if-nez v1, :cond_b

    if-ne v3, v5, :cond_c

    :cond_b
    new-instance v3, Lv0/g1;

    invoke-direct {v3, p2, v4}, Lv0/g1;-><init>(Lv0/j1;Lu2/d;)V

    invoke-virtual {p1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    check-cast v3, LD2/e;

    invoke-static {v3, p1, v2}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-virtual {p1, p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_d

    if-ne v3, v5, :cond_e

    :cond_d
    new-instance v3, Lv0/h1;

    invoke-direct {v3, p2, v4}, Lv0/h1;-><init>(Lv0/j1;Lu2/d;)V

    invoke-virtual {p1, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    check-cast v3, LD2/e;

    invoke-static {v3, p1, v2}, LJ/d;->g(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, LU/b;->a:LJ/Y0;

    invoke-virtual {v1, v0}, LJ/Y0;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v0

    new-instance v1, Lv0/i1;

    iget-object v2, p0, Lv0/i1;->g:LR/a;

    const/4 v3, 0x0

    invoke-direct {v1, p2, v2, v3}, Lv0/i1;-><init>(Lv0/j1;LR/a;I)V

    const p2, -0x4722c3de

    invoke-static {p2, v1, p1}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object p2

    const/16 v1, 0x38

    invoke-static {v0, p2, p1, v1}, LJ/d;->a(LJ/q0;LR/a;LJ/p;I)V

    :goto_6
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_10

    invoke-virtual {p1}, LJ/p;->C()Z

    move-result p2

    if-nez p2, :cond_f

    goto :goto_7

    :cond_f
    invoke-virtual {p1}, LJ/p;->Q()V

    goto :goto_8

    :cond_10
    :goto_7
    iget-object p2, p0, Lv0/i1;->f:Lv0/j1;

    iget-object p2, p2, Lv0/j1;->d:Lv0/t;

    iget-object v0, p0, Lv0/i1;->g:LR/a;

    const/4 v1, 0x0

    invoke-static {p2, v0, p1, v1}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a(Lv0/t;LR/a;LJ/p;I)V

    :goto_8
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
