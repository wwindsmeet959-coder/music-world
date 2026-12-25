.class public final Lr/n0;
.super Lu0/n;
.source "SourceFile"

# interfaces
.implements Lu0/b0;
.implements La0/n;
.implements Lm0/e;
.implements Lu0/m0;
.implements Lu0/k0;
.implements Lu0/l;


# instance fields
.field public A:Lp/q0;

.field public B:Lr/m;

.field public final C:LI0/h;

.field public final D:Lr/Y;

.field public final E:Lr/m;

.field public final F:Lr/w0;

.field public final G:Lf3/d;

.field public final H:Lr/k;

.field public I:Lr/a;

.field public J:LD0/a;

.field public K:Lr/m0;

.field public s:Lr/T;

.field public t:Lr/e;

.field public u:Z

.field public v:Ls/i;

.field public w:LS2/e;

.field public x:Ls/b;

.field public y:Z

.field public z:Lo0/C;


# direct methods
.method public constructor <init>(Lp/q0;Lr/d;Lr/m;Lr/T;Lr/o0;Ls/i;ZZ)V
    .locals 12

    move-object v0, p0

    move-object/from16 v8, p4

    move/from16 v9, p7

    sget-object v1, Lr/e;->h:Lr/e;

    invoke-direct {p0}, Lu0/n;-><init>()V

    iput-object v8, v0, Lr/n0;->s:Lr/T;

    iput-object v1, v0, Lr/n0;->t:Lr/e;

    iput-boolean v9, v0, Lr/n0;->u:Z

    move-object/from16 v1, p6

    iput-object v1, v0, Lr/n0;->v:Ls/i;

    move-object v1, p1

    iput-object v1, v0, Lr/n0;->A:Lp/q0;

    move-object v1, p3

    iput-object v1, v0, Lr/n0;->B:Lr/m;

    new-instance v10, LI0/h;

    const/16 v1, 0xd

    invoke-direct {v10, v1}, LI0/h;-><init>(I)V

    iput-object v10, v0, Lr/n0;->C:LI0/h;

    new-instance v1, Lr/Y;

    invoke-direct {v1}, LV/p;-><init>()V

    iput-boolean v9, v1, Lr/Y;->q:Z

    invoke-virtual {p0, v1}, Lu0/n;->I0(Lu0/m;)V

    iput-object v1, v0, Lr/n0;->D:Lr/Y;

    new-instance v1, Lr/m;

    new-instance v2, Lk3/d;

    sget-object v3, Landroidx/compose/foundation/gestures/a;->c:Lr/b0;

    invoke-direct {v2, v3}, Lk3/d;-><init>(LP0/b;)V

    new-instance v3, Lo/w;

    invoke-direct {v3, v2}, Lo/w;-><init>(Lk3/d;)V

    invoke-direct {v1, v3}, Lr/m;-><init>(Lo/w;)V

    iput-object v1, v0, Lr/n0;->E:Lr/m;

    iget-object v3, v0, Lr/n0;->A:Lp/q0;

    iget-object v2, v0, Lr/n0;->B:Lr/m;

    if-nez v2, :cond_0

    move-object v4, v1

    goto :goto_0

    :cond_0
    move-object v4, v2

    :goto_0
    new-instance v11, Lr/w0;

    move-object v1, v11

    move-object/from16 v2, p5

    move-object/from16 v5, p4

    move/from16 v6, p8

    move-object v7, v10

    invoke-direct/range {v1 .. v7}, Lr/w0;-><init>(Lr/o0;Lp/q0;Lr/m;Lr/T;ZLI0/h;)V

    iput-object v11, v0, Lr/n0;->F:Lr/w0;

    new-instance v1, Lf3/d;

    invoke-direct {v1, v11, v9}, Lf3/d;-><init>(Lr/w0;Z)V

    iput-object v1, v0, Lr/n0;->G:Lf3/d;

    new-instance v2, Lr/k;

    move-object v3, p2

    move/from16 v4, p8

    invoke-direct {v2, v8, v11, v4, p2}, Lr/k;-><init>(Lr/T;Lr/w0;ZLr/d;)V

    invoke-virtual {p0, v2}, Lu0/n;->I0(Lu0/m;)V

    iput-object v2, v0, Lr/n0;->H:Lr/k;

    new-instance v3, Ln0/e;

    invoke-direct {v3, v1, v10}, Ln0/e;-><init>(Lf3/d;LI0/h;)V

    invoke-virtual {p0, v3}, Lu0/n;->I0(Lu0/m;)V

    new-instance v1, La0/t;

    invoke-direct {v1}, LV/p;-><init>()V

    invoke-virtual {p0, v1}, Lu0/n;->I0(Lu0/m;)V

    new-instance v1, Lw/i;

    invoke-direct {v1}, LV/p;-><init>()V

    iput-object v2, v1, Lw/i;->q:Lr/k;

    invoke-virtual {p0, v1}, Lu0/n;->I0(Lu0/m;)V

    new-instance v1, Lp/P;

    new-instance v2, LA/J;

    const/16 v3, 0x1a

    invoke-direct {v2, v3, p0}, LA/J;-><init>(ILjava/lang/Object;)V

    invoke-direct {v1}, LV/p;-><init>()V

    iput-object v2, v1, Lp/P;->q:LA/J;

    invoke-virtual {p0, v1}, Lu0/n;->I0(Lu0/m;)V

    return-void
