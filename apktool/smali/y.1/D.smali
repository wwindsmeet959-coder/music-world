.class public final Ly/D;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Ly/b0;

.field public final synthetic f:Z

.field public final synthetic g:Lv0/T0;

.field public final synthetic h:LC/X;

.field public final synthetic i:LJ0/w;

.field public final synthetic j:Ly/J0;


# direct methods
.method public constructor <init>(Ly/b0;ZLv0/T0;LC/X;LJ0/w;Ly/J0;)V
    .locals 0

    iput-object p1, p0, Ly/D;->e:Ly/b0;

    iput-boolean p2, p0, Ly/D;->f:Z

    iput-object p3, p0, Ly/D;->g:Lv0/T0;

    iput-object p4, p0, Ly/D;->h:LC/X;

    iput-object p5, p0, Ly/D;->i:LJ0/w;

    iput-object p6, p0, Ly/D;->j:Ly/J0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, Ls0/r;

    iget-object v0, p0, Ly/D;->e:Ly/b0;

    iput-object p1, v0, Ly/b0;->h:Ls0/r;

    invoke-virtual {v0}, Ly/b0;->d()Ly/D0;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iput-object p1, v1, Ly/D0;->b:Ls0/r;

    :goto_0
    iget-boolean p1, p0, Ly/D;->f:Z

    if-eqz p1, :cond_5

    invoke-virtual {v0}, Ly/b0;->a()Ly/P;

    move-result-object p1

    sget-object v1, Ly/P;->e:Ly/P;

    iget-object v3, p0, Ly/D;->i:LJ0/w;

    iget-object v2, p0, Ly/D;->h:LC/X;

    iget-object v4, v0, Ly/b0;->o:LJ/j0;

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-ne p1, v1, :cond_2

    iget-object p1, v0, Ly/b0;->l:LJ/j0;

    invoke-virtual {p1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Ly/D;->g:Lv0/T0;

    check-cast p1, Lv0/U0;

    invoke-virtual {p1}, Lv0/U0;->a()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {v2}, LC/X;->o()V

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, LC/X;->k()V

    :goto_1
    invoke-static {v2, v6}, Lp3/d;->I(LC/X;Z)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object v1, v0, Ly/b0;->m:LJ/j0;

    invoke-virtual {v1, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-static {v2, v5}, Lp3/d;->I(LC/X;Z)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iget-object v1, v0, Ly/b0;->n:LJ/j0;

    invoke-virtual {v1, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-wide v1, v3, LJ0/w;->b:J

    invoke-static {v1, v2}, LD0/I;->b(J)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v4, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    invoke-virtual {v0}, Ly/b0;->a()Ly/P;

    move-result-object p1

    sget-object v1, Ly/P;->f:Ly/P;

    if-ne p1, v1, :cond_3

    invoke-static {v2, v6}, Lp3/d;->I(LC/X;Z)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v4, p1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_3
    :goto_2
    iget-object v4, p0, Ly/D;->j:Ly/J0;

    invoke-static {v0, v3, v4}, Ly/X;->t(Ly/b0;LJ0/w;Ly/J0;)V

    invoke-virtual {v0}, Ly/b0;->d()Ly/D0;

    move-result-object p1

    if-eqz p1, :cond_5

    iget-object v1, v0, Ly/b0;->e:LJ0/C;

    if-eqz v1, :cond_5

    invoke-virtual {v0}, Ly/b0;->b()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p1, Ly/D0;->b:Ls0/r;

    if-eqz v0, :cond_5

    invoke-interface {v0}, Ls0/r;->U()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_3

    :cond_4
    iget-object v2, p1, Ly/D0;->c:Ls0/r;

    if-eqz v2, :cond_5

    new-instance v6, Ls0/A;

    const/16 v7, 0xb

    invoke-direct {v6, v7, v0}, Ls0/A;-><init>(ILjava/lang/Object;)V

    invoke-static {v0}, Landroid/support/v4/media/session/b;->c0(Ls0/r;)Lb0/d;

    move-result-object v7

    invoke-interface {v0, v2, v5}, Ls0/r;->u(Ls0/r;Z)Lb0/d;

    move-result-object v8

    iget-object v0, v1, LJ0/C;->a:LJ0/x;

    iget-object v0, v0, LJ0/x;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJ0/C;

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v5, p1, Ly/D0;->a:LD0/G;

    iget-object v2, v1, LJ0/C;->b:LJ0/r;

    invoke-interface/range {v2 .. v8}, LJ0/r;->e(LJ0/w;Ly/J0;LD0/G;Ls0/A;Lb0/d;Lb0/d;)V

    :cond_5
    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
