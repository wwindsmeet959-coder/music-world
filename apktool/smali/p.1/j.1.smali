.class public abstract Lp/j;
.super Lu0/n;
.source "SourceFile"

# interfaces
.implements Lu0/k0;
.implements Lm0/e;
.implements La0/c;
.implements Lu0/m0;
.implements Lu0/p0;


# static fields
.field public static final J:Lp/n0;


# instance fields
.field public A:Lo0/C;

.field public B:Lu0/m;

.field public C:Ls/k;

.field public D:Ls/f;

.field public final E:Ljava/util/LinkedHashMap;

.field public F:J

.field public G:Ls/i;

.field public H:Z

.field public final I:Lp/n0;

.field public s:Ls/i;

.field public t:Lp/e0;

.field public u:Ljava/lang/String;

.field public v:LB0/f;

.field public w:Z

.field public x:LD2/a;

.field public final y:Lp/H;

.field public final z:Lp/M;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp/n0;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lp/n0;-><init>(I)V

    sput-object v0, Lp/j;->J:Lp/n0;

    return-void
.end method

.method public constructor <init>(Ls/i;Lp/e0;ZLjava/lang/String;LB0/f;LD2/a;)V
    .locals 0

    invoke-direct {p0}, Lu0/n;-><init>()V

    iput-object p1, p0, Lp/j;->s:Ls/i;

    iput-object p2, p0, Lp/j;->t:Lp/e0;

    iput-object p4, p0, Lp/j;->u:Ljava/lang/String;

    iput-object p5, p0, Lp/j;->v:LB0/f;

    iput-boolean p3, p0, Lp/j;->w:Z

    iput-object p6, p0, Lp/j;->x:LD2/a;

    new-instance p2, Lp/H;

    invoke-direct {p2}, LV/p;-><init>()V

    iput-object p2, p0, Lp/j;->y:Lp/H;

    new-instance p2, Lp/M;

    invoke-direct {p2, p1}, Lp/M;-><init>(Ls/i;)V

    iput-object p2, p0, Lp/j;->z:Lp/M;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lp/j;->E:Ljava/util/LinkedHashMap;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lp/j;->F:J

    iget-object p1, p0, Lp/j;->s:Ls/i;

    iput-object p1, p0, Lp/j;->G:Ls/i;

    if-nez p1, :cond_0

    iget-object p1, p0, Lp/j;->t:Lp/e0;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lp/j;->H:Z

    sget-object p1, Lp/j;->J:Lp/n0;

    iput-object p1, p0, Lp/j;->I:Lp/n0;

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 1

    iget-boolean v0, p0, Lp/j;->H:Z

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lp/j;->O0()V

    :cond_0
    iget-boolean v0, p0, Lp/j;->w:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lp/j;->y:Lp/H;

    invoke-virtual {p0, v0}, Lu0/n;->I0(Lu0/m;)V

    iget-object v0, p0, Lp/j;->z:Lp/M;

    invoke-virtual {p0, v0}, Lu0/n;->I0(Lu0/m;)V

    :cond_1
    return-void
.end method

