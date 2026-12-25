.class public final Ly/w;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LC/X;

.field public final synthetic f:Ly/b0;

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic i:LD2/c;

.field public final synthetic j:LJ0/w;

.field public final synthetic k:Ly/J0;

.field public final synthetic l:LP0/b;

.field public final synthetic m:I


# direct methods
.method public constructor <init>(LC/X;Ly/b0;ZZLD2/c;LJ0/w;Ly/J0;LP0/b;I)V
    .locals 0

    iput-object p1, p0, Ly/w;->e:LC/X;

    iput-object p2, p0, Ly/w;->f:Ly/b0;

    iput-boolean p3, p0, Ly/w;->g:Z

    iput-boolean p4, p0, Ly/w;->h:Z

    iput-object p5, p0, Ly/w;->i:LD2/c;

    iput-object p6, p0, Ly/w;->j:LJ0/w;

    iput-object p7, p0, Ly/w;->k:Ly/J0;

    iput-object p8, p0, Ly/w;->l:LP0/b;

    iput p9, p0, Ly/w;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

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

    goto/16 :goto_3

    :cond_1
    :goto_0
    new-instance p2, Ly/v;

    iget-object v3, p0, Ly/w;->j:LJ0/w;

    iget-object v4, p0, Ly/w;->k:Ly/J0;

    iget-object v7, p0, Ly/w;->f:Ly/b0;

    iget-object v5, p0, Ly/w;->l:LP0/b;

    iget v6, p0, Ly/w;->m:I

    iget-object v2, p0, Ly/w;->i:LD2/c;

    move-object v0, p2

    move-object v1, v7

    invoke-direct/range {v0 .. v6}, Ly/v;-><init>(Ly/b0;LD2/c;LJ0/w;Ly/J0;LP0/b;I)V

    sget-object v0, LV/n;->a:LV/n;

    iget v1, p1, LJ/p;->P:I

    invoke-virtual {p1}, LJ/p;->n()LJ/n0;

    move-result-object v2

    invoke-static {p1, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v3, Lu0/k;->c:Lu0/j;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, Lu0/j;->b:Lu0/i;

    invoke-virtual {p1}, LJ/p;->Z()V

    iget-boolean v4, p1, LJ/p;->O:Z

    if-eqz v4, :cond_2

    invoke-virtual {p1, v3}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, LJ/p;->i0()V

    :goto_1
    sget-object v3, Lu0/j;->f:Lu0/h;

    invoke-static {v3, p1, p2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object p2, Lu0/j;->e:Lu0/h;

    invoke-static {p2, p1, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object p2, Lu0/j;->g:Lu0/h;

    iget-boolean v2, p1, LJ/p;->O:Z

    if-nez v2, :cond_3

    invoke-virtual {p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    :cond_3
    invoke-static {v1, p1, v1, p2}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object p2, Lu0/j;->d:Lu0/h;

    invoke-static {p2, p1, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, LJ/p;->q(Z)V

    invoke-virtual {v7}, Ly/b0;->a()Ly/P;

    move-result-object v0

    sget-object v1, Ly/P;->d:Ly/P;

    iget-boolean v2, p0, Ly/w;->g:Z

    const/4 v3, 0x0

    if-eq v0, v1, :cond_5

    invoke-virtual {v7}, Ly/b0;->c()Ls0/r;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v7}, Ly/b0;->c()Ls0/r;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v0}, Ls0/r;->U()Z

    move-result v0

    if-eqz v0, :cond_5

    if-eqz v2, :cond_5

    goto :goto_2

    :cond_5
    move p2, v3

    :goto_2
    iget-object v0, p0, Ly/w;->e:LC/X;

    invoke-static {v0, p2, p1, v3}, Ly/X;->h(LC/X;ZLJ/p;I)V

    invoke-virtual {v7}, Ly/b0;->a()Ly/P;

    move-result-object p2

    sget-object v1, Ly/P;->f:Ly/P;

    if-ne p2, v1, :cond_6

    iget-boolean p2, p0, Ly/w;->h:Z

    if-nez p2, :cond_6

    if-eqz v2, :cond_6

    const p2, -0x1f0292

    invoke-virtual {p1, p2}, LJ/p;->V(I)V

    invoke-static {v0, p1, v3}, Ly/X;->g(LC/X;LJ/p;I)V

    invoke-virtual {p1, v3}, LJ/p;->q(Z)V

    goto :goto_3

    :cond_6
    const p2, -0x1dd642

    invoke-virtual {p1, p2}, LJ/p;->V(I)V

    invoke-virtual {p1, v3}, LJ/p;->q(Z)V

    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
