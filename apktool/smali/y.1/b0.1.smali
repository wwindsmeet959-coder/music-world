.class public final Ly/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ly/l0;

.field public final b:LJ/s0;

.field public final c:Lv0/I0;

.field public final d:LA/A;

.field public e:LJ0/C;

.field public final f:LJ/j0;

.field public final g:LJ/j0;

.field public h:Ls0/r;

.field public final i:LJ/j0;

.field public j:LD0/g;

.field public final k:LJ/j0;

.field public final l:LJ/j0;

.field public final m:LJ/j0;

.field public final n:LJ/j0;

.field public final o:LJ/j0;

.field public p:Z

.field public final q:LJ/j0;

.field public final r:Ly/Y;

.field public s:LD2/c;

.field public final t:Ly/A;

.field public final u:Ly/A;

.field public final v:LT2/I;

.field public w:J

.field public final x:LJ/j0;

.field public final y:LJ/j0;


# direct methods
.method public constructor <init>(Ly/l0;LJ/s0;Lv0/I0;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly/b0;->a:Ly/l0;

    iput-object p2, p0, Ly/b0;->b:LJ/s0;

    iput-object p3, p0, Ly/b0;->c:Lv0/I0;

    new-instance p1, LA/A;

    const/4 p2, 0x4

    const/4 v0, 0x0

    invoke-direct {p1, p2, v0}, LA/A;-><init>(IZ)V

    new-instance p2, LJ0/w;

    sget-object v0, LD0/h;->a:LD0/g;

    sget-wide v1, LD0/I;->b:J

    const/4 v3, 0x0

    invoke-direct {p2, v0, v1, v2, v3}, LJ0/w;-><init>(LD0/g;JLD0/I;)V

    iput-object p2, p1, LA/A;->e:Ljava/lang/Object;

    new-instance v4, LJ0/j;

    iget-wide v5, p2, LJ0/w;->b:J

    invoke-direct {v4, v0, v5, v6}, LJ0/j;-><init>(LD0/g;J)V

    iput-object v4, p1, LA/A;->f:Ljava/lang/Object;

    iput-object p1, p0, Ly/b0;->d:LA/A;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object p2, LJ/W;->i:LJ/W;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ly/b0;->f:LJ/j0;

    const/4 v0, 0x0

    int-to-float v0, v0

    new-instance v4, LP0/e;

    invoke-direct {v4, v0}, LP0/e;-><init>(F)V

    invoke-static {v4, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ly/b0;->g:LJ/j0;

    invoke-static {v3, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ly/b0;->i:LJ/j0;

    sget-object v0, Ly/P;->d:Ly/P;

    invoke-static {v0, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ly/b0;->k:LJ/j0;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ly/b0;->l:LJ/j0;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ly/b0;->m:LJ/j0;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Ly/b0;->n:LJ/j0;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Ly/b0;->o:LJ/j0;

    const/4 p1, 0x1

    iput-boolean p1, p0, Ly/b0;->p:Z

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Ly/b0;->q:LJ/j0;

    new-instance p1, Ly/Y;

    invoke-direct {p1, p3}, Ly/Y;-><init>(Lv0/I0;)V

    iput-object p1, p0, Ly/b0;->r:Ly/Y;

    sget-object p1, Ly/i;->i:Ly/i;

    iput-object p1, p0, Ly/b0;->s:LD2/c;

    new-instance p1, Ly/A;

    const/4 p3, 0x5

    invoke-direct {p1, p0, p3}, Ly/A;-><init>(Ly/b0;I)V

    iput-object p1, p0, Ly/b0;->t:Ly/A;

    new-instance p1, Ly/A;

    const/4 p3, 0x4

    invoke-direct {p1, p0, p3}, Ly/A;-><init>(Ly/b0;I)V

    iput-object p1, p0, Ly/b0;->u:Ly/A;

    invoke-static {}, Lc0/p;->g()LT2/I;

    move-result-object p1

    iput-object p1, p0, Ly/b0;->v:LT2/I;

    sget-wide v3, Lc0/u;->h:J

    iput-wide v3, p0, Ly/b0;->w:J

    new-instance p1, LD0/I;

    invoke-direct {p1, v1, v2}, LD0/I;-><init>(J)V

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Ly/b0;->x:LJ/j0;

    new-instance p1, LD0/I;

    invoke-direct {p1, v1, v2}, LD0/I;-><init>(J)V

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Ly/b0;->y:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a()Ly/P;
    .locals 1

    iget-object v0, p0, Ly/b0;->k:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly/P;

    return-object v0
.end method

.method public final b()Z
    .locals 1

    iget-object v0, p0, Ly/b0;->f:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final c()Ls0/r;
    .locals 3

    iget-object v0, p0, Ly/b0;->h:Ls0/r;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ls0/r;->U()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    return-object v0
.end method

.method public final d()Ly/D0;
    .locals 1

    iget-object v0, p0, Ly/b0;->i:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly/D0;

    return-object v0
.end method

.method public final e(J)V
    .locals 1

    new-instance v0, LD0/I;

    invoke-direct {v0, p1, p2}, LD0/I;-><init>(J)V

    iget-object p1, p0, Ly/b0;->y:LJ/j0;

    invoke-virtual {p1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final f(J)V
    .locals 1

    new-instance v0, LD0/I;

    invoke-direct {v0, p1, p2}, LD0/I;-><init>(J)V

    iget-object p1, p0, Ly/b0;->x:LJ/j0;

    invoke-virtual {p1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method