.method public final B(LB0/i;)V
    .locals 4

    iget-object v0, p0, Lp/j;->v:LB0/f;

    if-eqz v0, :cond_0

    iget v0, v0, LB0/f;->a:I

    invoke-static {p1, v0}, LB0/s;->e(LB0/i;I)V

    :cond_0
    iget-object v0, p0, Lp/j;->u:Ljava/lang/String;

    new-instance v1, LA/z;

    const/16 v2, 0x1c

    invoke-direct {v1, v2, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    sget-object v2, LB0/s;->a:[LL2/e;

    sget-object v2, LB0/h;->b:LB0/t;

    new-instance v3, LB0/a;

    invoke-direct {v3, v0, v1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v2, v3}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lp/j;->w:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lp/j;->z:Lp/M;

    invoke-virtual {v0, p1}, Lp/M;->B(LB0/i;)V

    goto :goto_0

    :cond_1
    sget-object v0, LB0/q;->i:LB0/t;

    sget-object v1, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, v0, v1}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {p0, p1}, Lp/j;->L0(LB0/i;)V

    return-void
.end method

.method public final B0()V
    .locals 2

    invoke-virtual {p0}, Lp/j;->N0()V

    iget-object v0, p0, Lp/j;->G:Ls/i;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lp/j;->s:Ls/i;

    :cond_0
    iget-object v0, p0, Lp/j;->B:Lu0/m;

    if-eqz v0, :cond_1

    invoke-virtual {p0, v0}, Lu0/n;->J0(Lu0/m;)V

    :cond_1
    iput-object v1, p0, Lp/j;->B:Lu0/m;

    return-void
.end method

.method public L0(LB0/i;)V
    .locals 0

    return-void
.end method

.method public abstract M0(Lo0/C;Lp/i;)Ljava/lang/Object;
.end method

.method public final N0()V
    .locals 5

    iget-object v0, p0, Lp/j;->s:Ls/i;

    iget-object v1, p0, Lp/j;->E:Ljava/util/LinkedHashMap;

    if-eqz v0, :cond_2

    iget-object v2, p0, Lp/j;->C:Ls/k;

    if-eqz v2, :cond_0

    new-instance v3, Ls/j;

    invoke-direct {v3, v2}, Ls/j;-><init>(Ls/k;)V

    invoke-virtual {v0, v3}, Ls/i;->b(Ls/h;)V

    :cond_0
    iget-object v2, p0, Lp/j;->D:Ls/f;

    if-eqz v2, :cond_1

    new-instance v3, Ls/g;

    invoke-direct {v3, v2}, Ls/g;-><init>(Ls/f;)V

    invoke-virtual {v0, v3}, Ls/i;->b(Ls/h;)V

    :cond_1
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls/k;

    new-instance v4, Ls/j;

    invoke-direct {v4, v3}, Ls/j;-><init>(Ls/k;)V

    invoke-virtual {v0, v4}, Ls/i;->b(Ls/h;)V

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    iput-object v0, p0, Lp/j;->C:Ls/k;

    iput-object v0, p0, Lp/j;->D:Ls/f;

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->clear()V

    return-void
.end method

.method public final O0()V
    .locals 3

    iget-object v0, p0, Lp/j;->B:Lu0/m;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lp/j;->t:Lp/e0;

    if-eqz v0, :cond_2

    iget-object v1, p0, Lp/j;->s:Ls/i;

    if-nez v1, :cond_1

    new-instance v1, Ls/i;

    invoke-direct {v1}, Ls/i;-><init>()V

    iput-object v1, p0, Lp/j;->s:Ls/i;

    :cond_1
    iget-object v1, p0, Lp/j;->z:Lp/M;

    iget-object v2, p0, Lp/j;->s:Ls/i;

    invoke-virtual {v1, v2}, Lp/M;->L0(Ls/i;)V

    iget-object v1, p0, Lp/j;->s:Ls/i;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lp/e0;->b(Ls/i;)Lu0/m;

    move-result-object v0

    invoke-virtual {p0, v0}, Lu0/n;->I0(Lu0/m;)V

    iput-object v0, p0, Lp/j;->B:Lu0/m;

    :cond_2
    return-void
.end method

.method public final P0(Ls/i;Lp/e0;ZLjava/lang/String;LB0/f;LD2/a;)V
    .locals 3

    iget-object v0, p0, Lp/j;->G:Ls/i;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lp/j;->N0()V

    iput-object p1, p0, Lp/j;->G:Ls/i;

    iput-object p1, p0, Lp/j;->s:Ls/i;

    move p1, v2

    goto :goto_0

    :cond_0
    move p1, v1

    :goto_0
    iget-object v0, p0, Lp/j;->t:Lp/e0;

    invoke-static {v0, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iput-object p2, p0, Lp/j;->t:Lp/e0;

    move p1, v2

    :cond_1
    iget-boolean p2, p0, Lp/j;->w:Z

    iget-object v0, p0, Lp/j;->z:Lp/M;

    if-eq p2, p3, :cond_3

    iget-object p2, p0, Lp/j;->y:Lp/H;

    if-eqz p3, :cond_2

    invoke-virtual {p0, p2}, Lu0/n;->I0(Lu0/m;)V

    invoke-virtual {p0, v0}, Lu0/n;->I0(Lu0/m;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0, p2}, Lu0/n;->J0(Lu0/m;)V

    invoke-virtual {p0, v0}, Lu0/n;->J0(Lu0/m;)V

    invoke-virtual {p0}, Lp/j;->N0()V

    :goto_1
    invoke-static {p0}, Lu0/f;->p(Lu0/m0;)V

    iput-boolean p3, p0, Lp/j;->w:Z

    :cond_3
    iget-object p2, p0, Lp/j;->u:Ljava/lang/String;

    invoke-static {p2, p4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_4

    iput-object p4, p0, Lp/j;->u:Ljava/lang/String;

    invoke-static {p0}, Lu0/f;->p(Lu0/m0;)V

    :cond_4
    iget-object p2, p0, Lp/j;->v:LB0/f;

    invoke-static {p2, p5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_5

    iput-object p5, p0, Lp/j;->v:LB0/f;

    invoke-static {p0}, Lu0/f;->p(Lu0/m0;)V

    :cond_5
    iput-object p6, p0, Lp/j;->x:LD2/a;

    iget-boolean p2, p0, Lp/j;->H:Z

    iget-object p3, p0, Lp/j;->G:Ls/i;

    if-nez p3, :cond_6

    iget-object p4, p0, Lp/j;->t:Lp/e0;

    if-eqz p4, :cond_6

    move p4, v2

    goto :goto_2

    :cond_6
    move p4, v1

    :goto_2
    if-eq p2, p4, :cond_8

    if-nez p3, :cond_7

    iget-object p2, p0, Lp/j;->t:Lp/e0;

    if-eqz p2, :cond_7

    move v1, v2

    :cond_7
    iput-boolean v1, p0, Lp/j;->H:Z

    if-nez v1, :cond_8

    iget-object p2, p0, Lp/j;->B:Lu0/m;

    if-nez p2, :cond_8

    goto :goto_3

    :cond_8
    move v2, p1

    :goto_3
    if-eqz v2, :cond_b

    iget-object p1, p0, Lp/j;->B:Lu0/m;

    if-nez p1, :cond_9

    iget-boolean p2, p0, Lp/j;->H:Z

    if-nez p2, :cond_b

    :cond_9
    if-eqz p1, :cond_a

    invoke-virtual {p0, p1}, Lu0/n;->J0(Lu0/m;)V

    :cond_a
    const/4 p1, 0x0

    iput-object p1, p0, Lp/j;->B:Lu0/m;

    invoke-virtual {p0}, Lp/j;->O0()V

    :cond_b
    iget-object p1, p0, Lp/j;->s:Ls/i;

    invoke-virtual {v0, p1}, Lp/M;->L0(Ls/i;)V

    return-void
.end method

.method public final U(Landroid/view/KeyEvent;)Z
    .locals 12

    invoke-virtual {p0}, Lp/j;->O0()V

    iget-boolean v0, p0, Lp/j;->w:Z

    iget-object v1, p0, Lp/j;->E:Ljava/util/LinkedHashMap;

    const/4 v2, 0x3

    const/16 v3, 0xa0

    const/16 v4, 0x42

    const/16 v5, 0x17

    const/16 v6, 0x20

    const/4 v7, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-eqz v0, :cond_2

    sget v0, Lp/x;->b:I

    invoke-static {p1}, Lm0/d;->X(Landroid/view/KeyEvent;)I

    move-result v0

    const/4 v10, 0x2

    invoke-static {v0, v10}, Lf/b;->f(II)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p1}, Lm0/d;->P(Landroid/view/KeyEvent;)J

    move-result-wide v10

    shr-long/2addr v10, v6

    long-to-int v0, v10

    if-eq v0, v5, :cond_0

    if-eq v0, v4, :cond_0

    if-eq v0, v3, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-static {v0}, Ld1/d;->a(I)J

    move-result-wide v3

    new-instance v0, Lm0/b;

    invoke-direct {v0, v3, v4}, Lm0/b;-><init>(J)V

    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    new-instance v0, Ls/k;

    iget-wide v3, p0, Lp/j;->F:J

    invoke-direct {v0, v3, v4}, Ls/k;-><init>(J)V

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p1

    invoke-static {p1}, Ld1/d;->a(I)J

    move-result-wide v3

    new-instance p1, Lm0/b;

    invoke-direct {p1, v3, v4}, Lm0/b;-><init>(J)V

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lp/j;->s:Ls/i;

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object p1

    new-instance v1, Lp/e;

    invoke-direct {v1, p0, v0, v9}, Lp/e;-><init>(Lp/j;Ls/k;Lu2/d;)V

    invoke-static {p1, v9, v9, v1, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_1
    :goto_0
    move v7, v8

    goto :goto_2

    :cond_2
    :goto_1
    iget-boolean v0, p0, Lp/j;->w:Z

    if-eqz v0, :cond_5

    sget v0, Lp/x;->b:I

    invoke-static {p1}, Lm0/d;->X(Landroid/view/KeyEvent;)I

    move-result v0

    invoke-static {v0, v8}, Lf/b;->f(II)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p1}, Lm0/d;->P(Landroid/view/KeyEvent;)J

    move-result-wide v10

    shr-long/2addr v10, v6

    long-to-int v0, v10

    if-eq v0, v5, :cond_3

    if-eq v0, v4, :cond_3

    if-eq v0, v3, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result p1

    invoke-static {p1}, Ld1/d;->a(I)J

    move-result-wide v3

    new-instance p1, Lm0/b;

    invoke-direct {p1, v3, v4}, Lm0/b;-><init>(J)V

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ls/k;

    if-eqz p1, :cond_4

    iget-object v0, p0, Lp/j;->s:Ls/i;

    if-eqz v0, :cond_4

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v0

    new-instance v1, Lp/f;

    invoke-direct {v1, p0, p1, v9}, Lp/f;-><init>(Lp/j;Ls/k;Lu2/d;)V

    invoke-static {v0, v9, v9, v1, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_4
    iget-object p1, p0, Lp/j;->x:LD2/a;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    goto :goto_0

    :cond_5
    :goto_2
    return v7
.end method

.method public final Y(La0/s;)V
    .locals 1

    invoke-virtual {p1}, La0/s;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lp/j;->O0()V

    :cond_0
    iget-boolean v0, p0, Lp/j;->w:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lp/j;->z:Lp/M;

    invoke-virtual {v0, p1}, Lp/M;->Y(La0/s;)V

    :cond_1
    return-void
.end method

.method public final f0()V
    .locals 3

    iget-object v0, p0, Lp/j;->s:Ls/i;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lp/j;->D:Ls/f;

    if-eqz v1, :cond_0

    new-instance v2, Ls/g;

    invoke-direct {v2, v1}, Ls/g;-><init>(Ls/f;)V

    invoke-virtual {v0, v2}, Ls/i;->b(Ls/h;)V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lp/j;->D:Ls/f;

    iget-object v0, p0, Lp/j;->A:Lo0/C;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lo0/C;->f0()V

    :cond_1
    return-void
.end method

.method public final j0()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final k(Landroid/view/KeyEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final l()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lp/j;->I:Lp/n0;

    return-object v0
.end method

.method public final t0(Lo0/i;Lo0/j;J)V
    .locals 8

    const/16 v0, 0x21

    shr-long v1, p3, v0

    const/16 v3, 0x20

    shl-long/2addr v1, v3

    shl-long v4, p3, v3

    shr-long/2addr v4, v0

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    or-long v0, v1, v4

    shr-long v2, v0, v3

    long-to-int v2, v2

    int-to-float v2, v2

    and-long/2addr v0, v6

    long-to-int v0, v0

    int-to-float v0, v0

    invoke-static {v2, v0}, La/a;->P(FF)J

    move-result-wide v0

    iput-wide v0, p0, Lp/j;->F:J

    invoke-virtual {p0}, Lp/j;->O0()V

    iget-boolean v0, p0, Lp/j;->w:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    sget-object v0, Lo0/j;->e:Lo0/j;

    if-ne p2, v0, :cond_1

    iget v0, p1, Lo0/i;->c:I

    const/4 v2, 0x4

    invoke-static {v0, v2}, Lo0/q;->d(II)Z

    move-result v2

    const/4 v3, 0x3

    if-eqz v2, :cond_0

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v0

    new-instance v2, Lp/g;

    invoke-direct {v2, p0, v1}, Lp/g;-><init>(Lp/j;Lu2/d;)V

    invoke-static {v0, v1, v1, v2, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_0

    :cond_0
    const/4 v2, 0x5

    invoke-static {v0, v2}, Lo0/q;->d(II)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v0

    new-instance v2, Lp/h;

    invoke-direct {v2, p0, v1}, Lp/h;-><init>(Lp/j;Lu2/d;)V

    invoke-static {v0, v1, v1, v2, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_1
    :goto_0
    iget-object v0, p0, Lp/j;->A:Lo0/C;

    if-nez v0, :cond_2

    new-instance v0, Lp/i;

    invoke-direct {v0, p0, v1}, Lp/i;-><init>(Lp/j;Lu2/d;)V

    sget-object v2, Lo0/w;->a:Lo0/i;

    new-instance v2, Lo0/C;

    invoke-direct {v2, v1, v1, v1, v0}, Lo0/C;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;LD2/e;)V

    invoke-virtual {p0, v2}, Lu0/n;->I0(Lu0/m;)V

    iput-object v2, p0, Lp/j;->A:Lo0/C;

    :cond_2
    iget-object v0, p0, Lp/j;->A:Lo0/C;

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1, p2, p3, p4}, Lo0/C;->t0(Lo0/i;Lo0/j;J)V

    :cond_3
    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