.end method

.method public static final L0(Lr/n0;Lw2/c;)Ljava/lang/Object;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, Lr/J;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lr/J;

    iget v1, v0, Lr/J;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/J;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/J;

    invoke-direct {v0, p0, p1}, Lr/J;-><init>(Lr/n0;Lw2/c;)V

    :goto_0
    iget-object p1, v0, Lr/J;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/J;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lr/J;->d:Lr/n0;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/n0;->x:Ls/b;

    if-eqz p1, :cond_4

    iget-object v2, p0, Lr/n0;->v:Ls/i;

    if-eqz v2, :cond_3

    new-instance v4, Ls/a;

    invoke-direct {v4, p1}, Ls/a;-><init>(Ls/b;)V

    iput-object p0, v0, Lr/J;->d:Lr/n0;

    iput v3, v0, Lr/J;->g:I

    invoke-virtual {v2, v4, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    const/4 p1, 0x0

    iput-object p1, p0, Lr/n0;->x:Ls/b;

    :cond_4
    const-wide/16 v0, 0x0

    invoke-virtual {p0, v0, v1}, Lr/n0;->P0(J)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_2
    return-object v1
.end method

.method public static final M0(Lr/n0;Lr/t;Lw2/c;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, Lr/K;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lr/K;

    iget v1, v0, Lr/K;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/K;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/K;

    invoke-direct {v0, p0, p2}, Lr/K;-><init>(Lr/n0;Lw2/c;)V

    :goto_0
    iget-object p2, v0, Lr/K;->g:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/K;->i:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lr/K;->f:Ls/b;

    iget-object p1, v0, Lr/K;->e:Lr/t;

    iget-object v0, v0, Lr/K;->d:Lr/n0;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p1, v0, Lr/K;->e:Lr/t;

    iget-object p0, v0, Lr/K;->d:Lr/n0;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lr/n0;->x:Ls/b;

    if-eqz p2, :cond_4

    iget-object v2, p0, Lr/n0;->v:Ls/i;

    if-eqz v2, :cond_4

    new-instance v5, Ls/a;

    invoke-direct {v5, p2}, Ls/a;-><init>(Ls/b;)V

    iput-object p0, v0, Lr/K;->d:Lr/n0;

    iput-object p1, v0, Lr/K;->e:Lr/t;

    iput v4, v0, Lr/K;->i:I

    invoke-virtual {v2, v5, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_3

    :cond_4
    :goto_1
    new-instance p2, Ls/b;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iget-object v2, p0, Lr/n0;->v:Ls/i;

    if-eqz v2, :cond_6

    iput-object p0, v0, Lr/K;->d:Lr/n0;

    iput-object p1, v0, Lr/K;->e:Lr/t;

    iput-object p2, v0, Lr/K;->f:Ls/b;

    iput v3, v0, Lr/K;->i:I

    invoke-virtual {v2, p2, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_5

    goto :goto_3

    :cond_5
    move-object v0, p0

    move-object p0, p2

    :goto_2
    move-object p2, p0

    move-object p0, v0

    :cond_6
    iput-object p2, p0, Lr/n0;->x:Ls/b;

    iget-wide p0, p1, Lr/t;->a:J

    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_3
    return-object v1
.end method

.method public static final N0(Lr/n0;Lr/u;Lw2/c;)Ljava/lang/Object;
    .locals 5

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p2, Lr/L;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lr/L;

    iget v1, v0, Lr/L;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/L;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/L;

    invoke-direct {v0, p0, p2}, Lr/L;-><init>(Lr/n0;Lw2/c;)V

    :goto_0
    iget-object p2, v0, Lr/L;->f:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/L;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lr/L;->e:Lr/u;

    iget-object p0, v0, Lr/L;->d:Lr/n0;

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lr/n0;->x:Ls/b;

    if-eqz p2, :cond_4

    iget-object v2, p0, Lr/n0;->v:Ls/i;

    if-eqz v2, :cond_3

    new-instance v4, Ls/c;

    invoke-direct {v4, p2}, Ls/c;-><init>(Ls/b;)V

    iput-object p0, v0, Lr/L;->d:Lr/n0;

    iput-object p1, v0, Lr/L;->e:Lr/u;

    iput v3, v0, Lr/L;->h:I

    invoke-virtual {v2, v4, v0}, Ls/i;->a(Ls/h;Lw2/c;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    const/4 p2, 0x0

    iput-object p2, p0, Lr/n0;->x:Ls/b;

    :cond_4
    iget-wide p1, p1, Lr/u;->a:J

    invoke-virtual {p0, p1, p2}, Lr/n0;->P0(J)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_2
    return-object v1
.end method


# virtual methods
.method public final A0()V
    .locals 2

    new-instance v0, Lr/H;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lr/H;-><init>(Lr/n0;I)V

    invoke-static {p0, v0}, Lu0/f;->s(LV/p;LD2/a;)V

    sget-object v0, Lr/a;->a:Lr/a;

    iput-object v0, p0, Lr/n0;->I:Lr/a;

    return-void
.end method

.method public final B(LB0/i;)V
    .locals 4

    iget-boolean v0, p0, Lr/n0;->u:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lr/n0;->J:LD0/a;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lr/n0;->K:Lr/m0;

    if-nez v0, :cond_1

    :cond_0
    new-instance v0, LD0/a;

    const/4 v2, 0x7

    invoke-direct {v0, v2, p0}, LD0/a;-><init>(ILjava/lang/Object;)V

    iput-object v0, p0, Lr/n0;->J:LD0/a;

    new-instance v0, Lr/m0;

    invoke-direct {v0, p0, v1}, Lr/m0;-><init>(Lr/n0;Lu2/d;)V

    iput-object v0, p0, Lr/n0;->K:Lr/m0;

    :cond_1
    iget-object v0, p0, Lr/n0;->J:LD0/a;

    if-eqz v0, :cond_2

    sget-object v2, LB0/s;->a:[LL2/e;

    sget-object v2, LB0/h;->d:LB0/t;

    new-instance v3, LB0/a;

    invoke-direct {v3, v1, v0}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v2, v3}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    :cond_2
    iget-object v0, p0, Lr/n0;->K:Lr/m0;

    if-eqz v0, :cond_3

    sget-object v1, LB0/s;->a:[LL2/e;

    sget-object v1, LB0/h;->e:LB0/t;

    invoke-virtual {p1, v1, v0}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    :cond_3
    return-void
.end method

.method public final B0()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lr/n0;->y:Z

    invoke-virtual {p0}, Lr/n0;->O0()V

    return-void
.end method

.method public final M()V
    .locals 2

    new-instance v0, Lr/H;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lr/H;-><init>(Lr/n0;I)V

    invoke-static {p0, v0}, Lu0/f;->s(LV/p;LD2/a;)V

    return-void
.end method

.method public final O0()V
    .locals 3

    iget-object v0, p0, Lr/n0;->x:Ls/b;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lr/n0;->v:Ls/i;

    if-eqz v1, :cond_0

    new-instance v2, Ls/a;

    invoke-direct {v2, v0}, Ls/a;-><init>(Ls/b;)V

    invoke-virtual {v1, v2}, Ls/i;->b(Ls/h;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lr/n0;->x:Ls/b;

    :cond_1
    return-void
.end method

.method public final P0(J)V
    .locals 3

    iget-object v0, p0, Lr/n0;->C:LI0/h;

    iget-object v0, v0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, LE2/m;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LQ2/w;

    if-eqz v0, :cond_0

    new-instance v1, Lr/g0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, p2, v2}, Lr/g0;-><init>(Lr/n0;JLu2/d;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final U(Landroid/view/KeyEvent;)Z
    .locals 8

    iget-boolean v0, p0, Lr/n0;->u:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-static {p1}, Lm0/d;->P(Landroid/view/KeyEvent;)J

    move-result-wide v2

    sget-wide v4, Lm0/b;->l:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-static {v0}, Ld1/d;->a(I)J

    move-result-wide v2

    sget-wide v4, Lm0/b;->k:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_0
    invoke-static {p1}, Lm0/d;->X(Landroid/view/KeyEvent;)I

    move-result v0

    const/4 v2, 0x2

    invoke-static {v0, v2}, Lf/b;->f(II)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, Lr/n0;->F:Lr/w0;

    iget-object v0, v0, Lr/w0;->d:Lr/T;

    sget-object v2, Lr/T;->d:Lr/T;

    const/4 v3, 0x1

    if-ne v0, v2, :cond_1

    move v1, v3

    :cond_1
    const/4 v0, 0x0

    iget-object v2, p0, Lr/n0;->H:Lr/k;

    if-eqz v1, :cond_3

    iget-wide v1, v2, Lr/k;->y:J

    const-wide v4, 0xffffffffL

    and-long/2addr v1, v4

    long-to-int v1, v1

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p1

    invoke-static {p1}, Ld1/d;->a(I)J

    move-result-wide v4

    sget-wide v6, Lm0/b;->k:J

    invoke-static {v4, v5, v6, v7}, Lm0/b;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_2

    int-to-float p1, v1

    goto :goto_0

    :cond_2
    int-to-float p1, v1

    neg-float p1, p1

    :goto_0
    invoke-static {v0, p1}, La/a;->P(FF)J

    move-result-wide v0

    goto :goto_2

    :cond_3
    iget-wide v1, v2, Lr/k;->y:J

    const/16 v4, 0x20

    shr-long/2addr v1, v4

    long-to-int v1, v1

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p1

    invoke-static {p1}, Ld1/d;->a(I)J

    move-result-wide v4

    sget-wide v6, Lm0/b;->k:J

    invoke-static {v4, v5, v6, v7}, Lm0/b;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_4

    int-to-float p1, v1

    goto :goto_1

    :cond_4
    int-to-float p1, v1

    neg-float p1, p1

    :goto_1
    invoke-static {p1, v0}, La/a;->P(FF)J

    move-result-wide v0

    :goto_2
    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object p1

    new-instance v2, Lr/i0;

    const/4 v4, 0x0

    invoke-direct {v2, p0, v0, v1, v4}, Lr/i0;-><init>(Lr/n0;JLu2/d;)V

    const/4 v0, 0x3

    invoke-static {p1, v4, v4, v2, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move v1, v3

    :cond_5
    return v1
.end method

.method public final f0()V
    .locals 1

    iget-object v0, p0, Lr/n0;->z:Lo0/C;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lo0/C;->f0()V

    :cond_0
    return-void
.end method

.method public final k(Landroid/view/KeyEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final t0(Lo0/i;Lo0/j;J)V
    .locals 9

    iget-object v0, p1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x0

    if-ge v3, v1, :cond_2

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lo0/s;

    iget-object v6, p0, Lr/n0;->t:Lr/e;

    invoke-virtual {v6, v5}, Lr/e;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_1

    iget-boolean v0, p0, Lr/n0;->u:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lr/n0;->z:Lo0/C;

    if-nez v0, :cond_0

    new-instance v0, Lr/I;

    invoke-direct {v0, p0, v4}, Lr/I;-><init>(Lr/n0;Lu2/d;)V

    sget-object v1, Lo0/w;->a:Lo0/i;

    new-instance v1, Lo0/C;

    invoke-direct {v1, v4, v4, v4, v0}, Lo0/C;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;LD2/e;)V

    invoke-virtual {p0, v1}, Lu0/n;->I0(Lu0/m;)V

    iput-object v1, p0, Lr/n0;->z:Lo0/C;

    :cond_0
    iget-object v0, p0, Lr/n0;->z:Lo0/C;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1, p2, p3, p4}, Lo0/C;->t0(Lo0/i;Lo0/j;J)V

    goto :goto_1

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    sget-object p3, Lo0/j;->e:Lo0/j;

    if-ne p2, p3, :cond_6

    iget p2, p1, Lo0/i;->c:I

    const/4 p3, 0x6

    invoke-static {p2, p3}, Lo0/q;->d(II)Z

    move-result p2

    if-eqz p2, :cond_6

    iget-object p1, p1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p2

    move p3, v2

    :goto_2
    if-ge p3, p2, :cond_4

    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lo0/s;

    invoke-virtual {p4}, Lo0/s;->b()Z

    move-result p4

    if-eqz p4, :cond_3

    goto :goto_5

    :cond_3
    add-int/lit8 p3, p3, 0x1

    goto :goto_2

    :cond_4
    iget-object p2, p0, Lr/n0;->I:Lr/a;

    invoke-static {p2}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object p2

    iget-object p2, p2, Lu0/D;->t:LP0/b;

    new-instance p3, Lb0/c;

    const-wide/16 v0, 0x0

    invoke-direct {p3, v0, v1}, Lb0/c;-><init>(J)V

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p4

    move v0, v2

    :goto_3
    iget-wide v5, p3, Lb0/c;->a:J

    if-ge v0, p4, :cond_5

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lo0/s;

    iget-wide v7, p3, Lo0/s;->j:J

    invoke-static {v5, v6, v7, v8}, Lb0/c;->h(JJ)J

    move-result-wide v5

    new-instance p3, Lb0/c;

    invoke-direct {p3, v5, v6}, Lb0/c;-><init>(J)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_5
    const/16 p3, 0x40

    int-to-float p3, p3

    invoke-interface {p2, p3}, LP0/b;->E(F)F

    move-result p2

    neg-float p2, p2

    invoke-static {p2, v5, v6}, Lb0/c;->i(FJ)J

    move-result-wide p2

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object p4

    new-instance v0, Lr/k0;

    invoke-direct {v0, p0, p2, p3, v4}, Lr/k0;-><init>(Lr/n0;JLu2/d;)V

    const/4 p2, 0x3

    invoke-static {p4, v4, v4, v0, p2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p2

    :goto_4
    if-ge v2, p2, :cond_6

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lo0/s;

    invoke-virtual {p3}, Lo0/s;->a()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_6
    :goto_5
    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final z(La0/k;)V
    .locals 1

    const/4 v0, 0x0

    invoke-interface {p1, v0}, La0/k;->b(Z)V

    return-void
.end method
