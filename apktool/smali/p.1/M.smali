.class public final Lp/M;
.super Lu0/n;
.source "SourceFile"

# interfaces
.implements La0/c;
.implements Lu0/m0;
.implements Lu0/p;
.implements La0/q;


# instance fields
.field public s:La0/s;

.field public final t:Lp/J;

.field public final u:Lp/N;

.field public final v:Lp/O;


# direct methods
.method public constructor <init>(Ls/i;)V
    .locals 1

    invoke-direct {p0}, Lu0/n;-><init>()V

    new-instance v0, Lp/J;

    invoke-direct {v0}, LV/p;-><init>()V

    iput-object p1, v0, Lp/J;->q:Ls/i;

    invoke-virtual {p0, v0}, Lu0/n;->I0(Lu0/m;)V

    iput-object v0, p0, Lp/M;->t:Lp/J;

    new-instance p1, Lp/N;

    invoke-direct {p1}, LV/p;-><init>()V

    invoke-virtual {p0, p1}, Lu0/n;->I0(Lu0/m;)V

    iput-object p1, p0, Lp/M;->u:Lp/N;

    new-instance p1, Lp/O;

    invoke-direct {p1}, LV/p;-><init>()V

    invoke-virtual {p0, p1}, Lu0/n;->I0(Lu0/m;)V

    iput-object p1, p0, Lp/M;->v:Lp/O;

    new-instance p1, La0/t;

    invoke-direct {p1}, LV/p;-><init>()V

    invoke-virtual {p0, p1}, Lu0/n;->I0(Lu0/m;)V

    return-void
.end method


# virtual methods
.method public final B(LB0/i;)V
    .locals 5

    iget-object v0, p0, Lp/M;->s:La0/s;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, La0/s;->a()Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    sget-object v0, LB0/s;->a:[LL2/e;

    sget-object v0, LB0/q;->k:LB0/t;

    sget-object v3, LB0/s;->a:[LL2/e;

    const/4 v4, 0x4

    aget-object v3, v3, v4

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v0, p1, v2}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    new-instance v0, Lp/K;

    invoke-direct {v0, v1, p0}, Lp/K;-><init>(ILjava/lang/Object;)V

    sget-object v1, LB0/h;->u:LB0/t;

    new-instance v2, LB0/a;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v1, v2}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    return-void
.end method

.method public final L0(Ls/i;)V
    .locals 4

    iget-object v0, p0, Lp/M;->t:Lp/J;

    iget-object v1, v0, Lp/J;->q:Ls/i;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, v0, Lp/J;->q:Ls/i;

    if-eqz v1, :cond_0

    iget-object v2, v0, Lp/J;->r:Ls/d;

    if-eqz v2, :cond_0

    new-instance v3, Ls/e;

    invoke-direct {v3, v2}, Ls/e;-><init>(Ls/d;)V

    invoke-virtual {v1, v3}, Ls/i;->b(Ls/h;)V

    :cond_0
    const/4 v1, 0x0

    iput-object v1, v0, Lp/J;->r:Ls/d;

    iput-object p1, v0, Lp/J;->q:Ls/i;

    :cond_1
    return-void
.end method

.method public final Y(La0/s;)V
    .locals 6

    iget-object v0, p0, Lp/M;->s:La0/s;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    invoke-virtual {p1}, La0/s;->a()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v2

    new-instance v3, Lp/L;

    invoke-direct {v3, p0, v1}, Lp/L;-><init>(Lp/M;Lu2/d;)V

    const/4 v4, 0x3

    invoke-static {v2, v1, v1, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_0
    iget-boolean v2, p0, LV/p;->p:Z

    if-eqz v2, :cond_1

    invoke-static {p0}, Lu0/f;->p(Lu0/m0;)V

    :cond_1
    iget-object v2, p0, Lp/M;->t:Lp/J;

    iget-object v3, v2, Lp/J;->q:Ls/i;

    if-eqz v3, :cond_4

    if-eqz v0, :cond_3

    iget-object v4, v2, Lp/J;->r:Ls/d;

    if-eqz v4, :cond_2

    new-instance v5, Ls/e;

    invoke-direct {v5, v4}, Ls/e;-><init>(Ls/d;)V

    invoke-virtual {v2, v3, v5}, Lp/J;->I0(Ls/i;Ls/h;)V

    iput-object v1, v2, Lp/J;->r:Ls/d;

    :cond_2
    new-instance v4, Ls/d;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v2, v3, v4}, Lp/J;->I0(Ls/i;Ls/h;)V

    iput-object v4, v2, Lp/J;->r:Ls/d;

    goto :goto_0

    :cond_3
    iget-object v4, v2, Lp/J;->r:Ls/d;

    if-eqz v4, :cond_4

    new-instance v5, Ls/e;

    invoke-direct {v5, v4}, Ls/e;-><init>(Ls/d;)V

    invoke-virtual {v2, v3, v5}, Lp/J;->I0(Ls/i;Ls/h;)V

    iput-object v1, v2, Lp/J;->r:Ls/d;

    :cond_4
    :goto_0
    iget-object v2, p0, Lp/M;->v:Lp/O;

    iget-boolean v3, v2, Lp/O;->q:Z

    if-ne v0, v3, :cond_5

    goto :goto_2

    :cond_5
    if-nez v0, :cond_6

    invoke-virtual {v2}, Lp/O;->I0()Lp/P;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-virtual {v3, v1}, Lp/P;->I0(Ls0/r;)V

    goto :goto_1

    :cond_6
    iget-object v3, v2, Lp/O;->r:Lu0/Z;

    if-eqz v3, :cond_7

    invoke-virtual {v3}, Lu0/Z;->V0()LV/p;

    move-result-object v3

    iget-boolean v3, v3, LV/p;->p:Z

    if-eqz v3, :cond_7

    invoke-virtual {v2}, Lp/O;->I0()Lp/P;

    move-result-object v3

    if-eqz v3, :cond_7

    iget-object v4, v2, Lp/O;->r:Lu0/Z;

    invoke-virtual {v3, v4}, Lp/P;->I0(Ls0/r;)V

    :cond_7
    :goto_1
    iput-boolean v0, v2, Lp/O;->q:Z

    :goto_2
    iget-object v2, p0, Lp/M;->u:Lp/N;

    if-eqz v0, :cond_9

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, LE2/w;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v4, LC/c0;

    const/4 v5, 0x6

    invoke-direct {v4, v3, v2, v5}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v2, v4}, Lu0/f;->s(LV/p;LD2/a;)V

    iget-object v3, v3, LE2/w;->d:Ljava/lang/Object;

    check-cast v3, Lv/A;

    if-eqz v3, :cond_8

    invoke-virtual {v3}, Lv/A;->a()Lv/A;

    move-object v1, v3

    :cond_8
    iput-object v1, v2, Lp/N;->q:Lv/A;

    goto :goto_3

    :cond_9
    iget-object v3, v2, Lp/N;->q:Lv/A;

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Lv/A;->b()V

    :cond_a
    iput-object v1, v2, Lp/N;->q:Lv/A;

    :goto_3
    iput-boolean v0, v2, Lp/N;->r:Z

    iput-object p1, p0, Lp/M;->s:La0/s;

    :cond_b
    return-void
.end method

.method public final h(Lu0/Z;)V
    .locals 1

    iget-object v0, p0, Lp/M;->v:Lp/O;

    invoke-virtual {v0, p1}, Lp/O;->h(Lu0/Z;)V

    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
