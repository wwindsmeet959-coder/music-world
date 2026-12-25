.class public final Ly/o0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic e:Lc0/p;

.field public final synthetic f:Ly/b0;

.field public final synthetic g:LJ0/w;

.field public final synthetic h:Ly/J0;


# direct methods
.method public constructor <init>(Lc0/p;Ly/b0;LJ0/w;Ly/J0;)V
    .locals 0

    iput-object p1, p0, Ly/o0;->e:Lc0/p;

    iput-object p2, p0, Ly/o0;->f:Ly/b0;

    iput-object p3, p0, Ly/o0;->g:LJ0/w;

    iput-object p4, p0, Ly/o0;->h:Ly/J0;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, LV/q;

    check-cast p2, LJ/p;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    const p3, -0x5097aed    # -6.4000205E35f

    invoke-virtual {p2, p3}, LJ/p;->V(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object p3

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne p3, v0, :cond_0

    new-instance p3, LA/r;

    invoke-direct {p3}, LA/r;-><init>()V

    invoke-virtual {p2, p3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_0
    move-object v2, p3

    check-cast v2, LA/r;

    iget-object p3, p0, Ly/o0;->e:Lc0/p;

    instance-of v1, p3, Lc0/S;

    const/4 v7, 0x0

    if-eqz v1, :cond_1

    move-object v1, p3

    check-cast v1, Lc0/S;

    iget-wide v3, v1, Lc0/S;->e:J

    const-wide/16 v5, 0x10

    cmp-long v1, v3, v5

    if-nez v1, :cond_1

    move v1, v7

    goto :goto_0

    :cond_1
    const/4 v1, 0x1

    :goto_0
    sget-object v3, Lv0/f0;->r:LJ/Y0;

    invoke-virtual {p2, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lv0/T0;

    check-cast v3, Lv0/U0;

    invoke-virtual {v3}, Lv0/U0;->a()Z

    move-result v3

    if-eqz v3, :cond_6

    iget-object v5, p0, Ly/o0;->f:Ly/b0;

    invoke-virtual {v5}, Ly/b0;->b()Z

    move-result v3

    if-eqz v3, :cond_6

    iget-object v4, p0, Ly/o0;->g:LJ0/w;

    iget-wide v8, v4, LJ0/w;->b:J

    invoke-static {v8, v9}, LD0/I;->b(J)Z

    move-result v3

    if-eqz v3, :cond_6

    if-eqz v1, :cond_6

    const v1, 0x302dfc9d

    invoke-virtual {p2, v1}, LJ/p;->V(I)V

    new-instance v1, LD0/I;

    invoke-direct {v1, v8, v9}, LD0/I;-><init>(J)V

    invoke-virtual {p2, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_2

    if-ne v6, v0, :cond_3

    :cond_2
    new-instance v6, Ly/n0;

    const/4 v3, 0x0

    invoke-direct {v6, v2, v3}, Ly/n0;-><init>(LA/r;Lu2/d;)V

    invoke-virtual {p2, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v6, LD2/e;

    iget-object v3, v4, LJ0/w;->a:LD0/g;

    invoke-static {v3, v1, v6, p2}, LJ/d;->h(Ljava/lang/Object;Ljava/lang/Object;LD2/e;LJ/p;)V

    invoke-virtual {p2, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    iget-object v3, p0, Ly/o0;->h:Ly/J0;

    invoke-virtual {p2, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    invoke-virtual {p2, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    invoke-virtual {p2, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v1, v6

    invoke-virtual {p2, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result p3

    or-int/2addr p3, v1

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez p3, :cond_4

    if-ne v1, v0, :cond_5

    :cond_4
    new-instance p3, LA/a;

    iget-object v6, p0, Ly/o0;->e:Lc0/p;

    move-object v1, p3

    invoke-direct/range {v1 .. v6}, LA/a;-><init>(LA/r;Ly/J0;LJ0/w;Ly/b0;Lc0/p;)V

    invoke-virtual {p2, p3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    check-cast v1, LD2/c;

    invoke-static {p1, v1}, Landroidx/compose/ui/draw/a;->c(LV/q;LD2/c;)LV/q;

    move-result-object p1

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    goto :goto_1

    :cond_6
    const p1, 0x3040856e

    invoke-virtual {p2, p1}, LJ/p;->V(I)V

    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    sget-object p1, LV/n;->a:LV/n;

    :goto_1
    invoke-virtual {p2, v7}, LJ/p;->q(Z)V

    return-object p1
.end method
